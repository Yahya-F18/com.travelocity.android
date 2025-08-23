package com.expedia.bookings.data.multiitem;

import com.expedia.bookings.data.flights.FlightLeg;
import com.expedia.bookings.data.hotels.Hotel;
import com.expedia.bookings.data.hotels.HotelOffersResponse;
import com.expedia.bookings.data.hotels.Neighborhood;
import com.expedia.bookings.data.hotels.PriceOption;
import com.expedia.bookings.data.multiitem.PackageErrorDetails;
import com.expedia.bookings.platformfeatures.Money;
import com.expedia.hotels.constants.HotelErrorTrackingConstantsKt;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: BundleSearchResponse.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0004H&J\b\u0010\b\u001a\u00020\u0004H&J\b\u0010\t\u001a\u00020\nH&J\b\u0010\u000b\u001a\u00020\nH&J\b\u0010\f\u001a\u00020\nH&J\u000e\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003H&J\u0016\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0003H&J\u000e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u0003H&J\b\u0010\u0014\u001a\u00020\u0006H&J\n\u0010\u0015\u001a\u0004\u0018\u00010\u0004H&J\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H&J\n\u0010\u0019\u001a\u0004\u0018\u00010\u0004H&J\u001c\u0010\u001a\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H&J\u001c\u0010\u001b\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H&J\b\u0010\u001c\u001a\u00020\u0006H&J\n\u0010\u001d\u001a\u0004\u0018\u00010\u0004H&J\n\u0010\u001e\u001a\u0004\u0018\u00010\u0004H&J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0003H&J\b\u0010%\u001a\u00020\u0006H&J\u0014\u0010*\u001a\u0004\u0018\u00010+2\b\u0010,\u001a\u0004\u0018\u00010\u0004H&J\u0014\u0010-\u001a\u0004\u0018\u00010+2\b\u0010.\u001a\u0004\u0018\u00010\u0004H&J(\u0010/\u001a\u0004\u0018\u00010+2\b\u00100\u001a\u0004\u0018\u00010\u00042\b\u00101\u001a\u0004\u0018\u00010\u00042\b\u00102\u001a\u0004\u0018\u00010\u0004H&J\u0018\u00103\u001a\u00020\n2\u0006\u00104\u001a\u00020\u00042\u0006\u00105\u001a\u00020\nH&J\b\u00106\u001a\u00020\nH&J\u000e\u00107\u001a\b\u0012\u0004\u0012\u0002080\u0003H&J\b\u00109\u001a\u00020\u0006H&J\b\u0010:\u001a\u00020\u0006H&J\u000e\u0010;\u001a\b\u0012\u0004\u0012\u00020<0\u0003H&R\u0012\u0010\u001f\u001a\u00020 X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0012\u0010&\u001a\u00020'X¦\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006="}, m122960d2 = {"Lcom/expedia/bookings/data/multiitem/BundleSearchResponse;", "", "getHotelOffersInventoryTypes", "", "", "hasAtleastOne3PIOffer", "", "getHotelCheckInDate", "getHotelCheckOutDate", "getHotelResultsCount", "", "getTotalHotelsCount", "getAvailableHotelsCount", "getHotels", "Lcom/expedia/bookings/data/hotels/Hotel;", "addHotels", "", HotelErrorTrackingConstantsKt.HOTELV2_LOB, "getFlightLegs", "Lcom/expedia/bookings/data/flights/FlightLeg;", "hasSponsoredHotelListing", "getCurrencyCode", "getSelectedFlightPIID", "outboundLegId", "inboundLegId", "getFirstFlightPIID", "isSplitTicketFlights", "isEvolable", "hasErrors", "getRatePlanCode", "getRoomTypeCode", "firstError", "Lcom/expedia/bookings/data/multiitem/PackageErrorDetails$PackageAPIErrorDetails;", "getFirstError", "()Lcom/expedia/bookings/data/multiitem/PackageErrorDetails$PackageAPIErrorDetails;", "getBundleRoomResponse", "Lcom/expedia/bookings/data/hotels/HotelOffersResponse$HotelRoomResponse;", "hasRoomResponseErrors", "roomResponseFirstErrorCode", "Lcom/expedia/bookings/data/multiitem/PackageErrorDetails$ApiErrorDetails;", "getRoomResponseFirstErrorCode", "()Lcom/expedia/bookings/data/multiitem/PackageErrorDetails$ApiErrorDetails;", "getSelectedFlightReferenceTotalPriceFromPIID", "Lcom/expedia/bookings/platformfeatures/Money;", "piid", "getSelectedHotelReferenceTotalPriceFromPIID", "flightPIID", "getSelectedHotelReferenceTotalPriceFrom", "hotelID", "ratePlanCode", "roomTypeCode", "getRoomNightsForSelectedOffer", "legId", "oldHotelNights", "getFlightResultsCount", "getAllNeighborhoodsInSearchRegion", "Lcom/expedia/bookings/data/hotels/Neighborhood;", "hasAtleastOneSellableHotel", "hasAtleastOneSoldoutHotel", "getPriceOptions", "Lcom/expedia/bookings/data/hotels/PriceOption;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface BundleSearchResponse {
    void addHotels(@NotNull List<Hotel> hotels);

    @NotNull
    List<Neighborhood> getAllNeighborhoodsInSearchRegion();

    int getAvailableHotelsCount();

    @NotNull
    List<HotelOffersResponse.HotelRoomResponse> getBundleRoomResponse();

    String getCurrencyCode();

    @NotNull
    PackageErrorDetails.PackageAPIErrorDetails getFirstError();

    String getFirstFlightPIID();

    @NotNull
    List<FlightLeg> getFlightLegs();

    int getFlightResultsCount();

    @NotNull
    String getHotelCheckInDate();

    @NotNull
    String getHotelCheckOutDate();

    @NotNull
    List<String> getHotelOffersInventoryTypes();

    int getHotelResultsCount();

    @NotNull
    List<Hotel> getHotels();

    @NotNull
    List<PriceOption> getPriceOptions();

    String getRatePlanCode();

    int getRoomNightsForSelectedOffer(@NotNull String legId, int oldHotelNights);

    @NotNull
    PackageErrorDetails.ApiErrorDetails getRoomResponseFirstErrorCode();

    String getRoomTypeCode();

    String getSelectedFlightPIID(String outboundLegId, String inboundLegId);

    Money getSelectedFlightReferenceTotalPriceFromPIID(String piid);

    Money getSelectedHotelReferenceTotalPriceFrom(String hotelID, String ratePlanCode, String roomTypeCode);

    Money getSelectedHotelReferenceTotalPriceFromPIID(String flightPIID);

    int getTotalHotelsCount();

    boolean hasAtleastOne3PIOffer();

    boolean hasAtleastOneSellableHotel();

    boolean hasAtleastOneSoldoutHotel();

    boolean hasErrors();

    boolean hasRoomResponseErrors();

    boolean hasSponsoredHotelListing();

    boolean isEvolable(String outboundLegId, String inboundLegId);

    boolean isSplitTicketFlights(String outboundLegId, String inboundLegId);
}
