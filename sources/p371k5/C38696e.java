package p371k5;

import java.io.File;

/* compiled from: CacheSpan.java */
/* renamed from: k5.e */
/* loaded from: classes.dex */
public class C38696e implements Comparable<C38696e> {

    /* renamed from: d */
    public final String f149631d;

    /* renamed from: e */
    public final long f149632e;

    /* renamed from: f */
    public final long f149633f;

    /* renamed from: g */
    public final boolean f149634g;

    /* renamed from: h */
    public final File f149635h;

    /* renamed from: i */
    public final long f149636i;

    public C38696e(String str, long j14, long j15, long j16, File file) {
        this.f149631d = str;
        this.f149632e = j14;
        this.f149633f = j15;
        this.f149634g = file != null;
        this.f149635h = file;
        this.f149636i = j16;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C38696e c38696e) {
        if (!this.f149631d.equals(c38696e.f149631d)) {
            return this.f149631d.compareTo(c38696e.f149631d);
        }
        long j14 = this.f149632e - c38696e.f149632e;
        if (j14 == 0) {
            return 0;
        }
        return j14 < 0 ? -1 : 1;
    }

    /* renamed from: b */
    public boolean m115682b() {
        return !this.f149634g;
    }

    /* renamed from: i */
    public boolean m115683i() {
        return this.f149633f == -1;
    }

    public String toString() {
        return "[" + this.f149632e + ", " + this.f149633f + "]";
    }
}
