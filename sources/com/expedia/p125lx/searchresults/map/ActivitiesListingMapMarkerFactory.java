package com.expedia.p125lx.searchresults.map;

import android.content.Context;
import android.content.res.Resources;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MarkerFactory;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expedia.p125lx.C16007R;
import com.p063eg.shareduicomponents.common.C9064R;
import jr1.C37918i;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vc3.C77651h;
import vc3.C77656m;
import vc3.EGDSMapPinData;

/* compiled from: ActivitiesListingMapMarkerFactory.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/lx/searchresults/map/ActivitiesListingMapMarkerFactory;", "Lcom/expedia/android/maps/api/MarkerFactory;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "generateClusterMarker", "Lcom/expedia/android/maps/api/EGMarker;", "cluster", "Lcom/expedia/android/maps/clustering/EGMapCluster;", "generateEGMarker", "mapFeature", "Lcom/expedia/android/maps/api/MapFeature;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ActivitiesListingMapMarkerFactory implements MarkerFactory {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public ActivitiesListingMapMarkerFactory(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.android.maps.api.MarkerFactory
    @NotNull
    public EGMarker generateClusterMarker(@NotNull EGMapCluster cluster) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        String quantityString = this.context.getResources().getQuantityString(C16007R.plurals.cluster_number_of_activities_TEMPLATE, cluster.getMapFeatures().size(), Integer.valueOf(cluster.getMapFeatures().size()));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return C37918i.m113621q(new EGDSMapPinData(false, false, C77651h.f316714a, quantityString, null, 0, null, null, 243, null), cluster, C37921a.m113653e(this.context.getResources().getString(C9064R.string.map_pin_content_description_TEMPLATE)).m113662l("product", quantityString).m113657b().toString());
    }

    @Override // com.expedia.android.maps.api.MarkerFactory
    @NotNull
    public EGMarker generateEGMarker(@NotNull MapFeature mapFeature) {
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        return C37918i.m113623s(new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), C77656m.f316720a, mapFeature.getPrice(), null, 0, null, null, 240, null), mapFeature, C37921a.m113653e(this.context.getResources().getString(C9064R.string.map_pin_content_description_TEMPLATE)).m113662l("product", mapFeature.getName() + ". " + mapFeature.getPrice()).m113657b().toString());
    }
}
