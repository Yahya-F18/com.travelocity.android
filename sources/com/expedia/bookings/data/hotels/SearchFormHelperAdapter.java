package com.expedia.bookings.data.hotels;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormHelperAdapter.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\u000e\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/SearchFormHelperAdapter;", "", "shouldUseAutoCompletion", "", "isRecentSearchesWithNightsEnabled", "getAvailableFeatures", "", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface SearchFormHelperAdapter {
    @NotNull
    List<String> getAvailableFeatures();

    boolean isRecentSearchesWithNightsEnabled();

    boolean shouldUseAutoCompletion();
}
