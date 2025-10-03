package com.ujfang111.jcconf2025.demo.config;

import com.ujfang111.jcconf2025.demo.adapter.repository.qsdl.MaskDirectiveWiring;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.graphql.execution.RuntimeWiringConfigurer;

@Configuration
public class QueryDslConfig {
    @Bean
    RuntimeWiringConfigurer runtimeWiringConfigurer(MaskDirectiveWiring wiring) {
        return builder -> builder.directiveWiring(wiring);
    }
}
