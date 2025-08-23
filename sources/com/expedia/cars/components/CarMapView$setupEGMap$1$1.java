package com.expedia.cars.components;

import com.expedia.android.maps.api.EGMapFeatureClickedListener;
import com.expedia.android.maps.api.MapFeature;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CarMapView.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public /* synthetic */ class CarMapView$setupEGMap$1$1 implements EGMapFeatureClickedListener, FunctionAdapter {
    final /* synthetic */ CarMapView $tmp0;

    public CarMapView$setupEGMap$1$1(CarMapView carMapView) {
        this.$tmp0 = carMapView;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof EGMapFeatureClickedListener) && (obj instanceof FunctionAdapter)) {
            return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.FunctionAdapter
    public final Function<?> getFunctionDelegate() {
        return new FunctionReferenceImpl(1, this.$tmp0, CarMapView.class, "onMapFeatureClick", "onMapFeatureClick(Lcom/expedia/android/maps/api/MapFeature;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }

    @Override // com.expedia.android.maps.api.EGMapFeatureClickedListener
    public final void onMapFeatureClick(MapFeature p04) {
        Intrinsics.checkNotNullParameter(p04, "p0");
        this.$tmp0.onMapFeatureClick(p04);
    }
}
