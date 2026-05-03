package com.example.demo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
        .authorizeHttpRequests(requests -> requests
                                .requestMatchers("/", "/stranice/oNama.jsp", "/stranice/pregledUsluga.jsp", "/stranice/pregledEdukacija.jsp", "/uslugaController/cenovnik", "/edukacijaController/pregledEdukacija", 
                                		"/index.jsp", "/stranice/prijava.jsp", "/stranice/registracija.jsp", "/auth/**", 
                                		"/styles/style.css"
                                ).permitAll()
                                .requestMatchers("/edukacijaController/pregledEdukacija", "/edukacijaController/novaUnos",
                                		"/edukacijaController/sacuvaj", "/edukacijaController/preuzmiIzvestajEdukacije",
                                		"/edukacija/obrisiEdukaciju").hasRole("ZAPOSLENI")
                                
                                .requestMatchers("/uslugaController/nova", "/uslugaController/sacuvaj",
                                		"/uslugaController/izmeniCenu").hasRole("ZAPOSLENI")
                                
                                .requestMatchers("/terminController/nepotvrdjeni", "/terminController/prihvati").hasRole("ZAPOSLENI")
                                
                                .requestMatchers("/stranice/zaposlen.jsp").hasRole("ZAPOSLENI")
                                
                                
                                
                                .requestMatchers("/edukacijaController/novaZakazivanje", "/edukacijaController/prijavi",
                                		"/edukacijaController//getSertifikat", "/edukacija/").hasRole("KORISNIK")
                                
//                                .requestMatchers("/uslugaController/cenovnik").hasRole("KORISNIK")
                                
                                .requestMatchers("/terminController/zakazi", "/terminController/sacuvaj",
                                		"/terminController/mojiTermini", "/terminController/otkazi").hasRole("KORISNIK")
                                
                                .requestMatchers("/stranice/korisnik.jsp").hasRole("KORISNIK")
                                
                                .anyRequest().authenticated())
                		.formLogin(form -> form
//	                        .loginPage("/stranice/prijava.jsp")
                			.loginPage("/auth/prijaviSeLink")
	                        .loginProcessingUrl("/login")
//	                        .loginProcessingUrl("/login")
//	                        .loginProcessingUrl("/auth/obradiPrijavu/")
	                        .defaultSuccessUrl("/auth/prijava", false))
                		.logout(logout -> logout
//                			 .logoutSuccessUrl("/auth/odjava")
                				.logoutUrl("/logout")
                				.logoutSuccessUrl("/index.jsp")
                				.invalidateHttpSession(true)
                				.deleteCookies("JSESSIONID")
                				)
                		.exceptionHandling(handling -> handling.accessDeniedPage("/jsp/access_denied.jsp"))
                		.csrf(csrf -> csrf.disable());
		return http.build();
			
	}
	


	/*@Bean
	UserDetailsService userDetailsService() {
		UserDetails admin = User.withUsername("dboberic@uns.ac.rs")
			.password("111111")
			.roles("ADMIN")
			.build();
		
		 UserDetails employee = User.withUsername("markisa@gmail.com")
			        .password("147852")
			        .roles("EMPLOYEE")
			        .build();
		 
		 UserDetails manager = User.withUsername("nikola@gmail.com")
			        .password("123456")
			        .roles("MANAGER")
			        .build();

		return new InMemoryUserDetailsManager(admin, employee, manager);
	}*/
   
	@Bean
	 AuthenticationManager authenticationManager(UserDetailsService userDetailsService,PasswordEncoder passwordEncoder) {
		DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider();
		authenticationProvider.setUserDetailsService(userDetailsService);
		authenticationProvider.setPasswordEncoder(passwordEncoder);

		return new ProviderManager(authenticationProvider);
	 }


//    @Bean
//    PasswordEncoder passwordEncoder() {
//	        // NoOpPasswordEncoder koristi običan tekst, samo za testiranje!
//	        return NoOpPasswordEncoder.getInstance();
//	 }
	
	@Bean
	 PasswordEncoder getPasswordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	
    //ako zelimo da podesimo SameSite programski
   /* @Bean
     CookieSameSiteSupplier applicationCookieSameSiteSupplier() {
        return CookieSameSiteSupplier.ofStrict();
    }*/

	

}