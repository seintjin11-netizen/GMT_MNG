/*
 * Project Name : EyesBox(IoT 통합관제시스템)
 * File Name    : LoginUser
 * Author       : 윤재영
 * Created on   : 2025-02-18
 *
 * COPYRIGHT 2025 INNOVATION-T. ALL RIGHT RESERVED.
 */
package com.gcp.iot.web.cc.aa;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * [공통사항] 로그인 사용자 커스텀 어노테이션 <br>
 * <br>
 * <li>@author YJY</li>
 * <li>@date   2025-02-18</li>
 */
@Target(ElementType.PARAMETER)
@Retention(RetentionPolicy.RUNTIME)
public @interface LoginUser {
}
