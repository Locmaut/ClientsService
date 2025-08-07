package com.example.clientsservice.security;

import com.example.clientsservice.models.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.stream.Collectors;

public class UserDetailImpl implements UserDetails { //обертка вокруг юзера

    private User user;

    public UserDetailImpl(User user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
       /* return Arrays.stream(User.Role.values())
                .map(role -> new SimpleGrantedAuthority(role.name()))//convert
                .collect(Collectors.toSet());*/
        return new HashSet<>(
                List.of(new SimpleGrantedAuthority(user.getRole().name())));
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    @Override
    public boolean isAccountNonExpired() { //срок актуальность
        return true;
    } // срок дейсвия аккаунта

    @Override
    public boolean isAccountNonLocked() { //при каком статусе
        return user.getStatus().equals(User.Status.ACTIVE);
    } // учет запись не заблок если

    @Override
    public boolean isCredentialsNonExpired() { //разрешение не просроску данных
        return true;
    }

    @Override
    public boolean isEnabled() { //доступен аккаунт
        return !user.getStatus().equals(User.Status.BLOCKED);
    }
}
