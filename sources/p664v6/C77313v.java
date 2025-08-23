package p664v6;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4212y;
import androidx.media3.common.util.InterfaceC4190h;
import java.io.EOFException;
import java.io.IOException;
import p037b6.InterfaceC6086n0;
import p200e5.C24025v;
import p200e5.InterfaceC24014k;
import p664v6.InterfaceC77309r;

/* compiled from: SubtitleTranscodingTrackOutput.java */
/* renamed from: v6.v */
/* loaded from: classes12.dex */
public final class C77313v implements InterfaceC6086n0 {

    /* renamed from: a */
    public final InterfaceC6086n0 f314124a;

    /* renamed from: b */
    public final InterfaceC77309r.a f314125b;

    /* renamed from: h */
    public InterfaceC77309r f314131h;

    /* renamed from: i */
    public C4165a f314132i;

    /* renamed from: c */
    public final C77295d f314126c = new C77295d();

    /* renamed from: e */
    public int f314128e = 0;

    /* renamed from: f */
    public int f314129f = 0;

    /* renamed from: g */
    public byte[] f314130g = C4197k0.f23025f;

    /* renamed from: d */
    public final C4212y f314127d = new C4212y();

    public C77313v(InterfaceC6086n0 interfaceC6086n0, InterfaceC77309r.a aVar) {
        this.f314124a = interfaceC6086n0;
        this.f314125b = aVar;
    }

    @Override // p037b6.InterfaceC6086n0
    /* renamed from: a */
    public void mo21324a(C4212y c4212y, int i14, int i15) {
        if (this.f314131h == null) {
            this.f314124a.mo21324a(c4212y, i14, i15);
            return;
        }
        m242613h(i14);
        c4212y.m19415l(this.f314130g, this.f314129f, i14);
        this.f314129f += i14;
    }

    @Override // p037b6.InterfaceC6086n0
    /* renamed from: c */
    public int mo21327c(InterfaceC24014k interfaceC24014k, int i14, boolean z14, int i15) throws IOException {
        if (this.f314131h == null) {
            return this.f314124a.mo21327c(interfaceC24014k, i14, z14, i15);
        }
        m242613h(i14);
        int i16 = interfaceC24014k.read(this.f314130g, this.f314129f, i14);
        if (i16 != -1) {
            this.f314129f += i16;
            return i16;
        }
        if (z14) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // p037b6.InterfaceC6086n0
    /* renamed from: e */
    public void mo21329e(final long j14, final int i14, int i15, int i16, InterfaceC6086n0.a aVar) {
        if (this.f314131h == null) {
            this.f314124a.mo21329e(j14, i14, i15, i16, aVar);
            return;
        }
        C4176a.m19071b(aVar == null, "DRM on subtitles is not supported");
        int i17 = (this.f314129f - i16) - i15;
        this.f314131h.mo881a(this.f314130g, i17, i15, InterfaceC77309r.b.m242609b(), new InterfaceC4190h() { // from class: v6.u
            @Override // androidx.media3.common.util.InterfaceC4190h
            public final void accept(Object obj) {
                this.f314121a.m242614i((C77296e) obj, j14, i14);
            }
        });
        int i18 = i17 + i15;
        this.f314128e = i18;
        if (i18 == this.f314129f) {
            this.f314128e = 0;
            this.f314129f = 0;
        }
    }

    @Override // p037b6.InterfaceC6086n0
    /* renamed from: f */
    public void mo21330f(C4165a c4165a) {
        C4176a.m19074e(c4165a.f22776l);
        C4176a.m19070a(C24025v.m70759k(c4165a.f22776l) == 3);
        if (!c4165a.equals(this.f314132i)) {
            this.f314132i = c4165a;
            this.f314131h = this.f314125b.mo242584a(c4165a) ? this.f314125b.mo242586c(c4165a) : null;
        }
        if (this.f314131h == null) {
            this.f314124a.mo21330f(c4165a);
        } else {
            this.f314124a.mo21330f(c4165a.m18866a().m18931i0("application/x-media3-cues").m18908L(c4165a.f22776l).m18935m0(Long.MAX_VALUE).m18912P(this.f314125b.mo242585b(c4165a)).m18904H());
        }
    }

    /* renamed from: h */
    public final void m242613h(int i14) {
        int length = this.f314130g.length;
        int i15 = this.f314129f;
        if (length - i15 >= i14) {
            return;
        }
        int i16 = i15 - this.f314128e;
        int iMax = Math.max(i16 * 2, i14 + i16);
        byte[] bArr = this.f314130g;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f314128e, bArr2, 0, i16);
        this.f314128e = 0;
        this.f314129f = i16;
        this.f314130g = bArr2;
    }

    /* renamed from: i */
    public final void m242614i(C77296e c77296e, long j14, int i14) {
        C4176a.m19078i(this.f314132i);
        byte[] bArrM242580a = this.f314126c.m242580a(c77296e.f314084a, c77296e.f314086c);
        this.f314127d.m19398R(bArrM242580a);
        this.f314124a.m27025b(this.f314127d, bArrM242580a.length);
        int i15 = i14 & Integer.MAX_VALUE;
        long j15 = c77296e.f314085b;
        if (j15 == -9223372036854775807L) {
            C4176a.m19076g(this.f314132i.f22780p == Long.MAX_VALUE);
        } else {
            long j16 = this.f314132i.f22780p;
            j14 = j16 == Long.MAX_VALUE ? j14 + j15 : j15 + j16;
        }
        this.f314124a.mo21329e(j14, i15, bArrM242580a.length, 0, null);
    }

    /* renamed from: j */
    public void m242615j() {
        InterfaceC77309r interfaceC77309r = this.f314131h;
        if (interfaceC77309r != null) {
            interfaceC77309r.reset();
        }
    }
}
