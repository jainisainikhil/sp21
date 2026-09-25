package com.ps021.resource.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ps021.resource.entity.Resource;

public interface ResourceRepository extends JpaRepository<Resource, Long> {

}
