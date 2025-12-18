package pe.com.mipichanga.customer.service

import pe.com.mipichanga.customer.domain.models.CustomerModel

interface CustomerService {

    fun findById(id: Int): CustomerModel

    fun findByUserId(userId: Int): CustomerModel

    fun findByEmail(email: String): CustomerModel

    fun register(customer: CustomerModel): CustomerModel

    fun update(customer: CustomerModel): CustomerModel

    fun resetNotifications(id: Int)

    fun assignUser(id: Int, userId: Int)

}