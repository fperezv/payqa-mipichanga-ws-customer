package pe.com.mipichanga.customer.api

import org.springframework.boot.SpringApplication
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.autoconfigure.domain.EntityScan
import org.springframework.context.annotation.ComponentScan
import org.springframework.data.jpa.repository.config.EnableJpaAuditing
import org.springframework.data.jpa.repository.config.EnableJpaRepositories

@EntityScan(basePackages = ["pe.com.mipichanga.customer.infrastructure.persistence.jpa.entities"])
@EnableJpaRepositories(basePackages = ["pe.com.mipichanga.customer.infrastructure.persistence.jpa.repositories"])
@ComponentScan(
    basePackages = [
        "pe.com.mipichanga.customer",
        "dev.payqa.scaffolding.apicrud.design.rest"
    ]
)
@EnableJpaAuditing
@SpringBootApplication(scanBasePackages = ["pe.com.mipichanga.customer"])
class CustomerApplication

fun main(args: Array<String>) {
    SpringApplication.run(CustomerApplication::class.java, *args)
}