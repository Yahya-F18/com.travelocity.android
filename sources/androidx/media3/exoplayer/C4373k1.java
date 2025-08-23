package androidx.media3.exoplayer;

import androidx.media3.common.util.C4176a;
import mm3.C52605m;

/* compiled from: LoadingInfo.java */
/* renamed from: androidx.media3.exoplayer.k1 */
/* loaded from: classes.dex */
public final class C4373k1 {

    /* renamed from: a */
    public final long f24173a;

    /* renamed from: b */
    public final float f24174b;

    /* renamed from: c */
    public final long f24175c;

    /* compiled from: LoadingInfo.java */
    /* renamed from: androidx.media3.exoplayer.k1$b */
    public static final class b {

        /* renamed from: a */
        public long f24176a;

        /* renamed from: b */
        public float f24177b;

        /* renamed from: c */
        public long f24178c;

        /* renamed from: d */
        public C4373k1 m20596d() {
            return new C4373k1(this);
        }

        /* renamed from: e */
        public b m20597e(long j14) {
            C4176a.m19070a(j14 >= 0 || j14 == -9223372036854775807L);
            this.f24178c = j14;
            return this;
        }

        /* renamed from: f */
        public b m20598f(long j14) {
            this.f24176a = j14;
            return this;
        }

        /* renamed from: g */
        public b m20599g(float f14) {
            C4176a.m19070a(f14 > 0.0f || f14 == -3.4028235E38f);
            this.f24177b = f14;
            return this;
        }

        public b() {
            this.f24176a = -9223372036854775807L;
            this.f24177b = -3.4028235E38f;
            this.f24178c = -9223372036854775807L;
        }

        public b(C4373k1 c4373k1) {
            this.f24176a = c4373k1.f24173a;
            this.f24177b = c4373k1.f24174b;
            this.f24178c = c4373k1.f24175c;
        }
    }

    /* renamed from: a */
    public b m20592a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4373k1)) {
            return false;
        }
        C4373k1 c4373k1 = (C4373k1) obj;
        return this.f24173a == c4373k1.f24173a && this.f24174b == c4373k1.f24174b && this.f24175c == c4373k1.f24175c;
    }

    public int hashCode() {
        return C52605m.m165272b(Long.valueOf(this.f24173a), Float.valueOf(this.f24174b), Long.valueOf(this.f24175c));
    }

    public C4373k1(b bVar) {
        this.f24173a = bVar.f24176a;
        this.f24174b = bVar.f24177b;
        this.f24175c = bVar.f24178c;
    }
}
