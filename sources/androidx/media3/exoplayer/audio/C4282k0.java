package androidx.media3.exoplayer.audio;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4206s;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.C4340f;
import androidx.media3.exoplayer.C4350h1;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.InterfaceC4366i2;
import androidx.media3.exoplayer.InterfaceC4370j2;
import androidx.media3.exoplayer.InterfaceC4377l1;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.audio.InterfaceC4297v;
import androidx.media3.exoplayer.mediacodec.C4394d;
import androidx.media3.exoplayer.mediacodec.InterfaceC4393c;
import androidx.media3.exoplayer.mediacodec.InterfaceC4395e;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.List;
import java.util.Objects;
import nm3.AbstractC55507l0;
import p037b6.C6092q0;
import p200e5.C24001d;
import p200e5.C24005f;
import p200e5.C24025v;
import p200e5.C24026w;

/* compiled from: MediaCodecAudioRenderer.java */
/* renamed from: androidx.media3.exoplayer.audio.k0 */
/* loaded from: classes.dex */
public class C4282k0 extends MediaCodecRenderer implements InterfaceC4377l1 {

    /* renamed from: d1 */
    public final Context f23451d1;

    /* renamed from: e1 */
    public final InterfaceC4297v.a f23452e1;

    /* renamed from: f1 */
    public final AudioSink f23453f1;

    /* renamed from: g1 */
    public int f23454g1;

    /* renamed from: h1 */
    public boolean f23455h1;

    /* renamed from: i1 */
    public boolean f23456i1;

    /* renamed from: j1 */
    public C4165a f23457j1;

    /* renamed from: k1 */
    public C4165a f23458k1;

    /* renamed from: l1 */
    public long f23459l1;

    /* renamed from: m1 */
    public boolean f23460m1;

    /* renamed from: n1 */
    public boolean f23461n1;

    /* renamed from: o1 */
    public InterfaceC4366i2.a f23462o1;

    /* renamed from: p1 */
    public boolean f23463p1;

    /* compiled from: MediaCodecAudioRenderer.java */
    /* renamed from: androidx.media3.exoplayer.audio.k0$b */
    public static final class b {
        /* renamed from: a */
        public static void m19817a(AudioSink audioSink, Object obj) {
            audioSink.setPreferredDevice((AudioDeviceInfo) obj);
        }
    }

    /* compiled from: MediaCodecAudioRenderer.java */
    /* renamed from: androidx.media3.exoplayer.audio.k0$c */
    public final class c implements AudioSink.InterfaceC4247b {
        public c() {
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.InterfaceC4247b
        /* renamed from: a */
        public void mo19626a(AudioSink.C4246a c4246a) {
            C4282k0.this.f23452e1.m19874o(c4246a);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.InterfaceC4247b
        /* renamed from: b */
        public void mo19627b(AudioSink.C4246a c4246a) {
            C4282k0.this.f23452e1.m19875p(c4246a);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.InterfaceC4247b
        /* renamed from: c */
        public void mo19628c(Exception exc) {
            C4203p.m19338d("MediaCodecAudioRenderer", "Audio sink error", exc);
            C4282k0.this.f23452e1.m19873n(exc);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.InterfaceC4247b
        /* renamed from: d */
        public void mo19629d(long j14) {
            C4282k0.this.f23452e1.m19881v(j14);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.InterfaceC4247b
        /* renamed from: e */
        public void mo19630e() {
            C4282k0.this.f23463p1 = true;
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.InterfaceC4247b
        /* renamed from: f */
        public void mo19631f(int i14, long j14, long j15) {
            C4282k0.this.f23452e1.m19883x(i14, j14, j15);
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.InterfaceC4247b
        /* renamed from: g */
        public void mo19632g() {
            C4282k0.this.m19962e0();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.InterfaceC4247b
        /* renamed from: h */
        public void mo19633h() {
            if (C4282k0.this.f23462o1 != null) {
                C4282k0.this.f23462o1.mo20342a();
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.InterfaceC4247b
        /* renamed from: i */
        public void mo19634i() {
            C4282k0.this.m19800e2();
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.InterfaceC4247b
        /* renamed from: j */
        public void mo19635j() {
            if (C4282k0.this.f23462o1 != null) {
                C4282k0.this.f23462o1.mo20343b();
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioSink.InterfaceC4247b
        public void onSkipSilenceEnabledChanged(boolean z14) {
            C4282k0.this.f23452e1.m19882w(z14);
        }
    }

    public C4282k0(Context context, InterfaceC4393c.b bVar, InterfaceC4395e interfaceC4395e, boolean z14, Handler handler, InterfaceC4297v interfaceC4297v, AudioSink audioSink) {
        super(1, bVar, interfaceC4395e, z14, 44100.0f);
        this.f23451d1 = context.getApplicationContext();
        this.f23453f1 = audioSink;
        this.f23452e1 = new InterfaceC4297v.a(handler, interfaceC4297v);
        audioSink.mo19609j(new c());
    }

    /* renamed from: W1 */
    public static boolean m19781W1(String str) {
        if (C4197k0.f23020a >= 24 || !"OMX.SEC.aac.dec".equals(str) || !"samsung".equals(C4197k0.f23022c)) {
            return false;
        }
        String str2 = C4197k0.f23021b;
        return str2.startsWith("zeroflte") || str2.startsWith("herolte") || str2.startsWith("heroqlte");
    }

    /* renamed from: X1 */
    public static boolean m19782X1(String str) {
        return str.equals("OMX.google.opus.decoder") || str.equals("c2.android.opus.decoder") || str.equals("OMX.google.vorbis.decoder") || str.equals("c2.android.vorbis.decoder");
    }

    /* renamed from: Y1 */
    public static boolean m19783Y1() {
        if (C4197k0.f23020a != 23) {
            return false;
        }
        String str = C4197k0.f23023d;
        return "ZTE B2017G".equals(str) || "AXON 7 mini".equals(str);
    }

    /* renamed from: a2 */
    private int m19784a2(C4394d c4394d, C4165a c4165a) {
        int i14;
        if (!"OMX.google.raw.decoder".equals(c4394d.f24311a) || (i14 = C4197k0.f23020a) >= 24 || (i14 == 23 && C4197k0.m19209M0(this.f23451d1))) {
            return c4165a.f22777m;
        }
        return -1;
    }

    /* renamed from: c2 */
    public static List<C4394d> m19785c2(InterfaceC4395e interfaceC4395e, C4165a c4165a, boolean z14, AudioSink audioSink) throws MediaCodecUtil.DecoderQueryException {
        C4394d c4394dM20740x;
        return c4165a.f22776l == null ? AbstractC55507l0.m172888A() : (!audioSink.mo19600a(c4165a) || (c4394dM20740x = MediaCodecUtil.m20740x()) == null) ? MediaCodecUtil.m20738v(interfaceC4395e, c4165a, z14, false) : AbstractC55507l0.m172889B(c4394dM20740x);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4377l1
    /* renamed from: L */
    public long mo19786L() {
        if (getState() == 2) {
            m19802f2();
        }
        return this.f23459l1;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: M1 */
    public boolean mo19787M1(C4165a c4165a) {
        if (m19953S().f24180a != 0) {
            int iM19793Z1 = m19793Z1(c4165a);
            if ((iM19793Z1 & 512) != 0) {
                if (m19953S().f24180a == 2 || (iM19793Z1 & 1024) != 0) {
                    return true;
                }
                if (c4165a.f22757B == 0 && c4165a.f22758C == 0) {
                    return true;
                }
            }
        }
        return this.f23453f1.mo19600a(c4165a);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: N1 */
    public int mo19788N1(InterfaceC4395e interfaceC4395e, C4165a c4165a) throws MediaCodecUtil.DecoderQueryException {
        int i14;
        boolean z14;
        if (!C24025v.m70763o(c4165a.f22776l)) {
            return InterfaceC4370j2.m20567h(0);
        }
        int i15 = C4197k0.f23020a >= 21 ? 32 : 0;
        boolean z15 = true;
        boolean z16 = c4165a.f22763H != 0;
        boolean zM20629O1 = MediaCodecRenderer.m20629O1(c4165a);
        int i16 = 8;
        if (!zM20629O1 || (z16 && MediaCodecUtil.m20740x() == null)) {
            i14 = 0;
        } else {
            int iM19793Z1 = m19793Z1(c4165a);
            if (this.f23453f1.mo19600a(c4165a)) {
                return InterfaceC4370j2.m20568k(4, 8, i15, iM19793Z1);
            }
            i14 = iM19793Z1;
        }
        if ("audio/raw".equals(c4165a.f22776l) && !this.f23453f1.mo19600a(c4165a)) {
            return InterfaceC4370j2.m20567h(1);
        }
        if (!this.f23453f1.mo19600a(C4197k0.m19267k0(2, c4165a.f22789y, c4165a.f22790z))) {
            return InterfaceC4370j2.m20567h(1);
        }
        List<C4394d> listM19785c2 = m19785c2(interfaceC4395e, c4165a, false, this.f23453f1);
        if (listM19785c2.isEmpty()) {
            return InterfaceC4370j2.m20567h(1);
        }
        if (!zM20629O1) {
            return InterfaceC4370j2.m20567h(2);
        }
        C4394d c4394d = listM19785c2.get(0);
        boolean zM20805n = c4394d.m20805n(c4165a);
        if (zM20805n) {
            z14 = true;
            z15 = zM20805n;
        } else {
            for (int i17 = 1; i17 < listM19785c2.size(); i17++) {
                C4394d c4394d2 = listM19785c2.get(i17);
                if (c4394d2.m20805n(c4165a)) {
                    z14 = false;
                    c4394d = c4394d2;
                    break;
                }
            }
            z14 = true;
            z15 = zM20805n;
        }
        int i18 = z15 ? 4 : 3;
        if (z15 && c4394d.m20808q(c4165a)) {
            i16 = 16;
        }
        return InterfaceC4370j2.m20571r(i18, i16, i15, c4394d.f24318h ? 64 : 0, z14 ? 128 : 0, i14);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: P0 */
    public float mo19789P0(float f14, C4165a c4165a, C4165a[] c4165aArr) {
        int iMax = -1;
        for (C4165a c4165a2 : c4165aArr) {
            int i14 = c4165a2.f22790z;
            if (i14 != -1) {
                iMax = Math.max(iMax, i14);
            }
        }
        if (iMax == -1) {
            return -1.0f;
        }
        return iMax * f14;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: R0 */
    public List<C4394d> mo19790R0(InterfaceC4395e interfaceC4395e, C4165a c4165a, boolean z14) throws MediaCodecUtil.DecoderQueryException {
        return MediaCodecUtil.m20739w(m19785c2(interfaceC4395e, c4165a, z14, this.f23453f1), c4165a);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: S0 */
    public InterfaceC4393c.a mo19791S0(C4394d c4394d, C4165a c4165a, MediaCrypto mediaCrypto, float f14) {
        this.f23454g1 = m19795b2(c4394d, c4165a, m19958X());
        this.f23455h1 = m19781W1(c4394d.f24311a);
        this.f23456i1 = m19782X1(c4394d.f24311a);
        MediaFormat mediaFormatM19798d2 = m19798d2(c4165a, c4394d.f24313c, this.f23454g1, f14);
        this.f23458k1 = (!"audio/raw".equals(c4394d.f24312b) || "audio/raw".equals(c4165a.f22776l)) ? null : c4165a;
        return InterfaceC4393c.a.m20779a(c4394d, mediaFormatM19798d2, c4165a, mediaCrypto);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: V0 */
    public void mo19792V0(DecoderInputBuffer decoderInputBuffer) {
        C4165a c4165a;
        if (C4197k0.f23020a < 29 || (c4165a = decoderInputBuffer.f23223e) == null || !Objects.equals(c4165a.f22776l, "audio/opus") || !m20679b1()) {
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) C4176a.m19074e(decoderInputBuffer.f23228j);
        int i14 = ((C4165a) C4176a.m19074e(decoderInputBuffer.f23223e)).f22757B;
        if (byteBuffer.remaining() == 8) {
            this.f23453f1.mo19621v(i14, (int) ((byteBuffer.order(ByteOrder.LITTLE_ENDIAN).getLong() * 48000) / 1000000000));
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: Z */
    public void mo784Z() {
        this.f23461n1 = true;
        this.f23457j1 = null;
        try {
            this.f23453f1.flush();
            try {
                super.mo784Z();
            } finally {
            }
        } catch (Throwable th4) {
            try {
                super.mo784Z();
                throw th4;
            } finally {
            }
        }
    }

    /* renamed from: Z1 */
    public final int m19793Z1(C4165a c4165a) {
        C4277i c4277iMo19615p = this.f23453f1.mo19615p(c4165a);
        if (!c4277iMo19615p.f23426a) {
            return 0;
        }
        int i14 = c4277iMo19615p.f23427b ? 1536 : 512;
        return c4277iMo19615p.f23428c ? i14 | 2048 : i14;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: a0 */
    public void mo19794a0(boolean z14, boolean z15) throws ExoPlaybackException {
        super.mo19794a0(z14, z15);
        this.f23452e1.m19879t(this.f24260Y0);
        if (m19953S().f24181b) {
            this.f23453f1.mo19613n();
        } else {
            this.f23453f1.mo19611l();
        }
        this.f23453f1.mo19625z(m19957W());
        this.f23453f1.mo19606g(m19952R());
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: b */
    public boolean mo786b() {
        return super.mo786b() && this.f23453f1.mo19601b();
    }

    /* renamed from: b2 */
    public int m19795b2(C4394d c4394d, C4165a c4165a, C4165a[] c4165aArr) {
        int iM19784a2 = m19784a2(c4394d, c4165a);
        if (c4165aArr.length == 1) {
            return iM19784a2;
        }
        for (C4165a c4165a2 : c4165aArr) {
            if (c4394d.m20799e(c4165a, c4165a2).f23765d != 0) {
                iM19784a2 = Math.max(iM19784a2, m19784a2(c4394d, c4165a2));
            }
        }
        return iM19784a2;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: c0 */
    public void mo787c0(long j14, boolean z14) throws ExoPlaybackException {
        super.mo787c0(j14, z14);
        this.f23453f1.flush();
        this.f23459l1 = j14;
        this.f23463p1 = false;
        this.f23460m1 = true;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4377l1
    /* renamed from: d */
    public void mo19796d(C24026w c24026w) {
        this.f23453f1.mo19603d(c24026w);
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: d0 */
    public void mo19797d0() {
        this.f23453f1.release();
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: d2 */
    public MediaFormat m19798d2(C4165a c4165a, String str, int i14, float f14) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("channel-count", c4165a.f22789y);
        mediaFormat.setInteger("sample-rate", c4165a.f22790z);
        C4206s.m19358e(mediaFormat, c4165a.f22778n);
        C4206s.m19357d(mediaFormat, "max-input-size", i14);
        int i15 = C4197k0.f23020a;
        if (i15 >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f14 != -1.0f && !m19783Y1()) {
                mediaFormat.setFloat("operating-rate", f14);
            }
        }
        if (i15 <= 28 && "audio/ac4".equals(c4165a.f22776l)) {
            mediaFormat.setInteger("ac4-is-sync", 1);
        }
        if (i15 >= 24 && this.f23453f1.mo19614o(C4197k0.m19267k0(4, c4165a.f22789y, c4165a.f22790z)) == 2) {
            mediaFormat.setInteger("pcm-encoding", 4);
        }
        if (i15 >= 32) {
            mediaFormat.setInteger("max-output-channel-count", 99);
        }
        return mediaFormat;
    }

    @Override // androidx.media3.exoplayer.InterfaceC4377l1
    /* renamed from: e */
    public C24026w mo19799e() {
        return this.f23453f1.mo19604e();
    }

    /* renamed from: e2 */
    public void m19800e2() {
        this.f23460m1 = true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: f0 */
    public void mo19801f0() {
        this.f23463p1 = false;
        try {
            super.mo19801f0();
        } finally {
            if (this.f23461n1) {
                this.f23461n1 = false;
                this.f23453f1.reset();
            }
        }
    }

    /* renamed from: f2 */
    public final void m19802f2() {
        long jMo19622w = this.f23453f1.mo19622w(mo786b());
        if (jMo19622w != Long.MIN_VALUE) {
            if (!this.f23460m1) {
                jMo19622w = Math.max(this.f23459l1, jMo19622w);
            }
            this.f23459l1 = jMo19622w;
            this.f23460m1 = false;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: g0 */
    public void mo19803g0() {
        super.mo19803g0();
        this.f23453f1.mo19605f();
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2, androidx.media3.exoplayer.InterfaceC4370j2
    public String getName() {
        return "MediaCodecAudioRenderer";
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: h0 */
    public void mo19804h0() {
        m19802f2();
        this.f23453f1.mo19602c();
        super.mo19804h0();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.InterfaceC4366i2
    public boolean isReady() {
        return this.f23453f1.mo19616q() || super.isReady();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: j1 */
    public void mo19805j1(Exception exc) {
        C4203p.m19338d("MediaCodecAudioRenderer", "Audio codec error", exc);
        this.f23452e1.m19872m(exc);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: k1 */
    public void mo19806k1(String str, InterfaceC4393c.a aVar, long j14, long j15) {
        this.f23452e1.m19876q(str, j14, j15);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: l1 */
    public void mo19807l1(String str) {
        this.f23452e1.m19877r(str);
    }

    @Override // androidx.media3.exoplayer.InterfaceC4377l1
    /* renamed from: m */
    public boolean mo19808m() {
        boolean z14 = this.f23463p1;
        this.f23463p1 = false;
        return z14;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: m1 */
    public C4340f mo19809m1(C4350h1 c4350h1) throws ExoPlaybackException {
        C4165a c4165a = (C4165a) C4176a.m19074e(c4350h1.f23928b);
        this.f23457j1 = c4165a;
        C4340f c4340fMo19809m1 = super.mo19809m1(c4350h1);
        this.f23452e1.m19880u(c4165a, c4340fMo19809m1);
        return c4340fMo19809m1;
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d, androidx.media3.exoplayer.C4347g2.b
    /* renamed from: n */
    public void mo790n(int i14, Object obj) throws ExoPlaybackException {
        if (i14 == 2) {
            this.f23453f1.mo19607h(((Float) C4176a.m19074e(obj)).floatValue());
            return;
        }
        if (i14 == 3) {
            this.f23453f1.mo19619t((C24001d) C4176a.m19074e((C24001d) obj));
            return;
        }
        if (i14 == 6) {
            this.f23453f1.mo19608i((C24005f) C4176a.m19074e((C24005f) obj));
            return;
        }
        switch (i14) {
            case 9:
                this.f23453f1.mo19599A(((Boolean) C4176a.m19074e(obj)).booleanValue());
                break;
            case 10:
                this.f23453f1.mo19617r(((Integer) C4176a.m19074e(obj)).intValue());
                break;
            case 11:
                this.f23462o1 = (InterfaceC4366i2.a) obj;
                break;
            case 12:
                if (C4197k0.f23020a >= 23) {
                    b.m19817a(this.f23453f1, obj);
                    break;
                }
                break;
            default:
                super.mo790n(i14, obj);
                break;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: n1 */
    public void mo19810n1(C4165a c4165a, MediaFormat mediaFormat) throws ExoPlaybackException {
        int i14;
        C4165a c4165a2 = this.f23458k1;
        int[] iArrM27037a = null;
        if (c4165a2 != null) {
            c4165a = c4165a2;
        } else if (m20663L0() != null) {
            C4176a.m19074e(mediaFormat);
            C4165a c4165aM18904H = new C4165a.b().m18931i0("audio/raw").m18925c0("audio/raw".equals(c4165a.f22776l) ? c4165a.f22756A : (C4197k0.f23020a < 24 || !mediaFormat.containsKey("pcm-encoding")) ? mediaFormat.containsKey("v-bits-per-sample") ? C4197k0.m19264j0(mediaFormat.getInteger("v-bits-per-sample")) : 2 : mediaFormat.getInteger("pcm-encoding")).m18914R(c4165a.f22757B).m18915S(c4165a.f22758C).m18924b0(c4165a.f22774j).m18919W(c4165a.f22765a).m18921Y(c4165a.f22766b).m18922Z(c4165a.f22767c).m18933k0(c4165a.f22768d).m18929g0(c4165a.f22769e).m18907K(mediaFormat.getInteger("channel-count")).m18932j0(mediaFormat.getInteger("sample-rate")).m18904H();
            if (this.f23455h1 && c4165aM18904H.f22789y == 6 && (i14 = c4165a.f22789y) < 6) {
                iArrM27037a = new int[i14];
                for (int i15 = 0; i15 < c4165a.f22789y; i15++) {
                    iArrM27037a[i15] = i15;
                }
            } else if (this.f23456i1) {
                iArrM27037a = C6092q0.m27037a(c4165aM18904H.f22789y);
            }
            c4165a = c4165aM18904H;
        }
        try {
            if (C4197k0.f23020a >= 29) {
                if (!m20679b1() || m19953S().f24180a == 0) {
                    this.f23453f1.mo19610k(0);
                } else {
                    this.f23453f1.mo19610k(m19953S().f24180a);
                }
            }
            this.f23453f1.mo19612m(c4165a, 0, iArrM27037a);
        } catch (AudioSink.ConfigurationException e14) {
            throw m19950P(e14, e14.f23282d, 5001);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: o1 */
    public void mo19811o1(long j14) {
        this.f23453f1.m19623x(j14);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: p0 */
    public C4340f mo19812p0(C4394d c4394d, C4165a c4165a, C4165a c4165a2) {
        C4340f c4340fM20799e = c4394d.m20799e(c4165a, c4165a2);
        int i14 = c4340fM20799e.f23766e;
        if (m20680c1(c4165a2)) {
            i14 |= 32768;
        }
        if (m19784a2(c4394d, c4165a2) > this.f23454g1) {
            i14 |= 64;
        }
        int i15 = i14;
        return new C4340f(c4394d.f24311a, c4165a, c4165a2, i15 != 0 ? 0 : c4340fM20799e.f23765d, i15);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: q1 */
    public void mo19813q1() {
        super.mo19813q1();
        this.f23453f1.mo19624y();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: u1 */
    public boolean mo19814u1(long j14, long j15, InterfaceC4393c interfaceC4393c, ByteBuffer byteBuffer, int i14, int i15, int i16, long j16, boolean z14, boolean z15, C4165a c4165a) throws ExoPlaybackException {
        C4176a.m19074e(byteBuffer);
        if (this.f23458k1 != null && (i15 & 2) != 0) {
            ((InterfaceC4393c) C4176a.m19074e(interfaceC4393c)).mo20764h(i14, false);
            return true;
        }
        if (z14) {
            if (interfaceC4393c != null) {
                interfaceC4393c.mo20764h(i14, false);
            }
            this.f24260Y0.f23730f += i16;
            this.f23453f1.mo19624y();
            return true;
        }
        try {
            if (!this.f23453f1.mo19618s(byteBuffer, j16, i16)) {
                return false;
            }
            if (interfaceC4393c != null) {
                interfaceC4393c.mo20764h(i14, false);
            }
            this.f24260Y0.f23729e += i16;
            return true;
        } catch (AudioSink.InitializationException e14) {
            throw m19951Q(e14, this.f23457j1, e14.f23284e, 5001);
        } catch (AudioSink.WriteException e15) {
            throw m19951Q(e15, c4165a, e15.f23289e, (!m20679b1() || m19953S().f24180a == 0) ? 5002 : 5003);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: z1 */
    public void mo19816z1() throws ExoPlaybackException {
        try {
            this.f23453f1.mo19620u();
        } catch (AudioSink.WriteException e14) {
            throw m19951Q(e14, e14.f23290f, e14.f23289e, m20679b1() ? 5003 : 5002);
        }
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d, androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: x */
    public InterfaceC4377l1 mo19815x() {
        return this;
    }
}
