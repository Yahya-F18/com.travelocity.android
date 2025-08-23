package com.expedia.bookings.apollographql.Property.fragment;

import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: MoneyObject.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0001$B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ0\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u001d\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001e\u0010\rR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010!\u0012\u0004\b#\u0010 \u001a\u0004\b\"\u0010\u000f¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/MoneyObject;", "Lma/m0;", "", "amount", "Lcom/expedia/bookings/apollographql/Property/fragment/MoneyObject$CurrencyInfo;", "currencyInfo", "", "formatted", "<init>", "(DLcom/expedia/bookings/apollographql/Property/fragment/MoneyObject$CurrencyInfo;Ljava/lang/String;)V", "component1", "()D", "component2", "()Lcom/expedia/bookings/apollographql/Property/fragment/MoneyObject$CurrencyInfo;", "component3", "()Ljava/lang/String;", "copy", "(DLcom/expedia/bookings/apollographql/Property/fragment/MoneyObject$CurrencyInfo;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/Property/fragment/MoneyObject;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "D", "getAmount", "Lcom/expedia/bookings/apollographql/Property/fragment/MoneyObject$CurrencyInfo;", "getCurrencyInfo", "getCurrencyInfo$annotations", "()V", "Ljava/lang/String;", "getFormatted", "getFormatted$annotations", "CurrencyInfo", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MoneyObject implements InterfaceC46486m0 {
    private final double amount;
    private final CurrencyInfo currencyInfo;

    @NotNull
    private final String formatted;

    /* compiled from: MoneyObject.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/MoneyObject$CurrencyInfo;", "", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "", "symbol", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getSymbol", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class CurrencyInfo {

        @NotNull
        private final String code;

        @NotNull
        private final String symbol;

        public CurrencyInfo(@NotNull String code, @NotNull String symbol) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(symbol, "symbol");
            this.code = code;
            this.symbol = symbol;
        }

        public static /* synthetic */ CurrencyInfo copy$default(CurrencyInfo currencyInfo, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = currencyInfo.code;
            }
            if ((i14 & 2) != 0) {
                str2 = currencyInfo.symbol;
            }
            return currencyInfo.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getSymbol() {
            return this.symbol;
        }

        @NotNull
        public final CurrencyInfo copy(@NotNull String code, @NotNull String symbol) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(symbol, "symbol");
            return new CurrencyInfo(code, symbol);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CurrencyInfo)) {
                return false;
            }
            CurrencyInfo currencyInfo = (CurrencyInfo) other;
            return Intrinsics.m123810e(this.code, currencyInfo.code) && Intrinsics.m123810e(this.symbol, currencyInfo.symbol);
        }

        @NotNull
        public final String getCode() {
            return this.code;
        }

        @NotNull
        public final String getSymbol() {
            return this.symbol;
        }

        public int hashCode() {
            return (this.code.hashCode() * 31) + this.symbol.hashCode();
        }

        @NotNull
        public String toString() {
            return "CurrencyInfo(code=" + this.code + ", symbol=" + this.symbol + ")";
        }
    }

    public MoneyObject(double d14, CurrencyInfo currencyInfo, @NotNull String formatted) {
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        this.amount = d14;
        this.currencyInfo = currencyInfo;
        this.formatted = formatted;
    }

    public static /* synthetic */ MoneyObject copy$default(MoneyObject moneyObject, double d14, CurrencyInfo currencyInfo, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            d14 = moneyObject.amount;
        }
        if ((i14 & 2) != 0) {
            currencyInfo = moneyObject.currencyInfo;
        }
        if ((i14 & 4) != 0) {
            str = moneyObject.formatted;
        }
        return moneyObject.copy(d14, currencyInfo, str);
    }

    /* renamed from: component1, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* renamed from: component2, reason: from getter */
    public final CurrencyInfo getCurrencyInfo() {
        return this.currencyInfo;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getFormatted() {
        return this.formatted;
    }

    @NotNull
    public final MoneyObject copy(double amount, CurrencyInfo currencyInfo, @NotNull String formatted) {
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        return new MoneyObject(amount, currencyInfo, formatted);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MoneyObject)) {
            return false;
        }
        MoneyObject moneyObject = (MoneyObject) other;
        return Double.compare(this.amount, moneyObject.amount) == 0 && Intrinsics.m123810e(this.currencyInfo, moneyObject.currencyInfo) && Intrinsics.m123810e(this.formatted, moneyObject.formatted);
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
        int iHashCode = Double.hashCode(this.amount) * 31;
        CurrencyInfo currencyInfo = this.currencyInfo;
        return ((iHashCode + (currencyInfo == null ? 0 : currencyInfo.hashCode())) * 31) + this.formatted.hashCode();
    }

    @NotNull
    public String toString() {
        return "MoneyObject(amount=" + this.amount + ", currencyInfo=" + this.currencyInfo + ", formatted=" + this.formatted + ")";
    }

    @Deprecated
    public static /* synthetic */ void getCurrencyInfo$annotations() {
    }

    @Deprecated
    public static /* synthetic */ void getFormatted$annotations() {
    }
}
