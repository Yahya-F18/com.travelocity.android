package androidx.media3.exoplayer.drm;

import android.os.Looper;
import androidx.media3.common.C4165a;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.InterfaceC4327b;
import androidx.media3.exoplayer.drm.InterfaceC4328c;
import p425m5.C46288v3;

/* compiled from: DrmSessionManager.java */
/* renamed from: androidx.media3.exoplayer.drm.c */
/* loaded from: classes.dex */
public interface InterfaceC4328c {

    /* renamed from: a */
    public static final InterfaceC4328c f23708a;

    /* renamed from: b */
    @Deprecated
    public static final InterfaceC4328c f23709b;

    static {
        a aVar = new a();
        f23708a = aVar;
        f23709b = aVar;
    }

    /* renamed from: c */
    int mo20042c(C4165a c4165a);

    /* renamed from: d */
    void mo20043d(Looper looper, C46288v3 c46288v3);

    /* renamed from: e */
    DrmSession mo20044e(InterfaceC4327b.a aVar, C4165a c4165a);

    /* renamed from: f */
    default b mo20045f(InterfaceC4327b.a aVar, C4165a c4165a) {
        return b.f23710a;
    }

    /* compiled from: DrmSessionManager.java */
    /* renamed from: androidx.media3.exoplayer.drm.c$b */
    public interface b {

        /* renamed from: a */
        public static final b f23710a = new b() { // from class: n5.p
            @Override // androidx.media3.exoplayer.drm.InterfaceC4328c.b
            public final void release() {
                InterfaceC4328c.b.m20087a();
            }
        };

        void release();

        /* renamed from: a */
        static /* synthetic */ void m20087a() {
        }
    }

    /* renamed from: b */
    default void mo20041b() {
    }

    default void release() {
    }

    /* compiled from: DrmSessionManager.java */
    /* renamed from: androidx.media3.exoplayer.drm.c$a */
    public class a implements InterfaceC4328c {
        @Override // androidx.media3.exoplayer.drm.InterfaceC4328c
        /* renamed from: c */
        public int mo20042c(C4165a c4165a) {
            return c4165a.f22779o != null ? 1 : 0;
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC4328c
        /* renamed from: e */
        public DrmSession mo20044e(InterfaceC4327b.a aVar, C4165a c4165a) {
            if (c4165a.f22779o == null) {
                return null;
            }
            return new C4331f(new DrmSession.DrmSessionException(new UnsupportedDrmException(1), 6001));
        }

        @Override // androidx.media3.exoplayer.drm.InterfaceC4328c
        /* renamed from: d */
        public void mo20043d(Looper looper, C46288v3 c46288v3) {
        }
    }
}
