plugins {
    kotlin("jvm") version "2.2.21"
    kotlin("plugin.spring") version "2.2.21"
    id("org.springframework.boot") version "3.5.8"
    id("io.spring.dependency-management") version "1.1.7"
    id("org.graalvm.buildtools.native") version "0.11.3"
}

group = "cn.nanosecond"
version = "1.0.0"
description = "learning-spring-ai"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

dependencyManagement {
    imports {
        mavenBom("org.springframework.cloud:spring-cloud-dependencies:2025.0.0")
        // spring ai bom
        mavenBom("org.springframework.ai:spring-ai-bom:1.1.2")
        mavenBom("com.alibaba.cloud.ai:spring-ai-alibaba-bom:1.1.0.0-RC1")
    }
}

dependencies {
    // kotlin
    implementation("org.jetbrains.kotlin:kotlin-reflect")

    // spring
    // https://spring.io/projects/spring-boot#learn
    implementation("org.springframework.boot:spring-boot-starter")
    implementation("org.springframework.boot:spring-boot-starter-web")

    // spring ai
    // https://github.com/spring-projects/spring-ai
    implementation("org.springframework.ai:spring-ai-openai")
    implementation("org.springframework.ai:spring-ai-starter-model-deepseek")
//    implementation("org.springframework.ai:spring-ai-starter-model-openai")
    // ollama
    implementation("org.springframework.ai:spring-ai-starter-model-ollama")
    implementation("org.springframework.ai:spring-ai-autoconfigure-model-chat-memory")

    // spring-ai-alibaba
    // https://mvnrepository.com/artifact/com.alibaba.cloud.ai/spring-ai-alibaba-starter-memory-redis
    implementation("com.alibaba.cloud.ai:spring-ai-alibaba-starter-memory-redis:1.1.0.0-RC1")
    // redis
    implementation("redis.clients:jedis:7.1.0")

    // 阿里百炼平台
    // https://github.com/alibaba/spring-ai-alibaba
    implementation("com.alibaba.cloud.ai:spring-ai-alibaba-starter-dashscope:1.1.0.0-RC1")
    // https://github.com/dashscope/dashscope-sdk-java
    implementation("com.alibaba:dashscope-sdk-java:2.22.3") {
        exclude(group = "org.slf4j", module = "slf4j-simple")
    }
    // db memory
    implementation("org.springframework.ai:spring-ai-starter-model-chat-memory-repository-jdbc")

    // mcp client
    // https://github.com/spring-projects/spring-ai
    // 支持 sse和stdio
    implementation("org.springframework.ai:spring-ai-starter-mcp-client-webflux")
    // 只支持 stdio
    // implementation("org.springframework.ai:spring-ai-starter-mcp-client")

    // db
    implementation("org.springframework.boot:spring-boot-starter-jdbc")
    // https://mvnrepository.com/artifact/com.mysql/mysql-connector-j
    runtimeOnly("com.mysql:mysql-connector-j:8.4.0")
    // mybatisplus
    implementation("com.baomidou:mybatis-plus-spring-boot3-starter:3.5.14")
    implementation("com.baomidou:mybatis-plus-jsqlparser:3.5.14")

    // json
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin")
    // 支持 java.time.Instant类型的字段
    implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310:2.20.1")

    // test
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
