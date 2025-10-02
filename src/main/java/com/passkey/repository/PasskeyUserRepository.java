package com.passkey.repository;

import com.passkey.domain.PasskeyUser;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface PasskeyUserRepository extends MongoRepository<PasskeyUser, Long> {
    Optional<PasskeyUser> findByName(String name);
    Optional<PasskeyUser> findByExternalId(String externalId);
}
