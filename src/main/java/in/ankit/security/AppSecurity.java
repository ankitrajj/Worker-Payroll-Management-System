package in.ankit.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;

import in.ankit.exceptions.CustomeAccessDeniedHandler;
import in.ankit.exceptions.DelagatedAuthenticationEntryPoint;
import in.ankit.models.UserRole;

@Configuration
@EnableWebSecurity
public class AppSecurity {

    @Autowired
    DelagatedAuthenticationEntryPoint authenticationEntryPoint;

    @SuppressWarnings("deprecation")
	@Bean
    public PasswordEncoder encoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @SuppressWarnings("removal")
	@Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http.csrf().disable().cors().and()
                .authorizeHttpRequests()
                .requestMatchers(HttpMethod.DELETE).hasRole(UserRole.admin.name())
                .requestMatchers(HttpMethod.POST).hasRole(UserRole.admin.name())
                .requestMatchers(HttpMethod.PUT).hasRole(UserRole.admin.name())
                .requestMatchers("/**").permitAll()
                .anyRequest().authenticated().and()
                .httpBasic(Customizer.withDefaults())
                .exceptionHandling().authenticationEntryPoint(authenticationEntryPoint).accessDeniedHandler(accessDeniedHandler());

        http.headers().frameOptions().sameOrigin();

        return http.build();

    }

    @Bean
    public InMemoryUserDetailsManager userDetailsManager() {
        UserDetails user1 = User.builder()
                .username("admin")
                .password(encoder().encode("ankit"))
                .roles(UserRole.admin.name())
                .build();
        UserDetails user2 = User.builder()
                .username("worker")
                .password(encoder().encode("raj"))
                .roles(UserRole.worker.name())
                .build();
        return new InMemoryUserDetailsManager(user1, user2);
    }

    @Bean
    public AccessDeniedHandler accessDeniedHandler(){
        return new CustomeAccessDeniedHandler();
    }
}
