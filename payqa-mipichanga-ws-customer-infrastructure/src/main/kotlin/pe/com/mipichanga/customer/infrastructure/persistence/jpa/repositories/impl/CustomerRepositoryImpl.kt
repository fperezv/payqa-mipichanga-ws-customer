package pe.com.mipichanga.customer.infrastructure.persistence.jpa.repositories.impl

import org.springframework.stereotype.Repository
import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import pe.com.mipichanga.customer.infrastructure.persistence.jpa.repositories.CustomerRepository
import pe.com.mipichanga.customer.infrastructure.persistence.properties.QueriesProperties
import javax.persistence.EntityManager
import javax.persistence.NoResultException

@Repository
open class CustomerRepositoryImpl(
    private val manager: EntityManager,
    private val queries: QueriesProperties
) : CustomerRepository {

    override fun findIdByEmail(email: String): Int =
        try {
            manager.createNativeQuery(queries.customerFindIdByEmail)
                .setParameter(1, email)
                .singleResult as Int
        } catch (exception: NoResultException) {
            throw DataException(DataErrorEnum.NOT_FOUND, "Customer with email $email cannot be found")
        }

    override fun resetNotifications(id: Int): Int =
        manager.createNamedQuery("Customer.ResetNotifications")
            .setParameter(1, id)
            .executeUpdate()

    override fun setUser(id: Int, userId: Int): Int =
        manager.createNativeQuery(queries.customerSetUser)
            .setParameter(1, userId)
            .setParameter(2, id)
            .executeUpdate()

}