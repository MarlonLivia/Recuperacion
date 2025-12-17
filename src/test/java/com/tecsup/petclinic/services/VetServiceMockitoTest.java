package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.VetDTO;
import com.tecsup.petclinic.entities.Vet;
import com.tecsup.petclinic.exceptions.VetNotFoundException;
import com.tecsup.petclinic.repositories.VetRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@Slf4j
@SpringBootTest
public class VetServiceMockitoTest {

    @Autowired
    private VetService vetService;

    @MockitoBean
    private VetRepository vetRepository;

    @Test
    public void testFindVetById() {

        Vet vetExpected = new Vet();
        vetExpected.setId(1);
        vetExpected.setFirstName("James");
        vetExpected.setLastName("Carter");

        Mockito.when(vetRepository.findById(1))
                .thenReturn(Optional.of(vetExpected));

        VetDTO vet = null;

        vet = vetService.findById(1);

        assertEquals(vetExpected.getFirstName(), vet.getFirstName());
        assertEquals(vetExpected.getLastName(), vet.getLastName());
    }
}
