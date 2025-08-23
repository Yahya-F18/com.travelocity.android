package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: Protobuf.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.b1 */
/* loaded from: classes10.dex */
public final class C19222b1 {

    /* renamed from: c */
    public static final C19222b1 f63458c = new C19222b1();

    /* renamed from: b */
    public final ConcurrentMap<Class<?>, InterfaceC19234f1<?>> f63460b = new ConcurrentHashMap();

    /* renamed from: a */
    public final InterfaceC19237g1 f63459a = new C19242i0();

    /* renamed from: a */
    public static C19222b1 m52431a() {
        return f63458c;
    }

    /* renamed from: b */
    public <T> void m52432b(T t14, InterfaceC19231e1 interfaceC19231e1, C19262p c19262p) throws IOException {
        m52435e(t14).mo52580i(t14, interfaceC19231e1, c19262p);
    }

    /* renamed from: c */
    public InterfaceC19234f1<?> m52433c(Class<?> cls, InterfaceC19234f1<?> interfaceC19234f1) {
        C19218a0.m52413b(cls, "messageType");
        C19218a0.m52413b(interfaceC19234f1, "schema");
        return this.f63460b.putIfAbsent(cls, interfaceC19234f1);
    }

    /* renamed from: d */
    public <T> InterfaceC19234f1<T> m52434d(Class<T> cls) {
        C19218a0.m52413b(cls, "messageType");
        InterfaceC19234f1<T> interfaceC19234f1Mo52602a = (InterfaceC19234f1) this.f63460b.get(cls);
        if (interfaceC19234f1Mo52602a == null) {
            interfaceC19234f1Mo52602a = this.f63459a.mo52602a(cls);
            InterfaceC19234f1<T> interfaceC19234f1 = (InterfaceC19234f1<T>) m52433c(cls, interfaceC19234f1Mo52602a);
            if (interfaceC19234f1 != null) {
                return interfaceC19234f1;
            }
        }
        return interfaceC19234f1Mo52602a;
    }

    /* renamed from: e */
    public <T> InterfaceC19234f1<T> m52435e(T t14) {
        return m52434d(t14.getClass());
    }
}
