package com.solverminds.nova.pnc.contractmanagement.master.controller;

import com.solverminds.nova.pnc.contractmanagement.master.dto.RateRequestHeaderRequest;
import com.solverminds.nova.pnc.contractmanagement.master.dto.RateRequestHeaderResponse;
import com.solverminds.nova.pnc.contractmanagement.master.service.RateRequestHeaderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@RestController
@RequestMapping("/api/rate-request-headers")
public class RateRequestHeaderController {

	private final RateRequestHeaderService service;
	private static final Logger log = LogManager.getLogger(RateRequestHeaderController.class);

	public RateRequestHeaderController(RateRequestHeaderService service) {
		this.service = service;
	}

    @PostMapping
    public ResponseEntity<RateRequestHeaderResponse> create(@RequestBody RateRequestHeaderRequest request) {
        log.info("Create RateRequestHeader requestNumber={} customerCode={}", request.getRequestNumber(), request.getCustomerCode());
        RateRequestHeaderResponse created = service.create(request);
        log.debug("Created entity requestNumber={}", created.getRequestNumber());
        return ResponseEntity.created(URI.create("/api/rate-request-headers/" + created.getRequestNumber())).body(created);
    }

    @GetMapping("/{requestNumber}")
    public ResponseEntity<RateRequestHeaderResponse> getById(@PathVariable String requestNumber) {
        log.debug("Fetching RateRequestHeader requestNumber={}", requestNumber);
        return service.getById(requestNumber).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

	@GetMapping
	public List<RateRequestHeaderResponse> listAll() {
		log.debug("Listing all RateRequestHeaders");
		return service.listAll();
	}

    @PutMapping("/{requestNumber}")
    public ResponseEntity<RateRequestHeaderResponse> update(@PathVariable String requestNumber, @RequestBody RateRequestHeaderRequest request) {
        log.info("Update RateRequestHeader requestNumber={} status={} mqc={}", requestNumber, request.getStatus(), request.getMqc());
        return service.update(requestNumber, request).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}


