package net.interviewcodingchallenge.reactorinfo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Version;
import lombok.Data;
import lombok.ToString;

@Data
@ToString
@Entity
public class Reactor {
	
	@Id
	private String id;
	
	@Version
	private Integer version;
	
	private String type;
	
	private String manufacturer;
	
	private String serialNumber;
	
	private String description;
	
	private String facilityCode;
	
	private String locationDescription;


}
