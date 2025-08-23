package com.quantummetric.instrument.internal;

import java.util.HashMap;
import java.util.Map;

/* renamed from: com.quantummetric.instrument.internal.dr */
/* loaded from: classes11.dex */
public final class C20006dr extends HashMap<String, Object> implements InterfaceC19972cl {

    /* renamed from: a */
    private boolean f67659a;

    public C20006dr() {
        this.f67659a = false;
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19972cl
    /* renamed from: a */
    public final byte[] mo56647a() {
        return C20020ed.m57252f(C20020ed.m57201a((Map<String, ?>) this).toString());
    }

    @Override // com.quantummetric.instrument.internal.InterfaceC19972cl
    /* renamed from: b */
    public final String mo56648b() {
        return C20020ed.m57201a((Map<String, ?>) this).toString();
    }

    /* renamed from: c */
    public final C20006dr m57076c() {
        this.f67659a = true;
        return this;
    }

    /* renamed from: d */
    public final boolean m57077d() {
        return this.f67659a;
    }

    public C20006dr(HashMap<String, Object> map) {
        super(map);
        this.f67659a = false;
    }
}
