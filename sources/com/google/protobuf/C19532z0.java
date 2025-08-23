package com.google.protobuf;

/* compiled from: NewInstanceSchemas.java */
/* renamed from: com.google.protobuf.z0 */
/* loaded from: classes11.dex */
public final class C19532z0 {

    /* renamed from: a */
    public static final InterfaceC19528x0 f64759a = m55071c();

    /* renamed from: b */
    public static final InterfaceC19528x0 f64760b = new C19530y0();

    /* renamed from: a */
    public static InterfaceC19528x0 m55069a() {
        return f64759a;
    }

    /* renamed from: b */
    public static InterfaceC19528x0 m55070b() {
        return f64760b;
    }

    /* renamed from: c */
    public static InterfaceC19528x0 m55071c() {
        try {
            return (InterfaceC19528x0) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
