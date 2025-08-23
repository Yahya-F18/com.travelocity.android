package com.expedia.hotels.searchresults.tracking;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesHotelTracking.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0006H&J\u0016\u0010\b\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/tracking/PackagesHotelTracking;", "", "trackClick", "", "analytics", "", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "trackImpression", "trackABTest", "abTest", "Lcom/expedia/bookings/platformfeatures/abacus/ABTest;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PackagesHotelTracking {
    void trackABTest(@NotNull List<ABTest> abTest);

    void trackClick(@NotNull List<SDUIAnalytics> analytics);

    void trackImpression(@NotNull SDUIAnalytics analytics);
}
