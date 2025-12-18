package pe.com.mipichanga.customer.api.facade.internal

import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import pe.com.mipichanga.customer.api.facade.CustomerFacade
import pe.com.mipichanga.customer.domain.models.CustomerModel
import pe.com.mipichanga.customer.domain.rr.request.CustomerRegisterRequest
import pe.com.mipichanga.customer.domain.rr.request.CustomerUpdateRequest
import pe.com.mipichanga.customer.domain.rr.request.assembler.CustomerRegisterRequestAssembler
import pe.com.mipichanga.customer.domain.rr.request.assembler.CustomerUpdateRequestAssembler
import pe.com.mipichanga.customer.infrastructure.communication.rest.client.UserSecurityRetrofitClient
import pe.com.mipichanga.customer.service.CustomerService
import pe.com.mipichanga.security.domain.models.UserModel
import pe.com.mipichanga.security.domain.rr.request.user.UserRequestCodeRequest
import pe.com.mipichanga.security.domain.rr.request.user.assembler.UserRegisterRequestAssembler
import pe.com.mipichanga.security.domain.rr.request.user.assembler.UserRequestCodeRequestAssembler
import pe.com.mipichanga.security.domain.rr.request.user.assembler.UserUpdateRequestAssembler

@Service
open class DefaultCustomerFacade(
    private val customerService: CustomerService,
    private val userSecurityClient: UserSecurityRetrofitClient
) : CustomerFacade {

    companion object {
        private val log = LoggerFactory.getLogger(CustomerFacade::class.java.simpleName)
    }

    override fun findById(id: Int): CustomerModel {
        log.info("Method findById in CustomerFacade. [id=$id]")

        val customer = customerService.findById(id)
        customer.user = userSecurityClient.findById(customer.user!!.id)

        log.info("Method findById in CustomerFacade. [customer=$customer]")

        return customer
    }

    override fun findByUserId(userId: Int): CustomerModel {
        log.info("Method findByUserId in CustomerFacade. [userId=$userId]")
        val customer = customerService.findByUserId(userId)
        log.info("Method findByUserId in CustomerFacade. [customer=$customer]")
        return customer
    }

    override fun findByEmail(email: String): CustomerModel {
        log.info("Method findByEmail in CustomerFacade. [email=$email]")
        val customer = customerService.findByEmail(email)
        log.info("Method findByEmail in CustomerFacade. [customer=$customer]")
        return customer
    }

    @Transactional
    override fun register(request: CustomerRegisterRequest): CustomerModel {
        log.info("Method register in CustomerFacade. [request=$request]")

        val customerInformation: CustomerModel = CustomerRegisterRequestAssembler.toModel(request)

        // Register as user
        val user: UserModel = userSecurityClient.register(
            UserRegisterRequestAssembler.fromModel(customerInformation.user!!, true)
        )

        // Joining values between user and customer
        customerInformation.user = user

        // Register as customer
        val customer = customerService.register(customerInformation)

        // Assign value to return
        customer.user = user

        // Send authorizer code
        userSecurityClient.requestCode(user.id)

        log.info("Method register in CustomerFacade. [customer=$customer]")

        return customer
    }

    @Transactional
    override fun update(request: CustomerUpdateRequest): CustomerModel {
        log.info("Method update in CustomerFacade. [request=$request]")

        val customerInformation: CustomerModel = CustomerUpdateRequestAssembler.toModel(request)

        // Check if userId corresponds to entered customer
        customerService.findByUserId(customerInformation.user!!.id)

        // Update user information
        val user: UserModel = userSecurityClient.update(
            UserUpdateRequestAssembler.fromModel(customerInformation.user!!, true)
        )

        // Joining values between user and customer
        customerInformation.user = user

        // Update customer information
        val customer = customerService.update(customerInformation)

        // Assign value to return
        customer.user = user

        log.info("Method update in CustomerFacade. [customer=$customer]")

        return customer
    }

    @Transactional
    override fun resetNotifications(id: Int) {
        log.info("Method resetNotifications in CustomerFacade. [id=$id]")
        customerService.resetNotifications(id)
    }

}