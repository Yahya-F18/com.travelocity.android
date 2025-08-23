package co3;

/* compiled from: Protobuf.java */
/* renamed from: co3.d */
/* loaded from: classes10.dex */
public @interface InterfaceC8478d {

    /* compiled from: Protobuf.java */
    /* renamed from: co3.d$a */
    public enum a {
        DEFAULT,
        SIGNED,
        FIXED
    }

    a intEncoding() default a.DEFAULT;

    int tag();
}
