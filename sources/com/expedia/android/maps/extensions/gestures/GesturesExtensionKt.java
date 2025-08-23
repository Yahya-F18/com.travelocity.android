package com.expedia.android.maps.extensions.gestures;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.configuration.EGMapGesturesConfiguration;
import com.expedia.android.maps.api.delegate.EGMapGesturesDelegate;
import com.expedia.android.maps.presenter.EGMapEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GesturesExtension.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0012\u0010\u0011\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0001\u001a\u0012\u0010\u0014\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016\u001a\f\u0010\u0017\u001a\u00020\u0012*\u00020\u0003H\u0000\u001a\u001c\u0010\u0018\u001a\u00020\u0012*\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0016H\u0002\"(\u0010\u0002\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007\"(\u0010\b\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\t\u0010\u0005\"\u0004\b\n\u0010\u0007\"(\u0010\u000b\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\u0005\"\u0004\b\r\u0010\u0007\"(\u0010\u000e\u001a\u00020\u0001*\u00020\u00032\u0006\u0010\u0000\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0005\"\u0004\b\u0010\u0010\u0007¨\u0006\u001b"}, m122960d2 = {"value", "", "rotationEnabled", "Lcom/expedia/android/maps/api/delegate/EGMapGesturesDelegate;", "getRotationEnabled", "(Lcom/expedia/android/maps/api/delegate/EGMapGesturesDelegate;)Z", "setRotationEnabled", "(Lcom/expedia/android/maps/api/delegate/EGMapGesturesDelegate;Z)V", "scrollEnabled", "getScrollEnabled", "setScrollEnabled", "tiltEnabled", "getTiltEnabled", "setTiltEnabled", "zoomEnabled", "getZoomEnabled", "setZoomEnabled", "toggleAllGestures", "", "isEnabled", "setEGMapGesturesConfiguration", "configuration", "Lcom/expedia/android/maps/api/configuration/EGMapGesturesConfiguration;", "initGestures", "setState", "newConfig", "referenceConfig", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class GesturesExtensionKt {
    public static final boolean getRotationEnabled(@NotNull EGMapGesturesDelegate eGMapGesturesDelegate) {
        Intrinsics.checkNotNullParameter(eGMapGesturesDelegate, "<this>");
        return eGMapGesturesDelegate.getGesturesConfiguration().getRotationEnabled();
    }

    public static final boolean getScrollEnabled(@NotNull EGMapGesturesDelegate eGMapGesturesDelegate) {
        Intrinsics.checkNotNullParameter(eGMapGesturesDelegate, "<this>");
        return eGMapGesturesDelegate.getGesturesConfiguration().getScrollEnabled();
    }

    public static final boolean getTiltEnabled(@NotNull EGMapGesturesDelegate eGMapGesturesDelegate) {
        Intrinsics.checkNotNullParameter(eGMapGesturesDelegate, "<this>");
        return eGMapGesturesDelegate.getGesturesConfiguration().getTiltEnabled();
    }

    public static final boolean getZoomEnabled(@NotNull EGMapGesturesDelegate eGMapGesturesDelegate) {
        Intrinsics.checkNotNullParameter(eGMapGesturesDelegate, "<this>");
        return eGMapGesturesDelegate.getGesturesConfiguration().getZoomEnabled();
    }

    public static final void initGestures(@NotNull EGMapGesturesDelegate eGMapGesturesDelegate) {
        Intrinsics.checkNotNullParameter(eGMapGesturesDelegate, "<this>");
        setState(eGMapGesturesDelegate, eGMapGesturesDelegate.getGesturesConfiguration(), new EGMapGesturesConfiguration(false, false, false, false, 15, null));
    }

    public static final void setEGMapGesturesConfiguration(@NotNull EGMapGesturesDelegate eGMapGesturesDelegate, @NotNull EGMapGesturesConfiguration configuration) {
        Intrinsics.checkNotNullParameter(eGMapGesturesDelegate, "<this>");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        setState(eGMapGesturesDelegate, configuration, eGMapGesturesDelegate.getGesturesConfiguration());
    }

    public static final void setRotationEnabled(@NotNull EGMapGesturesDelegate eGMapGesturesDelegate, boolean z14) {
        Intrinsics.checkNotNullParameter(eGMapGesturesDelegate, "<this>");
        if (z14 != eGMapGesturesDelegate.getGesturesConfiguration().getRotationEnabled()) {
            eGMapGesturesDelegate.getGesturesConfiguration().set_rotationEnabled$com_expedia_android_maps(z14);
            eGMapGesturesDelegate.sendEventToView(new EGMapEvent.ToggleGesture(EGMapGesture.ROTATION, z14));
        }
    }

    public static final void setScrollEnabled(@NotNull EGMapGesturesDelegate eGMapGesturesDelegate, boolean z14) {
        Intrinsics.checkNotNullParameter(eGMapGesturesDelegate, "<this>");
        if (z14 != eGMapGesturesDelegate.getGesturesConfiguration().getScrollEnabled()) {
            eGMapGesturesDelegate.getGesturesConfiguration().set_scrollEnabled$com_expedia_android_maps(z14);
            eGMapGesturesDelegate.sendEventToView(new EGMapEvent.ToggleGesture(EGMapGesture.SCROLL, z14));
        }
    }

    private static final void setState(EGMapGesturesDelegate eGMapGesturesDelegate, EGMapGesturesConfiguration eGMapGesturesConfiguration, EGMapGesturesConfiguration eGMapGesturesConfiguration2) {
        if (eGMapGesturesConfiguration.getRotationEnabled() != eGMapGesturesConfiguration2.getRotationEnabled()) {
            eGMapGesturesDelegate.sendEventToView(new EGMapEvent.ToggleGesture(EGMapGesture.ROTATION, eGMapGesturesConfiguration.getRotationEnabled()));
            eGMapGesturesDelegate.getGesturesConfiguration().set_rotationEnabled$com_expedia_android_maps(eGMapGesturesConfiguration.getRotationEnabled());
        }
        if (eGMapGesturesConfiguration.getScrollEnabled() != eGMapGesturesConfiguration2.getScrollEnabled()) {
            eGMapGesturesDelegate.sendEventToView(new EGMapEvent.ToggleGesture(EGMapGesture.SCROLL, eGMapGesturesConfiguration.getScrollEnabled()));
            eGMapGesturesDelegate.getGesturesConfiguration().set_scrollEnabled$com_expedia_android_maps(eGMapGesturesConfiguration.getScrollEnabled());
        }
        if (eGMapGesturesConfiguration.getTiltEnabled() != eGMapGesturesConfiguration2.getTiltEnabled()) {
            eGMapGesturesDelegate.sendEventToView(new EGMapEvent.ToggleGesture(EGMapGesture.TILT, eGMapGesturesConfiguration.getTiltEnabled()));
            eGMapGesturesDelegate.getGesturesConfiguration().set_tiltEnabled$com_expedia_android_maps(eGMapGesturesConfiguration.getTiltEnabled());
        }
        if (eGMapGesturesConfiguration.getZoomEnabled() != eGMapGesturesConfiguration2.getZoomEnabled()) {
            eGMapGesturesDelegate.sendEventToView(new EGMapEvent.ToggleGesture(EGMapGesture.ZOOM, eGMapGesturesConfiguration.getZoomEnabled()));
            eGMapGesturesDelegate.getGesturesConfiguration().set_zoomEnabled$com_expedia_android_maps(eGMapGesturesConfiguration.getZoomEnabled());
        }
    }

    public static final void setTiltEnabled(@NotNull EGMapGesturesDelegate eGMapGesturesDelegate, boolean z14) {
        Intrinsics.checkNotNullParameter(eGMapGesturesDelegate, "<this>");
        if (z14 != eGMapGesturesDelegate.getGesturesConfiguration().getTiltEnabled()) {
            eGMapGesturesDelegate.getGesturesConfiguration().set_tiltEnabled$com_expedia_android_maps(z14);
            eGMapGesturesDelegate.sendEventToView(new EGMapEvent.ToggleGesture(EGMapGesture.TILT, z14));
        }
    }

    public static final void setZoomEnabled(@NotNull EGMapGesturesDelegate eGMapGesturesDelegate, boolean z14) {
        Intrinsics.checkNotNullParameter(eGMapGesturesDelegate, "<this>");
        if (z14 != eGMapGesturesDelegate.getGesturesConfiguration().getZoomEnabled()) {
            eGMapGesturesDelegate.getGesturesConfiguration().set_zoomEnabled$com_expedia_android_maps(z14);
            eGMapGesturesDelegate.sendEventToView(new EGMapEvent.ToggleGesture(EGMapGesture.ZOOM, z14));
        }
    }

    public static final void toggleAllGestures(@NotNull EGMapGesturesDelegate eGMapGesturesDelegate, boolean z14) {
        Intrinsics.checkNotNullParameter(eGMapGesturesDelegate, "<this>");
        EGMapGesturesConfiguration gesturesConfiguration = eGMapGesturesDelegate.getGesturesConfiguration();
        gesturesConfiguration.set_rotationEnabled$com_expedia_android_maps(z14);
        gesturesConfiguration.set_scrollEnabled$com_expedia_android_maps(z14);
        gesturesConfiguration.set_tiltEnabled$com_expedia_android_maps(z14);
        gesturesConfiguration.set_zoomEnabled$com_expedia_android_maps(z14);
        eGMapGesturesDelegate.sendEventToView(new EGMapEvent.ChangeMapInteractivity(z14));
    }
}
