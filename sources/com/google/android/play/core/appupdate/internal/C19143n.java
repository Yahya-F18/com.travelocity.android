package com.google.android.play.core.appupdate.internal;

import com.expedia.cars.utils.Navigation;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.internal.n */
/* loaded from: classes10.dex */
public final class C19143n {

    /* renamed from: a */
    public static final Set f63269a = new HashSet(Arrays.asList("app_update", Navigation.NAV_CUSTOMER_RECOMMENDATION));

    /* renamed from: b */
    public static final Set f63270b = new HashSet(Arrays.asList("native", "unity"));

    /* renamed from: c */
    public static final Map f63271c = new HashMap();

    /* renamed from: d */
    public static final C19146q f63272d = new C19146q("PlayCoreVersion");

    /* renamed from: a */
    public static synchronized Map m52177a(String str) {
        Map map;
        try {
            map = f63271c;
            if (!map.containsKey("app_update")) {
                HashMap map2 = new HashMap();
                map2.put("java", 11004);
                map.put("app_update", map2);
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return (Map) map.get("app_update");
    }
}
