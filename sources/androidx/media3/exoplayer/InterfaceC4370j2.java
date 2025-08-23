package androidx.media3.exoplayer;

import android.annotation.SuppressLint;
import androidx.media3.common.C4165a;

/* compiled from: RendererCapabilities.java */
/* renamed from: androidx.media3.exoplayer.j2 */
/* loaded from: classes.dex */
public interface InterfaceC4370j2 {

    /* compiled from: RendererCapabilities.java */
    /* renamed from: androidx.media3.exoplayer.j2$a */
    public interface a {
        /* renamed from: b */
        void mo20574b(InterfaceC4366i2 interfaceC4366i2);
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: A */
    static int m20564A(int i14) {
        return i14 & 384;
    }

    /* renamed from: E */
    static int m20565E(int i14, int i15, int i16, int i17, int i18) {
        return m20571r(i14, i15, i16, i17, i18, 0);
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: F */
    static int m20566F(int i14) {
        return i14 & 32;
    }

    /* renamed from: h */
    static int m20567h(int i14) {
        return m20568k(i14, 0, 0, 0);
    }

    /* renamed from: k */
    static int m20568k(int i14, int i15, int i16, int i17) {
        return m20571r(i14, i15, i16, 0, 128, i17);
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: l */
    static int m20569l(int i14) {
        return i14 & 24;
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: o */
    static int m20570o(int i14) {
        return i14 & 3584;
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: r */
    static int m20571r(int i14, int i15, int i16, int i17, int i18, int i19) {
        return i14 | i15 | i16 | i17 | i18 | i19;
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: t */
    static int m20572t(int i14) {
        return i14 & 64;
    }

    @SuppressLint({"WrongConstant"})
    /* renamed from: y */
    static int m20573y(int i14) {
        return i14 & 7;
    }

    /* renamed from: N */
    int mo19948N() throws ExoPlaybackException;

    /* renamed from: a */
    int mo785a(C4165a c4165a) throws ExoPlaybackException;

    String getName();

    /* renamed from: i */
    int mo19964i();

    /* renamed from: z */
    default void mo19974z() {
    }

    /* renamed from: K */
    default void mo19947K(a aVar) {
    }
}
