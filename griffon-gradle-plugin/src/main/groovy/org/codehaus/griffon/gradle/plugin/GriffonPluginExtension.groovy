package org.codehaus.griffon.gradle.plugin

import org.gradle.api.provider.Property

interface GriffonPluginExtension {
    Property<String> getGroovyVersion()
    Property<String> getGriffonVersion()
    Property<String> getLog4jVersion()
    Property<String> getSlf4jReload4jVersion()
    Property<String> getReload4jVersion()
    Property<String> getSlf4jVersion()

    /** Bytecode (release) gerado para o app. Padrão: 17. */
    Property<Integer> getJavaVersion()

    /** JDK usado só para compilar (ex.: 27). Vazio = JVM que roda o Gradle. */
    Property<Integer> getCompilerToolchainVersion()

    /** log.xxx(..) envolvido em if (log.isXxxEnabled()), como a CLI do Griffon. Padrão: true. */
    Property<Boolean> getLoggingInjection()

    /** Métodos/closures de controller executados fora da UI thread, como a CLI do Griffon. Padrão: true. */
    Property<Boolean> getThreadingInjection()
}
