package com.explore.securityApp.repository;

import com.explore.securityApp.entity.PriceInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PriceInfoRepository extends JpaRepository<PriceInfo, Long> {

    List<PriceInfo> findByRoom_id(Long id);
}
