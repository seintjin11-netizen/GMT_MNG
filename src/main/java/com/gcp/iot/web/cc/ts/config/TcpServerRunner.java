package com.gcp.iot.web.cc.ts.config;

import com.gcp.iot.web.cc.ts.util.PfapTcpServer;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class TcpServerRunner {

    private final PfapTcpServer tcpServer;

    public TcpServerRunner(PfapTcpServer tcpServer) {
        this.tcpServer = tcpServer;
    }

    @EventListener(ApplicationReadyEvent.class)
    @Async
    public void onApplicationReady() throws IOException {
        tcpServer.start();
    }
}
