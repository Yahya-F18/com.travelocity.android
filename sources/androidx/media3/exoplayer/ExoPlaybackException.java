package androidx.media3.exoplayer;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.C4165a;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.exoplayer.source.InterfaceC4434l;
import com.google.android.gms.location.GeofenceStatusCodes;
import java.io.IOException;
import p200e5.C23997b;
import p200e5.InterfaceC24009h;

/* loaded from: classes.dex */
public final class ExoPlaybackException extends PlaybackException {

    /* renamed from: s */
    @Deprecated
    public static final InterfaceC24009h<ExoPlaybackException> f23236s = new C23997b();

    /* renamed from: t */
    public static final String f23237t = C4197k0.m19193E0(1001);

    /* renamed from: u */
    public static final String f23238u = C4197k0.m19193E0(1002);

    /* renamed from: v */
    public static final String f23239v = C4197k0.m19193E0(1003);

    /* renamed from: w */
    public static final String f23240w = C4197k0.m19193E0(GeofenceStatusCodes.GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION);

    /* renamed from: x */
    public static final String f23241x = C4197k0.m19193E0(1005);

    /* renamed from: y */
    public static final String f23242y = C4197k0.m19193E0(1006);

    /* renamed from: l */
    public final int f23243l;

    /* renamed from: m */
    public final String f23244m;

    /* renamed from: n */
    public final int f23245n;

    /* renamed from: o */
    public final C4165a f23246o;

    /* renamed from: p */
    public final int f23247p;

    /* renamed from: q */
    public final InterfaceC4434l.b f23248q;

    /* renamed from: r */
    public final boolean f23249r;

    public ExoPlaybackException(int i14, Throwable th4, int i15) {
        this(i14, th4, null, i15, null, -1, null, 4, false);
    }

    /* renamed from: d */
    public static ExoPlaybackException m19545d(Throwable th4, String str, int i14, C4165a c4165a, int i15, boolean z14, int i16) {
        if (c4165a == null) {
            i15 = 4;
        }
        return new ExoPlaybackException(1, th4, null, i16, str, i14, c4165a, i15, z14);
    }

    /* renamed from: e */
    public static ExoPlaybackException m19546e(IOException iOException, int i14) {
        return new ExoPlaybackException(0, iOException, i14);
    }

    /* renamed from: f */
    public static ExoPlaybackException m19547f(RuntimeException runtimeException, int i14) {
        return new ExoPlaybackException(2, runtimeException, i14);
    }

    /* renamed from: g */
    public static String m19548g(int i14, String str, String str2, int i15, C4165a c4165a, int i16) {
        String str3;
        if (i14 == 0) {
            str3 = "Source error";
        } else if (i14 != 1) {
            str3 = i14 != 3 ? "Unexpected runtime error" : "Remote error";
        } else {
            str3 = str2 + " error, index=" + i15 + ", format=" + c4165a + ", format_supported=" + C4197k0.m19246d0(i16);
        }
        if (TextUtils.isEmpty(str)) {
            return str3;
        }
        return str3 + ": " + str;
    }

    /* renamed from: c */
    public ExoPlaybackException m19549c(InterfaceC4434l.b bVar) {
        return new ExoPlaybackException((String) C4197k0.m19260i(getMessage()), getCause(), this.f22710d, this.f23243l, this.f23244m, this.f23245n, this.f23246o, this.f23247p, bVar, this.f22711e, this.f23249r);
    }

    public ExoPlaybackException(int i14, Throwable th4, String str, int i15, String str2, int i16, C4165a c4165a, int i17, boolean z14) {
        this(m19548g(i14, str, str2, i16, c4165a, i17), th4, i15, i14, str2, i16, c4165a, i17, null, SystemClock.elapsedRealtime(), z14);
    }

    public ExoPlaybackException(String str, Throwable th4, int i14, int i15, String str2, int i16, C4165a c4165a, int i17, InterfaceC4434l.b bVar, long j14, boolean z14) {
        super(str, th4, i14, j14);
        C4176a.m19070a(!z14 || i15 == 1);
        C4176a.m19070a(th4 != null || i15 == 3);
        this.f23243l = i15;
        this.f23244m = str2;
        this.f23245n = i16;
        this.f23246o = c4165a;
        this.f23247p = i17;
        this.f23248q = bVar;
        this.f23249r = z14;
    }
}
