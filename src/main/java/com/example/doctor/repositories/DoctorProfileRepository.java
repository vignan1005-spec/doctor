package com.example.doctor.repositories;

import com.example.doctor.entities.DoctorProfile;
import com.example.doctor.entities.Specialization;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface DoctorProfileRepository extends JpaRepository<DoctorProfile, UUID> {

    // Use concat to build LIKE patterns and lower-case the param to match lower(...) usage
    @Query("select d from DoctorProfile d join d.specializations s where (:name is null or lower(d.user.firstName) like concat('%', lower(:name), '%') or lower(d.user.lastName) like concat('%', lower(:name), '%')) and (:spec is null or s.name = :spec)")
    Page<DoctorProfile> searchByNameAndSpecialization(@Param("name") String name, @Param("spec") String spec, Pageable pageable);

    List<DoctorProfile> findBySpecializations(Specialization specialization);
}
