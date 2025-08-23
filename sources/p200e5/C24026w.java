package p200e5;

import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;

/* compiled from: PlaybackParameters.java */
/* renamed from: e5.w */
/* loaded from: classes.dex */
public final class C24026w {

    /* renamed from: d */
    public static final C24026w f84712d = new C24026w(1.0f);

    /* renamed from: e */
    public static final String f84713e = C4197k0.m19193E0(0);

    /* renamed from: f */
    public static final String f84714f = C4197k0.m19193E0(1);

    /* renamed from: g */
    @Deprecated
    public static final InterfaceC24009h<C24026w> f84715g = new C23997b();

    /* renamed from: a */
    public final float f84716a;

    /* renamed from: b */
    public final float f84717b;

    /* renamed from: c */
    public final int f84718c;

    public C24026w(float f14) {
        this(f14, 1.0f);
    }

    /* renamed from: a */
    public long m70769a(long j14) {
        return j14 * this.f84718c;
    }

    /* renamed from: b */
    public C24026w m70770b(float f14) {
        return new C24026w(f14, this.f84717b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C24026w.class == obj.getClass()) {
            C24026w c24026w = (C24026w) obj;
            if (this.f84716a == c24026w.f84716a && this.f84717b == c24026w.f84717b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + Float.floatToRawIntBits(this.f84716a)) * 31) + Float.floatToRawIntBits(this.f84717b);
    }

    public String toString() {
        return C4197k0.m19196G("PlaybackParameters(speed=%.2f, pitch=%.2f)", Float.valueOf(this.f84716a), Float.valueOf(this.f84717b));
    }

    public C24026w(float f14, float f15) {
        C4176a.m19070a(f14 > 0.0f);
        C4176a.m19070a(f15 > 0.0f);
        this.f84716a = f14;
        this.f84717b = f15;
        this.f84718c = Math.round(f14 * 1000.0f);
    }
}
