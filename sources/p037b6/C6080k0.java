package p037b6;

/* compiled from: SeekPoint.java */
/* renamed from: b6.k0 */
/* loaded from: classes12.dex */
public final class C6080k0 {

    /* renamed from: c */
    public static final C6080k0 f31826c = new C6080k0(0, 0);

    /* renamed from: a */
    public final long f31827a;

    /* renamed from: b */
    public final long f31828b;

    public C6080k0(long j14, long j15) {
        this.f31827a = j14;
        this.f31828b = j15;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C6080k0.class == obj.getClass()) {
            C6080k0 c6080k0 = (C6080k0) obj;
            if (this.f31827a == c6080k0.f31827a && this.f31828b == c6080k0.f31828b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f31827a) * 31) + ((int) this.f31828b);
    }

    public String toString() {
        return "[timeUs=" + this.f31827a + ", position=" + this.f31828b + "]";
    }
}
