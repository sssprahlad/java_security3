package org.example.security3.service;


import org.example.security3.repository.UserJpaRepository;
import org.example.security3.security.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
	private final UserJpaRepository userJpaRepository;

	@Autowired
	public CustomUserDetailsService(UserJpaRepository userJpaRepository) {
		this.userJpaRepository = userJpaRepository;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		return userJpaRepository.findByUsername(username)
				.map(user -> new UserPrincipal(user.getId(), user.getUsername(), user.getPassword(), user.getRole()))
				.orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));
	}
}