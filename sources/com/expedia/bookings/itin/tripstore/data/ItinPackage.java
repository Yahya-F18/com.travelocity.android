package com.expedia.bookings.itin.tripstore.data;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.itin.tripstore.data.extensions.HasProducts;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.hotels.constants.HotelErrorTrackingConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinPackage.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005HÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0012HÆ\u0003J\u008d\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00052\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00052\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010,HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u001c\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0018R\u001c\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u001c\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0018R\u001c\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00060"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/ItinPackage;", "Lcom/expedia/bookings/itin/tripstore/data/extensions/HasProducts;", "uniqueID", "", HotelErrorTrackingConstantsKt.HOTELV2_LOB, "", "Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", "flights", "Lcom/expedia/bookings/itin/tripstore/data/ItinFlight;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "Lcom/expedia/bookings/itin/tripstore/data/ItinCar;", "activities", "Lcom/expedia/bookings/itin/tripstore/data/ItinLx;", "cruises", "Lcom/expedia/bookings/itin/tripstore/data/ItinCruise;", "rails", "Lcom/expedia/bookings/itin/tripstore/data/ItinRail;", AppsFlyerConstants.PRICE, "Lcom/expedia/bookings/itin/tripstore/data/Price;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/expedia/bookings/itin/tripstore/data/Price;)V", "getUniqueID", "()Ljava/lang/String;", "getHotels", "()Ljava/util/List;", "getFlights", "getCars", "getActivities", "getCruises", "getRails", "getPrice", "()Lcom/expedia/bookings/itin/tripstore/data/Price;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ItinPackage implements HasProducts {
    private final List<ItinLx> activities;
    private final List<ItinCar> cars;
    private final List<ItinCruise> cruises;
    private final List<ItinFlight> flights;
    private final List<ItinHotel> hotels;
    private final Price price;
    private final List<ItinRail> rails;
    private final String uniqueID;

    public ItinPackage(String str, List<ItinHotel> list, List<ItinFlight> list2, List<ItinCar> list3, List<ItinLx> list4, List<ItinCruise> list5, List<ItinRail> list6, Price price) {
        this.uniqueID = str;
        this.hotels = list;
        this.flights = list2;
        this.cars = list3;
        this.activities = list4;
        this.cruises = list5;
        this.rails = list6;
        this.price = price;
    }

    public static /* synthetic */ ItinPackage copy$default(ItinPackage itinPackage, String str, List list, List list2, List list3, List list4, List list5, List list6, Price price, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = itinPackage.uniqueID;
        }
        if ((i14 & 2) != 0) {
            list = itinPackage.hotels;
        }
        if ((i14 & 4) != 0) {
            list2 = itinPackage.flights;
        }
        if ((i14 & 8) != 0) {
            list3 = itinPackage.cars;
        }
        if ((i14 & 16) != 0) {
            list4 = itinPackage.activities;
        }
        if ((i14 & 32) != 0) {
            list5 = itinPackage.cruises;
        }
        if ((i14 & 64) != 0) {
            list6 = itinPackage.rails;
        }
        if ((i14 & 128) != 0) {
            price = itinPackage.price;
        }
        List list7 = list6;
        Price price2 = price;
        List list8 = list4;
        List list9 = list5;
        return itinPackage.copy(str, list, list2, list3, list8, list9, list7, price2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getUniqueID() {
        return this.uniqueID;
    }

    public final List<ItinHotel> component2() {
        return this.hotels;
    }

    public final List<ItinFlight> component3() {
        return this.flights;
    }

    public final List<ItinCar> component4() {
        return this.cars;
    }

    public final List<ItinLx> component5() {
        return this.activities;
    }

    public final List<ItinCruise> component6() {
        return this.cruises;
    }

    public final List<ItinRail> component7() {
        return this.rails;
    }

    /* renamed from: component8, reason: from getter */
    public final Price getPrice() {
        return this.price;
    }

    @NotNull
    public final ItinPackage copy(String uniqueID, List<ItinHotel> hotels, List<ItinFlight> flights, List<ItinCar> cars, List<ItinLx> activities, List<ItinCruise> cruises, List<ItinRail> rails, Price price) {
        return new ItinPackage(uniqueID, hotels, flights, cars, activities, cruises, rails, price);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItinPackage)) {
            return false;
        }
        ItinPackage itinPackage = (ItinPackage) other;
        return Intrinsics.m123810e(this.uniqueID, itinPackage.uniqueID) && Intrinsics.m123810e(this.hotels, itinPackage.hotels) && Intrinsics.m123810e(this.flights, itinPackage.flights) && Intrinsics.m123810e(this.cars, itinPackage.cars) && Intrinsics.m123810e(this.activities, itinPackage.activities) && Intrinsics.m123810e(this.cruises, itinPackage.cruises) && Intrinsics.m123810e(this.rails, itinPackage.rails) && Intrinsics.m123810e(this.price, itinPackage.price);
    }

    @Override // com.expedia.bookings.itin.tripstore.data.extensions.HasProducts
    public List<ItinLx> getActivities() {
        return this.activities;
    }

    @Override // com.expedia.bookings.itin.tripstore.data.extensions.HasProducts
    public List<ItinCar> getCars() {
        return this.cars;
    }

    @Override // com.expedia.bookings.itin.tripstore.data.extensions.HasProducts
    public List<ItinCruise> getCruises() {
        return this.cruises;
    }

    @Override // com.expedia.bookings.itin.tripstore.data.extensions.HasProducts
    public List<ItinFlight> getFlights() {
        return this.flights;
    }

    @Override // com.expedia.bookings.itin.tripstore.data.extensions.HasProducts
    public List<ItinHotel> getHotels() {
        return this.hotels;
    }

    public final Price getPrice() {
        return this.price;
    }

    @Override // com.expedia.bookings.itin.tripstore.data.extensions.HasProducts
    public List<ItinRail> getRails() {
        return this.rails;
    }

    public final String getUniqueID() {
        return this.uniqueID;
    }

    public int hashCode() {
        String str = this.uniqueID;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<ItinHotel> list = this.hotels;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<ItinFlight> list2 = this.flights;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ItinCar> list3 = this.cars;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<ItinLx> list4 = this.activities;
        int iHashCode5 = (iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<ItinCruise> list5 = this.cruises;
        int iHashCode6 = (iHashCode5 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<ItinRail> list6 = this.rails;
        int iHashCode7 = (iHashCode6 + (list6 == null ? 0 : list6.hashCode())) * 31;
        Price price = this.price;
        return iHashCode7 + (price != null ? price.hashCode() : 0);
    }

    @Override // com.expedia.bookings.itin.tripstore.data.extensions.HasProducts
    @NotNull
    public List<TripProducts> listOfTripProducts() {
        return HasProducts.DefaultImpls.listOfTripProducts(this);
    }

    @NotNull
    public String toString() {
        return "ItinPackage(uniqueID=" + this.uniqueID + ", hotels=" + this.hotels + ", flights=" + this.flights + ", cars=" + this.cars + ", activities=" + this.activities + ", cruises=" + this.cruises + ", rails=" + this.rails + ", price=" + this.price + ")";
    }
}
