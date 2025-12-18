package pe.com.mipichanga.customer.domain.common.properties

import dev.payqa.scaffolding.utils.common.FunctionUtils
import java.util.*

object MessagesProperties {

    private val bundle = ResourceBundle.getBundle("messages")

    fun customerNotFoundId(id: Int): String =
        FunctionUtils.format(bundle.getString("customer.notFoundId"), id)

    fun customerNotFoundUserId(userId: Int): String =
        FunctionUtils.format(bundle.getString("customer.notFoundUserId"), userId)

    fun customerRegisterAlreadyExistsDocument(documentType: String, documentNumber: String): String =
        FunctionUtils.format(bundle.getString("customer.register.alreadyExistsDocument"), documentType, documentNumber)

    fun customerRegisterAlreadyExistsPhone(phone: String): String =
        FunctionUtils.format(bundle.getString("customer.register.alreadyExistsPhone"), phone)

    fun customerUpdateAlreadyExistsDocument(documentType: String, documentNumber: String): String =
        FunctionUtils.format(bundle.getString("customer.update.alreadyExistsDocument"), documentType, documentNumber)

    fun customerUpdateAlreadyExistsPhone(phone: String): String =
        FunctionUtils.format(bundle.getString("customer.update.alreadyExistsPhone"), phone)

}