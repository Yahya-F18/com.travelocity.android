package com.expedia.bookings.data.hotels;

import com.expedia.bookings.data.BaseApiResponse;
import com.expedia.bookings.data.packages.MultiItemSessionInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: HotelSearchResponse.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u0013\u0010\u0010R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0015X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019R\u001c\u0010\u001d\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u000e\"\u0004\b\u001f\u0010\u0010R\u001c\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001c\u0010&\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u000e\"\u0004\b(\u0010\u0010R\u001a\u0010)\u001a\u00020*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010/\u001a\u0004\u0018\u000100X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/HotelSearchResponse;", "Lcom/expedia/bookings/data/BaseApiResponse;", "<init>", "()V", "hotelList", "", "Lcom/expedia/bookings/data/hotels/Hotel;", "getHotelList", "()Ljava/util/List;", "setHotelList", "(Ljava/util/List;)V", "searchRegionId", "", "getSearchRegionId", "()Ljava/lang/String;", "setSearchRegionId", "(Ljava/lang/String;)V", "regionName", "getRegionName", "setRegionName", "hotelResolvedCheckInDate", "Lorg/joda/time/LocalDate;", "getHotelResolvedCheckInDate", "()Lorg/joda/time/LocalDate;", "setHotelResolvedCheckInDate", "(Lorg/joda/time/LocalDate;)V", "hotelResolvedCheckOutDate", "getHotelResolvedCheckOutDate", "setHotelResolvedCheckOutDate", "shopWithPointsMessage", "getShopWithPointsMessage", "setShopWithPointsMessage", "sessionInfo", "Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "getSessionInfo", "()Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "setSessionInfo", "(Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;)V", "viewedSearchResultId", "getViewedSearchResultId", "setViewedSearchResultId", "totalPropertiesCount", "", "getTotalPropertiesCount", "()I", "setTotalPropertiesCount", "(I)V", "hotelFlexibleSearchData", "Lcom/expedia/bookings/data/hotels/HotelFlexibleSearchData;", "getHotelFlexibleSearchData", "()Lcom/expedia/bookings/data/hotels/HotelFlexibleSearchData;", "setHotelFlexibleSearchData", "(Lcom/expedia/bookings/data/hotels/HotelFlexibleSearchData;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HotelSearchResponse extends BaseApiResponse {
    private HotelFlexibleSearchData hotelFlexibleSearchData;
    private LocalDate hotelResolvedCheckInDate;
    private LocalDate hotelResolvedCheckOutDate;
    private String regionName;
    private MultiItemSessionInfo sessionInfo;
    private String shopWithPointsMessage;
    private int totalPropertiesCount;
    private String viewedSearchResultId;

    @NotNull
    private List<Hotel> hotelList = new ArrayList();

    @NotNull
    private String searchRegionId = "";

    public final HotelFlexibleSearchData getHotelFlexibleSearchData() {
        return this.hotelFlexibleSearchData;
    }

    @NotNull
    public final List<Hotel> getHotelList() {
        return this.hotelList;
    }

    public final LocalDate getHotelResolvedCheckInDate() {
        return this.hotelResolvedCheckInDate;
    }

    public final LocalDate getHotelResolvedCheckOutDate() {
        return this.hotelResolvedCheckOutDate;
    }

    public final String getRegionName() {
        return this.regionName;
    }

    @NotNull
    public final String getSearchRegionId() {
        return this.searchRegionId;
    }

    public final MultiItemSessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final String getShopWithPointsMessage() {
        return this.shopWithPointsMessage;
    }

    public final int getTotalPropertiesCount() {
        return this.totalPropertiesCount;
    }

    public final String getViewedSearchResultId() {
        return this.viewedSearchResultId;
    }

    public final void setHotelFlexibleSearchData(HotelFlexibleSearchData hotelFlexibleSearchData) {
        this.hotelFlexibleSearchData = hotelFlexibleSearchData;
    }

    public final void setHotelList(@NotNull List<Hotel> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.hotelList = list;
    }

    public final void setHotelResolvedCheckInDate(LocalDate localDate) {
        this.hotelResolvedCheckInDate = localDate;
    }

    public final void setHotelResolvedCheckOutDate(LocalDate localDate) {
        this.hotelResolvedCheckOutDate = localDate;
    }

    public final void setRegionName(String str) {
        this.regionName = str;
    }

    public final void setSearchRegionId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.searchRegionId = str;
    }

    public final void setSessionInfo(MultiItemSessionInfo multiItemSessionInfo) {
        this.sessionInfo = multiItemSessionInfo;
    }

    public final void setShopWithPointsMessage(String str) {
        this.shopWithPointsMessage = str;
    }

    public final void setTotalPropertiesCount(int i14) {
        this.totalPropertiesCount = i14;
    }

    public final void setViewedSearchResultId(String str) {
        this.viewedSearchResultId = str;
    }
}
