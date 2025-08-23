package com.expedia.android.maps.extensions.style;

import android.content.Context;
import androidx.appcompat.app.AbstractC1565g;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.configuration.EGMapStyleConfiguration;
import com.expedia.android.maps.api.delegate.EGMapStyleDelegate;
import com.expedia.android.maps.presenter.EGMapEvent;
import com.expedia.android.maps.view.MapProviderConfig;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: StyleExtension.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u0014\u0010)\u001a\u00020**\u00020\u00032\u0006\u0010+\u001a\u00020,H\u0000\u001a\u001a\u0010-\u001a\u00020**\u00020\u00032\u0006\u0010.\u001a\u00020/2\u0006\u0010+\u001a\u00020,\u001a\u001e\u00100\u001a\u00020\u001a*\u00020\u00032\b\u00101\u001a\u0004\u0018\u0001022\u0006\u0010+\u001a\u00020,H\u0000\u001a.\u00103\u001a\u00020**\u00020\u00032\u0006\u00104\u001a\u00020/2\u0006\u00105\u001a\u00020/2\b\b\u0002\u00106\u001a\u00020\b2\u0006\u0010+\u001a\u00020,H\u0002\u001a,\u00107\u001a\u00020**\u00020\u00032\u0006\u00101\u001a\u0002022\u0006\u00108\u001a\u00020\u001a2\u0006\u00109\u001a\u00020\b2\u0006\u0010+\u001a\u00020,H\u0002\u001a\u0016\u0010:\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010+\u001a\u00020,\"(\u0010\u0002\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007\"(\u0010\t\u001a\u00020\b*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\"(\u0010\u000e\u001a\u00020\b*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\r\"(\u0010\u0011\u001a\u00020\b*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\r\"(\u0010\u0014\u001a\u00020\b*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\r\"(\u0010\u0017\u001a\u00020\b*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\r\"(\u0010\u001b\u001a\u00020\u001a*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u001a8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f\"(\u0010 \u001a\u00020\u001a*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u001a8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001f\"(\u0010#\u001a\u00020\u001a*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u001a8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001f\"(\u0010&\u001a\u00020\u001a*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u001a8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b'\u0010\u001d\"\u0004\b(\u0010\u001f¨\u0006;"}, m122960d2 = {"value", "Lcom/expedia/android/maps/extensions/style/MapThemeConfig;", "mapTheme", "Lcom/expedia/android/maps/api/delegate/EGMapStyleDelegate;", "getMapTheme", "(Lcom/expedia/android/maps/api/delegate/EGMapStyleDelegate;)Lcom/expedia/android/maps/extensions/style/MapThemeConfig;", "setMapTheme", "(Lcom/expedia/android/maps/api/delegate/EGMapStyleDelegate;Lcom/expedia/android/maps/extensions/style/MapThemeConfig;)V", "", "compassEnabled", "getCompassEnabled", "(Lcom/expedia/android/maps/api/delegate/EGMapStyleDelegate;)Z", "setCompassEnabled", "(Lcom/expedia/android/maps/api/delegate/EGMapStyleDelegate;Z)V", "indoorEnabled", "getIndoorEnabled", "setIndoorEnabled", "userLocationEnabled", "getUserLocationEnabled", "setUserLocationEnabled", "userLocationButtonEnabled", "getUserLocationButtonEnabled", "setUserLocationButtonEnabled", "buildingsEnabled", "getBuildingsEnabled", "setBuildingsEnabled", "", "googleMapStyleId", "getGoogleMapStyleId", "(Lcom/expedia/android/maps/api/delegate/EGMapStyleDelegate;)Ljava/lang/String;", "setGoogleMapStyleId", "(Lcom/expedia/android/maps/api/delegate/EGMapStyleDelegate;Ljava/lang/String;)V", "mapboxStyleId", "getMapboxStyleId", "setMapboxStyleId", "googleMapDarkModeStyleId", "getGoogleMapDarkModeStyleId", "setGoogleMapDarkModeStyleId", "mapboxDarkModeStyleId", "getMapboxDarkModeStyleId", "setMapboxDarkModeStyleId", "initStyle", "", "context", "Landroid/content/Context;", "setEGMapStyleConfiguration", "configuration", "Lcom/expedia/android/maps/api/configuration/EGMapStyleConfiguration;", "getStyleForMapProvider", "mapProvider", "Lcom/expedia/android/maps/view/MapProviderConfig;", "setState", "referenceConfig", "newConfig", "isInit", "updateActiveTheme", "newStyle", "isDark", "isDarkModeEnabled", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class StyleExtensionKt {

    /* compiled from: StyleExtension.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[MapProviderConfig.values().length];
            try {
                iArr[MapProviderConfig.GOOGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MapProviderConfig.MAPBOX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[MapThemeConfig.values().length];
            try {
                iArr2[MapThemeConfig.LIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[MapThemeConfig.DARK.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public static final boolean getBuildingsEnabled(@NotNull EGMapStyleDelegate eGMapStyleDelegate) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        return eGMapStyleDelegate.getStyleConfiguration().getBuildingsEnabled();
    }

    public static final boolean getCompassEnabled(@NotNull EGMapStyleDelegate eGMapStyleDelegate) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        return eGMapStyleDelegate.getStyleConfiguration().getCompassEnabled();
    }

    @NotNull
    public static final String getGoogleMapDarkModeStyleId(@NotNull EGMapStyleDelegate eGMapStyleDelegate) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        return eGMapStyleDelegate.getStyleConfiguration().getGoogleMapDarkStyleId();
    }

    @NotNull
    public static final String getGoogleMapStyleId(@NotNull EGMapStyleDelegate eGMapStyleDelegate) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        return eGMapStyleDelegate.getStyleConfiguration().getGoogleMapStyleId();
    }

    public static final boolean getIndoorEnabled(@NotNull EGMapStyleDelegate eGMapStyleDelegate) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        return eGMapStyleDelegate.getStyleConfiguration().getIndoorEnabled();
    }

    @NotNull
    public static final MapThemeConfig getMapTheme(@NotNull EGMapStyleDelegate eGMapStyleDelegate) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        return eGMapStyleDelegate.getStyleConfiguration().getMapTheme();
    }

    @NotNull
    public static final String getMapboxDarkModeStyleId(@NotNull EGMapStyleDelegate eGMapStyleDelegate) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        return eGMapStyleDelegate.getStyleConfiguration().getMapboxDarkStyleId();
    }

    @NotNull
    public static final String getMapboxStyleId(@NotNull EGMapStyleDelegate eGMapStyleDelegate) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        return eGMapStyleDelegate.getStyleConfiguration().getMapboxStyleId();
    }

    @NotNull
    public static final String getStyleForMapProvider(@NotNull EGMapStyleDelegate eGMapStyleDelegate, MapProviderConfig mapProviderConfig, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (mapProviderConfig == null) {
            mapProviderConfig = eGMapStyleDelegate.getCurMapProvider();
        }
        int i14 = WhenMappings.$EnumSwitchMapping$0[mapProviderConfig.ordinal()];
        if (i14 == 1) {
            return isDarkModeEnabled(eGMapStyleDelegate.getStyleConfiguration().getMapTheme(), context) ? eGMapStyleDelegate.getStyleConfiguration().getGoogleMapDarkStyleId() : eGMapStyleDelegate.getStyleConfiguration().getGoogleMapStyleId();
        }
        if (i14 == 2) {
            return isDarkModeEnabled(eGMapStyleDelegate.getStyleConfiguration().getMapTheme(), context) ? eGMapStyleDelegate.getStyleConfiguration().getMapboxDarkStyleId() : eGMapStyleDelegate.getStyleConfiguration().getMapboxStyleId();
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean getUserLocationButtonEnabled(@NotNull EGMapStyleDelegate eGMapStyleDelegate) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        return eGMapStyleDelegate.getStyleConfiguration().getUserLocationButtonEnabled();
    }

    public static final boolean getUserLocationEnabled(@NotNull EGMapStyleDelegate eGMapStyleDelegate) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        return eGMapStyleDelegate.getStyleConfiguration().getUserLocationEnabled();
    }

    public static final void initStyle(@NotNull EGMapStyleDelegate eGMapStyleDelegate, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        setState(eGMapStyleDelegate, new EGMapStyleConfiguration(false, false, false, false, false, null, null, null, null, null, 1023, null), eGMapStyleDelegate.getStyleConfiguration(), true, context);
    }

    public static final boolean isDarkModeEnabled(@NotNull MapThemeConfig mapTheme, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(mapTheme, "mapTheme");
        Intrinsics.checkNotNullParameter(context, "context");
        int i14 = WhenMappings.$EnumSwitchMapping$1[mapTheme.ordinal()];
        if (i14 == 1) {
            return false;
        }
        if (i14 == 2) {
            return true;
        }
        int iM5050s = AbstractC1565g.m5050s();
        if (iM5050s != 1) {
            return iM5050s == 2 || (context.getResources().getConfiguration().uiMode & 48) == 32;
        }
        return false;
    }

    public static final void setBuildingsEnabled(@NotNull EGMapStyleDelegate eGMapStyleDelegate, boolean z14) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        if (z14 != eGMapStyleDelegate.getStyleConfiguration().getBuildingsEnabled()) {
            eGMapStyleDelegate.getStyleConfiguration().set_buildingsEnabled$com_expedia_android_maps(z14);
            eGMapStyleDelegate.sendEventToView(new EGMapEvent.ToggleBuildings(z14));
        }
    }

    public static final void setCompassEnabled(@NotNull EGMapStyleDelegate eGMapStyleDelegate, boolean z14) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        if (z14 != eGMapStyleDelegate.getStyleConfiguration().getCompassEnabled()) {
            eGMapStyleDelegate.getStyleConfiguration().set_compassEnabled$com_expedia_android_maps(z14);
            eGMapStyleDelegate.sendEventToView(new EGMapEvent.ToggleCompass(z14));
        }
    }

    public static final void setEGMapStyleConfiguration(@NotNull EGMapStyleDelegate eGMapStyleDelegate, @NotNull EGMapStyleConfiguration configuration, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(context, "context");
        setState(eGMapStyleDelegate, eGMapStyleDelegate.getStyleConfiguration(), configuration, false, context);
    }

    public static final void setGoogleMapDarkModeStyleId(@NotNull EGMapStyleDelegate eGMapStyleDelegate, @NotNull String value) {
        Context context;
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.m123810e(value, eGMapStyleDelegate.getStyleConfiguration().getGoogleMapDarkStyleId())) {
            return;
        }
        eGMapStyleDelegate.getStyleConfiguration().set_googleMapDarkStyleId$com_expedia_android_maps(value);
        if (eGMapStyleDelegate.getCurMapProvider() == MapProviderConfig.GOOGLE && (context = eGMapStyleDelegate.getContext()) != null && isDarkModeEnabled(eGMapStyleDelegate.getStyleConfiguration().getMapTheme(), context)) {
            eGMapStyleDelegate.switchMapProvider(eGMapStyleDelegate.getCurMapProvider(), value);
        }
    }

    public static final void setGoogleMapStyleId(@NotNull EGMapStyleDelegate eGMapStyleDelegate, @NotNull String value) {
        Context context;
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.m123810e(value, eGMapStyleDelegate.getStyleConfiguration().getGoogleMapStyleId())) {
            return;
        }
        eGMapStyleDelegate.getStyleConfiguration().set_googleMapStyleId$com_expedia_android_maps(value);
        if (eGMapStyleDelegate.getCurMapProvider() != MapProviderConfig.GOOGLE || (context = eGMapStyleDelegate.getContext()) == null || isDarkModeEnabled(eGMapStyleDelegate.getStyleConfiguration().getMapTheme(), context)) {
            return;
        }
        eGMapStyleDelegate.switchMapProvider(eGMapStyleDelegate.getCurMapProvider(), value);
    }

    public static final void setIndoorEnabled(@NotNull EGMapStyleDelegate eGMapStyleDelegate, boolean z14) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        if (z14 != eGMapStyleDelegate.getStyleConfiguration().getIndoorEnabled()) {
            eGMapStyleDelegate.getStyleConfiguration().set_indoorEnabled$com_expedia_android_maps(z14);
            eGMapStyleDelegate.sendEventToView(new EGMapEvent.ToggleIndoorMaps(z14));
        }
    }

    public static final void setMapTheme(@NotNull EGMapStyleDelegate eGMapStyleDelegate, @NotNull MapThemeConfig value) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value != eGMapStyleDelegate.getStyleConfiguration().getMapTheme()) {
            eGMapStyleDelegate.getStyleConfiguration().set_mapTheme$com_expedia_android_maps(value);
            Context context = eGMapStyleDelegate.getContext();
            if (context != null) {
                eGMapStyleDelegate.switchMapProvider(eGMapStyleDelegate.getCurMapProvider(), getStyleForMapProvider(eGMapStyleDelegate, eGMapStyleDelegate.getCurMapProvider(), context));
            }
        }
    }

    public static final void setMapboxDarkModeStyleId(@NotNull EGMapStyleDelegate eGMapStyleDelegate, @NotNull String value) {
        Context context;
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.m123810e(value, eGMapStyleDelegate.getStyleConfiguration().getMapboxDarkStyleId())) {
            return;
        }
        eGMapStyleDelegate.getStyleConfiguration().set_mapboxDarkStyleId$com_expedia_android_maps(value);
        if (eGMapStyleDelegate.getCurMapProvider() == MapProviderConfig.MAPBOX && (context = eGMapStyleDelegate.getContext()) != null && isDarkModeEnabled(eGMapStyleDelegate.getStyleConfiguration().getMapTheme(), context)) {
            eGMapStyleDelegate.switchMapProvider(eGMapStyleDelegate.getCurMapProvider(), value);
        }
    }

    public static final void setMapboxStyleId(@NotNull EGMapStyleDelegate eGMapStyleDelegate, @NotNull String value) {
        Context context;
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.m123810e(value, eGMapStyleDelegate.getStyleConfiguration().getMapboxStyleId())) {
            return;
        }
        eGMapStyleDelegate.getStyleConfiguration().set_mapboxStyleId$com_expedia_android_maps(value);
        if (eGMapStyleDelegate.getCurMapProvider() != MapProviderConfig.MAPBOX || (context = eGMapStyleDelegate.getContext()) == null || isDarkModeEnabled(eGMapStyleDelegate.getStyleConfiguration().getMapTheme(), context)) {
            return;
        }
        eGMapStyleDelegate.switchMapProvider(eGMapStyleDelegate.getCurMapProvider(), value);
    }

    private static final void setState(EGMapStyleDelegate eGMapStyleDelegate, EGMapStyleConfiguration eGMapStyleConfiguration, EGMapStyleConfiguration eGMapStyleConfiguration2, boolean z14, Context context) {
        if (eGMapStyleConfiguration2.getBuildingsEnabled() != eGMapStyleConfiguration.getBuildingsEnabled()) {
            eGMapStyleDelegate.sendEventToView(new EGMapEvent.ToggleBuildings(eGMapStyleConfiguration2.getBuildingsEnabled()));
            eGMapStyleDelegate.getStyleConfiguration().set_buildingsEnabled$com_expedia_android_maps(eGMapStyleConfiguration2.getBuildingsEnabled());
        }
        if (eGMapStyleConfiguration2.getCompassEnabled() != eGMapStyleConfiguration.getCompassEnabled()) {
            eGMapStyleDelegate.sendEventToView(new EGMapEvent.ToggleCompass(eGMapStyleConfiguration2.getCompassEnabled()));
            eGMapStyleDelegate.getStyleConfiguration().set_compassEnabled$com_expedia_android_maps(eGMapStyleConfiguration2.getCompassEnabled());
        }
        if (eGMapStyleConfiguration2.getIndoorEnabled() != eGMapStyleConfiguration.getIndoorEnabled()) {
            eGMapStyleDelegate.sendEventToView(new EGMapEvent.ToggleIndoorMaps(eGMapStyleConfiguration2.getIndoorEnabled()));
            eGMapStyleDelegate.getStyleConfiguration().set_indoorEnabled$com_expedia_android_maps(eGMapStyleConfiguration2.getIndoorEnabled());
        }
        if (eGMapStyleConfiguration2.getUserLocationEnabled() != eGMapStyleConfiguration.getUserLocationEnabled()) {
            eGMapStyleDelegate.sendEventToView(new EGMapEvent.ToggleUserLocationVisibility(eGMapStyleConfiguration2.getUserLocationEnabled()));
            eGMapStyleDelegate.getStyleConfiguration().set_userLocationEnabled$com_expedia_android_maps(eGMapStyleConfiguration2.getUserLocationEnabled());
        }
        if (eGMapStyleConfiguration2.getUserLocationButtonEnabled() != eGMapStyleConfiguration.getUserLocationButtonEnabled()) {
            eGMapStyleDelegate.sendEventToView(new EGMapEvent.ToggleUserLocationButton(eGMapStyleConfiguration2.getUserLocationButtonEnabled()));
            eGMapStyleDelegate.getStyleConfiguration().set_userLocationButtonEnabled$com_expedia_android_maps(eGMapStyleConfiguration2.getUserLocationButtonEnabled());
        }
        if (eGMapStyleConfiguration2.getMapTheme() != eGMapStyleConfiguration.getMapTheme()) {
            eGMapStyleDelegate.getStyleConfiguration().set_mapTheme$com_expedia_android_maps(eGMapStyleConfiguration2.getMapTheme());
        }
        if (z14) {
            return;
        }
        if (!Intrinsics.m123810e(eGMapStyleConfiguration2.getGoogleMapDarkStyleId(), eGMapStyleConfiguration.getGoogleMapDarkStyleId())) {
            eGMapStyleDelegate.getStyleConfiguration().set_googleMapDarkStyleId$com_expedia_android_maps(eGMapStyleConfiguration2.getGoogleMapDarkStyleId());
            updateActiveTheme(eGMapStyleDelegate, MapProviderConfig.GOOGLE, eGMapStyleConfiguration2.getGoogleMapDarkStyleId(), true, context);
        }
        if (!Intrinsics.m123810e(eGMapStyleConfiguration2.getGoogleMapStyleId(), eGMapStyleConfiguration.getGoogleMapStyleId())) {
            eGMapStyleDelegate.getStyleConfiguration().set_googleMapStyleId$com_expedia_android_maps(eGMapStyleConfiguration2.getGoogleMapStyleId());
            updateActiveTheme(eGMapStyleDelegate, MapProviderConfig.GOOGLE, eGMapStyleConfiguration2.getGoogleMapStyleId(), false, context);
        }
        if (!Intrinsics.m123810e(eGMapStyleConfiguration2.getMapboxDarkStyleId(), eGMapStyleConfiguration.getMapboxDarkStyleId())) {
            eGMapStyleDelegate.getStyleConfiguration().set_mapboxDarkStyleId$com_expedia_android_maps(eGMapStyleConfiguration2.getMapboxDarkStyleId());
            updateActiveTheme(eGMapStyleDelegate, MapProviderConfig.MAPBOX, eGMapStyleConfiguration2.getMapboxDarkStyleId(), true, context);
        }
        if (Intrinsics.m123810e(eGMapStyleConfiguration2.getMapboxStyleId(), eGMapStyleConfiguration.getMapboxStyleId())) {
            return;
        }
        eGMapStyleDelegate.getStyleConfiguration().set_mapboxStyleId$com_expedia_android_maps(eGMapStyleConfiguration2.getMapboxStyleId());
        updateActiveTheme(eGMapStyleDelegate, MapProviderConfig.MAPBOX, eGMapStyleConfiguration2.getMapboxStyleId(), false, context);
    }

    public static /* synthetic */ void setState$default(EGMapStyleDelegate eGMapStyleDelegate, EGMapStyleConfiguration eGMapStyleConfiguration, EGMapStyleConfiguration eGMapStyleConfiguration2, boolean z14, Context context, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        setState(eGMapStyleDelegate, eGMapStyleConfiguration, eGMapStyleConfiguration2, z14, context);
    }

    public static final void setUserLocationButtonEnabled(@NotNull EGMapStyleDelegate eGMapStyleDelegate, boolean z14) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        if (z14 != eGMapStyleDelegate.getStyleConfiguration().getUserLocationButtonEnabled()) {
            eGMapStyleDelegate.getStyleConfiguration().set_userLocationButtonEnabled$com_expedia_android_maps(z14);
            eGMapStyleDelegate.sendEventToView(new EGMapEvent.ToggleUserLocationButton(z14));
        }
    }

    public static final void setUserLocationEnabled(@NotNull EGMapStyleDelegate eGMapStyleDelegate, boolean z14) {
        Intrinsics.checkNotNullParameter(eGMapStyleDelegate, "<this>");
        if (z14 != eGMapStyleDelegate.getStyleConfiguration().getUserLocationEnabled()) {
            eGMapStyleDelegate.getStyleConfiguration().set_userLocationEnabled$com_expedia_android_maps(z14);
            eGMapStyleDelegate.sendEventToView(new EGMapEvent.ToggleUserLocationVisibility(z14));
        }
    }

    private static final void updateActiveTheme(EGMapStyleDelegate eGMapStyleDelegate, MapProviderConfig mapProviderConfig, String str, boolean z14, Context context) {
        if (mapProviderConfig == eGMapStyleDelegate.getCurMapProvider() && isDarkModeEnabled(eGMapStyleDelegate.getStyleConfiguration().getMapTheme(), context) == z14) {
            eGMapStyleDelegate.switchMapProvider(eGMapStyleDelegate.getCurMapProvider(), str);
        }
    }
}
