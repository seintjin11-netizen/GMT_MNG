/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : ConfigAsync
 * Author       : 윤재영
 * Created on   : 2025-02-17
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.config;

import java.util.concurrent.Executor;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

/**
 * 비동기 처리 설정 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-17</li>
 */
@Configuration
@EnableAsync
public class ConfigAsync {

	/**
	 * 메일 관련 비동기 처리를 설정한다.
	 * @return executor
	 */
	@Bean(name = "mailExecutor")
	public Executor mailExecutor() {
		ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
		executor.setCorePoolSize(5);
		executor.setMaxPoolSize(10);
		executor.setQueueCapacity(200);
		executor.setThreadNamePrefix("AsyncMail-");
		executor.initialize();
		return executor;
	}
}
