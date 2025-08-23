package androidx.media3.exoplayer.mediacodec;

import android.annotation.TargetApi;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4183d0;
import androidx.media3.common.util.C4187f0;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.AbstractC4310d;
import androidx.media3.exoplayer.C4336e;
import androidx.media3.exoplayer.C4340f;
import androidx.media3.exoplayer.C4350h1;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.C4284l0;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.mediacodec.InterfaceC4393c;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import com.google.android.gms.common.ConnectionResult;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import org.msgpack.core.MessagePack;
import p037b6.C6074h0;
import p200e5.C24011i;
import p279h5.C31361a;
import p399l5.InterfaceC42990b;
import p425m5.C46288v3;
import p440n5.C53707r;
import p564r5.C63670g;

/* loaded from: classes.dex */
public abstract class MediaCodecRenderer extends AbstractC4310d {

    /* renamed from: c1 */
    public static final byte[] f24210c1 = {0, 0, 1, 103, 66, MessagePack.Code.NIL, 11, MessagePack.Code.STR16, 37, MessagePack.Code.FIXARRAY_PREFIX, 0, 0, 1, 104, MessagePack.Code.UINT32, 15, 19, 32, 0, 0, 1, 101, -120, -124, 13, MessagePack.Code.UINT32, 113, 24, MessagePack.Code.FIXSTR_PREFIX, 0, 47, -65, 28, 49, MessagePack.Code.TRUE, 39, 93, 120};

    /* renamed from: A */
    public final DecoderInputBuffer f24211A;

    /* renamed from: A0 */
    public boolean f24212A0;

    /* renamed from: B */
    public final C63670g f24213B;

    /* renamed from: B0 */
    public long f24214B0;

    /* renamed from: C */
    public final MediaCodec.BufferInfo f24215C;

    /* renamed from: C0 */
    public int f24216C0;

    /* renamed from: D */
    public final ArrayDeque<C4384b> f24217D;

    /* renamed from: D0 */
    public int f24218D0;

    /* renamed from: E */
    public final C4284l0 f24219E;

    /* renamed from: E0 */
    public ByteBuffer f24220E0;

    /* renamed from: F */
    public C4165a f24221F;

    /* renamed from: F0 */
    public boolean f24222F0;

    /* renamed from: G */
    public C4165a f24223G;

    /* renamed from: G0 */
    public boolean f24224G0;

    /* renamed from: H */
    public DrmSession f24225H;

    /* renamed from: H0 */
    public boolean f24226H0;

    /* renamed from: I */
    public DrmSession f24227I;

    /* renamed from: I0 */
    public boolean f24228I0;

    /* renamed from: J */
    public MediaCrypto f24229J;

    /* renamed from: J0 */
    public boolean f24230J0;

    /* renamed from: K */
    public boolean f24231K;

    /* renamed from: K0 */
    public boolean f24232K0;

    /* renamed from: L */
    public long f24233L;

    /* renamed from: L0 */
    public int f24234L0;

    /* renamed from: M */
    public float f24235M;

    /* renamed from: M0 */
    public int f24236M0;

    /* renamed from: N */
    public float f24237N;

    /* renamed from: N0 */
    public int f24238N0;

    /* renamed from: O */
    public InterfaceC4393c f24239O;

    /* renamed from: O0 */
    public boolean f24240O0;

    /* renamed from: P */
    public C4165a f24241P;

    /* renamed from: P0 */
    public boolean f24242P0;

    /* renamed from: Q */
    public MediaFormat f24243Q;

    /* renamed from: Q0 */
    public boolean f24244Q0;

    /* renamed from: R */
    public boolean f24245R;

    /* renamed from: R0 */
    public long f24246R0;

    /* renamed from: S */
    public float f24247S;

    /* renamed from: S0 */
    public long f24248S0;

    /* renamed from: T */
    public ArrayDeque<C4394d> f24249T;

    /* renamed from: T0 */
    public boolean f24250T0;

    /* renamed from: U */
    public DecoderInitializationException f24251U;

    /* renamed from: U0 */
    public boolean f24252U0;

    /* renamed from: V */
    public C4394d f24253V;

    /* renamed from: V0 */
    public boolean f24254V0;

    /* renamed from: W */
    public int f24255W;

    /* renamed from: W0 */
    public boolean f24256W0;

    /* renamed from: X */
    public boolean f24257X;

    /* renamed from: X0 */
    public ExoPlaybackException f24258X0;

    /* renamed from: Y */
    public boolean f24259Y;

    /* renamed from: Y0 */
    public C4336e f24260Y0;

    /* renamed from: Z */
    public boolean f24261Z;

    /* renamed from: Z0 */
    public C4384b f24262Z0;

    /* renamed from: a1 */
    public long f24263a1;

    /* renamed from: b1 */
    public boolean f24264b1;

    /* renamed from: u */
    public final InterfaceC4393c.b f24265u;

    /* renamed from: u0 */
    public boolean f24266u0;

    /* renamed from: v */
    public final InterfaceC4395e f24267v;

    /* renamed from: v0 */
    public boolean f24268v0;

    /* renamed from: w */
    public final boolean f24269w;

    /* renamed from: w0 */
    public boolean f24270w0;

    /* renamed from: x */
    public final float f24271x;

    /* renamed from: x0 */
    public boolean f24272x0;

    /* renamed from: y */
    public final DecoderInputBuffer f24273y;

    /* renamed from: y0 */
    public boolean f24274y0;

    /* renamed from: z */
    public final DecoderInputBuffer f24275z;

    /* renamed from: z0 */
    public boolean f24276z0;

    /* renamed from: androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$a */
    public static final class C4383a {
        /* renamed from: a */
        public static void m20700a(InterfaceC4393c.a aVar, C46288v3 c46288v3) {
            LogSessionId logSessionIdM145917a = c46288v3.m145917a();
            if (logSessionIdM145917a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            aVar.f24306b.setString("log-session-id", logSessionIdM145917a.getStringId());
        }
    }

    /* renamed from: androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$b */
    public static final class C4384b {

        /* renamed from: e */
        public static final C4384b f24282e = new C4384b(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L);

        /* renamed from: a */
        public final long f24283a;

        /* renamed from: b */
        public final long f24284b;

        /* renamed from: c */
        public final long f24285c;

        /* renamed from: d */
        public final C4183d0<C4165a> f24286d = new C4183d0<>();

        public C4384b(long j14, long j15, long j16) {
            this.f24283a = j14;
            this.f24284b = j15;
            this.f24285c = j16;
        }
    }

    public MediaCodecRenderer(int i14, InterfaceC4393c.b bVar, InterfaceC4395e interfaceC4395e, boolean z14, float f14) {
        super(i14);
        this.f24265u = bVar;
        this.f24267v = (InterfaceC4395e) C4176a.m19074e(interfaceC4395e);
        this.f24269w = z14;
        this.f24271x = f14;
        this.f24273y = DecoderInputBuffer.m19535C();
        this.f24275z = new DecoderInputBuffer(0);
        this.f24211A = new DecoderInputBuffer(2);
        C63670g c63670g = new C63670g();
        this.f24213B = c63670g;
        this.f24215C = new MediaCodec.BufferInfo();
        this.f24235M = 1.0f;
        this.f24237N = 1.0f;
        this.f24233L = -9223372036854775807L;
        this.f24217D = new ArrayDeque<>();
        this.f24262Z0 = C4384b.f24282e;
        c63670g.m19541z(0);
        c63670g.f23225g.order(ByteOrder.nativeOrder());
        this.f24219E = new C4284l0();
        this.f24247S = -1.0f;
        this.f24255W = 0;
        this.f24234L0 = 0;
        this.f24216C0 = -1;
        this.f24218D0 = -1;
        this.f24214B0 = -9223372036854775807L;
        this.f24246R0 = -9223372036854775807L;
        this.f24248S0 = -9223372036854775807L;
        this.f24263a1 = -9223372036854775807L;
        this.f24236M0 = 0;
        this.f24238N0 = 0;
        this.f24260Y0 = new C4336e();
    }

    /* renamed from: O1 */
    public static boolean m20629O1(C4165a c4165a) {
        int i14 = c4165a.f22763H;
        return i14 == 0 || i14 == 2;
    }

    /* renamed from: e1 */
    public static boolean m20630e1(IllegalStateException illegalStateException) {
        if (C4197k0.f23020a >= 21 && m20631f1(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    /* renamed from: f1 */
    public static boolean m20631f1(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    /* renamed from: g1 */
    public static boolean m20632g1(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    /* renamed from: r0 */
    public static boolean m20633r0(String str, C4165a c4165a) {
        return C4197k0.f23020a < 21 && c4165a.f22778n.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    /* renamed from: s0 */
    public static boolean m20634s0(String str) {
        if (C4197k0.f23020a >= 21 || !"OMX.SEC.mp3.dec".equals(str) || !"samsung".equals(C4197k0.f23022c)) {
            return false;
        }
        String str2 = C4197k0.f23021b;
        return str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01");
    }

    /* renamed from: t0 */
    public static boolean m20635t0(String str) {
        int i14 = C4197k0.f23020a;
        if (i14 <= 23 && "OMX.google.vorbis.decoder".equals(str)) {
            return true;
        }
        if (i14 > 19) {
            return false;
        }
        String str2 = C4197k0.f23021b;
        if ("hb2000".equals(str2) || "stvm8".equals(str2)) {
            return "OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str);
        }
        return false;
    }

    /* renamed from: u0 */
    public static boolean m20636u0(String str) {
        return C4197k0.f23020a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    /* renamed from: v0 */
    public static boolean m20637v0(C4394d c4394d) {
        String str = c4394d.f24311a;
        int i14 = C4197k0.f23020a;
        if (i14 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) {
            return true;
        }
        if (i14 <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) {
            return true;
        }
        if (i14 > 29 || !("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) {
            return "Amazon".equals(C4197k0.f23022c) && "AFTS".equals(C4197k0.f23023d) && c4394d.f24317g;
        }
        return true;
    }

    /* renamed from: w0 */
    public static boolean m20638w0(String str) {
        int i14 = C4197k0.f23020a;
        if (i14 < 18) {
            return true;
        }
        if (i14 == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) {
            return true;
        }
        if (i14 == 19 && C4197k0.f23023d.startsWith("SM-G800")) {
            return "OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str);
        }
        return false;
    }

    /* renamed from: x0 */
    public static boolean m20639x0(String str, C4165a c4165a) {
        return C4197k0.f23020a <= 18 && c4165a.f22789y == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    /* renamed from: y0 */
    public static boolean m20640y0(String str) {
        return C4197k0.f23020a == 29 && "c2.android.aac.decoder".equals(str);
    }

    /* renamed from: A0 */
    public final void m20641A0() {
        this.f24230J0 = false;
        this.f24213B.mo19539m();
        this.f24211A.mo19539m();
        this.f24228I0 = false;
        this.f24226H0 = false;
        this.f24219E.m19821d();
    }

    /* renamed from: A1 */
    public void mo20642A1() {
        m20646C1();
        m20648D1();
        this.f24214B0 = -9223372036854775807L;
        this.f24242P0 = false;
        this.f24240O0 = false;
        this.f24274y0 = false;
        this.f24276z0 = false;
        this.f24222F0 = false;
        this.f24224G0 = false;
        this.f24246R0 = -9223372036854775807L;
        this.f24248S0 = -9223372036854775807L;
        this.f24263a1 = -9223372036854775807L;
        this.f24236M0 = 0;
        this.f24238N0 = 0;
        this.f24234L0 = this.f24232K0 ? 1 : 0;
    }

    /* renamed from: B0 */
    public final boolean m20643B0() {
        if (this.f24240O0) {
            this.f24236M0 = 1;
            if (this.f24259Y || this.f24266u0) {
                this.f24238N0 = 3;
                return false;
            }
            this.f24238N0 = 1;
        }
        return true;
    }

    /* renamed from: B1 */
    public void m20644B1() {
        mo20642A1();
        this.f24258X0 = null;
        this.f24249T = null;
        this.f24253V = null;
        this.f24241P = null;
        this.f24243Q = null;
        this.f24245R = false;
        this.f24244Q0 = false;
        this.f24247S = -1.0f;
        this.f24255W = 0;
        this.f24257X = false;
        this.f24259Y = false;
        this.f24261Z = false;
        this.f24266u0 = false;
        this.f24268v0 = false;
        this.f24270w0 = false;
        this.f24272x0 = false;
        this.f24212A0 = false;
        this.f24232K0 = false;
        this.f24234L0 = 0;
        this.f24231K = false;
    }

    /* renamed from: C0 */
    public final void m20645C0() throws ExoPlaybackException {
        if (!this.f24240O0) {
            m20693x1();
        } else {
            this.f24236M0 = 1;
            this.f24238N0 = 3;
        }
    }

    /* renamed from: C1 */
    public final void m20646C1() {
        this.f24216C0 = -1;
        this.f24275z.f23225g = null;
    }

    @TargetApi(ConnectionResult.API_DISABLED)
    /* renamed from: D0 */
    public final boolean m20647D0() throws MediaCryptoException, ExoPlaybackException {
        if (this.f24240O0) {
            this.f24236M0 = 1;
            if (this.f24259Y || this.f24266u0) {
                this.f24238N0 = 3;
                return false;
            }
            this.f24238N0 = 2;
        } else {
            m20670Q1();
        }
        return true;
    }

    /* renamed from: D1 */
    public final void m20648D1() {
        this.f24218D0 = -1;
        this.f24220E0 = null;
    }

    /* renamed from: E0 */
    public final boolean m20649E0(long j14, long j15) throws MediaCryptoException, ExoPlaybackException {
        boolean z14;
        boolean zMo19814u1;
        int iMo20763g;
        InterfaceC4393c interfaceC4393c = (InterfaceC4393c) C4176a.m19074e(this.f24239O);
        if (!m20674W0()) {
            if (this.f24268v0 && this.f24242P0) {
                try {
                    iMo20763g = interfaceC4393c.mo20763g(this.f24215C);
                } catch (IllegalStateException unused) {
                    m20690t1();
                    if (this.f24252U0) {
                        m20694y1();
                    }
                    return false;
                }
            } else {
                iMo20763g = interfaceC4393c.mo20763g(this.f24215C);
            }
            if (iMo20763g < 0) {
                if (iMo20763g == -2) {
                    m20691v1();
                    return true;
                }
                if (this.f24212A0 && (this.f24250T0 || this.f24236M0 == 2)) {
                    m20690t1();
                }
                return false;
            }
            if (this.f24276z0) {
                this.f24276z0 = false;
                interfaceC4393c.mo20764h(iMo20763g, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.f24215C;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                m20690t1();
                return false;
            }
            this.f24218D0 = iMo20763g;
            ByteBuffer byteBufferMo20770n = interfaceC4393c.mo20770n(iMo20763g);
            this.f24220E0 = byteBufferMo20770n;
            if (byteBufferMo20770n != null) {
                byteBufferMo20770n.position(this.f24215C.offset);
                ByteBuffer byteBuffer = this.f24220E0;
                MediaCodec.BufferInfo bufferInfo2 = this.f24215C;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f24270w0) {
                MediaCodec.BufferInfo bufferInfo3 = this.f24215C;
                if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0 && this.f24246R0 != -9223372036854775807L) {
                    bufferInfo3.presentationTimeUs = this.f24248S0;
                }
            }
            this.f24222F0 = this.f24215C.presentationTimeUs < m19956V();
            long j16 = this.f24248S0;
            this.f24224G0 = j16 != -9223372036854775807L && j16 <= this.f24215C.presentationTimeUs;
            m20671R1(this.f24215C.presentationTimeUs);
        }
        if (this.f24268v0 && this.f24242P0) {
            try {
                ByteBuffer byteBuffer2 = this.f24220E0;
                int i14 = this.f24218D0;
                MediaCodec.BufferInfo bufferInfo4 = this.f24215C;
                z14 = false;
                try {
                    zMo19814u1 = mo19814u1(j14, j15, interfaceC4393c, byteBuffer2, i14, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f24222F0, this.f24224G0, (C4165a) C4176a.m19074e(this.f24223G));
                } catch (IllegalStateException unused2) {
                    m20690t1();
                    if (this.f24252U0) {
                        m20694y1();
                    }
                    return z14;
                }
            } catch (IllegalStateException unused3) {
                z14 = false;
            }
        } else {
            z14 = false;
            ByteBuffer byteBuffer3 = this.f24220E0;
            int i15 = this.f24218D0;
            MediaCodec.BufferInfo bufferInfo5 = this.f24215C;
            zMo19814u1 = mo19814u1(j14, j15, interfaceC4393c, byteBuffer3, i15, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f24222F0, this.f24224G0, (C4165a) C4176a.m19074e(this.f24223G));
        }
        if (zMo19814u1) {
            mo20686p1(this.f24215C.presentationTimeUs);
            boolean z15 = (this.f24215C.flags & 4) != 0 ? true : z14;
            m20648D1();
            if (!z15) {
                return true;
            }
            m20690t1();
        }
        return z14;
    }

    /* renamed from: E1 */
    public final void m20650E1(DrmSession drmSession) {
        DrmSession.m20062n(this.f24225H, drmSession);
        this.f24225H = drmSession;
    }

    /* renamed from: F0 */
    public final boolean m20651F0(C4394d c4394d, C4165a c4165a, DrmSession drmSession, DrmSession drmSession2) throws ExoPlaybackException {
        InterfaceC42990b interfaceC42990bMo19997o;
        InterfaceC42990b interfaceC42990bMo19997o2;
        if (drmSession == drmSession2) {
            return false;
        }
        if (drmSession2 != null && drmSession != null && (interfaceC42990bMo19997o = drmSession2.mo19997o()) != null && (interfaceC42990bMo19997o2 = drmSession.mo19997o()) != null && interfaceC42990bMo19997o.getClass().equals(interfaceC42990bMo19997o2.getClass())) {
            if (!(interfaceC42990bMo19997o instanceof C53707r)) {
                return false;
            }
            C53707r c53707r = (C53707r) interfaceC42990bMo19997o;
            if (!drmSession2.mo20000r().equals(drmSession.mo20000r()) || C4197k0.f23020a < 23) {
                return true;
            }
            UUID uuid = C24011i.f84495e;
            if (!uuid.equals(drmSession.mo20000r()) && !uuid.equals(drmSession2.mo20000r())) {
                return !c4394d.f24317g && (c53707r.f215168c ? false : drmSession2.mo20002t((String) C4176a.m19074e(c4165a.f22776l)));
            }
        }
        return true;
    }

    /* renamed from: F1 */
    public final void m20652F1(C4384b c4384b) {
        this.f24262Z0 = c4384b;
        long j14 = c4384b.f24285c;
        if (j14 != -9223372036854775807L) {
            this.f24264b1 = true;
            mo19811o1(j14);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.media3.exoplayer.d, androidx.media3.exoplayer.mediacodec.MediaCodecRenderer] */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.media3.exoplayer.d, androidx.media3.exoplayer.mediacodec.MediaCodecRenderer] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* renamed from: G0 */
    public final boolean m20653G0() throws MediaCryptoException, ExoPlaybackException {
        int i14;
        ?? r14 = this;
        if (r14.f24239O == null || (i14 = r14.f24236M0) == 2 || r14.f24250T0) {
            return false;
        }
        if (i14 == 0 && r14.m20664L1()) {
            r14.m20645C0();
        }
        InterfaceC4393c interfaceC4393c = (InterfaceC4393c) C4176a.m19074e(r14.f24239O);
        if (r14.f24216C0 < 0) {
            int iMo20769m = interfaceC4393c.mo20769m();
            r14.f24216C0 = iMo20769m;
            if (iMo20769m < 0) {
                return false;
            }
            r14.f24275z.f23225g = interfaceC4393c.mo20767k(iMo20769m);
            r14.f24275z.mo19539m();
        }
        if (r14.f24236M0 == 1) {
            if (!r14.f24212A0) {
                r14.f24242P0 = true;
                interfaceC4393c.mo20758b(r14.f24216C0, 0, 0, 0L, 4);
                r14.m20646C1();
            }
            r14.f24236M0 = 2;
            return false;
        }
        if (r14.f24274y0) {
            r14.f24274y0 = false;
            ByteBuffer byteBuffer = (ByteBuffer) C4176a.m19074e(r14.f24275z.f23225g);
            byte[] bArr = f24210c1;
            byteBuffer.put(bArr);
            interfaceC4393c.mo20758b(r14.f24216C0, 0, bArr.length, 0L, 0);
            r14.m20646C1();
            r14.f24240O0 = true;
            return true;
        }
        if (r14.f24234L0 == 1) {
            for (int i15 = 0; i15 < ((C4165a) C4176a.m19074e(r14.f24241P)).f22778n.size(); i15++) {
                ((ByteBuffer) C4176a.m19074e(r14.f24275z.f23225g)).put(r14.f24241P.f22778n.get(i15));
            }
            r14.f24234L0 = 2;
        }
        int iPosition = ((ByteBuffer) C4176a.m19074e(r14.f24275z.f23225g)).position();
        C4350h1 c4350h1M19954T = r14.m19954T();
        try {
            int iM19967k0 = r14.m19967k0(c4350h1M19954T, r14.f24275z, 0);
            if (iM19967k0 == -3) {
                if (r14.mo19965j()) {
                    r14.f24248S0 = r14.f24246R0;
                }
                return false;
            }
            if (iM19967k0 == -5) {
                if (r14.f24234L0 == 2) {
                    r14.f24275z.mo19539m();
                    r14.f24234L0 = 1;
                }
                r14.mo19809m1(c4350h1M19954T);
                return true;
            }
            if (r14.f24275z.m135584t()) {
                r14.f24248S0 = r14.f24246R0;
                if (r14.f24234L0 == 2) {
                    r14.f24275z.mo19539m();
                    r14.f24234L0 = 1;
                }
                r14.f24250T0 = true;
                if (!r14.f24240O0) {
                    r14.m20690t1();
                    return false;
                }
                try {
                    if (!r14.f24212A0) {
                        r14.f24242P0 = true;
                        interfaceC4393c.mo20758b(r14.f24216C0, 0, 0, 0L, 4);
                        r14.m20646C1();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e14) {
                    throw r14.m19950P(e14, r14.f24221F, C4197k0.m19240b0(e14.getErrorCode()));
                }
            }
            if (!r14.f24240O0 && !r14.f24275z.m135586v()) {
                r14.f24275z.mo19539m();
                if (r14.f24234L0 == 2) {
                    r14.f24234L0 = 1;
                }
                return true;
            }
            boolean zM19537B = r14.f24275z.m19537B();
            if (zM19537B) {
                r14.f24275z.f23224f.m135590b(iPosition);
            }
            if (r14.f24257X && !zM19537B) {
                C31361a.m93434b((ByteBuffer) C4176a.m19074e(r14.f24275z.f23225g));
                if (((ByteBuffer) C4176a.m19074e(r14.f24275z.f23225g)).position() == 0) {
                    return true;
                }
                r14.f24257X = false;
            }
            long j14 = r14.f24275z.f23227i;
            if (r14.f24254V0) {
                if (r14.f24217D.isEmpty()) {
                    r14.f24262Z0.f24286d.m19112a(j14, (C4165a) C4176a.m19074e(r14.f24221F));
                } else {
                    r14.f24217D.peekLast().f24286d.m19112a(j14, (C4165a) C4176a.m19074e(r14.f24221F));
                }
                r14.f24254V0 = false;
            }
            r14.f24246R0 = Math.max(r14.f24246R0, j14);
            if (r14.mo19965j() || r14.f24275z.m135587w()) {
                r14.f24248S0 = r14.f24246R0;
            }
            r14.f24275z.m19536A();
            if (r14.f24275z.m135582r()) {
                r14.mo19792V0(r14.f24275z);
            }
            r14.mo20688r1(r14.f24275z);
            int iMo20665M0 = r14.mo20665M0(r14.f24275z);
            try {
                if (zM19537B) {
                    ((InterfaceC4393c) C4176a.m19074e(interfaceC4393c)).mo20759c(r14.f24216C0, 0, r14.f24275z.f23224f, j14, iMo20665M0);
                } else {
                    ((InterfaceC4393c) C4176a.m19074e(interfaceC4393c)).mo20758b(r14.f24216C0, 0, ((ByteBuffer) C4176a.m19074e(r14.f24275z.f23225g)).limit(), j14, iMo20665M0);
                }
                r14.m20646C1();
                r14.f24240O0 = true;
                r14.f24234L0 = 0;
                C4336e c4336e = r14.f24260Y0;
                r14 = c4336e.f23727c + 1;
                c4336e.f23727c = r14;
                return true;
            } catch (MediaCodec.CryptoException e15) {
                throw r14.m19950P(e15, r14.f24221F, C4197k0.m19240b0(e15.getErrorCode()));
            }
        } catch (DecoderInputBuffer.InsufficientCapacityException e16) {
            r14.mo19805j1(e16);
            r14.m20692w1(0);
            r14.m20655H0();
            return true;
        }
    }

    /* renamed from: G1 */
    public final void m20654G1() {
        this.f24256W0 = true;
    }

    /* renamed from: H0 */
    public final void m20655H0() {
        try {
            ((InterfaceC4393c) C4176a.m19078i(this.f24239O)).flush();
        } finally {
            mo20642A1();
        }
    }

    /* renamed from: H1 */
    public final void m20656H1(ExoPlaybackException exoPlaybackException) {
        this.f24258X0 = exoPlaybackException;
    }

    /* renamed from: I0 */
    public final boolean m20657I0() throws ExoPlaybackException {
        boolean zM20659J0 = m20659J0();
        if (zM20659J0) {
            m20682h1();
        }
        return zM20659J0;
    }

    /* renamed from: I1 */
    public final void m20658I1(DrmSession drmSession) {
        DrmSession.m20062n(this.f24227I, drmSession);
        this.f24227I = drmSession;
    }

    /* renamed from: J0 */
    public boolean m20659J0() throws MediaCryptoException {
        if (this.f24239O == null) {
            return false;
        }
        int i14 = this.f24238N0;
        if (i14 == 3 || this.f24259Y || ((this.f24261Z && !this.f24244Q0) || (this.f24266u0 && this.f24242P0))) {
            m20694y1();
            return true;
        }
        if (i14 == 2) {
            int i15 = C4197k0.f23020a;
            C4176a.m19076g(i15 >= 23);
            if (i15 >= 23) {
                try {
                    m20670Q1();
                } catch (ExoPlaybackException e14) {
                    C4203p.m19343i("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e14);
                    m20694y1();
                    return true;
                }
            }
        }
        m20655H0();
        return false;
    }

    /* renamed from: J1 */
    public final boolean m20660J1(long j14) {
        return this.f24233L == -9223372036854775807L || m19952R().elapsedRealtime() - j14 < this.f24233L;
    }

    /* renamed from: K0 */
    public final List<C4394d> m20661K0(boolean z14) throws MediaCodecUtil.DecoderQueryException {
        C4165a c4165a = (C4165a) C4176a.m19074e(this.f24221F);
        List<C4394d> listMo19790R0 = mo19790R0(this.f24267v, c4165a, z14);
        if (!listMo19790R0.isEmpty() || !z14) {
            return listMo19790R0;
        }
        List<C4394d> listMo19790R02 = mo19790R0(this.f24267v, c4165a, false);
        if (!listMo19790R02.isEmpty()) {
            C4203p.m19342h("MediaCodecRenderer", "Drm session requires secure decoder for " + c4165a.f22776l + ", but no secure decoder available. Trying to proceed with " + listMo19790R02 + TypeaheadConstants.DOT_VALUE);
        }
        return listMo19790R02;
    }

    /* renamed from: K1 */
    public boolean mo20662K1(C4394d c4394d) {
        return true;
    }

    /* renamed from: L0 */
    public final InterfaceC4393c m20663L0() {
        return this.f24239O;
    }

    /* renamed from: L1 */
    public boolean m20664L1() {
        return false;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: M */
    public void mo20550M(float f14, float f15) throws ExoPlaybackException {
        this.f24235M = f14;
        this.f24237N = f15;
        m20668P1(this.f24241P);
    }

    /* renamed from: M0 */
    public int mo20665M0(DecoderInputBuffer decoderInputBuffer) {
        return 0;
    }

    /* renamed from: M1 */
    public boolean mo19787M1(C4165a c4165a) {
        return false;
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d, androidx.media3.exoplayer.InterfaceC4370j2
    /* renamed from: N */
    public final int mo19948N() {
        return 8;
    }

    /* renamed from: N0 */
    public final C4394d m20666N0() {
        return this.f24253V;
    }

    /* renamed from: N1 */
    public abstract int mo19788N1(InterfaceC4395e interfaceC4395e, C4165a c4165a) throws MediaCodecUtil.DecoderQueryException;

    /* renamed from: O0 */
    public boolean mo20667O0() {
        return false;
    }

    /* renamed from: P0 */
    public abstract float mo19789P0(float f14, C4165a c4165a, C4165a[] c4165aArr);

    /* renamed from: P1 */
    public final boolean m20668P1(C4165a c4165a) throws ExoPlaybackException {
        if (C4197k0.f23020a >= 23 && this.f24239O != null && this.f24238N0 != 3 && getState() != 0) {
            float fMo19789P0 = mo19789P0(this.f24237N, (C4165a) C4176a.m19074e(c4165a), m19958X());
            float f14 = this.f24247S;
            if (f14 == fMo19789P0) {
                return true;
            }
            if (fMo19789P0 == -1.0f) {
                m20645C0();
                return false;
            }
            if (f14 == -1.0f && fMo19789P0 <= this.f24271x) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fMo19789P0);
            ((InterfaceC4393c) C4176a.m19074e(this.f24239O)).mo20757a(bundle);
            this.f24247S = fMo19789P0;
        }
        return true;
    }

    /* renamed from: Q0 */
    public final MediaFormat m20669Q0() {
        return this.f24243Q;
    }

    /* renamed from: Q1 */
    public final void m20670Q1() throws MediaCryptoException, ExoPlaybackException {
        InterfaceC42990b interfaceC42990bMo19997o = ((DrmSession) C4176a.m19074e(this.f24227I)).mo19997o();
        if (interfaceC42990bMo19997o instanceof C53707r) {
            try {
                ((MediaCrypto) C4176a.m19074e(this.f24229J)).setMediaDrmSession(((C53707r) interfaceC42990bMo19997o).f215167b);
            } catch (MediaCryptoException e14) {
                throw m19950P(e14, this.f24221F, 6006);
            }
        }
        m20650E1(this.f24227I);
        this.f24236M0 = 0;
        this.f24238N0 = 0;
    }

    /* renamed from: R0 */
    public abstract List<C4394d> mo19790R0(InterfaceC4395e interfaceC4395e, C4165a c4165a, boolean z14) throws MediaCodecUtil.DecoderQueryException;

    /* renamed from: R1 */
    public final void m20671R1(long j14) throws ExoPlaybackException {
        C4165a c4165aM19120j = this.f24262Z0.f24286d.m19120j(j14);
        if (c4165aM19120j == null && this.f24264b1 && this.f24243Q != null) {
            c4165aM19120j = this.f24262Z0.f24286d.m19119i();
        }
        if (c4165aM19120j != null) {
            this.f24223G = c4165aM19120j;
        } else if (!this.f24245R || this.f24223G == null) {
            return;
        }
        mo19810n1((C4165a) C4176a.m19074e(this.f24223G), this.f24243Q);
        this.f24245R = false;
        this.f24264b1 = false;
    }

    /* renamed from: S0 */
    public abstract InterfaceC4393c.a mo19791S0(C4394d c4394d, C4165a c4165a, MediaCrypto mediaCrypto, float f14);

    /* renamed from: T0 */
    public final long m20672T0() {
        return this.f24262Z0.f24285c;
    }

    /* renamed from: U0 */
    public final long m20673U0() {
        return this.f24262Z0.f24284b;
    }

    /* renamed from: V0 */
    public abstract void mo19792V0(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException;

    /* renamed from: W0 */
    public final boolean m20674W0() {
        return this.f24218D0 >= 0;
    }

    /* renamed from: X0 */
    public final boolean m20675X0() {
        if (!this.f24213B.m198253J()) {
            return true;
        }
        long jM19956V = m19956V();
        return m20681d1(jM19956V, this.f24213B.m198251H()) == m20681d1(jM19956V, this.f24211A.f23227i);
    }

    /* renamed from: Y0 */
    public final void m20676Y0(C4165a c4165a) {
        m20641A0();
        String str = c4165a.f22776l;
        if ("audio/mp4a-latm".equals(str) || "audio/mpeg".equals(str) || "audio/opus".equals(str)) {
            this.f24213B.m198254K(32);
        } else {
            this.f24213B.m198254K(1);
        }
        this.f24226H0 = true;
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: Z */
    public void mo784Z() throws MediaCryptoException {
        this.f24221F = null;
        m20652F1(C4384b.f24282e);
        this.f24217D.clear();
        m20659J0();
    }

    /* renamed from: Z0 */
    public final void m20677Z0(C4394d c4394d, MediaCrypto mediaCrypto) throws Exception {
        C4165a c4165a = (C4165a) C4176a.m19074e(this.f24221F);
        String str = c4394d.f24311a;
        int i14 = C4197k0.f23020a;
        float fMo19789P0 = i14 < 23 ? -1.0f : mo19789P0(this.f24237N, c4165a, m19958X());
        float f14 = fMo19789P0 > this.f24271x ? fMo19789P0 : -1.0f;
        mo20689s1(c4165a);
        long jElapsedRealtime = m19952R().elapsedRealtime();
        InterfaceC4393c.a aVarMo19791S0 = mo19791S0(c4394d, c4165a, mediaCrypto, f14);
        if (i14 >= 31) {
            C4383a.m20700a(aVarMo19791S0, m19957W());
        }
        try {
            C4187f0.m19144a("createCodec:" + str);
            this.f24239O = this.f24265u.mo20775a(aVarMo19791S0);
            C4187f0.m19146c();
            long jElapsedRealtime2 = m19952R().elapsedRealtime();
            if (!c4394d.m20805n(c4165a)) {
                C4203p.m19342h("MediaCodecRenderer", C4197k0.m19196G("Format exceeds selected codec's capabilities [%s, %s]", C4165a.m18865e(c4165a), str));
            }
            this.f24253V = c4394d;
            this.f24247S = f14;
            this.f24241P = c4165a;
            this.f24255W = m20687q0(str);
            this.f24257X = m20633r0(str, (C4165a) C4176a.m19074e(this.f24241P));
            this.f24259Y = m20638w0(str);
            this.f24261Z = m20640y0(str);
            this.f24266u0 = m20635t0(str);
            this.f24268v0 = m20636u0(str);
            this.f24270w0 = m20634s0(str);
            this.f24272x0 = m20639x0(str, (C4165a) C4176a.m19074e(this.f24241P));
            this.f24212A0 = m20637v0(c4394d) || mo20667O0();
            if (((InterfaceC4393c) C4176a.m19074e(this.f24239O)).mo20761e()) {
                this.f24232K0 = true;
                this.f24234L0 = 1;
                this.f24274y0 = this.f24255W != 0;
            }
            if (getState() == 2) {
                this.f24214B0 = m19952R().elapsedRealtime() + 1000;
            }
            this.f24260Y0.f23725a++;
            mo19806k1(str, aVarMo19791S0, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
        } catch (Throwable th4) {
            C4187f0.m19146c();
            throw th4;
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC4370j2
    /* renamed from: a */
    public final int mo785a(C4165a c4165a) throws ExoPlaybackException {
        try {
            return mo19788N1(this.f24267v, c4165a);
        } catch (MediaCodecUtil.DecoderQueryException e14) {
            throw this.m19950P(e14, c4165a, 4002);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: a0 */
    public void mo19794a0(boolean z14, boolean z15) throws ExoPlaybackException {
        this.f24260Y0 = new C4336e();
    }

    /* renamed from: a1 */
    public final boolean m20678a1() throws ExoPlaybackException {
        boolean z14 = false;
        C4176a.m19076g(this.f24229J == null);
        DrmSession drmSession = this.f24225H;
        String str = ((C4165a) C4176a.m19074e(this.f24221F)).f22776l;
        InterfaceC42990b interfaceC42990bMo19997o = drmSession.mo19997o();
        if (C53707r.f215165d && (interfaceC42990bMo19997o instanceof C53707r)) {
            int state = drmSession.getState();
            if (state == 1) {
                DrmSession.DrmSessionException drmSessionException = (DrmSession.DrmSessionException) C4176a.m19074e(drmSession.mo19995l());
                throw m19950P(drmSessionException, this.f24221F, drmSessionException.f23692d);
            }
            if (state != 4) {
                return false;
            }
        }
        if (interfaceC42990bMo19997o == null) {
            return drmSession.mo19995l() != null;
        }
        if (interfaceC42990bMo19997o instanceof C53707r) {
            C53707r c53707r = (C53707r) interfaceC42990bMo19997o;
            try {
                MediaCrypto mediaCrypto = new MediaCrypto(c53707r.f215166a, c53707r.f215167b);
                this.f24229J = mediaCrypto;
                if (!c53707r.f215168c && mediaCrypto.requiresSecureDecoderComponent((String) C4176a.m19078i(str))) {
                    z14 = true;
                }
                this.f24231K = z14;
            } catch (MediaCryptoException e14) {
                throw m19950P(e14, this.f24221F, 6006);
            }
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: b */
    public boolean mo786b() {
        return this.f24252U0;
    }

    /* renamed from: b1 */
    public final boolean m20679b1() {
        return this.f24226H0;
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: c0 */
    public void mo787c0(long j14, boolean z14) throws ExoPlaybackException {
        this.f24250T0 = false;
        this.f24252U0 = false;
        this.f24256W0 = false;
        if (this.f24226H0) {
            this.f24213B.mo19539m();
            this.f24211A.mo19539m();
            this.f24228I0 = false;
            this.f24219E.m19821d();
        } else {
            m20657I0();
        }
        if (this.f24262Z0.f24286d.m19122l() > 0) {
            this.f24254V0 = true;
        }
        this.f24262Z0.f24286d.m19114c();
        this.f24217D.clear();
    }

    /* renamed from: c1 */
    public final boolean m20680c1(C4165a c4165a) {
        return this.f24227I == null && mo19787M1(c4165a);
    }

    /* renamed from: d1 */
    public final boolean m20681d1(long j14, long j15) {
        if (j15 >= j14) {
            return false;
        }
        C4165a c4165a = this.f24223G;
        return (c4165a != null && Objects.equals(c4165a.f22776l, "audio/opus") && C6074h0.m26982g(j14, j15)) ? false : true;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: f */
    public void mo788f(long j14, long j15) throws ExoPlaybackException {
        boolean z14 = false;
        if (this.f24256W0) {
            this.f24256W0 = false;
            m20690t1();
        }
        ExoPlaybackException exoPlaybackException = this.f24258X0;
        if (exoPlaybackException != null) {
            this.f24258X0 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.f24252U0) {
                mo19816z1();
                return;
            }
            if (this.f24221F != null || m20692w1(2)) {
                m20682h1();
                if (this.f24226H0) {
                    C4187f0.m19144a("bypassRender");
                    while (m20685o0(j14, j15)) {
                    }
                    C4187f0.m19146c();
                } else if (this.f24239O != null) {
                    long jElapsedRealtime = m19952R().elapsedRealtime();
                    C4187f0.m19144a("drainAndFeed");
                    while (m20649E0(j14, j15) && m20660J1(jElapsedRealtime)) {
                    }
                    while (m20653G0() && m20660J1(jElapsedRealtime)) {
                    }
                    C4187f0.m19146c();
                } else {
                    this.f24260Y0.f23728d += m19969m0(j14);
                    m20692w1(1);
                }
                this.f24260Y0.m20136c();
            }
        } catch (IllegalStateException e14) {
            if (!m20630e1(e14)) {
                throw e14;
            }
            mo19805j1(e14);
            if (C4197k0.f23020a >= 21 && m20632g1(e14)) {
                z14 = true;
            }
            if (z14) {
                m20694y1();
            }
            throw m19951Q(mo20695z0(e14, m20666N0()), this.f24221F, z14, 4003);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: f0 */
    public void mo19801f0() {
        try {
            m20641A0();
            m20694y1();
        } finally {
            m20658I1(null);
        }
    }

    /* renamed from: h1 */
    public final void m20682h1() throws ExoPlaybackException {
        C4165a c4165a;
        if (this.f24239O != null || this.f24226H0 || (c4165a = this.f24221F) == null) {
            return;
        }
        if (m20680c1(c4165a)) {
            m20676Y0(this.f24221F);
            return;
        }
        m20650E1(this.f24227I);
        if (this.f24225H == null || m20678a1()) {
            try {
                m20683i1(this.f24229J, this.f24231K);
            } catch (DecoderInitializationException e14) {
                throw m19950P(e14, this.f24221F, 4001);
            }
        }
        MediaCrypto mediaCrypto = this.f24229J;
        if (mediaCrypto == null || this.f24239O != null) {
            return;
        }
        mediaCrypto.release();
        this.f24229J = null;
        this.f24231K = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0034, code lost:
    
        if (r4 >= r0) goto L14;
     */
    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: i0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo789i0(androidx.media3.common.C4165a[] r13, long r14, long r16, androidx.media3.exoplayer.source.InterfaceC4434l.b r18) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            r12 = this;
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$b r13 = r12.f24262Z0
            long r0 = r13.f24285c
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 != 0) goto L1e
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$b r4 = new androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$b
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r7 = r14
            r9 = r16
            r4.<init>(r5, r7, r9)
            r12.m20652F1(r4)
            return
        L1e:
            java.util.ArrayDeque<androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$b> r13 = r12.f24217D
            boolean r13 = r13.isEmpty()
            if (r13 == 0) goto L52
            long r0 = r12.f24246R0
            int r13 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r13 == 0) goto L36
            long r4 = r12.f24263a1
            int r13 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r13 == 0) goto L52
            int r13 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r13 < 0) goto L52
        L36:
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$b r5 = new androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$b
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r12.m20652F1(r5)
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$b r13 = r12.f24262Z0
            long r13 = r13.f24285c
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 == 0) goto L51
            r12.mo19813q1()
        L51:
            return
        L52:
            java.util.ArrayDeque<androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$b> r13 = r12.f24217D
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$b r5 = new androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$b
            long r6 = r12.f24246R0
            r8 = r14
            r10 = r16
            r5.<init>(r6, r8, r10)
            r13.add(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.MediaCodecRenderer.mo789i0(androidx.media3.common.a[], long, long, androidx.media3.exoplayer.source.l$b):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0056 A[SYNTHETIC] */
    /* renamed from: i1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m20683i1(android.media.MediaCrypto r10, boolean r11) throws java.lang.Exception {
        /*
            r9 = this;
            androidx.media3.common.a r0 = r9.f24221F
            java.lang.Object r0 = androidx.media3.common.util.C4176a.m19074e(r0)
            androidx.media3.common.a r0 = (androidx.media3.common.C4165a) r0
            java.util.ArrayDeque<androidx.media3.exoplayer.mediacodec.d> r1 = r9.f24249T
            r2 = 0
            if (r1 != 0) goto L40
            java.util.List r1 = r9.m20661K0(r11)     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException -> L20
            java.util.ArrayDeque r3 = new java.util.ArrayDeque     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException -> L20
            r3.<init>()     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException -> L20
            r9.f24249T = r3     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException -> L20
            boolean r4 = r9.f24269w     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException -> L20
            if (r4 == 0) goto L22
            r3.addAll(r1)     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException -> L20
            goto L34
        L20:
            r9 = move-exception
            goto L37
        L22:
            boolean r3 = r1.isEmpty()     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException -> L20
            if (r3 != 0) goto L34
            java.util.ArrayDeque<androidx.media3.exoplayer.mediacodec.d> r3 = r9.f24249T     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException -> L20
            r4 = 0
            java.lang.Object r1 = r1.get(r4)     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException -> L20
            androidx.media3.exoplayer.mediacodec.d r1 = (androidx.media3.exoplayer.mediacodec.C4394d) r1     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException -> L20
            r3.add(r1)     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException -> L20
        L34:
            r9.f24251U = r2     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil.DecoderQueryException -> L20
            goto L40
        L37:
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException r10 = new androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException
            r1 = -49998(0xffffffffffff3cb2, float:NaN)
            r10.<init>(r0, r9, r11, r1)
            throw r10
        L40:
            java.util.ArrayDeque<androidx.media3.exoplayer.mediacodec.d> r1 = r9.f24249T
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto Lc0
            java.util.ArrayDeque<androidx.media3.exoplayer.mediacodec.d> r1 = r9.f24249T
            java.lang.Object r1 = androidx.media3.common.util.C4176a.m19074e(r1)
            java.util.ArrayDeque r1 = (java.util.ArrayDeque) r1
            java.lang.Object r3 = r1.peekFirst()
            androidx.media3.exoplayer.mediacodec.d r3 = (androidx.media3.exoplayer.mediacodec.C4394d) r3
        L56:
            androidx.media3.exoplayer.mediacodec.c r4 = r9.f24239O
            if (r4 != 0) goto Lbd
            java.lang.Object r4 = r1.peekFirst()
            androidx.media3.exoplayer.mediacodec.d r4 = (androidx.media3.exoplayer.mediacodec.C4394d) r4
            java.lang.Object r4 = androidx.media3.common.util.C4176a.m19074e(r4)
            androidx.media3.exoplayer.mediacodec.d r4 = (androidx.media3.exoplayer.mediacodec.C4394d) r4
            boolean r5 = r9.mo20662K1(r4)
            if (r5 != 0) goto L6d
            return
        L6d:
            r9.m20677Z0(r4, r10)     // Catch: java.lang.Exception -> L71
            goto L56
        L71:
            r5 = move-exception
            java.lang.String r6 = "MediaCodecRenderer"
            if (r4 != r3) goto L86
            java.lang.String r5 = "Preferred decoder instantiation failed. Sleeping for 50ms then retrying."
            androidx.media3.common.util.C4203p.m19342h(r6, r5)     // Catch: java.lang.Exception -> L84
            r7 = 50
            java.lang.Thread.sleep(r7)     // Catch: java.lang.Exception -> L84
            r9.m20677Z0(r4, r10)     // Catch: java.lang.Exception -> L84
            goto L56
        L84:
            r5 = move-exception
            goto L87
        L86:
            throw r5     // Catch: java.lang.Exception -> L84
        L87:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r8 = "Failed to initialize decoder: "
            r7.append(r8)
            r7.append(r4)
            java.lang.String r7 = r7.toString()
            androidx.media3.common.util.C4203p.m19343i(r6, r7, r5)
            r1.removeFirst()
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException r6 = new androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException
            r6.<init>(r0, r5, r11, r4)
            r9.mo19805j1(r6)
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException r4 = r9.f24251U
            if (r4 != 0) goto Lad
            r9.f24251U = r6
            goto Lb3
        Lad:
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException r4 = androidx.media3.exoplayer.mediacodec.MediaCodecRenderer.DecoderInitializationException.m20696a(r4, r6)
            r9.f24251U = r4
        Lb3:
            boolean r4 = r1.isEmpty()
            if (r4 != 0) goto Lba
            goto L56
        Lba:
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException r9 = r9.f24251U
            throw r9
        Lbd:
            r9.f24249T = r2
            return
        Lc0:
            androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException r9 = new androidx.media3.exoplayer.mediacodec.MediaCodecRenderer$DecoderInitializationException
            r10 = -49999(0xffffffffffff3cb1, float:NaN)
            r9.<init>(r0, r2, r11, r10)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.MediaCodecRenderer.m20683i1(android.media.MediaCrypto, boolean):void");
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    public boolean isReady() {
        if (this.f24221F == null) {
            return false;
        }
        if (m19959Y() || m20674W0()) {
            return true;
        }
        return this.f24214B0 != -9223372036854775807L && m19952R().elapsedRealtime() < this.f24214B0;
    }

    /* renamed from: j1 */
    public abstract void mo19805j1(Exception exc);

    /* renamed from: k1 */
    public abstract void mo19806k1(String str, InterfaceC4393c.a aVar, long j14, long j15);

    /* renamed from: l1 */
    public abstract void mo19807l1(String str);

    /* JADX WARN: Removed duplicated region for block: B:39:0x008f  */
    /* renamed from: m1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public androidx.media3.exoplayer.C4340f mo19809m1(androidx.media3.exoplayer.C4350h1 r12) throws androidx.media3.exoplayer.ExoPlaybackException {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.MediaCodecRenderer.mo19809m1(androidx.media3.exoplayer.h1):androidx.media3.exoplayer.f");
    }

    /* renamed from: n0 */
    public final void m20684n0() throws ExoPlaybackException {
        C4176a.m19076g(!this.f24250T0);
        C4350h1 c4350h1M19954T = m19954T();
        this.f24211A.mo19539m();
        do {
            this.f24211A.mo19539m();
            int iM19967k0 = m19967k0(c4350h1M19954T, this.f24211A, 0);
            if (iM19967k0 == -5) {
                mo19809m1(c4350h1M19954T);
                return;
            }
            if (iM19967k0 == -4) {
                if (!this.f24211A.m135584t()) {
                    if (this.f24254V0) {
                        C4165a c4165a = (C4165a) C4176a.m19074e(this.f24221F);
                        this.f24223G = c4165a;
                        if (Objects.equals(c4165a.f22776l, "audio/opus") && !this.f24223G.f22778n.isEmpty()) {
                            this.f24223G = ((C4165a) C4176a.m19074e(this.f24223G)).m18866a().m18914R(C6074h0.m26981f(this.f24223G.f22778n.get(0))).m18904H();
                        }
                        mo19810n1(this.f24223G, null);
                        this.f24254V0 = false;
                    }
                    this.f24211A.m19536A();
                    C4165a c4165a2 = this.f24223G;
                    if (c4165a2 != null && Objects.equals(c4165a2.f22776l, "audio/opus")) {
                        if (this.f24211A.m135582r()) {
                            DecoderInputBuffer decoderInputBuffer = this.f24211A;
                            decoderInputBuffer.f23223e = this.f24223G;
                            mo19792V0(decoderInputBuffer);
                        }
                        if (C6074h0.m26982g(m19956V(), this.f24211A.f23227i)) {
                            this.f24219E.m19818a(this.f24211A, ((C4165a) C4176a.m19074e(this.f24223G)).f22778n);
                        }
                    }
                    if (!m20675X0()) {
                        break;
                    }
                } else {
                    this.f24250T0 = true;
                    return;
                }
            } else {
                if (iM19967k0 != -3) {
                    throw new IllegalStateException();
                }
                return;
            }
        } while (this.f24213B.m198248E(this.f24211A));
        this.f24228I0 = true;
    }

    /* renamed from: n1 */
    public abstract void mo19810n1(C4165a c4165a, MediaFormat mediaFormat) throws ExoPlaybackException;

    /* renamed from: o0 */
    public final boolean m20685o0(long j14, long j15) throws ExoPlaybackException {
        boolean z14;
        C4176a.m19076g(!this.f24252U0);
        if (this.f24213B.m198253J()) {
            C63670g c63670g = this.f24213B;
            z14 = false;
            if (!mo19814u1(j14, j15, null, c63670g.f23225g, this.f24218D0, 0, c63670g.m198252I(), this.f24213B.m198250G(), m20681d1(m19956V(), this.f24213B.m198251H()), this.f24213B.m135584t(), (C4165a) C4176a.m19074e(this.f24223G))) {
                return false;
            }
            mo20686p1(this.f24213B.m198251H());
            this.f24213B.mo19539m();
        } else {
            z14 = false;
        }
        if (this.f24250T0) {
            this.f24252U0 = true;
            return z14;
        }
        if (this.f24228I0) {
            C4176a.m19076g(this.f24213B.m198248E(this.f24211A));
            this.f24228I0 = z14;
        }
        if (this.f24230J0) {
            if (this.f24213B.m198253J()) {
                return true;
            }
            m20641A0();
            this.f24230J0 = z14;
            m20682h1();
            if (!this.f24226H0) {
                return z14;
            }
        }
        m20684n0();
        if (this.f24213B.m198253J()) {
            this.f24213B.m19536A();
        }
        if (this.f24213B.m198253J() || this.f24250T0 || this.f24230J0) {
            return true;
        }
        return z14;
    }

    /* renamed from: p0 */
    public abstract C4340f mo19812p0(C4394d c4394d, C4165a c4165a, C4165a c4165a2);

    /* renamed from: p1 */
    public void mo20686p1(long j14) {
        this.f24263a1 = j14;
        while (!this.f24217D.isEmpty() && j14 >= this.f24217D.peek().f24283a) {
            m20652F1((C4384b) C4176a.m19074e(this.f24217D.poll()));
            mo19813q1();
        }
    }

    /* renamed from: q0 */
    public final int m20687q0(String str) {
        int i14 = C4197k0.f23020a;
        if (i14 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = C4197k0.f23023d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i14 >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
            return 0;
        }
        String str3 = C4197k0.f23021b;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    @TargetApi(ConnectionResult.API_DISABLED)
    /* renamed from: t1 */
    public final void m20690t1() throws MediaCryptoException, ExoPlaybackException {
        int i14 = this.f24238N0;
        if (i14 == 1) {
            m20655H0();
            return;
        }
        if (i14 == 2) {
            m20655H0();
            m20670Q1();
        } else if (i14 == 3) {
            m20693x1();
        } else {
            this.f24252U0 = true;
            mo19816z1();
        }
    }

    /* renamed from: u1 */
    public abstract boolean mo19814u1(long j14, long j15, InterfaceC4393c interfaceC4393c, ByteBuffer byteBuffer, int i14, int i15, int i16, long j16, boolean z14, boolean z15, C4165a c4165a) throws ExoPlaybackException;

    /* renamed from: v1 */
    public final void m20691v1() {
        this.f24244Q0 = true;
        MediaFormat mediaFormatMo20766j = ((InterfaceC4393c) C4176a.m19074e(this.f24239O)).mo20766j();
        if (this.f24255W != 0 && mediaFormatMo20766j.getInteger(OTUXParamsKeys.OT_UX_WIDTH) == 32 && mediaFormatMo20766j.getInteger(OTUXParamsKeys.OT_UX_HEIGHT) == 32) {
            this.f24276z0 = true;
            return;
        }
        if (this.f24272x0) {
            mediaFormatMo20766j.setInteger("channel-count", 1);
        }
        this.f24243Q = mediaFormatMo20766j;
        this.f24245R = true;
    }

    /* renamed from: w1 */
    public final boolean m20692w1(int i14) throws MediaCryptoException, ExoPlaybackException {
        C4350h1 c4350h1M19954T = m19954T();
        this.f24273y.mo19539m();
        int iM19967k0 = m19967k0(c4350h1M19954T, this.f24273y, i14 | 4);
        if (iM19967k0 == -5) {
            mo19809m1(c4350h1M19954T);
            return true;
        }
        if (iM19967k0 != -4 || !this.f24273y.m135584t()) {
            return false;
        }
        this.f24250T0 = true;
        m20690t1();
        return false;
    }

    /* renamed from: x1 */
    public final void m20693x1() throws ExoPlaybackException {
        m20694y1();
        m20682h1();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: y1 */
    public void m20694y1() {
        try {
            InterfaceC4393c interfaceC4393c = this.f24239O;
            if (interfaceC4393c != null) {
                interfaceC4393c.release();
                this.f24260Y0.f23726b++;
                mo19807l1(((C4394d) C4176a.m19074e(this.f24253V)).f24311a);
            }
            this.f24239O = null;
            try {
                MediaCrypto mediaCrypto = this.f24229J;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
            }
        } catch (Throwable th4) {
            this.f24239O = null;
            try {
                MediaCrypto mediaCrypto2 = this.f24229J;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th4;
            } finally {
            }
        }
    }

    /* renamed from: z0 */
    public MediaCodecDecoderException mo20695z0(Throwable th4, C4394d c4394d) {
        return new MediaCodecDecoderException(th4, c4394d);
    }

    public static class DecoderInitializationException extends Exception {

        /* renamed from: d */
        public final String f24277d;

        /* renamed from: e */
        public final boolean f24278e;

        /* renamed from: f */
        public final C4394d f24279f;

        /* renamed from: g */
        public final String f24280g;

        /* renamed from: h */
        public final DecoderInitializationException f24281h;

        public DecoderInitializationException(C4165a c4165a, Throwable th4, boolean z14, int i14) {
            this("Decoder init failed: [" + i14 + "], " + c4165a, th4, c4165a.f22776l, z14, null, m20697b(i14), null);
        }

        /* renamed from: b */
        public static String m20697b(int i14) {
            return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i14 < 0 ? "neg_" : "") + Math.abs(i14);
        }

        /* renamed from: d */
        public static String m20698d(Throwable th4) {
            if (th4 instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th4).getDiagnosticInfo();
            }
            return null;
        }

        /* renamed from: c */
        public final DecoderInitializationException m20699c(DecoderInitializationException decoderInitializationException) {
            return new DecoderInitializationException(getMessage(), getCause(), this.f24277d, this.f24278e, this.f24279f, this.f24280g, decoderInitializationException);
        }

        public DecoderInitializationException(C4165a c4165a, Throwable th4, boolean z14, C4394d c4394d) {
            this("Decoder init failed: " + c4394d.f24311a + ", " + c4165a, th4, c4165a.f22776l, z14, c4394d, C4197k0.f23020a >= 21 ? m20698d(th4) : null, null);
        }

        public DecoderInitializationException(String str, Throwable th4, String str2, boolean z14, C4394d c4394d, String str3, DecoderInitializationException decoderInitializationException) {
            super(str, th4);
            this.f24277d = str2;
            this.f24278e = z14;
            this.f24279f = c4394d;
            this.f24280g = str3;
            this.f24281h = decoderInitializationException;
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: g0 */
    public void mo19803g0() {
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: h0 */
    public void mo19804h0() {
    }

    /* renamed from: q1 */
    public void mo19813q1() {
    }

    /* renamed from: z1 */
    public void mo19816z1() throws ExoPlaybackException {
    }

    /* renamed from: o1 */
    public void mo19811o1(long j14) {
    }

    /* renamed from: r1 */
    public void mo20688r1(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
    }

    /* renamed from: s1 */
    public void mo20689s1(C4165a c4165a) throws ExoPlaybackException {
    }
}
