package androidx.media3.exoplayer;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.C4165a;
import androidx.media3.common.C4171b;
import androidx.media3.common.Metadata;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4177a0;
import androidx.media3.common.util.C4188g;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4202o;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.InterfaceC4182d;
import androidx.media3.common.util.InterfaceC4198l;
import androidx.media3.exoplayer.AudioBecomingNoisyManager;
import androidx.media3.exoplayer.C4306c;
import androidx.media3.exoplayer.C4339e2;
import androidx.media3.exoplayer.C4346g1;
import androidx.media3.exoplayer.C4347g2;
import androidx.media3.exoplayer.InterfaceC4371k;
import androidx.media3.exoplayer.StreamVolumeManager;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.InterfaceC4297v;
import androidx.media3.exoplayer.source.C4432j;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import androidx.media3.exoplayer.video.InterfaceC4475e;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import com.expedia.bookings.growth.p077vm.ScreenshotDetectorImpl;
import com.expedia.bookings.utils.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import nm3.AbstractC55507l0;
import p008a6.InterfaceC0276a;
import p200e5.AbstractC23998b0;
import p200e5.AbstractC24007g;
import p200e5.C24001d;
import p200e5.C24004e0;
import p200e5.C24006f0;
import p200e5.C24012i0;
import p200e5.C24017n;
import p200e5.C24021r;
import p200e5.C24023t;
import p200e5.C24024u;
import p200e5.C24026w;
import p200e5.InterfaceC24027x;
import p261g5.C28880a;
import p261g5.C28881b;
import p425m5.C46278t3;
import p425m5.C46288v3;
import p425m5.InterfaceC46179a;
import p425m5.InterfaceC46184b;
import p596s5.InterfaceC67915b;
import p632u5.C74788i0;
import p632u5.InterfaceC74778d0;
import p693w5.InterfaceC78879h;
import p728x5.AbstractC81580d0;
import p728x5.C81582e0;
import p728x5.InterfaceC81602y;
import p765y5.InterfaceC84843d;
import p800z5.InterfaceC86849h;
import p800z5.InterfaceC86850i;

/* compiled from: ExoPlayerImpl.java */
/* renamed from: androidx.media3.exoplayer.s0 */
/* loaded from: classes.dex */
public final class C4417s0 extends AbstractC24007g implements InterfaceC4371k {

    /* renamed from: A */
    public final C4306c f24384A;

    /* renamed from: B */
    public final StreamVolumeManager f24385B;

    /* renamed from: C */
    public final C4409p2 f24386C;

    /* renamed from: D */
    public final C4413q2 f24387D;

    /* renamed from: E */
    public final long f24388E;

    /* renamed from: F */
    public AudioManager f24389F;

    /* renamed from: G */
    public final boolean f24390G;

    /* renamed from: H */
    public int f24391H;

    /* renamed from: I */
    public boolean f24392I;

    /* renamed from: J */
    public int f24393J;

    /* renamed from: K */
    public int f24394K;

    /* renamed from: L */
    public boolean f24395L;

    /* renamed from: M */
    public int f24396M;

    /* renamed from: N */
    public C4382m2 f24397N;

    /* renamed from: O */
    public InterfaceC74778d0 f24398O;

    /* renamed from: P */
    public boolean f24399P;

    /* renamed from: Q */
    public InterfaceC24027x.b f24400Q;

    /* renamed from: R */
    public C4171b f24401R;

    /* renamed from: S */
    public C4171b f24402S;

    /* renamed from: T */
    public C4165a f24403T;

    /* renamed from: U */
    public C4165a f24404U;

    /* renamed from: V */
    public AudioTrack f24405V;

    /* renamed from: W */
    public Object f24406W;

    /* renamed from: X */
    public Surface f24407X;

    /* renamed from: Y */
    public SurfaceHolder f24408Y;

    /* renamed from: Z */
    public SphericalGLSurfaceView f24409Z;

    /* renamed from: a0 */
    public boolean f24410a0;

    /* renamed from: b */
    public final C81582e0 f24411b;

    /* renamed from: b0 */
    public TextureView f24412b0;

    /* renamed from: c */
    public final InterfaceC24027x.b f24413c;

    /* renamed from: c0 */
    public int f24414c0;

    /* renamed from: d */
    public final C4188g f24415d;

    /* renamed from: d0 */
    public int f24416d0;

    /* renamed from: e */
    public final Context f24417e;

    /* renamed from: e0 */
    public C4177a0 f24418e0;

    /* renamed from: f */
    public final InterfaceC24027x f24419f;

    /* renamed from: f0 */
    public C4336e f24420f0;

    /* renamed from: g */
    public final InterfaceC4366i2[] f24421g;

    /* renamed from: g0 */
    public C4336e f24422g0;

    /* renamed from: h */
    public final AbstractC81580d0 f24423h;

    /* renamed from: h0 */
    public int f24424h0;

    /* renamed from: i */
    public final InterfaceC4198l f24425i;

    /* renamed from: i0 */
    public C24001d f24426i0;

    /* renamed from: j */
    public final C4346g1.f f24427j;

    /* renamed from: j0 */
    public float f24428j0;

    /* renamed from: k */
    public final C4346g1 f24429k;

    /* renamed from: k0 */
    public boolean f24430k0;

    /* renamed from: l */
    public final C4202o<InterfaceC24027x.d> f24431l;

    /* renamed from: l0 */
    public C28881b f24432l0;

    /* renamed from: m */
    public final CopyOnWriteArraySet<InterfaceC4371k.a> f24433m;

    /* renamed from: m0 */
    public boolean f24434m0;

    /* renamed from: n */
    public final AbstractC23998b0.b f24435n;

    /* renamed from: n0 */
    public boolean f24436n0;

    /* renamed from: o */
    public final List<f> f24437o;

    /* renamed from: o0 */
    public PriorityTaskManager f24438o0;

    /* renamed from: p */
    public final boolean f24439p;

    /* renamed from: p0 */
    public boolean f24440p0;

    /* renamed from: q */
    public final InterfaceC4434l.a f24441q;

    /* renamed from: q0 */
    public boolean f24442q0;

    /* renamed from: r */
    public final InterfaceC46179a f24443r;

    /* renamed from: r0 */
    public C24017n f24444r0;

    /* renamed from: s */
    public final Looper f24445s;

    /* renamed from: s0 */
    public C24012i0 f24446s0;

    /* renamed from: t */
    public final InterfaceC84843d f24447t;

    /* renamed from: t0 */
    public C4171b f24448t0;

    /* renamed from: u */
    public final long f24449u;

    /* renamed from: u0 */
    public C4343f2 f24450u0;

    /* renamed from: v */
    public final long f24451v;

    /* renamed from: v0 */
    public int f24452v0;

    /* renamed from: w */
    public final InterfaceC4182d f24453w;

    /* renamed from: w0 */
    public int f24454w0;

    /* renamed from: x */
    public final d f24455x;

    /* renamed from: x0 */
    public long f24456x0;

    /* renamed from: y */
    public final e f24457y;

    /* renamed from: z */
    public final AudioBecomingNoisyManager f24458z;

    /* compiled from: ExoPlayerImpl.java */
    /* renamed from: androidx.media3.exoplayer.s0$b */
    public static final class b {
        /* renamed from: a */
        public static boolean m21012a(Context context, AudioDeviceInfo[] audioDeviceInfoArr) {
            if (!C4197k0.m19211N0(context)) {
                return true;
            }
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                    return true;
                }
                int i14 = C4197k0.f23020a;
                if (i14 >= 26 && audioDeviceInfo.getType() == 22) {
                    return true;
                }
                if (i14 >= 28 && audioDeviceInfo.getType() == 23) {
                    return true;
                }
                if (i14 >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                    return true;
                }
                if (i14 >= 33 && audioDeviceInfo.getType() == 30) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: b */
        public static void m21013b(AudioManager audioManager, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            audioManager.registerAudioDeviceCallback(audioDeviceCallback, handler);
        }
    }

    /* compiled from: ExoPlayerImpl.java */
    /* renamed from: androidx.media3.exoplayer.s0$c */
    public static final class c {
        /* renamed from: a */
        public static C46288v3 m21014a(Context context, C4417s0 c4417s0, boolean z14) {
            C46278t3 c46278t3M145893y0 = C46278t3.m145893y0(context);
            if (c46278t3M145893y0 == null) {
                C4203p.m19342h("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return new C46288v3(LogSessionId.LOG_SESSION_ID_NONE);
            }
            if (z14) {
                c4417s0.mo20578e0(c46278t3M145893y0);
            }
            return new C46288v3(c46278t3M145893y0.m145894F0());
        }
    }

    /* compiled from: ExoPlayerImpl.java */
    /* renamed from: androidx.media3.exoplayer.s0$d */
    public final class d implements InterfaceC4475e, InterfaceC4297v, InterfaceC78879h, InterfaceC67915b, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.InterfaceC4478b, C4306c.b, AudioBecomingNoisyManager.InterfaceC4233a, StreamVolumeManager.InterfaceC4236b, InterfaceC4371k.a {
        public d() {
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.InterfaceC4478b
        /* renamed from: A */
        public void mo21023A(Surface surface) {
            C4417s0.this.m20991m2(null);
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.InterfaceC4478b
        /* renamed from: B */
        public void mo21024B(Surface surface) {
            C4417s0.this.m20991m2(surface);
        }

        @Override // androidx.media3.exoplayer.StreamVolumeManager.InterfaceC4236b
        /* renamed from: C */
        public void mo19561C(final int i14, final boolean z14) {
            C4417s0.this.f24431l.m19329k(30, new C4202o.a() { // from class: androidx.media3.exoplayer.z0
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onDeviceVolumeChanged(i14, z14);
                }
            });
        }

        @Override // androidx.media3.exoplayer.C4306c.b
        /* renamed from: D */
        public void mo19940D(float f14) {
            C4417s0.this.m20978h2();
        }

        @Override // androidx.media3.exoplayer.C4306c.b
        /* renamed from: E */
        public void mo19941E(int i14) {
            boolean zMo21007v = C4417s0.this.mo21007v();
            C4417s0.this.m20999q2(zMo21007v, i14, C4417s0.m20889R1(zMo21007v, i14));
        }

        @Override // androidx.media3.exoplayer.audio.InterfaceC4297v
        /* renamed from: a */
        public void mo19848a(AudioSink.C4246a c4246a) {
            C4417s0.this.f24443r.mo145633a(c4246a);
        }

        @Override // androidx.media3.exoplayer.audio.InterfaceC4297v
        /* renamed from: b */
        public void mo19849b(AudioSink.C4246a c4246a) {
            C4417s0.this.f24443r.mo145634b(c4246a);
        }

        @Override // androidx.media3.exoplayer.audio.InterfaceC4297v
        /* renamed from: c */
        public void mo19850c(Exception exc) {
            C4417s0.this.f24443r.mo145635c(exc);
        }

        @Override // androidx.media3.exoplayer.video.InterfaceC4475e
        /* renamed from: d */
        public void mo21025d(String str) {
            C4417s0.this.f24443r.mo145636d(str);
        }

        @Override // androidx.media3.exoplayer.audio.InterfaceC4297v
        /* renamed from: e */
        public void mo19851e(String str) {
            C4417s0.this.f24443r.mo145637e(str);
        }

        @Override // androidx.media3.exoplayer.audio.InterfaceC4297v
        /* renamed from: f */
        public void mo19852f(String str, long j14, long j15) {
            C4417s0.this.f24443r.mo145638f(str, j14, j15);
        }

        @Override // androidx.media3.exoplayer.audio.InterfaceC4297v
        /* renamed from: g */
        public void mo19853g(C4336e c4336e) {
            C4417s0.this.f24422g0 = c4336e;
            C4417s0.this.f24443r.mo145639g(c4336e);
        }

        @Override // androidx.media3.exoplayer.video.InterfaceC4475e
        /* renamed from: h */
        public void mo21026h(C4336e c4336e) {
            C4417s0.this.f24420f0 = c4336e;
            C4417s0.this.f24443r.mo145640h(c4336e);
        }

        @Override // androidx.media3.exoplayer.AudioBecomingNoisyManager.InterfaceC4233a
        /* renamed from: i */
        public void mo19544i() {
            C4417s0.this.m20999q2(false, -1, 3);
        }

        @Override // androidx.media3.exoplayer.InterfaceC4371k.a
        /* renamed from: k */
        public void mo20581k(boolean z14) {
            C4417s0.this.m21006u2();
        }

        @Override // androidx.media3.exoplayer.audio.InterfaceC4297v
        /* renamed from: l */
        public void mo19854l(C4165a c4165a, C4340f c4340f) {
            C4417s0.this.f24404U = c4165a;
            C4417s0.this.f24443r.mo145641l(c4165a, c4340f);
        }

        @Override // androidx.media3.exoplayer.audio.InterfaceC4297v
        /* renamed from: m */
        public void mo19855m(C4336e c4336e) {
            C4417s0.this.f24443r.mo145642m(c4336e);
            C4417s0.this.f24404U = null;
            C4417s0.this.f24422g0 = null;
        }

        @Override // androidx.media3.exoplayer.video.InterfaceC4475e
        /* renamed from: n */
        public void mo21027n(int i14, long j14) {
            C4417s0.this.f24443r.mo145643n(i14, j14);
        }

        @Override // androidx.media3.exoplayer.audio.InterfaceC4297v
        /* renamed from: o */
        public void mo19856o(Exception exc) {
            C4417s0.this.f24443r.mo145644o(exc);
        }

        @Override // p693w5.InterfaceC78879h
        public void onCues(final List<C28880a> list) {
            C4417s0.this.f24431l.m19329k(27, new C4202o.a() { // from class: androidx.media3.exoplayer.x0
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onCues((List<C28880a>) list);
                }
            });
        }

        @Override // p596s5.InterfaceC67915b
        public void onMetadata(final Metadata metadata) {
            C4417s0 c4417s0 = C4417s0.this;
            c4417s0.f24448t0 = c4417s0.f24448t0.m18966a().m19003K(metadata).m19000H();
            C4171b c4171bM20932E1 = C4417s0.this.m20932E1();
            if (!c4171bM20932E1.equals(C4417s0.this.f24401R)) {
                C4417s0.this.f24401R = c4171bM20932E1;
                C4417s0.this.f24431l.m19326h(14, new C4202o.a() { // from class: androidx.media3.exoplayer.v0
                    @Override // androidx.media3.common.util.C4202o.a
                    public final void invoke(Object obj) {
                        ((InterfaceC24027x.d) obj).onMediaMetadataChanged(C4417s0.this.f24401R);
                    }
                });
            }
            C4417s0.this.f24431l.m19326h(28, new C4202o.a() { // from class: androidx.media3.exoplayer.w0
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onMetadata(metadata);
                }
            });
            C4417s0.this.f24431l.m19324f();
        }

        @Override // androidx.media3.exoplayer.audio.InterfaceC4297v
        public void onSkipSilenceEnabledChanged(final boolean z14) {
            if (C4417s0.this.f24430k0 == z14) {
                return;
            }
            C4417s0.this.f24430k0 = z14;
            C4417s0.this.f24431l.m19329k(23, new C4202o.a() { // from class: androidx.media3.exoplayer.a1
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onSkipSilenceEnabledChanged(z14);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i14, int i15) {
            C4417s0.this.m20988l2(surfaceTexture);
            C4417s0.this.m20965b2(i14, i15);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            C4417s0.this.m20991m2(null);
            C4417s0.this.m20965b2(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i14, int i15) {
            C4417s0.this.m20965b2(i14, i15);
        }

        @Override // androidx.media3.exoplayer.video.InterfaceC4475e
        public void onVideoSizeChanged(final C24012i0 c24012i0) {
            C4417s0.this.f24446s0 = c24012i0;
            C4417s0.this.f24431l.m19329k(25, new C4202o.a() { // from class: androidx.media3.exoplayer.b1
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onVideoSizeChanged(c24012i0);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.InterfaceC4475e
        /* renamed from: p */
        public void mo21028p(long j14, int i14) {
            C4417s0.this.f24443r.mo145645p(j14, i14);
        }

        @Override // androidx.media3.exoplayer.video.InterfaceC4475e
        /* renamed from: q */
        public void mo21029q(String str, long j14, long j15) {
            C4417s0.this.f24443r.mo145646q(str, j14, j15);
        }

        @Override // androidx.media3.exoplayer.audio.InterfaceC4297v
        /* renamed from: r */
        public void mo19857r(long j14) {
            C4417s0.this.f24443r.mo145647r(j14);
        }

        @Override // androidx.media3.exoplayer.video.InterfaceC4475e
        /* renamed from: s */
        public void mo21030s(Exception exc) {
            C4417s0.this.f24443r.mo145648s(exc);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i14, int i15, int i16) {
            C4417s0.this.m20965b2(i15, i16);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (C4417s0.this.f24410a0) {
                C4417s0.this.m20991m2(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (C4417s0.this.f24410a0) {
                C4417s0.this.m20991m2(null);
            }
            C4417s0.this.m20965b2(0, 0);
        }

        @Override // androidx.media3.exoplayer.video.InterfaceC4475e
        /* renamed from: t */
        public void mo21031t(Object obj, long j14) {
            C4417s0.this.f24443r.mo145649t(obj, j14);
            if (C4417s0.this.f24406W == obj) {
                C4417s0.this.f24431l.m19329k(26, new C4202o.a() { // from class: androidx.media3.exoplayer.c1
                    @Override // androidx.media3.common.util.C4202o.a
                    public final void invoke(Object obj2) {
                        ((InterfaceC24027x.d) obj2).onRenderedFirstFrame();
                    }
                });
            }
        }

        @Override // androidx.media3.exoplayer.video.InterfaceC4475e
        /* renamed from: u */
        public void mo21032u(C4165a c4165a, C4340f c4340f) {
            C4417s0.this.f24403T = c4165a;
            C4417s0.this.f24443r.mo145650u(c4165a, c4340f);
        }

        @Override // androidx.media3.exoplayer.video.InterfaceC4475e
        /* renamed from: v */
        public void mo21033v(C4336e c4336e) {
            C4417s0.this.f24443r.mo145651v(c4336e);
            C4417s0.this.f24403T = null;
            C4417s0.this.f24420f0 = null;
        }

        @Override // androidx.media3.exoplayer.audio.InterfaceC4297v
        /* renamed from: w */
        public void mo19858w(int i14, long j14, long j15) {
            C4417s0.this.f24443r.mo145652w(i14, j14, j15);
        }

        @Override // androidx.media3.exoplayer.StreamVolumeManager.InterfaceC4236b
        /* renamed from: z */
        public void mo19562z(int i14) {
            final C24017n c24017nM20879I1 = C4417s0.m20879I1(C4417s0.this.f24385B);
            if (c24017nM20879I1.equals(C4417s0.this.f24444r0)) {
                return;
            }
            C4417s0.this.f24444r0 = c24017nM20879I1;
            C4417s0.this.f24431l.m19329k(29, new C4202o.a() { // from class: androidx.media3.exoplayer.y0
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onDeviceInfoChanged(c24017nM20879I1);
                }
            });
        }

        @Override // p693w5.InterfaceC78879h
        public void onCues(final C28881b c28881b) {
            C4417s0.this.f24432l0 = c28881b;
            C4417s0.this.f24431l.m19329k(27, new C4202o.a() { // from class: androidx.media3.exoplayer.u0
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onCues(c28881b);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }

    /* compiled from: ExoPlayerImpl.java */
    /* renamed from: androidx.media3.exoplayer.s0$e */
    public static final class e implements InterfaceC86850i, InterfaceC0276a, C4347g2.b {

        /* renamed from: d */
        public InterfaceC86850i f24460d;

        /* renamed from: e */
        public InterfaceC0276a f24461e;

        /* renamed from: f */
        public InterfaceC86850i f24462f;

        /* renamed from: g */
        public InterfaceC0276a f24463g;

        public e() {
        }

        @Override // p008a6.InterfaceC0276a
        /* renamed from: a */
        public void mo782a(long j14, float[] fArr) {
            InterfaceC0276a interfaceC0276a = this.f24463g;
            if (interfaceC0276a != null) {
                interfaceC0276a.mo782a(j14, fArr);
            }
            InterfaceC0276a interfaceC0276a2 = this.f24461e;
            if (interfaceC0276a2 != null) {
                interfaceC0276a2.mo782a(j14, fArr);
            }
        }

        @Override // p008a6.InterfaceC0276a
        /* renamed from: d */
        public void mo783d() {
            InterfaceC0276a interfaceC0276a = this.f24463g;
            if (interfaceC0276a != null) {
                interfaceC0276a.mo783d();
            }
            InterfaceC0276a interfaceC0276a2 = this.f24461e;
            if (interfaceC0276a2 != null) {
                interfaceC0276a2.mo783d();
            }
        }

        @Override // p800z5.InterfaceC86850i
        /* renamed from: e */
        public void mo820e(long j14, long j15, C4165a c4165a, MediaFormat mediaFormat) {
            InterfaceC86850i interfaceC86850i = this.f24462f;
            if (interfaceC86850i != null) {
                interfaceC86850i.mo820e(j14, j15, c4165a, mediaFormat);
            }
            InterfaceC86850i interfaceC86850i2 = this.f24460d;
            if (interfaceC86850i2 != null) {
                interfaceC86850i2.mo820e(j14, j15, c4165a, mediaFormat);
            }
        }

        @Override // androidx.media3.exoplayer.C4347g2.b
        /* renamed from: n */
        public void mo790n(int i14, Object obj) {
            if (i14 == 7) {
                this.f24460d = (InterfaceC86850i) obj;
                return;
            }
            if (i14 == 8) {
                this.f24461e = (InterfaceC0276a) obj;
                return;
            }
            if (i14 != 10000) {
                return;
            }
            SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
            if (sphericalGLSurfaceView == null) {
                this.f24462f = null;
                this.f24463g = null;
            } else {
                this.f24462f = sphericalGLSurfaceView.getVideoFrameMetadataListener();
                this.f24463g = sphericalGLSurfaceView.getCameraMotionListener();
            }
        }
    }

    /* compiled from: ExoPlayerImpl.java */
    /* renamed from: androidx.media3.exoplayer.s0$f */
    public static final class f implements InterfaceC4412q1 {

        /* renamed from: a */
        public final Object f24464a;

        /* renamed from: b */
        public final InterfaceC4434l f24465b;

        /* renamed from: c */
        public AbstractC23998b0 f24466c;

        public f(Object obj, C4432j c4432j) {
            this.f24464a = obj;
            this.f24465b = c4432j;
            this.f24466c = c4432j.m21146V();
        }

        @Override // androidx.media3.exoplayer.InterfaceC4412q1
        /* renamed from: a */
        public Object mo20187a() {
            return this.f24464a;
        }

        @Override // androidx.media3.exoplayer.InterfaceC4412q1
        /* renamed from: b */
        public AbstractC23998b0 mo20188b() {
            return this.f24466c;
        }

        /* renamed from: c */
        public void m21034c(AbstractC23998b0 abstractC23998b0) {
            this.f24466c = abstractC23998b0;
        }
    }

    /* compiled from: ExoPlayerImpl.java */
    /* renamed from: androidx.media3.exoplayer.s0$g */
    public final class g extends AudioDeviceCallback {
        public g() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (C4417s0.this.m20955W1() && C4417s0.this.f24450u0.f23783m == 3) {
                C4417s0 c4417s0 = C4417s0.this;
                c4417s0.m21003s2(c4417s0.f24450u0.f23782l, 1, 0);
            }
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (C4417s0.this.m20955W1()) {
                return;
            }
            C4417s0 c4417s0 = C4417s0.this;
            c4417s0.m21003s2(c4417s0.f24450u0.f23782l, 1, 3);
        }
    }

    static {
        C24024u.m70747a("media3.exoplayer");
    }

    @SuppressLint({"HandlerLeak"})
    public C4417s0(InterfaceC4371k.b bVar, InterfaceC24027x interfaceC24027x) {
        C4188g c4188g = new C4188g();
        this.f24415d = c4188g;
        try {
            C4203p.m19340f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.3.0] [" + C4197k0.f23024e + "]");
            Context applicationContext = bVar.f24147a.getApplicationContext();
            this.f24417e = applicationContext;
            InterfaceC46179a interfaceC46179aApply = bVar.f24155i.apply(bVar.f24148b);
            this.f24443r = interfaceC46179aApply;
            this.f24438o0 = bVar.f24157k;
            this.f24426i0 = bVar.f24158l;
            this.f24414c0 = bVar.f24164r;
            this.f24416d0 = bVar.f24165s;
            this.f24430k0 = bVar.f24162p;
            this.f24388E = bVar.f24172z;
            d dVar = new d();
            this.f24455x = dVar;
            e eVar = new e();
            this.f24457y = eVar;
            Handler handler = new Handler(bVar.f24156j);
            InterfaceC4366i2[] interfaceC4366i2ArrMo20551a = bVar.f24150d.get().mo20551a(handler, dVar, dVar, dVar, dVar);
            this.f24421g = interfaceC4366i2ArrMo20551a;
            C4176a.m19076g(interfaceC4366i2ArrMo20551a.length > 0);
            AbstractC81580d0 abstractC81580d0 = bVar.f24152f.get();
            this.f24423h = abstractC81580d0;
            this.f24441q = bVar.f24151e.get();
            InterfaceC84843d interfaceC84843d = bVar.f24154h.get();
            this.f24447t = interfaceC84843d;
            this.f24439p = bVar.f24166t;
            this.f24397N = bVar.f24167u;
            this.f24449u = bVar.f24168v;
            this.f24451v = bVar.f24169w;
            this.f24399P = bVar.f24142A;
            Looper looper = bVar.f24156j;
            this.f24445s = looper;
            InterfaceC4182d interfaceC4182d = bVar.f24148b;
            this.f24453w = interfaceC4182d;
            InterfaceC24027x interfaceC24027x2 = interfaceC24027x == null ? this : interfaceC24027x;
            this.f24419f = interfaceC24027x2;
            boolean z14 = bVar.f24146E;
            this.f24390G = z14;
            this.f24431l = new C4202o<>(looper, interfaceC4182d, new C4202o.b() { // from class: androidx.media3.exoplayer.m0
                @Override // androidx.media3.common.util.C4202o.b
                /* renamed from: a */
                public final void mo19331a(Object obj, C24021r c24021r) {
                    ((InterfaceC24027x.d) obj).onEvents(this.f24185a.f24419f, new InterfaceC24027x.c(c24021r));
                }
            });
            this.f24433m = new CopyOnWriteArraySet<>();
            this.f24437o = new ArrayList();
            this.f24398O = new InterfaceC74778d0.a(0);
            C81582e0 c81582e0 = new C81582e0(new C4374k2[interfaceC4366i2ArrMo20551a.length], new InterfaceC81602y[interfaceC4366i2ArrMo20551a.length], C24006f0.f84476b, null);
            this.f24411b = c81582e0;
            this.f24435n = new AbstractC23998b0.b();
            InterfaceC24027x.b bVarM70777e = new InterfaceC24027x.b.a().m70775c(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32).m70776d(29, abstractC81580d0.mo258317h()).m70776d(23, bVar.f24163q).m70776d(25, bVar.f24163q).m70776d(33, bVar.f24163q).m70776d(26, bVar.f24163q).m70776d(34, bVar.f24163q).m70777e();
            this.f24413c = bVarM70777e;
            this.f24400Q = new InterfaceC24027x.b.a().m70774b(bVarM70777e).m70773a(4).m70773a(10).m70777e();
            this.f24425i = interfaceC4182d.mo19089b(looper, null);
            C4346g1.f fVar = new C4346g1.f() { // from class: androidx.media3.exoplayer.n0
                @Override // androidx.media3.exoplayer.C4346g1.f
                /* renamed from: a */
                public final void mo20355a(C4346g1.e eVar2) {
                    C4417s0 c4417s0 = this.f24327a;
                    c4417s0.f24425i.mo19103i(new Runnable() { // from class: androidx.media3.exoplayer.g0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f23816d.m20954V1(eVar2);
                        }
                    });
                }
            };
            this.f24427j = fVar;
            this.f24450u0 = C4343f2.m20192k(c81582e0);
            interfaceC46179aApply.mo145630N(interfaceC24027x2, looper);
            int i14 = C4197k0.f23020a;
            C4346g1 c4346g1 = new C4346g1(interfaceC4366i2ArrMo20551a, abstractC81580d0, c81582e0, bVar.f24153g.get(), interfaceC84843d, this.f24391H, this.f24392I, interfaceC46179aApply, this.f24397N, bVar.f24170x, bVar.f24171y, this.f24399P, looper, interfaceC4182d, fVar, i14 < 31 ? new C46288v3() : c.m21014a(applicationContext, this, bVar.f24143B), bVar.f24144C);
            this.f24429k = c4346g1;
            this.f24428j0 = 1.0f;
            this.f24391H = 0;
            C4171b c4171b = C4171b.f22859G;
            this.f24401R = c4171b;
            this.f24402S = c4171b;
            this.f24448t0 = c4171b;
            this.f24452v0 = -1;
            if (i14 < 21) {
                this.f24424h0 = m20957X1(0);
            } else {
                this.f24424h0 = C4197k0.m19202J(applicationContext);
            }
            this.f24432l0 = C28881b.f107148c;
            this.f24434m0 = true;
            mo20928C(interfaceC46179aApply);
            interfaceC84843d.mo267015i(new Handler(looper), interfaceC46179aApply);
            m20929C1(dVar);
            long j14 = bVar.f24149c;
            if (j14 > 0) {
                c4346g1.m20340y(j14);
            }
            AudioBecomingNoisyManager audioBecomingNoisyManager = new AudioBecomingNoisyManager(bVar.f24147a, handler, dVar);
            this.f24458z = audioBecomingNoisyManager;
            audioBecomingNoisyManager.m19543b(bVar.f24161o);
            C4306c c4306c = new C4306c(bVar.f24147a, handler, dVar);
            this.f24384A = c4306c;
            c4306c.m19934m(bVar.f24159m ? this.f24426i0 : null);
            if (z14 && i14 >= 23) {
                AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
                this.f24389F = audioManager;
                b.m21013b(audioManager, new g(), new Handler(looper));
            }
            if (bVar.f24163q) {
                StreamVolumeManager streamVolumeManager = new StreamVolumeManager(bVar.f24147a, handler, dVar);
                this.f24385B = streamVolumeManager;
                streamVolumeManager.m19558h(C4197k0.m19282p0(this.f24426i0.f84359c));
            } else {
                this.f24385B = null;
            }
            C4409p2 c4409p2 = new C4409p2(bVar.f24147a);
            this.f24386C = c4409p2;
            c4409p2.m20861a(bVar.f24160n != 0);
            C4413q2 c4413q2 = new C4413q2(bVar.f24147a);
            this.f24387D = c4413q2;
            c4413q2.m20864a(bVar.f24160n == 2);
            this.f24444r0 = m20879I1(this.f24385B);
            this.f24446s0 = C24012i0.f84496e;
            this.f24418e0 = C4177a0.f22967c;
            abstractC81580d0.mo258319l(this.f24426i0);
            m20975g2(1, 10, Integer.valueOf(this.f24424h0));
            m20975g2(2, 10, Integer.valueOf(this.f24424h0));
            m20975g2(1, 3, this.f24426i0);
            m20975g2(2, 4, Integer.valueOf(this.f24414c0));
            m20975g2(2, 5, Integer.valueOf(this.f24416d0));
            m20975g2(1, 9, Boolean.valueOf(this.f24430k0));
            m20975g2(2, 7, eVar);
            m20975g2(6, 8, eVar);
            c4188g.m19152e();
        } catch (Throwable th4) {
            this.f24415d.m19152e();
            throw th4;
        }
    }

    /* renamed from: E0 */
    public static /* synthetic */ void m20874E0(int i14, InterfaceC24027x.e eVar, InterfaceC24027x.e eVar2, InterfaceC24027x.d dVar) {
        dVar.onPositionDiscontinuity(i14);
        dVar.onPositionDiscontinuity(eVar, eVar2, i14);
    }

    /* renamed from: I1 */
    public static C24017n m20879I1(StreamVolumeManager streamVolumeManager) {
        return new C24017n.b(0).m70672g(streamVolumeManager != null ? streamVolumeManager.m19556d() : 0).m70671f(streamVolumeManager != null ? streamVolumeManager.m19555c() : 0).m70670e();
    }

    /* renamed from: L0 */
    public static /* synthetic */ void m20882L0(C4343f2 c4343f2, InterfaceC24027x.d dVar) {
        dVar.onLoadingChanged(c4343f2.f23777g);
        dVar.onIsLoadingChanged(c4343f2.f23777g);
    }

    /* renamed from: R1 */
    public static int m20889R1(boolean z14, int i14) {
        return (!z14 || i14 == 1) ? 1 : 2;
    }

    /* renamed from: U1 */
    public static long m20893U1(C4343f2 c4343f2) {
        AbstractC23998b0.c cVar = new AbstractC23998b0.c();
        AbstractC23998b0.b bVar = new AbstractC23998b0.b();
        c4343f2.f23771a.mo19575h(c4343f2.f23772b.f24597a, bVar);
        return c4343f2.f23773c == -9223372036854775807L ? c4343f2.f23771a.m70500n(bVar.f84271c, cVar).m70525c() : bVar.m70516n() + c4343f2.f23773c;
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: A */
    public void mo20926A(TextureView textureView) {
        m21008v2();
        if (textureView == null || textureView != this.f24412b0) {
            return;
        }
        m20933F1();
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: B */
    public int mo20927B() {
        m21008v2();
        if (mo20973g()) {
            return this.f24450u0.f23772b.f24599c;
        }
        return -1;
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: C */
    public void mo20928C(InterfaceC24027x.d dVar) {
        this.f24431l.m19321c((InterfaceC24027x.d) C4176a.m19074e(dVar));
    }

    /* renamed from: C1 */
    public void m20929C1(InterfaceC4371k.a aVar) {
        this.f24433m.add(aVar);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: D */
    public long mo20930D() {
        m21008v2();
        return this.f24451v;
    }

    /* renamed from: D1 */
    public final List<C4339e2.c> m20931D1(int i14, List<InterfaceC4434l> list) {
        ArrayList arrayList = new ArrayList();
        for (int i15 = 0; i15 < list.size(); i15++) {
            C4339e2.c cVar = new C4339e2.c(list.get(i15), this.f24439p);
            arrayList.add(cVar);
            this.f24437o.add(i15 + i14, new f(cVar.f23758b, cVar.f23757a));
        }
        this.f24398O = this.f24398O.mo235066g(i14, arrayList.size());
        return arrayList;
    }

    /* renamed from: E1 */
    public final C4171b m20932E1() {
        AbstractC23998b0 abstractC23998b0Mo20952U = mo20952U();
        if (abstractC23998b0Mo20952U.m70501q()) {
            return this.f24448t0;
        }
        return this.f24448t0.m18966a().m19002J(abstractC23998b0Mo20952U.m70500n(mo20977h0(), this.f84490a).f84295c.f84568e).m19000H();
    }

    /* renamed from: F1 */
    public void m20933F1() {
        m21008v2();
        m20972f2();
        m20991m2(null);
        m20965b2(0, 0);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: G */
    public int mo20934G() {
        m21008v2();
        return this.f24391H;
    }

    /* renamed from: G1 */
    public void m20935G1(SurfaceHolder surfaceHolder) {
        m21008v2();
        if (surfaceHolder == null || surfaceHolder != this.f24408Y) {
            return;
        }
        m20933F1();
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: H */
    public long mo20936H() {
        m21008v2();
        if (this.f24450u0.f23771a.m70501q()) {
            return this.f24456x0;
        }
        C4343f2 c4343f2 = this.f24450u0;
        if (c4343f2.f23781k.f24600d != c4343f2.f23772b.f24600d) {
            return c4343f2.f23771a.m70500n(mo20977h0(), this.f84490a).m70526d();
        }
        long j14 = c4343f2.f23786p;
        if (this.f24450u0.f23781k.m21155b()) {
            C4343f2 c4343f22 = this.f24450u0;
            AbstractC23998b0.b bVarMo19575h = c4343f22.f23771a.mo19575h(c4343f22.f23781k.f24597a, this.f24435n);
            long jM70508f = bVarMo19575h.m70508f(this.f24450u0.f23781k.f24598b);
            j14 = jM70508f == Long.MIN_VALUE ? bVarMo19575h.f84272d : jM70508f;
        }
        C4343f2 c4343f23 = this.f24450u0;
        return C4197k0.m19307x1(m20966c2(c4343f23.f23771a, c4343f23.f23781k, j14));
    }

    /* renamed from: H1 */
    public final int m20937H1(boolean z14, int i14) {
        if (z14 && i14 != 1) {
            return 1;
        }
        if (!this.f24390G) {
            return 0;
        }
        if (!z14 || m20955W1()) {
            return (z14 || this.f24450u0.f23783m != 3) ? 0 : 3;
        }
        return 3;
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: J */
    public long mo20938J() {
        m21008v2();
        return C4197k0.m19307x1(m20944O1(this.f24450u0));
    }

    /* renamed from: J1 */
    public final AbstractC23998b0 m20939J1() {
        return new C4351h2(this.f24437o, this.f24398O);
    }

    /* renamed from: K1 */
    public final List<InterfaceC4434l> m20940K1(List<C24023t> list) {
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < list.size(); i14++) {
            arrayList.add(this.f24441q.mo20414d(list.get(i14)));
        }
        return arrayList;
    }

    /* renamed from: L1 */
    public final C4347g2 m20941L1(C4347g2.b bVar) {
        int iM20945P1 = m20945P1(this.f24450u0);
        C4346g1 c4346g1 = this.f24429k;
        AbstractC23998b0 abstractC23998b0 = this.f24450u0.f23771a;
        if (iM20945P1 == -1) {
            iM20945P1 = 0;
        }
        return new C4347g2(c4346g1, bVar, abstractC23998b0, iM20945P1, this.f24453w, c4346g1.m20237F());
    }

    /* renamed from: M1 */
    public final Pair<Boolean, Integer> m20942M1(C4343f2 c4343f2, C4343f2 c4343f22, boolean z14, int i14, boolean z15, boolean z16) {
        AbstractC23998b0 abstractC23998b0 = c4343f22.f23771a;
        AbstractC23998b0 abstractC23998b02 = c4343f2.f23771a;
        if (abstractC23998b02.m70501q() && abstractC23998b0.m70501q()) {
            return new Pair<>(Boolean.FALSE, -1);
        }
        int i15 = 3;
        if (abstractC23998b02.m70501q() != abstractC23998b0.m70501q()) {
            return new Pair<>(Boolean.TRUE, 3);
        }
        if (abstractC23998b0.m70500n(abstractC23998b0.mo19575h(c4343f22.f23772b.f24597a, this.f24435n).f84271c, this.f84490a).f84293a.equals(abstractC23998b02.m70500n(abstractC23998b02.mo19575h(c4343f2.f23772b.f24597a, this.f24435n).f84271c, this.f84490a).f84293a)) {
            return (z14 && i14 == 0 && c4343f22.f23772b.f24600d < c4343f2.f23772b.f24600d) ? new Pair<>(Boolean.TRUE, 0) : (z14 && i14 == 1 && z16) ? new Pair<>(Boolean.TRUE, 2) : new Pair<>(Boolean.FALSE, -1);
        }
        if (z14 && i14 == 0) {
            i15 = 1;
        } else if (z14 && i14 == 1) {
            i15 = 2;
        } else if (!z15) {
            throw new IllegalStateException();
        }
        return new Pair<>(Boolean.TRUE, Integer.valueOf(i15));
    }

    @Override // androidx.media3.exoplayer.InterfaceC4371k
    /* renamed from: N */
    public void mo20575N(List<InterfaceC4434l> list) {
        m21008v2();
        m20981i2(list, true);
    }

    /* renamed from: N1 */
    public final long m20943N1(C4343f2 c4343f2) {
        if (!c4343f2.f23772b.m21155b()) {
            return C4197k0.m19307x1(m20944O1(c4343f2));
        }
        c4343f2.f23771a.mo19575h(c4343f2.f23772b.f24597a, this.f24435n);
        return c4343f2.f23773c == -9223372036854775807L ? c4343f2.f23771a.m70500n(m20945P1(c4343f2), this.f84490a).m70524b() : this.f24435n.m70515m() + C4197k0.m19307x1(c4343f2.f23773c);
    }

    /* renamed from: O1 */
    public final long m20944O1(C4343f2 c4343f2) {
        if (c4343f2.f23771a.m70501q()) {
            return C4197k0.m19219R0(this.f24456x0);
        }
        long jM20204m = c4343f2.f23785o ? c4343f2.m20204m() : c4343f2.f23788r;
        return c4343f2.f23772b.m21155b() ? jM20204m : m20966c2(c4343f2.f23771a, c4343f2.f23772b, jM20204m);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4371k
    /* renamed from: P */
    public C4347g2 mo20576P(C4347g2.b bVar) {
        m21008v2();
        return m20941L1(bVar);
    }

    /* renamed from: P1 */
    public final int m20945P1(C4343f2 c4343f2) {
        return c4343f2.f23771a.m70501q() ? this.f24452v0 : c4343f2.f23771a.mo19575h(c4343f2.f23772b.f24597a, this.f24435n).f84271c;
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: Q */
    public void mo20946Q(boolean z14) {
        m21008v2();
        int iM19937p = this.f24384A.m19937p(z14, mo20974g0());
        m20999q2(z14, iM19937p, m20889R1(z14, iM19937p));
    }

    /* renamed from: Q1 */
    public final Pair<Object, Long> m20947Q1(AbstractC23998b0 abstractC23998b0, AbstractC23998b0 abstractC23998b02, int i14, long j14) {
        if (abstractC23998b0.m70501q() || abstractC23998b02.m70501q()) {
            boolean z14 = !abstractC23998b0.m70501q() && abstractC23998b02.m70501q();
            return m20962a2(abstractC23998b02, z14 ? -1 : i14, z14 ? -9223372036854775807L : j14);
        }
        Pair<Object, Long> pairM70498j = abstractC23998b0.m70498j(this.f84490a, this.f24435n, i14, C4197k0.m19219R0(j14));
        Object obj = ((Pair) C4197k0.m19260i(pairM70498j)).first;
        if (abstractC23998b02.mo19571b(obj) != -1) {
            return pairM70498j;
        }
        Object objM20220D0 = C4346g1.m20220D0(this.f84490a, this.f24435n, this.f24391H, this.f24392I, obj, abstractC23998b0, abstractC23998b02);
        if (objM20220D0 == null) {
            return m20962a2(abstractC23998b02, -1, -9223372036854775807L);
        }
        abstractC23998b02.mo19575h(objM20220D0, this.f24435n);
        int i15 = this.f24435n.f84271c;
        return m20962a2(abstractC23998b02, i15, abstractC23998b02.m70500n(i15, this.f84490a).m70524b());
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: R */
    public C28881b mo20948R() {
        m21008v2();
        return this.f24432l0;
    }

    /* renamed from: S1 */
    public final InterfaceC24027x.e m20949S1(long j14) {
        Object obj;
        int iMo19571b;
        C24023t c24023t;
        Object obj2;
        int iMo20977h0 = mo20977h0();
        if (this.f24450u0.f23771a.m70501q()) {
            obj = null;
            iMo19571b = -1;
            c24023t = null;
            obj2 = null;
        } else {
            C4343f2 c4343f2 = this.f24450u0;
            Object obj3 = c4343f2.f23772b.f24597a;
            c4343f2.f23771a.mo19575h(obj3, this.f24435n);
            iMo19571b = this.f24450u0.f23771a.mo19571b(obj3);
            obj2 = obj3;
            obj = this.f24450u0.f23771a.m70500n(iMo20977h0, this.f84490a).f84293a;
            c24023t = this.f84490a.f84295c;
        }
        int i14 = iMo19571b;
        long jM19307x1 = C4197k0.m19307x1(j14);
        long jM19307x12 = this.f24450u0.f23772b.m21155b() ? C4197k0.m19307x1(m20893U1(this.f24450u0)) : jM19307x1;
        InterfaceC4434l.b bVar = this.f24450u0.f23772b;
        return new InterfaceC24027x.e(obj, iMo20977h0, c24023t, obj2, i14, jM19307x1, jM19307x12, bVar.f24598b, bVar.f24599c);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: T */
    public int mo20950T() {
        m21008v2();
        return this.f24450u0.f23783m;
    }

    /* renamed from: T1 */
    public final InterfaceC24027x.e m20951T1(int i14, C4343f2 c4343f2, int i15) {
        int i16;
        Object obj;
        C24023t c24023t;
        Object obj2;
        int i17;
        long jM20893U1;
        long jM20893U12;
        AbstractC23998b0.b bVar = new AbstractC23998b0.b();
        if (c4343f2.f23771a.m70501q()) {
            i16 = i15;
            obj = null;
            c24023t = null;
            obj2 = null;
            i17 = -1;
        } else {
            Object obj3 = c4343f2.f23772b.f24597a;
            c4343f2.f23771a.mo19575h(obj3, bVar);
            int i18 = bVar.f84271c;
            int iMo19571b = c4343f2.f23771a.mo19571b(obj3);
            Object obj4 = c4343f2.f23771a.m70500n(i18, this.f84490a).f84293a;
            c24023t = this.f84490a.f84295c;
            obj2 = obj3;
            i17 = iMo19571b;
            obj = obj4;
            i16 = i18;
        }
        if (i14 == 0) {
            if (c4343f2.f23772b.m21155b()) {
                InterfaceC4434l.b bVar2 = c4343f2.f23772b;
                jM20893U1 = bVar.m70504b(bVar2.f24598b, bVar2.f24599c);
                jM20893U12 = m20893U1(c4343f2);
            } else {
                jM20893U1 = c4343f2.f23772b.f24601e != -1 ? m20893U1(this.f24450u0) : bVar.f84273e + bVar.f84272d;
                jM20893U12 = jM20893U1;
            }
        } else if (c4343f2.f23772b.m21155b()) {
            jM20893U1 = c4343f2.f23788r;
            jM20893U12 = m20893U1(c4343f2);
        } else {
            jM20893U1 = bVar.f84273e + c4343f2.f23788r;
            jM20893U12 = jM20893U1;
        }
        long jM19307x1 = C4197k0.m19307x1(jM20893U1);
        long jM19307x12 = C4197k0.m19307x1(jM20893U12);
        InterfaceC4434l.b bVar3 = c4343f2.f23772b;
        return new InterfaceC24027x.e(obj, i16, c24023t, obj2, i17, jM19307x1, jM19307x12, bVar3.f24598b, bVar3.f24599c);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: U */
    public AbstractC23998b0 mo20952U() {
        m21008v2();
        return this.f24450u0.f23771a;
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: V */
    public Looper mo20953V() {
        return this.f24445s;
    }

    /* renamed from: V1 */
    public final void m20954V1(C4346g1.e eVar) {
        long jM20966c2;
        int i14 = this.f24393J - eVar.f23877c;
        this.f24393J = i14;
        boolean z14 = true;
        if (eVar.f23878d) {
            this.f24394K = eVar.f23879e;
            this.f24395L = true;
        }
        if (eVar.f23880f) {
            this.f24396M = eVar.f23881g;
        }
        if (i14 == 0) {
            AbstractC23998b0 abstractC23998b0 = eVar.f23876b.f23771a;
            if (!this.f24450u0.f23771a.m70501q() && abstractC23998b0.m70501q()) {
                this.f24452v0 = -1;
                this.f24456x0 = 0L;
                this.f24454w0 = 0;
            }
            if (!abstractC23998b0.m70501q()) {
                List<AbstractC23998b0> listM20392F = ((C4351h2) abstractC23998b0).m20392F();
                C4176a.m19076g(listM20392F.size() == this.f24437o.size());
                for (int i15 = 0; i15 < listM20392F.size(); i15++) {
                    this.f24437o.get(i15).m21034c(listM20392F.get(i15));
                }
            }
            long j14 = -9223372036854775807L;
            if (this.f24395L) {
                if (eVar.f23876b.f23772b.equals(this.f24450u0.f23772b) && eVar.f23876b.f23774d == this.f24450u0.f23788r) {
                    z14 = false;
                }
                if (z14) {
                    if (abstractC23998b0.m70501q() || eVar.f23876b.f23772b.m21155b()) {
                        jM20966c2 = eVar.f23876b.f23774d;
                    } else {
                        C4343f2 c4343f2 = eVar.f23876b;
                        jM20966c2 = m20966c2(abstractC23998b0, c4343f2.f23772b, c4343f2.f23774d);
                    }
                    j14 = jM20966c2;
                }
            } else {
                z14 = false;
            }
            this.f24395L = false;
            m21001r2(eVar.f23876b, 1, this.f24396M, z14, this.f24394K, j14, -1, false);
        }
    }

    /* renamed from: W1 */
    public final boolean m20955W1() {
        AudioManager audioManager = this.f24389F;
        if (audioManager == null || C4197k0.f23020a < 23) {
            return true;
        }
        return b.m21012a(this.f24417e, audioManager.getDevices(2));
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: X */
    public void mo20956X(TextureView textureView) {
        m21008v2();
        if (textureView == null) {
            m20933F1();
            return;
        }
        m20972f2();
        this.f24412b0 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            C4203p.m19342h("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f24455x);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            m20991m2(null);
            m20965b2(0, 0);
        } else {
            m20988l2(surfaceTexture);
            m20965b2(textureView.getWidth(), textureView.getHeight());
        }
    }

    /* renamed from: X1 */
    public final int m20957X1(int i14) {
        AudioTrack audioTrack = this.f24405V;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i14) {
            this.f24405V.release();
            this.f24405V = null;
        }
        if (this.f24405V == null) {
            this.f24405V = new AudioTrack(3, 4000, 4, 2, 2, 0, i14);
        }
        return this.f24405V.getAudioSessionId();
    }

    /* renamed from: Y1 */
    public boolean m20958Y1() {
        m21008v2();
        return this.f24450u0.f23785o;
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: Z */
    public InterfaceC24027x.b mo20959Z() {
        m21008v2();
        return this.f24400Q;
    }

    /* renamed from: Z1 */
    public final C4343f2 m20960Z1(C4343f2 c4343f2, AbstractC23998b0 abstractC23998b0, Pair<Object, Long> pair) {
        C4176a.m19070a(abstractC23998b0.m70501q() || pair != null);
        AbstractC23998b0 abstractC23998b02 = c4343f2.f23771a;
        long jM20943N1 = m20943N1(c4343f2);
        C4343f2 c4343f2M20203j = c4343f2.m20203j(abstractC23998b0);
        if (abstractC23998b0.m70501q()) {
            InterfaceC4434l.b bVarM20193l = C4343f2.m20193l();
            long jM19219R0 = C4197k0.m19219R0(this.f24456x0);
            C4343f2 c4343f2M20196c = c4343f2M20203j.m20197d(bVarM20193l, jM19219R0, jM19219R0, jM19219R0, 0L, C74788i0.f302371d, this.f24411b, AbstractC55507l0.m172888A()).m20196c(bVarM20193l);
            c4343f2M20196c.f23786p = c4343f2M20196c.f23788r;
            return c4343f2M20196c;
        }
        Object obj = c4343f2M20203j.f23772b.f24597a;
        boolean zEquals = obj.equals(((Pair) C4197k0.m19260i(pair)).first);
        InterfaceC4434l.b bVar = !zEquals ? new InterfaceC4434l.b(pair.first) : c4343f2M20203j.f23772b;
        long jLongValue = ((Long) pair.second).longValue();
        long jM19219R02 = C4197k0.m19219R0(jM20943N1);
        if (!abstractC23998b02.m70501q()) {
            jM19219R02 -= abstractC23998b02.mo19575h(obj, this.f24435n).m70516n();
        }
        if (!zEquals || jLongValue < jM19219R02) {
            InterfaceC4434l.b bVar2 = bVar;
            C4176a.m19076g(!bVar2.m21155b());
            C4343f2 c4343f2M20196c2 = c4343f2M20203j.m20197d(bVar2, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? C74788i0.f302371d : c4343f2M20203j.f23778h, !zEquals ? this.f24411b : c4343f2M20203j.f23779i, !zEquals ? AbstractC55507l0.m172888A() : c4343f2M20203j.f23780j).m20196c(bVar2);
            c4343f2M20196c2.f23786p = jLongValue;
            return c4343f2M20196c2;
        }
        if (jLongValue != jM19219R02) {
            InterfaceC4434l.b bVar3 = bVar;
            C4176a.m19076g(!bVar3.m21155b());
            long jMax = Math.max(0L, c4343f2M20203j.f23787q - (jLongValue - jM19219R02));
            long j14 = c4343f2M20203j.f23786p;
            if (c4343f2M20203j.f23781k.equals(c4343f2M20203j.f23772b)) {
                j14 = jLongValue + jMax;
            }
            C4343f2 c4343f2M20197d = c4343f2M20203j.m20197d(bVar3, jLongValue, jLongValue, jLongValue, jMax, c4343f2M20203j.f23778h, c4343f2M20203j.f23779i, c4343f2M20203j.f23780j);
            c4343f2M20197d.f23786p = j14;
            return c4343f2M20197d;
        }
        int iMo19571b = abstractC23998b0.mo19571b(c4343f2M20203j.f23781k.f24597a);
        if (iMo19571b != -1 && abstractC23998b0.m70497f(iMo19571b, this.f24435n).f84271c == abstractC23998b0.mo19575h(bVar.f24597a, this.f24435n).f84271c) {
            return c4343f2M20203j;
        }
        abstractC23998b0.mo19575h(bVar.f24597a, this.f24435n);
        long jM70504b = bVar.m21155b() ? this.f24435n.m70504b(bVar.f24598b, bVar.f24599c) : this.f24435n.f84272d;
        InterfaceC4434l.b bVar4 = bVar;
        C4343f2 c4343f2M20196c3 = c4343f2M20203j.m20197d(bVar4, c4343f2M20203j.f23788r, c4343f2M20203j.f23788r, c4343f2M20203j.f23774d, jM70504b - c4343f2M20203j.f23788r, c4343f2M20203j.f23778h, c4343f2M20203j.f23779i, c4343f2M20203j.f23780j).m20196c(bVar4);
        c4343f2M20196c3.f23786p = jM70504b;
        return c4343f2M20196c3;
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: a0 */
    public C24012i0 mo20961a0() {
        m21008v2();
        return this.f24446s0;
    }

    /* renamed from: a2 */
    public final Pair<Object, Long> m20962a2(AbstractC23998b0 abstractC23998b0, int i14, long j14) {
        if (abstractC23998b0.m70501q()) {
            this.f24452v0 = i14;
            if (j14 == -9223372036854775807L) {
                j14 = 0;
            }
            this.f24456x0 = j14;
            this.f24454w0 = 0;
            return null;
        }
        if (i14 == -1 || i14 >= abstractC23998b0.mo20394p()) {
            i14 = abstractC23998b0.mo19570a(this.f24392I);
            j14 = abstractC23998b0.m70500n(i14, this.f84490a).m70524b();
        }
        return abstractC23998b0.m70498j(this.f84490a, this.f24435n, i14, C4197k0.m19219R0(j14));
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: b */
    public void mo20963b() {
        m21008v2();
        boolean zMo21007v = mo21007v();
        int iM19937p = this.f24384A.m19937p(zMo21007v, 2);
        m20999q2(zMo21007v, iM19937p, m20889R1(zMo21007v, iM19937p));
        C4343f2 c4343f2 = this.f24450u0;
        if (c4343f2.f23775e != 1) {
            return;
        }
        C4343f2 c4343f2M20199f = c4343f2.m20199f(null);
        C4343f2 c4343f2M20201h = c4343f2M20199f.m20201h(c4343f2M20199f.f23771a.m70501q() ? 4 : 2);
        this.f24393J++;
        this.f24429k.m20303l0();
        m21001r2(c4343f2M20201h, 1, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: b0 */
    public float mo20964b0() {
        m21008v2();
        return this.f24428j0;
    }

    /* renamed from: b2 */
    public final void m20965b2(final int i14, final int i15) {
        if (i14 == this.f24418e0.m19081b() && i15 == this.f24418e0.m19080a()) {
            return;
        }
        this.f24418e0 = new C4177a0(i14, i15);
        this.f24431l.m19329k(24, new C4202o.a() { // from class: androidx.media3.exoplayer.f0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC24027x.d) obj).onSurfaceSizeChanged(i14, i15);
            }
        });
        m20975g2(2, 14, new C4177a0(i14, i15));
    }

    /* renamed from: c2 */
    public final long m20966c2(AbstractC23998b0 abstractC23998b0, InterfaceC4434l.b bVar, long j14) {
        abstractC23998b0.mo19575h(bVar.f24597a, this.f24435n);
        return j14 + this.f24435n.m70516n();
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: d */
    public void mo20967d(C24026w c24026w) {
        m21008v2();
        if (c24026w == null) {
            c24026w = C24026w.f84712d;
        }
        if (this.f24450u0.f23784n.equals(c24026w)) {
            return;
        }
        C4343f2 c4343f2M20200g = this.f24450u0.m20200g(c24026w);
        this.f24393J++;
        this.f24429k.m20271X0(c24026w);
        m21001r2(c4343f2M20200g, 0, 1, false, 5, -9223372036854775807L, -1, false);
    }

    /* renamed from: d2 */
    public final C4343f2 m20968d2(C4343f2 c4343f2, int i14, int i15) {
        int iM20945P1 = m20945P1(c4343f2);
        long jM20943N1 = m20943N1(c4343f2);
        AbstractC23998b0 abstractC23998b0 = c4343f2.f23771a;
        int size = this.f24437o.size();
        this.f24393J++;
        m20970e2(i14, i15);
        AbstractC23998b0 abstractC23998b0M20939J1 = m20939J1();
        C4343f2 c4343f2M20960Z1 = m20960Z1(c4343f2, abstractC23998b0M20939J1, m20947Q1(abstractC23998b0, abstractC23998b0M20939J1, iM20945P1, jM20943N1));
        int i16 = c4343f2M20960Z1.f23775e;
        if (i16 != 1 && i16 != 4 && i14 < i15 && i15 == size && iM20945P1 >= c4343f2M20960Z1.f23771a.mo20394p()) {
            c4343f2M20960Z1 = c4343f2M20960Z1.m20201h(4);
        }
        this.f24429k.m20320r0(i14, i15, this.f24398O);
        return c4343f2M20960Z1;
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: e */
    public C24026w mo20969e() {
        m21008v2();
        return this.f24450u0.f23784n;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4371k
    /* renamed from: e0 */
    public void mo20578e0(InterfaceC46184b interfaceC46184b) {
        this.f24443r.mo145631U((InterfaceC46184b) C4176a.m19074e(interfaceC46184b));
    }

    /* renamed from: e2 */
    public final void m20970e2(int i14, int i15) {
        for (int i16 = i15 - 1; i16 >= i14; i16--) {
            this.f24437o.remove(i16);
        }
        this.f24398O = this.f24398O.mo235065f(i14, i15);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: f0 */
    public long mo20971f0() {
        m21008v2();
        return m20943N1(this.f24450u0);
    }

    /* renamed from: f2 */
    public final void m20972f2() {
        if (this.f24409Z != null) {
            m20941L1(this.f24457y).m20371p(Constants.LX_LAST_PAGE_INDEX).m20369n(null).m20367l();
            this.f24409Z.m21579g(this.f24455x);
            this.f24409Z = null;
        }
        TextureView textureView = this.f24412b0;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f24455x) {
                C4203p.m19342h("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f24412b0.setSurfaceTextureListener(null);
            }
            this.f24412b0 = null;
        }
        SurfaceHolder surfaceHolder = this.f24408Y;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f24455x);
            this.f24408Y = null;
        }
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: g */
    public boolean mo20973g() {
        m21008v2();
        return this.f24450u0.f23772b.m21155b();
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: g0 */
    public int mo20974g0() {
        m21008v2();
        return this.f24450u0.f23775e;
    }

    /* renamed from: g2 */
    public final void m20975g2(int i14, int i15, Object obj) {
        for (InterfaceC4366i2 interfaceC4366i2 : this.f24421g) {
            if (interfaceC4366i2.mo19964i() == i14) {
                m20941L1(interfaceC4366i2).m20371p(i15).m20369n(obj).m20367l();
            }
        }
    }

    @Override // p200e5.InterfaceC24027x
    public long getDuration() {
        m21008v2();
        if (!mo20973g()) {
            return mo70641y();
        }
        C4343f2 c4343f2 = this.f24450u0;
        InterfaceC4434l.b bVar = c4343f2.f23772b;
        c4343f2.f23771a.mo19575h(bVar.f24597a, this.f24435n);
        return C4197k0.m19307x1(this.f24435n.m70504b(bVar.f24598b, bVar.f24599c));
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: h */
    public void mo20976h(float f14) {
        m21008v2();
        final float fM19278o = C4197k0.m19278o(f14, 0.0f, 1.0f);
        if (this.f24428j0 == fM19278o) {
            return;
        }
        this.f24428j0 = fM19278o;
        m20978h2();
        this.f24431l.m19329k(22, new C4202o.a() { // from class: androidx.media3.exoplayer.u
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC24027x.d) obj).onVolumeChanged(fM19278o);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: h0 */
    public int mo20977h0() {
        m21008v2();
        int iM20945P1 = m20945P1(this.f24450u0);
        if (iM20945P1 == -1) {
            return 0;
        }
        return iM20945P1;
    }

    /* renamed from: h2 */
    public final void m20978h2() {
        m20975g2(1, 2, Float.valueOf(this.f24428j0 * this.f24384A.m19928g()));
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: i */
    public long mo20979i() {
        m21008v2();
        return C4197k0.m19307x1(this.f24450u0.f23787q);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: i0 */
    public void mo20980i0(final int i14) {
        m21008v2();
        if (this.f24391H != i14) {
            this.f24391H = i14;
            this.f24429k.m20275Z0(i14);
            this.f24431l.m19326h(8, new C4202o.a() { // from class: androidx.media3.exoplayer.l0
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onRepeatModeChanged(i14);
                }
            });
            m20998p2();
            this.f24431l.m19324f();
        }
    }

    /* renamed from: i2 */
    public void m20981i2(List<InterfaceC4434l> list, boolean z14) {
        m21008v2();
        m20984j2(list, -1, -9223372036854775807L, z14);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: j */
    public void mo20982j(List<C24023t> list, boolean z14) {
        m21008v2();
        m20981i2(m20940K1(list), z14);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: j0 */
    public void mo20983j0(SurfaceView surfaceView) {
        m21008v2();
        m20935G1(surfaceView == null ? null : surfaceView.getHolder());
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a5  */
    /* renamed from: j2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m20984j2(java.util.List<androidx.media3.exoplayer.source.InterfaceC4434l> r15, int r16, long r17, boolean r19) {
        /*
            r14 = this;
            r1 = r16
            androidx.media3.exoplayer.f2 r2 = r14.f24450u0
            int r2 = r14.m20945P1(r2)
            long r3 = r14.mo20938J()
            int r5 = r14.f24393J
            r6 = 1
            int r5 = r5 + r6
            r14.f24393J = r5
            java.util.List<androidx.media3.exoplayer.s0$f> r5 = r14.f24437o
            boolean r5 = r5.isEmpty()
            r7 = 0
            if (r5 != 0) goto L24
            java.util.List<androidx.media3.exoplayer.s0$f> r5 = r14.f24437o
            int r5 = r5.size()
            r14.m20970e2(r7, r5)
        L24:
            java.util.List r9 = r14.m20931D1(r7, r15)
            e5.b0 r5 = r14.m20939J1()
            boolean r8 = r5.m70501q()
            if (r8 != 0) goto L38
            int r8 = r5.mo20394p()
            if (r1 >= r8) goto L3b
        L38:
            r10 = r17
            goto L43
        L3b:
            androidx.media3.common.IllegalSeekPositionException r0 = new androidx.media3.common.IllegalSeekPositionException
            r10 = r17
            r0.<init>(r5, r1, r10)
            throw r0
        L43:
            r8 = -1
            if (r19 == 0) goto L53
            boolean r1 = r14.f24392I
            int r1 = r5.mo19570a(r1)
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
        L51:
            r10 = r1
            goto L5a
        L53:
            if (r1 != r8) goto L58
            r10 = r2
            r2 = r3
            goto L5a
        L58:
            r2 = r10
            goto L51
        L5a:
            androidx.media3.exoplayer.f2 r1 = r14.f24450u0
            android.util.Pair r4 = r14.m20962a2(r5, r10, r2)
            androidx.media3.exoplayer.f2 r1 = r14.m20960Z1(r1, r5, r4)
            int r4 = r1.f23775e
            if (r10 == r8) goto L7a
            if (r4 == r6) goto L7a
            boolean r4 = r5.m70501q()
            if (r4 != 0) goto L79
            int r4 = r5.mo20394p()
            if (r10 < r4) goto L77
            goto L79
        L77:
            r4 = 2
            goto L7a
        L79:
            r4 = 4
        L7a:
            androidx.media3.exoplayer.f2 r1 = r1.m20201h(r4)
            androidx.media3.exoplayer.g1 r8 = r14.f24429k
            long r11 = androidx.media3.common.util.C4197k0.m19219R0(r2)
            u5.d0 r13 = r14.f24398O
            r8.m20263S0(r9, r10, r11, r13)
            androidx.media3.exoplayer.f2 r2 = r14.f24450u0
            androidx.media3.exoplayer.source.l$b r2 = r2.f23772b
            java.lang.Object r2 = r2.f24597a
            androidx.media3.exoplayer.source.l$b r3 = r1.f23772b
            java.lang.Object r3 = r3.f24597a
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto La5
            androidx.media3.exoplayer.f2 r2 = r14.f24450u0
            e5.b0 r2 = r2.f23771a
            boolean r2 = r2.m70501q()
            if (r2 != 0) goto La5
            r4 = r6
            goto La6
        La5:
            r4 = r7
        La6:
            long r6 = r14.m20944O1(r1)
            r8 = -1
            r9 = 0
            r2 = 0
            r3 = 1
            r5 = 4
            r0 = r14
            r0.m21001r2(r1, r2, r3, r4, r5, r6, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.C4417s0.m20984j2(java.util.List, int, long, boolean):void");
    }

    @Override // androidx.media3.exoplayer.InterfaceC4371k
    /* renamed from: k */
    public void mo20579k(InterfaceC4434l interfaceC4434l, boolean z14) {
        m21008v2();
        m20981i2(Collections.singletonList(interfaceC4434l), z14);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: k0 */
    public boolean mo20985k0() {
        m21008v2();
        return this.f24392I;
    }

    /* renamed from: k2 */
    public final void m20986k2(SurfaceHolder surfaceHolder) {
        this.f24410a0 = false;
        this.f24408Y = surfaceHolder;
        surfaceHolder.addCallback(this.f24455x);
        Surface surface = this.f24408Y.getSurface();
        if (surface == null || !surface.isValid()) {
            m20965b2(0, 0);
        } else {
            Rect surfaceFrame = this.f24408Y.getSurfaceFrame();
            m20965b2(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: l */
    public void mo20987l(SurfaceView surfaceView) {
        m21008v2();
        if (surfaceView instanceof InterfaceC86849h) {
            m20972f2();
            m20991m2(surfaceView);
            m20986k2(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof SphericalGLSurfaceView)) {
                m20994n2(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            m20972f2();
            this.f24409Z = (SphericalGLSurfaceView) surfaceView;
            m20941L1(this.f24457y).m20371p(Constants.LX_LAST_PAGE_INDEX).m20369n(this.f24409Z).m20367l();
            this.f24409Z.m21577d(this.f24455x);
            m20991m2(this.f24409Z.getVideoSurface());
            m20986k2(surfaceView.getHolder());
        }
    }

    /* renamed from: l2 */
    public final void m20988l2(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        m20991m2(surface);
        this.f24407X = surface;
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: m */
    public void mo20989m(final C24004e0 c24004e0) {
        m21008v2();
        if (!this.f24423h.mo258317h() || c24004e0.equals(this.f24423h.mo258312c())) {
            return;
        }
        this.f24423h.mo258320m(c24004e0);
        this.f24431l.m19329k(19, new C4202o.a() { // from class: androidx.media3.exoplayer.j0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC24027x.d) obj).onTrackSelectionParametersChanged(c24004e0);
            }
        });
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: m0 */
    public C4171b mo20990m0() {
        m21008v2();
        return this.f24401R;
    }

    /* renamed from: m2 */
    public final void m20991m2(Object obj) {
        ArrayList arrayList = new ArrayList();
        boolean z14 = false;
        for (InterfaceC4366i2 interfaceC4366i2 : this.f24421g) {
            if (interfaceC4366i2.mo19964i() == 2) {
                arrayList.add(m20941L1(interfaceC4366i2).m20371p(1).m20369n(obj).m20367l());
            }
        }
        Object obj2 = this.f24406W;
        if (obj2 != null && obj2 != obj) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((C4347g2) it.next()).m20356a(this.f24388E);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z14 = true;
            }
            Object obj3 = this.f24406W;
            Surface surface = this.f24407X;
            if (obj3 == surface) {
                surface.release();
                this.f24407X = null;
            }
        }
        this.f24406W = obj;
        if (z14) {
            m20996o2(ExoPlaybackException.m19547f(new ExoTimeoutException(3), 1003));
        }
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: n */
    public void mo20992n(int i14, int i15) {
        m21008v2();
        C4176a.m19070a(i14 >= 0 && i15 >= i14);
        int size = this.f24437o.size();
        int iMin = Math.min(i15, size);
        if (i14 >= size || i14 == iMin) {
            return;
        }
        C4343f2 c4343f2M20968d2 = m20968d2(this.f24450u0, i14, iMin);
        m21001r2(c4343f2M20968d2, 0, 1, !c4343f2M20968d2.f23772b.f24597a.equals(this.f24450u0.f23772b.f24597a), 4, m20944O1(c4343f2M20968d2), -1, false);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: n0 */
    public long mo20993n0() {
        m21008v2();
        return this.f24449u;
    }

    /* renamed from: n2 */
    public void m20994n2(SurfaceHolder surfaceHolder) {
        m21008v2();
        if (surfaceHolder == null) {
            m20933F1();
            return;
        }
        m20972f2();
        this.f24410a0 = true;
        this.f24408Y = surfaceHolder;
        surfaceHolder.addCallback(this.f24455x);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            m20991m2(null);
            m20965b2(0, 0);
        } else {
            m20991m2(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            m20965b2(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: o */
    public void mo20995o(InterfaceC24027x.d dVar) {
        m21008v2();
        this.f24431l.m19328j((InterfaceC24027x.d) C4176a.m19074e(dVar));
    }

    /* renamed from: o2 */
    public final void m20996o2(ExoPlaybackException exoPlaybackException) {
        C4343f2 c4343f2 = this.f24450u0;
        C4343f2 c4343f2M20196c = c4343f2.m20196c(c4343f2.f23772b);
        c4343f2M20196c.f23786p = c4343f2M20196c.f23788r;
        c4343f2M20196c.f23787q = 0L;
        C4343f2 c4343f2M20201h = c4343f2M20196c.m20201h(1);
        if (exoPlaybackException != null) {
            c4343f2M20201h = c4343f2M20201h.m20199f(exoPlaybackException);
        }
        this.f24393J++;
        this.f24429k.m20306m1();
        m21001r2(c4343f2M20201h, 0, 1, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: p */
    public C24006f0 mo20997p() {
        m21008v2();
        return this.f24450u0.f23779i.f337219d;
    }

    /* renamed from: p2 */
    public final void m20998p2() {
        InterfaceC24027x.b bVar = this.f24400Q;
        InterfaceC24027x.b bVarM19210N = C4197k0.m19210N(this.f24419f, this.f24413c);
        this.f24400Q = bVarM19210N;
        if (bVarM19210N.equals(bVar)) {
            return;
        }
        this.f24431l.m19326h(13, new C4202o.a() { // from class: androidx.media3.exoplayer.i0
            @Override // androidx.media3.common.util.C4202o.a
            public final void invoke(Object obj) {
                ((InterfaceC24027x.d) obj).onAvailableCommandsChanged(this.f24131a.f24400Q);
            }
        });
    }

    /* renamed from: q2 */
    public final void m20999q2(boolean z14, int i14, int i15) {
        boolean z15 = z14 && i14 != -1;
        int iM20937H1 = m20937H1(z15, i14);
        C4343f2 c4343f2 = this.f24450u0;
        if (c4343f2.f23782l == z15 && c4343f2.f23783m == iM20937H1) {
            return;
        }
        m21003s2(z15, i15, iM20937H1);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: r */
    public int mo21000r() {
        m21008v2();
        if (mo20973g()) {
            return this.f24450u0.f23772b.f24598b;
        }
        return -1;
    }

    /* renamed from: r2 */
    public final void m21001r2(final C4343f2 c4343f2, final int i14, final int i15, boolean z14, final int i16, long j14, int i17, boolean z15) {
        C4343f2 c4343f22 = this.f24450u0;
        this.f24450u0 = c4343f2;
        boolean zEquals = c4343f22.f23771a.equals(c4343f2.f23771a);
        Pair<Boolean, Integer> pairM20942M1 = m20942M1(c4343f2, c4343f22, z14, i16, !zEquals, z15);
        boolean zBooleanValue = ((Boolean) pairM20942M1.first).booleanValue();
        final int iIntValue = ((Integer) pairM20942M1.second).intValue();
        if (zBooleanValue) {
            c24023t = c4343f2.f23771a.m70501q() ? null : c4343f2.f23771a.m70500n(c4343f2.f23771a.mo19575h(c4343f2.f23772b.f24597a, this.f24435n).f84271c, this.f84490a).f84295c;
            this.f24448t0 = C4171b.f22859G;
        }
        if (zBooleanValue || !c4343f22.f23780j.equals(c4343f2.f23780j)) {
            this.f24448t0 = this.f24448t0.m18966a().m19004L(c4343f2.f23780j).m19000H();
        }
        C4171b c4171bM20932E1 = m20932E1();
        boolean zEquals2 = c4171bM20932E1.equals(this.f24401R);
        this.f24401R = c4171bM20932E1;
        boolean z16 = c4343f22.f23782l != c4343f2.f23782l;
        boolean z17 = c4343f22.f23775e != c4343f2.f23775e;
        if (z17 || z16) {
            m21006u2();
        }
        boolean z18 = c4343f22.f23777g;
        boolean z19 = c4343f2.f23777g;
        boolean z24 = z18 != z19;
        if (z24) {
            m21004t2(z19);
        }
        if (!zEquals) {
            this.f24431l.m19326h(0, new C4202o.a() { // from class: androidx.media3.exoplayer.o0
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    InterfaceC24027x.d dVar = (InterfaceC24027x.d) obj;
                    dVar.onTimelineChanged(c4343f2.f23771a, i14);
                }
            });
        }
        if (z14) {
            final InterfaceC24027x.e eVarM20951T1 = m20951T1(i16, c4343f22, i17);
            final InterfaceC24027x.e eVarM20949S1 = m20949S1(j14);
            this.f24431l.m19326h(11, new C4202o.a() { // from class: androidx.media3.exoplayer.w
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    C4417s0.m20874E0(i16, eVarM20951T1, eVarM20949S1, (InterfaceC24027x.d) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f24431l.m19326h(1, new C4202o.a() { // from class: androidx.media3.exoplayer.x
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onMediaItemTransition(c24023t, iIntValue);
                }
            });
        }
        if (c4343f22.f23776f != c4343f2.f23776f) {
            this.f24431l.m19326h(10, new C4202o.a() { // from class: androidx.media3.exoplayer.y
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onPlayerErrorChanged(c4343f2.f23776f);
                }
            });
            if (c4343f2.f23776f != null) {
                this.f24431l.m19326h(10, new C4202o.a() { // from class: androidx.media3.exoplayer.z
                    @Override // androidx.media3.common.util.C4202o.a
                    public final void invoke(Object obj) {
                        ((InterfaceC24027x.d) obj).onPlayerError(c4343f2.f23776f);
                    }
                });
            }
        }
        C81582e0 c81582e0 = c4343f22.f23779i;
        C81582e0 c81582e02 = c4343f2.f23779i;
        if (c81582e0 != c81582e02) {
            this.f24423h.mo258295i(c81582e02.f337220e);
            this.f24431l.m19326h(2, new C4202o.a() { // from class: androidx.media3.exoplayer.a0
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onTracksChanged(c4343f2.f23779i.f337219d);
                }
            });
        }
        if (!zEquals2) {
            final C4171b c4171b = this.f24401R;
            this.f24431l.m19326h(14, new C4202o.a() { // from class: androidx.media3.exoplayer.b0
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onMediaMetadataChanged(c4171b);
                }
            });
        }
        if (z24) {
            this.f24431l.m19326h(3, new C4202o.a() { // from class: androidx.media3.exoplayer.c0
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    C4417s0.m20882L0(c4343f2, (InterfaceC24027x.d) obj);
                }
            });
        }
        if (z17 || z16) {
            this.f24431l.m19326h(-1, new C4202o.a() { // from class: androidx.media3.exoplayer.d0
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    C4343f2 c4343f23 = c4343f2;
                    ((InterfaceC24027x.d) obj).onPlayerStateChanged(c4343f23.f23782l, c4343f23.f23775e);
                }
            });
        }
        if (z17) {
            this.f24431l.m19326h(4, new C4202o.a() { // from class: androidx.media3.exoplayer.e0
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onPlaybackStateChanged(c4343f2.f23775e);
                }
            });
        }
        if (z16) {
            this.f24431l.m19326h(5, new C4202o.a() { // from class: androidx.media3.exoplayer.p0
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    InterfaceC24027x.d dVar = (InterfaceC24027x.d) obj;
                    dVar.onPlayWhenReadyChanged(c4343f2.f23782l, i15);
                }
            });
        }
        if (c4343f22.f23783m != c4343f2.f23783m) {
            this.f24431l.m19326h(6, new C4202o.a() { // from class: androidx.media3.exoplayer.q0
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onPlaybackSuppressionReasonChanged(c4343f2.f23783m);
                }
            });
        }
        if (c4343f22.m20205n() != c4343f2.m20205n()) {
            this.f24431l.m19326h(7, new C4202o.a() { // from class: androidx.media3.exoplayer.r0
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onIsPlayingChanged(c4343f2.m20205n());
                }
            });
        }
        if (!c4343f22.f23784n.equals(c4343f2.f23784n)) {
            this.f24431l.m19326h(12, new C4202o.a() { // from class: androidx.media3.exoplayer.v
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onPlaybackParametersChanged(c4343f2.f23784n);
                }
            });
        }
        m20998p2();
        this.f24431l.m19324f();
        if (c4343f22.f23785o != c4343f2.f23785o) {
            Iterator<InterfaceC4371k.a> it = this.f24433m.iterator();
            while (it.hasNext()) {
                it.next().mo20581k(c4343f2.f23785o);
            }
        }
    }

    @Override // p200e5.InterfaceC24027x
    public void release() {
        AudioTrack audioTrack;
        C4203p.m19340f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.3.0] [" + C4197k0.f23024e + "] [" + C24024u.m70748b() + "]");
        m21008v2();
        if (C4197k0.f23020a < 21 && (audioTrack = this.f24405V) != null) {
            audioTrack.release();
            this.f24405V = null;
        }
        this.f24458z.m19543b(false);
        StreamVolumeManager streamVolumeManager = this.f24385B;
        if (streamVolumeManager != null) {
            streamVolumeManager.m19557g();
        }
        this.f24386C.m20862b(false);
        this.f24387D.m20865b(false);
        this.f24384A.m19930i();
        if (!this.f24429k.m20308n0()) {
            this.f24431l.m19329k(10, new C4202o.a() { // from class: androidx.media3.exoplayer.k0
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onPlayerError(ExoPlaybackException.m19547f(new ExoTimeoutException(1), 1003));
                }
            });
        }
        this.f24431l.m19327i();
        this.f24425i.mo19098d(null);
        this.f24447t.mo267011c(this.f24443r);
        C4343f2 c4343f2 = this.f24450u0;
        if (c4343f2.f23785o) {
            this.f24450u0 = c4343f2.m20194a();
        }
        C4343f2 c4343f2M20201h = this.f24450u0.m20201h(1);
        this.f24450u0 = c4343f2M20201h;
        C4343f2 c4343f2M20196c = c4343f2M20201h.m20196c(c4343f2M20201h.f23772b);
        this.f24450u0 = c4343f2M20196c;
        c4343f2M20196c.f23786p = c4343f2M20196c.f23788r;
        this.f24450u0.f23787q = 0L;
        this.f24443r.release();
        this.f24423h.mo258318j();
        m20972f2();
        Surface surface = this.f24407X;
        if (surface != null) {
            surface.release();
            this.f24407X = null;
        }
        if (this.f24440p0) {
            ((PriorityTaskManager) C4176a.m19074e(this.f24438o0)).m18859c(0);
            this.f24440p0 = false;
        }
        this.f24432l0 = C28881b.f107148c;
        this.f24442q0 = true;
    }

    @Override // p200e5.AbstractC24007g
    /* renamed from: s0 */
    public void mo21002s0(int i14, long j14, int i15, boolean z14) {
        m21008v2();
        C4176a.m19070a(i14 >= 0);
        this.f24443r.mo145632Z();
        AbstractC23998b0 abstractC23998b0 = this.f24450u0.f23771a;
        if (abstractC23998b0.m70501q() || i14 < abstractC23998b0.mo20394p()) {
            this.f24393J++;
            if (mo20973g()) {
                C4203p.m19342h("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                C4346g1.e eVar = new C4346g1.e(this.f24450u0);
                eVar.m20351b(1);
                this.f24427j.mo20355a(eVar);
                return;
            }
            C4343f2 c4343f2M20201h = this.f24450u0;
            int i16 = c4343f2M20201h.f23775e;
            if (i16 == 3 || (i16 == 4 && !abstractC23998b0.m70501q())) {
                c4343f2M20201h = this.f24450u0.m20201h(2);
            }
            int iMo20977h0 = mo20977h0();
            C4343f2 c4343f2M20960Z1 = m20960Z1(c4343f2M20201h, abstractC23998b0, m20962a2(abstractC23998b0, i14, j14));
            this.f24429k.m20238F0(abstractC23998b0, i14, C4197k0.m19219R0(j14));
            m21001r2(c4343f2M20960Z1, 0, 1, true, 1, m20944O1(c4343f2M20960Z1), iMo20977h0, z14);
        }
    }

    /* renamed from: s2 */
    public final void m21003s2(boolean z14, int i14, int i15) {
        this.f24393J++;
        C4343f2 c4343f2M20194a = this.f24450u0;
        if (c4343f2M20194a.f23785o) {
            c4343f2M20194a = c4343f2M20194a.m20194a();
        }
        C4343f2 c4343f2M20198e = c4343f2M20194a.m20198e(z14, i15);
        this.f24429k.m20268V0(z14, i15);
        m21001r2(c4343f2M20198e, 0, i14, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // p200e5.InterfaceC24027x
    public void stop() {
        m21008v2();
        this.f24384A.m19937p(mo21007v(), 1);
        m20996o2(null);
        this.f24432l0 = new C28881b(AbstractC55507l0.m172888A(), this.f24450u0.f23788r);
    }

    /* renamed from: t2 */
    public final void m21004t2(boolean z14) {
        PriorityTaskManager priorityTaskManager = this.f24438o0;
        if (priorityTaskManager != null) {
            if (z14 && !this.f24440p0) {
                priorityTaskManager.m18857a(0);
                this.f24440p0 = true;
            } else {
                if (z14 || !this.f24440p0) {
                    return;
                }
                priorityTaskManager.m18859c(0);
                this.f24440p0 = false;
            }
        }
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: u */
    public C24004e0 mo21005u() {
        m21008v2();
        return this.f24423h.mo258312c();
    }

    /* renamed from: u2 */
    public final void m21006u2() {
        int iMo20974g0 = mo20974g0();
        boolean z14 = false;
        if (iMo20974g0 != 1) {
            if (iMo20974g0 == 2 || iMo20974g0 == 3) {
                boolean zM20958Y1 = m20958Y1();
                C4409p2 c4409p2 = this.f24386C;
                if (mo21007v() && !zM20958Y1) {
                    z14 = true;
                }
                c4409p2.m20862b(z14);
                this.f24387D.m20865b(mo21007v());
                return;
            }
            if (iMo20974g0 != 4) {
                throw new IllegalStateException();
            }
        }
        this.f24386C.m20862b(false);
        this.f24387D.m20865b(false);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: v */
    public boolean mo21007v() {
        m21008v2();
        return this.f24450u0.f23782l;
    }

    /* renamed from: v2 */
    public final void m21008v2() {
        this.f24415d.m19149b();
        if (Thread.currentThread() != mo20953V().getThread()) {
            String strM19196G = C4197k0.m19196G("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), mo20953V().getThread().getName());
            if (this.f24434m0) {
                throw new IllegalStateException(strM19196G);
            }
            C4203p.m19343i("ExoPlayerImpl", strM19196G, this.f24436n0 ? null : new IllegalStateException());
            this.f24436n0 = true;
        }
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: w */
    public void mo21009w(final boolean z14) {
        m21008v2();
        if (this.f24392I != z14) {
            this.f24392I = z14;
            this.f24429k.m20283c1(z14);
            this.f24431l.m19326h(9, new C4202o.a() { // from class: androidx.media3.exoplayer.h0
                @Override // androidx.media3.common.util.C4202o.a
                public final void invoke(Object obj) {
                    ((InterfaceC24027x.d) obj).onShuffleModeEnabledChanged(z14);
                }
            });
            m20998p2();
            this.f24431l.m19324f();
        }
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: x */
    public long mo21010x() {
        m21008v2();
        return ScreenshotDetectorImpl.WAIT_TIME_TO_DETECT_SCREENSHOT_AGAIN;
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: z */
    public int mo21011z() {
        m21008v2();
        if (this.f24450u0.f23771a.m70501q()) {
            return this.f24454w0;
        }
        C4343f2 c4343f2 = this.f24450u0;
        return c4343f2.f23771a.mo19571b(c4343f2.f23772b.f24597a);
    }

    @Override // p200e5.InterfaceC24027x
    /* renamed from: a */
    public ExoPlaybackException mo20577a() {
        m21008v2();
        return this.f24450u0.f23776f;
    }
}
