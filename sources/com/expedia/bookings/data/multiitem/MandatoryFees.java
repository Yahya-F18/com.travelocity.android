package com.expedia.bookings.data.multiitem;

import com.expedia.bookings.platformfeatures.Money;
import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MandatoryFees.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0002!\"B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/data/multiitem/MandatoryFees;", "", "totalMandatoryFeesSupplyCurrency", "Lcom/expedia/bookings/platformfeatures/Money;", "totalMandatoryFeesPOSCurrency", "dailyResortFeePOSCurrency", "displayType", "Lcom/expedia/bookings/data/multiitem/MandatoryFees$DisplayType;", "displayCurrency", "Lcom/expedia/bookings/data/multiitem/MandatoryFees$DisplayCurrency;", "<init>", "(Lcom/expedia/bookings/platformfeatures/Money;Lcom/expedia/bookings/platformfeatures/Money;Lcom/expedia/bookings/platformfeatures/Money;Lcom/expedia/bookings/data/multiitem/MandatoryFees$DisplayType;Lcom/expedia/bookings/data/multiitem/MandatoryFees$DisplayCurrency;)V", "getTotalMandatoryFeesSupplyCurrency", "()Lcom/expedia/bookings/platformfeatures/Money;", "getTotalMandatoryFeesPOSCurrency", "getDailyResortFeePOSCurrency", "getDisplayType", "()Lcom/expedia/bookings/data/multiitem/MandatoryFees$DisplayType;", "getDisplayCurrency", "()Lcom/expedia/bookings/data/multiitem/MandatoryFees$DisplayCurrency;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "", "DisplayType", "DisplayCurrency", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MandatoryFees {

    @NotNull
    private final Money dailyResortFeePOSCurrency;

    @NotNull
    private final DisplayCurrency displayCurrency;

    @NotNull
    private final DisplayType displayType;

    @NotNull
    private final Money totalMandatoryFeesPOSCurrency;

    @NotNull
    private final Money totalMandatoryFeesSupplyCurrency;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MandatoryFees.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/data/multiitem/MandatoryFees$DisplayCurrency;", "", "<init>", "(Ljava/lang/String;I)V", "POINT_OF_SUPPLY", "POINT_OF_SALE", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DisplayCurrency {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DisplayCurrency[] $VALUES;
        public static final DisplayCurrency POINT_OF_SUPPLY = new DisplayCurrency("POINT_OF_SUPPLY", 0);
        public static final DisplayCurrency POINT_OF_SALE = new DisplayCurrency("POINT_OF_SALE", 1);

        private static final /* synthetic */ DisplayCurrency[] $values() {
            return new DisplayCurrency[]{POINT_OF_SUPPLY, POINT_OF_SALE};
        }

        static {
            DisplayCurrency[] displayCurrencyArr$values = $values();
            $VALUES = displayCurrencyArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(displayCurrencyArr$values);
        }

        private DisplayCurrency(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<DisplayCurrency> getEntries() {
            return $ENTRIES;
        }

        public static DisplayCurrency valueOf(String str) {
            return (DisplayCurrency) Enum.valueOf(DisplayCurrency.class, str);
        }

        public static DisplayCurrency[] values() {
            return (DisplayCurrency[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MandatoryFees.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/data/multiitem/MandatoryFees$DisplayType;", "", "<init>", "(Ljava/lang/String;I)V", "TOTAL", "DAILY", ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DisplayType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ DisplayType[] $VALUES;
        public static final DisplayType TOTAL = new DisplayType("TOTAL", 0);
        public static final DisplayType DAILY = new DisplayType("DAILY", 1);
        public static final DisplayType NONE = new DisplayType(ReviewsScreenConstantsKt.DEFAULT_HOTEL_GALLERY_CODE, 2);

        private static final /* synthetic */ DisplayType[] $values() {
            return new DisplayType[]{TOTAL, DAILY, NONE};
        }

        static {
            DisplayType[] displayTypeArr$values = $values();
            $VALUES = displayTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(displayTypeArr$values);
        }

        private DisplayType(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<DisplayType> getEntries() {
            return $ENTRIES;
        }

        public static DisplayType valueOf(String str) {
            return (DisplayType) Enum.valueOf(DisplayType.class, str);
        }

        public static DisplayType[] values() {
            return (DisplayType[]) $VALUES.clone();
        }
    }

    public MandatoryFees(@NotNull Money totalMandatoryFeesSupplyCurrency, @NotNull Money totalMandatoryFeesPOSCurrency, @NotNull Money dailyResortFeePOSCurrency, @NotNull DisplayType displayType, @NotNull DisplayCurrency displayCurrency) {
        Intrinsics.checkNotNullParameter(totalMandatoryFeesSupplyCurrency, "totalMandatoryFeesSupplyCurrency");
        Intrinsics.checkNotNullParameter(totalMandatoryFeesPOSCurrency, "totalMandatoryFeesPOSCurrency");
        Intrinsics.checkNotNullParameter(dailyResortFeePOSCurrency, "dailyResortFeePOSCurrency");
        Intrinsics.checkNotNullParameter(displayType, "displayType");
        Intrinsics.checkNotNullParameter(displayCurrency, "displayCurrency");
        this.totalMandatoryFeesSupplyCurrency = totalMandatoryFeesSupplyCurrency;
        this.totalMandatoryFeesPOSCurrency = totalMandatoryFeesPOSCurrency;
        this.dailyResortFeePOSCurrency = dailyResortFeePOSCurrency;
        this.displayType = displayType;
        this.displayCurrency = displayCurrency;
    }

    public static /* synthetic */ MandatoryFees copy$default(MandatoryFees mandatoryFees, Money money, Money money2, Money money3, DisplayType displayType, DisplayCurrency displayCurrency, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            money = mandatoryFees.totalMandatoryFeesSupplyCurrency;
        }
        if ((i14 & 2) != 0) {
            money2 = mandatoryFees.totalMandatoryFeesPOSCurrency;
        }
        if ((i14 & 4) != 0) {
            money3 = mandatoryFees.dailyResortFeePOSCurrency;
        }
        if ((i14 & 8) != 0) {
            displayType = mandatoryFees.displayType;
        }
        if ((i14 & 16) != 0) {
            displayCurrency = mandatoryFees.displayCurrency;
        }
        DisplayCurrency displayCurrency2 = displayCurrency;
        Money money4 = money3;
        return mandatoryFees.copy(money, money2, money4, displayType, displayCurrency2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Money getTotalMandatoryFeesSupplyCurrency() {
        return this.totalMandatoryFeesSupplyCurrency;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Money getTotalMandatoryFeesPOSCurrency() {
        return this.totalMandatoryFeesPOSCurrency;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Money getDailyResortFeePOSCurrency() {
        return this.dailyResortFeePOSCurrency;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final DisplayType getDisplayType() {
        return this.displayType;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final DisplayCurrency getDisplayCurrency() {
        return this.displayCurrency;
    }

    @NotNull
    public final MandatoryFees copy(@NotNull Money totalMandatoryFeesSupplyCurrency, @NotNull Money totalMandatoryFeesPOSCurrency, @NotNull Money dailyResortFeePOSCurrency, @NotNull DisplayType displayType, @NotNull DisplayCurrency displayCurrency) {
        Intrinsics.checkNotNullParameter(totalMandatoryFeesSupplyCurrency, "totalMandatoryFeesSupplyCurrency");
        Intrinsics.checkNotNullParameter(totalMandatoryFeesPOSCurrency, "totalMandatoryFeesPOSCurrency");
        Intrinsics.checkNotNullParameter(dailyResortFeePOSCurrency, "dailyResortFeePOSCurrency");
        Intrinsics.checkNotNullParameter(displayType, "displayType");
        Intrinsics.checkNotNullParameter(displayCurrency, "displayCurrency");
        return new MandatoryFees(totalMandatoryFeesSupplyCurrency, totalMandatoryFeesPOSCurrency, dailyResortFeePOSCurrency, displayType, displayCurrency);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MandatoryFees)) {
            return false;
        }
        MandatoryFees mandatoryFees = (MandatoryFees) other;
        return Intrinsics.m123810e(this.totalMandatoryFeesSupplyCurrency, mandatoryFees.totalMandatoryFeesSupplyCurrency) && Intrinsics.m123810e(this.totalMandatoryFeesPOSCurrency, mandatoryFees.totalMandatoryFeesPOSCurrency) && Intrinsics.m123810e(this.dailyResortFeePOSCurrency, mandatoryFees.dailyResortFeePOSCurrency) && this.displayType == mandatoryFees.displayType && this.displayCurrency == mandatoryFees.displayCurrency;
    }

    @NotNull
    public final Money getDailyResortFeePOSCurrency() {
        return this.dailyResortFeePOSCurrency;
    }

    @NotNull
    public final DisplayCurrency getDisplayCurrency() {
        return this.displayCurrency;
    }

    @NotNull
    public final DisplayType getDisplayType() {
        return this.displayType;
    }

    @NotNull
    public final Money getTotalMandatoryFeesPOSCurrency() {
        return this.totalMandatoryFeesPOSCurrency;
    }

    @NotNull
    public final Money getTotalMandatoryFeesSupplyCurrency() {
        return this.totalMandatoryFeesSupplyCurrency;
    }

    public int hashCode() {
        return (((((((this.totalMandatoryFeesSupplyCurrency.hashCode() * 31) + this.totalMandatoryFeesPOSCurrency.hashCode()) * 31) + this.dailyResortFeePOSCurrency.hashCode()) * 31) + this.displayType.hashCode()) * 31) + this.displayCurrency.hashCode();
    }

    @NotNull
    public String toString() {
        return "MandatoryFees(totalMandatoryFeesSupplyCurrency=" + this.totalMandatoryFeesSupplyCurrency + ", totalMandatoryFeesPOSCurrency=" + this.totalMandatoryFeesPOSCurrency + ", dailyResortFeePOSCurrency=" + this.dailyResortFeePOSCurrency + ", displayType=" + this.displayType + ", displayCurrency=" + this.displayCurrency + ")";
    }
}
