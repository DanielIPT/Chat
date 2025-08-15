package com.iptnet.forohub.web;

import com.iptnet.forohub.domain.user.*;
import com.iptnet.forohub.dto.auth.*;
import com.iptnet.forohub.repository.UserRepository;
import com.iptnet.forohub.service.auth.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
  private final AuthenticationManager authManager;
  private final JwtService jwt;
  private final UserRepository users;
  private final PasswordEncoder encoder;

  public AuthController(AuthenticationManager authManager, JwtService jwt, UserRepository users) {
    this.authManager = authManager; this.jwt = jwt; this.users = users; this.encoder = new BCryptPasswordEncoder(); }

    @PostMapping("/login")
    public AuthResponse login() {
        return login(null);
    }

    @PostMapping("/login")
  public AuthResponse login(@RequestBody @Valid LoginRequest req) {
    Authentication auth = new UsernamePasswordAuthenticationToken(req.username(), req.password());
    authManager.authenticate(auth);
    String token = jwt.generateToken(req.username());
    return new AuthResponse(token);
  }

  @PostMapping("/register")
  @ResponseStatus(HttpStatus.CREATED)
  public AuthResponse register(@RequestBody @Valid LoginRequest req) {
    if (users.findByUsername(req.username()).isPresent())
      throw new IllegalArgumentException("Usuario ya existe");
    User u = User.of(req.username(), encoder.encode(req.password()), Role.USER);
    users.save(u);
    return new AuthResponse(jwt.generateToken(u.getUsername()));
  }
}
