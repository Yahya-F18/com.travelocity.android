package com.expedia.bookings.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import kotlin.Metadata;

/* compiled from: DeepLinkTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005J\u0006\u0010\u0007\u001a\u00020\u0005¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/tracking/DeepLinkTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackTransitionToDeepLinkableScreen", "", "trackInfoSiteSeoDeepLink", "trackDeepLink", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DeepLinkTracking extends OmnitureTracking {
    public static final int $stable = 0;

    public final void trackDeepLink() {
        OmnitureTracking.getFreshTrackingObject().track();
    }

    public final void trackInfoSiteSeoDeepLink() {
        OmnitureTracking.getFreshTrackingObject().track();
    }

    public final void trackTransitionToDeepLinkableScreen() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.Deeplink.Transition"), "Transition to Deeplinkable Screen", null, false, null, 14, null);
    }
}
