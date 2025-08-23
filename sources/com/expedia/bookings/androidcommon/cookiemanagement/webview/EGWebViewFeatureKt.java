package com.expedia.bookings.androidcommon.cookiemanagement.webview;

import android.os.Build;
import android.os.Bundle;
import com.expedia.android.maps.logger.LogExceptionEvents;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGWebViewFeature.kt */
@Metadata(m122959d1 = {"\u00004\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u001a\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007*\u00020\bH\u0002\u001a&\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0007*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007H\u0002\u001aH\u0010\u000b\u001a\u00020\f*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\r2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0007H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"PRIMARY_CPU_ABI", "", "ARM_64", "INCOMPATIBLE_WEBVIEW_STATE", "importantKeys", "", "toMap", "", "Landroid/os/Bundle;", "retainOnlyPrimitivesAndStrings", "", "populateFrom", "", "", "applicationInfoFieldMap", "setting", "", "applicationInfoMetadata", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class EGWebViewFeatureKt {

    @NotNull
    private static final String ARM_64 = "arm64";

    @NotNull
    private static final String INCOMPATIBLE_WEBVIEW_STATE = "IncompatibleWebviewState";

    @NotNull
    private static final String PRIMARY_CPU_ABI = "primaryCpuAbi";

    @NotNull
    private static final List<String> importantKeys = C41063f.m123530q("category", "className", "compileSdkVersion", "compileSdkVersionCodename", "dataDir", "enabled", "flags", "installLocation", "minSdkVersion", "nativeLibraryDir", PRIMARY_CPU_ABI, "privateFlags", "processName", "sourceDir", "targetSdkVersion", "taskAffinity", "versionCode", "name", "packageName");

    /* JADX INFO: Access modifiers changed from: private */
    public static final void populateFrom(Map<String, String> map, Map<String, String> map2, int i14, Map<String, String> map3) {
        map.putAll(map2);
        map.putAll(map3);
        map.put("setting", String.valueOf(i14));
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.checkNotNullExpressionValue(MANUFACTURER, "MANUFACTURER");
        map.put(LogExceptionEvents.MANUFACTURER, MANUFACTURER);
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        map.put("MODEL", MODEL);
        map.put(LogExceptionEvents.SDK_VERSION, String.valueOf(Build.VERSION.SDK_INT));
        String[] SUPPORTED_ABIS = Build.SUPPORTED_ABIS;
        Intrinsics.checkNotNullExpressionValue(SUPPORTED_ABIS, "SUPPORTED_ABIS");
        map.put("SUPPORTED_ABIS", ArraysKt___ArraysKt.m123285w0(SUPPORTED_ABIS, ", ", null, null, 0, null, null, 62, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, String> retainOnlyPrimitivesAndStrings(Map<String, ? extends Object> map) {
        Pair pairM122991a;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            if ((value instanceof Integer) || (value instanceof Long) || (value instanceof Boolean)) {
                pairM122991a = TuplesKt.m122991a(entry.getKey(), String.valueOf(entry.getValue()));
            } else if (value instanceof String) {
                String key = entry.getKey();
                Object value2 = entry.getValue();
                Intrinsics.m123813h(value2, "null cannot be cast to non-null type kotlin.String");
                pairM122991a = TuplesKt.m122991a(key, (String) value2);
            } else {
                pairM122991a = null;
            }
            if (pairM122991a != null) {
                arrayList.add(pairM122991a);
            }
        }
        return C41077t.m123602v(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map<String, String> toMap(Bundle bundle) {
        LinkedHashMap linkedHashMap;
        Set<String> setKeySet = bundle.keySet();
        if (setKeySet != null) {
            Set<String> set = setKeySet;
            linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(set, 10)), 16));
            for (Object obj : set) {
                linkedHashMap.put(obj, bundle.getString((String) obj));
            }
        } else {
            linkedHashMap = null;
        }
        return linkedHashMap == null ? C41077t.m123590j() : linkedHashMap;
    }
}
