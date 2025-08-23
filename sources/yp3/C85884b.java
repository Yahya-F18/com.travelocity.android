package yp3;

/* compiled from: Dimension.java */
/* renamed from: yp3.b */
/* loaded from: classes11.dex */
public final class C85884b {

    /* renamed from: a */
    public final int f354182a;

    /* renamed from: b */
    public final int f354183b;

    /* renamed from: a */
    public int m269690a() {
        return this.f354183b;
    }

    /* renamed from: b */
    public int m269691b() {
        return this.f354182a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C85884b) {
            C85884b c85884b = (C85884b) obj;
            if (this.f354182a == c85884b.f354182a && this.f354183b == c85884b.f354183b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f354182a * 32713) + this.f354183b;
    }

    public String toString() {
        return this.f354182a + "x" + this.f354183b;
    }
}
