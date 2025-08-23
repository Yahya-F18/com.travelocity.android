package com.expedia.hotels.searchresults.helpers;

import com.expedia.analytics.legacy.carnival.CarnivalTracking;
import com.expedia.analytics.legacy.data.HotelSearchTrackingData;
import com.expedia.bookings.data.hotels.HotelSearchParams;
import com.expedia.bookings.data.hotels.HotelSearchResponse;
import com.expedia.hotels.dagger.HotelScope;
import com.expedia.hotels.search.tracking.HotelSearchTrackingDataBuilder;
import com.expedia.hotels.tracking.HotelTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

/* compiled from: SearchTrackingHelper.kt */
@HotelScope
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0011J\u0006\u0010\u0015\u001a\u00020\u0011J\u0006\u0010\u0016\u001a\u00020\u0011J\u0006\u0010\u0017\u001a\u00020\u0011J\u0006\u0010\u0018\u001a\u00020\u0011J&\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dJ\u0006\u0010 \u001a\u00020\u0011J\u0006\u0010!\u001a\u00020\u0011J\u0006\u0010\"\u001a\u00020\u0011J\u0006\u0010#\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006$"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/helpers/SearchTrackingHelper;", "", "searchTrackingBuilder", "Lcom/expedia/hotels/search/tracking/HotelSearchTrackingDataBuilder;", "carnivalTracking", "Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;", "hotelTracking", "Lcom/expedia/hotels/tracking/HotelTracking;", "<init>", "(Lcom/expedia/hotels/search/tracking/HotelSearchTrackingDataBuilder;Lcom/expedia/analytics/legacy/carnival/CarnivalTracking;Lcom/expedia/hotels/tracking/HotelTracking;)V", "cachedParams", "Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "getCachedParams", "()Lcom/expedia/bookings/data/hotels/HotelSearchParams;", "setCachedParams", "(Lcom/expedia/bookings/data/hotels/HotelSearchParams;)V", "markSearchResultsProcessed", "", "searchResponse", "Lcom/expedia/bookings/data/hotels/HotelSearchResponse;", "markApiResponseReceived", "markAPICallMade", "markAllViewsLoaded", "trackHotelSearch", "trackHotelNarrowPrompt", "trackHotelScrollDepth", "hasUserScrolled", "", "resultsShown", "", "resultsViewed", "resultClicked", "trackHotelFilter", "trackSignInSlimCardClick", "trackJoinNowSlimCardClick", "trackMemberOnlyDealsClick", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SearchTrackingHelper {
    public static final int $stable = 8;
    private HotelSearchParams cachedParams;

    @NotNull
    private final CarnivalTracking carnivalTracking;

    @NotNull
    private final HotelTracking hotelTracking;

    @NotNull
    private final HotelSearchTrackingDataBuilder searchTrackingBuilder;

    public SearchTrackingHelper(@NotNull HotelSearchTrackingDataBuilder searchTrackingBuilder, @NotNull CarnivalTracking carnivalTracking, @NotNull HotelTracking hotelTracking) {
        Intrinsics.checkNotNullParameter(searchTrackingBuilder, "searchTrackingBuilder");
        Intrinsics.checkNotNullParameter(carnivalTracking, "carnivalTracking");
        Intrinsics.checkNotNullParameter(hotelTracking, "hotelTracking");
        this.searchTrackingBuilder = searchTrackingBuilder;
        this.carnivalTracking = carnivalTracking;
        this.hotelTracking = hotelTracking;
    }

    public final HotelSearchParams getCachedParams() {
        return this.cachedParams;
    }

    public final void markAPICallMade() {
        this.searchTrackingBuilder.markSearchApiCallMade();
    }

    public final void markAllViewsLoaded() throws JSONException {
        this.searchTrackingBuilder.markResultsUsable();
        if (this.searchTrackingBuilder.isWorkComplete()) {
            HotelSearchTrackingData hotelSearchTrackingDataBuild = this.searchTrackingBuilder.build();
            HotelSearchParams hotelSearchParams = this.cachedParams;
            if (hotelSearchParams != null) {
                this.hotelTracking.trackHotelSearch(hotelSearchTrackingDataBuild, hotelSearchParams, this.carnivalTracking);
            }
        }
    }

    public final void markApiResponseReceived() {
        this.searchTrackingBuilder.markApiResponseReceived();
    }

    public final void markSearchResultsProcessed(@NotNull HotelSearchResponse searchResponse) {
        Intrinsics.checkNotNullParameter(searchResponse, "searchResponse");
        this.searchTrackingBuilder.markResultsProcessed();
        HotelSearchParams hotelSearchParams = this.cachedParams;
        if (hotelSearchParams != null) {
            this.searchTrackingBuilder.searchParams(hotelSearchParams);
        }
        this.searchTrackingBuilder.searchResponse(searchResponse);
    }

    public final void setCachedParams(HotelSearchParams hotelSearchParams) {
        this.cachedParams = hotelSearchParams;
    }

    public final void trackHotelFilter() {
        this.hotelTracking.trackHotelFilter();
    }

    public final void trackHotelNarrowPrompt() {
        this.hotelTracking.trackHotelNarrowPrompt();
    }

    public final void trackHotelScrollDepth(boolean hasUserScrolled, int resultsShown, int resultsViewed, int resultClicked) {
        this.hotelTracking.trackHotelScrollDepth(hasUserScrolled, resultsShown, resultsViewed, resultClicked);
    }

    public final void trackHotelSearch() {
        HotelSearchParams hotelSearchParams = this.cachedParams;
        if (hotelSearchParams != null) {
            this.hotelTracking.trackHotelSearch(this.searchTrackingBuilder.build(), hotelSearchParams, this.carnivalTracking);
        }
    }

    public final void trackJoinNowSlimCardClick() {
        this.hotelTracking.trackJoinNowSlimCardClick();
    }

    public final void trackMemberOnlyDealsClick() {
        this.hotelTracking.trackMemberOnlyDealsClick();
    }

    public final void trackSignInSlimCardClick() {
        this.hotelTracking.trackSignInSlimCardClick();
    }
}
