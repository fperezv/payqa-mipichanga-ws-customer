package pe.com.mipichanga.customer.infrastructure.communication.rest.api

import pe.com.mipichanga.security.domain.models.UserModel
import pe.com.mipichanga.security.domain.rr.request.user.UserRegisterRequest
import pe.com.mipichanga.security.domain.rr.request.user.UserUpdateRequest
import retrofit2.Response
import retrofit2.http.*
import rx.Observable

const val SECURITY_USER_FIND_BY_ID = "api-user/{id}"
const val SECURITY_USER_REGISTER = "api-user"
const val SECURITY_USER_UPDATE = "api-user"
const val SECURITY_USER_REQUEST_CODE = "api-user/{id}/request/code"
const val SECURITY_USER_WELCOME = "api-user/{id}/welcome"

class SecurityApi {

    interface User {

        @GET(SECURITY_USER_FIND_BY_ID)
        fun findById(@Path("id") id: Int): Observable<Response<UserModel>>

        @POST(SECURITY_USER_REGISTER)
        fun register(@Body request: UserRegisterRequest): Observable<Response<UserModel>>

        @PUT(SECURITY_USER_UPDATE)
        fun update(@Body request: UserUpdateRequest): Observable<Response<UserModel>>

        @POST(SECURITY_USER_REQUEST_CODE)
        fun requestCode(@Path("id") id: Int): Observable<Response<Void>>

        @POST(SECURITY_USER_WELCOME)
        fun welcome(@Path("id") id: Int): Observable<Response<Void>>

    }

}