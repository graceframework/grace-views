/*
 * Copyright 2012-2026 the original author or authors.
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
package org.grails.views.velocity;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.core.Ordered;
import org.springframework.util.Assert;
import org.springframework.util.MimeType;

/**
 * {@link ConfigurationProperties} for configuring Velocity.
 *
 * @author Andy Wilkinson
 * @since 8.0.0
 */
@ConfigurationProperties(prefix = "grails.views.velocity")
public class VelocityProperties {

    public static final String DEFAULT_RESOURCE_LOADER_PATH = "classpath:/views/";
    public static final String DEFAULT_REQUEST_CONTEXT_ATTRIBUTE = "spring";

    public static final String DEFAULT_PREFIX = "";

    public static final String DEFAULT_SUFFIX = ".vm";

    private static final MimeType DEFAULT_CONTENT_TYPE = MimeType.valueOf("text/html");

    private static final Charset DEFAULT_CHARSET = StandardCharsets.UTF_8;

    /**
     * Additional velocity properties.
     */
    private Map<String, String> properties = new HashMap<>();

    /**
     * Prefer file system access for template loading. File system access enables hot
     * detection of template changes.
     */
    private boolean preferFileSystemAccess = true;

    /**
     * Whether to enable template caching.
     */
    private boolean cache;

    /**
     * Content-Type value.
     */
    private MimeType contentType = DEFAULT_CONTENT_TYPE;

    /**
     * Template encoding.
     */
    private Charset charset = DEFAULT_CHARSET;

    /**
     * View names that can be resolved.
     */
    private String [] viewNames;

    /**
     * Whether to check that the templates location exists.
     */
    private boolean checkTemplateLocation = true;

    /**
     * Prefix that gets prepended to view names when building a URL.
     */
    private String prefix = DEFAULT_PREFIX;

    /**
     * Suffix that gets appended to view names when building a URL.
     */
    private String suffix = DEFAULT_SUFFIX;

    /**
     * Template path.
     */
    private String resourceLoaderPath = DEFAULT_RESOURCE_LOADER_PATH;

    /**
     * Name of the RequestContext attribute for all views.
     */
    private String requestContextAttribute = DEFAULT_REQUEST_CONTEXT_ATTRIBUTE;

    /**
     * Whether all request attributes should be added to the model prior to merging with
     * the template.
     */
    private boolean exposeRequestAttributes;

    /**
     * Whether all HttpSession attributes should be added to the model prior to merging
     * with the template.
     */
    private boolean exposeSessionAttributes;

    /**
     * Whether HttpServletRequest attributes are allowed to override (hide) controller
     * generated model attributes of the same name.
     */
    private boolean allowRequestOverride;

    /**
     * Whether to expose a RequestContext for use by Spring's macro library, under the
     * name "springMacroRequestContext".
     */
    private boolean exposeSpringMacroHelpers = true;

    /**
     * Whether HttpSession attributes are allowed to override (hide) controller generated
     * model attributes of the same name.
     */
    private boolean allowSessionOverride;

    private boolean failOnMissingFile = false;
    private boolean registerMessageHelper = false;
    private boolean bindI18nToMessageSource = false;
    private boolean deletePartialAfterMerge = false;

    public void setCheckTemplateLocation(boolean checkTemplateLocation) {
        this.checkTemplateLocation = checkTemplateLocation;
    }

    public boolean isCheckTemplateLocation() {
        return this.checkTemplateLocation;
    }

    public boolean isCache() {
        return this.cache;
    }

    public void setCache(boolean cache) {
        this.cache = cache;
    }

    public MimeType getContentType() {
        if (this.contentType.getCharset() == null) {
            Map<String, String> parameters = new LinkedHashMap<>();
            parameters.put("charset", this.charset.name());
            parameters.putAll(this.contentType.getParameters());
            return new MimeType(this.contentType, parameters);
        }
        return this.contentType;
    }

    public void setContentType(MimeType contentType) {
        this.contentType = contentType;
    }

    public Charset getCharset() {
        return this.charset;
    }

    public String getCharsetName() {
        return (this.charset != null) ? this.charset.name() : null;
    }

    public void setCharset(Charset charset) {
        this.charset = charset;
    }

    public String getResourceLoaderPath() {
        return this.resourceLoaderPath;
    }

    public void setResourceLoaderPath(String resourceLoaderPath) {
        this.resourceLoaderPath = resourceLoaderPath;
    }

    public String[] getViewNames() {
        return this.viewNames;
    }

    public void setViewNames(String[] viewNames) {
        this.viewNames = viewNames;
    }

    public String getRequestContextAttribute() {
        return this.requestContextAttribute;
    }

    public void setRequestContextAttribute(String requestContextAttribute) {
        this.requestContextAttribute = requestContextAttribute;
    }

    public boolean isExposeRequestAttributes() {
        return this.exposeRequestAttributes;
    }

    public void setExposeRequestAttributes(boolean exposeRequestAttributes) {
        this.exposeRequestAttributes = exposeRequestAttributes;
    }

    public boolean isExposeSessionAttributes() {
        return this.exposeSessionAttributes;
    }

    public void setExposeSessionAttributes(boolean exposeSessionAttributes) {
        this.exposeSessionAttributes = exposeSessionAttributes;
    }

    public boolean isAllowRequestOverride() {
        return this.allowRequestOverride;
    }

    public void setAllowRequestOverride(boolean allowRequestOverride) {
        this.allowRequestOverride = allowRequestOverride;
    }

    public boolean isExposeSpringMacroHelpers() {
        return this.exposeSpringMacroHelpers;
    }

    public void setExposeSpringMacroHelpers(boolean exposeSpringMacroHelpers) {
        this.exposeSpringMacroHelpers = exposeSpringMacroHelpers;
    }

    public boolean isAllowSessionOverride() {
        return this.allowSessionOverride;
    }

    public void setAllowSessionOverride(boolean allowSessionOverride) {
        this.allowSessionOverride = allowSessionOverride;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public String getSuffix() {
        return this.suffix;
    }

    public void setSuffix(String suffix) {
        this.suffix = suffix;
    }

    public boolean isFailOnMissingFile() {
        return this.failOnMissingFile;
    }

    public void setFailOnMissingFile(boolean failOnMissingFile) {
        this.failOnMissingFile = failOnMissingFile;
    }

    public boolean isRegisterMessageHelper() {
        return this.registerMessageHelper;
    }

    public void setRegisterMessageHelper(boolean registerMessageHelper) {
        this.registerMessageHelper = registerMessageHelper;
    }

    public boolean isBindI18nToMessageSource() {
        return this.bindI18nToMessageSource;
    }

    public void setBindI18nToMessageSource(boolean bindI18nToMessageSource) {
        this.bindI18nToMessageSource = bindI18nToMessageSource;
    }

    public boolean isDeletePartialAfterMerge() {
        return this.deletePartialAfterMerge;
    }

    public void setDeletePartialAfterMerge(boolean deletePartialAfterMerge) {
        this.deletePartialAfterMerge = deletePartialAfterMerge;
    }

    public Map<String, String> getProperties() {
        return this.properties;
    }

    public void setProperties(Map<String, String> properties) {
        this.properties = properties;
    }

    public boolean isPreferFileSystemAccess() {
        return this.preferFileSystemAccess;
    }

    public void setPreferFileSystemAccess(boolean preferFileSystemAccess) {
        this.preferFileSystemAccess = preferFileSystemAccess;
    }

    public void applyToMvcViewResolver(Object viewResolver) {
        Assert.isInstanceOf(VelocityViewResolver.class, viewResolver,
                () -> "ViewResolver is not an instance of VelocityViewResolver :" + viewResolver);
        VelocityViewResolver resolver = (VelocityViewResolver) viewResolver;
        resolver.setPrefix(getPrefix());
        resolver.setSuffix(getSuffix());
        resolver.setCache(isCache());
        MimeType contentType = getContentType();
        if (contentType != null) {
            resolver.setContentType(contentType.toString());
        }
        resolver.setViewNames(getViewNames());
        resolver.setExposeRequestAttributes(isExposeRequestAttributes());
        resolver.setAllowRequestOverride(isAllowRequestOverride());
        resolver.setAllowSessionOverride(isAllowSessionOverride());
        resolver.setExposeSessionAttributes(isExposeSessionAttributes());
        resolver.setExposeSpringMacroHelpers(isExposeSpringMacroHelpers());
        resolver.setRequestContextAttribute(getRequestContextAttribute());
        // The resolver usually acts as a fallback resolver (e.g. like a
        // InternalResourceViewResolver) so it needs to have low precedence
        resolver.setOrder(Ordered.LOWEST_PRECEDENCE - 5);
    }

}
