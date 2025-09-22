package com.example.Client.Services;
import com.example.Client.Models.ResourceMonitorRepository;
import com.example.Client.Models.resourceMonitor;
import jakarta.transaction.Transactional;
import oshi.SystemInfo;
import oshi.hardware.CentralProcessor;
import oshi.hardware.GlobalMemory;
import oshi.software.os.OSFileStore;
import oshi.software.os.OperatingSystem;
import org.springframework.stereotype.Service;

@Service
public class resourceMonitorManager {
    private final ResourceMonitorRepository repository;
    public resourceMonitorManager(ResourceMonitorRepository repository) {
        this.repository = repository;
    }

    public void getResources() throws InterruptedException {
        SystemInfo si = new SystemInfo();
        CentralProcessor cpu = si.getHardware().getProcessor();
        int cpuCores=cpu.getLogicalProcessorCount();
        long[] prevTicks = cpu.getSystemCpuLoadTicks();
        Thread.sleep(1000);
        long[] ticks = cpu.getSystemCpuLoadTicks();
        double cpuUsage = cpu.getSystemCpuLoadBetweenTicks(prevTicks) * 100;
        System.out.println("CPU cores: " + cpu.getLogicalProcessorCount());
        System.out.printf("CPU Usage: %.2f %%\n", cpuUsage);

        // Memory
        GlobalMemory memory = si.getHardware().getMemory();
        double totalMem = memory.getTotal()/ (1024 * 1024 * 1024);
        double availableMem = memory.getAvailable()/ (1024 * 1024 * 1024);
        double usedMem = totalMem - availableMem;


        System.out.println("Total RAM: " + totalMem  + " GB");
        System.out.println("Used RAM:  " + usedMem  + " GB");
        System.out.println("Used RAM:  " + availableMem  + " GB");

        SystemInfo systemInfo = new SystemInfo();
        OperatingSystem os = systemInfo.getOperatingSystem();
        System.out.println("=== ACCURATE DISK USAGE ===");
        long totalBytes=0,freeBytes=0,usedBytes=0;
        for (OSFileStore fs : os.getFileSystem().getFileStores()) {
            // These are the accurate methods for usage
            totalBytes += fs.getTotalSpace() / (1024 * 1024 * 1024);      // Total capacity
            freeBytes += fs.getFreeSpace() / (1024 * 1024 * 1024);        // Free space
            // Used space
            double usedPercent = (double) usedBytes / totalBytes * 100;
        }
        usedBytes = totalBytes - freeBytes;
        double usedPercent = (double) usedBytes / totalBytes * 100;
        System.out.println("Total: " + totalBytes / (1024 * 1024 * 1024) + " GB");
        System.out.println("Used: " + usedBytes / (1024 * 1024 * 1024) + " GB" +
                " (" + String.format("%.1f", usedPercent) + "%)");
        System.out.println("Free: " + freeBytes / (1024 * 1024 * 1024) + " GB");
        insertNewRow(
                cpuCores,
                cpuUsage,
                totalMem,
                usedMem,
                (int)totalBytes,
                (int)usedBytes

        );
    }
    private static String formatBytes(long bytes) {
        if (bytes < 1024) return bytes + " B";
        double kb = bytes / 1024.0;
        if (kb < 1024) return String.format("%.1f KB", kb);
        double mb = kb / 1024.0;
        if (mb < 1024) return String.format("%.1f MB", mb);
        double gb = mb / 1024.0;
        return String.format("%.1f GB", gb);
    }

    // Insert a new row
    @Transactional
    public resourceMonitor insertNewRow(int cpuCores, double cpuUsage,
                                        double totalRam, double usedRam,
                                        int diskSize, int diskUsed) {
        resourceMonitor monitor = new resourceMonitor();
        monitor.setCpuCores(cpuCores);
        monitor.setCpuUsage(cpuUsage);
        monitor.setTotalRam(totalRam);
        monitor.setUsedRam(usedRam);
        monitor.setDiskSize(diskSize);
        monitor.setDiskUsed(diskUsed);
        return repository.save(monitor);
    }

//    @Transactional
//    public resourceMonitor updateRowByServerName(Integer id, Integer cpuCores, Double cpuUsage,
//                                               Integer totalRam, Integer usedRam, String diskName,
//                                               Integer diskSize, Integer diskUsed) {
//        resourceMonitor monitor = repository.findByServerName(id)
//                .orElseThrow(() -> new RuntimeException("Resource not found with server name: " + id));
//
//        if (cpuCores != null) monitor.setCpuCores(cpuCores);
//        if (cpuUsage != null) monitor.setCpuUsage(cpuUsage);
//        if (totalRam != null) monitor.setTotalRam(totalRam);
//        if (usedRam != null) monitor.setUsedRam(usedRam);
//        if (diskName != null) monitor.setDiskName(diskName);
//        if (diskSize != null) monitor.setDiskSize(diskSize);
//        if (diskUsed != null) monitor.setDiskUsed(diskUsed);
//
//        return repository.save(monitor);
//    }
}

