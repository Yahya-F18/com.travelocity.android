package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: Protobuf.java */
/* renamed from: androidx.datastore.preferences.protobuf.a1 */
/* loaded from: classes.dex */
public final class C3867a1 {

    /* renamed from: c */
    public static final C3867a1 f21485c = new C3867a1();

    /* renamed from: b */
    public final ConcurrentMap<Class<?>, InterfaceC3879e1<?>> f21487b = new ConcurrentHashMap();

    /* renamed from: a */
    public final InterfaceC3882f1 f21486a = new C3887h0();

    /* renamed from: a */
    public static C3867a1 m17081a() {
        return f21485c;
    }

    /* renamed from: b */
    public <T> void m17082b(T t14, InterfaceC3876d1 interfaceC3876d1, C3907o c3907o) throws IOException {
        m17085e(t14).mo17199i(t14, interfaceC3876d1, c3907o);
    }

    /* renamed from: c */
    public InterfaceC3879e1<?> m17083c(Class<?> cls, InterfaceC3879e1<?> interfaceC3879e1) {
        C3933z.m17878b(cls, "messageType");
        C3933z.m17878b(interfaceC3879e1, "schema");
        return this.f21487b.putIfAbsent(cls, interfaceC3879e1);
    }

    /* renamed from: d */
    public <T> InterfaceC3879e1<T> m17084d(Class<T> cls) {
        C3933z.m17878b(cls, "messageType");
        InterfaceC3879e1<T> interfaceC3879e1Mo17220a = (InterfaceC3879e1) this.f21487b.get(cls);
        if (interfaceC3879e1Mo17220a == null) {
            interfaceC3879e1Mo17220a = this.f21486a.mo17220a(cls);
            InterfaceC3879e1<T> interfaceC3879e1 = (InterfaceC3879e1<T>) m17083c(cls, interfaceC3879e1Mo17220a);
            if (interfaceC3879e1 != null) {
                return interfaceC3879e1;
            }
        }
        return interfaceC3879e1Mo17220a;
    }

    /* renamed from: e */
    public <T> InterfaceC3879e1<T> m17085e(T t14) {
        return m17084d(t14.getClass());
    }
}
