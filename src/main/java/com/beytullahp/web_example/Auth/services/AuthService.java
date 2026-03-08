package com.beytullahp.web_example.Auth.services;

import com.beytullahp.web_example.Account.entity.Account;
import com.beytullahp.web_example.Account.services.AccountService;
import com.beytullahp.web_example.Auth.dto.LoginRequest;
import com.beytullahp.web_example.Auth.dto.RegisterRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AccountService accountService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public String register(RegisterRequest request) {
        Account account = new Account();
        account.setUsername(request.getUsername());
        account.setEmail(request.getEmail());
        account.setPhone(request.getPhone());
        account.setPassword(request.getPassword());
        account.setPhone(request.getPhone());
        account.setRoles("ROLE_USER");
        return accountService.addUser(account);
    }

    public String login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getIdentifier(), request.getPassword()));
        if (authentication.isAuthenticated()) {
            return jwtService.generateToken(request.getIdentifier());
        } else {
            throw new UsernameNotFoundException("Invalid user request!");
        }
    }
}
