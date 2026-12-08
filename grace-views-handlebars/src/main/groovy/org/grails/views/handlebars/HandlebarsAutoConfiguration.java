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
package org.grails.views.handlebars;

import java.io.File;

import com.github.jknack.handlebars.Handlebars;
import com.github.jknack.handlebars.io.ClassPathTemplateLoader;
import com.github.jknack.handlebars.io.FileTemplateLoader;
import com.github.jknack.handlebars.io.TemplateLoader;
import com.github.jknack.handlebars.springmvc.HandlebarsViewResolver;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBooleanProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

import grails.util.BuildSettings;
import grails.util.Environment;

/**
 * {@link EnableAutoConfiguration Auto-Configure} for Handlebars.
 *
 * @author Michael Yan
 * @since 8.0.0
 */
@AutoConfiguration
@ConditionalOnClass({ Handlebars.class, HandlebarsViewResolver.class })
@ConditionalOnBooleanProperty(name = "grails.views.handlebars.enabled", matchIfMissing = true)
@EnableConfigurationProperties(HandlebarsProperties.class)
public class HandlebarsAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(name = "templateLoader")
    public TemplateLoader templateLoader(HandlebarsProperties properties) {
        TemplateLoader templateLoader;
        if (Environment.isDevelopmentMode()) {
            templateLoader = new FileTemplateLoader(new File(BuildSettings.GRAILS_APP_DIR, "views"), properties.getSuffix());
        }
        else {
            templateLoader = new ClassPathTemplateLoader(properties.getPrefix(), properties.getSuffix());
        }
        return templateLoader;
    }

    @Bean
    @ConditionalOnMissingBean(name = "handlebars")
    public Handlebars handlebars(TemplateLoader templateLoader) {
        Handlebars handlebars = new Handlebars(templateLoader);
        return handlebars;
    }

    @Bean
    @ConditionalOnMissingBean(name = "handlebarsViewResolver")
    public HandlebarsViewResolver handlebarsViewResolver(Handlebars handlebars, HandlebarsProperties properties) {
        HandlebarsViewResolver handlebarsViewResolver = new HandlebarsViewResolver(handlebars);
        properties.applyToMvcViewResolver(handlebarsViewResolver);
        return handlebarsViewResolver;
    }

}
