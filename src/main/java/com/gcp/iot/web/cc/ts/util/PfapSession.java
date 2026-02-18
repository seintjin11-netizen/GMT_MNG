package com.gcp.iot.web.cc.ts.util;

import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class PfapSession implements Closeable {
    private final String deviceId; // 식별자(예: SenderID)
    private final String dvcId; // DB 내 DVC_ID
    private final Socket socket;
    private final OutputStream out;
    private final BlockingQueue<String> outbound = new LinkedBlockingQueue<>(1000);
    private volatile boolean running = true;
    private final Thread writer;

    public PfapSession(String deviceId, String dvcId, Socket socket) throws IOException {
        this.deviceId = deviceId;
        this.socket = socket;
        this.dvcId = dvcId;
        this.out = new BufferedOutputStream(socket.getOutputStream());
        this.writer = new Thread(this::runWriter, "pfap-writer-"+deviceId);
        this.writer.setDaemon(true);
        this.writer.start();
    }

    private void runWriter() {
        try {
            while (running) {
                String xml = outbound.take(); // 블로킹
                if (!xml.endsWith("</PFAP>")) xml += "</PFAP>"; // 구분자 보장
                out.write(xml.getBytes(StandardCharsets.UTF_8));
                out.flush();
            }
        } catch (InterruptedException ignore) {
            System.out.println("InterruptedException error");
        } catch (IOException ignore) {
            System.out.println("IOException error");
        } catch (Exception e) {
            System.out.println("Exception error");
        } finally {
            try { out.close(); } catch (IOException ignore) {}
            try { socket.close(); } catch (IOException ignore) {}
        }
    }

    public void send(String xml) {
        if (!running) throw new IllegalStateException("session closed");
        if (!outbound.offer(xml)) throw new IllegalStateException("send queue full");
    }

    public boolean isAlive() {
        return running && !socket.isClosed() && socket.isConnected();
    }

    public String getDeviceId() { return deviceId; }

    public String getDvcId() { return dvcId; }

    @Override public void close() {
        running = false;
        writer.interrupt();
        try { socket.close(); } catch (IOException ignore) {}
    }
}
