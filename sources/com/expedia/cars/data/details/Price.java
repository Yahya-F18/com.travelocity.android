package com.expedia.cars.data.details;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/cars/data/details/Price;", "", "amount", "", "formatted", "", "currencyInfo", "Lcom/expedia/cars/data/details/CurrencyInfo;", "<init>", "(DLjava/lang/String;Lcom/expedia/cars/data/details/CurrencyInfo;)V", "getAmount", "()D", "getFormatted", "()Ljava/lang/String;", "getCurrencyInfo", "()Lcom/expedia/cars/data/details/CurrencyInfo;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class Price {
    public static final int $stable = 0;
    private final double amount;
    private final CurrencyInfo currencyInfo;

    @NotNull
    private final String formatted;

    public Price(double d14, @NotNull String formatted, CurrencyInfo currencyInfo) {
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        this.amount = d14;
        this.formatted = formatted;
        this.currencyInfo = currencyInfo;
    }

    public static /* synthetic */ Price copy$default(Price price, double d14, String str, CurrencyInfo currencyInfo, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            d14 = price.amount;
        }
        if ((i14 & 2) != 0) {
            str = price.formatted;
        }
        if ((i14 & 4) != 0) {
            currencyInfo = price.currencyInfo;
        }
        return price.copy(d14, str, currencyInfo);
    }

    /* renamed from: component1, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getFormatted() {
        return this.formatted;
    }

    /* renamed from: component3, reason: from getter */
    public final CurrencyInfo getCurrencyInfo() {
        return this.currencyInfo;
    }

    @NotNull
    public final Price copy(double amount, @NotNull String formatted, CurrencyInfo currencyInfo) {
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        return new Price(amount, formatted, currencyInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Price)) {
            return false;
        }
        Price price = (Price) other;
        return Double.compare(this.amount, price.amount) == 0 && Intrinsics.m123810e(this.formatted, price.formatted) && Intrinsics.m123810e(this.currencyInfo, price.currencyInfo);
    }

    public final double getAmount() {
        return this.amount;
    }

    public final CurrencyInfo getCurrencyInfo() {
        return this.currencyInfo;
    }

    @NotNull
    public final String getFormatted() {
        return this.formatted;
    }

    public int hashCode() {
        int iHashCode = ((Double.hashCode(this.amount) * 31) + this.formatted.hashCode()) * 31;
        CurrencyInfo currencyInfo = this.currencyInfo;
        return iHashCode + (currencyInfo == null ? 0 : currencyInfo.hashCode());
    }

    @NotNull
    public String toString() {
        return "Price(amount=" + this.amount + ", formatted=" + this.formatted + ", currencyInfo=" + this.currencyInfo + ")";
    }
}
