package com.expedia.bookings.data.flights;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightCreateTripParams.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001*Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0014\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010&H\u0002J\u0012\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010(J\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010(R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0014¨\u0006+"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/FlightCreateTripParams;", "", "productKey", "", "flexEnabled", "", "featureOverride", "fareFamilyCode", "fareFamilyCodeSecondLeg", "fareFamilyTotalPrice", "Ljava/math/BigDecimal;", "numberOfAdultTravelers", "", "childTravelerAge", "", "infantSeatingInLap", "oldPriceFromSearch", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/math/BigDecimal;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/String;)V", "getProductKey", "()Ljava/lang/String;", "getFlexEnabled", "()Z", "getFeatureOverride", "getFareFamilyCode", "getFareFamilyCodeSecondLeg", "getFareFamilyTotalPrice", "()Ljava/math/BigDecimal;", "getNumberOfAdultTravelers", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getChildTravelerAge", "()Ljava/util/List;", "getInfantSeatingInLap", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getOldPriceFromSearch", "commonQueryParamsForCreateTrip", "Ljava/util/HashMap;", "queryParamsForOldCreateTrip", "", "queryParamsForNewCreateTrip", "Builder", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FlightCreateTripParams {
    private final List<Integer> childTravelerAge;
    private final String fareFamilyCode;
    private final String fareFamilyCodeSecondLeg;
    private final BigDecimal fareFamilyTotalPrice;
    private final String featureOverride;
    private final boolean flexEnabled;
    private final Boolean infantSeatingInLap;
    private final Integer numberOfAdultTravelers;
    private final String oldPriceFromSearch;

    @NotNull
    private final String productKey;

    /* compiled from: FlightCreateTripParams.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0005J\u000e\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000eJ\u0014\u0010\u001b\u001a\u00020\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011J\u000e\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0007J\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0005R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/FlightCreateTripParams$Builder;", "", "<init>", "()V", "productKey", "", "isFlexEnabled", "", "featureOverride", "fareFamilyCode", "fareFamilyCodeSecondLeg", "fareFamilyTotalPrice", "Ljava/math/BigDecimal;", "numberOfAdultTravelers", "", "Ljava/lang/Integer;", "childTravelerAge", "", "infantSeatingInLap", "Ljava/lang/Boolean;", "oldPriceFromSearch", "build", "Lcom/expedia/bookings/data/flights/FlightCreateTripParams;", "setFeatureOverride", "newFeatureOverride", "setFlexEnabled", "setNumberOfAdultTravelers", "setChildTravelerAge", "setInfantSeatingInLap", "setOldPriceFromSearch", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {
        private List<Integer> childTravelerAge = C41063f.m123527n();
        private String fareFamilyCode;
        private String fareFamilyCodeSecondLeg;
        private BigDecimal fareFamilyTotalPrice;
        private String featureOverride;
        private Boolean infantSeatingInLap;
        private boolean isFlexEnabled;
        private Integer numberOfAdultTravelers;
        private String oldPriceFromSearch;
        private String productKey;

        @NotNull
        public final FlightCreateTripParams build() {
            String str = this.productKey;
            if (str != null) {
                return new FlightCreateTripParams(str, this.isFlexEnabled, this.featureOverride, this.fareFamilyCode, this.fareFamilyCodeSecondLeg, this.fareFamilyTotalPrice, this.numberOfAdultTravelers, this.childTravelerAge, this.infantSeatingInLap, this.oldPriceFromSearch);
            }
            throw new IllegalArgumentException();
        }

        @NotNull
        public final Builder fareFamilyCode(@NotNull String fareFamilyCode) {
            Intrinsics.checkNotNullParameter(fareFamilyCode, "fareFamilyCode");
            this.fareFamilyCode = fareFamilyCode;
            return this;
        }

        @NotNull
        public final Builder fareFamilyCodeSecondLeg(@NotNull String fareFamilyCode) {
            Intrinsics.checkNotNullParameter(fareFamilyCode, "fareFamilyCode");
            this.fareFamilyCodeSecondLeg = fareFamilyCode;
            return this;
        }

        @NotNull
        public final Builder fareFamilyTotalPrice(@NotNull BigDecimal fareFamilyTotalPrice) {
            Intrinsics.checkNotNullParameter(fareFamilyTotalPrice, "fareFamilyTotalPrice");
            this.fareFamilyTotalPrice = fareFamilyTotalPrice;
            return this;
        }

        @NotNull
        public final Builder productKey(String productKey) {
            this.productKey = productKey;
            return this;
        }

        @NotNull
        public final Builder setChildTravelerAge(@NotNull List<Integer> childTravelerAge) {
            Intrinsics.checkNotNullParameter(childTravelerAge, "childTravelerAge");
            this.childTravelerAge = childTravelerAge;
            return this;
        }

        @NotNull
        public final Builder setFeatureOverride(@NotNull String newFeatureOverride) {
            Intrinsics.checkNotNullParameter(newFeatureOverride, "newFeatureOverride");
            String str = this.featureOverride;
            if (str == null || StringsKt.m130339n0(str)) {
                this.featureOverride = newFeatureOverride;
                return this;
            }
            this.featureOverride += "," + newFeatureOverride;
            return this;
        }

        @NotNull
        public final Builder setFlexEnabled(boolean isFlexEnabled) {
            this.isFlexEnabled = isFlexEnabled;
            return this;
        }

        @NotNull
        public final Builder setInfantSeatingInLap(boolean infantSeatingInLap) {
            this.infantSeatingInLap = Boolean.valueOf(infantSeatingInLap);
            return this;
        }

        @NotNull
        public final Builder setNumberOfAdultTravelers(int numberOfAdultTravelers) {
            this.numberOfAdultTravelers = Integer.valueOf(numberOfAdultTravelers);
            return this;
        }

        @NotNull
        public final Builder setOldPriceFromSearch(@NotNull String oldPriceFromSearch) {
            Intrinsics.checkNotNullParameter(oldPriceFromSearch, "oldPriceFromSearch");
            this.oldPriceFromSearch = oldPriceFromSearch;
            return this;
        }
    }

    public FlightCreateTripParams(@NotNull String productKey, boolean z14, String str, String str2, String str3, BigDecimal bigDecimal, Integer num, List<Integer> list, Boolean bool, String str4) {
        Intrinsics.checkNotNullParameter(productKey, "productKey");
        this.productKey = productKey;
        this.flexEnabled = z14;
        this.featureOverride = str;
        this.fareFamilyCode = str2;
        this.fareFamilyCodeSecondLeg = str3;
        this.fareFamilyTotalPrice = bigDecimal;
        this.numberOfAdultTravelers = num;
        this.childTravelerAge = list;
        this.infantSeatingInLap = bool;
        this.oldPriceFromSearch = str4;
    }

    private final HashMap<String, Object> commonQueryParamsForCreateTrip() {
        HashMap<String, Object> map = new HashMap<>();
        map.put("productKey", this.productKey);
        return map;
    }

    public final List<Integer> getChildTravelerAge() {
        return this.childTravelerAge;
    }

    public final String getFareFamilyCode() {
        return this.fareFamilyCode;
    }

    public final String getFareFamilyCodeSecondLeg() {
        return this.fareFamilyCodeSecondLeg;
    }

    public final BigDecimal getFareFamilyTotalPrice() {
        return this.fareFamilyTotalPrice;
    }

    public final String getFeatureOverride() {
        return this.featureOverride;
    }

    public final boolean getFlexEnabled() {
        return this.flexEnabled;
    }

    public final Boolean getInfantSeatingInLap() {
        return this.infantSeatingInLap;
    }

    public final Integer getNumberOfAdultTravelers() {
        return this.numberOfAdultTravelers;
    }

    public final String getOldPriceFromSearch() {
        return this.oldPriceFromSearch;
    }

    @NotNull
    public final String getProductKey() {
        return this.productKey;
    }

    @NotNull
    public final Map<String, Object> queryParamsForNewCreateTrip() {
        HashMap<String, Object> mapCommonQueryParamsForCreateTrip = commonQueryParamsForCreateTrip();
        Integer num = this.numberOfAdultTravelers;
        Intrinsics.m123812g(num);
        mapCommonQueryParamsForCreateTrip.put("numberOfAdultTravelers", num);
        Boolean bool = this.infantSeatingInLap;
        Intrinsics.m123812g(bool);
        mapCommonQueryParamsForCreateTrip.put("infantSeatingInLap", bool);
        return mapCommonQueryParamsForCreateTrip;
    }

    @NotNull
    public final Map<String, Object> queryParamsForOldCreateTrip() {
        return commonQueryParamsForCreateTrip();
    }
}
