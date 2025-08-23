package androidx.media3.exoplayer.audio;

import android.media.AudioTrack;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.InterfaceC4182d;
import java.lang.reflect.Method;

/* compiled from: AudioTrackPositionTracker.java */
/* renamed from: androidx.media3.exoplayer.audio.x */
/* loaded from: classes.dex */
public final class C4299x {

    /* renamed from: A */
    public long f23531A;

    /* renamed from: B */
    public long f23532B;

    /* renamed from: C */
    public long f23533C;

    /* renamed from: D */
    public long f23534D;

    /* renamed from: E */
    public boolean f23535E;

    /* renamed from: F */
    public long f23536F;

    /* renamed from: G */
    public long f23537G;

    /* renamed from: H */
    public boolean f23538H;

    /* renamed from: I */
    public long f23539I;

    /* renamed from: J */
    public InterfaceC4182d f23540J;

    /* renamed from: a */
    public final a f23541a;

    /* renamed from: b */
    public final long[] f23542b;

    /* renamed from: c */
    public AudioTrack f23543c;

    /* renamed from: d */
    public int f23544d;

    /* renamed from: e */
    public int f23545e;

    /* renamed from: f */
    public C4298w f23546f;

    /* renamed from: g */
    public int f23547g;

    /* renamed from: h */
    public boolean f23548h;

    /* renamed from: i */
    public long f23549i;

    /* renamed from: j */
    public float f23550j;

    /* renamed from: k */
    public boolean f23551k;

    /* renamed from: l */
    public long f23552l;

    /* renamed from: m */
    public long f23553m;

    /* renamed from: n */
    public Method f23554n;

    /* renamed from: o */
    public long f23555o;

    /* renamed from: p */
    public boolean f23556p;

    /* renamed from: q */
    public boolean f23557q;

    /* renamed from: r */
    public long f23558r;

    /* renamed from: s */
    public long f23559s;

    /* renamed from: t */
    public long f23560t;

    /* renamed from: u */
    public long f23561u;

    /* renamed from: v */
    public long f23562v;

    /* renamed from: w */
    public int f23563w;

    /* renamed from: x */
    public int f23564x;

    /* renamed from: y */
    public long f23565y;

    /* renamed from: z */
    public long f23566z;

    /* compiled from: AudioTrackPositionTracker.java */
    /* renamed from: androidx.media3.exoplayer.audio.x$a */
    public interface a {
        /* renamed from: a */
        void mo19719a(long j14, long j15, long j16, long j17);

        /* renamed from: b */
        void mo19720b(long j14, long j15, long j16, long j17);

        /* renamed from: c */
        void mo19721c(int i14, long j14);

        /* renamed from: d */
        void mo19722d(long j14);

        /* renamed from: e */
        void mo19723e(long j14);
    }

    public C4299x(a aVar) {
        this.f23541a = (a) C4176a.m19074e(aVar);
        if (C4197k0.f23020a >= 18) {
            try {
                this.f23554n = AudioTrack.class.getMethod("getLatency", null);
            } catch (NoSuchMethodException unused) {
            }
        }
        this.f23542b = new long[10];
        this.f23540J = InterfaceC4182d.f22979a;
    }

    /* renamed from: o */
    public static boolean m19895o(int i14) {
        if (C4197k0.f23020a < 23) {
            return i14 == 5 || i14 == 6;
        }
        return false;
    }

    /* renamed from: a */
    public void m19896a() {
        this.f23538H = true;
    }

    /* renamed from: b */
    public final boolean m19897b() {
        return this.f23548h && ((AudioTrack) C4176a.m19074e(this.f23543c)).getPlayState() == 2 && m19900e() == 0;
    }

    /* renamed from: c */
    public int m19898c(long j14) {
        return this.f23545e - ((int) (j14 - (m19900e() * this.f23544d)));
    }

    /* renamed from: d */
    public long m19899d(boolean z14) {
        long jM19901f;
        if (((AudioTrack) C4176a.m19074e(this.f23543c)).getPlayState() == 3) {
            m19908m();
        }
        long jNanoTime = this.f23540J.nanoTime() / 1000;
        C4298w c4298w = (C4298w) C4176a.m19074e(this.f23546f);
        boolean zM19887d = c4298w.m19887d();
        if (zM19887d) {
            jM19901f = C4197k0.m19244c1(c4298w.m19885b(), this.f23547g) + C4197k0.m19258h0(jNanoTime - c4298w.m19886c(), this.f23550j);
        } else {
            jM19901f = this.f23564x == 0 ? m19901f() : C4197k0.m19258h0(this.f23552l + jNanoTime, this.f23550j);
            if (!z14) {
                jM19901f = Math.max(0L, jM19901f - this.f23555o);
            }
        }
        if (this.f23535E != zM19887d) {
            this.f23537G = this.f23534D;
            this.f23536F = this.f23533C;
        }
        long j14 = jNanoTime - this.f23537G;
        if (j14 < 1000000) {
            long jM19258h0 = this.f23536F + C4197k0.m19258h0(j14, this.f23550j);
            long j15 = (j14 * 1000) / 1000000;
            jM19901f = ((jM19901f * j15) + ((1000 - j15) * jM19258h0)) / 1000;
        }
        if (!this.f23551k) {
            long j16 = this.f23533C;
            if (jM19901f > j16) {
                this.f23551k = true;
                this.f23541a.mo19722d(this.f23540J.currentTimeMillis() - C4197k0.m19307x1(C4197k0.m19273m0(C4197k0.m19307x1(jM19901f - j16), this.f23550j)));
            }
        }
        this.f23534D = jNanoTime;
        this.f23533C = jM19901f;
        this.f23535E = zM19887d;
        return jM19901f;
    }

    /* renamed from: e */
    public final long m19900e() {
        long jElapsedRealtime = this.f23540J.elapsedRealtime();
        if (this.f23565y != -9223372036854775807L) {
            if (((AudioTrack) C4176a.m19074e(this.f23543c)).getPlayState() == 2) {
                return this.f23531A;
            }
            return Math.min(this.f23532B, this.f23531A + C4197k0.m19194F(C4197k0.m19258h0(C4197k0.m19219R0(jElapsedRealtime) - this.f23565y, this.f23550j), this.f23547g));
        }
        if (jElapsedRealtime - this.f23559s >= 5) {
            m19917w(jElapsedRealtime);
            this.f23559s = jElapsedRealtime;
        }
        return this.f23560t + this.f23539I + (this.f23561u << 32);
    }

    /* renamed from: f */
    public final long m19901f() {
        return C4197k0.m19244c1(m19900e(), this.f23547g);
    }

    /* renamed from: g */
    public void m19902g(long j14) {
        this.f23531A = m19900e();
        this.f23565y = C4197k0.m19219R0(this.f23540J.elapsedRealtime());
        this.f23532B = j14;
    }

    /* renamed from: h */
    public boolean m19903h(long j14) {
        return j14 > C4197k0.m19194F(m19899d(false), this.f23547g) || m19897b();
    }

    /* renamed from: i */
    public boolean m19904i() {
        return ((AudioTrack) C4176a.m19074e(this.f23543c)).getPlayState() == 3;
    }

    /* renamed from: j */
    public boolean m19905j(long j14) {
        return this.f23566z != -9223372036854775807L && j14 > 0 && this.f23540J.elapsedRealtime() - this.f23566z >= 200;
    }

    /* renamed from: k */
    public boolean m19906k(long j14) {
        int playState = ((AudioTrack) C4176a.m19074e(this.f23543c)).getPlayState();
        if (this.f23548h) {
            if (playState == 2) {
                this.f23556p = false;
                return false;
            }
            if (playState == 1 && m19900e() == 0) {
                return false;
            }
        }
        boolean z14 = this.f23556p;
        boolean zM19903h = m19903h(j14);
        this.f23556p = zM19903h;
        if (z14 && !zM19903h && playState != 1) {
            this.f23541a.mo19721c(this.f23545e, C4197k0.m19307x1(this.f23549i));
        }
        return true;
    }

    /* renamed from: l */
    public final void m19907l(long j14) {
        C4298w c4298w = (C4298w) C4176a.m19074e(this.f23546f);
        if (c4298w.m19888e(j14)) {
            long jM19886c = c4298w.m19886c();
            long jM19885b = c4298w.m19885b();
            long jM19901f = m19901f();
            if (Math.abs(jM19886c - j14) > 5000000) {
                this.f23541a.mo19720b(jM19885b, jM19886c, j14, jM19901f);
                c4298w.m19889f();
            } else if (Math.abs(C4197k0.m19244c1(jM19885b, this.f23547g) - jM19901f) <= 5000000) {
                c4298w.m19884a();
            } else {
                this.f23541a.mo19719a(jM19885b, jM19886c, j14, jM19901f);
                c4298w.m19889f();
            }
        }
    }

    /* renamed from: m */
    public final void m19908m() {
        long jNanoTime = this.f23540J.nanoTime() / 1000;
        if (jNanoTime - this.f23553m >= 30000) {
            long jM19901f = m19901f();
            if (jM19901f != 0) {
                this.f23542b[this.f23563w] = C4197k0.m19273m0(jM19901f, this.f23550j) - jNanoTime;
                this.f23563w = (this.f23563w + 1) % 10;
                int i14 = this.f23564x;
                if (i14 < 10) {
                    this.f23564x = i14 + 1;
                }
                this.f23553m = jNanoTime;
                this.f23552l = 0L;
                int i15 = 0;
                while (true) {
                    int i16 = this.f23564x;
                    if (i15 >= i16) {
                        break;
                    }
                    this.f23552l += this.f23542b[i15] / i16;
                    i15++;
                }
            } else {
                return;
            }
        }
        if (this.f23548h) {
            return;
        }
        m19907l(jNanoTime);
        m19909n(jNanoTime);
    }

    /* renamed from: n */
    public final void m19909n(long j14) {
        Method method;
        if (!this.f23557q || (method = this.f23554n) == null || j14 - this.f23558r < 500000) {
            return;
        }
        try {
            long jIntValue = (((Integer) C4197k0.m19260i((Integer) method.invoke(C4176a.m19074e(this.f23543c), null))).intValue() * 1000) - this.f23549i;
            this.f23555o = jIntValue;
            long jMax = Math.max(jIntValue, 0L);
            this.f23555o = jMax;
            if (jMax > 5000000) {
                this.f23541a.mo19723e(jMax);
                this.f23555o = 0L;
            }
        } catch (Exception unused) {
            this.f23554n = null;
        }
        this.f23558r = j14;
    }

    /* renamed from: p */
    public boolean m19910p() {
        m19912r();
        if (this.f23565y == -9223372036854775807L) {
            ((C4298w) C4176a.m19074e(this.f23546f)).m19890g();
            return true;
        }
        this.f23531A = m19900e();
        return false;
    }

    /* renamed from: q */
    public void m19911q() {
        m19912r();
        this.f23543c = null;
        this.f23546f = null;
    }

    /* renamed from: r */
    public final void m19912r() {
        this.f23552l = 0L;
        this.f23564x = 0;
        this.f23563w = 0;
        this.f23553m = 0L;
        this.f23534D = 0L;
        this.f23537G = 0L;
        this.f23551k = false;
    }

    /* renamed from: s */
    public void m19913s(AudioTrack audioTrack, boolean z14, int i14, int i15, int i16) {
        this.f23543c = audioTrack;
        this.f23544d = i15;
        this.f23545e = i16;
        this.f23546f = new C4298w(audioTrack);
        this.f23547g = audioTrack.getSampleRate();
        this.f23548h = z14 && m19895o(i14);
        boolean zM19201I0 = C4197k0.m19201I0(i14);
        this.f23557q = zM19201I0;
        this.f23549i = zM19201I0 ? C4197k0.m19244c1(i16 / i15, this.f23547g) : -9223372036854775807L;
        this.f23560t = 0L;
        this.f23561u = 0L;
        this.f23538H = false;
        this.f23539I = 0L;
        this.f23562v = 0L;
        this.f23556p = false;
        this.f23565y = -9223372036854775807L;
        this.f23566z = -9223372036854775807L;
        this.f23558r = 0L;
        this.f23555o = 0L;
        this.f23550j = 1.0f;
    }

    /* renamed from: t */
    public void m19914t(float f14) {
        this.f23550j = f14;
        C4298w c4298w = this.f23546f;
        if (c4298w != null) {
            c4298w.m19890g();
        }
        m19912r();
    }

    /* renamed from: u */
    public void m19915u(InterfaceC4182d interfaceC4182d) {
        this.f23540J = interfaceC4182d;
    }

    /* renamed from: v */
    public void m19916v() {
        if (this.f23565y != -9223372036854775807L) {
            this.f23565y = C4197k0.m19219R0(this.f23540J.elapsedRealtime());
        }
        ((C4298w) C4176a.m19074e(this.f23546f)).m19890g();
    }

    /* renamed from: w */
    public final void m19917w(long j14) {
        int playState = ((AudioTrack) C4176a.m19074e(this.f23543c)).getPlayState();
        if (playState == 1) {
            return;
        }
        long playbackHeadPosition = r0.getPlaybackHeadPosition() & 4294967295L;
        if (this.f23548h) {
            if (playState == 2 && playbackHeadPosition == 0) {
                this.f23562v = this.f23560t;
            }
            playbackHeadPosition += this.f23562v;
        }
        if (C4197k0.f23020a <= 29) {
            if (playbackHeadPosition == 0 && this.f23560t > 0 && playState == 3) {
                if (this.f23566z == -9223372036854775807L) {
                    this.f23566z = j14;
                    return;
                }
                return;
            }
            this.f23566z = -9223372036854775807L;
        }
        long j15 = this.f23560t;
        if (j15 > playbackHeadPosition) {
            if (this.f23538H) {
                this.f23539I += j15;
                this.f23538H = false;
            } else {
                this.f23561u++;
            }
        }
        this.f23560t = playbackHeadPosition;
    }
}
