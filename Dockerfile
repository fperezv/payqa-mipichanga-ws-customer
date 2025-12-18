FROM adoptopenjdk/openjdk11

MAINTAINER Fabian Perez <fperezv@payqa.dev>

ADD payqa-mipichanga-ws-customer-api/target/payqa-mipichanga-ws-customer.jar payqa-mipichanga-ws-customer.jar

ENTRYPOINT ["java", "-jar", "payqa-mipichanga-ws-customer.jar"]