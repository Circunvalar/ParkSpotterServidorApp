package desarrollos.ucentral.parkspotter.auth.service

import desarrollos.ucentral.parkspotter.auth.dto.AuthRequest
import desarrollos.ucentral.parkspotter.auth.dto.AuthResponse
import desarrollos.ucentral.parkspotter.auth.dto.RegisterRequest
import desarrollos.ucentral.parkspotter.auth.model.User
import desarrollos.ucentral.parkspotter.auth.repository.UserRepository
import desarrollos.ucentral.parkspotter.auth.jwt.JwtService
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class AuthService(
    private val userRepository: UserRepository,
    private val encoder: PasswordEncoder,
    private val jwtService: JwtService
) {

    fun register(request: RegisterRequest): AuthResponse {
        if (userRepository.findByEmail(request.email).isPresent) {
            throw Exception("El usuario ya existe")
        }

        val user = User(
            email = request.email,
            numeroIdentificacion = request.numeroIdentificacion,
            password = encoder.encode(request.password).toString()
        )

        userRepository.save(user)

        val token = jwtService.generateToken(user.email)

        return AuthResponse(token)
    }

    fun login(request: AuthRequest): AuthResponse {
        val user = userRepository.findByEmail(request.email)
            .orElseThrow { Exception("Credenciales inválidas") }

        if (!encoder.matches(request.password, user.password)) {
            throw Exception("Credenciales inválidas")
        }

        val token = jwtService.generateToken(user.email)

        return AuthResponse(token)
    }
}
