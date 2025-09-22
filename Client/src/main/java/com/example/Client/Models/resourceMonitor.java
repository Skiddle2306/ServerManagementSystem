package com.example.Client.Models;

import jakarta.persistence.*;
@Entity
@Table(name = "resourceMonitor")
public class resourceMonitor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private int cpuCores;
    private double cpuUsage;
    private double totalRam;
    private double usedRam;
    private String diskName;
    private int diskSize;
    private int diskUsed;
    public void setId(int id){
        this.id=id;
    }
//    public void setServerName(String serverName){
//        this.serverName = serverName;
//    }
    public void setCpuCores(int cpuCores){
        this.cpuCores = cpuCores;
    }
    public void setCpuUsage(double cpuUsage){
        this.cpuUsage=cpuUsage;
    }
    public void setTotalRam(double totalRam){
        this.totalRam = totalRam;
    }
    public void setUsedRam(double usedRam){
        this.usedRam=usedRam;
    }
    public void setDiskName(String diskName){
        this.diskName = diskName;
    }
    public void setDiskSize(int diskSize){
        this.diskSize=diskSize;
    }
    public void setDiskUsed(int diskUsed){
        this.diskUsed = diskUsed;
    }
}



