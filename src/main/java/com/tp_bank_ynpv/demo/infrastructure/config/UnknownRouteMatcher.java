package com.tp_bank_ynpv.demo.infrastructure.config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import java.util.Map;

public class UnknownRouteMatcher implements RequestMatcher {

    private final RequestMappingHandlerMapping handlerMapping;

    public UnknownRouteMatcher(RequestMappingHandlerMapping handlerMapping) {
        this.handlerMapping = handlerMapping;
    }

    @Override
    public boolean matches(HttpServletRequest request) {
        try {
            Map<RequestMappingInfo, ?> mappings = handlerMapping.getHandlerMethods();

            return mappings.keySet().stream()
                    .noneMatch(mapping ->
                            mapping.getMatchingCondition(request) != null
                    );

        } catch (Exception exception) {
            return false;
        }
    }
}