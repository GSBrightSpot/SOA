package br.com.brightspot.api.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import br.com.brightspot.api.domain.AppUser;
import br.com.brightspot.api.dto.request.CadastroDTO;
import br.com.brightspot.api.dto.request.LoginDTO;
import br.com.brightspot.api.dto.response.MensagemResponseDTO;
import br.com.brightspot.api.dto.response.TokenResponseDTO;
import br.com.brightspot.api.exception.UserAlreadyExistsException;
import br.com.brightspot.api.repository.AppUserRepository;
import br.com.brightspot.api.security.TokenService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final TokenService tokenService;
    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public TokenResponseDTO login(LoginDTO data) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.username(), data.password());
        var auth = this.authenticationManager.authenticate(usernamePassword);
        var token = tokenService.generateToken(auth.getName());
        return new TokenResponseDTO(token);
    }

    public MensagemResponseDTO cadastro(CadastroDTO data) {
        if (appUserRepository.findByUsername(data.username()).isPresent()) {
            throw new UserAlreadyExistsException("Nome de usuário já cadastrado");
        }

        AppUser user = new AppUser(
                data.username(),
                passwordEncoder.encode(data.password()),
                "USER");
        appUserRepository.save(user);

        return new MensagemResponseDTO("Usuário cadastrado com sucesso");
    }
}
