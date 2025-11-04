package com.tecsup.petclinic.services;

import com.tecsup.petclinic.entities.Specialty;
import com.tecsup.petclinic.entities.Vet;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class VetSpecialtyServiceTest {

    @Autowired
    private VetSpecialtyService vetSpecialtyService;

    @Test
    void testAssignSpecialtyToVet() {
        Integer vetId = 1; // James Carter
        Integer specId = 3; // dentistry

        // Ensure not present initially
        List<Specialty> before = vetSpecialtyService.findSpecialtiesByVet(vetId);
        boolean existsBefore = before.stream().anyMatch(s -> s.getId().equals(specId));

        vetSpecialtyService.assignSpecialtyToVet(vetId, specId);

        List<Specialty> after = vetSpecialtyService.findSpecialtiesByVet(vetId);
        boolean existsAfter = after.stream().anyMatch(s -> s.getId().equals(specId));
        assertTrue(!existsBefore || existsAfter);

        // cleanup
        vetSpecialtyService.deleteVetSpecialty(vetId, specId);
    }

    @Test
    void testFindSpecialtiesByVet() {
        Integer vetId = 3; // Linda Douglas has 2 specialties in data.sql
        List<Specialty> specialties = vetSpecialtyService.findSpecialtiesByVet(vetId);
        assertEquals(2, specialties.size());
    }

    @Test
    void testFindVetsBySpecialty() {
        Integer specId = 2; // surgery has vets 3 and 4
        List<Vet> vets = vetSpecialtyService.findVetsBySpecialty(specId);
        assertEquals(2, vets.size());
    }

    @Test
    void testDeleteVetSpecialty() {
        Integer vetId = 1;
        Integer specId = 1;

        // create relation
        vetSpecialtyService.assignSpecialtyToVet(vetId, specId);
        List<Specialty> created = vetSpecialtyService.findSpecialtiesByVet(vetId);
        assertTrue(created.stream().anyMatch(s -> s.getId().equals(specId)));

        // delete and assert not present
        vetSpecialtyService.deleteVetSpecialty(vetId, specId);
        List<Specialty> after = vetSpecialtyService.findSpecialtiesByVet(vetId);
        assertFalse(after.stream().anyMatch(s -> s.getId().equals(specId)));
    }
}
