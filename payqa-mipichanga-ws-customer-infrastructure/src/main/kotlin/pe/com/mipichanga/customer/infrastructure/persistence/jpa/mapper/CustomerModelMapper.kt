package pe.com.mipichanga.customer.infrastructure.persistence.jpa.mapper

import dev.payqa.scaffolding.apicrud.design.models.mapper.ModelMapper
import pe.com.mipichanga.customer.domain.common.enums.Gender
import pe.com.mipichanga.customer.domain.models.CustomerModel
import pe.com.mipichanga.customer.infrastructure.persistence.jpa.entities.CustomerEntity
import pe.com.mipichanga.security.domain.models.UserModel

object CustomerModelMapper : ModelMapper<CustomerModel, CustomerEntity>() {

    override fun map(input: CustomerModel): CustomerEntity =
        with(input) {
            CustomerEntity(
                id = id,
                userId = if (user == null) null else user!!.id,
                name = name,
                lastName = lastName,
                mobilePhone = mobilePhone,
                documentType = documentType,
                documentNumber = documentNumber,
                bornDate = bornDate,
                gender = gender,
                createDate = createDate,
                updateDate = updateDate
            )
        }

    override fun inverseMap(input: CustomerEntity): CustomerModel =
        with(input) {
            CustomerModel(
                id = id,
                user = if (userId == null) null else UserModel(id = userId!!),
                name = name,
                lastName = lastName,
                mobilePhone = mobilePhone,
                documentType = documentType,
                documentNumber = documentNumber,
                bornDate = bornDate,
                gender = gender ?: Gender.OTHER.value,
                createDate = createDate,
                updateDate = updateDate
            )
        }

}