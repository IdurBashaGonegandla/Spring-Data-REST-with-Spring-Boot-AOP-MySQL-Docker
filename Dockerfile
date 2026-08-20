FROM openjdk:28-ea-oraclelinux9

ADD target/rest-demo.jar /rest-demo.jar

ENTRYPOINT ["java", "-jar", "/rest-demo.jar"]