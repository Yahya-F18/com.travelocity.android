package androidx.media3.exoplayer.drm;

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.drm.DefaultDrmSessionManager;

/* compiled from: DrmUtil.java */
/* renamed from: androidx.media3.exoplayer.drm.d */
/* loaded from: classes.dex */
public final class C4329d {

    /* compiled from: DrmUtil.java */
    /* renamed from: androidx.media3.exoplayer.drm.d$a */
    public static final class a {
        /* renamed from: a */
        public static boolean m20089a(Throwable th4) {
            return th4 instanceof DeniedByServerException;
        }

        /* renamed from: b */
        public static boolean m20090b(Throwable th4) {
            return th4 instanceof DefaultDrmSessionManager.MissingSchemeDataException;
        }

        /* renamed from: c */
        public static boolean m20091c(Throwable th4) {
            return th4 instanceof NotProvisionedException;
        }
    }

    /* compiled from: DrmUtil.java */
    /* renamed from: androidx.media3.exoplayer.drm.d$b */
    public static final class b {
        /* renamed from: a */
        public static boolean m20092a(Throwable th4) {
            return th4 instanceof MediaDrm.MediaDrmStateException;
        }

        /* renamed from: b */
        public static int m20093b(Throwable th4) {
            return C4197k0.m19240b0(C4197k0.m19243c0(((MediaDrm.MediaDrmStateException) th4).getDiagnosticInfo()));
        }
    }

    /* compiled from: DrmUtil.java */
    /* renamed from: androidx.media3.exoplayer.drm.d$c */
    public static final class c {
        /* renamed from: a */
        public static boolean m20094a(Throwable th4) {
            return th4 instanceof MediaDrmResetException;
        }
    }

    /* renamed from: a */
    public static int m20088a(Exception exc, int i14) {
        int i15 = C4197k0.f23020a;
        if (i15 >= 21 && b.m20092a(exc)) {
            return b.m20093b(exc);
        }
        if (i15 >= 23 && c.m20094a(exc)) {
            return 6006;
        }
        if (i15 >= 18 && a.m20091c(exc)) {
            return 6002;
        }
        if (i15 >= 18 && a.m20089a(exc)) {
            return 6007;
        }
        if (exc instanceof UnsupportedDrmException) {
            return 6001;
        }
        if (i15 >= 18 && a.m20090b(exc)) {
            return 6003;
        }
        if (exc instanceof KeysExpiredException) {
            return 6008;
        }
        if (i14 == 1) {
            return 6006;
        }
        if (i14 == 2) {
            return 6004;
        }
        if (i14 == 3) {
            return 6002;
        }
        throw new IllegalArgumentException();
    }
}
