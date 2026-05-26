package Gerenciamento_Produto.ex2.filter;


import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableAutoConfiguration
public class SecurityFilter {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) {
        return http.csrf(csrf -> csrf.disable())
         .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)).
                    authorizeHttpRequests(auth ->
                        auth.requestMatchers(HttpMethod.GET, "/produtos").permitAll()
                           .requestMatchers(HttpMethod.POST,"/produtos").permitAll()
                           .requestMatchers(HttpMethod.DELETE, "/produtos/**").permitAll()
                           .requestMatchers(HttpMethod.GET,"/produtos/**").permitAll().anyRequest().authenticated())
                           .build();




    }
}
