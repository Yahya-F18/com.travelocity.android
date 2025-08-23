package com.google.crypto.tink.shaded.protobuf;

/* compiled from: GeneratedMessageInfoFactory.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.x */
/* loaded from: classes10.dex */
public class C19282x implements InterfaceC19263p0 {

    /* renamed from: a */
    public static final C19282x f63762a = new C19282x();

    /* renamed from: c */
    public static C19282x m53185c() {
        return f63762a;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19263p0
    /* renamed from: a */
    public InterfaceC19260o0 mo52709a(Class<?> cls) {
        if (!AbstractC19284y.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (InterfaceC19260o0) AbstractC19284y.m53192n(cls.asSubclass(AbstractC19284y.class)).m53203g();
        } catch (Exception e14) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e14);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.InterfaceC19263p0
    /* renamed from: b */
    public boolean mo52710b(Class<?> cls) {
        return AbstractC19284y.class.isAssignableFrom(cls);
    }
}
