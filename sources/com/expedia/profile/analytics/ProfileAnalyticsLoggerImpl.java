package com.expedia.profile.analytics;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.legacy.AppAnalyticsExtensionsKt;
import com.expedia.analytics.legacy.omnitureData.AppAnalyticsFactory;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIImpressionEventTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.p063eg.clickstream.serde.Key;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileAnalyticsLoggerImpl.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016J\u0012\u0010\r\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u000f\u001a\u00020\nH\u0016J\u001c\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/profile/analytics/ProfileAnalyticsLoggerImpl;", "Lcom/expedia/profile/analytics/ProfileAnalyticsLogger;", "appAnalyticsFactory", "Lcom/expedia/analytics/legacy/omnitureData/AppAnalyticsFactory;", "pageName", "", "errorValue", "<init>", "(Lcom/expedia/analytics/legacy/omnitureData/AppAnalyticsFactory;Ljava/lang/String;Ljava/lang/String;)V", "logEvent", "", "analytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "logImpression", "Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;", "logClientError", "trackProfileModuleImpression", Key.EVENTS, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class ProfileAnalyticsLoggerImpl implements ProfileAnalyticsLogger {
    public static final int $stable = 8;

    @NotNull
    private final AppAnalyticsFactory appAnalyticsFactory;

    @NotNull
    private final String errorValue;

    @NotNull
    private final String pageName;

    public ProfileAnalyticsLoggerImpl(@NotNull AppAnalyticsFactory appAnalyticsFactory, @NotNull String pageName, @NotNull String errorValue) {
        Intrinsics.checkNotNullParameter(appAnalyticsFactory, "appAnalyticsFactory");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(errorValue, "errorValue");
        this.appAnalyticsFactory = appAnalyticsFactory;
        this.pageName = pageName;
        this.errorValue = errorValue;
    }

    private final void trackProfileModuleImpression(String events, String referrerId) {
        AppAnalytics appAnalyticsBuild = this.appAnalyticsFactory.build();
        appAnalyticsBuild.setAppState(referrerId);
        if (events != null) {
            appAnalyticsBuild.appendEvents(events);
        }
        appAnalyticsBuild.setEvar(28, referrerId);
        appAnalyticsBuild.setProp(16, referrerId);
        appAnalyticsBuild.track();
    }

    @Override // com.expedia.profile.analytics.ProfileAnalyticsLogger
    public void logClientError() {
        AppAnalytics appAnalyticsBuild = this.appAnalyticsFactory.build();
        appAnalyticsBuild.setAppState(this.pageName);
        appAnalyticsBuild.setProp(36, this.errorValue);
        appAnalyticsBuild.track();
    }

    @Override // com.expedia.profile.analytics.ProfileAnalyticsLogger
    public void logEvent(SDUIAnalytics analytics) {
        if (analytics != null) {
            AppAnalytics appAnalyticsBuild = this.appAnalyticsFactory.build();
            AppAnalyticsExtensionsKt.setLinkEventDefaults(appAnalyticsBuild, analytics.getRefId());
            AppAnalytics.trackLink$default(appAnalyticsBuild, analytics.getLink(), null, false, null, 14, null);
        }
    }

    @Override // com.expedia.profile.analytics.ProfileAnalyticsLogger
    public void logImpression(SDUIImpressionEventTracking analytics) {
        if (analytics != null) {
            trackProfileModuleImpression(analytics.getEvent(), analytics.getReferrerId());
        }
    }
}
