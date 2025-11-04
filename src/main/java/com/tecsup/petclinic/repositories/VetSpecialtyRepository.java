package com.tecsup.petclinic.repositories;

import com.tecsup.petclinic.entities.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VetSpecialtyRepository extends JpaRepository<VetSpecialty, VetSpecialtyId> {

    @Query(value = "SELECT s.* FROM specialties s JOIN vet_specialties vs ON s.id = vs.specialty_id WHERE vs.vet_id = :vetId", nativeQuery = true)
    List<Specialty> findSpecialtiesByVetId(@Param("vetId") Integer vetId);

    @Query(value = "SELECT v.* FROM vets v JOIN vet_specialties vs ON v.id = vs.vet_id WHERE vs.specialty_id = :specId", nativeQuery = true)
    List<Vet> findVetsBySpecialtyId(@Param("specId") Integer specId);
}
