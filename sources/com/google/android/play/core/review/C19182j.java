package com.google.android.play.core.review;

import android.os.Bundle;
import gm3.C30376i;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* renamed from: com.google.android.play.core.review.j */
/* loaded from: classes10.dex */
public final class C19182j {

    /* renamed from: a */
    public static final Set f63339a = new HashSet(Arrays.asList("native", "unity"));

    /* renamed from: b */
    public static final Map f63340b = new HashMap();

    /* renamed from: c */
    public static final C30376i f63341c = new C30376i("PlayCoreVersion");

    /* renamed from: a */
    public static Bundle m52219a() {
        Bundle bundle = new Bundle();
        Map mapM52220b = m52220b();
        bundle.putInt("playcore_version_code", ((Integer) mapM52220b.get("java")).intValue());
        if (mapM52220b.containsKey("native")) {
            bundle.putInt("playcore_native_version", ((Integer) mapM52220b.get("native")).intValue());
        }
        if (mapM52220b.containsKey("unity")) {
            bundle.putInt("playcore_unity_version", ((Integer) mapM52220b.get("unity")).intValue());
        }
        return bundle;
    }

    /* renamed from: b */
    public static synchronized Map m52220b() {
        Map map;
        map = f63340b;
        map.put("java", 11004);
        return map;
    }
}
