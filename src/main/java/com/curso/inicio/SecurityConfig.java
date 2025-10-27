package com.curso.inicio;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
public class SecurityConfig {

	@Bean
	InMemoryUserDetailsManager usersDetails() throws Exception {
		
		List<UserDetails> users = List.of(
				User.withUsername("user1").password("{noop}user1").roles("INVITADO").build(),
				User.withUsername("user2").password("{noop}user2").roles("OPERADOR").build(),
				User.withUsername("user3").password("{noop}user3").roles("ADMIN").build(),
				User.withUsername("user4").password("{noop}user4").roles("OPERADOR", "ADMIN").build());

		return new InMemoryUserDetailsManager(users);
	}

	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

		http.csrf(cr -> cr.disable())
				.authorizeHttpRequests(aut -> 
					aut.requestMatchers(HttpMethod.POST, "/cursos").hasAnyRole("ADMIN")
					   .requestMatchers(HttpMethod.DELETE, "/cursos/**").hasAnyRole("ADMIN", "OPERADOR")
					   .requestMatchers(HttpMethod.PATCH, "/cursos/**").hasAnyRole("ADMIN", "OPERADOR")
					   .requestMatchers(HttpMethod.GET, "/cursos/**").authenticated());
//						.anyRequest().permitAll());

		// Método por el cual se va a autenticar el usuario, que es por defecto, que es
		// usuario y contraseña.
		http.httpBasic(Customizer.withDefaults());

		return http.build();
	}
}
