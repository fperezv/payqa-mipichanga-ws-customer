package pe.com.mipichanga.customer.domain.rr.request.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import dev.payqa.scaffolding.utils.common.DateUtils
import dev.payqa.scaffolding.utils.common.FunctionUtils
import dev.payqa.scaffolding.utils.common.enums.DateFormat
import pe.com.mipichanga.customer.domain.common.enums.Gender
import pe.com.mipichanga.customer.domain.models.CustomerModel
import pe.com.mipichanga.customer.domain.rr.request.CustomerUpdateRequest
import pe.com.mipichanga.security.domain.common.enums.DocumentType
import pe.com.mipichanga.security.domain.models.UserModel

object CustomerUpdateRequestAssembler {

    @JvmStatic
    fun toModel(request: CustomerUpdateRequest): CustomerModel {
        ValidationException.checkNotNull(request.id, CustomerUpdateRequest.Fields.id)
        ValidationException.checkNotNull(request.userId, CustomerUpdateRequest.Fields.userId)
        ValidationException.checkNotEmpty(request.email, CustomerUpdateRequest.Fields.email)
        ValidationException.checkNotEmpty(request.name, CustomerUpdateRequest.Fields.name)
        ValidationException.checkNotEmpty(request.lastName, CustomerUpdateRequest.Fields.lastName)
        ValidationException.checkNotEmpty(request.mobilePhone, CustomerUpdateRequest.Fields.mobilePhone)
        request.documentType?.let { documentType ->
            ValidationException.checkTrue(
                FunctionUtils.areIn(documentType, 1, 2, 3),
                "Invalid value for [documentType], it must between 1 and 3."
            )
        }
        ValidationException.checkNotEmpty(request.gender, CustomerUpdateRequest.Fields.gender)
        ValidationException.checkTrue(
            FunctionUtils.areIn(request.gender, "M", "F", "O"),
            "Invalid value for [gender], it must be M, F or O."
        )

        return CustomerModel(
            id = request.id!!,
            user = UserModel(
                id = request.userId!!,
                email = request.email!!,
                name = "${request.name} ${request.lastName}",
                mobilePhone = request.mobilePhone!!,
                documentType = request.documentType,
                documentNumber = request.documentNumber?.takeIf { it.trim().isNotEmpty() }
            ),
            name = request.name!!,
            lastName = request.lastName!!,
            mobilePhone = request.mobilePhone!!,
            documentType = request.documentType,
            documentNumber = request.documentNumber?.takeIf { it.trim().isNotEmpty() },
            bornDate = request.bornDate?.let { bornDate -> DateUtils.parse(bornDate, DateFormat.ENGLISH_DATE) },
            gender = request.gender!!
        )
    }

}