package com.tp_bank_ynpv.demo.infrastructure.driven.jpa.repository.user;

import com.tp_bank_ynpv.demo.domain.model.User;
import com.tp_bank_ynpv.demo.domain.port.UserRepository;
import com.tp_bank_ynpv.demo.infrastructure.driven.jpa.entity.UserEntity;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaUserSpringRepository implements UserRepository {
    private final JpaUserRepository jpaUserRepository;

    public JpaUserSpringRepository(JpaUserRepository jpaUseRepository) {
        this.jpaUserRepository = jpaUseRepository;
    }

    @Override
    public void save(User user) {
        UserEntity entity = new UserEntity(
                user.id(),
                user.clientId(),
                user.email(),
                user.passwordHash()
        );

        jpaUserRepository.save(entity);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpaUserRepository.findByEmail(email)
                .map(entity -> new User(
                        entity.getId(),
                        entity.getClientId(),
                        entity.getEmail(),
                        entity.getPasswordHash()
                ));
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaUserRepository.existsByEmail(email);
    }
}
