package p202e7;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4212y;
import org.msgpack.core.MessagePack;
import p037b6.C6072g0;
import p037b6.InterfaceC6086n0;
import p037b6.InterfaceC6095s;
import p202e7.InterfaceC24270i0;

/* compiled from: MpegAudioReader.java */
/* renamed from: e7.t */
/* loaded from: classes12.dex */
public final class C24283t implements InterfaceC24276m {

    /* renamed from: a */
    public final C4212y f86110a;

    /* renamed from: b */
    public final C6072g0.a f86111b;

    /* renamed from: c */
    public final String f86112c;

    /* renamed from: d */
    public final int f86113d;

    /* renamed from: e */
    public InterfaceC6086n0 f86114e;

    /* renamed from: f */
    public String f86115f;

    /* renamed from: g */
    public int f86116g;

    /* renamed from: h */
    public int f86117h;

    /* renamed from: i */
    public boolean f86118i;

    /* renamed from: j */
    public boolean f86119j;

    /* renamed from: k */
    public long f86120k;

    /* renamed from: l */
    public int f86121l;

    /* renamed from: m */
    public long f86122m;

    public C24283t() {
        this(null, 0);
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: a */
    public void mo71527a(C4212y c4212y) {
        C4176a.m19078i(this.f86114e);
        while (c4212y.m19404a() > 0) {
            int i14 = this.f86116g;
            if (i14 == 0) {
                m71676f(c4212y);
            } else if (i14 == 1) {
                m71678h(c4212y);
            } else {
                if (i14 != 2) {
                    throw new IllegalStateException();
                }
                m71677g(c4212y);
            }
        }
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: b */
    public void mo71528b() {
        this.f86116g = 0;
        this.f86117h = 0;
        this.f86119j = false;
        this.f86122m = -9223372036854775807L;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: c */
    public void mo71529c(InterfaceC6095s interfaceC6095s, InterfaceC24270i0.d dVar) {
        dVar.m71603a();
        this.f86115f = dVar.m71604b();
        this.f86114e = interfaceC6095s.mo21255m(dVar.m71605c(), 1);
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: d */
    public void mo71530d(long j14, int i14) {
        this.f86122m = j14;
    }

    /* renamed from: f */
    public final void m71676f(C4212y c4212y) {
        byte[] bArrM19408e = c4212y.m19408e();
        int iM19410g = c4212y.m19410g();
        for (int iM19409f = c4212y.m19409f(); iM19409f < iM19410g; iM19409f++) {
            byte b14 = bArrM19408e[iM19409f];
            boolean z14 = (b14 & 255) == 255;
            boolean z15 = this.f86119j && (b14 & MessagePack.Code.NEGFIXINT_PREFIX) == 224;
            this.f86119j = z14;
            if (z15) {
                c4212y.m19401U(iM19409f + 1);
                this.f86119j = false;
                this.f86110a.m19408e()[1] = bArrM19408e[iM19409f];
                this.f86117h = 2;
                this.f86116g = 1;
                return;
            }
        }
        c4212y.m19401U(iM19410g);
    }

    /* renamed from: g */
    public final void m71677g(C4212y c4212y) {
        int iMin = Math.min(c4212y.m19404a(), this.f86121l - this.f86117h);
        this.f86114e.m27025b(c4212y, iMin);
        int i14 = this.f86117h + iMin;
        this.f86117h = i14;
        if (i14 < this.f86121l) {
            return;
        }
        C4176a.m19076g(this.f86122m != -9223372036854775807L);
        this.f86114e.mo21329e(this.f86122m, 1, this.f86121l, 0, null);
        this.f86122m += this.f86120k;
        this.f86117h = 0;
        this.f86116g = 0;
    }

    /* renamed from: h */
    public final void m71678h(C4212y c4212y) {
        int iMin = Math.min(c4212y.m19404a(), 4 - this.f86117h);
        c4212y.m19415l(this.f86110a.m19408e(), this.f86117h, iMin);
        int i14 = this.f86117h + iMin;
        this.f86117h = i14;
        if (i14 < 4) {
            return;
        }
        this.f86110a.m19401U(0);
        if (!this.f86111b.m26972a(this.f86110a.m19420q())) {
            this.f86117h = 0;
            this.f86116g = 1;
            return;
        }
        this.f86121l = this.f86111b.f31802c;
        if (!this.f86118i) {
            this.f86120k = (r8.f31806g * 1000000) / r8.f31803d;
            this.f86114e.mo21330f(new C4165a.b().m18919W(this.f86115f).m18931i0(this.f86111b.f31801b).m18923a0(4096).m18907K(this.f86111b.f31804e).m18932j0(this.f86111b.f31803d).m18922Z(this.f86112c).m18929g0(this.f86113d).m18904H());
            this.f86118i = true;
        }
        this.f86110a.m19401U(0);
        this.f86114e.m27025b(this.f86110a, 4);
        this.f86116g = 2;
    }

    public C24283t(String str, int i14) {
        this.f86116g = 0;
        C4212y c4212y = new C4212y(4);
        this.f86110a = c4212y;
        c4212y.m19408e()[0] = -1;
        this.f86111b = new C6072g0.a();
        this.f86122m = -9223372036854775807L;
        this.f86112c = str;
        this.f86113d = i14;
    }

    @Override // p202e7.InterfaceC24276m
    /* renamed from: e */
    public void mo71531e(boolean z14) {
    }
}
