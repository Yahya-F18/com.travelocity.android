package androidx.media3.exoplayer;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.source.InterfaceC4434l;

/* compiled from: MediaPeriodInfo.java */
/* renamed from: androidx.media3.exoplayer.n1 */
/* loaded from: classes.dex */
public final class C4399n1 {

    /* renamed from: a */
    public final InterfaceC4434l.b f24328a;

    /* renamed from: b */
    public final long f24329b;

    /* renamed from: c */
    public final long f24330c;

    /* renamed from: d */
    public final long f24331d;

    /* renamed from: e */
    public final long f24332e;

    /* renamed from: f */
    public final boolean f24333f;

    /* renamed from: g */
    public final boolean f24334g;

    /* renamed from: h */
    public final boolean f24335h;

    /* renamed from: i */
    public final boolean f24336i;

    public C4399n1(InterfaceC4434l.b bVar, long j14, long j15, long j16, long j17, boolean z14, boolean z15, boolean z16, boolean z17) {
        boolean z18 = true;
        C4176a.m19070a(!z17 || z15);
        C4176a.m19070a(!z16 || z15);
        if (z14 && (z15 || z16 || z17)) {
            z18 = false;
        }
        C4176a.m19070a(z18);
        this.f24328a = bVar;
        this.f24329b = j14;
        this.f24330c = j15;
        this.f24331d = j16;
        this.f24332e = j17;
        this.f24333f = z14;
        this.f24334g = z15;
        this.f24335h = z16;
        this.f24336i = z17;
    }

    /* renamed from: a */
    public C4399n1 m20817a(long j14) {
        return j14 == this.f24330c ? this : new C4399n1(this.f24328a, this.f24329b, j14, this.f24331d, this.f24332e, this.f24333f, this.f24334g, this.f24335h, this.f24336i);
    }

    /* renamed from: b */
    public C4399n1 m20818b(long j14) {
        return j14 == this.f24329b ? this : new C4399n1(this.f24328a, j14, this.f24330c, this.f24331d, this.f24332e, this.f24333f, this.f24334g, this.f24335h, this.f24336i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4399n1.class == obj.getClass()) {
            C4399n1 c4399n1 = (C4399n1) obj;
            if (this.f24329b == c4399n1.f24329b && this.f24330c == c4399n1.f24330c && this.f24331d == c4399n1.f24331d && this.f24332e == c4399n1.f24332e && this.f24333f == c4399n1.f24333f && this.f24334g == c4399n1.f24334g && this.f24335h == c4399n1.f24335h && this.f24336i == c4399n1.f24336i && C4197k0.m19242c(this.f24328a, c4399n1.f24328a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((527 + this.f24328a.hashCode()) * 31) + ((int) this.f24329b)) * 31) + ((int) this.f24330c)) * 31) + ((int) this.f24331d)) * 31) + ((int) this.f24332e)) * 31) + (this.f24333f ? 1 : 0)) * 31) + (this.f24334g ? 1 : 0)) * 31) + (this.f24335h ? 1 : 0)) * 31) + (this.f24336i ? 1 : 0);
    }
}
