package com.google.crypto.tink.shaded.protobuf;

/* compiled from: NewInstanceSchemas.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.x0 */
/* loaded from: classes10.dex */
public final class C19283x0 {

    /* renamed from: a */
    public static final InterfaceC19279v0 f63763a = m53188c();

    /* renamed from: b */
    public static final InterfaceC19279v0 f63764b = new C19281w0();

    /* renamed from: a */
    public static InterfaceC19279v0 m53186a() {
        return f63763a;
    }

    /* renamed from: b */
    public static InterfaceC19279v0 m53187b() {
        return f63764b;
    }

    /* renamed from: c */
    public static InterfaceC19279v0 m53188c() {
        try {
            return (InterfaceC19279v0) Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
