package com.partnermanagement.server.service;

import com.partnermanagement.server.entity.PartnerEntity;
import com.partnermanagement.server.entity.RoleEntity;
import com.partnermanagement.server.mapper.PartnerMapper;
import com.partnermanagement.server.mapper.RoleMapper;
import com.partnermanagement.server.model.DTOPartner;
import com.partnermanagement.server.model.DTORole;
import com.partnermanagement.server.repository.PartnerRepository;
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
public class PartnerService {

    private final PartnerRepository partnerRepository;
    private final RoleRepository roleRepository;
    private final PartnerMapper partnerMapper;
    private final RoleMapper roleMapper;

    public DTOPartner createPartner(DTOPartner partner) {
        PartnerEntity entity = partnerMapper.toEntity(partner);
        PartnerEntity saved = partnerRepository.save(entity);
        return partnerMapper.toDto(saved);
    }

    @Transactional(readOnly = true)
    public List<DTOPartner> listPartners() {
        return partnerMapper.toDtoList(partnerRepository.findAll());
    }

    @Transactional(readOnly = true)
    public DTOPartner getPartner(String id) {
        UUID uuid = parseUUID(id);
        PartnerEntity entity = partnerRepository.findById(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Partner not found with id: " + id));
        return partnerMapper.toDto(entity);
    }

    public DTOPartner updatePartner(String id, DTOPartner partner) {
        UUID uuid = parseUUID(id);
        PartnerEntity entity = partnerRepository.findById(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Partner not found with id: " + id));

        partnerMapper.updateEntityFromDto(partner, entity);
        PartnerEntity saved = partnerRepository.save(entity);
        return partnerMapper.toDto(saved);
    }

    public DTOPartner patchPartner(String id, Map<String, Object> updates) {
        UUID uuid = parseUUID(id);
        PartnerEntity entity = partnerRepository.findById(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Partner not found with id: " + id));

        // Apply partial updates
        if (updates.containsKey("name")) {
            entity.setName((String) updates.get("name"));
        }
        if (updates.containsKey("email")) {
            entity.setEmail((String) updates.get("email"));
        }
        if (updates.containsKey("phone")) {
            entity.setPhone((String) updates.get("phone"));
        }
        if (updates.containsKey("address")) {
            entity.setAddress((String) updates.get("address"));
        }

        PartnerEntity saved = partnerRepository.save(entity);
        return partnerMapper.toDto(saved);
    }

    public void deletePartner(String id) {
        UUID uuid = parseUUID(id);
        if (!partnerRepository.existsById(uuid)) {
            throw new EntityNotFoundException("Partner not found with id: " + id);
        }
        partnerRepository.deleteById(uuid);
    }

    @Transactional(readOnly = true)
    public List<DTORole> getPartnerRoles(String id) {
        UUID uuid = parseUUID(id);
        PartnerEntity entity = partnerRepository.findById(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Partner not found with id: " + id));
        return roleMapper.toDtoList(entity.getRoles().stream().toList());
    }

    public void addRoleToPartner(String partnerId, String roleId) {
        UUID partnerUuid = parseUUID(partnerId);
        UUID roleUuid = parseUUID(roleId);

        PartnerEntity partner = partnerRepository.findById(partnerUuid)
                .orElseThrow(() -> new EntityNotFoundException("Partner not found with id: " + partnerId));

        RoleEntity role = roleRepository.findById(roleUuid)
                .orElseThrow(() -> new EntityNotFoundException("Role not found with id: " + roleId));

        partner.getRoles().add(role);
        partnerRepository.save(partner);
    }

    public void removeRoleFromPartner(String partnerId, String roleId) {
        UUID partnerUuid = parseUUID(partnerId);
        UUID roleUuid = parseUUID(roleId);

        PartnerEntity partner = partnerRepository.findById(partnerUuid)
                .orElseThrow(() -> new EntityNotFoundException("Partner not found with id: " + partnerId));

        RoleEntity role = roleRepository.findById(roleUuid)
                .orElseThrow(() -> new EntityNotFoundException("Role not found with id: " + roleId));

        partner.getRoles().remove(role);
        partnerRepository.save(partner);
    }

    private UUID parseUUID(String id) {
        try {
            return UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid UUID format: " + id);
        }
    }
}
