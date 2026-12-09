[![Main branch build status](https://github.com/graceframework/grace-views/workflows/Grace%20CI/badge.svg?style=flat)](https://github.com/graceframework/grace-views/actions?query=workflow%3A%Grace+CI%22)
[![Apache 2.0 license](https://img.shields.io/badge/License-APACHE%202.0-green.svg?logo=APACHE&style=flat)](https://opensource.org/licenses/Apache-2.0)
[![Latest version on Maven Central](https://img.shields.io/maven-central/v/org.graceframework.views/grace-views-core.svg?label=Maven%20Central&logo=apache-maven&style=flat)](https://search.maven.org/search?q=g:org.graceframework.views)
[![Grace Document](https://img.shields.io/badge/Grace_Document-latest-blue?style=flat&logo=asciidoctor&logoColor=E40046&labelColor=ffffff&color=f49b06)](https://graceframework.org/grace-views/latest/)
[![Grace on X](https://img.shields.io/twitter/follow/graceframework?style=social)](https://x.com/graceframework)

[![Groovy Version](https://img.shields.io/badge/Groovy-5.0-blue?style=flat&color=4298b8)](https://groovy-lang.org/releasenotes/groovy-5.0.html)
[![Grace Version](https://img.shields.io/badge/Grace-2025.0-blue?style=flat&color=f49b06)](https://github.com/graceframework/grace-framework/releases/tag/v2025.0.0-M3)
[![Spring Boot Version](https://img.shields.io/badge/Spring_Boot-4.0-blue?style=flat&color=6db33f)](https://github.com/spring-projects/spring-boot/releases/tag/v4.0.10)

# Grace Views

Grace Views provides additional view technologies to [Grace Framework](https://github.com/graceframework/grace-framework), including JSON and Markup views.

* JSON views allow rendering of JSON responses using Groovy's [StreamingJsonBuilder](https://docs.groovy-lang.org/latest/html/documentation/#_streamingjsonbuilder).

* Markup views allow rendering of XML responses using Groovy's [MarkupTemplateEngine](https://docs.groovy-lang.org/latest/html/documentation/#_the_markuptemplateengine).

Spring Boot includes auto-configuration support for the following [templating engines](https://docs.spring.io/spring-boot/4.0/reference/web/servlet.html#web.servlet.spring-mvc.template-engines):

* [FreeMarker](https://freemarker.apache.org/)

* [Groovy Markup](https://groovy-lang.org/templating.html#_the_markuptemplateengine)

* [Handlebars](https://handlebarsjava.dev)

* [Pebble Templates](https://pebbletemplates.io)

* [Thymeleaf](https://www.thymeleaf.org/)

* [Mustache](https://mustache.github.io/)

Grace Views also provides support for these template engines, but easy to use them in Grace applications in development,

When you use one of these templating engines with the default configuration, your templates are picked up automatically from `app/views`.


## Ducumentation

* [8.0.x](https://graceframework.org/grace-views/8.0.x/)

## Versions

To make it easier for users to use and upgrade, Plugin adopts a version policy consistent with the [Grace Framework](https://github.com/graceframework/grace-framework).

| Plugin Version | Grace Version |
|----------------|---------------|
| 8.0.x          | 2025.0.x      |
| 7.2.x          | 2024.2.x      |
| 7.1.x          | 2024.1.x      |
| 7.0.x          | 2024.0.x      |
| 6.3.x          | 2023.3.x      |
| 6.2.x          | 2023.2.x      |
| 6.1.x          | 2023.1.x      |
| 6.0.x          | 2023.0.x      |
| 5.2.x          | 2022.2.x      |
| 5.1.x          | 2022.1.x      |
| 5.0.x          | 2022.0.x      |

## Links

- [Grace Framework](https://github.com/graceframework/grace-framework)
- [Grace Plugins](https://github.com/grace-plugins)
