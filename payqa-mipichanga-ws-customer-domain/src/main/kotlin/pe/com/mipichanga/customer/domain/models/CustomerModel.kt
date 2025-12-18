package pe.com.mipichanga.customer.domain.models

import dev.payqa.scaffolding.apicrud.design.models.Model
import pe.com.mipichanga.customer.domain.common.enums.Gender
import pe.com.mipichanga.security.domain.models.UserModel
import java.util.*

data class CustomerModel(

    var id: Int = 0,
    var user: UserModel? = null,
    var name: String = "",
    var lastName: String? = null,
    var mobilePhone: String? = null,
    var documentType: Int? = null,
    var documentNumber: String? = null,
    var bornDate: Date? = null,
    var gender: String = Gender.OTHER.value,
    var createDate: Date? = null,
    var updateDate: Date? = null

) : Model()