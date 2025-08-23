package com.expedia.android.maps.api.delegate;

import android.content.Context;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGMapDelegate;
import com.expedia.android.maps.api.configuration.EGMapStyleConfiguration;
import com.expedia.android.maps.view.MapProviderConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapStyleDelegate.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0012H&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u0004\u0018\u00010\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/android/maps/api/delegate/EGMapStyleDelegate;", "Lcom/expedia/android/maps/api/EGMapDelegate;", "styleConfiguration", "Lcom/expedia/android/maps/api/configuration/EGMapStyleConfiguration;", "getStyleConfiguration", "()Lcom/expedia/android/maps/api/configuration/EGMapStyleConfiguration;", "curMapProvider", "Lcom/expedia/android/maps/view/MapProviderConfig;", "getCurMapProvider", "()Lcom/expedia/android/maps/view/MapProviderConfig;", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "switchMapProvider", "", "mapProvider", "styleId", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGMapStyleDelegate extends EGMapDelegate {
    Context getContext();

    @NotNull
    MapProviderConfig getCurMapProvider();

    @NotNull
    EGMapStyleConfiguration getStyleConfiguration();

    void switchMapProvider(@NotNull MapProviderConfig mapProvider, @NotNull String styleId);
}
