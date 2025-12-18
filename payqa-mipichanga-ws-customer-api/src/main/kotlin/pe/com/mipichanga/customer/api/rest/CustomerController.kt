package pe.com.mipichanga.customer.api.rest

import dev.payqa.scaffolding.apicrud.design.rest.rr.response.spring.ResponseEntityAccepted
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import pe.com.mipichanga.customer.api.facade.CustomerFacade
import pe.com.mipichanga.customer.domain.models.CustomerModel
import pe.com.mipichanga.customer.domain.rr.request.CustomerRegisterRequest
import pe.com.mipichanga.customer.domain.rr.request.CustomerUpdateRequest

@RestController
@RequestMapping("/api")
open class CustomerController(
    private val customerFacade: CustomerFacade
) {

    companion object {
        private val log = LoggerFactory.getLogger(CustomerController::class.java.simpleName)
    }

    @GetMapping("/{id}")
    fun findById(@PathVariable id: Int): ResponseEntity<CustomerModel> {
        log.info("Method findById in CustomerController. [id=$id]")
        val customer = customerFacade.findById(id)
        log.info("Method findById in CustomerController. [response=$customer]")
        return ResponseEntity.ok(customer)
    }

    @GetMapping("/user/{user-id}")
    fun findByUserId(@PathVariable("user-id") userId: Int): ResponseEntity<CustomerModel> {
        log.info("Method findByUserId in CustomerController. [userId=$userId]")
        val customer = customerFacade.findByUserId(userId)
        log.info("Method findByUserId in CustomerController. [response=$customer]")
        return ResponseEntity.ok(customer)
    }

    @GetMapping("/email/{email}")
    fun findByEmail(@PathVariable email: String): ResponseEntity<CustomerModel> {
        log.info("Method findByEmail in CustomerController. [email=$email]")
        val customer = customerFacade.findByEmail(email)
        log.info("Method findByEmail in CustomerController. [response=$customer]")
        return ResponseEntity.ok(customer)
    }

    @PostMapping
    fun register(@RequestBody request: CustomerRegisterRequest): ResponseEntity<CustomerModel> {
        log.info("Method register in CustomerController. [request=$request]")
        val customer = customerFacade.register(request)
        log.info("Method register in CustomerController. [response=$customer]")
        return ResponseEntity.ok(customer)
    }

    @PutMapping
    fun update(@RequestBody request: CustomerUpdateRequest): ResponseEntity<CustomerModel> {
        log.info("Method update in CustomerController. [request=$request]")
        val customer = customerFacade.update(request)
        log.info("Method update in CustomerController. [response=$customer]")
        return ResponseEntity.ok(customer)
    }

    @PatchMapping("/reset/notifications/customer/{id}")
    fun resetNotifications(@PathVariable id: Int): ResponseEntityAccepted {
        log.info("Method resetNotifications in CustomerController. [id=$id]")
        customerFacade.resetNotifications(id)
        log.info("Method resetNotifications in UserController. [OK]")
        return ResponseEntityAccepted.build()
    }

}