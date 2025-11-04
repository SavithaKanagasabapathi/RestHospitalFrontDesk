package com.admassessment.resthospitalfrontdesk.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.admassessment.resthospitalfrontdesk.configuration.HospitalFrontDeskConfiguration;
import com.admassessment.resthospitalfrontdesk.domain.Specialist;
import com.admassessment.resthospitalfrontdesk.exception.DataNotFoundException;
import com.admassessment.resthospitalfrontdesk.repository.SpecialistJpaRepository;

@RestController
public class RestHospitalFrontDeskController {

	@Autowired
	private SpecialistJpaRepository specialistJpaRepository;

	@Autowired
	HospitalFrontDeskConfiguration config;

	// Requirement 4 (Using Rest Template, retrieve specialists details based on
	// type and hospital id)
	@GetMapping(path = "/type/{type}/hospitalId/{hospitalId}", produces = { MediaType.APPLICATION_JSON_VALUE,
			MediaType.APPLICATION_XML_VALUE })
	public List<Specialist> retrieveParticularSpecialistDetail(@PathVariable(value = "type") String type,
			@PathVariable(value = "hospitalId") String hospitalId) throws DataNotFoundException {
		Map<String, String> uriVariables = new HashMap<>();
		uriVariables.put("host", config.getHost());
		uriVariables.put("port", String.valueOf(config.getPort()));
		uriVariables.put("type", type);
		uriVariables.put("hospitalId", hospitalId);
		try {
			ResponseEntity<List<Specialist>> responseEntity = new RestTemplate().exchange(
					"http://{host}:{port}/specialists/{type}/{hospitalId}", HttpMethod.GET, null,
					new ParameterizedTypeReference<List<Specialist>>() {
					}, uriVariables);
			if (responseEntity != null && responseEntity.hasBody()) {
				List<Specialist> response = responseEntity.getBody();
				System.out.println("response:" + responseEntity.getBody());
				return response;
			} else {
				throw new DataNotFoundException("The data you are looking for is not available!");
			}
		} catch (RestClientException e) {
			throw new DataNotFoundException("The data you are looking for is not available!");
		}
	}

	@GetMapping(path = "/specialists/{type}/{hospitalId}", produces = { MediaType.APPLICATION_JSON_VALUE,
			MediaType.APPLICATION_XML_VALUE })
	public List<Specialist> retrieveSpecialistDetailsByTypeAndHosId(@PathVariable(value = "type") String type,
			@PathVariable(value = "hospitalId") int hospitalId) throws DataNotFoundException {
		System.out.println("Type :" + type + " HospitalId :" + hospitalId);
		List<Specialist> list = specialistJpaRepository.findByTypeAndHospitalId(type, hospitalId);
		if (list.isEmpty()) {
			throw new DataNotFoundException("The data you are looking for is not available!");
		}
		return list;
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	@GetMapping(path = "/specialists", produces = { MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE })
	@Cacheable(value = "specialists")
	public ResponseEntity retrieveSpecialistsDetails() {
		return new ResponseEntity(specialistJpaRepository.findAll(), HttpStatus.OK);
	}

}
