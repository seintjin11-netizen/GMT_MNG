package com.gcp.iot.web.config;

import com.zaxxer.hikari.HikariDataSource;
import org.springframework.boot.autoconfigure.jdbc.DataSourceProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class ConfigDatasource {

	/**
	 * 환경설정 파일에서 데이터소스 정보를 불러와 HikariDataSource 생성
	 *
	 * @return DataSource
	 */
	@Bean
	@ConfigurationProperties(prefix = "spring.datasource") // url/username/password 등
	public DataSourceProperties dsProps() { return new DataSourceProperties(); }

	@Bean
	@ConfigurationProperties(prefix = "spring.datasource.hikari") // maximum-pool-size 등
	public HikariDataSource dataSource(DataSourceProperties dsProps) {
		HikariDataSource ds = dsProps.initializeDataSourceBuilder()
				.type(HikariDataSource.class)
				.build();
		return ds; // hikari.*가 직접 ds에 바인딩됨
	}

}
