package com.expedia.cars.data.details;

import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J^\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0015J\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b'\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010$\u001a\u0004\b(\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010)\u001a\u0004\b*\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b,\u0010\u0017R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010-\u001a\u0004\b.\u0010\u0019¨\u0006/"}, m122960d2 = {"Lcom/expedia/cars/data/details/Location;", "", "Lcom/expedia/cars/data/details/LocationInfo;", PlaceTypes.ADDRESS, "dateTime", "hoursOfOperation", "instruction", "", "title", "Lcom/expedia/cars/data/details/CarDetailsMap;", "mapData", "Ltl/j;", "addressClickedAnalytics", "<init>", "(Lcom/expedia/cars/data/details/LocationInfo;Lcom/expedia/cars/data/details/LocationInfo;Lcom/expedia/cars/data/details/LocationInfo;Lcom/expedia/cars/data/details/LocationInfo;Ljava/lang/String;Lcom/expedia/cars/data/details/CarDetailsMap;Ltl/j;)V", "component1", "()Lcom/expedia/cars/data/details/LocationInfo;", "component2", "component3", "component4", "component5", "()Ljava/lang/String;", "component6", "()Lcom/expedia/cars/data/details/CarDetailsMap;", "component7", "()Ltl/j;", "copy", "(Lcom/expedia/cars/data/details/LocationInfo;Lcom/expedia/cars/data/details/LocationInfo;Lcom/expedia/cars/data/details/LocationInfo;Lcom/expedia/cars/data/details/LocationInfo;Ljava/lang/String;Lcom/expedia/cars/data/details/CarDetailsMap;Ltl/j;)Lcom/expedia/cars/data/details/Location;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/cars/data/details/LocationInfo;", "getAddress", "getDateTime", "getHoursOfOperation", "getInstruction", "Ljava/lang/String;", "getTitle", "Lcom/expedia/cars/data/details/CarDetailsMap;", "getMapData", "Ltl/j;", "getAddressClickedAnalytics", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Location {
    public static final int $stable = 8;

    @NotNull
    private final LocationInfo address;
    private final CarAnalytics addressClickedAnalytics;

    @NotNull
    private final LocationInfo dateTime;
    private final LocationInfo hoursOfOperation;
    private final LocationInfo instruction;
    private final CarDetailsMap mapData;

    @NotNull
    private final String title;

    public Location(@NotNull LocationInfo address, @NotNull LocationInfo dateTime, LocationInfo locationInfo, LocationInfo locationInfo2, @NotNull String title, CarDetailsMap carDetailsMap, CarAnalytics carAnalytics) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        Intrinsics.checkNotNullParameter(title, "title");
        this.address = address;
        this.dateTime = dateTime;
        this.hoursOfOperation = locationInfo;
        this.instruction = locationInfo2;
        this.title = title;
        this.mapData = carDetailsMap;
        this.addressClickedAnalytics = carAnalytics;
    }

    public static /* synthetic */ Location copy$default(Location location, LocationInfo locationInfo, LocationInfo locationInfo2, LocationInfo locationInfo3, LocationInfo locationInfo4, String str, CarDetailsMap carDetailsMap, CarAnalytics carAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            locationInfo = location.address;
        }
        if ((i14 & 2) != 0) {
            locationInfo2 = location.dateTime;
        }
        if ((i14 & 4) != 0) {
            locationInfo3 = location.hoursOfOperation;
        }
        if ((i14 & 8) != 0) {
            locationInfo4 = location.instruction;
        }
        if ((i14 & 16) != 0) {
            str = location.title;
        }
        if ((i14 & 32) != 0) {
            carDetailsMap = location.mapData;
        }
        if ((i14 & 64) != 0) {
            carAnalytics = location.addressClickedAnalytics;
        }
        CarDetailsMap carDetailsMap2 = carDetailsMap;
        CarAnalytics carAnalytics2 = carAnalytics;
        String str2 = str;
        LocationInfo locationInfo5 = locationInfo3;
        return location.copy(locationInfo, locationInfo2, locationInfo5, locationInfo4, str2, carDetailsMap2, carAnalytics2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final LocationInfo getAddress() {
        return this.address;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final LocationInfo getDateTime() {
        return this.dateTime;
    }

    /* renamed from: component3, reason: from getter */
    public final LocationInfo getHoursOfOperation() {
        return this.hoursOfOperation;
    }

    /* renamed from: component4, reason: from getter */
    public final LocationInfo getInstruction() {
        return this.instruction;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component6, reason: from getter */
    public final CarDetailsMap getMapData() {
        return this.mapData;
    }

    /* renamed from: component7, reason: from getter */
    public final CarAnalytics getAddressClickedAnalytics() {
        return this.addressClickedAnalytics;
    }

    @NotNull
    public final Location copy(@NotNull LocationInfo address, @NotNull LocationInfo dateTime, LocationInfo hoursOfOperation, LocationInfo instruction, @NotNull String title, CarDetailsMap mapData, CarAnalytics addressClickedAnalytics) {
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        Intrinsics.checkNotNullParameter(title, "title");
        return new Location(address, dateTime, hoursOfOperation, instruction, title, mapData, addressClickedAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Location)) {
            return false;
        }
        Location location = (Location) other;
        return Intrinsics.m123810e(this.address, location.address) && Intrinsics.m123810e(this.dateTime, location.dateTime) && Intrinsics.m123810e(this.hoursOfOperation, location.hoursOfOperation) && Intrinsics.m123810e(this.instruction, location.instruction) && Intrinsics.m123810e(this.title, location.title) && Intrinsics.m123810e(this.mapData, location.mapData) && Intrinsics.m123810e(this.addressClickedAnalytics, location.addressClickedAnalytics);
    }

    @NotNull
    public final LocationInfo getAddress() {
        return this.address;
    }

    public final CarAnalytics getAddressClickedAnalytics() {
        return this.addressClickedAnalytics;
    }

    @NotNull
    public final LocationInfo getDateTime() {
        return this.dateTime;
    }

    public final LocationInfo getHoursOfOperation() {
        return this.hoursOfOperation;
    }

    public final LocationInfo getInstruction() {
        return this.instruction;
    }

    public final CarDetailsMap getMapData() {
        return this.mapData;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.address.hashCode() * 31) + this.dateTime.hashCode()) * 31;
        LocationInfo locationInfo = this.hoursOfOperation;
        int iHashCode2 = (iHashCode + (locationInfo == null ? 0 : locationInfo.hashCode())) * 31;
        LocationInfo locationInfo2 = this.instruction;
        int iHashCode3 = (((iHashCode2 + (locationInfo2 == null ? 0 : locationInfo2.hashCode())) * 31) + this.title.hashCode()) * 31;
        CarDetailsMap carDetailsMap = this.mapData;
        int iHashCode4 = (iHashCode3 + (carDetailsMap == null ? 0 : carDetailsMap.hashCode())) * 31;
        CarAnalytics carAnalytics = this.addressClickedAnalytics;
        return iHashCode4 + (carAnalytics != null ? carAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Location(address=" + this.address + ", dateTime=" + this.dateTime + ", hoursOfOperation=" + this.hoursOfOperation + ", instruction=" + this.instruction + ", title=" + this.title + ", mapData=" + this.mapData + ", addressClickedAnalytics=" + this.addressClickedAnalytics + ")";
    }

    public /* synthetic */ Location(LocationInfo locationInfo, LocationInfo locationInfo2, LocationInfo locationInfo3, LocationInfo locationInfo4, String str, CarDetailsMap carDetailsMap, CarAnalytics carAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(locationInfo, locationInfo2, locationInfo3, locationInfo4, str, carDetailsMap, (i14 & 64) != 0 ? null : carAnalytics);
    }
}
