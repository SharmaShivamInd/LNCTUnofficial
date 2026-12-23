package org.sharma.lnct.model;
import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "catalog")
public record Catalog(Map<String, Subject> subjects) {
    
}
