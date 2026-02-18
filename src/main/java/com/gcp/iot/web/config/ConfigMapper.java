package com.gcp.iot.web.config;

import org.apache.ibatis.session.SqlSessionFactory;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.SqlSessionTemplate;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;

import javax.sql.DataSource;
import java.io.IOException;

@Configuration
@MapperScan(basePackages="com.gcp.iot.web.**.mapper")
public class ConfigMapper {

	/**
	 * sqlMap 설정 파일 및 sqlMap xml 파일 경로 설정
	 *
	 * @param dataSource
	 * @return SqlSessionFactoryBean
	 * @throws IOException
	 */
	@Bean(name="sqlSessionFactory")
	SqlSessionFactoryBean sqlSessionFactory(@Qualifier("dataSource") DataSource dataSource) throws IOException {
		PathMatchingResourcePatternResolver pmrpr = new PathMatchingResourcePatternResolver();
		SqlSessionFactoryBean sqlSessionFactoryBean = new SqlSessionFactoryBean();
		sqlSessionFactoryBean.setDataSource(dataSource);
		sqlSessionFactoryBean.setConfigLocation(pmrpr.getResource("classpath:/sqlmap/sql-mapper-config.xml"));
		sqlSessionFactoryBean.setMapperLocations(pmrpr.getResources("classpath:/sqlmap/mappers/**/*.xml"));
		return sqlSessionFactoryBean;
	}

	/**
	 * Mybatis sqlSessionTemplate
	 *
	 * @param sqlSessionFactory
	 * @return SqlSessionTemplate
	 */
	@Bean(name="sqlSessionTemplate")
	SqlSessionTemplate sqlSession(SqlSessionFactory sqlSessionFactory) {
		return new SqlSessionTemplate(sqlSessionFactory);
	}

}
