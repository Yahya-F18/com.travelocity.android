package com.expedia.android.maps.clustering;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.MapFeature;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapFeatureExtension.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0000\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"isClusteringEnabled", "", "Lcom/expedia/android/maps/api/MapFeature;", "(Lcom/expedia/android/maps/api/MapFeature;)Z", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MapFeatureExtensionKt {
    public static final boolean isClusteringEnabled(@NotNull MapFeature mapFeature) {
        Intrinsics.checkNotNullParameter(mapFeature, "<this>");
        return mapFeature.getConfiguration$com_expedia_android_maps().getMarkerConfiguration().isClusteringEnabled();
    }
}
