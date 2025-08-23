package com.quantummetric.instrument.internal;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.quantummetric.instrument.internal.bw */
/* loaded from: classes11.dex */
public final class C19955bw {

    /* renamed from: a */
    private final Set<Integer> f67066a = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: a */
    public final void m56559a() {
        this.f67066a.clear();
    }

    /* renamed from: b */
    public final boolean m56561b(int i14) {
        return this.f67066a.contains(Integer.valueOf(i14));
    }

    /* renamed from: a */
    public final void m56560a(int i14) {
        this.f67066a.add(Integer.valueOf(i14));
    }
}
