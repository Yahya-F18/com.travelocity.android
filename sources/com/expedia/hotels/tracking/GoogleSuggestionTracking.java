package com.expedia.hotels.tracking;

import com.expedia.analytics.tracking.OmnitureTracking;
import com.expedia.bookings.androidcommon.typeahead.googlesuggestions.IGoogleSuggestionTracking;
import com.expedia.hotels.constants.HotelSearchFormTrackingConstantsKt;
import kotlin.Metadata;

/* compiled from: GoogleSuggestionTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/hotels/tracking/GoogleSuggestionTracking;", "Lcom/expedia/bookings/androidcommon/typeahead/googlesuggestions/IGoogleSuggestionTracking;", "Lcom/expedia/analytics/tracking/OmnitureTracking;", "<init>", "()V", "trackGoogleSuggestHitOnSearchForm", "", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GoogleSuggestionTracking extends OmnitureTracking implements IGoogleSuggestionTracking {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.typeahead.googlesuggestions.IGoogleSuggestionTracking
    public void trackGoogleSuggestHitOnSearchForm() {
        OmnitureTracking.createAndTrackLinkEvent(HotelSearchFormTrackingConstantsKt.HOTELS_SEARCH_FORM_GOOGLE_PLACES_HIT, "Hotel Search");
    }
}
