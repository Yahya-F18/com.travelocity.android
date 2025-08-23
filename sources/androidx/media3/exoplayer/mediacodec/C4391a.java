package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4187f0;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.mediacodec.C4391a;
import androidx.media3.exoplayer.mediacodec.InterfaceC4393c;
import java.nio.ByteBuffer;
import mm3.InterfaceC52616x;
import p200e5.C24025v;
import p399l5.C42991c;
import p564r5.C63667d;
import p564r5.C63669f;
import p564r5.C63679p;
import p564r5.InterfaceC63671h;

/* compiled from: AsynchronousMediaCodecAdapter.java */
/* renamed from: androidx.media3.exoplayer.mediacodec.a */
/* loaded from: classes.dex */
public final class C4391a implements InterfaceC4393c {

    /* renamed from: a */
    public final MediaCodec f24295a;

    /* renamed from: b */
    public final C63669f f24296b;

    /* renamed from: c */
    public final InterfaceC63671h f24297c;

    /* renamed from: d */
    public boolean f24298d;

    /* renamed from: e */
    public int f24299e;

    /* compiled from: AsynchronousMediaCodecAdapter.java */
    /* renamed from: androidx.media3.exoplayer.mediacodec.a$b */
    public static final class b implements InterfaceC4393c.b {

        /* renamed from: a */
        public final InterfaceC52616x<HandlerThread> f24300a;

        /* renamed from: b */
        public final InterfaceC52616x<HandlerThread> f24301b;

        /* renamed from: c */
        public boolean f24302c;

        public b(final int i14) {
            this(new InterfaceC52616x() { // from class: r5.b
                @Override // mm3.InterfaceC52616x
                public final Object get() {
                    return C4391a.b.m20773c(i14);
                }
            }, new InterfaceC52616x() { // from class: r5.c
                @Override // mm3.InterfaceC52616x
                public final Object get() {
                    return C4391a.b.m20772b(i14);
                }
            });
        }

        /* renamed from: b */
        public static /* synthetic */ HandlerThread m20772b(int i14) {
            return new HandlerThread(C4391a.m20755t(i14));
        }

        /* renamed from: c */
        public static /* synthetic */ HandlerThread m20773c(int i14) {
            return new HandlerThread(C4391a.m20754s(i14));
        }

        /* renamed from: f */
        public static boolean m20774f(C4165a c4165a) {
            if (C4197k0.f23020a < 34) {
                return false;
            }
            return C24025v.m70766r(c4165a.f22776l);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [androidx.media3.exoplayer.mediacodec.a$a] */
        /* JADX WARN: Type inference failed for: r1v1, types: [androidx.media3.exoplayer.mediacodec.a] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v4 */
        @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public C4391a mo20775a(InterfaceC4393c.a aVar) throws Exception {
            MediaCodec mediaCodecCreateByCodecName;
            InterfaceC63671h c63667d;
            String str = aVar.f24305a.f24311a;
            ?? r14 = 0;
            r14 = 0;
            try {
                C4187f0.m19144a("createCodec:" + str);
                mediaCodecCreateByCodecName = MediaCodec.createByCodecName(str);
                try {
                    int i14 = aVar.f24310f;
                    if (this.f24302c && m20774f(aVar.f24307c)) {
                        c63667d = new C63679p(mediaCodecCreateByCodecName);
                        i14 |= 4;
                    } else {
                        c63667d = new C63667d(mediaCodecCreateByCodecName, this.f24301b.get());
                    }
                    C4391a c4391a = new C4391a(mediaCodecCreateByCodecName, this.f24300a.get(), c63667d);
                    try {
                        C4187f0.m19146c();
                        c4391a.m20771v(aVar.f24306b, aVar.f24308d, aVar.f24309e, i14);
                        return c4391a;
                    } catch (Exception e14) {
                        e = e14;
                        r14 = c4391a;
                        if (r14 != 0) {
                            r14.release();
                        } else if (mediaCodecCreateByCodecName != null) {
                            mediaCodecCreateByCodecName.release();
                        }
                        throw e;
                    }
                } catch (Exception e15) {
                    e = e15;
                }
            } catch (Exception e16) {
                e = e16;
                mediaCodecCreateByCodecName = null;
            }
        }

        /* renamed from: e */
        public void m20777e(boolean z14) {
            this.f24302c = z14;
        }

        public b(InterfaceC52616x<HandlerThread> interfaceC52616x, InterfaceC52616x<HandlerThread> interfaceC52616x2) {
            this.f24300a = interfaceC52616x;
            this.f24301b = interfaceC52616x2;
            this.f24302c = true;
        }
    }

    /* renamed from: o */
    public static /* synthetic */ void m20750o(C4391a c4391a, InterfaceC4393c.c cVar, MediaCodec mediaCodec, long j14, long j15) {
        c4391a.getClass();
        cVar.mo20781a(c4391a, j14, j15);
    }

    /* renamed from: s */
    public static String m20754s(int i14) {
        return m20756u(i14, "ExoPlayer:MediaCodecAsyncAdapter:");
    }

    /* renamed from: t */
    public static String m20755t(int i14) {
        return m20756u(i14, "ExoPlayer:MediaCodecQueueingThread:");
    }

    /* renamed from: u */
    public static String m20756u(int i14, String str) {
        StringBuilder sb4 = new StringBuilder(str);
        if (i14 == 1) {
            sb4.append("Audio");
        } else if (i14 == 2) {
            sb4.append("Video");
        } else {
            sb4.append("Unknown(");
            sb4.append(i14);
            sb4.append(")");
        }
        return sb4.toString();
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: a */
    public void mo20757a(Bundle bundle) {
        this.f24297c.mo198221a(bundle);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: b */
    public void mo20758b(int i14, int i15, int i16, long j14, int i17) {
        this.f24297c.mo198222b(i14, i15, i16, j14, i17);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: c */
    public void mo20759c(int i14, int i15, C42991c c42991c, long j14, int i16) {
        this.f24297c.mo198223c(i14, i15, c42991c, j14, i16);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: d */
    public void mo20760d(int i14) {
        this.f24295a.setVideoScalingMode(i14);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: e */
    public boolean mo20761e() {
        return false;
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: f */
    public void mo20762f(int i14, long j14) {
        this.f24295a.releaseOutputBuffer(i14, j14);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    public void flush() {
        this.f24297c.flush();
        this.f24295a.flush();
        this.f24296b.m198236e();
        this.f24295a.start();
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: g */
    public int mo20763g(MediaCodec.BufferInfo bufferInfo) {
        this.f24297c.mo198224d();
        return this.f24296b.m198235d(bufferInfo);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: h */
    public void mo20764h(int i14, boolean z14) {
        this.f24295a.releaseOutputBuffer(i14, z14);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: i */
    public void mo20765i(final InterfaceC4393c.c cVar, Handler handler) {
        this.f24295a.setOnFrameRenderedListener(new MediaCodec.OnFrameRenderedListener() { // from class: r5.a
            @Override // android.media.MediaCodec.OnFrameRenderedListener
            public final void onFrameRendered(MediaCodec mediaCodec, long j14, long j15) {
                C4391a.m20750o(this.f254023a, cVar, mediaCodec, j14, j15);
            }
        }, handler);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: j */
    public MediaFormat mo20766j() {
        return this.f24296b.m198238g();
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: k */
    public ByteBuffer mo20767k(int i14) {
        return this.f24295a.getInputBuffer(i14);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: l */
    public void mo20768l(Surface surface) {
        this.f24295a.setOutputSurface(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: m */
    public int mo20769m() {
        this.f24297c.mo198224d();
        return this.f24296b.m198234c();
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    /* renamed from: n */
    public ByteBuffer mo20770n(int i14) {
        return this.f24295a.getOutputBuffer(i14);
    }

    @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c
    public void release() {
        try {
            if (this.f24299e == 1) {
                this.f24297c.shutdown();
                this.f24296b.m198247p();
            }
            this.f24299e = 2;
            if (this.f24298d) {
                return;
            }
            this.f24295a.release();
            this.f24298d = true;
        } catch (Throwable th4) {
            if (!this.f24298d) {
                this.f24295a.release();
                this.f24298d = true;
            }
            throw th4;
        }
    }

    /* renamed from: v */
    public final void m20771v(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i14) {
        this.f24296b.m198239h(this.f24295a);
        C4187f0.m19144a("configureCodec");
        this.f24295a.configure(mediaFormat, surface, mediaCrypto, i14);
        C4187f0.m19146c();
        this.f24297c.start();
        C4187f0.m19144a("startCodec");
        this.f24295a.start();
        C4187f0.m19146c();
        this.f24299e = 1;
    }

    public C4391a(MediaCodec mediaCodec, HandlerThread handlerThread, InterfaceC63671h interfaceC63671h) {
        this.f24295a = mediaCodec;
        this.f24296b = new C63669f(handlerThread);
        this.f24297c = interfaceC63671h;
        this.f24299e = 0;
    }
}
