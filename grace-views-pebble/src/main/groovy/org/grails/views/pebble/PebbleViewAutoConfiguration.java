/*
 * Copyright 2024-2026 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.grails.views.pebble;

import java.io.File;

import io.pebbletemplates.boot.autoconfigure.PebbleAutoConfiguration;
import io.pebbletemplates.pebble.PebbleEngine;
import io.pebbletemplates.pebble.loader.FileLoader;
import io.pebbletemplates.pebble.loader.Loader;
import io.pebbletemplates.spring.servlet.PebbleViewResolver;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.AutoConfigureBefore;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication.Type;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.type.AnnotatedTypeMetadata;

import grails.util.BuildSettings;
import grails.util.Environment;

/**
 * {@link EnableAutoConfiguration Auto-Configure} for Pebble
 *
 * @author Michael Yan
 * @since 8.0.0
 */
@AutoConfiguration
@ConditionalOnWebApplication(type = Type.SERVLET)
@ConditionalOnClass({ PebbleEngine.class, PebbleViewResolver.class })
@AutoConfigureBefore(PebbleAutoConfiguration.class)
public class PebbleViewAutoConfiguration {

    @Configuration(proxyBeanMethods = false)
    @Conditional(DevelopmentModeCondition.class)
    public class PebbleConfiguration {

        @Bean
        public Loader<?> pebbleLoader() {
            return new FileLoader(new File(BuildSettings.GRAILS_APP_DIR, "views").getAbsolutePath());
        }

    }

    @Bean
    public static PebbleViewResolverPostProcessor pebbleViewResolverPostProcessor() {
        return new PebbleViewResolverPostProcessor();
    }

    @Bean
    public static PebblePropertiesBeanPostProcessor pebblePropertiesBeanPostProcessor() {
        return new PebblePropertiesBeanPostProcessor();
    }

    static class DevelopmentModeCondition implements Condition {

        @Override
        public boolean matches(ConditionContext context, AnnotatedTypeMetadata metadata) {
            return Environment.isDevelopmentMode();
        }

    }

}
