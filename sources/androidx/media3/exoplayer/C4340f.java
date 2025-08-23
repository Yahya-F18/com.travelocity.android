package androidx.media3.exoplayer;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;

/* compiled from: DecoderReuseEvaluation.java */
/* renamed from: androidx.media3.exoplayer.f */
/* loaded from: classes.dex */
public final class C4340f {

    /* renamed from: a */
    public final String f23762a;

    /* renamed from: b */
    public final C4165a f23763b;

    /* renamed from: c */
    public final C4165a f23764c;

    /* renamed from: d */
    public final int f23765d;

    /* renamed from: e */
    public final int f23766e;

    public C4340f(String str, C4165a c4165a, C4165a c4165a2, int i14, int i15) {
        C4176a.m19070a(i14 == 0 || i15 == 0);
        this.f23762a = C4176a.m19073d(str);
        this.f23763b = (C4165a) C4176a.m19074e(c4165a);
        this.f23764c = (C4165a) C4176a.m19074e(c4165a2);
        this.f23765d = i14;
        this.f23766e = i15;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4340f.class == obj.getClass()) {
            C4340f c4340f = (C4340f) obj;
            if (this.f23765d == c4340f.f23765d && this.f23766e == c4340f.f23766e && this.f23762a.equals(c4340f.f23762a) && this.f23763b.equals(c4340f.f23763b) && this.f23764c.equals(c4340f.f23764c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((527 + this.f23765d) * 31) + this.f23766e) * 31) + this.f23762a.hashCode()) * 31) + this.f23763b.hashCode()) * 31) + this.f23764c.hashCode();
    }
}
