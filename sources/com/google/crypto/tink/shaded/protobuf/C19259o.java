package com.google.crypto.tink.shaded.protobuf;

/* compiled from: ExtensionRegistryFactory.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.o */
/* loaded from: classes10.dex */
public final class C19259o {

    /* renamed from: a */
    public static final Class<?> f63582a = m52935c();

    /* renamed from: a */
    public static C19262p m52933a() {
        C19262p c19262pM52934b = m52934b("getEmptyRegistry");
        return c19262pM52934b != null ? c19262pM52934b : C19262p.f63591d;
    }

    /* renamed from: b */
    public static final C19262p m52934b(String str) {
        Class<?> cls = f63582a;
        if (cls == null) {
            return null;
        }
        try {
            return (C19262p) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static Class<?> m52935c() {
        try {
            return Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
