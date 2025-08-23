package androidx.media3.common.util;

/* compiled from: Size.java */
/* renamed from: androidx.media3.common.util.a0 */
/* loaded from: classes.dex */
public final class C4177a0 {

    /* renamed from: c */
    public static final C4177a0 f22967c = new C4177a0(-1, -1);

    /* renamed from: d */
    public static final C4177a0 f22968d = new C4177a0(0, 0);

    /* renamed from: a */
    public final int f22969a;

    /* renamed from: b */
    public final int f22970b;

    public C4177a0(int i14, int i15) {
        C4176a.m19070a((i14 == -1 || i14 >= 0) && (i15 == -1 || i15 >= 0));
        this.f22969a = i14;
        this.f22970b = i15;
    }

    /* renamed from: a */
    public int m19080a() {
        return this.f22970b;
    }

    /* renamed from: b */
    public int m19081b() {
        return this.f22969a;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4177a0) {
            C4177a0 c4177a0 = (C4177a0) obj;
            if (this.f22969a == c4177a0.f22969a && this.f22970b == c4177a0.f22970b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i14 = this.f22970b;
        int i15 = this.f22969a;
        return ((i15 >>> 16) | (i15 << 16)) ^ i14;
    }

    public String toString() {
        return this.f22969a + "x" + this.f22970b;
    }
}
