package androidx.media3.exoplayer;

import androidx.media3.common.C4165a;
import androidx.media3.common.util.InterfaceC4182d;
import androidx.media3.exoplayer.C4347g2;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import java.io.IOException;
import p200e5.AbstractC23998b0;
import p425m5.C46288v3;
import p632u5.InterfaceC74776c0;

/* compiled from: Renderer.java */
/* renamed from: androidx.media3.exoplayer.i2 */
/* loaded from: classes.dex */
public interface InterfaceC4366i2 extends C4347g2.b {

    /* compiled from: Renderer.java */
    /* renamed from: androidx.media3.exoplayer.i2$a */
    public interface a {
        /* renamed from: a */
        void mo20342a();

        /* renamed from: b */
        void mo20343b();
    }

    /* renamed from: B */
    void mo19942B(C4374k2 c4374k2, C4165a[] c4165aArr, InterfaceC74776c0 interfaceC74776c0, long j14, boolean z14, boolean z15, long j15, long j16, InterfaceC4434l.b bVar) throws ExoPlaybackException;

    /* renamed from: D */
    void mo19943D();

    /* renamed from: G */
    void mo19944G(int i14, C46288v3 c46288v3, InterfaceC4182d interfaceC4182d);

    /* renamed from: H */
    void mo19945H() throws IOException;

    /* renamed from: J */
    InterfaceC4370j2 mo19946J();

    /* renamed from: O */
    void mo19949O(C4165a[] c4165aArr, InterfaceC74776c0 interfaceC74776c0, long j14, long j15, InterfaceC4434l.b bVar) throws ExoPlaybackException;

    /* renamed from: b */
    boolean mo786b();

    /* renamed from: c */
    void mo19961c();

    /* renamed from: f */
    void mo788f(long j14, long j15) throws ExoPlaybackException;

    /* renamed from: g */
    InterfaceC74776c0 mo19963g();

    String getName();

    int getState();

    /* renamed from: i */
    int mo19964i();

    boolean isReady();

    /* renamed from: j */
    boolean mo19965j();

    /* renamed from: q */
    boolean mo19970q();

    void reset();

    /* renamed from: s */
    void mo19971s(AbstractC23998b0 abstractC23998b0);

    void start() throws ExoPlaybackException;

    void stop();

    /* renamed from: v */
    long mo19972v();

    /* renamed from: w */
    void mo19973w(long j14) throws ExoPlaybackException;

    /* renamed from: x */
    InterfaceC4377l1 mo19815x();

    /* renamed from: C */
    default void mo20549C() {
    }

    default void release() {
    }

    /* renamed from: M */
    default void mo20550M(float f14, float f15) throws ExoPlaybackException {
    }
}
