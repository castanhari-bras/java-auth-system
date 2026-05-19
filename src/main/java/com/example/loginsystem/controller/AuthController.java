package com.example.loginsystem.controller;

import com.example.loginsystem.model.User;
import com.example.loginsystem.dto.LoginRequest;
import com.example.loginsystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
import java.util.List;

@RestController
@RequestMapping("/auth") // - Diz que todas as rotas desse arquivo começam com /auth

public class AuthController {

    @Autowired
    private UserRepository repository; // - Traz o nosso repositoria para usar aqui dentro

    // - 1. Rota de Cadastro (/auth/register)
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User user) {

        // - Verifica se o email digitado já existe no banco de dados
        if (repository.findByEmail(user.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Erro: Email já cadastrado!");
        }

        // - Se não existir, salva o novo usuario no Postgres
        repository.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body("Usuário cadastrado com sucesso!");
    }

    // - 2. Rota de Login (/auth/login)
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest loginRequest) {
      Optional<User> userOpt =  repository.findByEmail(loginRequest.getEmail());

        // - Busca o usuario no banco pelo email que ele digitou no SQL
        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Usuário ou senha incorretos!");

        }

        // - Se o email existe, extraimos o usuario dentro do Optional
        User user = userOpt.get();

        // - Compara a senha que ele digitou com a senha que está salva no banco de dados
        if (user.getPassword().equals(loginRequest.getPassword())) {
            return ResponseEntity.ok("Login efetuado com sucesso! Bem-vindo.");
        } else {
            // - Se a senha estiver errada, devolve um erro 401 (Não Autorizado)
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Usuário ou senha incorretos!");
        }
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        java.util.List<User> users = repository.findAll();
        return ResponseEntity.ok(users);
    }

    // 1. BUSCAR APENAS UM USUÁRIO PELO ID (/auth/users/1)
    @GetMapping("/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Integer id) { // Mudado para Integer
        return repository.findById(id)
                .map(user -> ResponseEntity.ok(user))
                .orElse(ResponseEntity.notFound().build());
    }

    // 2. ATUALIZAR UM USUÁRIO (/auth/users/1)
    @PutMapping("/users/{id}")
    public ResponseEntity<String> updateUser(@PathVariable Integer id, @RequestBody User userDetails) { // Mudado para Integer
        return repository.findById(id).map(userExisting -> {
            userExisting.setName(userDetails.getName());
            userExisting.setEmail(userDetails.getEmail());
            userExisting.setPassword(userDetails.getPassword());

            repository.save(userExisting);
            return ResponseEntity.ok("Usuário atualizado com sucesso!");
        }).orElse(ResponseEntity.status(HttpStatus.NOT_FOUND).body("Erro: Usuário não encontrado."));
    }

    // 3. DELETAR UM USUÁRIO (/auth/users/1)
    @DeleteMapping("/users/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable Integer id) { // Mudado para Integer
        if (!repository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Erro: Usuário não encontrado.");
        }

        repository.deleteById(id);
        return ResponseEntity.ok("Usuário deletado com sucesso!");
    }


}