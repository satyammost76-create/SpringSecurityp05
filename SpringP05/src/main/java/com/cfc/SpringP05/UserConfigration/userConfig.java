package com.cfc.SpringP05.UserConfigration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class userConfig {
    @Bean
    public InMemoryUserDetailsManager inMemoryUserDetailsManager(PasswordEncoder encoder) {
        UserDetails admin= User.withUsername("admin")
                .password(encoder.encode("admin"))
                .roles("ADMIN")
                .build();

            UserDetails user= User.withUsername("user")
                    .password(encoder.encode("user"))
                    .roles("USER")
                    .build();

        UserDetails superadmin= User.withUsername("superadmin")
                .password(encoder.encode("superadmin"))
                .roles("SUPERADMIN")
                .build();
        return  new InMemoryUserDetailsManager(admin,user,superadmin);
    }
    @Bean
    public PasswordEncoder passwordEncoder()
    {
        return new BCryptPasswordEncoder();
    }

}
