package com.expedia.android.maps.p070di.components;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.p070di.scopes.MapFeatureScope;
import com.expedia.android.maps.presenter.EGMapEvent;
import com.expedia.android.maps.presenter.EGMapPresenter;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapFeatureComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\ba\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H&¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/android/maps/di/components/MapFeatureComponent;", "", "providesEGMapPresenter", "Lcom/expedia/android/maps/presenter/EGMapPresenter;", "Lcom/expedia/android/maps/presenter/EGMapEvent;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@MapFeatureScope
/* loaded from: classes3.dex */
public interface MapFeatureComponent {
    @NotNull
    EGMapPresenter<EGMapEvent> providesEGMapPresenter();
}
