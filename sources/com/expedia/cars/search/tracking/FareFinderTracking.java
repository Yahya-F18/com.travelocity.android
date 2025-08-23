package com.expedia.cars.search.tracking;

import com.expedia.bookings.androidcommon.utils.suggestion.SuggestionTrackingData;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.cars.utils.Navigation;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FareFinderTracking.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\tH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/cars/search/tracking/FareFinderTracking;", "", "trackSuggestionSelected", "", "trackingData", "Lcom/expedia/bookings/androidcommon/utils/suggestion/SuggestionTrackingData;", "suggestionV4", "Lcom/expedia/bookings/data/SuggestionV4;", Navigation.NAV_IS_DEST_KEY, "", "isFromNativeStoreFront", "trackSuggestionScreenLoad", "query", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FareFinderTracking {

    /* compiled from: FareFinderTracking.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void trackSuggestionSelected$default(FareFinderTracking fareFinderTracking, SuggestionTrackingData suggestionTrackingData, SuggestionV4 suggestionV4, boolean z14, boolean z15, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: trackSuggestionSelected");
            }
            if ((i14 & 8) != 0) {
                z15 = false;
            }
            fareFinderTracking.trackSuggestionSelected(suggestionTrackingData, suggestionV4, z14, z15);
        }
    }

    void trackSuggestionScreenLoad(boolean isDest, @NotNull String query);

    void trackSuggestionSelected(@NotNull SuggestionTrackingData trackingData, @NotNull SuggestionV4 suggestionV4, boolean isDest, boolean isFromNativeStoreFront);
}
