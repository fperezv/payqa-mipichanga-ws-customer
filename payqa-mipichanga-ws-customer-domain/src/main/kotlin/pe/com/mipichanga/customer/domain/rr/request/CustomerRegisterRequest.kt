package pe.com.mipichanga.customer.domain.rr.request

data class CustomerRegisterRequest(

    var email: String? = null,
    var password: String? = null,
    var name: String? = null,
    var lastName: String? = null,
    var mobilePhone: String? = null,
    var documentType: Int? = null,
    var documentNumber: String? = null,
    var bornDate: String? = null,
    var gender: String? = null

) {

    object Fields {
        const val email = "email"
        const val password = "password"
        const val name = "name"
        const val lastName = "lastName"
        const val mobilePhone = "mobilePhone"
        const val documentType = "documentType"
        const val documentNumber = "documentNumber"
        const val bornDate = "bornDate"
        const val gender = "gender"
    }

}