package pe.com.mipichanga.customer.api.config

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import pe.com.mipichanga.customer.infrastructure.communication.rest.client.UserSecurityRetrofitClient

@Configuration
open class BeanConfiguration(
    @Value("\${backend.security.url}") private val backendSecurityUrl: String
) {

    @Bean
    fun userSecurityRetrofitClient(): UserSecurityRetrofitClient =
        UserSecurityRetrofitClient(backendSecurityUrl)

}