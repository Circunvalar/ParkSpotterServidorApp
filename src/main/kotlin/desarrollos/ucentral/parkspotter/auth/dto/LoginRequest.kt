package desarrollos.ucentral.parkspotter.auth.dto

data class LoginRequest(
    val email: String,
    val numeroIdentificacion: String,
    val password: String
)
