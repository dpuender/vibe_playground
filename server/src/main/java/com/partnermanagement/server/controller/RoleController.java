package com.partnermanagement.server.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.support.TransactionTemplate;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.partnermanagement.server.api.RolesApi;
import com.partnermanagement.server.entity.RoleEntity;
import com.partnermanagement.server.mapper.RoleMapper;
import com.partnermanagement.server.model.DTORole;
import com.partnermanagement.server.repository.RoleRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@org.springframework.web.bind.annotation.RequestMapping("/v1")
public class RoleController implements RolesApi {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;
    private final TransactionTemplate transactionTemplate;
    private final ObjectMapper objectMapper;

    // --- Role Operations ---

    @Override
    @PostMapping("/roles")
    public ResponseEntity<Void> createRole(
            @jakarta.validation.Valid @org.springframework.web.bind.annotation.RequestBody DTORole dtoRole) {
        RoleEntity entity = roleMapper.toEntity(dtoRole);
        roleRepository.save(entity);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @Override
    @GetMapping("/roles")
    public ResponseEntity<List<DTORole>> listRoles() {
        List<RoleEntity> roles = roleRepository.findAll();
        return ResponseEntity.ok(roleMapper.toDtoList(roles));
    }

    @Override
    @GetMapping("/roles/{id}")
    public ResponseEntity<DTORole> getRole(String id) {
        return roleRepository.findById(UUID.fromString(id))
                .map(roleMapper::toDto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Override
    @PutMapping("/roles/{id}")
    public ResponseEntity<Void> updateRole(String id,
            @jakarta.validation.Valid @org.springframework.web.bind.annotation.RequestBody DTORole dtoRole) {
        var optionalRole = roleRepository.findById(UUID.fromString(id));
        if (optionalRole.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        RoleEntity role = optionalRole.get();
        role.setName(dtoRole.getName());
        role.setDescription(dtoRole.getDescription());
        roleRepository.save(role);
        return ResponseEntity.ok().build();
    }

    @Override
    @PatchMapping("/roles/{id}")
    public ResponseEntity<Void> patchRole(String id,
            @org.springframework.web.bind.annotation.RequestBody java.util.Map<String, Object> dtoRoleMap) {
        return transactionTemplate.execute(status -> {
            var optionalRole = roleRepository.findById(UUID.fromString(id));
            if (optionalRole.isEmpty()) {
                return ResponseEntity.notFound().build();
            }
            RoleEntity role = optionalRole.get();

            DTORole dtoRole = objectMapper.convertValue(dtoRoleMap, DTORole.class);
            roleMapper.updateEntityFromDto(dtoRole, role);

            roleRepository.save(role);
            return ResponseEntity.ok().build();
        });
    }

    @Override
    @DeleteMapping("/roles/{id}")
    public ResponseEntity<Void> deleteRole(String id) {
        UUID uuid = UUID.fromString(id);
        if (roleRepository.existsById(uuid)) {
            roleRepository.deleteById(uuid);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

}
