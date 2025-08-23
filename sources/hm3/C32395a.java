package hm3;

import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* renamed from: hm3.a */
/* loaded from: classes10.dex */
public final class C32395a {

    /* renamed from: a */
    public static final Map f121853a;

    /* renamed from: b */
    public static final Map f121854b;

    static {
        HashMap map = new HashMap();
        f121853a = map;
        HashMap map2 = new HashMap();
        f121854b = map2;
        map.put(-1, "The Play Store app is either not installed or not the official version.");
        map.put(-2, "Call first requestReviewFlow to get the ReviewInfo.");
        map.put(-100, "Retry with an exponential backoff. Consider filing a bug if fails consistently.");
        map2.put(-1, "PLAY_STORE_NOT_FOUND");
        map2.put(-2, "INVALID_REQUEST");
        map2.put(-100, "INTERNAL_ERROR");
    }

    /* renamed from: a */
    public static String m95946a(int i14) {
        Map map = f121853a;
        Integer numValueOf = Integer.valueOf(i14);
        if (!map.containsKey(numValueOf)) {
            return "";
        }
        return ((String) map.get(numValueOf)) + " (https://developer.android.com/reference/com/google/android/play/core/review/model/ReviewErrorCode.html#" + ((String) f121854b.get(numValueOf)) + ")";
    }
}
