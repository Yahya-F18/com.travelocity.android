package com.expedia.bookings.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountLoyaltySectionNewTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\u0007J\u0006\u0010\n\u001a\u00020\u0007J\u0006\u0010\u000b\u001a\u00020\u0007J\u0006\u0010\f\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/tracking/AccountLoyaltySectionNewTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "brandLink", "", "<init>", "(Ljava/lang/String;)V", "trackAccountScreenShowDetails", "", "trackAccountScreenHideDetails", "trackAccountLoyaltyHistory", "trackAccountLoyaltyHistoryClose", "trackAccountLearnMore", "trackAccountLearnMoreClose", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AccountLoyaltySectionNewTracking extends OmnitureTracking {
    public static final int $stable = 0;

    @NotNull
    private static final String LOYALTY_DETAILS_HIDE = "App.Account.Rewards.Details.Hide";

    @NotNull
    private static final String LOYALTY_DETAILS_SHOW = "App.Account.Rewards.Details.Show";

    @NotNull
    private static final String LOYALTY_HISTORY = "App.Account.Rewards.History";

    @NotNull
    private static final String LOYALTY_HISTORY_CLOSE = "App.Account.Rewards.History.Close";

    @NotNull
    private static final String LOYALTY_LEARN_MORE = "App.Account.Rewards.LearnMore";

    @NotNull
    private static final String LOYALTY_LEARN_MORE_CLOSE = "App.Account.Rewards.LearnMore.Close";

    @NotNull
    private final String brandLink;

    public AccountLoyaltySectionNewTracking(@NotNull String brandLink) {
        Intrinsics.checkNotNullParameter(brandLink, "brandLink");
        this.brandLink = brandLink;
    }

    public final void trackAccountLearnMore() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(LOYALTY_LEARN_MORE), this.brandLink, null, false, null, 14, null);
    }

    public final void trackAccountLearnMoreClose() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(LOYALTY_LEARN_MORE_CLOSE), this.brandLink, null, false, null, 14, null);
    }

    public final void trackAccountLoyaltyHistory() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(LOYALTY_HISTORY), this.brandLink, null, false, null, 14, null);
    }

    public final void trackAccountLoyaltyHistoryClose() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(LOYALTY_HISTORY_CLOSE), this.brandLink, null, false, null, 14, null);
    }

    public final void trackAccountScreenHideDetails() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(LOYALTY_DETAILS_HIDE), this.brandLink, null, false, null, 14, null);
    }

    public final void trackAccountScreenShowDetails() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent(LOYALTY_DETAILS_SHOW), this.brandLink, null, false, null, 14, null);
    }
}
