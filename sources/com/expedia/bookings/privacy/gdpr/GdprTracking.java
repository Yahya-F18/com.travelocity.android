package com.expedia.bookings.privacy.gdpr;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GdprTracking.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u001e\u0010\t\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/privacy/gdpr/GdprTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackPrivacySave", "", "trackingPrefix", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "trackAdvertisingAllowed", "isSelected", "", "trackPrivacyLearnMore", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GdprTracking extends OmnitureTracking {
    public static final int $stable = 0;

    public final void trackAdvertisingAllowed(@NotNull String trackingPrefix, @NotNull String linkName, boolean isSelected) {
        Intrinsics.checkNotNullParameter(trackingPrefix, "trackingPrefix");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.LS." + trackingPrefix + ".Ads." + (isSelected ? "Check" : "Uncheck")), linkName, null, false, null, 14, null);
    }

    public final void trackPrivacyLearnMore(@NotNull String trackingPrefix, @NotNull String linkName) {
        Intrinsics.checkNotNullParameter(trackingPrefix, "trackingPrefix");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.LS." + trackingPrefix + ".Learn"), linkName, null, false, null, 14, null);
    }

    public final void trackPrivacySave(@NotNull String trackingPrefix, @NotNull String linkName) {
        Intrinsics.checkNotNullParameter(trackingPrefix, "trackingPrefix");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.LS." + trackingPrefix + ".Save"), linkName, null, false, null, 14, null);
    }
}
