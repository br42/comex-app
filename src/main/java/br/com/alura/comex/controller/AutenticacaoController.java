package br.com.alura.comex.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.alura.comex.dto.DadosAutenticacao;
import br.com.alura.comex.infra.security.DadosTokenJWT;
import br.com.alura.comex.infra.security.TokenService;
import br.com.alura.comex.model.Usuario;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/login")
public class AutenticacaoController {
    @Autowired
    AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;
    
    @Autowired
    PasswordEncoder passwordEncoder;

    @PostMapping
    public ResponseEntity<DadosTokenJWT> efetuarLogin(@RequestBody @Valid DadosAutenticacao dados) {
        var authenticationToken = new UsernamePasswordAuthenticationToken(dados.login(), dados.senha());
        var authentication = manager.authenticate(authenticationToken);
        
        var tokenJWT = tokenService.gerarToken((Usuario) authentication.getPrincipal());
        
        return ResponseEntity.ok(new DadosTokenJWT(tokenJWT));
    }

    @PostMapping("/hash")
    public ResponseEntity<String> obterHashSenha(@RequestBody DadosAutenticacao dados) {
        if (dados == null) return ResponseEntity.badRequest().body("dados{login, senha} não podem ser nulos");
        
        String senha = dados.senha();
        if (senha == null) return ResponseEntity.badRequest().body("dados.senha não podem ser nula");
        
        String usuario = dados.login();
        if (usuario == null) {
            usuario = "(null)";
        }
        
        String hashSenha = passwordEncoder.encode(senha);
        
        return ResponseEntity.ok(String.format("Hash da senha para o usuário \"%s\": \"%s\"", usuario, hashSenha));
    }
}
