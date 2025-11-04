package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Specialty;
import com.tecsup.petclinic.entities.Vet;

import java.util.List;

public interface VetSpecialtyService {

    void assignSpecialtyToVet(Integer vetId, Integer specialtyId);

    List<Specialty> findSpecialtiesByVet(Integer vetId);

    List<Vet> findVetsBySpecialty(Integer specialtyId);

    void deleteVetSpecialty(Integer vetId, Integer specialtyId);
}
