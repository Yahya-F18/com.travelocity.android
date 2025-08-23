package com.expedia.android.maps.api.configuration;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.extensions.style.MapThemeConfig;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGMapStyleConfiguration.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/android/maps/api/configuration/DefaultEGMapStyleConfiguration;", "", "<init>", "()V", "compassEnabled", "", "indoorEnabled", "buildingsEnabled", "userLocationEnabled", "userLocationButtonEnabled", "googleMapStyleId", "", "mapboxStyleId", "googleMapDarkModeStyleId", "mapboxDarkModeStyleId", "mapTheme", "Lcom/expedia/android/maps/extensions/style/MapThemeConfig;", "getMapTheme", "()Lcom/expedia/android/maps/extensions/style/MapThemeConfig;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DefaultEGMapStyleConfiguration {
    public static final int $stable = 0;
    public static final boolean buildingsEnabled = false;
    public static final boolean compassEnabled = true;

    @NotNull
    public static final String googleMapDarkModeStyleId = "8de2bcaae873dd52";

    @NotNull
    public static final String googleMapStyleId = "8fb2bb96c4b72c5c";
    public static final boolean indoorEnabled = false;

    @NotNull
    public static final String mapboxDarkModeStyleId = "mapbox://styles/mapbox/dark-v10";

    @NotNull
    public static final String mapboxStyleId = "mapbox://styles/expedia-geo/ckz78s7p9000m14o8qp1bk0vg";
    public static final boolean userLocationButtonEnabled = false;
    public static final boolean userLocationEnabled = false;

    @NotNull
    public static final DefaultEGMapStyleConfiguration INSTANCE = new DefaultEGMapStyleConfiguration();

    @NotNull
    private static final MapThemeConfig mapTheme = MapThemeConfig.AUTO;

    private DefaultEGMapStyleConfiguration() {
    }

    @NotNull
    public final MapThemeConfig getMapTheme() {
        return mapTheme;
    }
}
