package com.expedia.p125lx.tracking;

import com.expedia.bookings.androidcommon.filters.viewmodel.FilterAnalytics;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXFilterTrackingSource.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\u0003H&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/lx/tracking/LXFilterTrackingSource;", "", "trackLinkLXSortAndFilterCleared", "", "trackLinkLXSortAndFilterCanceled", "trackAppLXSortAndFilterOpen", "trackClick", "analytics", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/FilterAnalytics;", "trackSharedUILXSortAndFilterOpen", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface LXFilterTrackingSource {
    void trackAppLXSortAndFilterOpen();

    void trackClick(@NotNull FilterAnalytics analytics);

    void trackLinkLXSortAndFilterCanceled();

    void trackLinkLXSortAndFilterCleared();

    void trackSharedUILXSortAndFilterOpen();
}
