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
	private LocalDateTime expires_at;
	private boolean isUsed;
	private LocalDateTime created_at;
	
	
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
	public LocalDateTime getExpires_at() {
		return expires_at;
	}
	public void setExpires_at(LocalDateTime expires_at) {
		this.expires_at = expires_at;
	}
	public boolean isUsed() {
		return isUsed;
	}
	public void setUsed(boolean isUsed) {
		this.isUsed = isUsed;
	}
	public LocalDateTime getCreated_at() {
		return created_at;
	}
	public void setCreated_at(LocalDateTime created_at) {
		this.created_at = created_at;
	}
	
	
	

}
