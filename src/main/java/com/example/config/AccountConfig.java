package com.example.config;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import com.example.entity.Account;

@Configuration
public class AccountConfig implements InitializingBean, DisposableBean {
    
    @Bean (value = "request", initMethod = "init", destroyMethod = "destroy")
    public Account account()
    {
        return new Account();
    }

    @Override
    public void destroy() throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'destroy'");
    }

    @Override
    public void afterPropertiesSet() throws Exception {
        throw new UnsupportedOperationException("Unimplemented method 'afterPropertiesSet'");
    }
}
