package com.gcp.iot.web.cc.ts.util;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class PfapSessionRegistry {
    private final ConcurrentHashMap<String, PfapSession> map = new ConcurrentHashMap<>();

    public void register(PfapSession s) { map.put(s.getDvcId(), s); }
    public PfapSession get(String dvcId) {
        PfapSession s = map.get(dvcId);
        if (s != null && !s.isAlive()) { map.remove(dvcId); return null; }
        return s;
    }
    public List<PfapSession> getAll() {
        return (List<PfapSession>) map.values();
    }
    public void unregister(String dvcId) {
        PfapSession s = map.remove(dvcId);
        if (s != null) s.close();
    }
}
