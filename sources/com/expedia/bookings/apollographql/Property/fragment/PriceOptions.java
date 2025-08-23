package com.expedia.bookings.apollographql.Property.fragment;

import com.expedia.bookings.apollographql.fragment.LodgingPlainDialog;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceOptions.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001:\u0003)*+B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J@\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u001f\u0012\u0004\b!\u0010\"\u001a\u0004\b \u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010%\u001a\u0004\b&\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010\u0013¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions;", "Lma/m0;", "Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$Disclaimer;", "disclaimer", "", "formattedDisplayPrice", "Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$StrikeOut;", "strikeOut", "Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$PriceDisclaimer;", "priceDisclaimer", "<init>", "(Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$Disclaimer;Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$StrikeOut;Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$PriceDisclaimer;)V", "component1", "()Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$Disclaimer;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$StrikeOut;", "component4", "()Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$PriceDisclaimer;", "copy", "(Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$Disclaimer;Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$StrikeOut;Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$PriceDisclaimer;)Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$Disclaimer;", "getDisclaimer", "getDisclaimer$annotations", "()V", "Ljava/lang/String;", "getFormattedDisplayPrice", "Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$StrikeOut;", "getStrikeOut", "Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$PriceDisclaimer;", "getPriceDisclaimer", "Disclaimer", "StrikeOut", "PriceDisclaimer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PriceOptions implements InterfaceC46486m0 {
    private final Disclaimer disclaimer;
    private final String formattedDisplayPrice;
    private final PriceDisclaimer priceDisclaimer;
    private final StrikeOut strikeOut;

    /* compiled from: PriceOptions.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$Disclaimer;", "", "value", "", "<init>", "(Ljava/lang/String;)V", "getValue", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Disclaimer {

        @NotNull
        private final String value;

        public Disclaimer(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            this.value = value;
        }

        public static /* synthetic */ Disclaimer copy$default(Disclaimer disclaimer, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = disclaimer.value;
            }
            return disclaimer.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final Disclaimer copy(@NotNull String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return new Disclaimer(value);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Disclaimer) && Intrinsics.m123810e(this.value, ((Disclaimer) other).value);
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "Disclaimer(value=" + this.value + ")";
        }
    }

    /* compiled from: PriceOptions.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$PriceDisclaimer;", "", "__typename", "", "lodgingPlainDialog", "Lcom/expedia/bookings/apollographql/fragment/LodgingPlainDialog;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/LodgingPlainDialog;)V", "get__typename", "()Ljava/lang/String;", "getLodgingPlainDialog", "()Lcom/expedia/bookings/apollographql/fragment/LodgingPlainDialog;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class PriceDisclaimer {

        @NotNull
        private final String __typename;

        @NotNull
        private final LodgingPlainDialog lodgingPlainDialog;

        public PriceDisclaimer(@NotNull String __typename, @NotNull LodgingPlainDialog lodgingPlainDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingPlainDialog, "lodgingPlainDialog");
            this.__typename = __typename;
            this.lodgingPlainDialog = lodgingPlainDialog;
        }

        public static /* synthetic */ PriceDisclaimer copy$default(PriceDisclaimer priceDisclaimer, String str, LodgingPlainDialog lodgingPlainDialog, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = priceDisclaimer.__typename;
            }
            if ((i14 & 2) != 0) {
                lodgingPlainDialog = priceDisclaimer.lodgingPlainDialog;
            }
            return priceDisclaimer.copy(str, lodgingPlainDialog);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final LodgingPlainDialog getLodgingPlainDialog() {
            return this.lodgingPlainDialog;
        }

        @NotNull
        public final PriceDisclaimer copy(@NotNull String __typename, @NotNull LodgingPlainDialog lodgingPlainDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingPlainDialog, "lodgingPlainDialog");
            return new PriceDisclaimer(__typename, lodgingPlainDialog);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceDisclaimer)) {
                return false;
            }
            PriceDisclaimer priceDisclaimer = (PriceDisclaimer) other;
            return Intrinsics.m123810e(this.__typename, priceDisclaimer.__typename) && Intrinsics.m123810e(this.lodgingPlainDialog, priceDisclaimer.lodgingPlainDialog);
        }

        @NotNull
        public final LodgingPlainDialog getLodgingPlainDialog() {
            return this.lodgingPlainDialog;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingPlainDialog.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceDisclaimer(__typename=" + this.__typename + ", lodgingPlainDialog=" + this.lodgingPlainDialog + ")";
        }
    }

    /* compiled from: PriceOptions.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PriceOptions$StrikeOut;", "", "__typename", "", "moneyObject", "Lcom/expedia/bookings/apollographql/Property/fragment/MoneyObject;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/Property/fragment/MoneyObject;)V", "get__typename", "()Ljava/lang/String;", "getMoneyObject", "()Lcom/expedia/bookings/apollographql/Property/fragment/MoneyObject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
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

    public PriceOptions(Disclaimer disclaimer, String str, StrikeOut strikeOut, PriceDisclaimer priceDisclaimer) {
        this.disclaimer = disclaimer;
        this.formattedDisplayPrice = str;
        this.strikeOut = strikeOut;
        this.priceDisclaimer = priceDisclaimer;
    }

    public static /* synthetic */ PriceOptions copy$default(PriceOptions priceOptions, Disclaimer disclaimer, String str, StrikeOut strikeOut, PriceDisclaimer priceDisclaimer, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            disclaimer = priceOptions.disclaimer;
        }
        if ((i14 & 2) != 0) {
            str = priceOptions.formattedDisplayPrice;
        }
        if ((i14 & 4) != 0) {
            strikeOut = priceOptions.strikeOut;
        }
        if ((i14 & 8) != 0) {
            priceDisclaimer = priceOptions.priceDisclaimer;
        }
        return priceOptions.copy(disclaimer, str, strikeOut, priceDisclaimer);
    }

    /* renamed from: component1, reason: from getter */
    public final Disclaimer getDisclaimer() {
        return this.disclaimer;
    }

    /* renamed from: component2, reason: from getter */
    public final String getFormattedDisplayPrice() {
        return this.formattedDisplayPrice;
    }

    /* renamed from: component3, reason: from getter */
    public final StrikeOut getStrikeOut() {
        return this.strikeOut;
    }

    /* renamed from: component4, reason: from getter */
    public final PriceDisclaimer getPriceDisclaimer() {
        return this.priceDisclaimer;
    }

    @NotNull
    public final PriceOptions copy(Disclaimer disclaimer, String formattedDisplayPrice, StrikeOut strikeOut, PriceDisclaimer priceDisclaimer) {
        return new PriceOptions(disclaimer, formattedDisplayPrice, strikeOut, priceDisclaimer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceOptions)) {
            return false;
        }
        PriceOptions priceOptions = (PriceOptions) other;
        return Intrinsics.m123810e(this.disclaimer, priceOptions.disclaimer) && Intrinsics.m123810e(this.formattedDisplayPrice, priceOptions.formattedDisplayPrice) && Intrinsics.m123810e(this.strikeOut, priceOptions.strikeOut) && Intrinsics.m123810e(this.priceDisclaimer, priceOptions.priceDisclaimer);
    }

    public final Disclaimer getDisclaimer() {
        return this.disclaimer;
    }

    public final String getFormattedDisplayPrice() {
        return this.formattedDisplayPrice;
    }

    public final PriceDisclaimer getPriceDisclaimer() {
        return this.priceDisclaimer;
    }

    public final StrikeOut getStrikeOut() {
        return this.strikeOut;
    }

    public int hashCode() {
        Disclaimer disclaimer = this.disclaimer;
        int iHashCode = (disclaimer == null ? 0 : disclaimer.hashCode()) * 31;
        String str = this.formattedDisplayPrice;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        StrikeOut strikeOut = this.strikeOut;
        int iHashCode3 = (iHashCode2 + (strikeOut == null ? 0 : strikeOut.hashCode())) * 31;
        PriceDisclaimer priceDisclaimer = this.priceDisclaimer;
        return iHashCode3 + (priceDisclaimer != null ? priceDisclaimer.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceOptions(disclaimer=" + this.disclaimer + ", formattedDisplayPrice=" + this.formattedDisplayPrice + ", strikeOut=" + this.strikeOut + ", priceDisclaimer=" + this.priceDisclaimer + ")";
    }

    @Deprecated
    public static /* synthetic */ void getDisclaimer$annotations() {
    }
}
