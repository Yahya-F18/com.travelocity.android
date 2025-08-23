package p597s6;

import androidx.media3.common.util.C4212y;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import java.io.IOException;
import p037b6.InterfaceC6093r;

/* compiled from: TrackFragment.java */
/* renamed from: s6.r */
/* loaded from: classes12.dex */
public final class C67948r {

    /* renamed from: a */
    public C67933c f271721a;

    /* renamed from: b */
    public long f271722b;

    /* renamed from: c */
    public long f271723c;

    /* renamed from: d */
    public long f271724d;

    /* renamed from: e */
    public int f271725e;

    /* renamed from: f */
    public int f271726f;

    /* renamed from: l */
    public boolean f271732l;

    /* renamed from: n */
    public C67947q f271734n;

    /* renamed from: p */
    public boolean f271736p;

    /* renamed from: q */
    public long f271737q;

    /* renamed from: r */
    public boolean f271738r;

    /* renamed from: g */
    public long[] f271727g = new long[0];

    /* renamed from: h */
    public int[] f271728h = new int[0];

    /* renamed from: i */
    public int[] f271729i = new int[0];

    /* renamed from: j */
    public long[] f271730j = new long[0];

    /* renamed from: k */
    public boolean[] f271731k = new boolean[0];

    /* renamed from: m */
    public boolean[] f271733m = new boolean[0];

    /* renamed from: o */
    public final C4212y f271735o = new C4212y();

    /* renamed from: a */
    public void m213366a(C4212y c4212y) {
        c4212y.m19415l(this.f271735o.m19408e(), 0, this.f271735o.m19410g());
        this.f271735o.m19401U(0);
        this.f271736p = false;
    }

    /* renamed from: b */
    public void m213367b(InterfaceC6093r interfaceC6093r) throws IOException {
        interfaceC6093r.readFully(this.f271735o.m19408e(), 0, this.f271735o.m19410g());
        this.f271735o.m19401U(0);
        this.f271736p = false;
    }

    /* renamed from: c */
    public long m213368c(int i14) {
        return this.f271730j[i14];
    }

    /* renamed from: d */
    public void m213369d(int i14) {
        this.f271735o.m19397Q(i14);
        this.f271732l = true;
        this.f271736p = true;
    }

    /* renamed from: e */
    public void m213370e(int i14, int i15) {
        this.f271725e = i14;
        this.f271726f = i15;
        if (this.f271728h.length < i14) {
            this.f271727g = new long[i14];
            this.f271728h = new int[i14];
        }
        if (this.f271729i.length < i15) {
            int i16 = (i15 * TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION) / 100;
            this.f271729i = new int[i16];
            this.f271730j = new long[i16];
            this.f271731k = new boolean[i16];
            this.f271733m = new boolean[i16];
        }
    }

    /* renamed from: f */
    public void m213371f() {
        this.f271725e = 0;
        this.f271737q = 0L;
        this.f271738r = false;
        this.f271732l = false;
        this.f271736p = false;
        this.f271734n = null;
    }

    /* renamed from: g */
    public boolean m213372g(int i14) {
        return this.f271732l && this.f271733m[i14];
    }
}
