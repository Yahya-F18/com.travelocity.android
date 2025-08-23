package p200e5;

import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.C4171b;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.C4197k0;
import java.util.List;
import mm3.C52605m;
import p200e5.C24021r;
import p261g5.C28880a;
import p261g5.C28881b;

/* compiled from: Player.java */
/* renamed from: e5.x */
/* loaded from: classes.dex */
public interface InterfaceC24027x {

    /* compiled from: Player.java */
    /* renamed from: e5.x$b */
    public static final class b {

        /* renamed from: b */
        public static final b f84719b = new a().m70777e();

        /* renamed from: c */
        public static final String f84720c = C4197k0.m19193E0(0);

        /* renamed from: d */
        @Deprecated
        public static final InterfaceC24009h<b> f84721d = new C23997b();

        /* renamed from: a */
        public final C24021r f84722a;

        /* compiled from: Player.java */
        /* renamed from: e5.x$b$a */
        public static final class a {

            /* renamed from: b */
            public static final int[] f84723b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};

            /* renamed from: a */
            public final C24021r.b f84724a = new C24021r.b();

            /* renamed from: a */
            public a m70773a(int i14) {
                this.f84724a.m70680a(i14);
                return this;
            }

            /* renamed from: b */
            public a m70774b(b bVar) {
                this.f84724a.m70681b(bVar.f84722a);
                return this;
            }

            /* renamed from: c */
            public a m70775c(int... iArr) {
                this.f84724a.m70682c(iArr);
                return this;
            }

            /* renamed from: d */
            public a m70776d(int i14, boolean z14) {
                this.f84724a.m70683d(i14, z14);
                return this;
            }

            /* renamed from: e */
            public b m70777e() {
                return new b(this.f84724a.m70684e());
            }
        }

        /* renamed from: b */
        public boolean m70772b(int i14) {
            return this.f84722a.m70676a(i14);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof b) {
                return this.f84722a.equals(((b) obj).f84722a);
            }
            return false;
        }

        public int hashCode() {
            return this.f84722a.hashCode();
        }

        public b(C24021r c24021r) {
            this.f84722a = c24021r;
        }
    }

    /* compiled from: Player.java */
    /* renamed from: e5.x$c */
    public static final class c {

        /* renamed from: a */
        public final C24021r f84725a;

        public c(C24021r c24021r) {
            this.f84725a = c24021r;
        }

        /* renamed from: a */
        public boolean m70778a(int... iArr) {
            return this.f84725a.m70677b(iArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f84725a.equals(((c) obj).f84725a);
            }
            return false;
        }

        public int hashCode() {
            return this.f84725a.hashCode();
        }
    }

    /* compiled from: Player.java */
    /* renamed from: e5.x$d */
    public interface d {
        @Deprecated
        default void onCues(List<C28880a> list) {
        }

        @Deprecated
        default void onPositionDiscontinuity(int i14) {
        }

        default void onCues(C28881b c28881b) {
        }

        default void onPositionDiscontinuity(e eVar, e eVar2, int i14) {
        }

        default void onRenderedFirstFrame() {
        }

        default void onAudioAttributesChanged(C24001d c24001d) {
        }

        default void onAudioSessionIdChanged(int i14) {
        }

        default void onAvailableCommandsChanged(b bVar) {
        }

        default void onDeviceInfoChanged(C24017n c24017n) {
        }

        default void onIsLoadingChanged(boolean z14) {
        }

        default void onIsPlayingChanged(boolean z14) {
        }

        @Deprecated
        default void onLoadingChanged(boolean z14) {
        }

        default void onMaxSeekToPreviousPositionChanged(long j14) {
        }

        default void onMediaMetadataChanged(C4171b c4171b) {
        }

        default void onMetadata(Metadata metadata) {
        }

        default void onPlaybackParametersChanged(C24026w c24026w) {
        }

        default void onPlaybackStateChanged(int i14) {
        }

        default void onPlaybackSuppressionReasonChanged(int i14) {
        }

        default void onPlayerError(PlaybackException playbackException) {
        }

        default void onPlayerErrorChanged(PlaybackException playbackException) {
        }

        default void onPlaylistMetadataChanged(C4171b c4171b) {
        }

        default void onRepeatModeChanged(int i14) {
        }

        default void onSeekBackIncrementChanged(long j14) {
        }

        default void onSeekForwardIncrementChanged(long j14) {
        }

        default void onShuffleModeEnabledChanged(boolean z14) {
        }

        default void onSkipSilenceEnabledChanged(boolean z14) {
        }

        default void onTrackSelectionParametersChanged(C24004e0 c24004e0) {
        }

        default void onTracksChanged(C24006f0 c24006f0) {
        }

        default void onVideoSizeChanged(C24012i0 c24012i0) {
        }

        default void onVolumeChanged(float f14) {
        }

        default void onDeviceVolumeChanged(int i14, boolean z14) {
        }

        default void onEvents(InterfaceC24027x interfaceC24027x, c cVar) {
        }

        default void onMediaItemTransition(C24023t c24023t, int i14) {
        }

        default void onPlayWhenReadyChanged(boolean z14, int i14) {
        }

        @Deprecated
        default void onPlayerStateChanged(boolean z14, int i14) {
        }

        default void onSurfaceSizeChanged(int i14, int i15) {
        }

        default void onTimelineChanged(AbstractC23998b0 abstractC23998b0, int i14) {
        }
    }

    /* compiled from: Player.java */
    /* renamed from: e5.x$e */
    public static final class e {

        /* renamed from: k */
        public static final String f84726k = C4197k0.m19193E0(0);

        /* renamed from: l */
        public static final String f84727l = C4197k0.m19193E0(1);

        /* renamed from: m */
        public static final String f84728m = C4197k0.m19193E0(2);

        /* renamed from: n */
        public static final String f84729n = C4197k0.m19193E0(3);

        /* renamed from: o */
        public static final String f84730o = C4197k0.m19193E0(4);

        /* renamed from: p */
        public static final String f84731p = C4197k0.m19193E0(5);

        /* renamed from: q */
        public static final String f84732q = C4197k0.m19193E0(6);

        /* renamed from: r */
        @Deprecated
        public static final InterfaceC24009h<e> f84733r = new C23997b();

        /* renamed from: a */
        public final Object f84734a;

        /* renamed from: b */
        @Deprecated
        public final int f84735b;

        /* renamed from: c */
        public final int f84736c;

        /* renamed from: d */
        public final C24023t f84737d;

        /* renamed from: e */
        public final Object f84738e;

        /* renamed from: f */
        public final int f84739f;

        /* renamed from: g */
        public final long f84740g;

        /* renamed from: h */
        public final long f84741h;

        /* renamed from: i */
        public final int f84742i;

        /* renamed from: j */
        public final int f84743j;

        public e(Object obj, int i14, C24023t c24023t, Object obj2, int i15, long j14, long j15, int i16, int i17) {
            this.f84734a = obj;
            this.f84735b = i14;
            this.f84736c = i14;
            this.f84737d = c24023t;
            this.f84738e = obj2;
            this.f84739f = i15;
            this.f84740g = j14;
            this.f84741h = j15;
            this.f84742i = i16;
            this.f84743j = i17;
        }

        /* renamed from: a */
        public boolean m70779a(e eVar) {
            return this.f84736c == eVar.f84736c && this.f84739f == eVar.f84739f && this.f84740g == eVar.f84740g && this.f84741h == eVar.f84741h && this.f84742i == eVar.f84742i && this.f84743j == eVar.f84743j && C52605m.m165271a(this.f84737d, eVar.f84737d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && e.class == obj.getClass()) {
                e eVar = (e) obj;
                if (m70779a(eVar) && C52605m.m165271a(this.f84734a, eVar.f84734a) && C52605m.m165271a(this.f84738e, eVar.f84738e)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return C52605m.m165272b(this.f84734a, Integer.valueOf(this.f84736c), this.f84737d, this.f84738e, Integer.valueOf(this.f84739f), Long.valueOf(this.f84740g), Long.valueOf(this.f84741h), Integer.valueOf(this.f84742i), Integer.valueOf(this.f84743j));
        }
    }

    /* renamed from: A */
    void mo20926A(TextureView textureView);

    /* renamed from: B */
    int mo20927B();

    /* renamed from: C */
    void mo20928C(d dVar);

    /* renamed from: D */
    long mo20930D();

    /* renamed from: E */
    boolean mo70614E();

    /* renamed from: F */
    boolean mo70615F();

    /* renamed from: G */
    int mo20934G();

    /* renamed from: H */
    long mo20936H();

    /* renamed from: I */
    void mo70616I();

    /* renamed from: J */
    long mo20938J();

    /* renamed from: K */
    boolean mo70617K();

    /* renamed from: L */
    void mo70618L();

    /* renamed from: M */
    void mo70619M();

    /* renamed from: O */
    void mo70620O();

    /* renamed from: Q */
    void mo20946Q(boolean z14);

    /* renamed from: R */
    C28881b mo20948R();

    /* renamed from: S */
    boolean mo70621S();

    /* renamed from: T */
    int mo20950T();

    /* renamed from: U */
    AbstractC23998b0 mo20952U();

    /* renamed from: V */
    Looper mo20953V();

    /* renamed from: W */
    void mo70622W();

    /* renamed from: X */
    void mo20956X(TextureView textureView);

    /* renamed from: Y */
    void mo70623Y(int i14, long j14);

    /* renamed from: Z */
    b mo20959Z();

    /* renamed from: a */
    PlaybackException mo20577a();

    /* renamed from: a0 */
    C24012i0 mo20961a0();

    /* renamed from: b */
    void mo20963b();

    /* renamed from: b0 */
    float mo20964b0();

    /* renamed from: c */
    void mo70624c();

    /* renamed from: c0 */
    boolean mo70625c0();

    /* renamed from: d */
    void mo20967d(C24026w c24026w);

    /* renamed from: d0 */
    void mo70626d0(long j14);

    /* renamed from: e */
    C24026w mo20969e();

    /* renamed from: f */
    void mo70627f();

    /* renamed from: f0 */
    long mo20971f0();

    /* renamed from: g */
    boolean mo20973g();

    /* renamed from: g0 */
    int mo20974g0();

    long getDuration();

    /* renamed from: h */
    void mo20976h(float f14);

    /* renamed from: h0 */
    int mo20977h0();

    /* renamed from: i */
    long mo20979i();

    /* renamed from: i0 */
    void mo20980i0(int i14);

    /* renamed from: j */
    void mo20982j(List<C24023t> list, boolean z14);

    /* renamed from: j0 */
    void mo20983j0(SurfaceView surfaceView);

    /* renamed from: k0 */
    boolean mo20985k0();

    /* renamed from: l */
    void mo20987l(SurfaceView surfaceView);

    /* renamed from: l0 */
    void mo70628l0();

    /* renamed from: m */
    void mo20989m(C24004e0 c24004e0);

    /* renamed from: m0 */
    C4171b mo20990m0();

    /* renamed from: n */
    void mo20992n(int i14, int i15);

    /* renamed from: n0 */
    long mo20993n0();

    /* renamed from: o */
    void mo20995o(d dVar);

    /* renamed from: p */
    C24006f0 mo20997p();

    /* renamed from: q */
    boolean mo70631q();

    /* renamed from: r */
    int mo21000r();

    void release();

    /* renamed from: s */
    boolean mo70634s(int i14);

    void stop();

    /* renamed from: t */
    void mo70635t(C24023t c24023t);

    /* renamed from: u */
    C24004e0 mo21005u();

    /* renamed from: v */
    boolean mo21007v();

    /* renamed from: w */
    void mo21009w(boolean z14);

    /* renamed from: x */
    long mo21010x();

    /* renamed from: y */
    long mo70641y();

    /* renamed from: z */
    int mo21011z();
}
