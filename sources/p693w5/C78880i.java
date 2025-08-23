package p693w5;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.decoder.DecoderException;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.AbstractC4310d;
import androidx.media3.exoplayer.C4350h1;
import androidx.media3.exoplayer.InterfaceC4370j2;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import androidx.media3.extractor.text.SubtitleDecoderException;
import java.nio.ByteBuffer;
import java.util.Objects;
import nm3.AbstractC55507l0;
import p200e5.C24025v;
import p261g5.C28880a;
import p261g5.C28881b;
import p664v6.AbstractC77307p;
import p664v6.C77293b;
import p664v6.C77296e;
import p664v6.C77306o;
import p664v6.InterfaceC77303l;

/* compiled from: TextRenderer.java */
/* renamed from: w5.i */
/* loaded from: classes.dex */
public final class C78880i extends AbstractC4310d implements Handler.Callback {

    /* renamed from: A */
    public InterfaceC77303l f323640A;

    /* renamed from: B */
    public C77306o f323641B;

    /* renamed from: C */
    public AbstractC77307p f323642C;

    /* renamed from: D */
    public AbstractC77307p f323643D;

    /* renamed from: E */
    public int f323644E;

    /* renamed from: F */
    public final Handler f323645F;

    /* renamed from: G */
    public final InterfaceC78879h f323646G;

    /* renamed from: H */
    public final C4350h1 f323647H;

    /* renamed from: I */
    public boolean f323648I;

    /* renamed from: J */
    public boolean f323649J;

    /* renamed from: K */
    public C4165a f323650K;

    /* renamed from: L */
    public long f323651L;

    /* renamed from: M */
    public long f323652M;

    /* renamed from: N */
    public long f323653N;

    /* renamed from: O */
    public boolean f323654O;

    /* renamed from: u */
    public final C77293b f323655u;

    /* renamed from: v */
    public final DecoderInputBuffer f323656v;

    /* renamed from: w */
    public InterfaceC78872a f323657w;

    /* renamed from: x */
    public final InterfaceC78878g f323658x;

    /* renamed from: y */
    public boolean f323659y;

    /* renamed from: z */
    public int f323660z;

    public C78880i(InterfaceC78879h interfaceC78879h, Looper looper) {
        this(interfaceC78879h, looper, InterfaceC78878g.f323638a);
    }

    /* renamed from: r0 */
    private long m247621r0(long j14) {
        C4176a.m19076g(j14 != -9223372036854775807L);
        C4176a.m19076g(this.f323651L != -9223372036854775807L);
        return j14 - this.f323651L;
    }

    /* renamed from: v0 */
    public static boolean m247622v0(C4165a c4165a) {
        return Objects.equals(c4165a.f22776l, "application/x-media3-cues");
    }

    /* renamed from: A0 */
    public final void m247623A0(long j14) throws DecoderException {
        boolean z14;
        this.f323652M = j14;
        if (this.f323643D == null) {
            ((InterfaceC77303l) C4176a.m19074e(this.f323640A)).mo242593d(j14);
            try {
                this.f323643D = ((InterfaceC77303l) C4176a.m19074e(this.f323640A)).mo135594a();
            } catch (SubtitleDecoderException e14) {
                m247631s0(e14);
                return;
            }
        }
        if (getState() != 2) {
            return;
        }
        if (this.f323642C != null) {
            long jM247630q0 = m247630q0();
            z14 = false;
            while (jM247630q0 <= j14) {
                this.f323644E++;
                jM247630q0 = m247630q0();
                z14 = true;
            }
        } else {
            z14 = false;
        }
        AbstractC77307p abstractC77307p = this.f323643D;
        if (abstractC77307p != null) {
            if (abstractC77307p.m135584t()) {
                if (!z14 && m247630q0() == Long.MAX_VALUE) {
                    if (this.f323660z == 2) {
                        m247624B0();
                    } else {
                        m247635x0();
                        this.f323649J = true;
                    }
                }
            } else if (abstractC77307p.f171378e <= j14) {
                AbstractC77307p abstractC77307p2 = this.f323642C;
                if (abstractC77307p2 != null) {
                    abstractC77307p2.mo135597y();
                }
                this.f323644E = abstractC77307p.mo27190i(j14);
                this.f323642C = abstractC77307p;
                this.f323643D = null;
                z14 = true;
            }
        }
        if (z14) {
            C4176a.m19074e(this.f323642C);
            m247626D0(new C28881b(this.f323642C.mo27191k(j14), m247621r0(m247629p0(j14))));
        }
        if (this.f323660z == 2) {
            return;
        }
        while (!this.f323648I) {
            try {
                C77306o c77306oMo135595b = this.f323641B;
                if (c77306oMo135595b == null) {
                    c77306oMo135595b = ((InterfaceC77303l) C4176a.m19074e(this.f323640A)).mo135595b();
                    if (c77306oMo135595b == null) {
                        return;
                    } else {
                        this.f323641B = c77306oMo135595b;
                    }
                }
                if (this.f323660z == 1) {
                    c77306oMo135595b.m135588x(4);
                    ((InterfaceC77303l) C4176a.m19074e(this.f323640A)).mo135596e(c77306oMo135595b);
                    this.f323641B = null;
                    this.f323660z = 2;
                    return;
                }
                int iM19967k0 = m19967k0(this.f323647H, c77306oMo135595b, 0);
                if (iM19967k0 == -4) {
                    if (c77306oMo135595b.m135584t()) {
                        this.f323648I = true;
                        this.f323659y = false;
                    } else {
                        C4165a c4165a = this.f323647H.f23928b;
                        if (c4165a == null) {
                            return;
                        }
                        c77306oMo135595b.f314107m = c4165a.f22780p;
                        c77306oMo135595b.m19536A();
                        this.f323659y &= !c77306oMo135595b.m135586v();
                    }
                    if (!this.f323659y) {
                        if (c77306oMo135595b.f23227i < m19956V()) {
                            c77306oMo135595b.m135579l(Integer.MIN_VALUE);
                        }
                        ((InterfaceC77303l) C4176a.m19074e(this.f323640A)).mo135596e(c77306oMo135595b);
                        this.f323641B = null;
                    }
                } else if (iM19967k0 == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e15) {
                m247631s0(e15);
                return;
            }
        }
    }

    /* renamed from: B0 */
    public final void m247624B0() {
        m247636y0();
        m247632t0();
    }

    /* renamed from: C0 */
    public void m247625C0(long j14) {
        C4176a.m19076g(mo19970q());
        this.f323653N = j14;
    }

    /* renamed from: D0 */
    public final void m247626D0(C28881b c28881b) {
        Handler handler = this.f323645F;
        if (handler != null) {
            handler.obtainMessage(0, c28881b).sendToTarget();
        } else {
            m247633u0(c28881b);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: Z */
    public void mo784Z() {
        this.f323650K = null;
        this.f323653N = -9223372036854775807L;
        m247628o0();
        this.f323651L = -9223372036854775807L;
        this.f323652M = -9223372036854775807L;
        if (this.f323640A != null) {
            m247636y0();
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC4370j2
    /* renamed from: a */
    public int mo785a(C4165a c4165a) {
        if (m247622v0(c4165a) || this.f323658x.mo247619a(c4165a)) {
            return InterfaceC4370j2.m20567h(c4165a.f22763H == 0 ? 4 : 2);
        }
        return C24025v.m70765q(c4165a.f22776l) ? InterfaceC4370j2.m20567h(1) : InterfaceC4370j2.m20567h(0);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: b */
    public boolean mo786b() {
        return this.f323649J;
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: c0 */
    public void mo787c0(long j14, boolean z14) {
        this.f323652M = j14;
        InterfaceC78872a interfaceC78872a = this.f323657w;
        if (interfaceC78872a != null) {
            interfaceC78872a.clear();
        }
        m247628o0();
        this.f323648I = false;
        this.f323649J = false;
        this.f323653N = -9223372036854775807L;
        C4165a c4165a = this.f323650K;
        if (c4165a == null || m247622v0(c4165a)) {
            return;
        }
        if (this.f323660z != 0) {
            m247624B0();
        } else {
            m247635x0();
            ((InterfaceC77303l) C4176a.m19074e(this.f323640A)).flush();
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: f */
    public void mo788f(long j14, long j15) throws DecoderException {
        if (mo19970q()) {
            long j16 = this.f323653N;
            if (j16 != -9223372036854775807L && j14 >= j16) {
                m247635x0();
                this.f323649J = true;
            }
        }
        if (this.f323649J) {
            return;
        }
        if (m247622v0((C4165a) C4176a.m19074e(this.f323650K))) {
            C4176a.m19074e(this.f323657w);
            m247637z0(j14);
        } else {
            m247627n0();
            m247623A0(j14);
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2, androidx.media3.exoplayer.InterfaceC4370j2
    public String getName() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what != 0) {
            throw new IllegalStateException();
        }
        m247633u0((C28881b) message.obj);
        return true;
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: i0 */
    public void mo789i0(C4165a[] c4165aArr, long j14, long j15, InterfaceC4434l.b bVar) {
        this.f323651L = j15;
        C4165a c4165a = c4165aArr[0];
        this.f323650K = c4165a;
        if (m247622v0(c4165a)) {
            this.f323657w = this.f323650K.f22760E == 1 ? new C78876e() : new C78877f();
            return;
        }
        m247627n0();
        if (this.f323640A != null) {
            this.f323660z = 1;
        } else {
            m247632t0();
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    public boolean isReady() {
        return true;
    }

    /* renamed from: n0 */
    public final void m247627n0() {
        C4176a.m19077h(this.f323654O || Objects.equals(this.f323650K.f22776l, "application/cea-608") || Objects.equals(this.f323650K.f22776l, "application/x-mp4-cea-608") || Objects.equals(this.f323650K.f22776l, "application/cea-708"), "Legacy decoding is disabled, can't handle " + this.f323650K.f22776l + " samples (expected application/x-media3-cues).");
    }

    /* renamed from: o0 */
    public final void m247628o0() {
        m247626D0(new C28881b(AbstractC55507l0.m172888A(), m247621r0(this.f323652M)));
    }

    /* renamed from: p0 */
    public final long m247629p0(long j14) {
        int iMo27190i = this.f323642C.mo27190i(j14);
        if (iMo27190i == 0 || this.f323642C.mo27189b() == 0) {
            return this.f323642C.f171378e;
        }
        if (iMo27190i != -1) {
            return this.f323642C.mo27188a(iMo27190i - 1);
        }
        return this.f323642C.mo27188a(r1.mo27189b() - 1);
    }

    /* renamed from: q0 */
    public final long m247630q0() {
        if (this.f323644E == -1) {
            return Long.MAX_VALUE;
        }
        C4176a.m19074e(this.f323642C);
        if (this.f323644E >= this.f323642C.mo27189b()) {
            return Long.MAX_VALUE;
        }
        return this.f323642C.mo27188a(this.f323644E);
    }

    /* renamed from: s0 */
    public final void m247631s0(SubtitleDecoderException subtitleDecoderException) {
        C4203p.m19338d("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.f323650K, subtitleDecoderException);
        m247628o0();
        m247624B0();
    }

    /* renamed from: t0 */
    public final void m247632t0() {
        this.f323659y = true;
        this.f323640A = this.f323658x.mo247620b((C4165a) C4176a.m19074e(this.f323650K));
    }

    /* renamed from: u0 */
    public final void m247633u0(C28881b c28881b) {
        this.f323646G.onCues(c28881b.f107152a);
        this.f323646G.onCues(c28881b);
    }

    /* renamed from: w0 */
    public final boolean m247634w0(long j14) {
        if (this.f323648I || m19967k0(this.f323647H, this.f323656v, 0) != -4) {
            return false;
        }
        if (this.f323656v.m135584t()) {
            this.f323648I = true;
            return false;
        }
        this.f323656v.m19536A();
        ByteBuffer byteBuffer = (ByteBuffer) C4176a.m19074e(this.f323656v.f23225g);
        C77296e c77296eM242579a = this.f323655u.m242579a(this.f323656v.f23227i, byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.limit());
        this.f323656v.mo19539m();
        return this.f323657w.mo247615e(c77296eM242579a, j14);
    }

    /* renamed from: x0 */
    public final void m247635x0() {
        this.f323641B = null;
        this.f323644E = -1;
        AbstractC77307p abstractC77307p = this.f323642C;
        if (abstractC77307p != null) {
            abstractC77307p.mo135597y();
            this.f323642C = null;
        }
        AbstractC77307p abstractC77307p2 = this.f323643D;
        if (abstractC77307p2 != null) {
            abstractC77307p2.mo135597y();
            this.f323643D = null;
        }
    }

    /* renamed from: y0 */
    public final void m247636y0() {
        m247635x0();
        ((InterfaceC77303l) C4176a.m19074e(this.f323640A)).release();
        this.f323640A = null;
        this.f323660z = 0;
    }

    /* renamed from: z0 */
    public final void m247637z0(long j14) {
        boolean zM247634w0 = m247634w0(j14);
        long jMo247612b = this.f323657w.mo247612b(this.f323652M);
        if (jMo247612b == Long.MIN_VALUE && this.f323648I && !zM247634w0) {
            this.f323649J = true;
        }
        if (jMo247612b != Long.MIN_VALUE && jMo247612b <= j14) {
            zM247634w0 = true;
        }
        if (zM247634w0) {
            AbstractC55507l0<C28880a> abstractC55507l0Mo247611a = this.f323657w.mo247611a(j14);
            long jMo247614d = this.f323657w.mo247614d(j14);
            m247626D0(new C28881b(abstractC55507l0Mo247611a, m247621r0(jMo247614d)));
            this.f323657w.mo247613c(jMo247614d);
        }
        this.f323652M = j14;
    }

    public C78880i(InterfaceC78879h interfaceC78879h, Looper looper, InterfaceC78878g interfaceC78878g) {
        super(3);
        this.f323646G = (InterfaceC78879h) C4176a.m19074e(interfaceC78879h);
        this.f323645F = looper == null ? null : C4197k0.m19311z(looper, this);
        this.f323658x = interfaceC78878g;
        this.f323655u = new C77293b();
        this.f323656v = new DecoderInputBuffer(1);
        this.f323647H = new C4350h1();
        this.f323653N = -9223372036854775807L;
        this.f323651L = -9223372036854775807L;
        this.f323652M = -9223372036854775807L;
        this.f323654O = true;
    }
}
