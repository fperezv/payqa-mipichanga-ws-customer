package pe.com.mipichanga.customer.domain.common.enums

enum class Gender(val value: String, val description: String) {

    FEMALE("F", "Femenino"),
    MALE("M", "Masculino"),
    OTHER("O", "Otro");

    companion object {
        fun fromValue(value: String): Gender = values().first { it.value == value }
    }

}