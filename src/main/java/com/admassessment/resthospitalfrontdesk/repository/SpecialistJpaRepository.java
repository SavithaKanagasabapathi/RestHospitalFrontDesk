package com.admassessment.resthospitalfrontdesk.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Component;

import com.admassessment.resthospitalfrontdesk.domain.Specialist;

@Component
public interface SpecialistJpaRepository extends JpaRepository<Specialist, String> {

	@Query(value = "SELECT s FROM Specialist s WHERE s.type= :type and s.hospitalId= :hospitalId")
	List<Specialist> findByTypeAndHospitalId(@Param("type") String type, @Param("hospitalId") int hospitalId);

}
