package com.google.protobuf;

/* compiled from: MapFieldSchemas.java */
/* renamed from: com.google.protobuf.p0 */
/* loaded from: classes11.dex */
public final class C19504p0 {

    /* renamed from: a */
    public static final InterfaceC19498n0 f64548a = m54704c();

    /* renamed from: b */
    public static final InterfaceC19498n0 f64549b = new C19501o0();

    /* renamed from: a */
    public static InterfaceC19498n0 m54702a() {
        return f64548a;
    }

    /* renamed from: b */
    public static InterfaceC19498n0 m54703b() {
        return f64549b;
    }

    /* renamed from: c */
    public static InterfaceC19498n0 m54704c() {
        try {
            return (InterfaceC19498n0) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
