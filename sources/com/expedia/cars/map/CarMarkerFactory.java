package com.expedia.cars.map;

import android.content.Context;
import android.graphics.Bitmap;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.MarkerFactory;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expedia.cars.utils.MapFilterPill;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.Metadata;
import kotlin.collections.C41080w;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ob3.C57261c;
import org.jetbrains.annotations.NotNull;
import vc3.C77648e;
import vc3.C77656m;
import vc3.EGDSMapPinData;

/* compiled from: CarDataMapFactory.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/cars/map/CarMarkerFactory;", "Lcom/expedia/android/maps/api/MarkerFactory;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "generateClusterMarker", "Lcom/expedia/android/maps/api/EGMarker;", "cluster", "Lcom/expedia/android/maps/clustering/EGMapCluster;", "generateEGMarker", "mapFeature", "Lcom/expedia/android/maps/api/MapFeature;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarMarkerFactory implements MarkerFactory {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public CarMarkerFactory(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.android.maps.api.MarkerFactory
    @NotNull
    public EGMarker generateClusterMarker(@NotNull EGMapCluster cluster) {
        Intrinsics.checkNotNullParameter(cluster, "cluster");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return new EGMarker.BitmapMarker(bitmapCreateBitmap, cluster, (String) null, 4, (DefaultConstructorMarker) null);
    }

    @Override // com.expedia.android.maps.api.MarkerFactory
    @NotNull
    public EGMarker generateEGMarker(@NotNull MapFeature mapFeature) {
        Intrinsics.checkNotNullParameter(mapFeature, "mapFeature");
        if (Intrinsics.m123810e(mapFeature.getQualifiers(), C41080w.m123628d(MapFilterPill.CAR_MARKER))) {
            return new EGMarker.BitmapMarker(C57261c.f227248a.m178540e(new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), C77656m.f316720a, mapFeature.getPrice(), null, 0, null, null, 240, null), this.context), mapFeature, (String) null, 4, (DefaultConstructorMarker) null);
        }
        return new EGMarker.BitmapMarker(C57261c.f227248a.m178538c(new EGDSMapPinData(mapFeature.getIsHighlighted(), mapFeature.getShouldShowPreferred(), new C77648e(C18376R.drawable.icon__circle_filled), "", null, 0, null, null, 240, null), this.context), mapFeature, (String) null, 4, (DefaultConstructorMarker) null);
    }
}
