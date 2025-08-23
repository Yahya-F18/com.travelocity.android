package com.expedia.bookings.launch.reward;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchRewardTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/launch/reward/LaunchRewardTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "featureConfiguration", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "<init>", "(Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;)V", "trackClick", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LaunchRewardTracking extends OmnitureTracking {
    public static final int $stable = 8;

    @NotNull
    private final BaseFeatureConfiguration featureConfiguration;

    public LaunchRewardTracking(@NotNull BaseFeatureConfiguration featureConfiguration) {
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        this.featureConfiguration = featureConfiguration;
    }

    public final void trackClick() {
        String str = "App." + this.featureConfiguration.getRewardsTrackingBrandName() + ".Rewards";
        AppAnalytics appAnalyticsCreateTrackLinkEvent = OmnitureTracking.createTrackLinkEvent(str);
        appAnalyticsCreateTrackLinkEvent.setEvar(12, str);
        AppAnalytics.trackLink$default(appAnalyticsCreateTrackLinkEvent, "App Landing", null, false, null, 14, null);
    }
}
