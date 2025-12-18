package pe.com.mipichanga.customer.infrastructure.persistence.properties

import org.springframework.beans.factory.annotation.Value
import org.springframework.context.annotation.PropertySource
import org.springframework.stereotype.Component

@PropertySource("classpath:queries.properties")
@Component
open class QueriesProperties(

        @Value("\${customer.setUser}")
        val customerSetUser: String,

        @Value("\${customer.findIdByEmail}")
        val customerFindIdByEmail:String

)