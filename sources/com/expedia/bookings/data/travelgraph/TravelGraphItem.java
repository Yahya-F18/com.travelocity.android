package com.expedia.bookings.data.travelgraph;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.multiitem.Price;
import com.expedia.bookings.data.travelgraph.SearchInfo;
import com.expedia.bookings.data.travelgraph.TravelGraphHotelSearchInfo;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;

/* compiled from: TravelGraphItem.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010M\u001a\u0004\u0018\u00010NJ\b\u0010O\u001a\u0004\u0018\u00010NJ\u0014\u0010P\u001a\u0004\u0018\u00010Q2\n\b\u0002\u0010R\u001a\u0004\u0018\u00010SR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0015\u0010\r\"\u0004\b\u0016\u0010\u000fR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010#\u001a\u0004\u0018\u00010$X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\u001c\u00105\u001a\u0004\u0018\u000106X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001c\u0010;\u001a\u0004\u0018\u00010<X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001c\u0010A\u001a\u0004\u0018\u00010BX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR\u001c\u0010G\u001a\u0004\u0018\u00010HX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L¨\u0006T"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphItem;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "startDateUTCTimestamp", "", "getStartDateUTCTimestamp", "()Ljava/lang/Long;", "setStartDateUTCTimestamp", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "endDateUTCTimestamp", "getEndDateUTCTimestamp", "setEndDateUTCTimestamp", "lastViewedDateUTCTimestamp", "getLastViewedDateUTCTimestamp", "setLastViewedDateUTCTimestamp", AppsFlyerConstants.PRICE, "Lcom/expedia/bookings/data/multiitem/Price;", "getPrice", "()Lcom/expedia/bookings/data/multiitem/Price;", "setPrice", "(Lcom/expedia/bookings/data/multiitem/Price;)V", "searchInfo", "Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo;", "getSearchInfo", "()Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo;", "setSearchInfo", "(Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo;)V", "hotelInfo", "Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelInfo;", "getHotelInfo", "()Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelInfo;", "setHotelInfo", "(Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelInfo;)V", C20314k.a.f69535g, "", "getTags", "()Ljava/util/List;", "setTags", "(Ljava/util/List;)V", "rating", "Lcom/expedia/bookings/data/travelgraph/Rating;", "getRating", "()Lcom/expedia/bookings/data/travelgraph/Rating;", "setRating", "(Lcom/expedia/bookings/data/travelgraph/Rating;)V", "reviewInfo", "Lcom/expedia/bookings/data/travelgraph/ReviewInfo;", "getReviewInfo", "()Lcom/expedia/bookings/data/travelgraph/ReviewInfo;", "setReviewInfo", "(Lcom/expedia/bookings/data/travelgraph/ReviewInfo;)V", "bookingInfo", "Lcom/expedia/bookings/data/travelgraph/BookingInfo;", "getBookingInfo", "()Lcom/expedia/bookings/data/travelgraph/BookingInfo;", "setBookingInfo", "(Lcom/expedia/bookings/data/travelgraph/BookingInfo;)V", "flightSearchInfo", "Lcom/expedia/bookings/data/travelgraph/TravelGraphFlightSearchInfo;", "getFlightSearchInfo", "()Lcom/expedia/bookings/data/travelgraph/TravelGraphFlightSearchInfo;", "setFlightSearchInfo", "(Lcom/expedia/bookings/data/travelgraph/TravelGraphFlightSearchInfo;)V", "offerSummary", "Lcom/expedia/bookings/data/travelgraph/TravelGraphOfferSummary;", "getOfferSummary", "()Lcom/expedia/bookings/data/travelgraph/TravelGraphOfferSummary;", "setOfferSummary", "(Lcom/expedia/bookings/data/travelgraph/TravelGraphOfferSummary;)V", "getStartLocalDate", "Lorg/joda/time/LocalDate;", "getEndLocalDate", "toRecentSearchInfo", "Lcom/expedia/bookings/data/travelgraph/SearchInfo;", "travelGraphSearchRegion", "Lcom/expedia/bookings/data/travelgraph/TravelGraphHotelSearchInfo$TravelGraphSearchRegion;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TravelGraphItem {
    private BookingInfo bookingInfo;
    private Long endDateUTCTimestamp;
    private TravelGraphFlightSearchInfo flightSearchInfo;
    private TravelGraphHotelInfo hotelInfo;
    private String id;
    private Long lastViewedDateUTCTimestamp;
    private TravelGraphOfferSummary offerSummary;
    private Price price;
    private Rating rating;
    private ReviewInfo reviewInfo;
    private TravelGraphHotelSearchInfo searchInfo;
    private Long startDateUTCTimestamp;
    private List<? extends Object> tags;

    public static /* synthetic */ SearchInfo toRecentSearchInfo$default(TravelGraphItem travelGraphItem, TravelGraphHotelSearchInfo.TravelGraphSearchRegion travelGraphSearchRegion, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            travelGraphSearchRegion = null;
        }
        return travelGraphItem.toRecentSearchInfo(travelGraphSearchRegion);
    }

    public final BookingInfo getBookingInfo() {
        return this.bookingInfo;
    }

    public final Long getEndDateUTCTimestamp() {
        return this.endDateUTCTimestamp;
    }

    public final LocalDate getEndLocalDate() {
        if (this.endDateUTCTimestamp == null) {
            return null;
        }
        Long l14 = this.endDateUTCTimestamp;
        Intrinsics.m123812g(l14);
        return new LocalDate(l14.longValue(), DateTimeZone.UTC);
    }

    public final TravelGraphFlightSearchInfo getFlightSearchInfo() {
        return this.flightSearchInfo;
    }

    public final TravelGraphHotelInfo getHotelInfo() {
        return this.hotelInfo;
    }

    public final String getId() {
        return this.id;
    }

    public final Long getLastViewedDateUTCTimestamp() {
        return this.lastViewedDateUTCTimestamp;
    }

    public final TravelGraphOfferSummary getOfferSummary() {
        return this.offerSummary;
    }

    public final Price getPrice() {
        return this.price;
    }

    public final Rating getRating() {
        return this.rating;
    }

    public final ReviewInfo getReviewInfo() {
        return this.reviewInfo;
    }

    public final TravelGraphHotelSearchInfo getSearchInfo() {
        return this.searchInfo;
    }

    public final Long getStartDateUTCTimestamp() {
        return this.startDateUTCTimestamp;
    }

    public final LocalDate getStartLocalDate() {
        if (this.startDateUTCTimestamp == null) {
            return null;
        }
        Long l14 = this.startDateUTCTimestamp;
        Intrinsics.m123812g(l14);
        return new LocalDate(l14.longValue(), DateTimeZone.UTC);
    }

    public final List<Object> getTags() {
        return this.tags;
    }

    public final void setBookingInfo(BookingInfo bookingInfo) {
        this.bookingInfo = bookingInfo;
    }

    public final void setEndDateUTCTimestamp(Long l14) {
        this.endDateUTCTimestamp = l14;
    }

    public final void setFlightSearchInfo(TravelGraphFlightSearchInfo travelGraphFlightSearchInfo) {
        this.flightSearchInfo = travelGraphFlightSearchInfo;
    }

    public final void setHotelInfo(TravelGraphHotelInfo travelGraphHotelInfo) {
        this.hotelInfo = travelGraphHotelInfo;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setLastViewedDateUTCTimestamp(Long l14) {
        this.lastViewedDateUTCTimestamp = l14;
    }

    public final void setOfferSummary(TravelGraphOfferSummary travelGraphOfferSummary) {
        this.offerSummary = travelGraphOfferSummary;
    }

    public final void setPrice(Price price) {
        this.price = price;
    }

    public final void setRating(Rating rating) {
        this.rating = rating;
    }

    public final void setReviewInfo(ReviewInfo reviewInfo) {
        this.reviewInfo = reviewInfo;
    }

    public final void setSearchInfo(TravelGraphHotelSearchInfo travelGraphHotelSearchInfo) {
        this.searchInfo = travelGraphHotelSearchInfo;
    }

    public final void setStartDateUTCTimestamp(Long l14) {
        this.startDateUTCTimestamp = l14;
    }

    public final void setTags(List<? extends Object> list) {
        this.tags = list;
    }

    public final SearchInfo toRecentSearchInfo(TravelGraphHotelSearchInfo.TravelGraphSearchRegion travelGraphSearchRegion) {
        SuggestionV4 suggestionV4;
        TravelGraphHotelSearchInfo.TravelGraphSearchRegion searchRegion;
        SearchInfo.Builder builder = new SearchInfo.Builder();
        builder.startDate(getStartLocalDate());
        builder.endDate(getEndLocalDate());
        if (travelGraphSearchRegion == null || (suggestionV4 = travelGraphSearchRegion.toSuggestionV4()) == null) {
            TravelGraphHotelSearchInfo travelGraphHotelSearchInfo = this.searchInfo;
            suggestionV4 = (travelGraphHotelSearchInfo == null || (searchRegion = travelGraphHotelSearchInfo.getSearchRegion()) == null) ? null : searchRegion.toSuggestionV4();
        }
        builder.destination(suggestionV4);
        TravelGraphHotelSearchInfo travelGraphHotelSearchInfo2 = this.searchInfo;
        builder.rooms(travelGraphHotelSearchInfo2 != null ? travelGraphHotelSearchInfo2.getRoomList() : null);
        builder.hotelInfo(this.hotelInfo);
        Rating rating = this.rating;
        builder.rating(rating != null ? rating.getGuestRating() : null);
        ReviewInfo reviewInfo = this.reviewInfo;
        builder.numOfReview(reviewInfo != null ? reviewInfo.getNumberOfReviews() : null);
        return builder.build();
    }
}
