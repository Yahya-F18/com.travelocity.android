package com.expedia.android.maps.common;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.configuration.EGMapFeatureConfiguration;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapFeatureConfigurationInterfaces.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/maps/common/EGMapFeatureConfigurationProvider;", "", "placeFeatureConfiguration", "Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;", "getPlaceFeatureConfiguration", "()Lcom/expedia/android/maps/api/configuration/EGMapFeatureConfiguration;", "propertyFeatureConfiguration", "getPropertyFeatureConfiguration", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGMapFeatureConfigurationProvider {
    @NotNull
    EGMapFeatureConfiguration getPlaceFeatureConfiguration();

    @NotNull
    EGMapFeatureConfiguration getPropertyFeatureConfiguration();
}
