package androidx.datastore.preferences.protobuf;

/* compiled from: GeneratedMessageInfoFactory.java */
/* renamed from: androidx.datastore.preferences.protobuf.w */
/* loaded from: classes.dex */
public class C3927w implements InterfaceC3908o0 {

    /* renamed from: a */
    public static final C3927w f21803a = new C3927w();

    /* renamed from: c */
    public static C3927w m17826c() {
        return f21803a;
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3908o0
    /* renamed from: a */
    public InterfaceC3905n0 mo17326a(Class<?> cls) {
        if (!AbstractC3929x.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: " + cls.getName());
        }
        try {
            return (InterfaceC3905n0) AbstractC3929x.m17833q(cls.asSubclass(AbstractC3929x.class)).m17841j();
        } catch (Exception e14) {
            throw new RuntimeException("Unable to get message info for " + cls.getName(), e14);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.InterfaceC3908o0
    /* renamed from: b */
    public boolean mo17327b(Class<?> cls) {
        return AbstractC3929x.class.isAssignableFrom(cls);
    }
}
