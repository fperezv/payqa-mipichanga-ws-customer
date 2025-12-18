package pe.com.mipichanga.customer.domain.rr.request.assembler

import dev.payqa.scaffolding.apicrud.data.exceptions.ValidationException
import dev.payqa.scaffolding.utils.common.DateUtils
import dev.payqa.scaffolding.utils.common.FunctionUtils
import dev.payqa.scaffolding.utils.common.enums.DateFormat
import pe.com.mipichanga.customer.domain.models.CustomerModel
import pe.com.mipichanga.customer.domain.rr.request.CustomerRegisterRequest
import pe.com.mipichanga.customer.domain.rr.request.CustomerUpdateRequest
import pe.com.mipichanga.security.domain.models.UserModel

object CustomerRegisterRequestAssembler {

    @JvmStatic
    fun toModel(request: CustomerRegisterRequest): CustomerModel {
        ValidationException.checkNotEmpty(request.email, CustomerRegisterRequest::email.name)
        ValidationException.checkNotEmpty(request.password, CustomerRegisterRequest.Fields.password)
        ValidationException.checkNotEmpty(request.name, CustomerRegisterRequest.Fields.name)
        ValidationException.checkNotEmpty(request.lastName, CustomerRegisterRequest.Fields.lastName)
        ValidationException.checkNotEmpty(request.mobilePhone, CustomerRegisterRequest.Fields.mobilePhone)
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
            user = UserModel(
                email = request.email!!,
                password = request.password!!,
                name = "${request.name} ${request.lastName}",
                mobilePhone = request.mobilePhone!!,
                documentType = request.documentType,
                documentNumber = request.documentNumber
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