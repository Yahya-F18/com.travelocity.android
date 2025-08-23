package com.expedia.cars.data.dropoff;

import com.expedia.cars.data.details.Button;
import com.expedia.cars.data.details.Vehicle;
import com.expedia.cars.data.details.Vendor;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DropOffSelection.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\t\u0010&\u001a\u00020\u000fHÆ\u0003JO\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u0006/"}, m122960d2 = {"Lcom/expedia/cars/data/dropoff/CarDropOffOfferCard;", "", "carPriceDetail", "Lcom/expedia/cars/data/dropoff/CarPriceDetail;", "detailsContext", "Lcom/expedia/cars/data/dropoff/DetailsContext;", "selectButton", "Lcom/expedia/cars/data/details/Button;", "tripLocations", "Lcom/expedia/cars/data/dropoff/TripLocations;", "vehicle", "Lcom/expedia/cars/data/details/Vehicle;", OTUXParamsKeys.OT_UX_VENDOR, "Lcom/expedia/cars/data/details/Vendor;", "viewMap", "Lcom/expedia/cars/data/dropoff/ViewMap;", "<init>", "(Lcom/expedia/cars/data/dropoff/CarPriceDetail;Lcom/expedia/cars/data/dropoff/DetailsContext;Lcom/expedia/cars/data/details/Button;Lcom/expedia/cars/data/dropoff/TripLocations;Lcom/expedia/cars/data/details/Vehicle;Lcom/expedia/cars/data/details/Vendor;Lcom/expedia/cars/data/dropoff/ViewMap;)V", "getCarPriceDetail", "()Lcom/expedia/cars/data/dropoff/CarPriceDetail;", "getDetailsContext", "()Lcom/expedia/cars/data/dropoff/DetailsContext;", "getSelectButton", "()Lcom/expedia/cars/data/details/Button;", "getTripLocations", "()Lcom/expedia/cars/data/dropoff/TripLocations;", "getVehicle", "()Lcom/expedia/cars/data/details/Vehicle;", "getVendor", "()Lcom/expedia/cars/data/details/Vendor;", "getViewMap", "()Lcom/expedia/cars/data/dropoff/ViewMap;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CarDropOffOfferCard {
    public static final int $stable = 8;

    @NotNull
    private final CarPriceDetail carPriceDetail;

    @NotNull
    private final DetailsContext detailsContext;

    @NotNull
    private final Button selectButton;

    @NotNull
    private final TripLocations tripLocations;

    @NotNull
    private final Vehicle vehicle;

    @NotNull
    private final Vendor vendor;

    @NotNull
    private final ViewMap viewMap;

    public CarDropOffOfferCard(@NotNull CarPriceDetail carPriceDetail, @NotNull DetailsContext detailsContext, @NotNull Button selectButton, @NotNull TripLocations tripLocations, @NotNull Vehicle vehicle, @NotNull Vendor vendor, @NotNull ViewMap viewMap) {
        Intrinsics.checkNotNullParameter(carPriceDetail, "carPriceDetail");
        Intrinsics.checkNotNullParameter(detailsContext, "detailsContext");
        Intrinsics.checkNotNullParameter(selectButton, "selectButton");
        Intrinsics.checkNotNullParameter(tripLocations, "tripLocations");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(viewMap, "viewMap");
        this.carPriceDetail = carPriceDetail;
        this.detailsContext = detailsContext;
        this.selectButton = selectButton;
        this.tripLocations = tripLocations;
        this.vehicle = vehicle;
        this.vendor = vendor;
        this.viewMap = viewMap;
    }

    public static /* synthetic */ CarDropOffOfferCard copy$default(CarDropOffOfferCard carDropOffOfferCard, CarPriceDetail carPriceDetail, DetailsContext detailsContext, Button button, TripLocations tripLocations, Vehicle vehicle, Vendor vendor, ViewMap viewMap, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            carPriceDetail = carDropOffOfferCard.carPriceDetail;
        }
        if ((i14 & 2) != 0) {
            detailsContext = carDropOffOfferCard.detailsContext;
        }
        if ((i14 & 4) != 0) {
            button = carDropOffOfferCard.selectButton;
        }
        if ((i14 & 8) != 0) {
            tripLocations = carDropOffOfferCard.tripLocations;
        }
        if ((i14 & 16) != 0) {
            vehicle = carDropOffOfferCard.vehicle;
        }
        if ((i14 & 32) != 0) {
            vendor = carDropOffOfferCard.vendor;
        }
        if ((i14 & 64) != 0) {
            viewMap = carDropOffOfferCard.viewMap;
        }
        Vendor vendor2 = vendor;
        ViewMap viewMap2 = viewMap;
        Vehicle vehicle2 = vehicle;
        Button button2 = button;
        return carDropOffOfferCard.copy(carPriceDetail, detailsContext, button2, tripLocations, vehicle2, vendor2, viewMap2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CarPriceDetail getCarPriceDetail() {
        return this.carPriceDetail;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final DetailsContext getDetailsContext() {
        return this.detailsContext;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Button getSelectButton() {
        return this.selectButton;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final TripLocations getTripLocations() {
        return this.tripLocations;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final Vendor getVendor() {
        return this.vendor;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final ViewMap getViewMap() {
        return this.viewMap;
    }

    @NotNull
    public final CarDropOffOfferCard copy(@NotNull CarPriceDetail carPriceDetail, @NotNull DetailsContext detailsContext, @NotNull Button selectButton, @NotNull TripLocations tripLocations, @NotNull Vehicle vehicle, @NotNull Vendor vendor, @NotNull ViewMap viewMap) {
        Intrinsics.checkNotNullParameter(carPriceDetail, "carPriceDetail");
        Intrinsics.checkNotNullParameter(detailsContext, "detailsContext");
        Intrinsics.checkNotNullParameter(selectButton, "selectButton");
        Intrinsics.checkNotNullParameter(tripLocations, "tripLocations");
        Intrinsics.checkNotNullParameter(vehicle, "vehicle");
        Intrinsics.checkNotNullParameter(vendor, "vendor");
        Intrinsics.checkNotNullParameter(viewMap, "viewMap");
        return new CarDropOffOfferCard(carPriceDetail, detailsContext, selectButton, tripLocations, vehicle, vendor, viewMap);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarDropOffOfferCard)) {
            return false;
        }
        CarDropOffOfferCard carDropOffOfferCard = (CarDropOffOfferCard) other;
        return Intrinsics.m123810e(this.carPriceDetail, carDropOffOfferCard.carPriceDetail) && Intrinsics.m123810e(this.detailsContext, carDropOffOfferCard.detailsContext) && Intrinsics.m123810e(this.selectButton, carDropOffOfferCard.selectButton) && Intrinsics.m123810e(this.tripLocations, carDropOffOfferCard.tripLocations) && Intrinsics.m123810e(this.vehicle, carDropOffOfferCard.vehicle) && Intrinsics.m123810e(this.vendor, carDropOffOfferCard.vendor) && Intrinsics.m123810e(this.viewMap, carDropOffOfferCard.viewMap);
    }

    @NotNull
    public final CarPriceDetail getCarPriceDetail() {
        return this.carPriceDetail;
    }

    @NotNull
    public final DetailsContext getDetailsContext() {
        return this.detailsContext;
    }

    @NotNull
    public final Button getSelectButton() {
        return this.selectButton;
    }

    @NotNull
    public final TripLocations getTripLocations() {
        return this.tripLocations;
    }

    @NotNull
    public final Vehicle getVehicle() {
        return this.vehicle;
    }

    @NotNull
    public final Vendor getVendor() {
        return this.vendor;
    }

    @NotNull
    public final ViewMap getViewMap() {
        return this.viewMap;
    }

    public int hashCode() {
        return (((((((((((this.carPriceDetail.hashCode() * 31) + this.detailsContext.hashCode()) * 31) + this.selectButton.hashCode()) * 31) + this.tripLocations.hashCode()) * 31) + this.vehicle.hashCode()) * 31) + this.vendor.hashCode()) * 31) + this.viewMap.hashCode();
    }

    @NotNull
    public String toString() {
        return "CarDropOffOfferCard(carPriceDetail=" + this.carPriceDetail + ", detailsContext=" + this.detailsContext + ", selectButton=" + this.selectButton + ", tripLocations=" + this.tripLocations + ", vehicle=" + this.vehicle + ", vendor=" + this.vendor + ", viewMap=" + this.viewMap + ")";
    }
}
