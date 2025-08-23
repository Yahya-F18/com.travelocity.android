package qk3;

/* compiled from: BackendResponse.java */
/* renamed from: qk3.g */
/* loaded from: classes10.dex */
public abstract class AbstractC62595g {

    /* compiled from: BackendResponse.java */
    /* renamed from: qk3.g$a */
    public enum a {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    /* renamed from: a */
    public static AbstractC62595g m194854a() {
        return new C62590b(a.FATAL_ERROR, -1L);
    }

    /* renamed from: d */
    public static AbstractC62595g m194855d() {
        return new C62590b(a.INVALID_PAYLOAD, -1L);
    }

    /* renamed from: e */
    public static AbstractC62595g m194856e(long j14) {
        return new C62590b(a.OK, j14);
    }

    /* renamed from: f */
    public static AbstractC62595g m194857f() {
        return new C62590b(a.TRANSIENT_ERROR, -1L);
    }

    /* renamed from: b */
    public abstract long mo194847b();

    /* renamed from: c */
    public abstract a mo194848c();
}
