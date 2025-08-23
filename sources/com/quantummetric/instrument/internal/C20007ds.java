package com.quantummetric.instrument.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;

/* renamed from: com.quantummetric.instrument.internal.ds */
/* loaded from: classes11.dex */
public final class C20007ds extends ArrayList<C20006dr> implements InterfaceC19972cl {
    @Override // com.quantummetric.instrument.internal.InterfaceC19972cl
    /* renamed from: a */
    public final byte[] mo56647a() {
        return C20020ed.m57252f(m57078c().toString());
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19972cl
    /* renamed from: b */
    public final String mo56648b() {
        return m57078c().toString();
    }

    /* renamed from: c */
    public final JSONArray m57078c() {
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator<C20006dr> it = iterator();
            while (it.hasNext()) {
                jSONArray.put(C20020ed.m57201a((Map<String, ?>) it.next()));
            }
        } catch (Exception unused) {
        }
        return jSONArray;
    }
}
