# juc-usecase

Java 并发（JUC）用例集合，基于 Spring Boot + Maven 构建。

## 技术栈

- JDK 21
- Spring Boot 4.2.1（Spring MVC / Tomcat）
- Maven 3.10.2（通过 Maven Wrapper 使用，无需本机安装 Maven）

## 常用命令

Windows（PowerShell / CMD）：

```powershell
.\mvnw.cmd test          # 运行测试
.\mvnw.cmd spring-boot:run   # 启动应用
.\mvnw.cmd clean package     # 打包
```

macOS / Linux：

```bash
./mvnw test
./mvnw spring-boot:run
./mvnw clean package
```

也可以通过 IDE 直接运行 `com.jackdaw.jucusecase.JucUsecaseApplication`。

## 目录结构

```
juc-usecase
├── pom.xml
├── mvnw / mvnw.cmd
├── .mvn/wrapper/maven-wrapper.properties
└── src
    ├── main
    │   ├── java/com/jackdaw/jucusecase/JucUsecaseApplication.java
    │   └── resources/application.properties
    └── test
        └── java/com/jackdaw/jucusecase/JucUsecaseApplicationTests.java
```

> 需要本机已安装 JDK 21（`JAVA_HOME` 指向 JDK 21）。
