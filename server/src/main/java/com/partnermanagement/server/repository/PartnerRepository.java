package com.partnermanagement.server.repository;

import com.partnermanagement.server.entity.PartnerEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface PartnerRepository extends JpaRepository<PartnerEntity, UUID> {

    Optional<PartnerEntity> findByEmail(String email);

    boolean existsByEmail(String email);
}
