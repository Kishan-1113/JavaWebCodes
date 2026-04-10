package com.new_project.journal_entry.services;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.new_project.journal_entry.model.UsersEntry;
import com.new_project.journal_entry.repo.UserEntryRepository;

@Component
public class UserDetailsServiceImple implements UserDetailsService {

    @Autowired
    UserEntryRepository userEntryRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Optional<UsersEntry> user = userEntryRepository.findByUserName(username);
        if (user.get() == null) {
            throw new UnsupportedOperationException("Unimplemented method 'loadUserByUsername'");
        }
        UsersEntry user1 = user.get();
        UserDetails userDetails = User.builder()
                .username(user1.getUserName())
                .password(user1.getPassword())
                .roles(user1.getRoles().toArray(new String[0]))
                .build();

        return userDetails;
    }

}
