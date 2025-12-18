package pe.com.mipichanga.customer.service.internal

import dev.payqa.scaffolding.apicrud.data.enums.DataErrorEnum
import dev.payqa.scaffolding.apicrud.data.exceptions.DataException
import org.springframework.stereotype.Service
import pe.com.mipichanga.customer.domain.common.properties.MessagesProperties
import pe.com.mipichanga.customer.domain.models.CustomerModel
import pe.com.mipichanga.customer.infrastructure.persistence.jpa.mapper.CustomerModelMapper
import pe.com.mipichanga.customer.infrastructure.persistence.jpa.repositories.CustomerJpaRepository
import pe.com.mipichanga.customer.service.CustomerService
import pe.com.mipichanga.security.domain.common.enums.DocumentType

@Service
open class DefaultCustomerService(
    private val customerRepository: CustomerJpaRepository
) : CustomerService {

    override fun findById(id: Int): CustomerModel =
        CustomerModelMapper.inverseMap(
            with(customerRepository.findById(id)) {
                if (!isPresent)
                    throw DataException(
                        DataErrorEnum.NOT_FOUND,
                        MessagesProperties.customerNotFoundId(id)
                    )
                get()
            }
        )

    override fun findByUserId(userId: Int): CustomerModel =
        CustomerModelMapper.inverseMap(
            with(customerRepository.findByUserId(userId)) {
                if (!isPresent)
                    throw DataException(
                        DataErrorEnum.NOT_FOUND,
                        MessagesProperties.customerNotFoundUserId(userId)
                    )
                get()
            }
        )

    override fun findByEmail(email: String): CustomerModel =
        CustomerModelMapper.inverseMap(
            customerRepository.findById(
                customerRepository.findIdByEmail(email)
            ).get()
        )

    override fun register(customer: CustomerModel): CustomerModel =
        CustomerModelMapper.inverseMap(
            when (customerRepository.existsByMobilePhone(customer.mobilePhone)) {
                false -> {
                    customer.documentType?.let { documentType ->
                        customer.documentNumber?.let { documentNumber ->
                            if (
                                customerRepository.existsByDocumentTypeAndDocumentNumber(
                                    documentType,
                                    documentNumber
                                )
                            ) {
                                throw DataException(
                                    DataErrorEnum.INVALID_OPERATION,
                                    MessagesProperties.customerRegisterAlreadyExistsDocument(
                                        DocumentType.fromValue(documentType).description,
                                        documentNumber
                                    )
                                )
                            }
                        }
                    }
                    customerRepository.saveAndFlush(
                        CustomerModelMapper.map(customer)
                    )
                }
                true -> throw DataException(
                    DataErrorEnum.INVALID_OPERATION,
                    MessagesProperties.customerRegisterAlreadyExistsPhone(customer.mobilePhone!!)
                )
            }
        )

    override fun update(customer: CustomerModel): CustomerModel =
        CustomerModelMapper.inverseMap(
            when (customerRepository.existsByMobilePhoneAndIdIsNot(customer.mobilePhone, customer.id)) {
                true -> throw DataException(
                    DataErrorEnum.INVALID_OPERATION,
                    MessagesProperties.customerUpdateAlreadyExistsPhone(customer.mobilePhone!!)
                )
                false -> {
                    when (
                        customerRepository.existsByDocumentTypeAndDocumentNumberAndIdIsNot(
                            customer.documentType,
                            customer.documentNumber,
                            customer.id
                        )
                    ) {
                        true -> throw DataException(
                            DataErrorEnum.INVALID_OPERATION,
                            MessagesProperties.customerUpdateAlreadyExistsDocument(
                                DocumentType.fromValue(customer.documentType!!).description,
                                customer.documentNumber!!
                            )
                        )
                        false -> customerRepository.saveAndFlush(
                            CustomerModelMapper.map(customer)
                        )
                    }
                }
            }
        )

    override fun resetNotifications(id: Int) {
        if (customerRepository.resetNotifications(id) != 1)
            throw DataException(
                DataErrorEnum.INVALID_OPERATION,
                "Some error ocurred while reset notifications, please check log"
            )
    }

    override fun assignUser(id: Int, userId: Int) {
        if (customerRepository.setUser(id, userId) != 1)
            throw DataException(
                DataErrorEnum.INVALID_OPERATION,
                "Some error occurred while assign user to customer, please check log"
            )
    }

}