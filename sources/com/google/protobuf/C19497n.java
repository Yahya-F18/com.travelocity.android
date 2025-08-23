package com.google.protobuf;

/* compiled from: ExtensionRegistryFactory.java */
/* renamed from: com.google.protobuf.n */
/* loaded from: classes11.dex */
public final class C19497n {

    /* renamed from: a */
    public static final Class<?> f64535a = m54673c();

    /* renamed from: a */
    public static C19500o m54671a() {
        C19500o c19500oM54672b = m54672b("getEmptyRegistry");
        return c19500oM54672b != null ? c19500oM54672b : C19500o.f64543d;
    }

    /* renamed from: b */
    public static final C19500o m54672b(String str) {
        Class<?> cls = f64535a;
        if (cls == null) {
            return null;
        }
        try {
            return (C19500o) cls.getDeclaredMethod(str, null).invoke(null, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static Class<?> m54673c() {
        try {
            return Class.forName("com.google.protobuf.ExtensionRegistry");
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
