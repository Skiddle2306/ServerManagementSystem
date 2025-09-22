package com.example.Client.Models;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface logMonitorRepository extends JpaRepository<logMonitor,Long> {

}
