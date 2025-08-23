package com.google.crypto.tink.shaded.protobuf;

/* compiled from: MapFieldSchemas.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.n0 */
/* loaded from: classes10.dex */
public final class C19257n0 {

    /* renamed from: a */
    public static final InterfaceC19251l0 f63580a = m52916c();

    /* renamed from: b */
    public static final InterfaceC19251l0 f63581b = new C19254m0();

    /* renamed from: a */
    public static InterfaceC19251l0 m52914a() {
        return f63580a;
    }

    /* renamed from: b */
    public static InterfaceC19251l0 m52915b() {
        return f63581b;
    }

    /* renamed from: c */
    public static InterfaceC19251l0 m52916c() {
        try {
            return (InterfaceC19251l0) Class.forName("com.google.crypto.tink.shaded.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
