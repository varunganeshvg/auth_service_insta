package com.authservice.insta.entity;

import java.time.LocalDateTime;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity	
@Table(name = "otp_requests")		
public class OtpRequest {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String identifier;
	private String otp_hash;
	private LocalDateTime expiresat;
	private boolean isUsed;
	private LocalDateTime createdat;
	
	
	public String getIdetifier() {
		return identifier;
	}
	public void setIdetifier(String idetifier) {
		this.identifier = idetifier;
	}
	public String getOtp_hash() {
		return otp_hash;
	}
	public void setOtp_hash(String otp_hash) {
		this.otp_hash = otp_hash;
	}
	public LocalDateTime getExpiresat() {
		return expiresat;
	}
	public void setExpiresat(LocalDateTime expiresat) {
		this.expiresat = expiresat;
	}
	public boolean isUsed() {
		return isUsed;
	}
	public void setUsed(boolean isUsed) {
		this.isUsed = isUsed;
	}
	public LocalDateTime getCreatedat() {
		return createdat;
	}
	public void setCreatedat(LocalDateTime createdat) {
		this.createdat = createdat;
	}
	
	
	

}
