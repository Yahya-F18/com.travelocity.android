package p425m5;

import android.annotation.SuppressLint;
import android.content.Context;
import android.media.DeniedByServerException;
import android.media.MediaCodec;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackSession;
import android.media.metrics.TrackChangeEvent;
import android.os.SystemClock;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.util.Pair;
import androidx.media3.common.C4165a;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.NetworkTypeObserver;
import androidx.media3.datasource.FileDataSource;
import androidx.media3.datasource.HttpDataSource$HttpDataSourceException;
import androidx.media3.datasource.HttpDataSource$InvalidContentTypeException;
import androidx.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import androidx.media3.datasource.UdpDataSource;
import androidx.media3.exoplayer.C4336e;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.UnsupportedDrmException;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import com.expedia.flights.shared.FlightsConstants;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.UUID;
import nm3.AbstractC55477b2;
import nm3.AbstractC55507l0;
import p200e5.AbstractC23998b0;
import p200e5.C24006f0;
import p200e5.C24011i;
import p200e5.C24012i0;
import p200e5.C24023t;
import p200e5.InterfaceC24027x;
import p425m5.InterfaceC46184b;
import p425m5.InterfaceC46283u3;
import p632u5.C74793n;
import p632u5.C74794o;

/* compiled from: MediaMetricsListener.java */
/* renamed from: m5.t3 */
/* loaded from: classes.dex */
public final class C46278t3 implements InterfaceC46184b, InterfaceC46283u3.a {

    /* renamed from: A */
    public boolean f185590A;

    /* renamed from: a */
    public final Context f185591a;

    /* renamed from: b */
    public final InterfaceC46283u3 f185592b;

    /* renamed from: c */
    public final PlaybackSession f185593c;

    /* renamed from: i */
    public String f185599i;

    /* renamed from: j */
    public PlaybackMetrics.Builder f185600j;

    /* renamed from: k */
    public int f185601k;

    /* renamed from: n */
    public PlaybackException f185604n;

    /* renamed from: o */
    public b f185605o;

    /* renamed from: p */
    public b f185606p;

    /* renamed from: q */
    public b f185607q;

    /* renamed from: r */
    public C4165a f185608r;

    /* renamed from: s */
    public C4165a f185609s;

    /* renamed from: t */
    public C4165a f185610t;

    /* renamed from: u */
    public boolean f185611u;

    /* renamed from: v */
    public int f185612v;

    /* renamed from: w */
    public boolean f185613w;

    /* renamed from: x */
    public int f185614x;

    /* renamed from: y */
    public int f185615y;

    /* renamed from: z */
    public int f185616z;

    /* renamed from: e */
    public final AbstractC23998b0.c f185595e = new AbstractC23998b0.c();

    /* renamed from: f */
    public final AbstractC23998b0.b f185596f = new AbstractC23998b0.b();

    /* renamed from: h */
    public final HashMap<String, Long> f185598h = new HashMap<>();

    /* renamed from: g */
    public final HashMap<String, Long> f185597g = new HashMap<>();

    /* renamed from: d */
    public final long f185594d = SystemClock.elapsedRealtime();

    /* renamed from: l */
    public int f185602l = 0;

    /* renamed from: m */
    public int f185603m = 0;

    /* compiled from: MediaMetricsListener.java */
    /* renamed from: m5.t3$a */
    public static final class a {

        /* renamed from: a */
        public final int f185617a;

        /* renamed from: b */
        public final int f185618b;

        public a(int i14, int i15) {
            this.f185617a = i14;
            this.f185618b = i15;
        }
    }

    /* compiled from: MediaMetricsListener.java */
    /* renamed from: m5.t3$b */
    public static final class b {

        /* renamed from: a */
        public final C4165a f185619a;

        /* renamed from: b */
        public final int f185620b;

        /* renamed from: c */
        public final String f185621c;

        public b(C4165a c4165a, int i14, String str) {
            this.f185619a = c4165a;
            this.f185620b = i14;
            this.f185621c = str;
        }
    }

    public C46278t3(Context context, PlaybackSession playbackSession) {
        this.f185591a = context.getApplicationContext();
        this.f185593c = playbackSession;
        C46266r1 c46266r1 = new C46266r1();
        this.f185592b = c46266r1;
        c46266r1.mo145856c(this);
    }

    @SuppressLint({"SwitchIntDef"})
    /* renamed from: A0 */
    public static int m145885A0(int i14) {
        switch (C4197k0.m19240b0(i14)) {
            case 6002:
                return 24;
            case 6003:
                return 28;
            case 6004:
                return 25;
            case 6005:
                return 26;
            default:
                return 27;
        }
    }

    /* renamed from: B0 */
    public static DrmInitData m145886B0(AbstractC55507l0<C24006f0.a> abstractC55507l0) {
        DrmInitData drmInitData;
        AbstractC55477b2<C24006f0.a> it = abstractC55507l0.iterator();
        while (it.hasNext()) {
            C24006f0.a next = it.next();
            for (int i14 = 0; i14 < next.f84485a; i14++) {
                if (next.m70611g(i14) && (drmInitData = next.m70606b(i14).f22779o) != null) {
                    return drmInitData;
                }
            }
        }
        return null;
    }

    /* renamed from: C0 */
    public static int m145887C0(DrmInitData drmInitData) {
        for (int i14 = 0; i14 < drmInitData.f22691g; i14++) {
            UUID uuid = drmInitData.m18832e(i14).f22693e;
            if (uuid.equals(C24011i.f84494d)) {
                return 3;
            }
            if (uuid.equals(C24011i.f84495e)) {
                return 2;
            }
            if (uuid.equals(C24011i.f84493c)) {
                return 6;
            }
        }
        return 1;
    }

    /* renamed from: D0 */
    public static a m145888D0(PlaybackException playbackException, Context context, boolean z14) throws NumberFormatException {
        int i14;
        boolean z15;
        if (playbackException.f22710d == 1001) {
            return new a(20, 0);
        }
        if (playbackException instanceof ExoPlaybackException) {
            ExoPlaybackException exoPlaybackException = (ExoPlaybackException) playbackException;
            z15 = exoPlaybackException.f23243l == 1;
            i14 = exoPlaybackException.f23247p;
        } else {
            i14 = 0;
            z15 = false;
        }
        Throwable th4 = (Throwable) C4176a.m19074e(playbackException.getCause());
        if (!(th4 instanceof IOException)) {
            if (z15 && (i14 == 0 || i14 == 1)) {
                return new a(35, 0);
            }
            if (z15 && i14 == 3) {
                return new a(15, 0);
            }
            if (z15 && i14 == 2) {
                return new a(23, 0);
            }
            if (th4 instanceof MediaCodecRenderer.DecoderInitializationException) {
                return new a(13, C4197k0.m19243c0(((MediaCodecRenderer.DecoderInitializationException) th4).f24280g));
            }
            if (th4 instanceof MediaCodecDecoderException) {
                return new a(14, C4197k0.m19243c0(((MediaCodecDecoderException) th4).f24209e));
            }
            if (th4 instanceof OutOfMemoryError) {
                return new a(14, 0);
            }
            if (th4 instanceof AudioSink.InitializationException) {
                return new a(17, ((AudioSink.InitializationException) th4).f23283d);
            }
            if (th4 instanceof AudioSink.WriteException) {
                return new a(18, ((AudioSink.WriteException) th4).f23288d);
            }
            if (C4197k0.f23020a < 16 || !(th4 instanceof MediaCodec.CryptoException)) {
                return new a(22, 0);
            }
            int errorCode = ((MediaCodec.CryptoException) th4).getErrorCode();
            return new a(m145885A0(errorCode), errorCode);
        }
        if (th4 instanceof HttpDataSource$InvalidResponseCodeException) {
            return new a(5, ((HttpDataSource$InvalidResponseCodeException) th4).f23108g);
        }
        if ((th4 instanceof HttpDataSource$InvalidContentTypeException) || (th4 instanceof ParserException)) {
            return new a(z14 ? 10 : 11, 0);
        }
        boolean z16 = th4 instanceof HttpDataSource$HttpDataSourceException;
        if (z16 || (th4 instanceof UdpDataSource.UdpDataSourceException)) {
            if (NetworkTypeObserver.m19061d(context).m19064f() == 1) {
                return new a(3, 0);
            }
            Throwable cause = th4.getCause();
            return cause instanceof UnknownHostException ? new a(6, 0) : cause instanceof SocketTimeoutException ? new a(7, 0) : (z16 && ((HttpDataSource$HttpDataSourceException) th4).f23106f == 1) ? new a(4, 0) : new a(8, 0);
        }
        if (playbackException.f22710d == 1002) {
            return new a(21, 0);
        }
        if (!(th4 instanceof DrmSession.DrmSessionException)) {
            if (!(th4 instanceof FileDataSource.FileDataSourceException) || !(th4.getCause() instanceof FileNotFoundException)) {
                return new a(9, 0);
            }
            Throwable cause2 = ((Throwable) C4176a.m19074e(th4.getCause())).getCause();
            return (C4197k0.f23020a >= 21 && (cause2 instanceof ErrnoException) && ((ErrnoException) cause2).errno == OsConstants.EACCES) ? new a(32, 0) : new a(31, 0);
        }
        Throwable th5 = (Throwable) C4176a.m19074e(th4.getCause());
        int i15 = C4197k0.f23020a;
        if (i15 < 21 || !(th5 instanceof MediaDrm.MediaDrmStateException)) {
            return (i15 < 23 || !(th5 instanceof MediaDrmResetException)) ? (i15 < 18 || !(th5 instanceof NotProvisionedException)) ? (i15 < 18 || !(th5 instanceof DeniedByServerException)) ? th5 instanceof UnsupportedDrmException ? new a(23, 0) : th5 instanceof DefaultDrmSessionManager.MissingSchemeDataException ? new a(28, 0) : new a(30, 0) : new a(29, 0) : new a(24, 0) : new a(27, 0);
        }
        int iM19243c0 = C4197k0.m19243c0(((MediaDrm.MediaDrmStateException) th5).getDiagnosticInfo());
        return new a(m145885A0(iM19243c0), iM19243c0);
    }

    /* renamed from: E0 */
    public static Pair<String, String> m145889E0(String str) {
        String[] strArrM19271l1 = C4197k0.m19271l1(str, FlightsConstants.MINUS_OPERATOR);
        return Pair.create(strArrM19271l1[0], strArrM19271l1.length >= 2 ? strArrM19271l1[1] : null);
    }

    /* renamed from: G0 */
    public static int m145890G0(Context context) {
        switch (NetworkTypeObserver.m19061d(context).m19064f()) {
            case 0:
                return 0;
            case 1:
                return 9;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
            case 8:
            default:
                return 1;
            case 7:
                return 3;
            case 9:
                return 8;
            case 10:
                return 7;
        }
    }

    /* renamed from: H0 */
    public static int m145891H0(C24023t c24023t) {
        C24023t.h hVar = c24023t.f84565b;
        if (hVar == null) {
            return 0;
        }
        int iM19189C0 = C4197k0.m19189C0(hVar.f84661a, hVar.f84662b);
        if (iM19189C0 == 0) {
            return 3;
        }
        if (iM19189C0 != 1) {
            return iM19189C0 != 2 ? 1 : 4;
        }
        return 5;
    }

    /* renamed from: I0 */
    public static int m145892I0(int i14) {
        if (i14 == 1) {
            return 2;
        }
        if (i14 != 2) {
            return i14 != 3 ? 1 : 4;
        }
        return 3;
    }

    /* renamed from: y0 */
    public static C46278t3 m145893y0(Context context) {
        MediaMetricsManager mediaMetricsManagerM145880a = C46271s1.m145880a(context.getSystemService("media_metrics"));
        if (mediaMetricsManagerM145880a == null) {
            return null;
        }
        return new C46278t3(context, mediaMetricsManagerM145880a.createPlaybackSession());
    }

    /* renamed from: F0 */
    public LogSessionId m145894F0() {
        return this.f185593c.getSessionId();
    }

    @Override // p425m5.InterfaceC46184b
    /* renamed from: I */
    public void mo145663I(InterfaceC46184b.a aVar, C4336e c4336e) {
        this.f185614x += c4336e.f23731g;
        this.f185615y += c4336e.f23729e;
    }

    /* renamed from: J0 */
    public final void m145895J0(InterfaceC46184b.b bVar) {
        for (int i14 = 0; i14 < bVar.m145727d(); i14++) {
            int iM145725b = bVar.m145725b(i14);
            InterfaceC46184b.a aVarM145726c = bVar.m145726c(iM145725b);
            if (iM145725b == 0) {
                this.f185592b.mo145859f(aVarM145726c);
            } else if (iM145725b == 11) {
                this.f185592b.mo145855b(aVarM145726c, this.f185601k);
            } else {
                this.f185592b.mo145854a(aVarM145726c);
            }
        }
    }

    @Override // p425m5.InterfaceC46184b
    /* renamed from: K */
    public void mo145665K(InterfaceC46184b.a aVar, C24012i0 c24012i0) {
        b bVar = this.f185605o;
        if (bVar != null) {
            C4165a c4165a = bVar.f185619a;
            if (c4165a.f22782r == -1) {
                this.f185605o = new b(c4165a.m18866a().m18938p0(c24012i0.f84502a).m18917U(c24012i0.f84503b).m18904H(), bVar.f185620b, bVar.f185621c);
            }
        }
    }

    /* renamed from: K0 */
    public final void m145896K0(long j14) {
        int iM145890G0 = m145890G0(this.f185591a);
        if (iM145890G0 != this.f185603m) {
            this.f185603m = iM145890G0;
            this.f185593c.reportNetworkEvent(C46304z2.m145925a().setNetworkType(iM145890G0).setTimeSinceCreatedMillis(j14 - this.f185594d).build());
        }
    }

    /* renamed from: L0 */
    public final void m145898L0(long j14) throws NumberFormatException {
        PlaybackException playbackException = this.f185604n;
        if (playbackException == null) {
            return;
        }
        a aVarM145888D0 = m145888D0(playbackException, this.f185591a, this.f185612v == 4);
        this.f185593c.reportPlaybackErrorEvent(C46253o3.m145755a().setTimeSinceCreatedMillis(j14 - this.f185594d).setErrorCode(aVarM145888D0.f185617a).setSubErrorCode(aVarM145888D0.f185618b).setException(playbackException).build());
        this.f185590A = true;
        this.f185604n = null;
    }

    /* renamed from: M0 */
    public final void m145899M0(InterfaceC24027x interfaceC24027x, InterfaceC46184b.b bVar, long j14) {
        if (interfaceC24027x.mo20974g0() != 2) {
            this.f185611u = false;
        }
        if (interfaceC24027x.mo20577a() == null) {
            this.f185613w = false;
        } else if (bVar.m145724a(10)) {
            this.f185613w = true;
        }
        int iM145908U0 = m145908U0(interfaceC24027x);
        if (this.f185602l != iM145908U0) {
            this.f185602l = iM145908U0;
            this.f185590A = true;
            this.f185593c.reportPlaybackStateEvent(C46258p3.m145846a().setState(this.f185602l).setTimeSinceCreatedMillis(j14 - this.f185594d).build());
        }
    }

    /* renamed from: N0 */
    public final void m145900N0(InterfaceC24027x interfaceC24027x, InterfaceC46184b.b bVar, long j14) {
        if (bVar.m145724a(2)) {
            C24006f0 c24006f0Mo20997p = interfaceC24027x.mo20997p();
            boolean zM70602c = c24006f0Mo20997p.m70602c(2);
            boolean zM70602c2 = c24006f0Mo20997p.m70602c(1);
            boolean zM70602c3 = c24006f0Mo20997p.m70602c(3);
            if (zM70602c || zM70602c2 || zM70602c3) {
                if (!zM70602c) {
                    m145906S0(j14, null, 0);
                }
                if (!zM70602c2) {
                    m145901O0(j14, null, 0);
                }
                if (!zM70602c3) {
                    m145904Q0(j14, null, 0);
                }
            }
        }
        if (m145911x0(this.f185605o)) {
            b bVar2 = this.f185605o;
            C4165a c4165a = bVar2.f185619a;
            if (c4165a.f22782r != -1) {
                m145906S0(j14, c4165a, bVar2.f185620b);
                this.f185605o = null;
            }
        }
        if (m145911x0(this.f185606p)) {
            b bVar3 = this.f185606p;
            m145901O0(j14, bVar3.f185619a, bVar3.f185620b);
            this.f185606p = null;
        }
        if (m145911x0(this.f185607q)) {
            b bVar4 = this.f185607q;
            m145904Q0(j14, bVar4.f185619a, bVar4.f185620b);
            this.f185607q = null;
        }
    }

    /* renamed from: O0 */
    public final void m145901O0(long j14, C4165a c4165a, int i14) {
        if (C4197k0.m19242c(this.f185609s, c4165a)) {
            return;
        }
        if (this.f185609s == null && i14 == 0) {
            i14 = 1;
        }
        this.f185609s = c4165a;
        m145907T0(0, j14, c4165a, i14);
    }

    /* renamed from: P0 */
    public final void m145903P0(InterfaceC24027x interfaceC24027x, InterfaceC46184b.b bVar) {
        DrmInitData drmInitDataM145886B0;
        if (bVar.m145724a(0)) {
            InterfaceC46184b.a aVarM145726c = bVar.m145726c(0);
            if (this.f185600j != null) {
                m145905R0(aVarM145726c.f185432b, aVarM145726c.f185434d);
            }
        }
        if (bVar.m145724a(2) && this.f185600j != null && (drmInitDataM145886B0 = m145886B0(interfaceC24027x.mo20997p().m70600a())) != null) {
            C46237l2.m145748a(C4197k0.m19260i(this.f185600j)).setDrmType(m145887C0(drmInitDataM145886B0));
        }
        if (bVar.m145724a(1011)) {
            this.f185616z++;
        }
    }

    /* renamed from: Q0 */
    public final void m145904Q0(long j14, C4165a c4165a, int i14) {
        if (C4197k0.m19242c(this.f185610t, c4165a)) {
            return;
        }
        if (this.f185610t == null && i14 == 0) {
            i14 = 1;
        }
        this.f185610t = c4165a;
        m145907T0(2, j14, c4165a, i14);
    }

    @Override // p425m5.InterfaceC46184b
    /* renamed from: R */
    public void mo145670R(InterfaceC24027x interfaceC24027x, InterfaceC46184b.b bVar) throws NumberFormatException {
        if (bVar.m145727d() == 0) {
            return;
        }
        m145895J0(bVar);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m145903P0(interfaceC24027x, bVar);
        m145898L0(jElapsedRealtime);
        m145900N0(interfaceC24027x, bVar, jElapsedRealtime);
        m145896K0(jElapsedRealtime);
        m145899M0(interfaceC24027x, bVar, jElapsedRealtime);
        if (bVar.m145724a(1028)) {
            this.f185592b.mo145860g(bVar.m145726c(1028));
        }
    }

    /* renamed from: R0 */
    public final void m145905R0(AbstractC23998b0 abstractC23998b0, InterfaceC4434l.b bVar) {
        int iMo19571b;
        PlaybackMetrics.Builder builder = this.f185600j;
        if (bVar == null || (iMo19571b = abstractC23998b0.mo19571b(bVar.f24597a)) == -1) {
            return;
        }
        abstractC23998b0.m70497f(iMo19571b, this.f185596f);
        abstractC23998b0.m70500n(this.f185596f.f84271c, this.f185595e);
        builder.setStreamType(m145891H0(this.f185595e.f84295c));
        AbstractC23998b0.c cVar = this.f185595e;
        if (cVar.f84306n != -9223372036854775807L && !cVar.f84304l && !cVar.f84301i && !cVar.m70528f()) {
            builder.setMediaDurationMillis(this.f185595e.m70526d());
        }
        builder.setPlaybackType(this.f185595e.m70528f() ? 2 : 1);
        this.f185590A = true;
    }

    /* renamed from: S0 */
    public final void m145906S0(long j14, C4165a c4165a, int i14) {
        if (C4197k0.m19242c(this.f185608r, c4165a)) {
            return;
        }
        if (this.f185608r == null && i14 == 0) {
            i14 = 1;
        }
        this.f185608r = c4165a;
        m145907T0(1, j14, c4165a, i14);
    }

    /* renamed from: T0 */
    public final void m145907T0(int i14, long j14, C4165a c4165a, int i15) {
        TrackChangeEvent.Builder timeSinceCreatedMillis = C46252o2.m145754a(i14).setTimeSinceCreatedMillis(j14 - this.f185594d);
        if (c4165a != null) {
            timeSinceCreatedMillis.setTrackState(1);
            timeSinceCreatedMillis.setTrackChangeReason(m145892I0(i15));
            String str = c4165a.f22775k;
            if (str != null) {
                timeSinceCreatedMillis.setContainerMimeType(str);
            }
            String str2 = c4165a.f22776l;
            if (str2 != null) {
                timeSinceCreatedMillis.setSampleMimeType(str2);
            }
            String str3 = c4165a.f22773i;
            if (str3 != null) {
                timeSinceCreatedMillis.setCodecName(str3);
            }
            int i16 = c4165a.f22772h;
            if (i16 != -1) {
                timeSinceCreatedMillis.setBitrate(i16);
            }
            int i17 = c4165a.f22781q;
            if (i17 != -1) {
                timeSinceCreatedMillis.setWidth(i17);
            }
            int i18 = c4165a.f22782r;
            if (i18 != -1) {
                timeSinceCreatedMillis.setHeight(i18);
            }
            int i19 = c4165a.f22789y;
            if (i19 != -1) {
                timeSinceCreatedMillis.setChannelCount(i19);
            }
            int i24 = c4165a.f22790z;
            if (i24 != -1) {
                timeSinceCreatedMillis.setAudioSampleRate(i24);
            }
            String str4 = c4165a.f22767c;
            if (str4 != null) {
                Pair<String, String> pairM145889E0 = m145889E0(str4);
                timeSinceCreatedMillis.setLanguage((String) pairM145889E0.first);
                Object obj = pairM145889E0.second;
                if (obj != null) {
                    timeSinceCreatedMillis.setLanguageRegion((String) obj);
                }
            }
            float f14 = c4165a.f22783s;
            if (f14 != -1.0f) {
                timeSinceCreatedMillis.setVideoFrameRate(f14);
            }
        } else {
            timeSinceCreatedMillis.setTrackState(0);
        }
        this.f185590A = true;
        this.f185593c.reportTrackChangeEvent(timeSinceCreatedMillis.build());
    }

    /* renamed from: U0 */
    public final int m145908U0(InterfaceC24027x interfaceC24027x) {
        int iMo20974g0 = interfaceC24027x.mo20974g0();
        if (this.f185611u) {
            return 5;
        }
        if (this.f185613w) {
            return 13;
        }
        if (iMo20974g0 == 4) {
            return 11;
        }
        if (iMo20974g0 == 2) {
            int i14 = this.f185602l;
            if (i14 == 0 || i14 == 2) {
                return 2;
            }
            if (interfaceC24027x.mo21007v()) {
                return interfaceC24027x.mo20950T() != 0 ? 10 : 6;
            }
            return 7;
        }
        if (iMo20974g0 == 3) {
            if (interfaceC24027x.mo21007v()) {
                return interfaceC24027x.mo20950T() != 0 ? 9 : 3;
            }
            return 4;
        }
        if (iMo20974g0 != 1 || this.f185602l == 0) {
            return this.f185602l;
        }
        return 12;
    }

    @Override // p425m5.InterfaceC46184b
    /* renamed from: W */
    public void mo65635W(InterfaceC46184b.a aVar, PlaybackException playbackException) {
        this.f185604n = playbackException;
    }

    @Override // p425m5.InterfaceC46184b
    /* renamed from: e */
    public void mo145686e(InterfaceC46184b.a aVar, int i14, long j14, long j15) {
        InterfaceC4434l.b bVar = aVar.f185434d;
        if (bVar != null) {
            String strMo145857d = this.f185592b.mo145857d(aVar.f185432b, (InterfaceC4434l.b) C4176a.m19074e(bVar));
            Long l14 = this.f185598h.get(strMo145857d);
            Long l15 = this.f185597g.get(strMo145857d);
            this.f185598h.put(strMo145857d, Long.valueOf((l14 == null ? 0L : l14.longValue()) + j14));
            this.f185597g.put(strMo145857d, Long.valueOf((l15 != null ? l15.longValue() : 0L) + i14));
        }
    }

    @Override // p425m5.InterfaceC46283u3.a
    /* renamed from: f */
    public void mo145909f(InterfaceC46184b.a aVar, String str) {
        InterfaceC4434l.b bVar = aVar.f185434d;
        if (bVar == null || !bVar.m21155b()) {
            m145912z0();
            this.f185599i = str;
            this.f185600j = C46233k3.m145747a().setPlayerName("AndroidXMedia3").setPlayerVersion("1.3.0");
            m145905R0(aVar.f185432b, aVar.f185434d);
        }
    }

    @Override // p425m5.InterfaceC46283u3.a
    /* renamed from: g0 */
    public void mo145910g0(InterfaceC46184b.a aVar, String str, boolean z14) {
        InterfaceC4434l.b bVar = aVar.f185434d;
        if ((bVar == null || !bVar.m21155b()) && str.equals(this.f185599i)) {
            m145912z0();
        }
        this.f185597g.remove(str);
        this.f185598h.remove(str);
    }

    @Override // p425m5.InterfaceC46184b
    /* renamed from: l0 */
    public void mo145698l0(InterfaceC46184b.a aVar, C74793n c74793n, C74794o c74794o, IOException iOException, boolean z14) {
        this.f185612v = c74794o.f302389a;
    }

    @Override // p425m5.InterfaceC46184b
    /* renamed from: r */
    public void mo145709r(InterfaceC46184b.a aVar, InterfaceC24027x.e eVar, InterfaceC24027x.e eVar2, int i14) {
        if (i14 == 1) {
            this.f185611u = true;
        }
        this.f185601k = i14;
    }

    @Override // p425m5.InterfaceC46184b
    /* renamed from: t0 */
    public void mo145714t0(InterfaceC46184b.a aVar, C74794o c74794o) {
        if (aVar.f185434d == null) {
            return;
        }
        b bVar = new b((C4165a) C4176a.m19074e(c74794o.f302391c), c74794o.f302392d, this.f185592b.mo145857d(aVar.f185432b, (InterfaceC4434l.b) C4176a.m19074e(aVar.f185434d)));
        int i14 = c74794o.f302390b;
        if (i14 != 0) {
            if (i14 == 1) {
                this.f185606p = bVar;
                return;
            } else if (i14 != 2) {
                if (i14 != 3) {
                    return;
                }
                this.f185607q = bVar;
                return;
            }
        }
        this.f185605o = bVar;
    }

    /* renamed from: x0 */
    public final boolean m145911x0(b bVar) {
        return bVar != null && bVar.f185621c.equals(this.f185592b.mo145858e());
    }

    /* renamed from: z0 */
    public final void m145912z0() {
        PlaybackMetrics.Builder builder = this.f185600j;
        if (builder != null && this.f185590A) {
            builder.setAudioUnderrunCount(this.f185616z);
            this.f185600j.setVideoFramesDropped(this.f185614x);
            this.f185600j.setVideoFramesPlayed(this.f185615y);
            Long l14 = this.f185597g.get(this.f185599i);
            this.f185600j.setNetworkTransferDurationMillis(l14 == null ? 0L : l14.longValue());
            Long l15 = this.f185598h.get(this.f185599i);
            this.f185600j.setNetworkBytesRead(l15 == null ? 0L : l15.longValue());
            this.f185600j.setStreamSource((l15 == null || l15.longValue() <= 0) ? 0 : 1);
            this.f185593c.reportPlaybackMetrics(this.f185600j.build());
        }
        this.f185600j = null;
        this.f185599i = null;
        this.f185616z = 0;
        this.f185614x = 0;
        this.f185615y = 0;
        this.f185608r = null;
        this.f185609s = null;
        this.f185610t = null;
        this.f185590A = false;
    }

    @Override // p425m5.InterfaceC46283u3.a
    /* renamed from: P */
    public void mo145902P(InterfaceC46184b.a aVar, String str) {
    }

    @Override // p425m5.InterfaceC46283u3.a
    /* renamed from: L */
    public void mo145897L(InterfaceC46184b.a aVar, String str, String str2) {
    }
}
