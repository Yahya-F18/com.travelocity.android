package androidx.media3.exoplayer.drm;

import androidx.media3.exoplayer.drm.InterfaceC4327b;
import java.io.IOException;
import java.util.Map;
import java.util.UUID;
import p399l5.InterfaceC42990b;

/* loaded from: classes.dex */
public interface DrmSession {

    public static class DrmSessionException extends IOException {

        /* renamed from: d */
        public final int f23692d;

        public DrmSessionException(Throwable th4, int i14) {
            super(th4);
            this.f23692d = i14;
        }
    }

    /* renamed from: n */
    static void m20062n(DrmSession drmSession, DrmSession drmSession2) {
        if (drmSession == drmSession2) {
            return;
        }
        if (drmSession2 != null) {
            drmSession2.mo20001s(null);
        }
        if (drmSession != null) {
            drmSession.mo19999q(null);
        }
    }

    int getState();

    /* renamed from: l */
    DrmSessionException mo19995l();

    /* renamed from: m */
    default boolean mo19996m() {
        return false;
    }

    /* renamed from: o */
    InterfaceC42990b mo19997o();

    /* renamed from: p */
    Map<String, String> mo19998p();

    /* renamed from: q */
    void mo19999q(InterfaceC4327b.a aVar);

    /* renamed from: r */
    UUID mo20000r();

    /* renamed from: s */
    void mo20001s(InterfaceC4327b.a aVar);

    /* renamed from: t */
    boolean mo20002t(String str);
}
