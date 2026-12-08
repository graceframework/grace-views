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

import io.pebbletemplates.pebble.PebbleEngine;
import io.pebbletemplates.pebble.loader.FileLoader;
import io.pebbletemplates.spring.servlet.PebbleViewResolver;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.beans.factory.ListableBeanFactory;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.util.Assert;

import grails.util.BuildSettings;
import grails.util.Environment;

/**
 * {@link BeanPostProcessor} to configure {@link PebbleViewResolver}
 *
 * @author Michael Yan
 * @since 8.0.0
 */
public class PebbleViewResolverPostProcessor implements BeanPostProcessor, BeanFactoryAware {

    private static final String BEAN_NAME = "pebbleEngine";
    private ListableBeanFactory beanFactory;

    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        Assert.isInstanceOf(ListableBeanFactory.class, beanFactory, "'beanFactory' must be a ListableBeanFactory");
        this.beanFactory = (ListableBeanFactory) beanFactory;
    }

    @Override
    public @Nullable Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        if (bean instanceof PebbleViewResolver pebbleViewResolver) {
            if (Environment.isDevelopmentMode()) {
                pebbleViewResolver.setCache(false);

                if (this.beanFactory.containsBean(BEAN_NAME)) {
                    PebbleEngine pebbleEngine = this.beanFactory.getBean(BEAN_NAME, PebbleEngine.class);
                    if (pebbleEngine.getLoader() instanceof FileLoader fileLoader) {
                        File viewsDir = new File(BuildSettings.GRAILS_APP_DIR, "views");
                        fileLoader.setPrefix(viewsDir.getPath());
                        pebbleViewResolver.setPrefix(viewsDir.toURI().toString());
                    }
                }
            }
            else {
                pebbleViewResolver.setPrefix(PebblePropertiesBeanPostProcessor.DEFAULT_PREFIX);
            }
        }
        return bean;
    }

}
