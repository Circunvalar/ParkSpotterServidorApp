package desarrollos.ucentral.parkspotter.auth.dto

data class RegisterRequest(
    val email: String,
    val numeroIdentificacion: String,
    val password: String
)
