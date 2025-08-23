package com.expedia.android.maps.markers;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.MapFeature;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41070m;

/* compiled from: MapFeatureManager.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"thresholdGroup", "", "Lcom/expedia/android/maps/api/MapFeature;", "getThresholdGroup", "(Lcom/expedia/android/maps/api/MapFeature;)Ljava/lang/String;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MapFeatureManagerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String getThresholdGroup(MapFeature mapFeature) {
        Set<String> thresholdGroup = mapFeature.getConfiguration$com_expedia_android_maps().getThresholdGroup();
        return (thresholdGroup != null ? C41070m.m123570e0(thresholdGroup) : null) + "_" + mapFeature.getType();
    }
}
