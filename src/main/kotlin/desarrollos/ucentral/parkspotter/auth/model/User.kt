package desarrollos.ucentral.parkspotter.auth.model

import jakarta.persistence.*

@Entity
@Table(name = "usuarios")
class User(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(unique = true)
    var email: String = "",

    @Column(unique = true)
    var numeroIdentificacion: String = "",

    @Column(nullable = false)
    var password: String = ""

) {
    // Hibernate necesita esto
    constructor() : this(null, "", "", "")
}
