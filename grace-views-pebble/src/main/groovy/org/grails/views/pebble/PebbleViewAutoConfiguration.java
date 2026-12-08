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
import io.pebbletemplates.boot.autoconfigure.PebbleProperties;
import io.pebbletemplates.pebble.PebbleEngine;
import io.pebbletemplates.pebble.loader.ClasspathLoader;
import io.pebbletemplates.pebble.loader.FileLoader;
import io.pebbletemplates.pebble.loader.Loader;
import io.pebbletemplates.spring.servlet.PebbleViewResolver;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication.Type;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import grails.util.BuildSettings;
import grails.util.Environment;

/**
 * {@link EnableAutoConfiguration Auto-Configure} for Pebble
 *
 * @author Michael Yan
 * @since 8.0.0
 */
@AutoConfiguration(before = PebbleAutoConfiguration.class)
@ConditionalOnWebApplication(type = Type.SERVLET)
@ConditionalOnClass({ PebbleEngine.class, PebbleViewResolver.class })
@EnableConfigurationProperties(PebbleProperties.class)
public class PebbleViewAutoConfiguration {

    public static final String DEFAULT_PREFIX = "views/";

    @Bean
    @ConditionalOnMissingBean(name = "pebbleLoader")
    public Loader<?> pebbleLoader(PebbleProperties properties) {
        Loader<?> pebbleLoader;
        if (Environment.isDevelopmentMode()) {
            pebbleLoader = new FileLoader(new File(BuildSettings.GRAILS_APP_DIR, "views").getPath());
        }
        else {
            pebbleLoader = new ClasspathLoader();
            pebbleLoader.setCharset(properties.getCharsetName());
            // classpath loader does not like leading slashes in resource paths
            pebbleLoader.setPrefix(DEFAULT_PREFIX);
            pebbleLoader.setSuffix(properties.getSuffix());
        }
        return pebbleLoader;
    }

    @Bean
    public static PebbleViewResolverPostProcessor pebbleViewResolverPostProcessor() {
        return new PebbleViewResolverPostProcessor();
    }

    @Bean
    @ConditionalOnBean(PebbleProperties.class)
    public static PebblePropertiesBeanPostProcessor pebblePropertiesBeanPostProcessor() {
        return new PebblePropertiesBeanPostProcessor();
    }

}
