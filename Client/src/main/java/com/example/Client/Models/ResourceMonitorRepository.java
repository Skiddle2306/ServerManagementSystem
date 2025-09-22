package com.example.Client.Models;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ResourceMonitorRepository extends JpaRepository<resourceMonitor, Long> {
//    Optional<resourceMonitor> findByServerName(Integer id);
}
