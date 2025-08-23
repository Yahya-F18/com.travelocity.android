package p528q5;

import android.graphics.Bitmap;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4187f0;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.AbstractC4310d;
import androidx.media3.exoplayer.C4350h1;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.InterfaceC4370j2;
import androidx.media3.exoplayer.image.ImageDecoderException;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import p528q5.InterfaceC61956c;

/* compiled from: ImageRenderer.java */
/* renamed from: q5.f */
/* loaded from: classes.dex */
public class C61959f extends AbstractC4310d {

    /* renamed from: A */
    public long f246304A;

    /* renamed from: B */
    public long f246305B;

    /* renamed from: C */
    public int f246306C;

    /* renamed from: D */
    public int f246307D;

    /* renamed from: E */
    public C4165a f246308E;

    /* renamed from: F */
    public InterfaceC61956c f246309F;

    /* renamed from: G */
    public DecoderInputBuffer f246310G;

    /* renamed from: H */
    public InterfaceC61957d f246311H;

    /* renamed from: I */
    public Bitmap f246312I;

    /* renamed from: J */
    public boolean f246313J;

    /* renamed from: K */
    public b f246314K;

    /* renamed from: L */
    public b f246315L;

    /* renamed from: M */
    public int f246316M;

    /* renamed from: u */
    public final InterfaceC61956c.a f246317u;

    /* renamed from: v */
    public final DecoderInputBuffer f246318v;

    /* renamed from: w */
    public final ArrayDeque<a> f246319w;

    /* renamed from: x */
    public boolean f246320x;

    /* renamed from: y */
    public boolean f246321y;

    /* renamed from: z */
    public a f246322z;

    /* compiled from: ImageRenderer.java */
    /* renamed from: q5.f$a */
    public static final class a {

        /* renamed from: c */
        public static final a f246323c = new a(-9223372036854775807L, -9223372036854775807L);

        /* renamed from: a */
        public final long f246324a;

        /* renamed from: b */
        public final long f246325b;

        public a(long j14, long j15) {
            this.f246324a = j14;
            this.f246325b = j15;
        }
    }

    /* compiled from: ImageRenderer.java */
    /* renamed from: q5.f$b */
    public static class b {

        /* renamed from: a */
        public final int f246326a;

        /* renamed from: b */
        public final long f246327b;

        /* renamed from: c */
        public Bitmap f246328c;

        public b(int i14, long j14) {
            this.f246326a = i14;
            this.f246327b = j14;
        }

        /* renamed from: a */
        public long m193226a() {
            return this.f246327b;
        }

        /* renamed from: b */
        public Bitmap m193227b() {
            return this.f246328c;
        }

        /* renamed from: c */
        public int m193228c() {
            return this.f246326a;
        }

        /* renamed from: d */
        public boolean m193229d() {
            return this.f246328c != null;
        }

        /* renamed from: e */
        public void m193230e(Bitmap bitmap) {
            this.f246328c = bitmap;
        }
    }

    public C61959f(InterfaceC61956c.a aVar, InterfaceC61957d interfaceC61957d) {
        super(4);
        this.f246317u = aVar;
        this.f246311H = m193212r0(interfaceC61957d);
        this.f246318v = DecoderInputBuffer.m19535C();
        this.f246322z = a.f246323c;
        this.f246319w = new ArrayDeque<>();
        this.f246305B = -9223372036854775807L;
        this.f246304A = -9223372036854775807L;
        this.f246306C = 0;
        this.f246307D = 1;
    }

    /* renamed from: r0 */
    public static InterfaceC61957d m193212r0(InterfaceC61957d interfaceC61957d) {
        return interfaceC61957d == null ? InterfaceC61957d.f246302a : interfaceC61957d;
    }

    /* renamed from: w0 */
    private void m193213w0(long j14) {
        this.f246304A = j14;
        while (!this.f246319w.isEmpty() && j14 >= this.f246319w.peek().f246324a) {
            this.f246322z = this.f246319w.removeFirst();
        }
    }

    /* renamed from: A0 */
    public final boolean m193214A0() {
        boolean z14 = getState() == 2;
        int i14 = this.f246307D;
        if (i14 == 0) {
            return z14;
        }
        if (i14 == 1) {
            return true;
        }
        if (i14 == 3) {
            return false;
        }
        throw new IllegalStateException();
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: Z */
    public void mo784Z() {
        this.f246308E = null;
        this.f246322z = a.f246323c;
        this.f246319w.clear();
        m193224y0();
        this.f246311H.mo193210a();
    }

    @Override // androidx.media3.exoplayer.InterfaceC4370j2
    /* renamed from: a */
    public int mo785a(C4165a c4165a) {
        return this.f246317u.mo193206a(c4165a);
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: a0 */
    public void mo19794a0(boolean z14, boolean z15) {
        this.f246307D = z15 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: b */
    public boolean mo786b() {
        return this.f246321y;
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: c0 */
    public void mo787c0(long j14, boolean z14) throws ExoPlaybackException {
        m193221u0(1);
        this.f246321y = false;
        this.f246320x = false;
        this.f246312I = null;
        this.f246314K = null;
        this.f246315L = null;
        this.f246313J = false;
        this.f246310G = null;
        InterfaceC61956c interfaceC61956c = this.f246309F;
        if (interfaceC61956c != null) {
            interfaceC61956c.flush();
        }
        this.f246319w.clear();
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: d0 */
    public void mo19797d0() {
        m193224y0();
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: f */
    public void mo788f(long j14, long j15) throws ExoPlaybackException {
        if (this.f246321y) {
            return;
        }
        if (this.f246308E == null) {
            C4350h1 c4350h1M19954T = m19954T();
            this.f246318v.mo19539m();
            int iM19967k0 = m19967k0(c4350h1M19954T, this.f246318v, 2);
            if (iM19967k0 != -5) {
                if (iM19967k0 == -4) {
                    C4176a.m19076g(this.f246318v.m135584t());
                    this.f246320x = true;
                    this.f246321y = true;
                    return;
                }
                return;
            }
            this.f246308E = (C4165a) C4176a.m19078i(c4350h1M19954T.f23928b);
            m193219s0();
        }
        try {
            C4187f0.m19144a("drainAndFeedDecoder");
            while (m193217p0(j14, j15)) {
            }
            while (m193218q0(j14)) {
            }
            C4187f0.m19146c();
        } catch (ImageDecoderException e14) {
            throw m19950P(e14, null, 4003);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: f0 */
    public void mo19801f0() {
        m193224y0();
        m193221u0(1);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2, androidx.media3.exoplayer.InterfaceC4370j2
    public String getName() {
        return "ImageRenderer";
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0026, code lost:
    
        if (r2 >= r5) goto L15;
     */
    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo789i0(androidx.media3.common.C4165a[] r5, long r6, long r8, androidx.media3.exoplayer.source.InterfaceC4434l.b r10) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            r4 = this;
            super.mo789i0(r5, r6, r8, r10)
            q5.f$a r5 = r4.f246322z
            long r5 = r5.f246325b
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 == 0) goto L36
            java.util.ArrayDeque<q5.f$a> r5 = r4.f246319w
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L29
            long r5 = r4.f246305B
            int r7 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r7 == 0) goto L36
            long r2 = r4.f246304A
            int r7 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r7 == 0) goto L29
            int r5 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r5 < 0) goto L29
            goto L36
        L29:
            java.util.ArrayDeque<q5.f$a> r5 = r4.f246319w
            q5.f$a r6 = new q5.f$a
            long r0 = r4.f246305B
            r6.<init>(r0, r8)
            r5.add(r6)
            return
        L36:
            q5.f$a r5 = new q5.f$a
            r5.<init>(r0, r8)
            r4.f246322z = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p528q5.C61959f.mo789i0(androidx.media3.common.a[], long, long, androidx.media3.exoplayer.source.l$b):void");
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    public boolean isReady() {
        int i14 = this.f246307D;
        if (i14 != 3) {
            return i14 == 0 && this.f246313J;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d, androidx.media3.exoplayer.C4347g2.b
    /* renamed from: n */
    public void mo790n(int i14, Object obj) throws ExoPlaybackException {
        if (i14 != 15) {
            super.mo790n(i14, obj);
        } else {
            m193225z0(obj instanceof InterfaceC61957d ? (InterfaceC61957d) obj : null);
        }
    }

    /* renamed from: n0 */
    public final boolean m193215n0(C4165a c4165a) {
        int iMo193206a = this.f246317u.mo193206a(c4165a);
        return iMo193206a == InterfaceC4370j2.m20567h(4) || iMo193206a == InterfaceC4370j2.m20567h(3);
    }

    /* renamed from: o0 */
    public final Bitmap m193216o0(int i14) {
        C4176a.m19078i(this.f246312I);
        int width = this.f246312I.getWidth() / ((C4165a) C4176a.m19078i(this.f246308E)).f22761F;
        int height = this.f246312I.getHeight() / ((C4165a) C4176a.m19078i(this.f246308E)).f22762G;
        C4165a c4165a = this.f246308E;
        return Bitmap.createBitmap(this.f246312I, (i14 % c4165a.f22762G) * width, (i14 / c4165a.f22761F) * height, width, height);
    }

    /* renamed from: p0 */
    public final boolean m193217p0(long j14, long j15) throws ExoPlaybackException, ImageDecoderException {
        if (this.f246312I != null && this.f246314K == null) {
            return false;
        }
        if (this.f246307D == 0 && getState() != 2) {
            return false;
        }
        if (this.f246312I == null) {
            C4176a.m19078i(this.f246309F);
            AbstractC61958e abstractC61958eMo135594a = this.f246309F.mo135594a();
            if (abstractC61958eMo135594a == null) {
                return false;
            }
            if (((AbstractC61958e) C4176a.m19078i(abstractC61958eMo135594a)).m135584t()) {
                if (this.f246306C == 3) {
                    m193224y0();
                    C4176a.m19078i(this.f246308E);
                    m193219s0();
                } else {
                    ((AbstractC61958e) C4176a.m19078i(abstractC61958eMo135594a)).mo135597y();
                    if (this.f246319w.isEmpty()) {
                        this.f246321y = true;
                    }
                }
                return false;
            }
            C4176a.m19079j(abstractC61958eMo135594a.f246303h, "Non-EOS buffer came back from the decoder without bitmap.");
            this.f246312I = abstractC61958eMo135594a.f246303h;
            ((AbstractC61958e) C4176a.m19078i(abstractC61958eMo135594a)).mo135597y();
        }
        if (!this.f246313J || this.f246312I == null || this.f246314K == null) {
            return false;
        }
        C4176a.m19078i(this.f246308E);
        C4165a c4165a = this.f246308E;
        int i14 = c4165a.f22761F;
        boolean z14 = ((i14 == 1 && c4165a.f22762G == 1) || i14 == -1 || c4165a.f22762G == -1) ? false : true;
        if (!this.f246314K.m193229d()) {
            b bVar = this.f246314K;
            bVar.m193230e(z14 ? m193216o0(bVar.m193228c()) : (Bitmap) C4176a.m19078i(this.f246312I));
        }
        if (!m193223x0(j14, j15, (Bitmap) C4176a.m19078i(this.f246314K.m193227b()), this.f246314K.m193226a())) {
            return false;
        }
        m193213w0(((b) C4176a.m19078i(this.f246314K)).m193226a());
        this.f246307D = 3;
        if (!z14 || ((b) C4176a.m19078i(this.f246314K)).m193228c() == (((C4165a) C4176a.m19078i(this.f246308E)).f22762G * ((C4165a) C4176a.m19078i(this.f246308E)).f22761F) - 1) {
            this.f246312I = null;
        }
        this.f246314K = this.f246315L;
        this.f246315L = null;
        return true;
    }

    /* renamed from: q0 */
    public final boolean m193218q0(long j14) throws DecoderException {
        if (this.f246313J && this.f246314K != null) {
            return false;
        }
        C4350h1 c4350h1M19954T = m19954T();
        InterfaceC61956c interfaceC61956c = this.f246309F;
        if (interfaceC61956c == null || this.f246306C == 3 || this.f246320x) {
            return false;
        }
        if (this.f246310G == null) {
            DecoderInputBuffer decoderInputBufferMo135595b = interfaceC61956c.mo135595b();
            this.f246310G = decoderInputBufferMo135595b;
            if (decoderInputBufferMo135595b == null) {
                return false;
            }
        }
        if (this.f246306C == 2) {
            C4176a.m19078i(this.f246310G);
            this.f246310G.m135588x(4);
            ((InterfaceC61956c) C4176a.m19078i(this.f246309F)).m193209c(this.f246310G);
            this.f246310G = null;
            this.f246306C = 3;
            return false;
        }
        int iM19967k0 = m19967k0(c4350h1M19954T, this.f246310G, 0);
        if (iM19967k0 == -5) {
            this.f246308E = (C4165a) C4176a.m19078i(c4350h1M19954T.f23928b);
            this.f246306C = 2;
            return true;
        }
        if (iM19967k0 != -4) {
            if (iM19967k0 == -3) {
                return false;
            }
            throw new IllegalStateException();
        }
        this.f246310G.m19536A();
        boolean z14 = ((ByteBuffer) C4176a.m19078i(this.f246310G.f23225g)).remaining() > 0 || ((DecoderInputBuffer) C4176a.m19078i(this.f246310G)).m135584t();
        if (z14) {
            ((DecoderInputBuffer) C4176a.m19078i(this.f246310G)).m135580p(Integer.MIN_VALUE);
            ((InterfaceC61956c) C4176a.m19078i(this.f246309F)).m193209c((DecoderInputBuffer) C4176a.m19078i(this.f246310G));
            this.f246316M = 0;
        }
        m193222v0(j14, (DecoderInputBuffer) C4176a.m19078i(this.f246310G));
        if (((DecoderInputBuffer) C4176a.m19078i(this.f246310G)).m135584t()) {
            this.f246320x = true;
            this.f246310G = null;
            return false;
        }
        this.f246305B = Math.max(this.f246305B, ((DecoderInputBuffer) C4176a.m19078i(this.f246310G)).f23227i);
        if (z14) {
            this.f246310G = null;
        } else {
            ((DecoderInputBuffer) C4176a.m19078i(this.f246310G)).mo19539m();
        }
        return !this.f246313J;
    }

    /* renamed from: s0 */
    public final void m193219s0() throws ExoPlaybackException {
        if (!m193215n0(this.f246308E)) {
            throw m19950P(new ImageDecoderException("Provided decoder factory can't create decoder for format."), this.f246308E, 4005);
        }
        InterfaceC61956c interfaceC61956c = this.f246309F;
        if (interfaceC61956c != null) {
            interfaceC61956c.release();
        }
        this.f246309F = this.f246317u.mo193207b();
    }

    /* renamed from: t0 */
    public final boolean m193220t0(b bVar) {
        return ((C4165a) C4176a.m19078i(this.f246308E)).f22761F == -1 || this.f246308E.f22762G == -1 || bVar.m193228c() == (((C4165a) C4176a.m19078i(this.f246308E)).f22762G * this.f246308E.f22761F) - 1;
    }

    /* renamed from: u0 */
    public final void m193221u0(int i14) {
        this.f246307D = Math.min(this.f246307D, i14);
    }

    /* renamed from: v0 */
    public final void m193222v0(long j14, DecoderInputBuffer decoderInputBuffer) {
        boolean z14 = true;
        if (decoderInputBuffer.m135584t()) {
            this.f246313J = true;
            return;
        }
        b bVar = new b(this.f246316M, decoderInputBuffer.f23227i);
        this.f246315L = bVar;
        this.f246316M++;
        if (!this.f246313J) {
            long jM193226a = bVar.m193226a();
            boolean z15 = jM193226a - 30000 <= j14 && j14 <= 30000 + jM193226a;
            b bVar2 = this.f246314K;
            boolean z16 = bVar2 != null && bVar2.m193226a() <= j14 && j14 < jM193226a;
            boolean zM193220t0 = m193220t0((b) C4176a.m19078i(this.f246315L));
            if (!z15 && !z16 && !zM193220t0) {
                z14 = false;
            }
            this.f246313J = z14;
            if (z16 && !z15) {
                return;
            }
        }
        this.f246314K = this.f246315L;
        this.f246315L = null;
    }

    /* renamed from: x0 */
    public boolean m193223x0(long j14, long j15, Bitmap bitmap, long j16) throws ExoPlaybackException {
        long j17 = j16 - j14;
        if (!m193214A0() && j17 >= 30000) {
            return false;
        }
        this.f246311H.mo193211b(j16 - this.f246322z.f246325b, bitmap);
        return true;
    }

    /* renamed from: y0 */
    public final void m193224y0() {
        this.f246310G = null;
        this.f246306C = 0;
        this.f246305B = -9223372036854775807L;
        InterfaceC61956c interfaceC61956c = this.f246309F;
        if (interfaceC61956c != null) {
            interfaceC61956c.release();
            this.f246309F = null;
        }
    }

    /* renamed from: z0 */
    public final void m193225z0(InterfaceC61957d interfaceC61957d) {
        this.f246311H = m193212r0(interfaceC61957d);
    }
}
