package com.partnermanagement.server.controller;

import com.partnermanagement.server.api.PartnersApi;
import com.partnermanagement.server.entity.PartnerEntity;
import com.partnermanagement.server.mapper.PartnerMapper;
import com.partnermanagement.server.mapper.RoleMapper;
import com.partnermanagement.server.model.DTOPartner;
import com.partnermanagement.server.model.DTOPartnerRoleAssignment;
import com.partnermanagement.server.model.DTORole;
import com.partnermanagement.server.repository.PartnerRepository;
import com.partnermanagement.server.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.transaction.support.TransactionTemplate;

@RestController
@RequiredArgsConstructor
@org.springframework.web.bind.annotation.RequestMapping("/v1")
public class PartnerController implements PartnersApi {

    private final PartnerRepository partnerRepository;
    private final PartnerMapper partnerMapper;
    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;
    private final ObjectMapper objectMapper;
    private final TransactionTemplate transactionTemplate;

    // --- Partner Operations ---

    @Override
    @PostMapping("/partners")
    public ResponseEntity<Void> createPartner(
            @jakarta.validation.Valid @org.springframework.web.bind.annotation.RequestBody DTOPartner dtoPartner) {
        PartnerEntity entity = partnerMapper.toEntity(dtoPartner);
        partnerRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @Override
    @GetMapping("/partners")
    public ResponseEntity<List<DTOPartner>> listPartners() {
        List<PartnerEntity> partners = partnerRepository.findAll();
        return ResponseEntity.ok(partnerMapper.toDtoList(partners));
    }

    @Override
    @GetMapping("/partners/{id}")
    public ResponseEntity<DTOPartner> getPartner(String id) {
        return partnerRepository.findById(UUID.fromString(id))
                .map(partnerMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Override
    @PutMapping("/partners/{id}")
    public ResponseEntity<Void> updatePartner(String id,
            @jakarta.validation.Valid @org.springframework.web.bind.annotation.RequestBody DTOPartner dtoPartner) {
        var optionalPartner = partnerRepository.findById(UUID.fromString(id));
        if (optionalPartner.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        PartnerEntity partner = optionalPartner.get();
        partnerMapper.updateEntityFromDto(dtoPartner, partner);
        partnerRepository.save(partner);
        return ResponseEntity.ok().build();
    }

    @Override
    @PatchMapping("/partners/{id}")
    public ResponseEntity<Void> patchPartner(String id,
            @org.springframework.web.bind.annotation.RequestBody java.util.Map<String, Object> dtoPartnerMap) {
        return transactionTemplate.execute(status -> {
            var optionalPartner = partnerRepository.findById(UUID.fromString(id));
            if (optionalPartner.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            PartnerEntity partner = optionalPartner.get();

            DTOPartner dtoPartner = objectMapper.convertValue(dtoPartnerMap, DTOPartner.class);
            partnerMapper.updateEntityFromDto(dtoPartner, partner);

            partnerRepository.save(partner);
            return ResponseEntity.ok().build();
        });
    }

    @Override
    @DeleteMapping("/partners/{id}")
    public ResponseEntity<Void> deletePartner(String id) {
        UUID uuid = UUID.fromString(id);
        if (partnerRepository.existsById(uuid)) {
            partnerRepository.deleteById(uuid);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    // --- Partner Role Assignments ---

    @Override
    @GetMapping("/partners/{id}/roles")
    public ResponseEntity<List<DTORole>> getPartnerRoles(String id) {
        return transactionTemplate.execute(status -> partnerRepository.findById(UUID.fromString(id))
                .map(partner -> roleMapper.toDtoList(List.copyOf(partner.getRoles())))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build()));
    }

    @Override
    @PostMapping("/partners/{id}/roles")
    public ResponseEntity<Void> addRoleToPartner(String id,
            @jakarta.validation.Valid @org.springframework.web.bind.annotation.RequestBody DTOPartnerRoleAssignment assignment) {
        return transactionTemplate.execute(status -> {
            var optionalPartner = partnerRepository.findById(UUID.fromString(id));
            if (optionalPartner.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            PartnerEntity partner = optionalPartner.get();

            var optionalRole = roleRepository.findById(UUID.fromString(assignment.getRoleId()));
            if (optionalRole.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }

            partner.getRoles().add(optionalRole.get());
            partnerRepository.save(partner);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        });
    }

    @Override
    @DeleteMapping("/partners/{id}/roles/{roleId}")
    public ResponseEntity<Void> removeRoleFromPartner(String id, String roleId) {
        return transactionTemplate.execute(status -> {
            var optionalPartner = partnerRepository.findById(UUID.fromString(id));
            if (optionalPartner.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            PartnerEntity partner = optionalPartner.get();

            UUID rId = UUID.fromString(roleId);
            boolean removed = partner.getRoles().removeIf(r -> r.getId().equals(rId));

            if (removed) {
                partnerRepository.save(partner);
                return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
        });
    }
}
