package com.ps021.circulation.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ps021.circulation.entity.Circulation;

public interface CirculationRepository extends JpaRepository<Circulation, Long> {

}
