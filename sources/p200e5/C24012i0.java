package p200e5;

import androidx.media3.common.util.C4197k0;

/* compiled from: VideoSize.java */
/* renamed from: e5.i0 */
/* loaded from: classes.dex */
public final class C24012i0 {

    /* renamed from: e */
    public static final C24012i0 f84496e = new C24012i0(0, 0);

    /* renamed from: f */
    public static final String f84497f = C4197k0.m19193E0(0);

    /* renamed from: g */
    public static final String f84498g = C4197k0.m19193E0(1);

    /* renamed from: h */
    public static final String f84499h = C4197k0.m19193E0(2);

    /* renamed from: i */
    public static final String f84500i = C4197k0.m19193E0(3);

    /* renamed from: j */
    @Deprecated
    public static final InterfaceC24009h<C24012i0> f84501j = new C23997b();

    /* renamed from: a */
    public final int f84502a;

    /* renamed from: b */
    public final int f84503b;

    /* renamed from: c */
    public final int f84504c;

    /* renamed from: d */
    public final float f84505d;

    public C24012i0(int i14, int i15) {
        this(i14, i15, 0, 1.0f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C24012i0) {
            C24012i0 c24012i0 = (C24012i0) obj;
            if (this.f84502a == c24012i0.f84502a && this.f84503b == c24012i0.f84503b && this.f84504c == c24012i0.f84504c && this.f84505d == c24012i0.f84505d) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((217 + this.f84502a) * 31) + this.f84503b) * 31) + this.f84504c) * 31) + Float.floatToRawIntBits(this.f84505d);
    }

    public C24012i0(int i14, int i15, int i16, float f14) {
        this.f84502a = i14;
        this.f84503b = i15;
        this.f84504c = i16;
        this.f84505d = f14;
    }
}
