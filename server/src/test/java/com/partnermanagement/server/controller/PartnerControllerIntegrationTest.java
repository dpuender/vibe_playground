package com.partnermanagement.server.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.partnermanagement.server.entity.PartnerEntity;
import com.partnermanagement.server.entity.RoleEntity;
import com.partnermanagement.server.model.DTOPartner;
import com.partnermanagement.server.model.DTOPartnerRoleAssignment;
import com.partnermanagement.server.repository.PartnerRepository;
import com.partnermanagement.server.repository.RoleRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@Testcontainers
@Transactional
class PartnerControllerIntegrationTest {

    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PartnerRepository partnerRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        partnerRepository.deleteAll();
        roleRepository.deleteAll();
    }

    @Test
    void createPartnerTest() throws Exception {
        DTOPartner partner = new DTOPartner();
        partner.setName("Test Partner");
        partner.setEmail("test@example.com");
        partner.setPhone("123456789");
        partner.setAddress("Test Street 1");

        mockMvc.perform(post("/v1/partners")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(partner)))
                .andExpect(status().isCreated());

        assertThat(partnerRepository.findAll()).hasSize(1);
        assertThat(partnerRepository.findAll().get(0).getName()).isEqualTo("Test Partner");
    }

    @Test
    void listPartnersTest() throws Exception {
        PartnerEntity p1 = new PartnerEntity();
        p1.setName("Partner 1");
        p1.setEmail("p1@example.com");
        partnerRepository.save(p1);

        PartnerEntity p2 = new PartnerEntity();
        p2.setName("Partner 2");
        p2.setEmail("p2@example.com");
        partnerRepository.save(p2);

        mockMvc.perform(get("/v1/partners"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].name", is("Partner 1")))
                .andExpect(jsonPath("$[1].name", is("Partner 2")));
    }

    @Test
    void getPartnerTest() throws Exception {
        PartnerEntity p = new PartnerEntity();
        p.setName("Single Partner");
        p.setEmail("single@example.com");
        p = partnerRepository.save(p);

        mockMvc.perform(get("/v1/partners/" + p.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("Single Partner")))
                .andExpect(jsonPath("$.email", is("single@example.com")));
    }

    @Test
    void getPartnerNotFoundTest() throws Exception {
        mockMvc.perform(get("/v1/partners/" + UUID.randomUUID()))
                .andExpect(status().isNotFound());
    }

    @Test
    void updatePartnerTest() throws Exception {
        PartnerEntity p = new PartnerEntity();
        p.setName("Old Name");
        p.setEmail("old@example.com");
        p = partnerRepository.save(p);

        DTOPartner update = new DTOPartner();
        update.setName("New Name");
        update.setEmail("new@example.com");

        mockMvc.perform(put("/v1/partners/" + p.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(update)))
                .andExpect(status().isOk());

        PartnerEntity updated = partnerRepository.findById(p.getId()).orElseThrow();
        assertThat(updated.getName()).isEqualTo("New Name");
        assertThat(updated.getEmail()).isEqualTo("new@example.com");
    }

    @Test
    void patchPartnerTest() throws Exception {
        PartnerEntity p = new PartnerEntity();
        p.setName("Original Name");
        p.setEmail("original@example.com");
        p.setPhone("999");
        p = partnerRepository.save(p);

        Map<String, Object> patch = Map.of("name", "Patched Name");

        mockMvc.perform(patch("/v1/partners/" + p.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(patch)))
                .andExpect(status().isOk());

        PartnerEntity patched = partnerRepository.findById(p.getId()).orElseThrow();
        assertThat(patched.getName()).isEqualTo("Patched Name");
        assertThat(patched.getEmail()).isEqualTo("original@example.com"); // Remains unchanged
        assertThat(patched.getPhone()).isEqualTo("999"); // Remains unchanged
    }

    @Test
    void deletePartnerTest() throws Exception {
        PartnerEntity p = new PartnerEntity();
        p.setName("To Delete");
        p.setEmail("delete@example.com");
        p = partnerRepository.save(p);

        mockMvc.perform(delete("/v1/partners/" + p.getId()))
                .andExpect(status().isNoContent());

        assertThat(partnerRepository.existsById(p.getId())).isFalse();
    }

    @Test
    void addRoleToPartnerTest() throws Exception {
        PartnerEntity p = new PartnerEntity();
        p.setName("Partner");
        p.setEmail("p@example.com");
        p = partnerRepository.save(p);

        RoleEntity r = new RoleEntity();
        r.setName("ADMIN");
        r.setDescription("Admin Role");
        r = roleRepository.save(r);

        DTOPartnerRoleAssignment assignment = new DTOPartnerRoleAssignment();
        assignment.setRoleId(r.getId().toString());

        mockMvc.perform(post("/v1/partners/" + p.getId() + "/roles")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(assignment)))
                .andExpect(status().isNoContent());

        PartnerEntity updatedPartner = partnerRepository.findById(p.getId()).orElseThrow();
        assertThat(updatedPartner.getRoles()).hasSize(1);
        assertThat(updatedPartner.getRoles().iterator().next().getName()).isEqualTo("ADMIN");
    }

    @Test
    void getPartnerRolesTest() throws Exception {
        RoleEntity r = new RoleEntity();
        r.setName("USER");
        r.setDescription("User Role");
        r = roleRepository.save(r);

        PartnerEntity p = new PartnerEntity();
        p.setName("Partner with Role");
        p.setEmail("role@example.com");
        p.getRoles().add(r);
        p = partnerRepository.save(p);

        mockMvc.perform(get("/v1/partners/" + p.getId() + "/roles"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].name", is("USER")));
    }

    @Test
    void removeRoleFromPartnerTest() throws Exception {
        RoleEntity r = new RoleEntity();
        r.setName("TEMP");
        r.setDescription("Temp Role");
        r = roleRepository.save(r);

        PartnerEntity p = new PartnerEntity();
        p.setName("Partner");
        p.setEmail("p@example.com");
        p.getRoles().add(r);
        p = partnerRepository.save(p);

        mockMvc.perform(delete("/v1/partners/" + p.getId() + "/roles/" + r.getId()))
                .andExpect(status().isNoContent());

        PartnerEntity updatedPartner = partnerRepository.findById(p.getId()).orElseThrow();
        assertThat(updatedPartner.getRoles()).isEmpty();
    }
}
