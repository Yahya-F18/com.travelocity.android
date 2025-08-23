package com.expedia.android.maps.api;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.configuration.EGMapClusteringConfiguration;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import com.expedia.android.maps.clustering.ClusterAlgorithm;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* compiled from: MapFeature.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a,\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¨\u0006\b"}, m122960d2 = {"isClusteringEnabled", "", "config", "Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;", "clusterQualifier", "", "", "qualifier", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MapFeatureKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isClusteringEnabled(EGMapFeatureConfiguration eGMapFeatureConfiguration, Set<String> set, Set<String> set2) {
        ClusterAlgorithm algorithm;
        Set<String> excludedQualifiers;
        Set setA0;
        EGMapClusteringConfiguration eGMapClusteringConfiguration = eGMapFeatureConfiguration.getClusteringConfiguration().get(set);
        if (eGMapClusteringConfiguration == null || (algorithm = eGMapClusteringConfiguration.getAlgorithm()) == null) {
            algorithm = ClusterAlgorithm.NON_HIERARCHICAL_DISTANCE_BASED;
        }
        return (algorithm != ClusterAlgorithm.NONE) && ((eGMapClusteringConfiguration == null || (excludedQualifiers = eGMapClusteringConfiguration.getExcludedQualifiers()) == null || (setA0 = CollectionsKt.m123296A0(excludedQualifiers, set2)) == null) ? true : setA0.isEmpty()) && !eGMapFeatureConfiguration.getClusteringConfiguration().isEmpty();
    }
}
