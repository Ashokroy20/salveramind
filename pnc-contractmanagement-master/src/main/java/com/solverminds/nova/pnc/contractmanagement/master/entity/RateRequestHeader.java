package com.solverminds.nova.pnc.contractmanagement.master.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "rate_request_header")
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RateRequestHeader {

    @Id
    @Column(name = "request_number", nullable = false, length = 50)
    private String requestNumber;

	@Column(name = "request_type", length = 50)
	private String requestType;

	@Column(name = "amendment_number", length = 50)
	private int amendmentNumber;

	@Column(name = "status", length = 50)
	private String status;

	@Column(name = "contract_from")
	private LocalDate contractFrom;

	@Column(name = "contract_to")
	private LocalDate contractTo;

	@Column(name = "amendment_effective")
	private LocalDate amendmentEffective;

	@Column(name = "shipment_type", length = 50)
	private String shipmentType;

    @Column(name = "fmc_flag", length = 1)
	private String fmcFlag;

	@Column(name = "customer_code", length = 100)
	private String customerCode;

	@Column(name = "customer_name", length = 255)
	private String customerName;

    @Column(name = "created_by", length = 50)
	private String createdBy;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "updated_by", length = 50)
    private String updatedBy;

    @Column(name = "updated_date")
    private LocalDateTime updatedDate;

    @Column(name = "sales_person", length = 100)
	private String salesPerson;

    @Column(name = "signatory_name", length = 150)
	private String signatoryName;

    @Column(name = "signatory_title", length = 150)
	private String signatoryTitle;

    @Column(name = "remarks", length = 500)
	private String remarks;

    @Column(name = "gri", length = 10)
	private String gri;

    @Column(name = "tariffno", length = 50)
	private String tariffno;

    @Column(name = "mqc", length = 50)
    private String mqc;

    @Column(name = "submqc", length = 50)
    private String submqc;

	@Column(name = "liquidation", length = 50)
	private String liquidation;

}


