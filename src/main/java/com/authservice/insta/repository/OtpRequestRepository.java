package com.authservice.insta.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.authservice.insta.entity.OtpRequest;

public interface OtpRequestRepository extends JpaRepository<OtpRequest,Long> {

}
