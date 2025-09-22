package com.example.Client.Controllers;

import com.example.Client.Services.logMonitorManager;
import com.example.Client.Services.resourceMonitorManager;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.IOException;

@Controller
public class homeController {
   private final resourceMonitorManager resourceMonitor;
   private final logMonitorManager logMonitor;
    public homeController(resourceMonitorManager monitor, logMonitorManager logMonitor) {
        this.resourceMonitor = monitor;
        this.logMonitor = logMonitor;
    }


    @RequestMapping("/api/getResource")
    public void sendResource() throws InterruptedException {
        resourceMonitor.getResources();
    }
    @RequestMapping("/api/getLog")
    public void sendLogs() throws IOException {
        logMonitor.readLogs();
    }
}
