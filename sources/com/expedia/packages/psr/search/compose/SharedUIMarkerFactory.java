package com.expedia.packages.psr.search.compose;

import android.content.Context;
import android.content.res.Resources;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MarkerFactory;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expedia.hotels.C15181R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ob3.C57261c;
import org.jetbrains.annotations.NotNull;
import vc3.C77651h;
import vc3.C77656m;
import vc3.EGDSMapPinData;

/* compiled from: SharedUIMarkerFactory.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0012\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/packages/psr/search/compose/SharedUIMarkerFactory;", "Lcom/expedia/android/maps/api/MarkerFactory;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "generateClusterMarker", "Lcom/expedia/android/maps/api/EGMarker;", "cluster", "Lcom/expedia/android/maps/clustering/EGMapCluster;", "generateEGMarker", "mapFeature", "Lcom/expedia/android/maps/api/MapFeature;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SharedUIMarkerFactory implements MarkerFactory {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public SharedUIMarkerFactory(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.android.maps.api.MarkerFactory
    @NotNull
    public EGMarker generateClusterMarker(@NotNull EGMapCluster cluster) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        String quantityString = this.context.getResources().getQuantityString(C15181R.plurals.cluster_number_of_properties_TEMPLATE, cluster.getMapFeatures().size(), Integer.valueOf(cluster.getMapFeatures().size()));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        return new EGMarker.BitmapMarker(C57261c.f227248a.m178537b(new EGDSMapPinData(false, false, C77651h.f316714a, quantityString, null, 0, null, null, 243, null), this.context), cluster, (String) null, 4, (DefaultConstructorMarker) null);
    }

    @Override // com.expedia.android.maps.api.MarkerFactory
    public EGMarker generateEGMarker(@NotNull MapFeature mapFeature) {
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        return new EGMarker.BitmapMarker(C57261c.f227248a.m178540e(new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), C77656m.f316720a, mapFeature.getPrice(), null, 0, null, null, 240, null), this.context), mapFeature, (String) null, 4, (DefaultConstructorMarker) null);
    }
}
