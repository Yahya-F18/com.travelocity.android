package com.expedia.android.maps.p070di.components;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.p070di.scopes.MapFeatureViewScope;
import com.expedia.android.maps.view.EGMapView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapFeatureViewComponent.kt */
@MapFeatureViewScope
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\ba\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/android/maps/di/components/MapFeatureViewComponent;", "", "inject", "", "view", "Lcom/expedia/android/maps/view/EGMapView;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface MapFeatureViewComponent {
    void inject(@NotNull EGMapView view);
}
