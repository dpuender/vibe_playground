package com.partnermanagement.server.service;

import com.partnermanagement.server.entity.RoleEntity;
import com.partnermanagement.server.mapper.RoleMapper;
import com.partnermanagement.server.model.DTORole;
import com.partnermanagement.server.repository.RoleRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class RoleService {

    private final RoleRepository roleRepository;
    private final RoleMapper roleMapper;

    public DTORole createRole(DTORole role) {
        RoleEntity entity = roleMapper.toEntity(role);
        RoleEntity saved = roleRepository.save(entity);
        return roleMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public List<DTORole> listRoles() {
        return roleMapper.toDtoList(roleRepository.findAll());
    }

    @Transactional(readOnly = true)
    public DTORole getRole(String id) {
        UUID uuid = parseUUID(id);
        RoleEntity entity = roleRepository.findById(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Role not found with id: " + id));
        return roleMapper.toDto(entity);
    }

    public DTORole updateRole(String id, DTORole role) {
        UUID uuid = parseUUID(id);
        RoleEntity entity = roleRepository.findById(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Role not found with id: " + id));

        roleMapper.updateEntityFromDto(role, entity);
        RoleEntity saved = roleRepository.save(entity);
        return roleMapper.toDto(saved);
    }

    public DTORole patchRole(String id, Map<String, Object> updates) {
        UUID uuid = parseUUID(id);
        RoleEntity entity = roleRepository.findById(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Role not found with id: " + id));

        // Apply partial updates
        if (updates.containsKey("name")) {
            entity.setName((String) updates.get("name"));
        }
        if (updates.containsKey("description")) {
            entity.setDescription((String) updates.get("description"));
        }

        RoleEntity saved = roleRepository.save(entity);
        return roleMapper.toDto(saved);
    }

    public void deleteRole(String id) {
        UUID uuid = parseUUID(id);
        if (!roleRepository.existsById(uuid)) {
            throw new EntityNotFoundException("Role not found with id: " + id);
        }
        roleRepository.deleteById(uuid);
    }

    private UUID parseUUID(String id) {
        try {
            return UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid UUID format: " + id);
        }
    }
}
