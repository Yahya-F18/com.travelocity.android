package com.google.protobuf;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: Protobuf.java */
/* renamed from: com.google.protobuf.e1 */
/* loaded from: classes11.dex */
public final class C19472e1 {

    /* renamed from: c */
    public static final C19472e1 f64389c = new C19472e1();

    /* renamed from: b */
    public final ConcurrentMap<Class<?>, InterfaceC19487j1<?>> f64391b = new ConcurrentHashMap();

    /* renamed from: a */
    public final InterfaceC19490k1 f64390a = new C19489k0();

    /* renamed from: a */
    public static C19472e1 m54229a() {
        return f64389c;
    }

    /* renamed from: b */
    public InterfaceC19487j1<?> m54230b(Class<?> cls, InterfaceC19487j1<?> interfaceC19487j1) {
        C19531z.m55060b(cls, "messageType");
        C19531z.m55060b(interfaceC19487j1, "schema");
        return this.f64391b.putIfAbsent(cls, interfaceC19487j1);
    }

    /* renamed from: c */
    public <T> InterfaceC19487j1<T> m54231c(Class<T> cls) {
        C19531z.m55060b(cls, "messageType");
        InterfaceC19487j1<T> interfaceC19487j1Mo54554a = (InterfaceC19487j1) this.f64391b.get(cls);
        if (interfaceC19487j1Mo54554a == null) {
            interfaceC19487j1Mo54554a = this.f64390a.mo54554a(cls);
            InterfaceC19487j1<T> interfaceC19487j1 = (InterfaceC19487j1<T>) m54230b(cls, interfaceC19487j1Mo54554a);
            if (interfaceC19487j1 != null) {
                return interfaceC19487j1;
            }
        }
        return interfaceC19487j1Mo54554a;
    }

    /* renamed from: d */
    public <T> InterfaceC19487j1<T> m54232d(T t14) {
        return m54231c(t14.getClass());
    }
}
