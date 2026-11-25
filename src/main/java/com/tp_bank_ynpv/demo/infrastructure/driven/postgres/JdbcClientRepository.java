
package com.tp_bank_ynpv.demo.infrastructure.driven.postgres;

import com.tp_bank_ynpv.demo.domain.model.Client;
import com.tp_bank_ynpv.demo.domain.port.ClientRepository;

import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@Profile("postgres")
public class JdbcClientRepository implements ClientRepository {

    private final JdbcTemplate jdbcTemplate;

    public JdbcClientRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public void save(Client client) {

        String sql = """
                INSERT INTO clients (id, first_name, last_name)
                VALUES (?, ?, ?)
                """;

        jdbcTemplate.update(
                sql,
                client.id(),
                client.firstName(),
                client.lastName()
        );
    }

    @Override
    public boolean updateById(String id, Client client) {

        String sql = """
            UPDATE clients
            SET first_name = ?, last_name = ?
            WHERE id = ?
            """;

        return jdbcTemplate.update(
                sql,
                client.firstName(),
                client.lastName(),
                id
        ) > 0;
    }

    @Override
    public Optional<Client> findById(String id) {

        String sql = """
                SELECT id, first_name, last_name
                FROM clients
                WHERE id = ?
                """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new Client(
                        rs.getString("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name")
                ),
                id
        ).stream().findFirst();
    }

    @Override
    public List<Client> findAll() {

        String sql = """
                SELECT id, first_name, last_name
                FROM clients
                ORDER BY last_name, first_name
                """;

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new Client(
                        rs.getString("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name")
                )
        );
    }

    @Override
    public boolean existsById(String id) {

        String sql = """
                SELECT COUNT(*)
                FROM clients
                WHERE id = ?
                """;

        Integer count = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                id
        );

        return count != null && count > 0;
    }

    @Override
    public boolean existsByFirstNameAndLastName(
            String firstName,
            String lastName
    ) {

        String sql = """
                SELECT COUNT(*)
                FROM clients
                WHERE LOWER(first_name) = LOWER(?)
                AND LOWER(last_name) = LOWER(?)
                """;

        Integer count = jdbcTemplate.queryForObject(
                sql,
                Integer.class,
                firstName,
                lastName
        );

        return count != null && count > 0;
    }
}
