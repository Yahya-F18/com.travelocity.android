package com.expedia.p125lx.tracking;

import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import com.expedia.bookings.androidcommon.utils.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXFilterTracking.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\rH\u0016J\u0010\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\rH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/lx/tracking/LXFilterTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "Lcom/expedia/lx/tracking/LXFilterTrackingSource;", "<init>", "()V", "TAG", "", "LX_SEARCH", "LX_SEARCH_FILTER", "LX_SHARED_UI_SEARCH_FILTER", "LX_SEARCH_FILTER_CLEAR", "LX_CANCEL_FILTER", "trackLinkLXSortAndFilterCleared", "", "trackLinkLXSortAndFilterCanceled", "trackAppLXSortAndFilterOpen", "trackClick", "analytics", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "trackSharedUILXSortAndFilterOpen", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LXFilterTracking extends OmnitureTracking implements LXFilterTrackingSource {
    public static final int $stable = 0;

    @NotNull
    public static final LXFilterTracking INSTANCE = new LXFilterTracking();

    @NotNull
    private static final String LX_CANCEL_FILTER = "App.LX.Search.Filter.Cancel";

    @NotNull
    private static final String LX_SEARCH = "App.LX.Search";

    @NotNull
    private static final String LX_SEARCH_FILTER = "App.LX.Search.Filter";

    @NotNull
    private static final String LX_SEARCH_FILTER_CLEAR = "App.LX.Search.Filter.Clear";

    @NotNull
    public static final String LX_SHARED_UI_SEARCH_FILTER = "App.LX.Search.SharedUI-Filter";

    @NotNull
    private static final String TAG = "LX Sort and filter Tracking";

    private LXFilterTracking() {
    }

    @Override // com.expedia.p125lx.tracking.LXFilterTrackingSource
    public void trackAppLXSortAndFilterOpen() {
        Log.m40552d(TAG, "Tracking \"App.LX.Search.Filter\" pageLoad...");
        OmnitureTracking.internalTrackAppLX(LX_SEARCH_FILTER).track();
    }

    @Override // com.expedia.p125lx.tracking.LXFilterTrackingSource
    public void trackClick(@NotNull FilterAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        OmnitureTracking.trackLinkLX(analytics.getReferrerId(), analytics.getLinkName());
    }

    @Override // com.expedia.p125lx.tracking.LXFilterTrackingSource
    public void trackLinkLXSortAndFilterCanceled() {
        OmnitureTracking.trackLinkLX(LX_CANCEL_FILTER, "App.LX.Search");
    }

    @Override // com.expedia.p125lx.tracking.LXFilterTrackingSource
    public void trackLinkLXSortAndFilterCleared() {
        OmnitureTracking.trackLinkLX(LX_SEARCH_FILTER_CLEAR, "App.LX.Search");
    }

    @Override // com.expedia.p125lx.tracking.LXFilterTrackingSource
    public void trackSharedUILXSortAndFilterOpen() {
        Log.m40552d(TAG, "Tracking \"App.LX.Search.SharedUI-Filter\" pageLoad...");
        OmnitureTracking.internalTrackAppLX(LX_SHARED_UI_SEARCH_FILTER).track();
    }
}
