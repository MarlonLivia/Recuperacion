package com.tecsup.petclinic.services;

import com.tecsup.petclinic.dtos.VetDTO;
import com.tecsup.petclinic.entities.Vet;
import com.tecsup.petclinic.repositories.VetRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VetServiceImpl implements VetService {

    private final VetRepository vetRepository;

    public VetServiceImpl(VetRepository vetRepository) {
        this.vetRepository = vetRepository;
    }

    @Override
    public List<VetDTO> findAll() {
        return vetRepository.findAll()
                .stream()
                .map(v -> VetDTO.builder()
                        .id(v.getId())
                        .firstName(v.getFirstName())
                        .lastName(v.getLastName())
                        .build())
                .collect(Collectors.toList());
    }

    @Override
    public VetDTO findById(Integer id) {
        Vet v = vetRepository.findById(id).orElse(null);
        if (v == null) return null;

        return VetDTO.builder()
                .id(v.getId())
                .firstName(v.getFirstName())
                .lastName(v.getLastName())
                .build();
    }
}
