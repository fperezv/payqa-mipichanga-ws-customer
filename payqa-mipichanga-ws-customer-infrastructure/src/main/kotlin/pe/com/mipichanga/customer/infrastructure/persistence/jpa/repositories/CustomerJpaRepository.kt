package pe.com.mipichanga.customer.infrastructure.persistence.jpa.repositories

import org.springframework.data.jpa.repository.JpaRepository
import pe.com.mipichanga.customer.infrastructure.persistence.jpa.entities.CustomerEntity
import java.util.*

interface CustomerJpaRepository : JpaRepository<CustomerEntity, Int>, CustomerRepository {

    fun existsByMobilePhone(mobilePhone: String?): Boolean

    fun findByUserId(userId: Int): Optional<CustomerEntity>

    fun existsByDocumentTypeAndDocumentNumber(documentType: Int?, documentNumber: String?): Boolean

    fun existsByMobilePhoneAndIdIsNot(mobilePhone: String?, id: Int): Boolean

    fun existsByDocumentTypeAndDocumentNumberAndIdIsNot(documentType: Int?, documentNumber: String?, id: Int): Boolean

}