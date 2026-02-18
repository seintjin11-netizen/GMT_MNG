package com.gcp.iot.web.cc.ts.util;

import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

public class DelimitedXmlStreamReader implements Closeable {
    private static final byte[] DELIM = "</PFAP>".getBytes(StandardCharsets.UTF_8);
    private final InputStream in;
    private final ByteArrayOutputStream buf = new ByteArrayOutputStream(8192);

    public DelimitedXmlStreamReader(InputStream in) { this.in = in; }

    /** 다음 PFAP XML(구분자 포함). EOF면 null 반환. */
    public String nextMessage() throws IOException {
        byte[] chunk = new byte[4096];
        while (true) {
            int idx = indexOf(buf.toByteArray(), DELIM);
            if (idx >= 0) {
                byte[] all = buf.toByteArray();
                int end = idx + DELIM.length;
                String xml = new String(all, 0, end, StandardCharsets.UTF_8);
                ByteArrayOutputStream remain = new ByteArrayOutputStream();
                remain.write(all, end, all.length - end);
                buf.reset(); remain.writeTo(buf);
                return xml;
            }
            int n = in.read(chunk);
            if (n == -1) return null;
            buf.write(chunk, 0, n);
        }
    }

    private static int indexOf(byte[] hay, byte[] ned) {
        if (ned.length == 0) return 0;
        if (hay.length < ned.length) return -1;
        outer: for (int i=0; i<=hay.length-ned.length; i++) {
            for (int j=0; j<ned.length; j++) if (hay[i+j]!=ned[j]) continue outer;
            return i;
        }
        return -1;
    }

    @Override public void close() throws IOException { in.close(); }
}
