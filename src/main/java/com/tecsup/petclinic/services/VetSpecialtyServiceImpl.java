package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.VetSpecialty;
import com.tecsup.petclinic.entities.VetSpecialtyId;
import com.tecsup.petclinic.entities.Specialty;
import com.tecsup.petclinic.entities.Vet;
import com.tecsup.petclinic.repositories.VetSpecialtyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VetSpecialtyServiceImpl implements VetSpecialtyService {

    private final VetSpecialtyRepository vetSpecialtyRepository;

    @Override
    @Transactional
    public void assignSpecialtyToVet(Integer vetId, Integer specialtyId) {
        VetSpecialtyId id = new VetSpecialtyId(vetId, specialtyId);
        if (!vetSpecialtyRepository.existsById(id)) {
            VetSpecialty vs = new VetSpecialty();
            vs.setId(id);
            vetSpecialtyRepository.save(vs);
        }
    }

    @Override
    public List<Specialty> findSpecialtiesByVet(Integer vetId) {
        return vetSpecialtyRepository.findSpecialtiesByVetId(vetId);
    }

    @Override
    public List<Vet> findVetsBySpecialty(Integer specialtyId) {
        return vetSpecialtyRepository.findVetsBySpecialtyId(specialtyId);
    }

    @Override
    @Transactional
    public void deleteVetSpecialty(Integer vetId, Integer specialtyId) {
        VetSpecialtyId id = new VetSpecialtyId(vetId, specialtyId);
        vetSpecialtyRepository.findById(id).ifPresent(vetSpecialtyRepository::delete);
    }
}
