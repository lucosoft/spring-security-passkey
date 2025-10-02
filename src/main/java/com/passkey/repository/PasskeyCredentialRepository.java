package com.passkey.repository;

import com.passkey.domain.PasskeyCredential;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface PasskeyCredentialRepository extends MongoRepository<PasskeyCredential, Long> {
    Optional<PasskeyCredential> findByCredentialId(String credentialId);

    List<PasskeyCredential> findByUserId(long userId);

}
