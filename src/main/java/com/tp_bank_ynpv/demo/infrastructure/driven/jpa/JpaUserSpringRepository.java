package com.tp_bank_ynpv.demo.infrastructure.driven.jpa;

import com.tp_bank_ynpv.demo.domain.model.User;
import com.tp_bank_ynpv.demo.domain.port.UserRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaUserSpringRepository implements UserRepository {
    private final JpaUserRepository jpaUseRepository;

    public JpaUserSpringRepository(JpaUserRepository jpaUseRepository) {
        this.jpaUseRepository = jpaUseRepository;
    }

    @Override
    public void save(User user) {
        UserEntity entity = new UserEntity(
                user.id(),
                user.clientId(),
                user.email(),
                user.passwordHash()
        );

        jpaUseRepository.save(entity);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return jpaUseRepository.findByEmail(email)
                .map(entity -> new User(
                        entity.getId(),
                        entity.getClientId(),
                        entity.getEmail(),
                        entity.getPasswordHash()
                ));
    }

    @Override
    public boolean existsByEmail(String email) {
        return jpaUseRepository.existsByEmail(email);
    }
}
