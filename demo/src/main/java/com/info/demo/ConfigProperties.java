package com.info.demo;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "build")
public class ConfigProperties {

    private String id;
    private String name;
    private String version;
}
