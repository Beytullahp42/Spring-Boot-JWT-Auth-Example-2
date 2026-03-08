package com.beytullahp.web_example.Account.services;

import com.beytullahp.web_example.Account.entity.Account;
import com.beytullahp.web_example.Account.repositories.AccountRepository;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AccountService implements UserDetailsService {

    private final AccountRepository repository;
    private final PasswordEncoder encoder;

    @Autowired
    public AccountService(AccountRepository repository, PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }


    @Override
    public @NonNull UserDetails loadUserByUsername(@NonNull String identifier) throws UsernameNotFoundException {
        Account account = repository.findByIdentifier(identifier)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with identifier: " + identifier));


        return new AccountDetails(account);
    }

    // Add any additional methods for registering or managing users
    public String addUser(Account account) {
        // Encrypt password before saving
        account.setPassword(encoder.encode(account.getPassword()));
        repository.save(account);
        return "User added successfully!";
    }
}