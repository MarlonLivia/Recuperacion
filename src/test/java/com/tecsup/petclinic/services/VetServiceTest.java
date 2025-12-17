package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.VetDTO;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("h2")
@Slf4j
public class VetServiceTest {

    @Autowired
    private VetService vetService;

    @Test
    public void testFindAllVets() {

        List<VetDTO> vets = vetService.findAll();

        assertNotNull(vets);
        assertTrue(vets.size() > 0);
    }
    @Test
    public void testFindVetByIdOK() {

        VetDTO vet = vetService.findById(1);

        assertNotNull(vet);
        assertEquals(1, vet.getId());
    }
    @Test
    public void testFindVetByIdNull() {

        VetDTO vet = vetService.findById(999);

        assertNull(vet);
    }


}
