package com.hmall.api.config;

import com.hmall.common.utils.UserContext;
import feign.Logger;
import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.context.annotation.Bean;

// 此处不要加@Configuration
public class DefaultFeignConfig {

    @Bean
    public Logger.Level feignLogLevel() {
        return Logger.Level.FULL;
    }

    /**
     * 微服务之间发起请求时，如果也要传递用户信息，怎么办？
     *
     * 借助Feign中提供的一个拦截器接口：feign.RequestInterceptor，
     * 我们只需要实现这个接口，然后实现 apply 方法，利用 RequestTemplate 类来添加请求头，将用户信息保存到请求头中；
     * 这样以来，每次 OpenFeign 发起请求的时候都会调用该方法，传递用户信息。
     * @return
     */
    @Bean
    public RequestInterceptor userInfoRequestInterceptor() {
        return new RequestInterceptor() {
            @Override
            public void apply(RequestTemplate requestTemplate) {
                Long userId = UserContext.getUser();
                if (userId != null) {
                    requestTemplate.header("user-info", userId.toString());
                }
            }
        };
    }
}
