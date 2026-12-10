package com.coldchain.storage.platform.shared.infrastructure.config;
import org.springframework.context.MessageSource; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration; import org.springframework.context.support.ReloadableResourceBundleMessageSource;

@Configuration public class MessageConfiguration { @Bean public MessageSource messageSource(){var source=new ReloadableResourceBundleMessageSource();source.setBasename("classpath:messages");source.setDefaultEncoding("UTF-8");source.setFallbackToSystemLocale(false);return source;} }
