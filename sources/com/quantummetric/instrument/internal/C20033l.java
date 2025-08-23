package com.quantummetric.instrument.internal;

import java.util.HashSet;
import java.util.Iterator;

/* renamed from: com.quantummetric.instrument.internal.l */
/* loaded from: classes11.dex */
public final class C20033l {

    /* renamed from: a */
    private static final Object f67910a = new Object();

    /* renamed from: b */
    private final HashSet<InterfaceC19990db<a>> f67911b = new HashSet<>();

    /* renamed from: com.quantummetric.instrument.internal.l$a */
    public enum a {
        APP_SUSPEND,
        APP_RESUME,
        SDK_STOP,
        SDK_START,
        SDK_PAUSE,
        SDK_RESUME,
        ON_VIEW_STATES_CREATED
    }

    /* renamed from: a */
    public final void m57367a(InterfaceC19990db<a> interfaceC19990db) {
        synchronized (f67910a) {
            this.f67911b.add(interfaceC19990db);
        }
    }

    /* renamed from: a */
    public final void m57368a(a aVar) {
        synchronized (f67910a) {
            try {
                Iterator<InterfaceC19990db<a>> it = this.f67911b.iterator();
                while (it.hasNext()) {
                    it.next().mo56149a(aVar);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
