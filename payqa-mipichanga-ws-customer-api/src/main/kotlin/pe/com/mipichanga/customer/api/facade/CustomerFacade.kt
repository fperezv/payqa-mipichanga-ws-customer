package pe.com.mipichanga.customer.api.facade

import pe.com.mipichanga.customer.domain.models.CustomerModel
import pe.com.mipichanga.customer.domain.rr.request.CustomerRegisterRequest
import pe.com.mipichanga.customer.domain.rr.request.CustomerUpdateRequest

interface CustomerFacade {

    fun findById(id: Int): CustomerModel

    fun findByUserId(userId: Int): CustomerModel

    fun findByEmail(email: String): CustomerModel

    fun register(request: CustomerRegisterRequest): CustomerModel

    fun update(request: CustomerUpdateRequest): CustomerModel

    fun resetNotifications(id: Int)

}