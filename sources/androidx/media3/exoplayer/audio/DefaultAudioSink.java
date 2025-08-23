package androidx.media3.exoplayer.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioRouting;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.C4165a;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.C4167a;
import androidx.media3.common.audio.C4169c;
import androidx.media3.common.audio.C4170d;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4188g;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.InterfaceC4182d;
import androidx.media3.exoplayer.InterfaceC4371k;
import androidx.media3.exoplayer.audio.AudioCapabilitiesReceiver;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.C4280j0;
import androidx.media3.exoplayer.audio.C4299x;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import nm3.AbstractC55477b2;
import nm3.AbstractC55507l0;
import p037b6.C6061b;
import p037b6.C6063c;
import p037b6.C6072g0;
import p037b6.C6074h0;
import p037b6.C6085n;
import p200e5.C24001d;
import p200e5.C24005f;
import p200e5.C24025v;
import p200e5.C24026w;
import p230f5.InterfaceC26393a;
import p425m5.C46288v3;

/* loaded from: classes.dex */
public final class DefaultAudioSink implements AudioSink {

    /* renamed from: m0 */
    public static boolean f23297m0 = false;

    /* renamed from: n0 */
    public static final Object f23298n0 = new Object();

    /* renamed from: o0 */
    public static ExecutorService f23299o0;

    /* renamed from: p0 */
    public static int f23300p0;

    /* renamed from: A */
    public C4257j f23301A;

    /* renamed from: B */
    public C24001d f23302B;

    /* renamed from: C */
    public C4256i f23303C;

    /* renamed from: D */
    public C4256i f23304D;

    /* renamed from: E */
    public C24026w f23305E;

    /* renamed from: F */
    public boolean f23306F;

    /* renamed from: G */
    public ByteBuffer f23307G;

    /* renamed from: H */
    public int f23308H;

    /* renamed from: I */
    public long f23309I;

    /* renamed from: J */
    public long f23310J;

    /* renamed from: K */
    public long f23311K;

    /* renamed from: L */
    public long f23312L;

    /* renamed from: M */
    public int f23313M;

    /* renamed from: N */
    public boolean f23314N;

    /* renamed from: O */
    public boolean f23315O;

    /* renamed from: P */
    public long f23316P;

    /* renamed from: Q */
    public float f23317Q;

    /* renamed from: R */
    public ByteBuffer f23318R;

    /* renamed from: S */
    public int f23319S;

    /* renamed from: T */
    public ByteBuffer f23320T;

    /* renamed from: U */
    public byte[] f23321U;

    /* renamed from: V */
    public int f23322V;

    /* renamed from: W */
    public boolean f23323W;

    /* renamed from: X */
    public boolean f23324X;

    /* renamed from: Y */
    public boolean f23325Y;

    /* renamed from: Z */
    public boolean f23326Z;

    /* renamed from: a */
    public final Context f23327a;

    /* renamed from: a0 */
    public int f23328a0;

    /* renamed from: b */
    public final InterfaceC26393a f23329b;

    /* renamed from: b0 */
    public C24005f f23330b0;

    /* renamed from: c */
    public final boolean f23331c;

    /* renamed from: c0 */
    public C4275h f23332c0;

    /* renamed from: d */
    public final C4300y f23333d;

    /* renamed from: d0 */
    public boolean f23334d0;

    /* renamed from: e */
    public final C4290o0 f23335e;

    /* renamed from: e0 */
    public long f23336e0;

    /* renamed from: f */
    public final AbstractC55507l0<AudioProcessor> f23337f;

    /* renamed from: f0 */
    public long f23338f0;

    /* renamed from: g */
    public final AbstractC55507l0<AudioProcessor> f23339g;

    /* renamed from: g0 */
    public boolean f23340g0;

    /* renamed from: h */
    public final C4188g f23341h;

    /* renamed from: h0 */
    public boolean f23342h0;

    /* renamed from: i */
    public final C4299x f23343i;

    /* renamed from: i0 */
    public Looper f23344i0;

    /* renamed from: j */
    public final ArrayDeque<C4256i> f23345j;

    /* renamed from: j0 */
    public long f23346j0;

    /* renamed from: k */
    public final boolean f23347k;

    /* renamed from: k0 */
    public long f23348k0;

    /* renamed from: l */
    public int f23349l;

    /* renamed from: l0 */
    public Handler f23350l0;

    /* renamed from: m */
    public C4260m f23351m;

    /* renamed from: n */
    public final C4258k<AudioSink.InitializationException> f23352n;

    /* renamed from: o */
    public final C4258k<AudioSink.WriteException> f23353o;

    /* renamed from: p */
    public final InterfaceC4252e f23354p;

    /* renamed from: q */
    public final InterfaceC4251d f23355q;

    /* renamed from: r */
    public final InterfaceC4371k.a f23356r;

    /* renamed from: s */
    public C46288v3 f23357s;

    /* renamed from: t */
    public AudioSink.InterfaceC4247b f23358t;

    /* renamed from: u */
    public C4254g f23359u;

    /* renamed from: v */
    public C4254g f23360v;

    /* renamed from: w */
    public C4167a f23361w;

    /* renamed from: x */
    public AudioTrack f23362x;

    /* renamed from: y */
    public C4269e f23363y;

    /* renamed from: z */
    public AudioCapabilitiesReceiver f23364z;

    public static final class InvalidAudioTrackTimestampException extends RuntimeException {
        public InvalidAudioTrackTimestampException(String str) {
            super(str);
        }
    }

    /* renamed from: androidx.media3.exoplayer.audio.DefaultAudioSink$b */
    public static final class C4249b {
        /* renamed from: a */
        public static void m19681a(AudioTrack audioTrack, C4275h c4275h) {
            audioTrack.setPreferredDevice(c4275h == null ? null : c4275h.f23423a);
        }
    }

    /* renamed from: androidx.media3.exoplayer.audio.DefaultAudioSink$c */
    public static final class C4250c {
        /* renamed from: a */
        public static void m19682a(AudioTrack audioTrack, C46288v3 c46288v3) {
            LogSessionId logSessionIdM145917a = c46288v3.m145917a();
            if (logSessionIdM145917a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            audioTrack.setLogSessionId(logSessionIdM145917a);
        }
    }

    /* renamed from: androidx.media3.exoplayer.audio.DefaultAudioSink$d */
    public interface InterfaceC4251d {
        /* renamed from: a */
        C4277i mo19683a(C4165a c4165a, C24001d c24001d);
    }

    /* renamed from: androidx.media3.exoplayer.audio.DefaultAudioSink$e */
    public interface InterfaceC4252e {

        /* renamed from: a */
        public static final InterfaceC4252e f23365a = new C4280j0.a().m19776h();

        /* renamed from: a */
        int mo19684a(int i14, int i15, int i16, int i17, int i18, int i19, double d14);
    }

    /* renamed from: androidx.media3.exoplayer.audio.DefaultAudioSink$f */
    public static final class C4253f {

        /* renamed from: a */
        public final Context f23366a;

        /* renamed from: c */
        public InterfaceC26393a f23368c;

        /* renamed from: d */
        public boolean f23369d;

        /* renamed from: e */
        public boolean f23370e;

        /* renamed from: f */
        public boolean f23371f;

        /* renamed from: h */
        public InterfaceC4251d f23373h;

        /* renamed from: i */
        public InterfaceC4371k.a f23374i;

        /* renamed from: b */
        public C4269e f23367b = C4269e.f23412c;

        /* renamed from: g */
        public InterfaceC4252e f23372g = InterfaceC4252e.f23365a;

        public C4253f(Context context) {
            this.f23366a = context;
        }

        /* renamed from: i */
        public DefaultAudioSink m19693i() {
            C4176a.m19076g(!this.f23371f);
            this.f23371f = true;
            if (this.f23368c == null) {
                this.f23368c = new C4255h(new AudioProcessor[0]);
            }
            if (this.f23373h == null) {
                this.f23373h = new C4301z(this.f23366a);
            }
            return new DefaultAudioSink(this);
        }

        /* renamed from: j */
        public C4253f m19694j(boolean z14) {
            this.f23370e = z14;
            return this;
        }

        /* renamed from: k */
        public C4253f m19695k(boolean z14) {
            this.f23369d = z14;
            return this;
        }
    }

    /* renamed from: androidx.media3.exoplayer.audio.DefaultAudioSink$g */
    public static final class C4254g {

        /* renamed from: a */
        public final C4165a f23375a;

        /* renamed from: b */
        public final int f23376b;

        /* renamed from: c */
        public final int f23377c;

        /* renamed from: d */
        public final int f23378d;

        /* renamed from: e */
        public final int f23379e;

        /* renamed from: f */
        public final int f23380f;

        /* renamed from: g */
        public final int f23381g;

        /* renamed from: h */
        public final int f23382h;

        /* renamed from: i */
        public final C4167a f23383i;

        /* renamed from: j */
        public final boolean f23384j;

        /* renamed from: k */
        public final boolean f23385k;

        /* renamed from: l */
        public final boolean f23386l;

        public C4254g(C4165a c4165a, int i14, int i15, int i16, int i17, int i18, int i19, int i24, C4167a c4167a, boolean z14, boolean z15, boolean z16) {
            this.f23375a = c4165a;
            this.f23376b = i14;
            this.f23377c = i15;
            this.f23378d = i16;
            this.f23379e = i17;
            this.f23380f = i18;
            this.f23381g = i19;
            this.f23382h = i24;
            this.f23383i = c4167a;
            this.f23384j = z14;
            this.f23385k = z15;
            this.f23386l = z16;
        }

        /* renamed from: j */
        public static AudioAttributes m19696j(C24001d c24001d, boolean z14) {
            return z14 ? m19697k() : c24001d.m70550a().f84363a;
        }

        /* renamed from: k */
        public static AudioAttributes m19697k() {
            return new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        }

        /* renamed from: a */
        public AudioTrack m19698a(C24001d c24001d, int i14) throws AudioSink.InitializationException {
            try {
                AudioTrack audioTrackM19702e = m19702e(c24001d, i14);
                int state = audioTrackM19702e.getState();
                if (state == 1) {
                    return audioTrackM19702e;
                }
                try {
                    audioTrackM19702e.release();
                } catch (Exception unused) {
                }
                throw new AudioSink.InitializationException(state, this.f23379e, this.f23380f, this.f23382h, this.f23375a, m19708m(), null);
            } catch (IllegalArgumentException | UnsupportedOperationException e14) {
                throw new AudioSink.InitializationException(0, this.f23379e, this.f23380f, this.f23382h, this.f23375a, m19708m(), e14);
            }
        }

        /* renamed from: b */
        public AudioSink.C4246a m19699b() {
            return new AudioSink.C4246a(this.f23381g, this.f23379e, this.f23380f, this.f23386l, this.f23377c == 1, this.f23382h);
        }

        /* renamed from: c */
        public boolean m19700c(C4254g c4254g) {
            return c4254g.f23377c == this.f23377c && c4254g.f23381g == this.f23381g && c4254g.f23379e == this.f23379e && c4254g.f23380f == this.f23380f && c4254g.f23378d == this.f23378d && c4254g.f23384j == this.f23384j && c4254g.f23385k == this.f23385k;
        }

        /* renamed from: d */
        public C4254g m19701d(int i14) {
            return new C4254g(this.f23375a, this.f23376b, this.f23377c, this.f23378d, this.f23379e, this.f23380f, this.f23381g, i14, this.f23383i, this.f23384j, this.f23385k, this.f23386l);
        }

        /* renamed from: e */
        public final AudioTrack m19702e(C24001d c24001d, int i14) {
            int i15 = C4197k0.f23020a;
            return i15 >= 29 ? m19704g(c24001d, i14) : i15 >= 21 ? m19703f(c24001d, i14) : m19705h(c24001d, i14);
        }

        /* renamed from: f */
        public final AudioTrack m19703f(C24001d c24001d, int i14) {
            return new AudioTrack(m19696j(c24001d, this.f23386l), C4197k0.m19206L(this.f23379e, this.f23380f, this.f23381g), this.f23382h, 1, i14);
        }

        /* renamed from: g */
        public final AudioTrack m19704g(C24001d c24001d, int i14) {
            return new AudioTrack.Builder().setAudioAttributes(m19696j(c24001d, this.f23386l)).setAudioFormat(C4197k0.m19206L(this.f23379e, this.f23380f, this.f23381g)).setTransferMode(1).setBufferSizeInBytes(this.f23382h).setSessionId(i14).setOffloadedPlayback(this.f23377c == 1).build();
        }

        /* renamed from: h */
        public final AudioTrack m19705h(C24001d c24001d, int i14) {
            int iM19282p0 = C4197k0.m19282p0(c24001d.f84359c);
            return i14 == 0 ? new AudioTrack(iM19282p0, this.f23379e, this.f23380f, this.f23381g, this.f23382h, 1) : new AudioTrack(iM19282p0, this.f23379e, this.f23380f, this.f23381g, this.f23382h, 1, i14);
        }

        /* renamed from: i */
        public long m19706i(long j14) {
            return C4197k0.m19244c1(j14, this.f23379e);
        }

        /* renamed from: l */
        public long m19707l(long j14) {
            return C4197k0.m19244c1(j14, this.f23375a.f22790z);
        }

        /* renamed from: m */
        public boolean m19708m() {
            return this.f23377c == 1;
        }
    }

    /* renamed from: androidx.media3.exoplayer.audio.DefaultAudioSink$h */
    public static class C4255h implements InterfaceC26393a {

        /* renamed from: a */
        public final AudioProcessor[] f23387a;

        /* renamed from: b */
        public final C4286m0 f23388b;

        /* renamed from: c */
        public final C4169c f23389c;

        public C4255h(AudioProcessor... audioProcessorArr) {
            this(audioProcessorArr, new C4286m0(), new C4169c());
        }

        @Override // p230f5.InterfaceC26393a
        /* renamed from: a */
        public AudioProcessor[] mo19709a() {
            return this.f23387a;
        }

        @Override // p230f5.InterfaceC26393a
        /* renamed from: b */
        public long mo19710b() {
            return this.f23388b.m19838u();
        }

        @Override // p230f5.InterfaceC26393a
        /* renamed from: c */
        public C24026w mo19711c(C24026w c24026w) {
            this.f23389c.m18963i(c24026w.f84716a);
            this.f23389c.m18962h(c24026w.f84717b);
            return c24026w;
        }

        @Override // p230f5.InterfaceC26393a
        /* renamed from: d */
        public long mo19712d(long j14) {
            return this.f23389c.m18961g(j14);
        }

        @Override // p230f5.InterfaceC26393a
        /* renamed from: e */
        public boolean mo19713e(boolean z14) {
            this.f23388b.m19828D(z14);
            return z14;
        }

        public C4255h(AudioProcessor[] audioProcessorArr, C4286m0 c4286m0, C4169c c4169c) {
            AudioProcessor[] audioProcessorArr2 = new AudioProcessor[audioProcessorArr.length + 2];
            this.f23387a = audioProcessorArr2;
            System.arraycopy(audioProcessorArr, 0, audioProcessorArr2, 0, audioProcessorArr.length);
            this.f23388b = c4286m0;
            this.f23389c = c4169c;
            audioProcessorArr2[audioProcessorArr.length] = c4286m0;
            audioProcessorArr2[audioProcessorArr.length + 1] = c4169c;
        }
    }

    /* renamed from: androidx.media3.exoplayer.audio.DefaultAudioSink$i */
    public static final class C4256i {

        /* renamed from: a */
        public final C24026w f23390a;

        /* renamed from: b */
        public final long f23391b;

        /* renamed from: c */
        public final long f23392c;

        public C4256i(C24026w c24026w, long j14, long j15) {
            this.f23390a = c24026w;
            this.f23391b = j14;
            this.f23392c = j15;
        }
    }

    /* renamed from: androidx.media3.exoplayer.audio.DefaultAudioSink$j */
    public static final class C4257j {

        /* renamed from: a */
        public final AudioTrack f23393a;

        /* renamed from: b */
        public final AudioCapabilitiesReceiver f23394b;

        /* renamed from: c */
        public AudioRouting.OnRoutingChangedListener f23395c = new AudioRouting.OnRoutingChangedListener() { // from class: androidx.media3.exoplayer.audio.h0
            @Override // android.media.AudioRouting.OnRoutingChangedListener
            public final void onRoutingChanged(AudioRouting audioRouting) {
                this.f23424a.m19715b(audioRouting);
            }
        };

        public C4257j(AudioTrack audioTrack, AudioCapabilitiesReceiver audioCapabilitiesReceiver) {
            this.f23393a = audioTrack;
            this.f23394b = audioCapabilitiesReceiver;
            audioTrack.addOnRoutingChangedListener(this.f23395c, new Handler(Looper.myLooper()));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m19715b(AudioRouting audioRouting) {
            if (this.f23395c == null || audioRouting.getRoutedDevice() == null) {
                return;
            }
            this.f23394b.m19592i(audioRouting.getRoutedDevice());
        }

        /* renamed from: c */
        public void m19716c() {
            this.f23393a.removeOnRoutingChangedListener((AudioRouting.OnRoutingChangedListener) C4176a.m19074e(this.f23395c));
            this.f23395c = null;
        }
    }

    /* renamed from: androidx.media3.exoplayer.audio.DefaultAudioSink$k */
    public static final class C4258k<T extends Exception> {

        /* renamed from: a */
        public final long f23396a;

        /* renamed from: b */
        public T f23397b;

        /* renamed from: c */
        public long f23398c;

        public C4258k(long j14) {
            this.f23396a = j14;
        }

        /* renamed from: a */
        public void m19717a() {
            this.f23397b = null;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: T extends java.lang.Exception */
        /* renamed from: b */
        public void m19718b(T t14) throws Exception {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.f23397b == null) {
                this.f23397b = t14;
                this.f23398c = this.f23396a + jElapsedRealtime;
            }
            if (jElapsedRealtime >= this.f23398c) {
                T t15 = this.f23397b;
                if (t15 != t14) {
                    t15.addSuppressed(t14);
                }
                T t16 = this.f23397b;
                m19717a();
                throw t16;
            }
        }
    }

    /* renamed from: androidx.media3.exoplayer.audio.DefaultAudioSink$l */
    public final class C4259l implements C4299x.a {
        public C4259l() {
        }

        @Override // androidx.media3.exoplayer.audio.C4299x.a
        /* renamed from: a */
        public void mo19719a(long j14, long j15, long j16, long j17) {
            String str = "Spurious audio timestamp (frame position mismatch): " + j14 + ", " + j15 + ", " + j16 + ", " + j17 + ", " + DefaultAudioSink.this.m19659S() + ", " + DefaultAudioSink.this.m19660T();
            if (DefaultAudioSink.f23297m0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            C4203p.m19342h("DefaultAudioSink", str);
        }

        @Override // androidx.media3.exoplayer.audio.C4299x.a
        /* renamed from: b */
        public void mo19720b(long j14, long j15, long j16, long j17) {
            String str = "Spurious audio timestamp (system clock mismatch): " + j14 + ", " + j15 + ", " + j16 + ", " + j17 + ", " + DefaultAudioSink.this.m19659S() + ", " + DefaultAudioSink.this.m19660T();
            if (DefaultAudioSink.f23297m0) {
                throw new InvalidAudioTrackTimestampException(str);
            }
            C4203p.m19342h("DefaultAudioSink", str);
        }

        @Override // androidx.media3.exoplayer.audio.C4299x.a
        /* renamed from: c */
        public void mo19721c(int i14, long j14) {
            if (DefaultAudioSink.this.f23358t != null) {
                DefaultAudioSink.this.f23358t.mo19631f(i14, j14, SystemClock.elapsedRealtime() - DefaultAudioSink.this.f23338f0);
            }
        }

        @Override // androidx.media3.exoplayer.audio.C4299x.a
        /* renamed from: d */
        public void mo19722d(long j14) {
            if (DefaultAudioSink.this.f23358t != null) {
                DefaultAudioSink.this.f23358t.mo19629d(j14);
            }
        }

        @Override // androidx.media3.exoplayer.audio.C4299x.a
        /* renamed from: e */
        public void mo19723e(long j14) {
            C4203p.m19342h("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j14);
        }
    }

    /* renamed from: androidx.media3.exoplayer.audio.DefaultAudioSink$m */
    public final class C4260m {

        /* renamed from: a */
        public final Handler f23400a = new Handler(Looper.myLooper());

        /* renamed from: b */
        public final AudioTrack.StreamEventCallback f23401b;

        /* renamed from: androidx.media3.exoplayer.audio.DefaultAudioSink$m$a */
        public class a extends AudioTrack.StreamEventCallback {

            /* renamed from: a */
            public final /* synthetic */ DefaultAudioSink f23403a;

            public a(DefaultAudioSink defaultAudioSink) {
                this.f23403a = defaultAudioSink;
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onDataRequest(AudioTrack audioTrack, int i14) {
                if (audioTrack.equals(DefaultAudioSink.this.f23362x) && DefaultAudioSink.this.f23358t != null && DefaultAudioSink.this.f23325Y) {
                    DefaultAudioSink.this.f23358t.mo19635j();
                }
            }

            @Override // android.media.AudioTrack.StreamEventCallback
            public void onTearDown(AudioTrack audioTrack) {
                if (audioTrack.equals(DefaultAudioSink.this.f23362x) && DefaultAudioSink.this.f23358t != null && DefaultAudioSink.this.f23325Y) {
                    DefaultAudioSink.this.f23358t.mo19635j();
                }
            }
        }

        public C4260m() {
            this.f23401b = new a(DefaultAudioSink.this);
        }

        /* renamed from: a */
        public void m19724a(AudioTrack audioTrack) {
            Handler handler = this.f23400a;
            Objects.requireNonNull(handler);
            audioTrack.registerStreamEventCallback(new ExecutorC4278i0(handler), this.f23401b);
        }

        /* renamed from: b */
        public void m19725b(AudioTrack audioTrack) {
            audioTrack.unregisterStreamEventCallback(this.f23401b);
            this.f23400a.removeCallbacksAndMessages(null);
        }
    }

    /* renamed from: B */
    public static /* synthetic */ void m19636B(AudioTrack audioTrack, final AudioSink.InterfaceC4247b interfaceC4247b, Handler handler, final AudioSink.C4246a c4246a, C4188g c4188g) {
        try {
            audioTrack.flush();
            audioTrack.release();
            if (interfaceC4247b != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC4247b.mo19627b(c4246a);
                    }
                });
            }
            c4188g.m19152e();
            synchronized (f23298n0) {
                try {
                    int i14 = f23300p0 - 1;
                    f23300p0 = i14;
                    if (i14 == 0) {
                        f23299o0.shutdown();
                        f23299o0 = null;
                    }
                } finally {
                }
            }
        } catch (Throwable th4) {
            if (interfaceC4247b != null && handler.getLooper().getThread().isAlive()) {
                handler.post(new Runnable() { // from class: androidx.media3.exoplayer.audio.e0
                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC4247b.mo19627b(c4246a);
                    }
                });
            }
            c4188g.m19152e();
            synchronized (f23298n0) {
                try {
                    int i15 = f23300p0 - 1;
                    f23300p0 = i15;
                    if (i15 == 0) {
                        f23299o0.shutdown();
                        f23299o0 = null;
                    }
                    throw th4;
                } finally {
                }
            }
        }
    }

    /* renamed from: Q */
    public static int m19645Q(int i14, int i15, int i16) {
        int minBufferSize = AudioTrack.getMinBufferSize(i14, i15, i16);
        C4176a.m19076g(minBufferSize != -2);
        return minBufferSize;
    }

    /* renamed from: R */
    public static int m19646R(int i14, ByteBuffer byteBuffer) {
        switch (i14) {
            case 5:
            case 6:
            case 18:
                return C6061b.m26894e(byteBuffer);
            case 7:
            case 8:
                return C6085n.m27017f(byteBuffer);
            case 9:
                int iM26971m = C6072g0.m26971m(C4197k0.m19212O(byteBuffer, byteBuffer.position()));
                if (iM26971m != -1) {
                    return iM26971m;
                }
                throw new IllegalArgumentException();
            case 10:
                return 1024;
            case 11:
            case 12:
                return 2048;
            case 13:
            case 19:
            default:
                throw new IllegalStateException("Unexpected audio encoding: " + i14);
            case 14:
                int iM26891b = C6061b.m26891b(byteBuffer);
                if (iM26891b == -1) {
                    return 0;
                }
                return C6061b.m26898i(byteBuffer, iM26891b) * 16;
            case 15:
                return 512;
            case 16:
                return 1024;
            case 17:
                return C6063c.m26904c(byteBuffer);
            case 20:
                return C6074h0.m26983h(byteBuffer);
        }
    }

    /* renamed from: W */
    public static boolean m19647W(int i14) {
        return (C4197k0.f23020a >= 24 && i14 == -6) || i14 == -32;
    }

    /* renamed from: Y */
    public static boolean m19648Y(AudioTrack audioTrack) {
        return C4197k0.f23020a >= 29 && audioTrack.isOffloadedPlayback();
    }

    /* renamed from: g0 */
    public static void m19649g0(final AudioTrack audioTrack, final C4188g c4188g, final AudioSink.InterfaceC4247b interfaceC4247b, final AudioSink.C4246a c4246a) {
        c4188g.m19150c();
        final Handler handler = new Handler(Looper.myLooper());
        synchronized (f23298n0) {
            try {
                if (f23299o0 == null) {
                    f23299o0 = C4197k0.m19221S0("ExoPlayer:AudioTrackReleaseThread");
                }
                f23300p0++;
                f23299o0.execute(new Runnable() { // from class: androidx.media3.exoplayer.audio.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        DefaultAudioSink.m19636B(audioTrack, interfaceC4247b, handler, c4246a, c4188g);
                    }
                });
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: l0 */
    public static void m19650l0(AudioTrack audioTrack, float f14) {
        audioTrack.setVolume(f14);
    }

    /* renamed from: m0 */
    public static void m19651m0(AudioTrack audioTrack, float f14) {
        audioTrack.setStereoVolume(f14, f14);
    }

    /* renamed from: s0 */
    public static int m19652s0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i14) {
        return audioTrack.write(byteBuffer, i14, 1);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: A */
    public void mo19599A(boolean z14) {
        this.f23306F = z14;
        m19672i0(m19678q0() ? C24026w.f84712d : this.f23305E);
    }

    /* renamed from: K */
    public final void m19653K(long j14) {
        C24026w c24026wMo19711c;
        if (m19678q0()) {
            c24026wMo19711c = C24026w.f84712d;
        } else {
            c24026wMo19711c = m19676o0() ? this.f23329b.mo19711c(this.f23305E) : C24026w.f84712d;
            this.f23305E = c24026wMo19711c;
        }
        C24026w c24026w = c24026wMo19711c;
        this.f23306F = m19676o0() ? this.f23329b.mo19713e(this.f23306F) : false;
        this.f23345j.add(new C4256i(c24026w, Math.max(0L, j14), this.f23360v.m19706i(m19660T())));
        m19675n0();
        AudioSink.InterfaceC4247b interfaceC4247b = this.f23358t;
        if (interfaceC4247b != null) {
            interfaceC4247b.onSkipSilenceEnabledChanged(this.f23306F);
        }
    }

    /* renamed from: L */
    public final long m19654L(long j14) {
        while (!this.f23345j.isEmpty() && j14 >= this.f23345j.getFirst().f23392c) {
            this.f23304D = this.f23345j.remove();
        }
        C4256i c4256i = this.f23304D;
        long j15 = j14 - c4256i.f23392c;
        if (c4256i.f23390a.equals(C24026w.f84712d)) {
            return this.f23304D.f23391b + j15;
        }
        if (this.f23345j.isEmpty()) {
            return this.f23304D.f23391b + this.f23329b.mo19712d(j15);
        }
        C4256i first = this.f23345j.getFirst();
        return first.f23391b - C4197k0.m19258h0(first.f23392c - j14, this.f23304D.f23390a.f84716a);
    }

    /* renamed from: M */
    public final long m19655M(long j14) {
        long jMo19710b = this.f23329b.mo19710b();
        long jM19706i = j14 + this.f23360v.m19706i(jMo19710b);
        long j15 = this.f23346j0;
        if (jMo19710b > j15) {
            long jM19706i2 = this.f23360v.m19706i(jMo19710b - j15);
            this.f23346j0 = jMo19710b;
            m19661U(jM19706i2);
        }
        return jM19706i;
    }

    /* renamed from: N */
    public final AudioTrack m19656N(C4254g c4254g) throws AudioSink.InitializationException {
        try {
            AudioTrack audioTrackM19698a = c4254g.m19698a(this.f23302B, this.f23328a0);
            InterfaceC4371k.a aVar = this.f23356r;
            if (aVar == null) {
                return audioTrackM19698a;
            }
            aVar.m20580j(m19648Y(audioTrackM19698a));
            return audioTrackM19698a;
        } catch (AudioSink.InitializationException e14) {
            AudioSink.InterfaceC4247b interfaceC4247b = this.f23358t;
            if (interfaceC4247b != null) {
                interfaceC4247b.mo19628c(e14);
            }
            throw e14;
        }
    }

    /* renamed from: O */
    public final AudioTrack m19657O() throws AudioSink.InitializationException {
        try {
            return m19656N((C4254g) C4176a.m19074e(this.f23360v));
        } catch (AudioSink.InitializationException e14) {
            C4254g c4254g = this.f23360v;
            if (c4254g.f23382h > 1000000) {
                C4254g c4254gM19701d = c4254g.m19701d(1000000);
                try {
                    AudioTrack audioTrackM19656N = this.m19656N(c4254gM19701d);
                    this.f23360v = c4254gM19701d;
                    return audioTrackM19656N;
                } catch (AudioSink.InitializationException e15) {
                    e14.addSuppressed(e15);
                    this.m19664Z();
                    throw e14;
                }
            }
            this.m19664Z();
            throw e14;
        }
    }

    /* renamed from: P */
    public final boolean m19658P() throws Exception {
        ByteBuffer byteBuffer;
        if (this.f23361w.m18950f()) {
            this.f23361w.m18952h();
            m19669e0(Long.MIN_VALUE);
            return this.f23361w.m18949e() && ((byteBuffer = this.f23320T) == null || !byteBuffer.hasRemaining());
        }
        ByteBuffer byteBuffer2 = this.f23320T;
        if (byteBuffer2 == null) {
            return true;
        }
        m19679r0(byteBuffer2, Long.MIN_VALUE);
        return this.f23320T == null;
    }

    /* renamed from: S */
    public final long m19659S() {
        return this.f23360v.f23377c == 0 ? this.f23309I / r0.f23376b : this.f23310J;
    }

    /* renamed from: T */
    public final long m19660T() {
        return this.f23360v.f23377c == 0 ? C4197k0.m19269l(this.f23311K, r0.f23378d) : this.f23312L;
    }

    /* renamed from: U */
    public final void m19661U(long j14) {
        this.f23348k0 += j14;
        if (this.f23350l0 == null) {
            this.f23350l0 = new Handler(Looper.myLooper());
        }
        this.f23350l0.removeCallbacksAndMessages(null);
        this.f23350l0.postDelayed(new Runnable() { // from class: androidx.media3.exoplayer.audio.c0
            @Override // java.lang.Runnable
            public final void run() {
                this.f23410d.m19665a0();
            }
        }, 100L);
    }

    /* renamed from: V */
    public final boolean m19662V() throws AudioSink.InitializationException {
        AudioCapabilitiesReceiver audioCapabilitiesReceiver;
        C46288v3 c46288v3;
        if (!this.f23341h.m19151d()) {
            return false;
        }
        AudioTrack audioTrackM19657O = m19657O();
        this.f23362x = audioTrackM19657O;
        if (m19648Y(audioTrackM19657O)) {
            m19670f0(this.f23362x);
            C4254g c4254g = this.f23360v;
            if (c4254g.f23385k) {
                AudioTrack audioTrack = this.f23362x;
                C4165a c4165a = c4254g.f23375a;
                audioTrack.setOffloadDelayPadding(c4165a.f22757B, c4165a.f22758C);
            }
        }
        int i14 = C4197k0.f23020a;
        if (i14 >= 31 && (c46288v3 = this.f23357s) != null) {
            C4250c.m19682a(this.f23362x, c46288v3);
        }
        this.f23328a0 = this.f23362x.getAudioSessionId();
        C4299x c4299x = this.f23343i;
        AudioTrack audioTrack2 = this.f23362x;
        C4254g c4254g2 = this.f23360v;
        c4299x.m19913s(audioTrack2, c4254g2.f23377c == 2, c4254g2.f23381g, c4254g2.f23378d, c4254g2.f23382h);
        m19674k0();
        int i15 = this.f23330b0.f84474a;
        if (i15 != 0) {
            this.f23362x.attachAuxEffect(i15);
            this.f23362x.setAuxEffectSendLevel(this.f23330b0.f84475b);
        }
        C4275h c4275h = this.f23332c0;
        if (c4275h != null && i14 >= 23) {
            C4249b.m19681a(this.f23362x, c4275h);
            AudioCapabilitiesReceiver audioCapabilitiesReceiver2 = this.f23364z;
            if (audioCapabilitiesReceiver2 != null) {
                audioCapabilitiesReceiver2.m19592i(this.f23332c0.f23423a);
            }
        }
        if (i14 >= 24 && (audioCapabilitiesReceiver = this.f23364z) != null) {
            this.f23301A = new C4257j(this.f23362x, audioCapabilitiesReceiver);
        }
        this.f23315O = true;
        AudioSink.InterfaceC4247b interfaceC4247b = this.f23358t;
        if (interfaceC4247b != null) {
            interfaceC4247b.mo19626a(this.f23360v.m19699b());
        }
        return true;
    }

    /* renamed from: X */
    public final boolean m19663X() {
        return this.f23362x != null;
    }

    /* renamed from: Z */
    public final void m19664Z() {
        if (this.f23360v.m19708m()) {
            this.f23340g0 = true;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: a */
    public boolean mo19600a(C4165a c4165a) {
        return mo19614o(c4165a) != 0;
    }

    /* renamed from: a0 */
    public final void m19665a0() {
        if (this.f23348k0 >= 300000) {
            this.f23358t.mo19630e();
            this.f23348k0 = 0L;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: b */
    public boolean mo19601b() {
        if (m19663X()) {
            return this.f23323W && !mo19616q();
        }
        return true;
    }

    /* renamed from: b0 */
    public final void m19666b0() {
        if (this.f23364z != null || this.f23327a == null) {
            return;
        }
        this.f23344i0 = Looper.myLooper();
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = new AudioCapabilitiesReceiver(this.f23327a, new AudioCapabilitiesReceiver.InterfaceC4245e() { // from class: androidx.media3.exoplayer.audio.d0
            @Override // androidx.media3.exoplayer.audio.AudioCapabilitiesReceiver.InterfaceC4245e
            /* renamed from: a */
            public final void mo19598a(C4269e c4269e) {
                this.f23411a.m19667c0(c4269e);
            }
        }, this.f23302B, this.f23332c0);
        this.f23364z = audioCapabilitiesReceiver;
        this.f23363y = audioCapabilitiesReceiver.m19590g();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: c */
    public void mo19602c() throws IllegalStateException {
        this.f23325Y = false;
        if (m19663X()) {
            if (this.f23343i.m19910p() || m19648Y(this.f23362x)) {
                this.f23362x.pause();
            }
        }
    }

    /* renamed from: c0 */
    public void m19667c0(C4269e c4269e) {
        C4176a.m19076g(this.f23344i0 == Looper.myLooper());
        if (c4269e.equals(this.f23363y)) {
            return;
        }
        this.f23363y = c4269e;
        AudioSink.InterfaceC4247b interfaceC4247b = this.f23358t;
        if (interfaceC4247b != null) {
            interfaceC4247b.mo19632g();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: d */
    public void mo19603d(C24026w c24026w) {
        this.f23305E = new C24026w(C4197k0.m19278o(c24026w.f84716a, 0.1f, 8.0f), C4197k0.m19278o(c24026w.f84717b, 0.1f, 8.0f));
        if (m19678q0()) {
            m19673j0();
        } else {
            m19672i0(c24026w);
        }
    }

    /* renamed from: d0 */
    public final void m19668d0() throws IllegalStateException {
        if (this.f23324X) {
            return;
        }
        this.f23324X = true;
        this.f23343i.m19902g(m19660T());
        this.f23362x.stop();
        this.f23308H = 0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: e */
    public C24026w mo19604e() {
        return this.f23305E;
    }

    /* renamed from: e0 */
    public final void m19669e0(long j14) throws Exception {
        ByteBuffer byteBufferM18948d;
        if (!this.f23361w.m18950f()) {
            ByteBuffer byteBuffer = this.f23318R;
            if (byteBuffer == null) {
                byteBuffer = AudioProcessor.f22824a;
            }
            m19679r0(byteBuffer, j14);
            return;
        }
        while (!this.f23361w.m18949e()) {
            do {
                byteBufferM18948d = this.f23361w.m18948d();
                if (byteBufferM18948d.hasRemaining()) {
                    m19679r0(byteBufferM18948d, j14);
                } else {
                    ByteBuffer byteBuffer2 = this.f23318R;
                    if (byteBuffer2 == null || !byteBuffer2.hasRemaining()) {
                        return;
                    } else {
                        this.f23361w.m18953i(this.f23318R);
                    }
                }
            } while (!byteBufferM18948d.hasRemaining());
            return;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: f */
    public void mo19605f() throws IllegalStateException {
        this.f23325Y = true;
        if (m19663X()) {
            this.f23343i.m19916v();
            this.f23362x.play();
        }
    }

    /* renamed from: f0 */
    public final void m19670f0(AudioTrack audioTrack) {
        if (this.f23351m == null) {
            this.f23351m = new C4260m();
        }
        this.f23351m.m19724a(audioTrack);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void flush() throws IllegalStateException {
        C4257j c4257j;
        if (m19663X()) {
            m19671h0();
            if (this.f23343i.m19904i()) {
                this.f23362x.pause();
            }
            if (m19648Y(this.f23362x)) {
                ((C4260m) C4176a.m19074e(this.f23351m)).m19725b(this.f23362x);
            }
            int i14 = C4197k0.f23020a;
            if (i14 < 21 && !this.f23326Z) {
                this.f23328a0 = 0;
            }
            AudioSink.C4246a c4246aM19699b = this.f23360v.m19699b();
            C4254g c4254g = this.f23359u;
            if (c4254g != null) {
                this.f23360v = c4254g;
                this.f23359u = null;
            }
            this.f23343i.m19911q();
            if (i14 >= 24 && (c4257j = this.f23301A) != null) {
                c4257j.m19716c();
                this.f23301A = null;
            }
            m19649g0(this.f23362x, this.f23341h, this.f23358t, c4246aM19699b);
            this.f23362x = null;
        }
        this.f23353o.m19717a();
        this.f23352n.m19717a();
        this.f23346j0 = 0L;
        this.f23348k0 = 0L;
        Handler handler = this.f23350l0;
        if (handler != null) {
            ((Handler) C4176a.m19074e(handler)).removeCallbacksAndMessages(null);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: g */
    public void mo19606g(InterfaceC4182d interfaceC4182d) {
        this.f23343i.m19915u(interfaceC4182d);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: h */
    public void mo19607h(float f14) {
        if (this.f23317Q != f14) {
            this.f23317Q = f14;
            m19674k0();
        }
    }

    /* renamed from: h0 */
    public final void m19671h0() {
        this.f23309I = 0L;
        this.f23310J = 0L;
        this.f23311K = 0L;
        this.f23312L = 0L;
        this.f23342h0 = false;
        this.f23313M = 0;
        this.f23304D = new C4256i(this.f23305E, 0L, 0L);
        this.f23316P = 0L;
        this.f23303C = null;
        this.f23345j.clear();
        this.f23318R = null;
        this.f23319S = 0;
        this.f23320T = null;
        this.f23324X = false;
        this.f23323W = false;
        this.f23307G = null;
        this.f23308H = 0;
        this.f23335e.m19846n();
        m19675n0();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: i */
    public void mo19608i(C24005f c24005f) {
        if (this.f23330b0.equals(c24005f)) {
            return;
        }
        int i14 = c24005f.f84474a;
        float f14 = c24005f.f84475b;
        AudioTrack audioTrack = this.f23362x;
        if (audioTrack != null) {
            if (this.f23330b0.f84474a != i14) {
                audioTrack.attachAuxEffect(i14);
            }
            if (i14 != 0) {
                this.f23362x.setAuxEffectSendLevel(f14);
            }
        }
        this.f23330b0 = c24005f;
    }

    /* renamed from: i0 */
    public final void m19672i0(C24026w c24026w) {
        C4256i c4256i = new C4256i(c24026w, -9223372036854775807L, -9223372036854775807L);
        if (m19663X()) {
            this.f23303C = c4256i;
        } else {
            this.f23304D = c4256i;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: j */
    public void mo19609j(AudioSink.InterfaceC4247b interfaceC4247b) {
        this.f23358t = interfaceC4247b;
    }

    /* renamed from: j0 */
    public final void m19673j0() {
        if (m19663X()) {
            try {
                this.f23362x.setPlaybackParams(new PlaybackParams().allowDefaults().setSpeed(this.f23305E.f84716a).setPitch(this.f23305E.f84717b).setAudioFallbackMode(2));
            } catch (IllegalArgumentException e14) {
                C4203p.m19343i("DefaultAudioSink", "Failed to set playback params", e14);
            }
            C24026w c24026w = new C24026w(this.f23362x.getPlaybackParams().getSpeed(), this.f23362x.getPlaybackParams().getPitch());
            this.f23305E = c24026w;
            this.f23343i.m19914t(c24026w.f84716a);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: k */
    public void mo19610k(int i14) {
        C4176a.m19076g(C4197k0.f23020a >= 29);
        this.f23349l = i14;
    }

    /* renamed from: k0 */
    public final void m19674k0() {
        if (m19663X()) {
            if (C4197k0.f23020a >= 21) {
                m19650l0(this.f23362x, this.f23317Q);
            } else {
                m19651m0(this.f23362x, this.f23317Q);
            }
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: l */
    public void mo19611l() throws IllegalStateException {
        if (this.f23334d0) {
            this.f23334d0 = false;
            flush();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: m */
    public void mo19612m(C4165a c4165a, int i14, int[] iArr) throws AudioSink.ConfigurationException {
        int i15;
        boolean z14;
        int i16;
        int i17;
        boolean z15;
        int i18;
        int i19;
        C4167a c4167a;
        int i24;
        int i25;
        int iMo19684a;
        int[] iArr2;
        m19666b0();
        if ("audio/raw".equals(c4165a.f22776l)) {
            C4176a.m19070a(C4197k0.m19201I0(c4165a.f22756A));
            int iM19270l0 = C4197k0.m19270l0(c4165a.f22756A, c4165a.f22789y);
            AbstractC55507l0.a aVar = new AbstractC55507l0.a();
            if (m19677p0(c4165a.f22756A)) {
                aVar.m172909j(this.f23339g);
            } else {
                aVar.m172909j(this.f23337f);
                aVar.m172908i(this.f23329b.mo19709a());
            }
            C4167a c4167a2 = new C4167a(aVar.m172910k());
            if (c4167a2.equals(this.f23361w)) {
                c4167a2 = this.f23361w;
            }
            this.f23335e.m19847o(c4165a.f22757B, c4165a.f22758C);
            if (C4197k0.f23020a < 21 && c4165a.f22789y == 8 && iArr == null) {
                iArr2 = new int[6];
                for (int i26 = 0; i26 < 6; i26++) {
                    iArr2[i26] = i26;
                }
            } else {
                iArr2 = iArr;
            }
            this.f23333d.m19918m(iArr2);
            try {
                AudioProcessor.C4166a c4166aM18945a = c4167a2.m18945a(new AudioProcessor.C4166a(c4165a));
                int i27 = c4166aM18945a.f22829c;
                i15 = c4166aM18945a.f22827a;
                int iM19208M = C4197k0.m19208M(c4166aM18945a.f22828b);
                int iM19270l02 = C4197k0.m19270l0(i27, c4166aM18945a.f22828b);
                z14 = this.f23347k;
                i16 = 0;
                i18 = i27;
                i19 = iM19208M;
                c4167a = c4167a2;
                i24 = iM19270l02;
                i17 = iM19270l0;
                z15 = false;
            } catch (AudioProcessor.UnhandledAudioFormatException e14) {
                throw new AudioSink.ConfigurationException(e14, c4165a);
            }
        } else {
            C4167a c4167a3 = new C4167a(AbstractC55507l0.m172888A());
            i15 = c4165a.f22790z;
            C4277i c4277iMo19615p = this.f23349l != 0 ? mo19615p(c4165a) : C4277i.f23425d;
            if (this.f23349l == 0 || !c4277iMo19615p.f23426a) {
                Pair<Integer, Integer> pairM19740i = this.f23363y.m19740i(c4165a, this.f23302B);
                if (pairM19740i == null) {
                    throw new AudioSink.ConfigurationException("Unable to configure passthrough for: " + c4165a, c4165a);
                }
                int iIntValue = ((Integer) pairM19740i.first).intValue();
                int iIntValue2 = ((Integer) pairM19740i.second).intValue();
                z14 = this.f23347k;
                i16 = 2;
                i17 = -1;
                z15 = false;
                i18 = iIntValue;
                i19 = iIntValue2;
            } else {
                int iM70754f = C24025v.m70754f((String) C4176a.m19074e(c4165a.f22776l), c4165a.f22773i);
                int iM19208M2 = C4197k0.m19208M(c4165a.f22789y);
                z15 = c4277iMo19615p.f23427b;
                i17 = -1;
                i18 = iM70754f;
                i19 = iM19208M2;
                z14 = true;
                i16 = 1;
            }
            c4167a = c4167a3;
            i24 = i17;
        }
        if (i18 == 0) {
            throw new AudioSink.ConfigurationException("Invalid output encoding (mode=" + i16 + ") for: " + c4165a, c4165a);
        }
        if (i19 == 0) {
            throw new AudioSink.ConfigurationException("Invalid output channel config (mode=" + i16 + ") for: " + c4165a, c4165a);
        }
        int i28 = c4165a.f22772h;
        if ("audio/vnd.dts.hd;profile=lbr".equals(c4165a.f22776l) && i28 == -1) {
            i28 = 768000;
        }
        int i29 = i28;
        if (i14 != 0) {
            i25 = i15;
            iMo19684a = i14;
        } else {
            i25 = i15;
            iMo19684a = this.f23354p.mo19684a(m19645Q(i15, i19, i18), i18, i16, i24 != -1 ? i24 : 1, i25, i29, z14 ? 8.0d : 1.0d);
        }
        this.f23340g0 = false;
        C4254g c4254g = new C4254g(c4165a, i17, i16, i24, i25, i19, i18, iMo19684a, c4167a, z14, z15, this.f23334d0);
        if (m19663X()) {
            this.f23359u = c4254g;
        } else {
            this.f23360v = c4254g;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: n */
    public void mo19613n() throws IllegalStateException {
        C4176a.m19076g(C4197k0.f23020a >= 21);
        C4176a.m19076g(this.f23326Z);
        if (this.f23334d0) {
            return;
        }
        this.f23334d0 = true;
        flush();
    }

    /* renamed from: n0 */
    public final void m19675n0() {
        C4167a c4167a = this.f23360v.f23383i;
        this.f23361w = c4167a;
        c4167a.m18946b();
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: o */
    public int mo19614o(C4165a c4165a) {
        m19666b0();
        if (!"audio/raw".equals(c4165a.f22776l)) {
            return this.f23363y.m19741k(c4165a, this.f23302B) ? 2 : 0;
        }
        if (C4197k0.m19201I0(c4165a.f22756A)) {
            int i14 = c4165a.f22756A;
            return (i14 == 2 || (this.f23331c && i14 == 4)) ? 2 : 1;
        }
        C4203p.m19342h("DefaultAudioSink", "Invalid PCM encoding: " + c4165a.f22756A);
        return 0;
    }

    /* renamed from: o0 */
    public final boolean m19676o0() {
        if (this.f23334d0) {
            return false;
        }
        C4254g c4254g = this.f23360v;
        return c4254g.f23377c == 0 && !m19677p0(c4254g.f23375a.f22756A);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: p */
    public C4277i mo19615p(C4165a c4165a) {
        return this.f23340g0 ? C4277i.f23425d : this.f23355q.mo19683a(c4165a, this.f23302B);
    }

    /* renamed from: p0 */
    public final boolean m19677p0(int i14) {
        return this.f23331c && C4197k0.m19199H0(i14);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: q */
    public boolean mo19616q() {
        return m19663X() && this.f23343i.m19903h(m19660T());
    }

    /* renamed from: q0 */
    public final boolean m19678q0() {
        C4254g c4254g = this.f23360v;
        return c4254g != null && c4254g.f23384j && C4197k0.f23020a >= 23;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: r */
    public void mo19617r(int i14) throws IllegalStateException {
        if (this.f23328a0 != i14) {
            this.f23328a0 = i14;
            this.f23326Z = i14 != 0;
            flush();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00c6  */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m19679r0(java.nio.ByteBuffer r13, long r14) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.audio.DefaultAudioSink.m19679r0(java.nio.ByteBuffer, long):void");
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void release() {
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.f23364z;
        if (audioCapabilitiesReceiver != null) {
            audioCapabilitiesReceiver.m19593j();
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void reset() throws IllegalStateException {
        flush();
        AbstractC55477b2<AudioProcessor> it = this.f23337f.iterator();
        while (it.hasNext()) {
            it.next().reset();
        }
        AbstractC55477b2<AudioProcessor> it4 = this.f23339g.iterator();
        while (it4.hasNext()) {
            it4.next().reset();
        }
        C4167a c4167a = this.f23361w;
        if (c4167a != null) {
            c4167a.m18954j();
        }
        this.f23325Y = false;
        this.f23340g0 = false;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: s */
    public boolean mo19618s(ByteBuffer byteBuffer, long j14, int i14) throws Exception {
        ByteBuffer byteBuffer2 = this.f23318R;
        C4176a.m19070a(byteBuffer2 == null || byteBuffer == byteBuffer2);
        if (this.f23359u != null) {
            if (!m19658P()) {
                return false;
            }
            if (this.f23359u.m19700c(this.f23360v)) {
                this.f23360v = this.f23359u;
                this.f23359u = null;
                AudioTrack audioTrack = this.f23362x;
                if (audioTrack != null && m19648Y(audioTrack) && this.f23360v.f23385k) {
                    if (this.f23362x.getPlayState() == 3) {
                        this.f23362x.setOffloadEndOfStream();
                        this.f23343i.m19896a();
                    }
                    AudioTrack audioTrack2 = this.f23362x;
                    C4165a c4165a = this.f23360v.f23375a;
                    audioTrack2.setOffloadDelayPadding(c4165a.f22757B, c4165a.f22758C);
                    this.f23342h0 = true;
                }
            } else {
                m19668d0();
                if (mo19616q()) {
                    return false;
                }
                flush();
            }
            m19653K(j14);
        }
        if (!m19663X()) {
            try {
                if (!m19662V()) {
                    return false;
                }
            } catch (AudioSink.InitializationException e14) {
                if (e14.f23284e) {
                    throw e14;
                }
                this.f23352n.m19718b(e14);
                return false;
            }
        }
        this.f23352n.m19717a();
        if (this.f23315O) {
            this.f23316P = Math.max(0L, j14);
            this.f23314N = false;
            this.f23315O = false;
            if (m19678q0()) {
                m19673j0();
            }
            m19653K(j14);
            if (this.f23325Y) {
                mo19605f();
            }
        }
        if (!this.f23343i.m19906k(m19660T())) {
            return false;
        }
        if (this.f23318R == null) {
            C4176a.m19070a(byteBuffer.order() == ByteOrder.LITTLE_ENDIAN);
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            C4254g c4254g = this.f23360v;
            if (c4254g.f23377c != 0 && this.f23313M == 0) {
                int iM19646R = m19646R(c4254g.f23381g, byteBuffer);
                this.f23313M = iM19646R;
                if (iM19646R == 0) {
                    return true;
                }
            }
            if (this.f23303C != null) {
                if (!m19658P()) {
                    return false;
                }
                m19653K(j14);
                this.f23303C = null;
            }
            long jM19707l = this.f23316P + this.f23360v.m19707l(m19659S() - this.f23335e.m19845m());
            if (!this.f23314N && Math.abs(jM19707l - j14) > 200000) {
                AudioSink.InterfaceC4247b interfaceC4247b = this.f23358t;
                if (interfaceC4247b != null) {
                    interfaceC4247b.mo19628c(new AudioSink.UnexpectedDiscontinuityException(j14, jM19707l));
                }
                this.f23314N = true;
            }
            if (this.f23314N) {
                if (!m19658P()) {
                    return false;
                }
                long j15 = j14 - jM19707l;
                this.f23316P += j15;
                this.f23314N = false;
                m19653K(j14);
                AudioSink.InterfaceC4247b interfaceC4247b2 = this.f23358t;
                if (interfaceC4247b2 != null && j15 != 0) {
                    interfaceC4247b2.mo19634i();
                }
            }
            if (this.f23360v.f23377c == 0) {
                this.f23309I += byteBuffer.remaining();
            } else {
                this.f23310J += this.f23313M * i14;
            }
            this.f23318R = byteBuffer;
            this.f23319S = i14;
        }
        m19669e0(j14);
        if (!this.f23318R.hasRemaining()) {
            this.f23318R = null;
            this.f23319S = 0;
            return true;
        }
        if (!this.f23343i.m19905j(m19660T())) {
            return false;
        }
        C4203p.m19342h("DefaultAudioSink", "Resetting stalled audio track");
        flush();
        return true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    public void setPreferredDevice(AudioDeviceInfo audioDeviceInfo) {
        this.f23332c0 = audioDeviceInfo == null ? null : new C4275h(audioDeviceInfo);
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.f23364z;
        if (audioCapabilitiesReceiver != null) {
            audioCapabilitiesReceiver.m19592i(audioDeviceInfo);
        }
        AudioTrack audioTrack = this.f23362x;
        if (audioTrack != null) {
            C4249b.m19681a(audioTrack, this.f23332c0);
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: t */
    public void mo19619t(C24001d c24001d) throws IllegalStateException {
        if (this.f23302B.equals(c24001d)) {
            return;
        }
        this.f23302B = c24001d;
        if (this.f23334d0) {
            return;
        }
        AudioCapabilitiesReceiver audioCapabilitiesReceiver = this.f23364z;
        if (audioCapabilitiesReceiver != null) {
            audioCapabilitiesReceiver.m19591h(c24001d);
        }
        flush();
    }

    /* renamed from: t0 */
    public final int m19680t0(AudioTrack audioTrack, ByteBuffer byteBuffer, int i14, long j14) {
        if (C4197k0.f23020a >= 26) {
            return audioTrack.write(byteBuffer, i14, 1, j14 * 1000);
        }
        if (this.f23307G == null) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            this.f23307G = byteBufferAllocate;
            byteBufferAllocate.order(ByteOrder.BIG_ENDIAN);
            this.f23307G.putInt(1431633921);
        }
        if (this.f23308H == 0) {
            this.f23307G.putInt(4, i14);
            this.f23307G.putLong(8, j14 * 1000);
            this.f23307G.position(0);
            this.f23308H = i14;
        }
        int iRemaining = this.f23307G.remaining();
        if (iRemaining > 0) {
            int iWrite = audioTrack.write(this.f23307G, iRemaining, 1);
            if (iWrite < 0) {
                this.f23308H = 0;
                return iWrite;
            }
            if (iWrite < iRemaining) {
                return 0;
            }
        }
        int iM19652s0 = m19652s0(audioTrack, byteBuffer, i14);
        if (iM19652s0 < 0) {
            this.f23308H = 0;
            return iM19652s0;
        }
        this.f23308H -= iM19652s0;
        return iM19652s0;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: u */
    public void mo19620u() throws IllegalStateException, AudioSink.WriteException {
        if (!this.f23323W && m19663X() && m19658P()) {
            m19668d0();
            this.f23323W = true;
        }
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: v */
    public void mo19621v(int i14, int i15) {
        C4254g c4254g;
        AudioTrack audioTrack = this.f23362x;
        if (audioTrack == null || !m19648Y(audioTrack) || (c4254g = this.f23360v) == null || !c4254g.f23385k) {
            return;
        }
        this.f23362x.setOffloadDelayPadding(i14, i15);
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: w */
    public long mo19622w(boolean z14) {
        if (!m19663X() || this.f23315O) {
            return Long.MIN_VALUE;
        }
        return m19655M(m19654L(Math.min(this.f23343i.m19899d(z14), this.f23360v.m19706i(m19660T()))));
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: y */
    public void mo19624y() {
        this.f23314N = true;
    }

    @Override // androidx.media3.exoplayer.audio.AudioSink
    /* renamed from: z */
    public void mo19625z(C46288v3 c46288v3) {
        this.f23357s = c46288v3;
    }

    public DefaultAudioSink(C4253f c4253f) {
        Context context = c4253f.f23366a;
        this.f23327a = context;
        C24001d c24001d = C24001d.f84350g;
        this.f23302B = c24001d;
        this.f23363y = context != null ? C4269e.m19735e(context, c24001d, null) : c4253f.f23367b;
        this.f23329b = c4253f.f23368c;
        int i14 = C4197k0.f23020a;
        this.f23331c = i14 >= 21 && c4253f.f23369d;
        this.f23347k = i14 >= 23 && c4253f.f23370e;
        this.f23349l = 0;
        this.f23354p = c4253f.f23372g;
        this.f23355q = (InterfaceC4251d) C4176a.m19074e(c4253f.f23373h);
        C4188g c4188g = new C4188g(InterfaceC4182d.f22979a);
        this.f23341h = c4188g;
        c4188g.m19152e();
        this.f23343i = new C4299x(new C4259l());
        C4300y c4300y = new C4300y();
        this.f23333d = c4300y;
        C4290o0 c4290o0 = new C4290o0();
        this.f23335e = c4290o0;
        this.f23337f = AbstractC55507l0.m172891D(new C4170d(), c4300y, c4290o0);
        this.f23339g = AbstractC55507l0.m172889B(new C4288n0());
        this.f23317Q = 1.0f;
        this.f23328a0 = 0;
        this.f23330b0 = new C24005f(0, 0.0f);
        C24026w c24026w = C24026w.f84712d;
        this.f23304D = new C4256i(c24026w, 0L, 0L);
        this.f23305E = c24026w;
        this.f23306F = false;
        this.f23345j = new ArrayDeque<>();
        this.f23352n = new C4258k<>(100L);
        this.f23353o = new C4258k<>(100L);
        this.f23356r = c4253f.f23374i;
    }
}
