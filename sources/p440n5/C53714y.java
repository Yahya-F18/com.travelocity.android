package p440n5;

import android.util.Pair;
import androidx.media3.exoplayer.drm.DrmSession;
import java.util.Map;

/* compiled from: WidevineUtil.java */
/* renamed from: n5.y */
/* loaded from: classes.dex */
public final class C53714y {
    /* renamed from: a */
    public static long m168373a(Map<String, String> map, String str) {
        if (map == null) {
            return -9223372036854775807L;
        }
        try {
            String str2 = map.get(str);
            if (str2 != null) {
                return Long.parseLong(str2);
            }
            return -9223372036854775807L;
        } catch (NumberFormatException unused) {
            return -9223372036854775807L;
        }
    }

    /* renamed from: b */
    public static Pair<Long, Long> m168374b(DrmSession drmSession) {
        Map<String, String> mapMo19998p = drmSession.mo19998p();
        if (mapMo19998p == null) {
            return null;
        }
        return new Pair<>(Long.valueOf(m168373a(mapMo19998p, "LicenseDurationRemaining")), Long.valueOf(m168373a(mapMo19998p, "PlaybackDurationRemaining")));
    }
}
