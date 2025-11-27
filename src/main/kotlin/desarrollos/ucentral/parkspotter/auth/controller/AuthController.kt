package desarrollos.ucentral.parkspotter.auth.controller

import desarrollos.ucentral.parkspotter.auth.dto.AuthRequest
import desarrollos.ucentral.parkspotter.auth.dto.AuthResponse
import desarrollos.ucentral.parkspotter.auth.dto.RegisterRequest
import desarrollos.ucentral.parkspotter.auth.service.AuthService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/auth")
class AuthController(
    private val authService: AuthService
) {

    @PostMapping("/register")
    fun register(@RequestBody request: RegisterRequest): AuthResponse =
        authService.register(request)

    @PostMapping("/login")
    fun login(@RequestBody request: AuthRequest): AuthResponse =
        authService.login(request)
}
