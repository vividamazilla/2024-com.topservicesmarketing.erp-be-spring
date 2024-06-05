package com.topservicesmarketing.erp.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

/**
 * Created by Tree.Yip on 06/09/2023 16:22:18.
 */
@Configuration
@EnableSwagger2
public class SwaggerConfiguration {

    @Bean
    public Docket api(){
        return new Docket(DocumentationType.SWAGGER_2)
                .select()
                .apis(RequestHandlerSelectors.basePackage(this.getClass().getPackage().getName().toString()))
                .build()
                .apiInfo(new ApiInfo(
                        "Top Services Marketing - ERP Engine",
                        "RESTful API Documentation",
                        "1.0",
                        null,
                        new Contact("Vivid Amazilla Cloud Information Technology Limited", null, null),
                        null,
                        null
                ));
    }

}
