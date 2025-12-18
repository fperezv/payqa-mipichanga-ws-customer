package pe.com.mipichanga.customer.infrastructure.persistence.jpa.repositories

interface CustomerRepository {

    fun findIdByEmail(email: String): Int

    fun resetNotifications(id: Int): Int

    fun setUser(id: Int, userId: Int): Int

}