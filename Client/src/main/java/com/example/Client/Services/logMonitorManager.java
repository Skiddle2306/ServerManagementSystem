package com.example.Client.Services;

import com.example.Client.Models.logMonitor;
import com.example.Client.Models.logMonitorRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Timestamp;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class logMonitorManager {
    private final logMonitorRepository repository;
    public logMonitorManager(logMonitorRepository repository){
        this.repository=repository;
    }
    public  void readLogs() throws IOException {
        String filePath = "/var/log/nginx/access.log";

        String regex = "^(\\S+) \\S+ \\S+ \\[(.+?)\\] \"(\\S+) (\\S+) .*?\" (\\d{3}) (\\d+|-) \"(.*?)\" \"(.*?)\"";
        Pattern pattern = Pattern.compile(regex);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MMM/yyyy:HH:mm:ss Z", Locale.ENGLISH);

        // Map<userKey, [start, end]>
        Map<String, Timestamp[]> sessions = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                Matcher m = pattern.matcher(line);
                if (m.find()) {
                    String ip = m.group(1);
                    String userAgent = m.group(8);
                    String path = m.group(4);
                    String timeString = m.group(2);
                    ZonedDateTime zdt = ZonedDateTime.parse(timeString, formatter);
                    Timestamp timestamp = Timestamp.from(zdt.toInstant());

                    // Unique key per user
                    String userKey = ip + "|" + userAgent + "|" + path;

                    sessions.compute(userKey, (key, times) -> {
                        if (times == null) {
                            return new Timestamp[]{timestamp, timestamp};
                        } else {
                            if (timestamp.before(times[0])) {
                                times[0] = timestamp; // start
                            }
                            if (timestamp.after(times[1])) {
                                times[1] = timestamp; // end
                            }
                            return times;
                        }
                    });
                }
            }
        }

        // Print results (easy to adapt for DB insertion)
        for (Map.Entry<String, Timestamp[]> entry : sessions.entrySet()) {
            String[] parts = entry.getKey().split("\\|", 3);
            String ip = parts[0];
            String userAgent = parts.length > 1 ? parts[1] : "";
            String path = parts.length > 2 ? parts[2] : "";
            Timestamp start = entry.getValue()[0];
            Timestamp end = entry.getValue()[1];
            int duration=(int)((end.getTime() - start.getTime()) / 1000);
            System.out.println("User Session:");
            System.out.println("  IP:        " + ip);
            System.out.println("  UserAgent: " + userAgent);
            System.out.println("  Start:     " + start);
            System.out.println("  End:       " + end);
            System.out.println("  Path:      " + path);
            System.out.println("  Duration:  " + (end.getTime() - start.getTime()) / 1000 + " seconds");
            System.out.println();
            insertNewRow(
                    ip,
                    userAgent,
                    start,
                    end,
                    duration,
                    path
            );
        }
    }
    @Transactional
    public logMonitor insertNewRow(String ip,String ua,Timestamp start,Timestamp stop,int duration,String path) {
        logMonitor monitor = new logMonitor();
        monitor.setIp(ip);
        monitor.setUa(ua);
        monitor.setStart(start);
        monitor.setStop(stop);
        monitor.setDuration(duration);
        monitor.setPath(path);
        return repository.save(monitor);
    }
}
