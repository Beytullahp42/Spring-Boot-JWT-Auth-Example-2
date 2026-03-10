package com.beytullahp.web_example.auth.service;

import com.beytullahp.web_example.account.entity.Account;
import com.beytullahp.web_example.account.repository.AccountRepository;
import com.beytullahp.web_example.account.service.AccountService;
import com.beytullahp.web_example.auth.dto.LoginRequest;
import com.beytullahp.web_example.auth.dto.RegisterRequest;
import com.beytullahp.web_example.core.exceptions.FieldAlreadyInUseException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AccountService accountService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final AccountRepository accountRepository;

    public void register(RegisterRequest request) {
        if (accountRepository.existsByEmail(request.getEmail())) {
            throw new FieldAlreadyInUseException("email", "Email already in use");
        }

        if (accountRepository.existsByUsername(request.getUsername())) {
            throw new FieldAlreadyInUseException("username", "Username already in use");
        }

        if (accountRepository.existsByPhone(request.getPhone())) {
            throw new FieldAlreadyInUseException("phone", "Phone already in use");
        }

        Account account = new Account();
        account.setUsername(request.getUsername());
        account.setEmail(request.getEmail());
        account.setPhone(request.getPhone());
        account.setPassword(request.getPassword());
        account.setRoles("ROLE_USER");

        accountService.addUser(account);
    }

    public String login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getIdentifier(), request.getPassword())
        );
        return jwtService.generateToken(authentication.getName());
    }
}
