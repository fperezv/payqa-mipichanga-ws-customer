package pe.com.mipichanga.customer.infrastructure.communication.rest.client

import dev.payqa.scaffolding.apicrud.communication.retrofit.RetrofitCallback
import dev.payqa.scaffolding.apicrud.communication.retrofit.RetrofitClient
import dev.payqa.scaffolding.apicrud.communication.retrofit.RxObserver
import dev.payqa.scaffolding.apicrud.design.exceptions.ApiException
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import pe.com.mipichanga.customer.infrastructure.communication.rest.api.SecurityApi
import pe.com.mipichanga.security.domain.models.UserModel
import pe.com.mipichanga.security.domain.rr.request.user.UserRegisterRequest
import pe.com.mipichanga.security.domain.rr.request.user.UserUpdateRequest

open class UserSecurityRetrofitClient(
    baseurl: String
) : RetrofitClient<SecurityApi.User>(baseurl) {

    companion object {
        private val log = LoggerFactory.getLogger(SecurityApi.User::class.java.simpleName)
    }

    fun findById(id: Int): UserModel? {
        log.info("Method findById in UserSecurityRetrofitClient. [id=$id]")

        var output: UserModel? = null

        super.manager.findById(id).subscribe(
            RxObserver(object : RetrofitCallback<UserModel> {
                override fun onSuccess(response: UserModel) {
                    output = response
                }

                override fun onFailed(message: String) {
                    log.error("[findById] error. [$message]")
                }
            })
        )

        return output ?: throw ApiException("Some error occurred trying to find user by id.")
    }

    fun register(request: UserRegisterRequest): UserModel {
        log.info("[register] init. [request=$request]")

        var output: UserModel? = null
        var errorMessage: String? = null

        super.manager.register(request).subscribe(
            RxObserver(object : RetrofitCallback<UserModel> {
                override fun onSuccess(response: UserModel) {
                    output = response
                }

                override fun onInvalid(code: Int, message: String) {
                    errorMessage = message
                }

                override fun onFailed(message: String) {
                    log.error("[register] error. [$message]")
                }
            })
        )

        return output ?: throw ApiException(
            errorMessage ?: "Some error occurred trying to register user."
        )
    }

    fun update(request: UserUpdateRequest): UserModel {
        log.info("Method update in UserSecurityRetrofitClient. [request=$request]")

        var output: UserModel? = null

        super.manager.update(request).subscribe(
            RxObserver(object : RetrofitCallback<UserModel> {
                override fun onSuccess(response: UserModel) {
                    output = response
                }

                override fun onFailed(message: String) {
                    log.error("[update] error. [$message]")
                }
            })
        )

        return output ?: throw ApiException("Some error occurred trying to update user.")
    }

    fun requestCode(userId: Int) {
        log.info("[requestCode] init. [userId=$userId]")

        super.manager.requestCode(userId).subscribe(
            {
                if (it.code() == HttpStatus.ACCEPTED.value()) {
                    log.info("[requestCode] code accepted and send to user email.")
                }
            },
            {
                log.error("[requestCode] some error occurred while send code.", it)
            }
        )
    }

    fun welcome(id: Int) {
        log.info("[welcome] init. [id=$id]")

        super.manager.welcome(id).subscribe(
            {
                if (it.code() == HttpStatus.ACCEPTED.value()) {
                    log.info("[welcome] id accepted and send welcome message to user.")
                }
            },
            {
                log.error("[welcome] some error occurred while welcome message.", it)
            }
        )
    }

}