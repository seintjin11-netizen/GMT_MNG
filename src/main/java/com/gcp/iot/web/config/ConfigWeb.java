package com.gcp.iot.web.config;

import java.util.List;

import com.gcp.iot.web.config.pagination.CustomPaginationManager;
import org.egovframe.rte.ptl.mvc.tags.ui.pagination.PaginationManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.MultipartConfigFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.util.unit.DataSize;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.multipart.MultipartResolver;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.UrlBasedViewResolver;
import org.springframework.web.servlet.view.json.MappingJackson2JsonView;
import org.springframework.web.servlet.view.tiles3.SimpleSpringPreparerFactory;
import org.springframework.web.servlet.view.tiles3.TilesConfigurer;
import org.springframework.web.servlet.view.tiles3.TilesView;
import org.springframework.web.servlet.view.tiles3.TilesViewResolver;

import javax.servlet.MultipartConfigElement;

import com.gcp.iot.web.cc.aa.LoginUserSessionResolver;

@Configuration
@Import({
		ConfigAspect.class,
		ConfigCommon.class,
		ConfigDatasource.class,
		ConfigMapper.class,
		ConfigSecurity.class,
		ConfigSysLog.class,
		ConfigProperties.class,
		ConfigTransaction.class,
		ConfigValidation.class
})
public class ConfigWeb implements WebMvcConfigurer, ApplicationContextAware {

	private ApplicationContext applicationContext;

	@Value("${save.file.folder.root.path}")
	private String SAVE_FILE_FOLDER_ROOT_PATH;

	@Autowired
	private LoginUserSessionResolver loginUserSessionResolver;

	public void setApplicationContext(final ApplicationContext applicationContext) {
		this.applicationContext = applicationContext;
	}

	@Bean
	ApplicationContext applicationContext() {
		return this.applicationContext;
	}

	/**
	 * tiles 설정
	 *
	 * @return TilesConfigurer
	 */
	@Bean
	TilesConfigurer tilesConfigurer() {
		final TilesConfigurer configurer = new TilesConfigurer();
		configurer.setDefinitions(new String[] {
				"/WEB-INF/tiles/tiles.xml"
		});
		configurer.setCheckRefresh(true);
		configurer.setPreparerFactoryClass(SimpleSpringPreparerFactory.class);
		return configurer;
	}

	/**
	 * tilesViewResolver
	 *
	 * @return TilesViewResolver
	 */
	@Bean
	TilesViewResolver tilesViewResolver() {
		final TilesViewResolver tilesViewResolver = new TilesViewResolver();
		tilesViewResolver.setViewClass(TilesView.class);
		tilesViewResolver.setOrder(1);
		return tilesViewResolver;
	}

	/**
	 * viewResolver
	 *
	 * @return UrlBasedViewResolver
	 */
	@Bean
	UrlBasedViewResolver viewResolver() {
		final UrlBasedViewResolver resolver = new UrlBasedViewResolver();
		resolver.setViewClass(TilesView.class);
		resolver.setOrder(1);
		return resolver;
	}

	/**
	 * 파일 업로드/다운로드를 위한 MultipartResolver 설정
	 *
	 * @return MultipartResolver
	 */
	@Bean
	MultipartResolver multipartResolver() {
		return new StandardServletMultipartResolver();
	}

	@Bean
	MultipartConfigElement multipartConfigElement() {
		MultipartConfigFactory factory = new MultipartConfigFactory();
		factory.setLocation(SAVE_FILE_FOLDER_ROOT_PATH);
		factory.setMaxRequestSize(DataSize.ofBytes(500000000L));
		factory.setMaxFileSize(DataSize.ofBytes(500000000L));

		return factory.createMultipartConfig();
	}

	/**
	 * 컨트롤러에서 jsonView로 반환하기 위한 설정
	 *
	 * @return MappingJackson2JsonView
	 */
	@Bean(name = "jsonView")
	MappingJackson2JsonView jsonView() {
		return new MappingJackson2JsonView();
	}

	/**
	 * 커스텀 페이지네이션을 사용하기 위한 설정
	 *
	 * @return PaginationManager
	 */
	@Bean(name = "paginationManager")
	PaginationManager paginationManager() {
		return new CustomPaginationManager();
	};

	@Override
	public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
		resolvers.add(loginUserSessionResolver);
	}
}
