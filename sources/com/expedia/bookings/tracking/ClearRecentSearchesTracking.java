package com.expedia.bookings.tracking;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.profile.settings.IClearRecentSearchesTracking;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClearRecentSearchesTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/tracking/ClearRecentSearchesTracking;", "Lcom/expedia/profile/settings/IClearRecentSearchesTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackClearRecentSearchesFired", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ClearRecentSearchesTracking extends OmnitureTracking implements IClearRecentSearchesTracking {
    public static final int $stable = 0;

    @NotNull
    public static final ClearRecentSearchesTracking INSTANCE = new ClearRecentSearchesTracking();

    private ClearRecentSearchesTracking() {
    }

    @Override // com.expedia.profile.settings.IClearRecentSearchesTracking
    public void trackClearRecentSearchesFired() {
        AppAnalytics.trackLink$default(OmnitureTracking.createTrackLinkEvent("App.Account.Data.DeleteViewed"), "Accounts", null, false, null, 14, null);
    }
}
