package p200e5;

import android.view.Surface;
import androidx.media3.common.util.C4176a;

/* compiled from: SurfaceInfo.java */
/* renamed from: e5.a0 */
/* loaded from: classes.dex */
public final class C23996a0 {

    /* renamed from: a */
    public final Surface f84254a;

    /* renamed from: b */
    public final int f84255b;

    /* renamed from: c */
    public final int f84256c;

    /* renamed from: d */
    public final int f84257d;

    public C23996a0(Surface surface, int i14, int i15) {
        this(surface, i14, i15, 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23996a0)) {
            return false;
        }
        C23996a0 c23996a0 = (C23996a0) obj;
        return this.f84255b == c23996a0.f84255b && this.f84256c == c23996a0.f84256c && this.f84257d == c23996a0.f84257d && this.f84254a.equals(c23996a0.f84254a);
    }

    public int hashCode() {
        return (((((this.f84254a.hashCode() * 31) + this.f84255b) * 31) + this.f84256c) * 31) + this.f84257d;
    }

    public C23996a0(Surface surface, int i14, int i15, int i16) {
        C4176a.m19071b(i16 == 0 || i16 == 90 || i16 == 180 || i16 == 270, "orientationDegrees must be 0, 90, 180, or 270");
        this.f84254a = surface;
        this.f84255b = i14;
        this.f84256c = i15;
        this.f84257d = i16;
    }
}
