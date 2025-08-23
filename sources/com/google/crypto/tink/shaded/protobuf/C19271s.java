package com.google.crypto.tink.shaded.protobuf;

/* compiled from: ExtensionSchemas.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.s */
/* loaded from: classes10.dex */
public final class C19271s {

    /* renamed from: a */
    public static final AbstractC19265q<?> f63658a = new C19268r();

    /* renamed from: b */
    public static final AbstractC19265q<?> f63659b = m53065c();

    /* renamed from: a */
    public static AbstractC19265q<?> m53063a() {
        AbstractC19265q<?> abstractC19265q = f63659b;
        if (abstractC19265q != null) {
            return abstractC19265q;
        }
        throw new IllegalStateException("Protobuf runtime is not correctly loaded.");
    }

    /* renamed from: b */
    public static AbstractC19265q<?> m53064b() {
        return f63658a;
    }

    /* renamed from: c */
    public static AbstractC19265q<?> m53065c() {
        try {
            return (AbstractC19265q) Class.forName("com.google.crypto.tink.shaded.protobuf.ExtensionSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }
}
