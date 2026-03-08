package com.beytullahp.web_example.Account.services;


import com.beytullahp.web_example.Account.entity.Account;
import lombok.Getter;
import org.jspecify.annotations.NonNull;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AccountDetails implements UserDetails {

    private final String username;

    @Getter
    private final String email;
    @Getter

    private final String phone;

    private final String password;
    private final List<GrantedAuthority> authorities;

    private final boolean verified;
    private final boolean banned;

    public AccountDetails(Account account) {
        this.username = account.getUsername();
        this.email = account.getEmail();
        this.phone = account.getPhone();
        this.password = account.getPassword();
        this.authorities = Stream.of(account.getRoles().split(","))
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toList());
        this.verified = account.isVerified();
        this.banned = account.isBanned();
    }

    @Override
    public @NonNull Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public @NonNull String getUsername() {
        return username;
    }

    @Override
    public boolean isAccountNonLocked() {
        return !banned;
    }

    @Override
    public boolean isEnabled() {
        return verified;
    }
}