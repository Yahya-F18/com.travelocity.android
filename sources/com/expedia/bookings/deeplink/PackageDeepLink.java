package com.expedia.bookings.deeplink;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.flights.shared.FlightsConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: PackageDeepLink.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R&\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00180\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR,\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u001e0\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u001e\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001e\u0010(\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R\u001c\u0010+\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0007\"\u0004\b-\u0010\tR\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0007\"\u0004\b0\u0010\tR\u001c\u00101\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0010\"\u0004\b3\u0010\u0012R \u00104\u001a\b\u0012\u0004\u0012\u00020\u001805X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010:\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u0010\"\u0004\b<\u0010\u0012R\u001c\u0010=\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u0010\"\u0004\b?\u0010\u0012R\u001c\u0010@\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\u0010\"\u0004\bB\u0010\u0012R\u001a\u0010C\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u0010\"\u0004\bE\u0010\u0012R\u001c\u0010F\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010\u0010\"\u0004\bH\u0010\u0012R\u001c\u0010I\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0010\"\u0004\bK\u0010\u0012R\u001a\u0010L\u001a\u00020MX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR \u0010R\u001a\b\u0012\u0004\u0012\u00020\u000e05X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u00107\"\u0004\bT\u00109R\u001c\u0010U\u001a\u0004\u0018\u00010VX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u001a\u0010[\u001a\u00020\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\u001c\u0010`\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010\u0010\"\u0004\bb\u0010\u0012R\u001a\u0010c\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010\u0010\"\u0004\be\u0010\u0012R\u001e\u0010f\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\bg\u0010$\"\u0004\bh\u0010&¨\u0006i"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/PackageDeepLink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "<init>", "()V", "startDate", "Lorg/joda/time/LocalDate;", "getStartDate", "()Lorg/joda/time/LocalDate;", "setStartDate", "(Lorg/joda/time/LocalDate;)V", "endDate", "getEndDate", "setEndDate", "origin", "", "getOrigin", "()Ljava/lang/String;", "setOrigin", "(Ljava/lang/String;)V", "destination", "getDestination", "setDestination", "multiRoomAdults", "", "", "getMultiRoomAdults", "()Ljava/util/Map;", "setMultiRoomAdults", "(Ljava/util/Map;)V", "multiRoomChildren", "", "getMultiRoomChildren", "setMultiRoomChildren", "infantSeatingInLap", "", "getInfantSeatingInLap", "()Ljava/lang/Boolean;", "setInfantSeatingInLap", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "partialStay", "getPartialStay", "setPartialStay", "hotelCheckInDate", "getHotelCheckInDate", "setHotelCheckInDate", "hotelCheckOutDate", "getHotelCheckOutDate", "setHotelCheckOutDate", "sortOrder", "getSortOrder", "setSortOrder", "hotelStarRating", "", "getHotelStarRating", "()Ljava/util/List;", "setHotelStarRating", "(Ljava/util/List;)V", "flightCabinClass", "getFlightCabinClass", "setFlightCabinClass", "hotelId", "getHotelId", "setHotelId", "misID", "getMisID", "setMisID", "packageType", "getPackageType", "setPackageType", "multiItemPriceToken", "getMultiItemPriceToken", "setMultiItemPriceToken", "pinnedHotelId", "getPinnedHotelId", "setPinnedHotelId", "deeplinkStrategy", "Lcom/expedia/bookings/deeplink/DeeplinkRenderStrategy;", "getDeeplinkStrategy", "()Lcom/expedia/bookings/deeplink/DeeplinkRenderStrategy;", "setDeeplinkStrategy", "(Lcom/expedia/bookings/deeplink/DeeplinkRenderStrategy;)V", "hotelBrand", "getHotelBrand", "setHotelBrand", "searchProduct", "Lcom/expedia/bookings/deeplink/PackageSearchProduct;", "getSearchProduct", "()Lcom/expedia/bookings/deeplink/PackageSearchProduct;", "setSearchProduct", "(Lcom/expedia/bookings/deeplink/PackageSearchProduct;)V", FlightsConstants.LEG_NUMBER, "getLegNumber", "()I", "setLegNumber", "(I)V", UrlParamsAndKeys.jcidParam, "getJourneysContinuationId", "setJourneysContinuationId", "url", "getUrl", "setUrl", "openOnWebView", "getOpenOnWebView", "setOpenOnWebView", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PackageDeepLink implements DeepLink {
    private String destination;
    private LocalDate endDate;
    private String flightCabinClass;
    private LocalDate hotelCheckInDate;
    private LocalDate hotelCheckOutDate;
    private String hotelId;
    private Boolean infantSeatingInLap;
    private String journeysContinuationId;
    private int legNumber;
    private String misID;
    private String multiItemPriceToken;
    private Boolean openOnWebView;
    private String origin;
    private Boolean partialStay;
    private String pinnedHotelId;
    private String sortOrder;
    private LocalDate startDate;

    @NotNull
    private Map<Integer, Integer> multiRoomAdults = new LinkedHashMap();

    @NotNull
    private Map<Integer, List<Integer>> multiRoomChildren = new LinkedHashMap();

    @NotNull
    private List<Integer> hotelStarRating = C41063f.m123527n();

    @NotNull
    private String packageType = "FH";

    @NotNull
    private DeeplinkRenderStrategy deeplinkStrategy = DeeplinkRenderStrategy.DEFAULT;

    @NotNull
    private List<String> hotelBrand = C41063f.m123527n();
    private PackageSearchProduct searchProduct = PackageSearchProduct.UNKNOWN;

    @NotNull
    private String url = "";

    @NotNull
    public final DeeplinkRenderStrategy getDeeplinkStrategy() {
        return this.deeplinkStrategy;
    }

    public final String getDestination() {
        return this.destination;
    }

    public final LocalDate getEndDate() {
        return this.endDate;
    }

    public final String getFlightCabinClass() {
        return this.flightCabinClass;
    }

    @NotNull
    public final List<String> getHotelBrand() {
        return this.hotelBrand;
    }

    public final LocalDate getHotelCheckInDate() {
        return this.hotelCheckInDate;
    }

    public final LocalDate getHotelCheckOutDate() {
        return this.hotelCheckOutDate;
    }

    public final String getHotelId() {
        return this.hotelId;
    }

    @NotNull
    public final List<Integer> getHotelStarRating() {
        return this.hotelStarRating;
    }

    public final Boolean getInfantSeatingInLap() {
        return this.infantSeatingInLap;
    }

    public final String getJourneysContinuationId() {
        return this.journeysContinuationId;
    }

    public final int getLegNumber() {
        return this.legNumber;
    }

    public final String getMisID() {
        return this.misID;
    }

    public final String getMultiItemPriceToken() {
        return this.multiItemPriceToken;
    }

    @NotNull
    public final Map<Integer, Integer> getMultiRoomAdults() {
        return this.multiRoomAdults;
    }

    @NotNull
    public final Map<Integer, List<Integer>> getMultiRoomChildren() {
        return this.multiRoomChildren;
    }

    public final Boolean getOpenOnWebView() {
        return this.openOnWebView;
    }

    public final String getOrigin() {
        return this.origin;
    }

    @NotNull
    public final String getPackageType() {
        return this.packageType;
    }

    public final Boolean getPartialStay() {
        return this.partialStay;
    }

    public final String getPinnedHotelId() {
        return this.pinnedHotelId;
    }

    public final PackageSearchProduct getSearchProduct() {
        return this.searchProduct;
    }

    public final String getSortOrder() {
        return this.sortOrder;
    }

    public final LocalDate getStartDate() {
        return this.startDate;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    public final void setDeeplinkStrategy(@NotNull DeeplinkRenderStrategy deeplinkRenderStrategy) {
        Intrinsics.checkNotNullParameter(deeplinkRenderStrategy, "<set-?>");
        this.deeplinkStrategy = deeplinkRenderStrategy;
    }

    public final void setDestination(String str) {
        this.destination = str;
    }

    public final void setEndDate(LocalDate localDate) {
        this.endDate = localDate;
    }

    public final void setFlightCabinClass(String str) {
        this.flightCabinClass = str;
    }

    public final void setHotelBrand(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.hotelBrand = list;
    }

    public final void setHotelCheckInDate(LocalDate localDate) {
        this.hotelCheckInDate = localDate;
    }

    public final void setHotelCheckOutDate(LocalDate localDate) {
        this.hotelCheckOutDate = localDate;
    }

    public final void setHotelId(String str) {
        this.hotelId = str;
    }

    public final void setHotelStarRating(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.hotelStarRating = list;
    }

    public final void setInfantSeatingInLap(Boolean bool) {
        this.infantSeatingInLap = bool;
    }

    public final void setJourneysContinuationId(String str) {
        this.journeysContinuationId = str;
    }

    public final void setLegNumber(int i14) {
        this.legNumber = i14;
    }

    public final void setMisID(String str) {
        this.misID = str;
    }

    public final void setMultiItemPriceToken(String str) {
        this.multiItemPriceToken = str;
    }

    public final void setMultiRoomAdults(@NotNull Map<Integer, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.multiRoomAdults = map;
    }

    public final void setMultiRoomChildren(@NotNull Map<Integer, List<Integer>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.multiRoomChildren = map;
    }

    public final void setOpenOnWebView(Boolean bool) {
        this.openOnWebView = bool;
    }

    public final void setOrigin(String str) {
        this.origin = str;
    }

    public final void setPackageType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.packageType = str;
    }

    public final void setPartialStay(Boolean bool) {
        this.partialStay = bool;
    }

    public final void setPinnedHotelId(String str) {
        this.pinnedHotelId = str;
    }

    public final void setSearchProduct(PackageSearchProduct packageSearchProduct) {
        this.searchProduct = packageSearchProduct;
    }

    public final void setSortOrder(String str) {
        this.sortOrder = str;
    }

    public final void setStartDate(LocalDate localDate) {
        this.startDate = localDate;
    }

    public final void setUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.url = str;
    }
}
