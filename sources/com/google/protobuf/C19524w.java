package com.google.protobuf;

/* compiled from: GeneratedMessageInfoFactory.java */
/* renamed from: com.google.protobuf.w */
/* loaded from: classes11.dex */
public class C19524w implements InterfaceC19510r0 {

    /* renamed from: a */
    public static final C19524w f64724a = new C19524w();

    /* renamed from: c */
    public static C19524w m55033c() {
        return f64724a;
    }

    @Override // com.google.protobuf.InterfaceC19510r0
    /* renamed from: a */
    public InterfaceC19507q0 mo54555a(Class<?> cls) {
        if (!AbstractC19527x.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (InterfaceC19507q0) AbstractC19527x.getDefaultInstance(cls.asSubclass(AbstractC19527x.class)).buildMessageInfo();
        } catch (Exception e14) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e14);
        }
    }

    @Override // com.google.protobuf.InterfaceC19510r0
    /* renamed from: b */
    public boolean mo54556b(Class<?> cls) {
        return AbstractC19527x.class.isAssignableFrom(cls);
    }
}
