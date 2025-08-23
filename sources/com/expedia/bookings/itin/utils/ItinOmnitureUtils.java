package com.expedia.bookings.itin.utils;

import com.expedia.bookings.itin.tripstore.data.CarCategory;
import com.expedia.bookings.itin.tripstore.data.CarLocation;
import com.expedia.bookings.itin.tripstore.data.CarPaymentModel;
import com.expedia.bookings.itin.tripstore.data.CarPrice;
import com.expedia.bookings.itin.tripstore.data.CarType;
import com.expedia.bookings.itin.tripstore.data.CarVendor;
import com.expedia.bookings.itin.tripstore.data.Destination;
import com.expedia.bookings.itin.tripstore.data.Flight;
import com.expedia.bookings.itin.tripstore.data.FlightType;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.itin.tripstore.data.ItinCar;
import com.expedia.bookings.itin.tripstore.data.ItinCruise;
import com.expedia.bookings.itin.tripstore.data.ItinFlight;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.ItinLeg;
import com.expedia.bookings.itin.tripstore.data.ItinLx;
import com.expedia.bookings.itin.tripstore.data.LxPrice;
import com.expedia.bookings.itin.tripstore.data.PricingSummary;
import com.expedia.bookings.itin.tripstore.data.RegionId;
import com.expedia.bookings.itin.tripstore.data.TotalPriceDetails;
import com.expedia.bookings.itin.tripstore.data.TripFolder;
import com.expedia.bookings.itin.tripstore.data.extensions.TripExtensionsKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.time.JodaUtils;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.bookingservicing.genericBooking.headsUp.tracking.BookingServicingHeadsUpTrackingKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.utils.HotelDetailConstants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.Days;

/* compiled from: ItinOmnitureUtils.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u000223B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J8\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u000fJ\u001e\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006J\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\fJ\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\u0015\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u0017\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019J\u0010\u0010\u001a\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cJ\u0010\u0010\u001d\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ(\u0010 \u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010!\u001a\u00020\u0006J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0002J\u0010\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020(H\u0002J \u0010)\u001a\u00020#2\u0006\u0010*\u001a\u00020\u00162\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0006H\u0002J\u0010\u0010+\u001a\u00020#2\u0006\u0010,\u001a\u00020-H\u0002J\u0018\u0010.\u001a\u00020#2\u0006\u0010/\u001a\u0002002\u0006\u0010!\u001a\u00020\u0006H\u0002J\u0010\u00101\u001a\u00020\u00062\u0006\u0010/\u001a\u000200H\u0002¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/ItinOmnitureUtils;", "", "<init>", "()V", "createOmnitureTrackingValuesNew", "", "", UrlParamsAndKeys.tripParam, "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "lob", "uniqueId", "currentDate", "Lorg/joda/time/DateTime;", "getRegionId", "folder", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "calculateTripDurationTripFolder", "calculateTripDurationNew", "calculateDaysUntilTripStartNew", "calculateDaysUntilTripStartTripFolder", "buildOrderNumberAndItinNumberStringNew", "carProductInfo", "Lcom/expedia/bookings/itin/tripstore/data/ItinCar;", "getCarCategoryCharacter", "carCategory", "Lcom/expedia/bookings/itin/tripstore/data/CarCategory;", "getCarTypeCharacter", "carType", "Lcom/expedia/bookings/itin/tripstore/data/CarType;", "carPaymentModel", "paymentModel", "Lcom/expedia/bookings/itin/tripstore/data/CarPaymentModel;", "buildLOBProductString", FlightsConstants.LEG_NUMBER, "hotelProductBuilder", "Lcom/expedia/bookings/itin/utils/ItinOmnitureUtils$BuildProductObject;", Constants.PRODUCT_HOTEL, "Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", "lxProductBuilder", "lx", "Lcom/expedia/bookings/itin/tripstore/data/ItinLx;", "carProductBuilder", "car", "cruiseProductBuilder", "cruise", "Lcom/expedia/bookings/itin/tripstore/data/ItinCruise;", "flightProductBuilder", Constants.PRODUCT_FLIGHT, "Lcom/expedia/bookings/itin/tripstore/data/ItinFlight;", "getFlightTripType", "LOB", "BuildProductObject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinOmnitureUtils {
    public static final int $stable = 0;

    @NotNull
    public static final ItinOmnitureUtils INSTANCE = new ItinOmnitureUtils();

    /* compiled from: ItinOmnitureUtils.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/ItinOmnitureUtils$BuildProductObject;", "", "productLOBType", "", "productId", "numberOfUnits", "totalPrice", "bonusMaterial", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getProductLOBType", "()Ljava/lang/String;", "getProductId", "getNumberOfUnits", "getTotalPrice", "getBonusMaterial", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class BuildProductObject {

        @NotNull
        private final String bonusMaterial;

        @NotNull
        private final String numberOfUnits;

        @NotNull
        private final String productId;

        @NotNull
        private final String productLOBType;

        @NotNull
        private final String totalPrice;

        public BuildProductObject(@NotNull String productLOBType, @NotNull String productId, @NotNull String numberOfUnits, @NotNull String totalPrice, @NotNull String bonusMaterial) {
            Intrinsics.checkNotNullParameter(productLOBType, "productLOBType");
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(numberOfUnits, "numberOfUnits");
            Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
            Intrinsics.checkNotNullParameter(bonusMaterial, "bonusMaterial");
            this.productLOBType = productLOBType;
            this.productId = productId;
            this.numberOfUnits = numberOfUnits;
            this.totalPrice = totalPrice;
            this.bonusMaterial = bonusMaterial;
        }

        public static /* synthetic */ BuildProductObject copy$default(BuildProductObject buildProductObject, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = buildProductObject.productLOBType;
            }
            if ((i14 & 2) != 0) {
                str2 = buildProductObject.productId;
            }
            if ((i14 & 4) != 0) {
                str3 = buildProductObject.numberOfUnits;
            }
            if ((i14 & 8) != 0) {
                str4 = buildProductObject.totalPrice;
            }
            if ((i14 & 16) != 0) {
                str5 = buildProductObject.bonusMaterial;
            }
            String str6 = str5;
            String str7 = str3;
            return buildProductObject.copy(str, str2, str7, str4, str6);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getProductLOBType() {
            return this.productLOBType;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getNumberOfUnits() {
            return this.numberOfUnits;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final String getTotalPrice() {
            return this.totalPrice;
        }

        @NotNull
        /* renamed from: component5, reason: from getter */
        public final String getBonusMaterial() {
            return this.bonusMaterial;
        }

        @NotNull
        public final BuildProductObject copy(@NotNull String productLOBType, @NotNull String productId, @NotNull String numberOfUnits, @NotNull String totalPrice, @NotNull String bonusMaterial) {
            Intrinsics.checkNotNullParameter(productLOBType, "productLOBType");
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(numberOfUnits, "numberOfUnits");
            Intrinsics.checkNotNullParameter(totalPrice, "totalPrice");
            Intrinsics.checkNotNullParameter(bonusMaterial, "bonusMaterial");
            return new BuildProductObject(productLOBType, productId, numberOfUnits, totalPrice, bonusMaterial);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BuildProductObject)) {
                return false;
            }
            BuildProductObject buildProductObject = (BuildProductObject) other;
            return Intrinsics.m123810e(this.productLOBType, buildProductObject.productLOBType) && Intrinsics.m123810e(this.productId, buildProductObject.productId) && Intrinsics.m123810e(this.numberOfUnits, buildProductObject.numberOfUnits) && Intrinsics.m123810e(this.totalPrice, buildProductObject.totalPrice) && Intrinsics.m123810e(this.bonusMaterial, buildProductObject.bonusMaterial);
        }

        @NotNull
        public final String getBonusMaterial() {
            return this.bonusMaterial;
        }

        @NotNull
        public final String getNumberOfUnits() {
            return this.numberOfUnits;
        }

        @NotNull
        public final String getProductId() {
            return this.productId;
        }

        @NotNull
        public final String getProductLOBType() {
            return this.productLOBType;
        }

        @NotNull
        public final String getTotalPrice() {
            return this.totalPrice;
        }

        public int hashCode() {
            return (((((((this.productLOBType.hashCode() * 31) + this.productId.hashCode()) * 31) + this.numberOfUnits.hashCode()) * 31) + this.totalPrice.hashCode()) * 31) + this.bonusMaterial.hashCode();
        }

        @NotNull
        public String toString() {
            return "BuildProductObject(productLOBType=" + this.productLOBType + ", productId=" + this.productId + ", numberOfUnits=" + this.numberOfUnits + ", totalPrice=" + this.totalPrice + ", bonusMaterial=" + this.bonusMaterial + ")";
        }

        public /* synthetic */ BuildProductObject(String str, String str2, String str3, String str4, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, str3, str4, (i14 & 16) != 0 ? "" : str5);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ItinOmnitureUtils.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/ItinOmnitureUtils$LOB;", "", "<init>", "(Ljava/lang/String;I)V", "HOTEL", "LX", "CAR", "CRUISE", BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class LOB {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ LOB[] $VALUES;
        public static final LOB HOTEL = new LOB("HOTEL", 0);

        /* renamed from: LX */
        public static final LOB f48582LX = new LOB("LX", 1);
        public static final LOB CAR = new LOB("CAR", 2);
        public static final LOB CRUISE = new LOB("CRUISE", 3);
        public static final LOB FLIGHT = new LOB(BookingServicingHeadsUpTrackingKt.BOOKING_SERVICING_HEADS_UP_SCREEN_PRODUCT_FLIGHTS, 4);

        private static final /* synthetic */ LOB[] $values() {
            return new LOB[]{HOTEL, f48582LX, CAR, CRUISE, FLIGHT};
        }

        static {
            LOB[] lobArr$values = $values();
            $VALUES = lobArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(lobArr$values);
        }

        private LOB(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<LOB> getEntries() {
            return $ENTRIES;
        }

        public static LOB valueOf(String str) {
            return (LOB) Enum.valueOf(LOB.class, str);
        }

        public static LOB[] values() {
            return (LOB[]) $VALUES.clone();
        }
    }

    /* compiled from: ItinOmnitureUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;
        public static final /* synthetic */ int[] $EnumSwitchMapping$3;

        static {
            int[] iArr = new int[CarCategory.values().length];
            try {
                iArr[CarCategory.Mini.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CarCategory.Economy.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CarCategory.Compact.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CarCategory.Midsize.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CarCategory.Standard.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CarCategory.Fullsize.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CarCategory.Premium.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CarCategory.Luxury.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[CarCategory.Special.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[CarCategory.MiniElite.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[CarCategory.EconomyElite.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[CarCategory.CompactElite.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[CarCategory.MidsizeElite.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[CarCategory.StandardElite.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[CarCategory.FullsizeElite.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[CarCategory.PremiumElite.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[CarCategory.LuxuryElite.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[CarCategory.Oversize.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CarType.values().length];
            try {
                iArr2[CarType.TwoDoorCar.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[CarType.ThreeDoorCar.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[CarType.FourDoorCar.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr2[CarType.Van.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr2[CarType.Wagon.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr2[CarType.Limousine.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr2[CarType.RecreationalVehicle.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr2[CarType.Convertible.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr2[CarType.SportsCar.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr2[CarType.SUV.ordinal()] = 10;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr2[CarType.PickupRegularCab.ordinal()] = 11;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr2[CarType.OpenAirAllTerrain.ordinal()] = 12;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr2[CarType.Special.ordinal()] = 13;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr2[CarType.CommercialVanTruck.ordinal()] = 14;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr2[CarType.PickupExtendedCab.ordinal()] = 15;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr2[CarType.SpecialOfferCar.ordinal()] = 16;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr2[CarType.Coupe.ordinal()] = 17;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr2[CarType.Monospace.ordinal()] = 18;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr2[CarType.Motorhome.ordinal()] = 19;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr2[CarType.TwoWheelVehicle.ordinal()] = 20;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr2[CarType.Roadster.ordinal()] = 21;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr2[CarType.Crossover.ordinal()] = 22;
            } catch (NoSuchFieldError unused40) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[CarPaymentModel.values().length];
            try {
                iArr3[CarPaymentModel.AGENCY_COLLECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr3[CarPaymentModel.MERCHANT_COLLECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr3[CarPaymentModel.EXPEDIA_COLLECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused43) {
            }
            $EnumSwitchMapping$2 = iArr3;
            int[] iArr4 = new int[FlightType.values().length];
            try {
                iArr4[FlightType.ONE_WAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr4[FlightType.ROUND_TRIP.ordinal()] = 2;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr4[FlightType.MULTI_DESTINATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused46) {
            }
            $EnumSwitchMapping$3 = iArr4;
        }
    }

    private ItinOmnitureUtils() {
    }

    public static /* synthetic */ String buildLOBProductString$default(ItinOmnitureUtils itinOmnitureUtils, Itin itin, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            str3 = "";
        }
        return itinOmnitureUtils.buildLOBProductString(itin, str, str2, str3);
    }

    private final BuildProductObject carProductBuilder(ItinCar car, Itin trip, String uniqueId) {
        String locationCode;
        String locationCode2;
        String total;
        String strCarProductInfo = carProductInfo(car);
        String strCalculateTripDurationNew = calculateTripDurationNew(trip, "CAR", uniqueId);
        CarPrice price = car.getPrice();
        String str = "";
        String str2 = (price == null || (total = price.getTotal()) == null) ? "" : total;
        StringBuilder sb4 = new StringBuilder();
        String strCarPaymentModel = carPaymentModel(car.getPaymentModel());
        CarLocation pickupLocation = car.getPickupLocation();
        if (pickupLocation == null || (locationCode = pickupLocation.getLocationCode()) == null) {
            locationCode = "";
        }
        CarLocation dropOffLocation = car.getDropOffLocation();
        if (dropOffLocation != null && (locationCode2 = dropOffLocation.getLocationCode()) != null) {
            str = locationCode2;
        }
        String str3 = JodaUtils.format(TripExtensionsKt.tripStartDate(trip), "yyyyMMdd");
        String str4 = JodaUtils.format(TripExtensionsKt.tripEndDate(trip), "yyyyMMdd");
        sb4.append(";;");
        sb4.append("eVar30=");
        sb4.append(strCarPaymentModel);
        sb4.append(":CAR:");
        sb4.append(locationCode);
        sb4.append(FlightsConstants.MINUS_OPERATOR);
        sb4.append(str);
        sb4.append(":");
        sb4.append(str3);
        sb4.append(FlightsConstants.MINUS_OPERATOR);
        sb4.append(str4);
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new BuildProductObject(";CAR:", strCarProductInfo, strCalculateTripDurationNew, str2, string);
    }

    public static /* synthetic */ Map createOmnitureTrackingValuesNew$default(ItinOmnitureUtils itinOmnitureUtils, Itin itin, String str, String str2, DateTime dateTime, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str2 = "";
        }
        if ((i14 & 8) != 0) {
            dateTime = DateTime.now();
        }
        return itinOmnitureUtils.createOmnitureTrackingValuesNew(itin, str, str2, dateTime);
    }

    private final BuildProductObject cruiseProductBuilder(ItinCruise cruise) {
        String totalAmount;
        String cruiseLineCode = cruise.getCruiseLineCode();
        String str = cruiseLineCode == null ? "" : cruiseLineCode;
        List<Object> adultPassengers = cruise.getAdultPassengers();
        int size = adultPassengers != null ? adultPassengers.size() : 0;
        List<Object> childPassengers = cruise.getChildPassengers();
        String strValueOf = String.valueOf(size + (childPassengers != null ? childPassengers.size() : 0));
        PricingSummary pricingSummary = cruise.getPricingSummary();
        return new BuildProductObject(";Cruise:", str, strValueOf, (pricingSummary == null || (totalAmount = pricingSummary.getTotalAmount()) == null) ? "" : totalAmount, null, 16, null);
    }

    private final BuildProductObject flightProductBuilder(ItinFlight flight, String legNumber) {
        String airlineCode;
        List<Flight> segments;
        Flight flight2;
        String flightTripType = getFlightTripType(flight);
        ItinLeg legMatchingLegIndexOrFirstLegIfPresent = TripExtensionsKt.getLegMatchingLegIndexOrFirstLegIfPresent(flight, legNumber);
        if (legMatchingLegIndexOrFirstLegIfPresent == null || (segments = legMatchingLegIndexOrFirstLegIfPresent.getSegments()) == null || (flight2 = (Flight) CollectionsKt.firstOrNull(segments)) == null || (airlineCode = flight2.getAirlineCode()) == null) {
            airlineCode = "";
        }
        return new BuildProductObject(";Flight:", airlineCode, flightTripType, ";", null, 16, null);
    }

    private final String getFlightTripType(ItinFlight flight) {
        if (Intrinsics.m123810e(flight.isSplitTicket(), Boolean.TRUE)) {
            return "ST";
        }
        FlightType flightType = flight.getFlightType();
        int i14 = flightType == null ? -1 : WhenMappings.$EnumSwitchMapping$3[flightType.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? "" : "MD" : "RT" : "OW";
    }

    private final BuildProductObject hotelProductBuilder(ItinHotel hotel) {
        String total;
        String hotelId = hotel.getHotelId();
        String str = hotelId == null ? "" : hotelId;
        String numberOfNights = hotel.getNumberOfNights();
        String str2 = numberOfNights == null ? "" : numberOfNights;
        TotalPriceDetails totalPriceDetails = hotel.getTotalPriceDetails();
        return new BuildProductObject(";Hotel:", str, str2, (totalPriceDetails == null || (total = totalPriceDetails.getTotal()) == null) ? "" : total, null, 16, null);
    }

    private final BuildProductObject lxProductBuilder(ItinLx lx4) {
        String total;
        String activityId = lx4.getActivityId();
        String str = activityId == null ? "" : activityId;
        String travelerCount = lx4.getTravelerCount();
        String str2 = travelerCount == null ? "" : travelerCount;
        LxPrice price = lx4.getPrice();
        return new BuildProductObject(";LX:", str, str2, (price == null || (total = price.getTotal()) == null) ? "" : total, null, 16, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c2  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String buildLOBProductString(@org.jetbrains.annotations.NotNull com.expedia.bookings.itin.tripstore.data.Itin r9, @org.jetbrains.annotations.NotNull java.lang.String r10, @org.jetbrains.annotations.NotNull java.lang.String r11, @org.jetbrains.annotations.NotNull java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.itin.utils.ItinOmnitureUtils.buildLOBProductString(com.expedia.bookings.itin.tripstore.data.Itin, java.lang.String, java.lang.String, java.lang.String):java.lang.String");
    }

    @NotNull
    public final String buildOrderNumberAndItinNumberStringNew(@NotNull Itin trip) {
        Intrinsics.checkNotNullParameter(trip, "trip");
        String orderNumber = trip.getOrderNumber();
        if (orderNumber == null) {
            orderNumber = "NA";
        }
        String tripNumber = trip.getTripNumber();
        String str = orderNumber + "|" + (tripNumber != null ? tripNumber : "NA");
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    public final String calculateDaysUntilTripStartNew(@NotNull Itin trip, @NotNull DateTime currentDate) {
        Intrinsics.checkNotNullParameter(trip, "trip");
        Intrinsics.checkNotNullParameter(currentDate, "currentDate");
        DateTime dateTimeTripStartDate = TripExtensionsKt.tripStartDate(trip);
        if (dateTimeTripStartDate == null) {
            return null;
        }
        int days = Days.daysBetween(currentDate, dateTimeTripStartDate.withTimeAtStartOfDay()).getDays();
        return days >= 1 ? String.valueOf(days + 1) : "0.0";
    }

    public final String calculateDaysUntilTripStartTripFolder(@NotNull TripFolder folder, @NotNull DateTime currentDate) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        Intrinsics.checkNotNullParameter(currentDate, "currentDate");
        int days = Days.daysBetween(currentDate, folder.getStartTime().withTimeAtStartOfDay()).getDays();
        return days >= 1 ? String.valueOf(days + 1) : "0.0";
    }

    @NotNull
    public final String calculateTripDurationNew(@NotNull Itin trip, @NotNull String lob, @NotNull String uniqueId) {
        String numberOfNights;
        Intrinsics.checkNotNullParameter(trip, "trip");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        if (Intrinsics.m123810e(lob, "HOTEL")) {
            ItinHotel hotelMatchingUniqueIdOrFirstHotelIfPresent = TripExtensionsKt.getHotelMatchingUniqueIdOrFirstHotelIfPresent(trip, uniqueId);
            return (hotelMatchingUniqueIdOrFirstHotelIfPresent == null || (numberOfNights = hotelMatchingUniqueIdOrFirstHotelIfPresent.getNumberOfNights()) == null) ? "" : numberOfNights;
        }
        DateTime dateTimeTripStartDate = TripExtensionsKt.tripStartDate(trip);
        DateTime dateTimeTripEndDate = TripExtensionsKt.tripEndDate(trip);
        if (dateTimeTripStartDate == null || dateTimeTripEndDate == null) {
            return "";
        }
        DateTime dateTimeWithTimeAtStartOfDay = dateTimeTripStartDate.withTimeAtStartOfDay();
        DateTime dateTimePlusHours = dateTimeTripEndDate.withTimeAtStartOfDay().plusHours(2);
        return Intrinsics.m123810e(dateTimeWithTimeAtStartOfDay, dateTimePlusHours) ? "0.0" : String.valueOf(Days.daysBetween(dateTimeWithTimeAtStartOfDay, dateTimePlusHours).getDays() + 1);
    }

    @NotNull
    public final String calculateTripDurationTripFolder(@NotNull TripFolder folder) {
        Intrinsics.checkNotNullParameter(folder, "folder");
        DateTime startTime = folder.getStartTime();
        DateTime endTime = folder.getEndTime();
        DateTime dateTimeWithTimeAtStartOfDay = startTime.withTimeAtStartOfDay();
        DateTime dateTimePlusHours = endTime.withTimeAtStartOfDay().plusHours(2);
        return Intrinsics.m123810e(dateTimeWithTimeAtStartOfDay, dateTimePlusHours) ? "0.0" : String.valueOf(Days.daysBetween(dateTimeWithTimeAtStartOfDay, dateTimePlusHours).getDays() + 1);
    }

    @NotNull
    public final String carPaymentModel(CarPaymentModel paymentModel) {
        int i14 = paymentModel == null ? -1 : WhenMappings.$EnumSwitchMapping$2[paymentModel.ordinal()];
        return i14 != 1 ? (i14 == 2 || i14 == 3) ? "Merchant" : "" : "Agency";
    }

    @NotNull
    public final String carProductInfo(ItinCar trip) {
        CarVendor carVendor;
        String code = (trip == null || (carVendor = trip.getCarVendor()) == null) ? null : carVendor.getCode();
        if (code == null) {
            code = "";
        }
        String carCategoryCharacter = getCarCategoryCharacter(trip != null ? trip.getCarCategory() : null);
        String carTypeCharacter = getCarTypeCharacter(trip != null ? trip.getCarType() : null);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(carCategoryCharacter);
        sb4.append(carTypeCharacter);
        String str = code + ":" + ((CharSequence) sb4);
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    @NotNull
    public final Map<String, String> createOmnitureTrackingValuesNew(@NotNull Itin trip, @NotNull String lob, @NotNull String uniqueId, @NotNull DateTime currentDate) {
        Intrinsics.checkNotNullParameter(trip, "trip");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(currentDate, "currentDate");
        String strCalculateTripDurationNew = calculateTripDurationNew(trip, lob, uniqueId);
        String strCalculateDaysUntilTripStartNew = calculateDaysUntilTripStartNew(trip, currentDate);
        String strBuildOrderNumberAndItinNumberStringNew = buildOrderNumberAndItinNumberStringNew(trip);
        String str = JodaUtils.format(TripExtensionsKt.tripStartDate(trip), "yyyy-MM-dd");
        String str2 = JodaUtils.format(TripExtensionsKt.tripEndDate(trip), "yyyy-MM-dd");
        String strBuildLOBProductString$default = buildLOBProductString$default(this, trip, lob, uniqueId, null, 8, null);
        HashMap map = new HashMap();
        map.put(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, strCalculateTripDurationNew);
        map.put("daysUntilTrip", strCalculateDaysUntilTripStartNew);
        map.put("orderAndTripNumbers", strBuildOrderNumberAndItinNumberStringNew);
        map.put("tripStartDate", str);
        map.put("tripEndDate", str2);
        map.put("productString", strBuildLOBProductString$default);
        return map;
    }

    @NotNull
    public final String getCarCategoryCharacter(CarCategory carCategory) {
        switch (carCategory == null ? -1 : WhenMappings.$EnumSwitchMapping$0[carCategory.ordinal()]) {
            case 1:
                return "M";
            case 2:
                return "E";
            case 3:
                return "C";
            case 4:
                return "I";
            case 5:
                return "S";
            case 6:
                return "F";
            case 7:
                return "P";
            case 8:
                return "L";
            case 9:
                return "X";
            case 10:
                return "N";
            case 11:
                return "H";
            case 12:
                return "D";
            case 13:
                return "J";
            case 14:
                return "R";
            case 15:
                return "G";
            case 16:
                return "U";
            case 17:
                return "W";
            case 18:
                return "O";
            default:
                return "";
        }
    }

    @NotNull
    public final String getCarTypeCharacter(CarType carType) {
        switch (carType == null ? -1 : WhenMappings.$EnumSwitchMapping$1[carType.ordinal()]) {
            case 1:
                return "C";
            case 2:
                return "B";
            case 3:
                return "D";
            case 4:
                return "V";
            case 5:
                return "W";
            case 6:
                return "L";
            case 7:
                return "R";
            case 8:
                return "T";
            case 9:
                return "S";
            case 10:
                return "F";
            case 11:
                return "P";
            case 12:
                return "J";
            case 13:
                return "X";
            case 14:
                return "K";
            case 15:
                return "Q";
            case 16:
                return "Z";
            case 17:
                return "E";
            case 18:
                return "M";
            case 19:
                return "H";
            case 20:
                return "Y";
            case 21:
                return "N";
            case 22:
                return "G";
            default:
                return "";
        }
    }

    public final String getRegionId(@NotNull TripFolder folder) {
        RegionId regionId;
        Intrinsics.checkNotNullParameter(folder, "folder");
        Destination destination = folder.getDestination();
        if (destination == null || (regionId = destination.getRegionId()) == null) {
            return null;
        }
        return regionId.getGaiaId();
    }
}
