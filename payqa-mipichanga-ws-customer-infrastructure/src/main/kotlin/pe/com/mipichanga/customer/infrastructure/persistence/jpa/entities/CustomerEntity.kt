package pe.com.mipichanga.customer.infrastructure.persistence.jpa.entities

import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedDate
import java.io.Serializable
import java.util.*
import javax.persistence.*

@NamedNativeQueries(
    NamedNativeQuery(
        name = "Customer.ResetNotifications",
        query = "Update Customer Set DaTLstNtf = Current_TimeStamp() Where IdCst = ?"
    )
)

@Entity(name = "customer")
@Table(name = "Customer")
open class CustomerEntity(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IdCst")
    open var id: Int = 0,

    @Column(name = "IdUsr")
    open var userId: Int? = null,

    @Column(name = "NamCst")
    open var name: String = "",

    @Column(name = "LstNamCst")
    open var lastName: String? = null,

    @Column(name = "MblPhnCst")
    open var mobilePhone: String? = null,

    @Column(name = "TpDocCst")
    open var documentType: Int? = null,

    @Column(name = "IdDocCst")
    open var documentNumber: String? = null,

    @Temporal(TemporalType.DATE)
    @Column(name = "DtBrnCst")
    open var bornDate: Date? = null,

    @Column(name = "GdrCst")
    open var gender: String? = null,

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTLstNtf")
    open var lastNotificationDate: Date? = null,

    @CreatedDate
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTCre", insertable = false, updatable = false)
    open var createDate: Date? = null,

    @LastModifiedDate
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "DaTUpd", insertable = false)
    open var updateDate: Date? = null

) : Serializable