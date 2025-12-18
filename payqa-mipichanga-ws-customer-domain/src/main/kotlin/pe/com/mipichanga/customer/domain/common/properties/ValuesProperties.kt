package pe.com.mipichanga.customer.domain.common.properties

import java.util.*

object ValuesProperties {

    private val bundle = ResourceBundle.getBundle("values")

    val genderFemaleValue: String = bundle.getString("gender.female.value")
    val genderFemaleDescription: String = bundle.getString("gender.female.description")
    val genderMaleValue: String = bundle.getString("gender.male.value")
    val genderMaleDescription: String = bundle.getString("gender.male.description")
    val genderOtherValue: String = bundle.getString("gender.other.value")
    val genderOtherDescription: String = bundle.getString("gender.other.description")
    val documentTypeNationalIdentificationDocumentValue: String =
        bundle.getString("documentType.nationalIdentificationDocument.value")
    val documentTypeNationalIdentificationDocumentDescription: String =
        bundle.getString("documentType.nationalIdentificationDocument.description")
    val documentTypeForeignLicenseValue: String = bundle.getString("documentType.foreignLicense.value")
    val documentTypeForeignLicenseDescription: String = bundle.getString("documentType.foreignLicense.description")
    val documentTypePassportValue: String = bundle.getString("documentType.passport.value")
    val documentTypePassportDescription: String = bundle.getString("documentType.passport.description")

}