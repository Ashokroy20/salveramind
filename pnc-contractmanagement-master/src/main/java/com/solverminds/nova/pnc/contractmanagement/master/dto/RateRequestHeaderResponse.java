package com.solverminds.nova.pnc.contractmanagement.master.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RateRequestHeaderResponse {

	private String requestNumber;
	private String requestType;
	private int amendmentNumber;
	private String status;
	private LocalDate contractFrom;
	private LocalDate contractTo;
	private LocalDate amendmentEffective;
	private String shipmentType;
	private String fmcFlag;
	private String customerCode;
	private String customerName;
	private String createdBy;
	private LocalDateTime createdDate;
	private String updatedBy;
	private LocalDateTime updatedDate;
	private String salesPerson;
	private String signatoryName;
	private String signatoryTitle;
	private String remarks;
	private String gri;
	private String tariffno;
	private String mqc;
	private String submqc;
	private String liquidation;
}


