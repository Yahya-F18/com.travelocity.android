package androidx.media3.exoplayer.video;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4177a0;
import androidx.media3.common.util.C4187f0;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import androidx.media3.common.util.C4206s;
import androidx.media3.common.util.InterfaceC4182d;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.C4336e;
import androidx.media3.exoplayer.C4340f;
import androidx.media3.exoplayer.C4350h1;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.InterfaceC4370j2;
import androidx.media3.exoplayer.mediacodec.C4394d;
import androidx.media3.exoplayer.mediacodec.InterfaceC4393c;
import androidx.media3.exoplayer.mediacodec.InterfaceC4395e;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import androidx.media3.exoplayer.video.C4471a;
import androidx.media3.exoplayer.video.C4473c;
import androidx.media3.exoplayer.video.InterfaceC4475e;
import androidx.media3.exoplayer.video.VideoSink;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import com.google.android.gms.common.Scopes;
import com.google.common.util.concurrent.C19208p;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.nio.ByteBuffer;
import java.util.List;
import nm3.AbstractC55507l0;
import org.joda.time.DateTimeConstants;
import p200e5.C24012i0;
import p200e5.C24025v;
import p200e5.InterfaceC24018o;
import p800z5.InterfaceC86850i;

/* compiled from: MediaCodecVideoRenderer.java */
/* renamed from: androidx.media3.exoplayer.video.b */
/* loaded from: classes.dex */
public class C4472b extends MediaCodecRenderer implements C4473c.b {

    /* renamed from: I1 */
    public static final int[] f24911I1 = {1920, Constants.DEFAULT_MAX_OFFER_COUNT, DateTimeConstants.MINUTES_PER_DAY, 1280, 960, 854, 640, 540, 480};

    /* renamed from: J1 */
    public static boolean f24912J1;

    /* renamed from: K1 */
    public static boolean f24913K1;

    /* renamed from: A1 */
    public C24012i0 f24914A1;

    /* renamed from: B1 */
    public boolean f24915B1;

    /* renamed from: C1 */
    public boolean f24916C1;

    /* renamed from: D1 */
    public boolean f24917D1;

    /* renamed from: E1 */
    public int f24918E1;

    /* renamed from: F1 */
    public d f24919F1;

    /* renamed from: G1 */
    public InterfaceC86850i f24920G1;

    /* renamed from: H1 */
    public VideoSink f24921H1;

    /* renamed from: d1 */
    public final Context f24922d1;

    /* renamed from: e1 */
    public final InterfaceC4476f f24923e1;

    /* renamed from: f1 */
    public final InterfaceC4475e.a f24924f1;

    /* renamed from: g1 */
    public final int f24925g1;

    /* renamed from: h1 */
    public final boolean f24926h1;

    /* renamed from: i1 */
    public final C4473c f24927i1;

    /* renamed from: j1 */
    public final C4473c.a f24928j1;

    /* renamed from: k1 */
    public c f24929k1;

    /* renamed from: l1 */
    public boolean f24930l1;

    /* renamed from: m1 */
    public boolean f24931m1;

    /* renamed from: n1 */
    public Surface f24932n1;

    /* renamed from: o1 */
    public C4177a0 f24933o1;

    /* renamed from: p1 */
    public PlaceholderSurface f24934p1;

    /* renamed from: q1 */
    public boolean f24935q1;

    /* renamed from: r1 */
    public int f24936r1;

    /* renamed from: s1 */
    public long f24937s1;

    /* renamed from: t1 */
    public int f24938t1;

    /* renamed from: u1 */
    public int f24939u1;

    /* renamed from: v1 */
    public int f24940v1;

    /* renamed from: w1 */
    public long f24941w1;

    /* renamed from: x1 */
    public int f24942x1;

    /* renamed from: y1 */
    public long f24943y1;

    /* renamed from: z1 */
    public C24012i0 f24944z1;

    /* compiled from: MediaCodecVideoRenderer.java */
    /* renamed from: androidx.media3.exoplayer.video.b$b */
    public static final class b {
        /* renamed from: a */
        public static boolean m21515a(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService(LayoutGridElement.JSON_PROPERTY_DISPLAY);
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display != null && display.isHdr()) {
                for (int i14 : display.getHdrCapabilities().getSupportedHdrTypes()) {
                    if (i14 == 1) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    /* compiled from: MediaCodecVideoRenderer.java */
    /* renamed from: androidx.media3.exoplayer.video.b$c */
    public static final class c {

        /* renamed from: a */
        public final int f24946a;

        /* renamed from: b */
        public final int f24947b;

        /* renamed from: c */
        public final int f24948c;

        public c(int i14, int i15, int i16) {
            this.f24946a = i14;
            this.f24947b = i15;
            this.f24948c = i16;
        }
    }

    /* compiled from: MediaCodecVideoRenderer.java */
    /* renamed from: androidx.media3.exoplayer.video.b$d */
    public final class d implements InterfaceC4393c.c, Handler.Callback {

        /* renamed from: d */
        public final Handler f24949d;

        public d(InterfaceC4393c interfaceC4393c) {
            Handler handlerM19186B = C4197k0.m19186B(this);
            this.f24949d = handlerM19186B;
            interfaceC4393c.mo20765i(this, handlerM19186B);
        }

        @Override // androidx.media3.exoplayer.mediacodec.InterfaceC4393c.c
        /* renamed from: a */
        public void mo20781a(InterfaceC4393c interfaceC4393c, long j14, long j15) {
            if (C4197k0.f23020a >= 30) {
                m21516b(j14);
            } else {
                this.f24949d.sendMessageAtFrontOfQueue(Message.obtain(this.f24949d, 0, (int) (j14 >> 32), (int) j14));
            }
        }

        /* renamed from: b */
        public final void m21516b(long j14) {
            C4472b c4472b = C4472b.this;
            if (this != c4472b.f24919F1 || c4472b.m20663L0() == null) {
                return;
            }
            if (j14 == Long.MAX_VALUE) {
                C4472b.this.m21512x2();
                return;
            }
            try {
                C4472b.this.m21511w2(j14);
            } catch (ExoPlaybackException e14) {
                C4472b.this.m20656H1(e14);
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            m21516b(C4197k0.m19298u1(message.arg1, message.arg2));
            return true;
        }
    }

    public C4472b(Context context, InterfaceC4393c.b bVar, InterfaceC4395e interfaceC4395e, long j14, boolean z14, Handler handler, InterfaceC4475e interfaceC4475e, int i14) {
        this(context, bVar, interfaceC4395e, j14, z14, handler, interfaceC4475e, i14, 30.0f);
    }

    /* renamed from: D2 */
    public static void m21463D2(InterfaceC4393c interfaceC4393c, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        interfaceC4393c.mo20757a(bundle);
    }

    /* renamed from: X1 */
    public static boolean m21469X1() {
        return C4197k0.f23020a >= 21;
    }

    /* renamed from: Z1 */
    public static void m21470Z1(MediaFormat mediaFormat, int i14) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i14);
    }

    /* renamed from: a2 */
    public static boolean m21471a2() {
        return "NVIDIA".equals(C4197k0.f23022c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0110  */
    /* renamed from: c2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m21472c2() {
        /*
            Method dump skipped, instructions count: 3182
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.video.C4472b.m21472c2():boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0045  */
    /* renamed from: d2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m21473d2(androidx.media3.exoplayer.mediacodec.C4394d r9, androidx.media3.common.C4165a r10) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.video.C4472b.m21473d2(androidx.media3.exoplayer.mediacodec.d, androidx.media3.common.a):int");
    }

    /* renamed from: e2 */
    public static Point m21474e2(C4394d c4394d, C4165a c4165a) {
        int i14 = c4165a.f22782r;
        int i15 = c4165a.f22781q;
        boolean z14 = i14 > i15;
        int i16 = z14 ? i14 : i15;
        if (z14) {
            i14 = i15;
        }
        float f14 = i14 / i16;
        for (int i17 : f24911I1) {
            int i18 = (int) (i17 * f14);
            if (i17 <= i16 || i18 <= i14) {
                break;
            }
            if (C4197k0.f23020a >= 21) {
                int i19 = z14 ? i18 : i17;
                if (!z14) {
                    i17 = i18;
                }
                Point pointM20798b = c4394d.m20798b(i19, i17);
                float f15 = c4165a.f22783s;
                if (pointM20798b != null && c4394d.m20809v(pointM20798b.x, pointM20798b.y, f15)) {
                    return pointM20798b;
                }
            } else {
                try {
                    int iM19266k = C4197k0.m19266k(i17, 16) * 16;
                    int iM19266k2 = C4197k0.m19266k(i18, 16) * 16;
                    if (iM19266k * iM19266k2 <= MediaCodecUtil.m20712L()) {
                        int i24 = z14 ? iM19266k2 : iM19266k;
                        if (!z14) {
                            iM19266k = iM19266k2;
                        }
                        return new Point(i24, iM19266k);
                    }
                } catch (MediaCodecUtil.DecoderQueryException unused) {
                }
            }
        }
        return null;
    }

    /* renamed from: g2 */
    public static List<C4394d> m21475g2(Context context, InterfaceC4395e interfaceC4395e, C4165a c4165a, boolean z14, boolean z15) throws MediaCodecUtil.DecoderQueryException {
        String str = c4165a.f22776l;
        if (str == null) {
            return AbstractC55507l0.m172888A();
        }
        if (C4197k0.f23020a >= 26 && "video/dolby-vision".equals(str) && !b.m21515a(context)) {
            List<C4394d> listM20730n = MediaCodecUtil.m20730n(interfaceC4395e, c4165a, z14, z15);
            if (!listM20730n.isEmpty()) {
                return listM20730n;
            }
        }
        return MediaCodecUtil.m20738v(interfaceC4395e, c4165a, z14, z15);
    }

    /* renamed from: h2 */
    public static int m21476h2(C4394d c4394d, C4165a c4165a) {
        if (c4165a.f22777m == -1) {
            return m21473d2(c4394d, c4165a);
        }
        int size = c4165a.f22778n.size();
        int length = 0;
        for (int i14 = 0; i14 < size; i14++) {
            length += c4165a.f22778n.get(i14).length;
        }
        return c4165a.f22777m + length;
    }

    /* renamed from: i2 */
    public static int m21477i2(int i14, int i15) {
        return (i14 * 3) / (i15 * 2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: A1 */
    public void mo20642A1() {
        super.mo20642A1();
        this.f24940v1 = 0;
    }

    /* renamed from: A2 */
    public void m21478A2(InterfaceC4393c interfaceC4393c, int i14, long j14) {
        C4187f0.m19144a("releaseOutputBuffer");
        interfaceC4393c.mo20764h(i14, true);
        C4187f0.m19146c();
        this.f24260Y0.f23729e++;
        this.f24939u1 = 0;
        if (this.f24921H1 == null) {
            m21501o2(this.f24944z1);
            m21499m2();
        }
    }

    /* renamed from: B2 */
    public final void m21479B2(InterfaceC4393c interfaceC4393c, int i14, long j14, long j15) {
        if (C4197k0.f23020a >= 21) {
            m21480C2(interfaceC4393c, i14, j14, j15);
        } else {
            m21478A2(interfaceC4393c, i14, j14);
        }
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: C */
    public void mo20549C() {
        this.f24927i1.m21517a();
    }

    /* renamed from: C2 */
    public void m21480C2(InterfaceC4393c interfaceC4393c, int i14, long j14, long j15) {
        C4187f0.m19144a("releaseOutputBuffer");
        interfaceC4393c.mo20762f(i14, j15);
        C4187f0.m19146c();
        this.f24260Y0.f23729e++;
        this.f24939u1 = 0;
        if (this.f24921H1 == null) {
            m21501o2(this.f24944z1);
            m21499m2();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.media3.exoplayer.d, androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.video.b] */
    /* JADX WARN: Type inference failed for: r6v10, types: [android.view.Surface] */
    /* renamed from: E2 */
    public final void m21481E2(Object obj) throws ExoPlaybackException {
        PlaceholderSurface placeholderSurfaceM21406c = obj instanceof Surface ? (Surface) obj : null;
        if (placeholderSurfaceM21406c == null) {
            PlaceholderSurface placeholderSurface = this.f24934p1;
            if (placeholderSurface != null) {
                placeholderSurfaceM21406c = placeholderSurface;
            } else {
                C4394d c4394dM20666N0 = m20666N0();
                if (c4394dM20666N0 != null && m21489L2(c4394dM20666N0)) {
                    placeholderSurfaceM21406c = PlaceholderSurface.m21406c(this.f24922d1, c4394dM20666N0.f24317g);
                    this.f24934p1 = placeholderSurfaceM21406c;
                }
            }
        }
        if (this.f24932n1 == placeholderSurfaceM21406c) {
            if (placeholderSurfaceM21406c == null || placeholderSurfaceM21406c == this.f24934p1) {
                return;
            }
            m21505r2();
            m21504q2();
            return;
        }
        this.f24932n1 = placeholderSurfaceM21406c;
        this.f24927i1.m21533q(placeholderSurfaceM21406c);
        this.f24935q1 = false;
        int state = getState();
        InterfaceC4393c interfaceC4393cM20663L0 = m20663L0();
        if (interfaceC4393cM20663L0 != null && !this.f24923e1.isInitialized()) {
            if (C4197k0.f23020a < 23 || placeholderSurfaceM21406c == null || this.f24930l1) {
                m20694y1();
                m20682h1();
            } else {
                m21482F2(interfaceC4393cM20663L0, placeholderSurfaceM21406c);
            }
        }
        if (placeholderSurfaceM21406c == null || placeholderSurfaceM21406c == this.f24934p1) {
            this.f24914A1 = null;
            if (this.f24923e1.isInitialized()) {
                this.f24923e1.mo21446k();
            }
        } else {
            m21505r2();
            if (state == 2) {
                this.f24927i1.m21521e();
            }
            if (this.f24923e1.isInitialized()) {
                this.f24923e1.mo21441f(placeholderSurfaceM21406c, C4177a0.f22967c);
            }
        }
        m21507t2();
    }

    /* renamed from: F2 */
    public void m21482F2(InterfaceC4393c interfaceC4393c, Surface surface) {
        interfaceC4393c.mo20768l(surface);
    }

    /* renamed from: G2 */
    public void m21483G2(List<InterfaceC24018o> list) {
        this.f24923e1.mo21445j(list);
        this.f24915B1 = true;
    }

    /* renamed from: H2 */
    public boolean m21484H2(long j14, long j15, boolean z14) {
        return j14 < -500000 && !z14;
    }

    @Override // androidx.media3.exoplayer.video.C4473c.b
    /* renamed from: I */
    public boolean mo21485I(long j14, long j15, long j16, boolean z14, boolean z15) throws ExoPlaybackException {
        return m21484H2(j14, j16, z14) && m21497k2(j15, z15);
    }

    /* renamed from: I2 */
    public boolean m21486I2(long j14, long j15, boolean z14) {
        return j14 < -30000 && !z14;
    }

    /* renamed from: J2 */
    public boolean m21487J2(long j14, long j15) {
        return j14 < -30000 && j15 > 100000;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: K1 */
    public boolean mo20662K1(C4394d c4394d) {
        return this.f24932n1 != null || m21489L2(c4394d);
    }

    /* renamed from: K2 */
    public boolean m21488K2() {
        return true;
    }

    /* renamed from: L2 */
    public final boolean m21489L2(C4394d c4394d) {
        if (C4197k0.f23020a < 23 || this.f24917D1 || m21493Y1(c4394d.f24311a)) {
            return false;
        }
        return !c4394d.f24317g || PlaceholderSurface.m21405b(this.f24922d1);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: M */
    public void mo20550M(float f14, float f15) throws ExoPlaybackException {
        super.mo20550M(f14, f15);
        this.f24927i1.m21534r(f14);
        VideoSink videoSink = this.f24921H1;
        if (videoSink != null) {
            videoSink.mo21420h(f14);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: M0 */
    public int mo20665M0(DecoderInputBuffer decoderInputBuffer) {
        return (C4197k0.f23020a < 34 || !this.f24917D1 || decoderInputBuffer.f23227i >= m19956V()) ? 0 : 32;
    }

    /* renamed from: M2 */
    public void m21490M2(InterfaceC4393c interfaceC4393c, int i14, long j14) {
        C4187f0.m19144a("skipVideoBuffer");
        interfaceC4393c.mo20764h(i14, false);
        C4187f0.m19146c();
        this.f24260Y0.f23730f++;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: N1 */
    public int mo19788N1(InterfaceC4395e interfaceC4395e, C4165a c4165a) throws MediaCodecUtil.DecoderQueryException {
        boolean z14;
        int i14 = 0;
        if (!C24025v.m70766r(c4165a.f22776l)) {
            return InterfaceC4370j2.m20567h(0);
        }
        boolean z15 = c4165a.f22779o != null;
        List<C4394d> listM21475g2 = m21475g2(this.f24922d1, interfaceC4395e, c4165a, z15, false);
        if (z15 && listM21475g2.isEmpty()) {
            listM21475g2 = m21475g2(this.f24922d1, interfaceC4395e, c4165a, false, false);
        }
        if (listM21475g2.isEmpty()) {
            return InterfaceC4370j2.m20567h(1);
        }
        if (!MediaCodecRenderer.m20629O1(c4165a)) {
            return InterfaceC4370j2.m20567h(2);
        }
        C4394d c4394d = listM21475g2.get(0);
        boolean zM20805n = c4394d.m20805n(c4165a);
        if (zM20805n) {
            z14 = true;
        } else {
            for (int i15 = 1; i15 < listM21475g2.size(); i15++) {
                C4394d c4394d2 = listM21475g2.get(i15);
                if (c4394d2.m20805n(c4165a)) {
                    z14 = false;
                    zM20805n = true;
                    c4394d = c4394d2;
                    break;
                }
            }
            z14 = true;
        }
        int i16 = zM20805n ? 4 : 3;
        int i17 = c4394d.m20808q(c4165a) ? 16 : 8;
        int i18 = c4394d.f24318h ? 64 : 0;
        int i19 = z14 ? 128 : 0;
        if (C4197k0.f23020a >= 26 && "video/dolby-vision".equals(c4165a.f22776l) && !b.m21515a(this.f24922d1)) {
            i19 = 256;
        }
        if (zM20805n) {
            List<C4394d> listM21475g22 = m21475g2(this.f24922d1, interfaceC4395e, c4165a, z15, true);
            if (!listM21475g22.isEmpty()) {
                C4394d c4394d3 = MediaCodecUtil.m20739w(listM21475g22, c4165a).get(0);
                if (c4394d3.m20805n(c4165a) && c4394d3.m20808q(c4165a)) {
                    i14 = 32;
                }
            }
        }
        return InterfaceC4370j2.m20565E(i16, i17, i14, i18, i19);
    }

    /* renamed from: N2 */
    public void m21491N2(int i14, int i15) {
        C4336e c4336e = this.f24260Y0;
        c4336e.f23732h += i14;
        int i16 = i14 + i15;
        c4336e.f23731g += i16;
        this.f24938t1 += i16;
        int i17 = this.f24939u1 + i16;
        this.f24939u1 = i17;
        c4336e.f23733i = Math.max(i17, c4336e.f23733i);
        int i18 = this.f24925g1;
        if (i18 <= 0 || this.f24938t1 < i18) {
            return;
        }
        m21498l2();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: O0 */
    public boolean mo20667O0() {
        return this.f24917D1 && C4197k0.f23020a < 23;
    }

    /* renamed from: O2 */
    public void m21492O2(long j14) {
        this.f24260Y0.m20134a(j14);
        this.f24941w1 += j14;
        this.f24942x1++;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: P0 */
    public float mo19789P0(float f14, C4165a c4165a, C4165a[] c4165aArr) {
        float fMax = -1.0f;
        for (C4165a c4165a2 : c4165aArr) {
            float f15 = c4165a2.f22783s;
            if (f15 != -1.0f) {
                fMax = Math.max(fMax, f15);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f14;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: R0 */
    public List<C4394d> mo19790R0(InterfaceC4395e interfaceC4395e, C4165a c4165a, boolean z14) throws MediaCodecUtil.DecoderQueryException {
        return MediaCodecUtil.m20739w(m21475g2(this.f24922d1, interfaceC4395e, c4165a, z14, this.f24917D1), c4165a);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    @TargetApi(17)
    /* renamed from: S0 */
    public InterfaceC4393c.a mo19791S0(C4394d c4394d, C4165a c4165a, MediaCrypto mediaCrypto, float f14) {
        PlaceholderSurface placeholderSurface = this.f24934p1;
        if (placeholderSurface != null && placeholderSurface.f24845d != c4394d.f24317g) {
            m21514z2();
        }
        String str = c4394d.f24313c;
        c cVarM21495f2 = m21495f2(c4394d, c4165a, m19958X());
        this.f24929k1 = cVarM21495f2;
        MediaFormat mediaFormatM21496j2 = m21496j2(c4165a, str, cVarM21495f2, f14, this.f24926h1, this.f24917D1 ? this.f24918E1 : 0);
        if (this.f24932n1 == null) {
            if (!m21489L2(c4394d)) {
                throw new IllegalStateException();
            }
            if (this.f24934p1 == null) {
                this.f24934p1 = PlaceholderSurface.m21406c(this.f24922d1, c4394d.f24317g);
            }
            this.f24932n1 = this.f24934p1;
        }
        m21506s2(mediaFormatM21496j2);
        VideoSink videoSink = this.f24921H1;
        return InterfaceC4393c.a.m20780b(c4394d, mediaFormatM21496j2, c4165a, videoSink != null ? videoSink.mo21415c() : this.f24932n1, mediaCrypto);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    @TargetApi(29)
    /* renamed from: V0 */
    public void mo19792V0(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        if (this.f24931m1) {
            ByteBuffer byteBuffer = (ByteBuffer) C4176a.m19074e(decoderInputBuffer.f23228j);
            if (byteBuffer.remaining() >= 7) {
                byte b14 = byteBuffer.get();
                short s14 = byteBuffer.getShort();
                short s15 = byteBuffer.getShort();
                byte b15 = byteBuffer.get();
                byte b16 = byteBuffer.get();
                byteBuffer.position(0);
                if (b14 == -75 && s14 == 60 && s15 == 1 && b15 == 4) {
                    if (b16 == 0 || b16 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        m21463D2((InterfaceC4393c) C4176a.m19074e(m20663L0()), bArr);
                    }
                }
            }
        }
    }

    /* renamed from: Y1 */
    public boolean m21493Y1(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (C4472b.class) {
            try {
                if (!f24912J1) {
                    f24913K1 = m21472c2();
                    f24912J1 = true;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return f24913K1;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: Z */
    public void mo784Z() {
        this.f24914A1 = null;
        this.f24927i1.m21523g();
        m21507t2();
        this.f24935q1 = false;
        this.f24919F1 = null;
        try {
            super.mo784Z();
        } finally {
            this.f24924f1.m21565m(this.f24260Y0);
            this.f24924f1.m21572t(C24012i0.f84496e);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: a0 */
    public void mo19794a0(boolean z14, boolean z15) throws ExoPlaybackException {
        super.mo19794a0(z14, z15);
        boolean z16 = m19953S().f24181b;
        C4176a.m19076g((z16 && this.f24918E1 == 0) ? false : true);
        if (this.f24917D1 != z16) {
            this.f24917D1 = z16;
            m20694y1();
        }
        this.f24924f1.m21567o(this.f24260Y0);
        this.f24927i1.m21524h(z15);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: b */
    public boolean mo786b() {
        if (!super.mo786b()) {
            return false;
        }
        VideoSink videoSink = this.f24921H1;
        return videoSink == null || videoSink.mo21414b();
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: b0 */
    public void mo19960b0() {
        super.mo19960b0();
        InterfaceC4182d interfaceC4182dM19952R = m19952R();
        this.f24927i1.m21531o(interfaceC4182dM19952R);
        this.f24923e1.mo21442g(interfaceC4182dM19952R);
    }

    /* renamed from: b2 */
    public void m21494b2(InterfaceC4393c interfaceC4393c, int i14, long j14) {
        C4187f0.m19144a("dropVideoBuffer");
        interfaceC4393c.mo20764h(i14, false);
        C4187f0.m19146c();
        m21491N2(0, 1);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: c0 */
    public void mo787c0(long j14, boolean z14) throws ExoPlaybackException {
        VideoSink videoSink = this.f24921H1;
        if (videoSink != null) {
            videoSink.flush();
        }
        super.mo787c0(j14, z14);
        if (this.f24923e1.isInitialized()) {
            this.f24923e1.mo21447l(m20672T0());
        }
        this.f24927i1.m21529m();
        if (z14) {
            this.f24927i1.m21521e();
        }
        m21507t2();
        this.f24939u1 = 0;
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: d0 */
    public void mo19797d0() {
        super.mo19797d0();
        if (this.f24923e1.isInitialized()) {
            this.f24923e1.release();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.InterfaceC4366i2
    /* renamed from: f */
    public void mo788f(long j14, long j15) throws ExoPlaybackException {
        super.mo788f(j14, j15);
        VideoSink videoSink = this.f24921H1;
        if (videoSink != null) {
            try {
                videoSink.mo21418f(j14, j15);
            } catch (VideoSink.VideoSinkException e14) {
                throw m19950P(e14, e14.f24870d, 7001);
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC4310d
    @TargetApi(17)
    /* renamed from: f0 */
    public void mo19801f0() {
        try {
            super.mo19801f0();
        } finally {
            this.f24916C1 = false;
            if (this.f24934p1 != null) {
                m21514z2();
            }
        }
    }

    /* renamed from: f2 */
    public c m21495f2(C4394d c4394d, C4165a c4165a, C4165a[] c4165aArr) {
        int iM21473d2;
        int iMax = c4165a.f22781q;
        int iMax2 = c4165a.f22782r;
        int iM21476h2 = m21476h2(c4394d, c4165a);
        if (c4165aArr.length == 1) {
            if (iM21476h2 != -1 && (iM21473d2 = m21473d2(c4394d, c4165a)) != -1) {
                iM21476h2 = Math.min((int) (iM21476h2 * 1.5f), iM21473d2);
            }
            return new c(iMax, iMax2, iM21476h2);
        }
        int length = c4165aArr.length;
        boolean z14 = false;
        for (int i14 = 0; i14 < length; i14++) {
            C4165a c4165aM18904H = c4165aArr[i14];
            if (c4165a.f22788x != null && c4165aM18904H.f22788x == null) {
                c4165aM18904H = c4165aM18904H.m18866a().m18909M(c4165a.f22788x).m18904H();
            }
            if (c4394d.m20799e(c4165a, c4165aM18904H).f23765d != 0) {
                int i15 = c4165aM18904H.f22781q;
                z14 |= i15 == -1 || c4165aM18904H.f22782r == -1;
                iMax = Math.max(iMax, i15);
                iMax2 = Math.max(iMax2, c4165aM18904H.f22782r);
                iM21476h2 = Math.max(iM21476h2, m21476h2(c4394d, c4165aM18904H));
            }
        }
        if (z14) {
            C4203p.m19342h("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointM21474e2 = m21474e2(c4394d, c4165a);
            if (pointM21474e2 != null) {
                iMax = Math.max(iMax, pointM21474e2.x);
                iMax2 = Math.max(iMax2, pointM21474e2.y);
                iM21476h2 = Math.max(iM21476h2, m21473d2(c4394d, c4165a.m18866a().m18938p0(iMax).m18917U(iMax2).m18904H()));
                C4203p.m19342h("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new c(iMax, iMax2, iM21476h2);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: g0 */
    public void mo19803g0() {
        super.mo19803g0();
        this.f24938t1 = 0;
        this.f24937s1 = m19952R().elapsedRealtime();
        this.f24941w1 = 0L;
        this.f24942x1 = 0;
        this.f24927i1.m21527k();
    }

    @Override // androidx.media3.exoplayer.InterfaceC4366i2, androidx.media3.exoplayer.InterfaceC4370j2
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.AbstractC4310d
    /* renamed from: h0 */
    public void mo19804h0() {
        m21498l2();
        m21500n2();
        this.f24927i1.m21528l();
        super.mo19804h0();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.InterfaceC4366i2
    public boolean isReady() {
        PlaceholderSurface placeholderSurface;
        VideoSink videoSink;
        boolean z14 = super.isReady() && ((videoSink = this.f24921H1) == null || videoSink.isReady());
        if (z14 && (((placeholderSurface = this.f24934p1) != null && this.f24932n1 == placeholderSurface) || m20663L0() == null || this.f24917D1)) {
            return true;
        }
        return this.f24927i1.m21520d(z14);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: j1 */
    public void mo19805j1(Exception exc) {
        C4203p.m19338d("MediaCodecVideoRenderer", "Video codec error", exc);
        this.f24924f1.m21571s(exc);
    }

    @SuppressLint({"InlinedApi"})
    @TargetApi(21)
    /* renamed from: j2 */
    public MediaFormat m21496j2(C4165a c4165a, String str, c cVar, float f14, boolean z14, int i14) {
        Pair<Integer, Integer> pairM20734r;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger(OTUXParamsKeys.OT_UX_WIDTH, c4165a.f22781q);
        mediaFormat.setInteger(OTUXParamsKeys.OT_UX_HEIGHT, c4165a.f22782r);
        C4206s.m19358e(mediaFormat, c4165a.f22778n);
        C4206s.m19356c(mediaFormat, "frame-rate", c4165a.f22783s);
        C4206s.m19357d(mediaFormat, "rotation-degrees", c4165a.f22784t);
        C4206s.m19355b(mediaFormat, c4165a.f22788x);
        if ("video/dolby-vision".equals(c4165a.f22776l) && (pairM20734r = MediaCodecUtil.m20734r(c4165a)) != null) {
            C4206s.m19357d(mediaFormat, Scopes.PROFILE, ((Integer) pairM20734r.first).intValue());
        }
        mediaFormat.setInteger("max-width", cVar.f24946a);
        mediaFormat.setInteger("max-height", cVar.f24947b);
        C4206s.m19357d(mediaFormat, "max-input-size", cVar.f24948c);
        if (C4197k0.f23020a >= 23) {
            mediaFormat.setInteger("priority", 0);
            if (f14 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f14);
            }
        }
        if (z14) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i14 != 0) {
            m21470Z1(mediaFormat, i14);
        }
        return mediaFormat;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: k1 */
    public void mo19806k1(String str, InterfaceC4393c.a aVar, long j14, long j15) {
        this.f24924f1.m21563k(str, j14, j15);
        this.f24930l1 = m21493Y1(str);
        this.f24931m1 = ((C4394d) C4176a.m19074e(m20666N0())).m20806o();
        if (C4197k0.f23020a < 23 || !this.f24917D1) {
            return;
        }
        this.f24919F1 = new d((InterfaceC4393c) C4176a.m19074e(m20663L0()));
    }

    /* renamed from: k2 */
    public boolean m21497k2(long j14, boolean z14) throws ExoPlaybackException {
        int iM19969m0 = m19969m0(j14);
        if (iM19969m0 == 0) {
            return false;
        }
        if (z14) {
            C4336e c4336e = this.f24260Y0;
            c4336e.f23728d += iM19969m0;
            c4336e.f23730f += this.f24940v1;
        } else {
            this.f24260Y0.f23734j++;
            m21491N2(iM19969m0, this.f24940v1);
        }
        m20657I0();
        VideoSink videoSink = this.f24921H1;
        if (videoSink != null) {
            videoSink.flush();
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: l1 */
    public void mo19807l1(String str) {
        this.f24924f1.m21564l(str);
    }

    /* renamed from: l2 */
    public final void m21498l2() {
        if (this.f24938t1 > 0) {
            long jElapsedRealtime = m19952R().elapsedRealtime();
            this.f24924f1.m21566n(this.f24938t1, jElapsedRealtime - this.f24937s1);
            this.f24938t1 = 0;
            this.f24937s1 = jElapsedRealtime;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: m1 */
    public C4340f mo19809m1(C4350h1 c4350h1) throws ExoPlaybackException {
        C4340f c4340fMo19809m1 = super.mo19809m1(c4350h1);
        this.f24924f1.m21568p((C4165a) C4176a.m19074e(c4350h1.f23928b), c4340fMo19809m1);
        return c4340fMo19809m1;
    }

    /* renamed from: m2 */
    public final void m21499m2() {
        if (!this.f24927i1.m21525i() || this.f24932n1 == null) {
            return;
        }
        m21510v2();
    }

    @Override // androidx.media3.exoplayer.AbstractC4310d, androidx.media3.exoplayer.C4347g2.b
    /* renamed from: n */
    public void mo790n(int i14, Object obj) throws ExoPlaybackException {
        Surface surface;
        if (i14 == 1) {
            m21481E2(obj);
            return;
        }
        if (i14 == 7) {
            InterfaceC86850i interfaceC86850i = (InterfaceC86850i) C4176a.m19074e(obj);
            this.f24920G1 = interfaceC86850i;
            this.f24923e1.mo21437b(interfaceC86850i);
            return;
        }
        if (i14 == 10) {
            int iIntValue = ((Integer) C4176a.m19074e(obj)).intValue();
            if (this.f24918E1 != iIntValue) {
                this.f24918E1 = iIntValue;
                if (this.f24917D1) {
                    m20694y1();
                    return;
                }
                return;
            }
            return;
        }
        if (i14 == 4) {
            this.f24936r1 = ((Integer) C4176a.m19074e(obj)).intValue();
            InterfaceC4393c interfaceC4393cM20663L0 = m20663L0();
            if (interfaceC4393cM20663L0 != null) {
                interfaceC4393cM20663L0.mo20760d(this.f24936r1);
                return;
            }
            return;
        }
        if (i14 == 5) {
            this.f24927i1.m21530n(((Integer) C4176a.m19074e(obj)).intValue());
            return;
        }
        if (i14 == 13) {
            m21483G2((List) C4176a.m19074e(obj));
            return;
        }
        if (i14 != 14) {
            super.mo790n(i14, obj);
            return;
        }
        this.f24933o1 = (C4177a0) C4176a.m19074e(obj);
        if (!this.f24923e1.isInitialized() || ((C4177a0) C4176a.m19074e(this.f24933o1)).m19081b() == 0 || ((C4177a0) C4176a.m19074e(this.f24933o1)).m19080a() == 0 || (surface = this.f24932n1) == null) {
            return;
        }
        this.f24923e1.mo21441f(surface, (C4177a0) C4176a.m19074e(this.f24933o1));
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: n1 */
    public void mo19810n1(C4165a c4165a, MediaFormat mediaFormat) {
        int integer;
        int integer2;
        InterfaceC4393c interfaceC4393cM20663L0 = m20663L0();
        if (interfaceC4393cM20663L0 != null) {
            interfaceC4393cM20663L0.mo20760d(this.f24936r1);
        }
        int i14 = 0;
        if (this.f24917D1) {
            integer = c4165a.f22781q;
            integer2 = c4165a.f22782r;
        } else {
            C4176a.m19074e(mediaFormat);
            boolean z14 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            integer = z14 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger(OTUXParamsKeys.OT_UX_WIDTH);
            integer2 = z14 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger(OTUXParamsKeys.OT_UX_HEIGHT);
        }
        float f14 = c4165a.f22785u;
        if (m21469X1()) {
            int i15 = c4165a.f22784t;
            if (i15 == 90 || i15 == 270) {
                f14 = 1.0f / f14;
                int i16 = integer2;
                integer2 = integer;
                integer = i16;
            }
        } else if (this.f24921H1 == null) {
            i14 = c4165a.f22784t;
        }
        this.f24944z1 = new C24012i0(integer, integer2, i14, f14);
        this.f24927i1.m21532p(c4165a.f22783s);
        if (this.f24921H1 == null || mediaFormat == null) {
            return;
        }
        m21513y2();
        ((VideoSink) C4176a.m19074e(this.f24921H1)).mo21417e(1, c4165a.m18866a().m18938p0(integer).m18917U(integer2).m18930h0(i14).m18927e0(f14).m18904H());
    }

    /* renamed from: n2 */
    public final void m21500n2() {
        int i14 = this.f24942x1;
        if (i14 != 0) {
            this.f24924f1.m21570r(this.f24941w1, i14);
            this.f24941w1 = 0L;
            this.f24942x1 = 0;
        }
    }

    /* renamed from: o2 */
    public final void m21501o2(C24012i0 c24012i0) {
        if (c24012i0.equals(C24012i0.f84496e) || c24012i0.equals(this.f24914A1)) {
            return;
        }
        this.f24914A1 = c24012i0;
        this.f24924f1.m21572t(c24012i0);
    }

    @Override // androidx.media3.exoplayer.video.C4473c.b
    /* renamed from: p */
    public boolean mo21502p(long j14, long j15) {
        return m21487J2(j14, j15);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: p0 */
    public C4340f mo19812p0(C4394d c4394d, C4165a c4165a, C4165a c4165a2) {
        C4340f c4340fM20799e = c4394d.m20799e(c4165a, c4165a2);
        int i14 = c4340fM20799e.f23766e;
        c cVar = (c) C4176a.m19074e(this.f24929k1);
        if (c4165a2.f22781q > cVar.f24946a || c4165a2.f22782r > cVar.f24947b) {
            i14 |= 256;
        }
        if (m21476h2(c4394d, c4165a2) > cVar.f24948c) {
            i14 |= 64;
        }
        int i15 = i14;
        return new C4340f(c4394d.f24311a, c4165a, c4165a2, i15 != 0 ? 0 : c4340fM20799e.f23765d, i15);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: p1 */
    public void mo20686p1(long j14) {
        super.mo20686p1(j14);
        if (this.f24917D1) {
            return;
        }
        this.f24940v1--;
    }

    /* renamed from: p2 */
    public final boolean m21503p2(InterfaceC4393c interfaceC4393c, int i14, long j14, C4165a c4165a) throws InterruptedException {
        long jM21542g = this.f24928j1.m21542g();
        long jM21541f = this.f24928j1.m21541f();
        if (C4197k0.f23020a >= 21) {
            if (m21488K2() && jM21542g == this.f24943y1) {
                m21490M2(interfaceC4393c, i14, j14);
            } else {
                m21509u2(j14, jM21542g, c4165a);
                m21480C2(interfaceC4393c, i14, j14, jM21542g);
                jM21542g = jM21542g;
            }
            m21492O2(jM21541f);
            this.f24943y1 = jM21542g;
            return true;
        }
        if (jM21541f >= 30000) {
            return false;
        }
        if (jM21541f > 11000) {
            try {
                Thread.sleep((jM21541f - ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY) / 1000);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return false;
            }
        }
        m21509u2(j14, jM21542g, c4165a);
        m21478A2(interfaceC4393c, i14, j14);
        m21492O2(jM21541f);
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: q1 */
    public void mo19813q1() {
        super.mo19813q1();
        this.f24927i1.m21526j();
        m21507t2();
        if (this.f24923e1.isInitialized()) {
            this.f24923e1.mo21447l(m20672T0());
        }
    }

    /* renamed from: q2 */
    public final void m21504q2() {
        Surface surface = this.f24932n1;
        if (surface == null || !this.f24935q1) {
            return;
        }
        this.f24924f1.m21569q(surface);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: r1 */
    public void mo20688r1(DecoderInputBuffer decoderInputBuffer) throws ExoPlaybackException {
        boolean z14 = this.f24917D1;
        if (!z14) {
            this.f24940v1++;
        }
        if (C4197k0.f23020a >= 23 || !z14) {
            return;
        }
        m21511w2(decoderInputBuffer.f23227i);
    }

    /* renamed from: r2 */
    public final void m21505r2() {
        C24012i0 c24012i0 = this.f24914A1;
        if (c24012i0 != null) {
            this.f24924f1.m21572t(c24012i0);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: s1 */
    public void mo20689s1(C4165a c4165a) throws ExoPlaybackException {
        C4177a0 c4177a0;
        if (this.f24915B1 && !this.f24916C1 && !this.f24923e1.isInitialized()) {
            try {
                this.f24923e1.mo21439d(c4165a);
                this.f24923e1.mo21447l(m20672T0());
                InterfaceC86850i interfaceC86850i = this.f24920G1;
                if (interfaceC86850i != null) {
                    this.f24923e1.mo21437b(interfaceC86850i);
                }
                Surface surface = this.f24932n1;
                if (surface != null && (c4177a0 = this.f24933o1) != null) {
                    this.f24923e1.mo21441f(surface, c4177a0);
                }
            } catch (VideoSink.VideoSinkException e14) {
                throw m19950P(e14, c4165a, 7000);
            }
        }
        if (this.f24921H1 == null && this.f24923e1.isInitialized()) {
            VideoSink videoSinkMo21443h = this.f24923e1.mo21443h();
            this.f24921H1 = videoSinkMo21443h;
            videoSinkMo21443h.mo21416d(new a(), C19208p.m52277a());
        }
        this.f24916C1 = true;
    }

    /* renamed from: s2 */
    public final void m21506s2(MediaFormat mediaFormat) {
        VideoSink videoSink = this.f24921H1;
        if (videoSink == null || videoSink.mo21419g()) {
            return;
        }
        mediaFormat.setInteger("allow-frame-drop", 0);
    }

    /* renamed from: t2 */
    public final void m21507t2() {
        InterfaceC4393c interfaceC4393cM20663L0;
        if (C4197k0.f23020a < 23 || !this.f24917D1 || (interfaceC4393cM20663L0 = m20663L0()) == null) {
            return;
        }
        this.f24919F1 = new d(interfaceC4393cM20663L0);
    }

    @Override // androidx.media3.exoplayer.video.C4473c.b
    /* renamed from: u */
    public boolean mo21508u(long j14, long j15, boolean z14) {
        return m21486I2(j14, j15, z14);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: u1 */
    public boolean mo19814u1(long j14, long j15, InterfaceC4393c interfaceC4393c, ByteBuffer byteBuffer, int i14, int i15, int i16, long j16, boolean z14, boolean z15, C4165a c4165a) throws ExoPlaybackException {
        C4176a.m19074e(interfaceC4393c);
        long jM20672T0 = j16 - m20672T0();
        int iM21519c = this.f24927i1.m21519c(j16, j14, j15, m20673U0(), z15, this.f24928j1);
        if (z14 && !z15) {
            m21490M2(interfaceC4393c, i14, jM20672T0);
            return true;
        }
        if (this.f24932n1 == this.f24934p1) {
            if (this.f24928j1.m21541f() >= 30000) {
                return false;
            }
            m21490M2(interfaceC4393c, i14, jM20672T0);
            m21492O2(this.f24928j1.m21541f());
            return true;
        }
        VideoSink videoSink = this.f24921H1;
        if (videoSink != null) {
            try {
                videoSink.mo21418f(j14, j15);
                long jMo21413a = this.f24921H1.mo21413a(jM20672T0, z15);
                if (jMo21413a == -9223372036854775807L) {
                    return false;
                }
                m21479B2(interfaceC4393c, i14, jM20672T0, jMo21413a);
                return true;
            } catch (VideoSink.VideoSinkException e14) {
                throw m19950P(e14, e14.f24870d, 7001);
            }
        }
        if (iM21519c == 0) {
            long jNanoTime = m19952R().nanoTime();
            m21509u2(jM20672T0, jNanoTime, c4165a);
            m21479B2(interfaceC4393c, i14, jM20672T0, jNanoTime);
            m21492O2(this.f24928j1.m21541f());
            return true;
        }
        if (iM21519c == 1) {
            return m21503p2((InterfaceC4393c) C4176a.m19078i(interfaceC4393c), i14, jM20672T0, c4165a);
        }
        if (iM21519c == 2) {
            m21494b2(interfaceC4393c, i14, jM20672T0);
            m21492O2(this.f24928j1.m21541f());
            return true;
        }
        if (iM21519c == 3) {
            m21490M2(interfaceC4393c, i14, jM20672T0);
            m21492O2(this.f24928j1.m21541f());
            return true;
        }
        if (iM21519c == 4 || iM21519c == 5) {
            return false;
        }
        throw new IllegalStateException(String.valueOf(iM21519c));
    }

    /* renamed from: u2 */
    public final void m21509u2(long j14, long j15, C4165a c4165a) {
        InterfaceC86850i interfaceC86850i = this.f24920G1;
        if (interfaceC86850i != null) {
            interfaceC86850i.mo820e(j14, j15, c4165a, m20669Q0());
        }
    }

    /* renamed from: v2 */
    public final void m21510v2() {
        this.f24924f1.m21569q(this.f24932n1);
        this.f24935q1 = true;
    }

    /* renamed from: w2 */
    public void m21511w2(long j14) throws ExoPlaybackException {
        m20671R1(j14);
        m21501o2(this.f24944z1);
        this.f24260Y0.f23729e++;
        m21499m2();
        mo20686p1(j14);
    }

    /* renamed from: x2 */
    public final void m21512x2() {
        m20654G1();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* renamed from: z0 */
    public MediaCodecDecoderException mo20695z0(Throwable th4, C4394d c4394d) {
        return new MediaCodecVideoDecoderException(th4, c4394d, this.f24932n1);
    }

    /* renamed from: z2 */
    public final void m21514z2() {
        Surface surface = this.f24932n1;
        PlaceholderSurface placeholderSurface = this.f24934p1;
        if (surface == placeholderSurface) {
            this.f24932n1 = null;
        }
        if (placeholderSurface != null) {
            placeholderSurface.release();
            this.f24934p1 = null;
        }
    }

    public C4472b(Context context, InterfaceC4393c.b bVar, InterfaceC4395e interfaceC4395e, long j14, boolean z14, Handler handler, InterfaceC4475e interfaceC4475e, int i14, float f14) {
        this(context, bVar, interfaceC4395e, j14, z14, handler, interfaceC4475e, i14, f14, null);
    }

    public C4472b(Context context, InterfaceC4393c.b bVar, InterfaceC4395e interfaceC4395e, long j14, boolean z14, Handler handler, InterfaceC4475e interfaceC4475e, int i14, float f14, InterfaceC4476f interfaceC4476f) {
        super(2, bVar, interfaceC4395e, z14, f14);
        this.f24925g1 = i14;
        Context applicationContext = context.getApplicationContext();
        this.f24922d1 = applicationContext;
        this.f24924f1 = new InterfaceC4475e.a(handler, interfaceC4475e);
        InterfaceC4476f interfaceC4476fM21454c = interfaceC4476f == null ? new C4471a.b(applicationContext).m21454c() : interfaceC4476f;
        if (interfaceC4476fM21454c.mo21438c() == null) {
            interfaceC4476fM21454c.mo21436a(new C4473c(applicationContext, this, j14));
        }
        this.f24923e1 = interfaceC4476fM21454c;
        this.f24927i1 = (C4473c) C4176a.m19078i(interfaceC4476fM21454c.mo21438c());
        this.f24928j1 = new C4473c.a();
        this.f24926h1 = m21471a2();
        this.f24936r1 = 1;
        this.f24944z1 = C24012i0.f84496e;
        this.f24918E1 = 0;
        this.f24914A1 = null;
    }

    /* renamed from: y2 */
    public void m21513y2() {
    }

    /* compiled from: MediaCodecVideoRenderer.java */
    /* renamed from: androidx.media3.exoplayer.video.b$a */
    public class a implements VideoSink.InterfaceC4470a {
        public a() {
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.InterfaceC4470a
        /* renamed from: a */
        public void mo21421a(VideoSink videoSink) {
            C4176a.m19078i(C4472b.this.f24932n1);
            C4472b.this.m21510v2();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.InterfaceC4470a
        /* renamed from: c */
        public void mo21423c(VideoSink videoSink) {
            C4472b.this.m21491N2(0, 1);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink.InterfaceC4470a
        /* renamed from: b */
        public void mo21422b(VideoSink videoSink, C24012i0 c24012i0) {
        }
    }
}
