package com.example.demo.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.repository.KorisnikRepository;

import model.Korisnik;


@Service
public class CustomUserDetailsService implements UserDetailsService {
	@Autowired
	KorisnikRepository kr;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Korisnik k = kr.findByKorisnickoIme(username);
		if (k == null) {
            throw new UsernameNotFoundException("Greska! Nepostojece korisnicko ime ili lozinka.");
        }
		UserDetails ud = new CustomUserDetails(k);
		return ud;
	}
}
