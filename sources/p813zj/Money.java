package p813zj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: Money.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001bR \u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b!\u0010\u001d\u001a\u0004\b \u0010\u000b¨\u0006\""}, m122960d2 = {"Lzj/m3;", "Lma/m0;", "", "amount", "Lzj/m3$a;", "currencyInfo", "", "formatted", "<init>", "(DLzj/m3$a;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "D", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()D", "e", "Lzj/m3$a;", "b", "()Lzj/m3$a;", "getCurrencyInfo$annotations", "()V", PhoneLaunchActivity.TAG, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getFormatted$annotations", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.m3, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class Money implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final double amount;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final CurrencyInfo currencyInfo;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String formatted;

    /* compiled from: Money.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lzj/m3$a;", "", "", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "symbol", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zj.m3$a, reason: from toString */
    public static final /* data */ class CurrencyInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String code;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String symbol;

        public CurrencyInfo(@NotNull String code, @NotNull String symbol) {
            Intrinsics.checkNotNullParameter(code, "code");
            Intrinsics.checkNotNullParameter(symbol, "symbol");
            this.code = code;
            this.symbol = symbol;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSymbol() {
            return this.symbol;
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

        public int hashCode() {
            return (this.code.hashCode() * 31) + this.symbol.hashCode();
        }

        @NotNull
        public String toString() {
            return "CurrencyInfo(code=" + this.code + ", symbol=" + this.symbol + ")";
        }
    }

    public Money(double d14, CurrencyInfo currencyInfo, @NotNull String formatted) {
        Intrinsics.checkNotNullParameter(formatted, "formatted");
        this.amount = d14;
        this.currencyInfo = currencyInfo;
        this.formatted = formatted;
    }

    /* renamed from: a, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* renamed from: b, reason: from getter */
    public final CurrencyInfo getCurrencyInfo() {
        return this.currencyInfo;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getFormatted() {
        return this.formatted;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Money)) {
            return false;
        }
        Money money = (Money) other;
        return Double.compare(this.amount, money.amount) == 0 && Intrinsics.m123810e(this.currencyInfo, money.currencyInfo) && Intrinsics.m123810e(this.formatted, money.formatted);
    }

    public int hashCode() {
        int iHashCode = Double.hashCode(this.amount) * 31;
        CurrencyInfo currencyInfo = this.currencyInfo;
        return ((iHashCode + (currencyInfo == null ? 0 : currencyInfo.hashCode())) * 31) + this.formatted.hashCode();
    }

    @NotNull
    public String toString() {
        return "Money(amount=" + this.amount + ", currencyInfo=" + this.currencyInfo + ", formatted=" + this.formatted + ")";
    }
}
