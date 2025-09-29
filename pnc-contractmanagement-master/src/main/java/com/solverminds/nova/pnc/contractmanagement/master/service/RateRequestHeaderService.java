package com.solverminds.nova.pnc.contractmanagement.master.service;

import com.solverminds.nova.pnc.contractmanagement.master.dto.RateRequestHeaderRequest;
import com.solverminds.nova.pnc.contractmanagement.master.dto.RateRequestHeaderResponse;
import com.solverminds.nova.pnc.contractmanagement.master.entity.RateRequestHeader;
import com.solverminds.nova.pnc.contractmanagement.master.repository.RateRequestHeaderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Service
public class RateRequestHeaderService {

	private final RateRequestHeaderRepository repository;
	private static final Logger log = LogManager.getLogger(RateRequestHeaderService.class);

	public RateRequestHeaderService(RateRequestHeaderRepository repository) {
		this.repository = repository;
	}

    public RateRequestHeaderResponse create(RateRequestHeaderRequest request) {
        log.debug("Persisting RateRequestHeader requestNumber={}", request.getRequestNumber());
        RateRequestHeader entity = new RateRequestHeader();
        applyRequestToEntity(request, entity, true);
        entity.setCreatedDate(LocalDateTime.now());
        RateRequestHeader saved = repository.save(entity);
        log.info("Persisted RateRequestHeader requestNumber={}", saved.getRequestNumber());
        return mapToResponse(saved);
    }

    public Optional<RateRequestHeaderResponse> getById(String requestNumber) {
        log.debug("Find RateRequestHeader by requestNumber={}", requestNumber);
        return repository.findById(requestNumber).map(this::mapToResponse);
	}

	public List<RateRequestHeaderResponse> listAll() {
		log.debug("Find all RateRequestHeader");
		return repository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
	}

    public Optional<RateRequestHeaderResponse> update(String requestNumber, RateRequestHeaderRequest request) {
        return repository.findById(requestNumber).map(existing -> {
            log.debug("Updating RateRequestHeader requestNumber={}", requestNumber);
            applyRequestToEntity(request, existing, false);
            existing.setUpdatedBy(request.getUpdatedBy());
            existing.setUpdatedDate(LocalDateTime.now());
            RateRequestHeader saved = repository.save(existing);
            log.info("Updated RateRequestHeader requestNumber={}", saved.getRequestNumber());
            return mapToResponse(saved);
        });
    }

	private void applyRequestToEntity(RateRequestHeaderRequest request, RateRequestHeader entity, boolean isCreate) {
        entity.setRequestNumber(request.getRequestNumber());
        entity.setRequestType(request.getRequestType());
        entity.setAmendmentNumber(request.getAmendmentNumber());
        entity.setStatus(request.getStatus());
        entity.setContractFrom(request.getContractFrom());
        entity.setContractTo(request.getContractTo());
        entity.setAmendmentEffective(request.getAmendmentEffective());
        entity.setShipmentType(request.getShipmentType());
        entity.setFmcFlag(request.getFmcFlag());
        entity.setCustomerCode(request.getCustomerCode());
        entity.setCustomerName(request.getCustomerName());
        entity.setSalesPerson(request.getSalesPerson());
        entity.setSignatoryName(request.getSignatoryName());
        entity.setSignatoryTitle(request.getSignatoryTitle());
        entity.setRemarks(request.getRemarks());
        entity.setGri(request.getGri());
        entity.setTariffno(request.getTariffno());
        entity.setMqc(request.getMqc());
        entity.setSubmqc(request.getSubmqc());
        entity.setLiquidation(request.getLiquidation());
		if (isCreate) {
            entity.setCreatedBy(request.getCreatedBy());
			entity.setCreatedDate(LocalDateTime.now());
		}
	}

	private RateRequestHeaderResponse mapToResponse(RateRequestHeader entity) {
        RateRequestHeaderResponse resp = new RateRequestHeaderResponse();
        resp.setRequestNumber(entity.getRequestNumber());
        resp.setRequestType(entity.getRequestType());
        resp.setAmendmentNumber(entity.getAmendmentNumber());
        resp.setStatus(entity.getStatus());
        resp.setContractFrom(entity.getContractFrom());
        resp.setContractTo(entity.getContractTo());
        resp.setAmendmentEffective(entity.getAmendmentEffective());
        resp.setShipmentType(entity.getShipmentType());
        resp.setFmcFlag(entity.getFmcFlag());
        resp.setCustomerCode(entity.getCustomerCode());
        resp.setCustomerName(entity.getCustomerName());
        resp.setCreatedBy(entity.getCreatedBy());
        resp.setCreatedDate(entity.getCreatedDate());
        resp.setUpdatedBy(entity.getUpdatedBy());
        resp.setUpdatedDate(entity.getUpdatedDate());
        resp.setSalesPerson(entity.getSalesPerson());
        resp.setSignatoryName(entity.getSignatoryName());
        resp.setSignatoryTitle(entity.getSignatoryTitle());
        resp.setRemarks(entity.getRemarks());
        resp.setGri(entity.getGri());
        resp.setTariffno(entity.getTariffno());
        resp.setMqc(entity.getMqc());
        resp.setSubmqc(entity.getSubmqc());
        resp.setLiquidation(entity.getLiquidation());
		return resp;
	}
}


