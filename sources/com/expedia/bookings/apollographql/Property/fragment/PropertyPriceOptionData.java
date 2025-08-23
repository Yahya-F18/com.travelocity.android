package com.expedia.bookings.apollographql.Property.fragment;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyPriceOptionData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0002'(B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J<\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0013¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData;", "Lma/m0;", "", "__typename", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData$DisplayPrice;", "displayPrice", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData$StrikeOut;", "strikeOut", "Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions;", "priceOptions", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData$DisplayPrice;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData$StrikeOut;Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData$DisplayPrice;", "component3", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData$StrikeOut;", "component4", "()Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData$DisplayPrice;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData$StrikeOut;Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "get__typename", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData$DisplayPrice;", "getDisplayPrice", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData$StrikeOut;", "getStrikeOut", "Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions;", "getPriceOptions", "DisplayPrice", "StrikeOut", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PropertyPriceOptionData implements InterfaceC46486m0 {

    @NotNull
    private final String __typename;
    private final DisplayPrice displayPrice;

    @NotNull
    private final PriceOptions priceOptions;
    private final StrikeOut strikeOut;

    /* compiled from: PropertyPriceOptionData.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData$DisplayPrice;", "", "__typename", "", "moneyObject", "Lcom/expedia/bookings/apollographql/Property/fragment/MoneyObject;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/MoneyObject;)V", "get__typename", "()Ljava/lang/String;", "getMoneyObject", "()Lcom/expedia/bookings/apollographql/Property/fragment/MoneyObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DisplayPrice {

        @NotNull
        private final String __typename;

        @NotNull
        private final MoneyObject moneyObject;

        public DisplayPrice(@NotNull String __typename, @NotNull MoneyObject moneyObject) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(moneyObject, "moneyObject");
            this.__typename = __typename;
            this.moneyObject = moneyObject;
        }

        public static /* synthetic */ DisplayPrice copy$default(DisplayPrice displayPrice, String str, MoneyObject moneyObject, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = displayPrice.__typename;
            }
            if ((i14 & 2) != 0) {
                moneyObject = displayPrice.moneyObject;
            }
            return displayPrice.copy(str, moneyObject);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final MoneyObject getMoneyObject() {
            return this.moneyObject;
        }

        @NotNull
        public final DisplayPrice copy(@NotNull String __typename, @NotNull MoneyObject moneyObject) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(moneyObject, "moneyObject");
            return new DisplayPrice(__typename, moneyObject);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DisplayPrice)) {
                return false;
            }
            DisplayPrice displayPrice = (DisplayPrice) other;
            return Intrinsics.m123810e(this.__typename, displayPrice.__typename) && Intrinsics.m123810e(this.moneyObject, displayPrice.moneyObject);
        }

        @NotNull
        public final MoneyObject getMoneyObject() {
            return this.moneyObject;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.moneyObject.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayPrice(__typename=" + this.__typename + ", moneyObject=" + this.moneyObject + ")";
        }
    }

    /* compiled from: PropertyPriceOptionData.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyPriceOptionData$StrikeOut;", "", "__typename", "", "moneyObject", "Lcom/expedia/bookings/apollographql/Property/fragment/MoneyObject;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/MoneyObject;)V", "get__typename", "()Ljava/lang/String;", "getMoneyObject", "()Lcom/expedia/bookings/apollographql/Property/fragment/MoneyObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class StrikeOut {

        @NotNull
        private final String __typename;

        @NotNull
        private final MoneyObject moneyObject;

        public StrikeOut(@NotNull String __typename, @NotNull MoneyObject moneyObject) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(moneyObject, "moneyObject");
            this.__typename = __typename;
            this.moneyObject = moneyObject;
        }

        public static /* synthetic */ StrikeOut copy$default(StrikeOut strikeOut, String str, MoneyObject moneyObject, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = strikeOut.__typename;
            }
            if ((i14 & 2) != 0) {
                moneyObject = strikeOut.moneyObject;
            }
            return strikeOut.copy(str, moneyObject);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final MoneyObject getMoneyObject() {
            return this.moneyObject;
        }

        @NotNull
        public final StrikeOut copy(@NotNull String __typename, @NotNull MoneyObject moneyObject) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(moneyObject, "moneyObject");
            return new StrikeOut(__typename, moneyObject);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StrikeOut)) {
                return false;
            }
            StrikeOut strikeOut = (StrikeOut) other;
            return Intrinsics.m123810e(this.__typename, strikeOut.__typename) && Intrinsics.m123810e(this.moneyObject, strikeOut.moneyObject);
        }

        @NotNull
        public final MoneyObject getMoneyObject() {
            return this.moneyObject;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.moneyObject.hashCode();
        }

        @NotNull
        public String toString() {
            return "StrikeOut(__typename=" + this.__typename + ", moneyObject=" + this.moneyObject + ")";
        }
    }

    public PropertyPriceOptionData(@NotNull String __typename, DisplayPrice displayPrice, StrikeOut strikeOut, @NotNull PriceOptions priceOptions) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(priceOptions, "priceOptions");
        this.__typename = __typename;
        this.displayPrice = displayPrice;
        this.strikeOut = strikeOut;
        this.priceOptions = priceOptions;
    }

    public static /* synthetic */ PropertyPriceOptionData copy$default(PropertyPriceOptionData propertyPriceOptionData, String str, DisplayPrice displayPrice, StrikeOut strikeOut, PriceOptions priceOptions, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = propertyPriceOptionData.__typename;
        }
        if ((i14 & 2) != 0) {
            displayPrice = propertyPriceOptionData.displayPrice;
        }
        if ((i14 & 4) != 0) {
            strikeOut = propertyPriceOptionData.strikeOut;
        }
        if ((i14 & 8) != 0) {
            priceOptions = propertyPriceOptionData.priceOptions;
        }
        return propertyPriceOptionData.copy(str, displayPrice, strikeOut, priceOptions);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    /* renamed from: component2, reason: from getter */
    public final DisplayPrice getDisplayPrice() {
        return this.displayPrice;
    }

    /* renamed from: component3, reason: from getter */
    public final StrikeOut getStrikeOut() {
        return this.strikeOut;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final PriceOptions getPriceOptions() {
        return this.priceOptions;
    }

    @NotNull
    public final PropertyPriceOptionData copy(@NotNull String __typename, DisplayPrice displayPrice, StrikeOut strikeOut, @NotNull PriceOptions priceOptions) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(priceOptions, "priceOptions");
        return new PropertyPriceOptionData(__typename, displayPrice, strikeOut, priceOptions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyPriceOptionData)) {
            return false;
        }
        PropertyPriceOptionData propertyPriceOptionData = (PropertyPriceOptionData) other;
        return Intrinsics.m123810e(this.__typename, propertyPriceOptionData.__typename) && Intrinsics.m123810e(this.displayPrice, propertyPriceOptionData.displayPrice) && Intrinsics.m123810e(this.strikeOut, propertyPriceOptionData.strikeOut) && Intrinsics.m123810e(this.priceOptions, propertyPriceOptionData.priceOptions);
    }

    public final DisplayPrice getDisplayPrice() {
        return this.displayPrice;
    }

    @NotNull
    public final PriceOptions getPriceOptions() {
        return this.priceOptions;
    }

    public final StrikeOut getStrikeOut() {
        return this.strikeOut;
    }

    @NotNull
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        DisplayPrice displayPrice = this.displayPrice;
        int iHashCode2 = (iHashCode + (displayPrice == null ? 0 : displayPrice.hashCode())) * 31;
        StrikeOut strikeOut = this.strikeOut;
        return ((iHashCode2 + (strikeOut != null ? strikeOut.hashCode() : 0)) * 31) + this.priceOptions.hashCode();
    }

    @NotNull
    public String toString() {
        return "PropertyPriceOptionData(__typename=" + this.__typename + ", displayPrice=" + this.displayPrice + ", strikeOut=" + this.strikeOut + ", priceOptions=" + this.priceOptions + ")";
    }
}
