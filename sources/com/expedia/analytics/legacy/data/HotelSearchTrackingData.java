package com.expedia.analytics.legacy.data;

import com.expedia.bookings.data.hotels.Hotel;
import com.expedia.hotels.constants.HotelErrorTrackingConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: HotelSearchTrackingData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010b\u001a\u00020;R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0007\"\u0004\b\u0018\u0010\tR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001a\u0010(\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010%\"\u0004\b*\u0010'R\u001a\u0010+\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010%\"\u0004\b-\u0010'R\u001a\u0010.\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010%\"\u0004\b0\u0010'R\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0007\"\u0004\b3\u0010\tR\u001e\u00104\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0002\u00109\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\u001a\u0010:\u001a\u00020;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u001c\u0010@\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0007\"\u0004\bB\u0010\tR\u001a\u0010C\u001a\u00020;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010=\"\u0004\bE\u0010?R\u001c\u0010F\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0007\"\u0004\bH\u0010\tR \u0010I\u001a\b\u0012\u0004\u0012\u00020K0JX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\u001a\u0010P\u001a\u00020;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010=\"\u0004\bR\u0010?R\u001a\u0010S\u001a\u00020;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010=\"\u0004\bU\u0010?R\u001a\u0010V\u001a\u00020;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010=\"\u0004\bX\u0010?R\u001a\u0010Y\u001a\u00020;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010=\"\u0004\b[\u0010?R\u001a\u0010\\\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010%\"\u0004\b^\u0010'R\u001a\u0010_\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010%\"\u0004\ba\u0010'¨\u0006c"}, m122960d2 = {"Lcom/expedia/analytics/legacy/data/HotelSearchTrackingData;", "Lcom/expedia/analytics/legacy/data/AbstractSearchTrackingData;", "<init>", "()V", "city", "", "getCity", "()Ljava/lang/String;", "setCity", "(Ljava/lang/String;)V", "stateProvinceCode", "getStateProvinceCode", "setStateProvinceCode", "countryCode", "getCountryCode", "setCountryCode", "region", "getRegion", "setRegion", "freeFormRegion", "getFreeFormRegion", "setFreeFormRegion", "searchRegionId", "getSearchRegionId", "setSearchRegionId", "checkInDate", "Lorg/joda/time/LocalDate;", "getCheckInDate", "()Lorg/joda/time/LocalDate;", "setCheckInDate", "(Lorg/joda/time/LocalDate;)V", "checkoutDate", "getCheckoutDate", "setCheckoutDate", "numberOfGuests", "", "getNumberOfGuests", "()I", "setNumberOfGuests", "(I)V", "numberOfAdults", "getNumberOfAdults", "setNumberOfAdults", "numberOfChildren", "getNumberOfChildren", "setNumberOfChildren", "numberOfRooms", "getNumberOfRooms", "setNumberOfRooms", "searchWindowDays", "getSearchWindowDays", "setSearchWindowDays", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "getDuration", "()Ljava/lang/Integer;", "setDuration", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "resultsReturned", "", "getResultsReturned", "()Z", "setResultsReturned", "(Z)V", "numberOfResults", "getNumberOfResults", "setNumberOfResults", "hasSponsoredListingPresent", "getHasSponsoredListingPresent", "setHasSponsoredListingPresent", "lowestHotelTotalPrice", "getLowestHotelTotalPrice", "setLowestHotelTotalPrice", HotelErrorTrackingConstantsKt.HOTELV2_LOB, "", "Lcom/expedia/bookings/data/hotels/Hotel;", "getHotels", "()Ljava/util/List;", "setHotels", "(Ljava/util/List;)V", "swpEnabled", "getSwpEnabled", "setSwpEnabled", "hasPinnedHotel", "getHasPinnedHotel", "setHasPinnedHotel", "pinnedHotelSoldOut", "getPinnedHotelSoldOut", "setPinnedHotelSoldOut", "hasSoldOutHotel", "getHasSoldOutHotel", "setHasSoldOutHotel", "airAttachedCount", "getAirAttachedCount", "setAirAttachedCount", "memberOnlyDealsCount", "getMemberOnlyDealsCount", "setMemberOnlyDealsCount", "hasResponse", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class HotelSearchTrackingData extends AbstractSearchTrackingData {
    private int airAttachedCount;
    private LocalDate checkInDate;
    private LocalDate checkoutDate;
    private String city;
    private String countryCode;
    private Integer duration;
    private String freeFormRegion;
    private boolean hasPinnedHotel;
    private boolean hasSoldOutHotel;
    private boolean hasSponsoredListingPresent;

    @NotNull
    private List<Hotel> hotels = C41063f.m123527n();
    private String lowestHotelTotalPrice;
    private int memberOnlyDealsCount;
    private int numberOfAdults;
    private int numberOfChildren;
    private int numberOfGuests;
    private String numberOfResults;
    private int numberOfRooms;
    private boolean pinnedHotelSoldOut;
    private String region;
    private boolean resultsReturned;
    private String searchRegionId;
    private String searchWindowDays;
    private String stateProvinceCode;
    private boolean swpEnabled;

    public final int getAirAttachedCount() {
        return this.airAttachedCount;
    }

    public final LocalDate getCheckInDate() {
        return this.checkInDate;
    }

    public final LocalDate getCheckoutDate() {
        return this.checkoutDate;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final Integer getDuration() {
        return this.duration;
    }

    public final String getFreeFormRegion() {
        return this.freeFormRegion;
    }

    public final boolean getHasPinnedHotel() {
        return this.hasPinnedHotel;
    }

    public final boolean getHasSoldOutHotel() {
        return this.hasSoldOutHotel;
    }

    public final boolean getHasSponsoredListingPresent() {
        return this.hasSponsoredListingPresent;
    }

    @NotNull
    public final List<Hotel> getHotels() {
        return this.hotels;
    }

    public final String getLowestHotelTotalPrice() {
        return this.lowestHotelTotalPrice;
    }

    public final int getMemberOnlyDealsCount() {
        return this.memberOnlyDealsCount;
    }

    public final int getNumberOfAdults() {
        return this.numberOfAdults;
    }

    public final int getNumberOfChildren() {
        return this.numberOfChildren;
    }

    public final int getNumberOfGuests() {
        return this.numberOfGuests;
    }

    public final String getNumberOfResults() {
        return this.numberOfResults;
    }

    public final int getNumberOfRooms() {
        return this.numberOfRooms;
    }

    public final boolean getPinnedHotelSoldOut() {
        return this.pinnedHotelSoldOut;
    }

    public final String getRegion() {
        return this.region;
    }

    public final boolean getResultsReturned() {
        return this.resultsReturned;
    }

    public final String getSearchRegionId() {
        return this.searchRegionId;
    }

    public final String getSearchWindowDays() {
        return this.searchWindowDays;
    }

    public final String getStateProvinceCode() {
        return this.stateProvinceCode;
    }

    public final boolean getSwpEnabled() {
        return this.swpEnabled;
    }

    public final boolean hasResponse() {
        return this.resultsReturned;
    }

    public final void setAirAttachedCount(int i14) {
        this.airAttachedCount = i14;
    }

    public final void setCheckInDate(LocalDate localDate) {
        this.checkInDate = localDate;
    }

    public final void setCheckoutDate(LocalDate localDate) {
        this.checkoutDate = localDate;
    }

    public final void setCity(String str) {
        this.city = str;
    }

    public final void setCountryCode(String str) {
        this.countryCode = str;
    }

    public final void setDuration(Integer num) {
        this.duration = num;
    }

    public final void setFreeFormRegion(String str) {
        this.freeFormRegion = str;
    }

    public final void setHasPinnedHotel(boolean z14) {
        this.hasPinnedHotel = z14;
    }

    public final void setHasSoldOutHotel(boolean z14) {
        this.hasSoldOutHotel = z14;
    }

    public final void setHasSponsoredListingPresent(boolean z14) {
        this.hasSponsoredListingPresent = z14;
    }

    public final void setHotels(@NotNull List<Hotel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.hotels = list;
    }

    public final void setLowestHotelTotalPrice(String str) {
        this.lowestHotelTotalPrice = str;
    }

    public final void setMemberOnlyDealsCount(int i14) {
        this.memberOnlyDealsCount = i14;
    }

    public final void setNumberOfAdults(int i14) {
        this.numberOfAdults = i14;
    }

    public final void setNumberOfChildren(int i14) {
        this.numberOfChildren = i14;
    }

    public final void setNumberOfGuests(int i14) {
        this.numberOfGuests = i14;
    }

    public final void setNumberOfResults(String str) {
        this.numberOfResults = str;
    }

    public final void setNumberOfRooms(int i14) {
        this.numberOfRooms = i14;
    }

    public final void setPinnedHotelSoldOut(boolean z14) {
        this.pinnedHotelSoldOut = z14;
    }

    public final void setRegion(String str) {
        this.region = str;
    }

    public final void setResultsReturned(boolean z14) {
        this.resultsReturned = z14;
    }

    public final void setSearchRegionId(String str) {
        this.searchRegionId = str;
    }

    public final void setSearchWindowDays(String str) {
        this.searchWindowDays = str;
    }

    public final void setStateProvinceCode(String str) {
        this.stateProvinceCode = str;
    }

    public final void setSwpEnabled(boolean z14) {
        this.swpEnabled = z14;
    }
}
