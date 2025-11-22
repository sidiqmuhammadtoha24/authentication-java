package com.demo.authentication.service;

import com.demo.authentication.dto.SignupRequest;
import com.demo.authentication.entity.UserEntity;
import com.demo.authentication.repository.UserRepository;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)//membuat query lebih cepat
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void signup(SignupRequest signupRequest){
        if (userRepository.findByEmail(signupRequest.email()).isPresent()){
            throw new DuplicateKeyException(
                    "User with email " + signupRequest.email() + " already to use"
            );
        }

        String hashPassword = passwordEncoder.encode(signupRequest.password());

        UserEntity user = new UserEntity(
                null,
                signupRequest.name(),
                signupRequest.email(),
                hashPassword
        );

        userRepository.add(user);
    }
}

//@Transactional berfungsi jika query gagal maka transaksi akan dibatalkan / di rollback