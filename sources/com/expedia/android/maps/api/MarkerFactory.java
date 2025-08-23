package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.clustering.EGMapCluster;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MarkerFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/android/maps/api/MarkerFactory;", "", "generateEGMarker", "Lcom/expedia/android/maps/api/EGMarker;", "mapFeature", "Lcom/expedia/android/maps/api/MapFeature;", "generateClusterMarker", "cluster", "Lcom/expedia/android/maps/clustering/EGMapCluster;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface MarkerFactory {
    EGMarker generateClusterMarker(@NotNull EGMapCluster cluster);

    EGMarker generateEGMarker(@NotNull MapFeature mapFeature);
}
