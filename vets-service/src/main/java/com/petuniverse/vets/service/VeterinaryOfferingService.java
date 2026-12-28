package com.petuniverse.vets.service;

import java.math.BigDecimal;
import java.util.List;

import com.petuniverse.vets.domain.VeterinaryOffering;
import com.petuniverse.vets.repository.VeterinaryOfferingRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@Transactional
public class VeterinaryOfferingService {

	private final VeterinaryOfferingRepository offeringRepository;
	private final VetService vetService;

	public VeterinaryOfferingService(VeterinaryOfferingRepository offeringRepository, VetService vetService) {
		this.offeringRepository = offeringRepository;
		this.vetService = vetService;
	}

	@Transactional(readOnly = true)
	public List<VeterinaryOffering> findAll(Long vetId) {
		if (vetId != null) {
			vetService.assertVetExists(vetId);
			return offeringRepository.findByVetId(vetId);
		}
		return offeringRepository.findAll();
	}

	@Transactional(readOnly = true)
	public List<VeterinaryOffering> findForVet(Long vetId) {
		vetService.assertVetExists(vetId);
		return offeringRepository.findByVetId(vetId);
	}

	@Transactional(readOnly = true)
	public VeterinaryOffering getById(Long id) {
		return offeringRepository.findById(id)
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Veterinary service not found"));
	}

	public VeterinaryOffering create(VeterinaryOffering offering) {
		vetService.assertVetExists(offering.getVetId());
		if (offering.getPrice().compareTo(BigDecimal.ZERO) < 0) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Price must not be negative");
		}
		return offeringRepository.save(offering);
	}

	public VeterinaryOffering update(Long id, String name, String description, BigDecimal price) {
		if (price.compareTo(BigDecimal.ZERO) < 0) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Price must not be negative");
		}
		VeterinaryOffering offering = getById(id);
		offering.setName(name);
		offering.setDescription(description);
		offering.setPrice(price);
		return offering;
	}

	public void delete(Long id) {
		offeringRepository.delete(getById(id));
	}
}