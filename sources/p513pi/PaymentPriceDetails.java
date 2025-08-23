package p513pi;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentPriceDetails.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, m122960d2 = {"Lpi/w4;", "Lma/m0;", "", "amount", "", "currencyCode", "", "decimalPlaces", "<init>", "(DLjava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "D", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()D", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.w4, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PaymentPriceDetails implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final double amount;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String currencyCode;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int decimalPlaces;

    public PaymentPriceDetails(double d14, String str, int i14) {
        this.amount = d14;
        this.currencyCode = str;
        this.decimalPlaces = i14;
    }

    /* renamed from: a, reason: from getter */
    public final double getAmount() {
        return this.amount;
    }

    /* renamed from: b, reason: from getter */
    public final String getCurrencyCode() {
        return this.currencyCode;
    }

    /* renamed from: c, reason: from getter */
    public final int getDecimalPlaces() {
        return this.decimalPlaces;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentPriceDetails)) {
            return false;
        }
        PaymentPriceDetails paymentPriceDetails = (PaymentPriceDetails) other;
        return Double.compare(this.amount, paymentPriceDetails.amount) == 0 && Intrinsics.m123810e(this.currencyCode, paymentPriceDetails.currencyCode) && this.decimalPlaces == paymentPriceDetails.decimalPlaces;
    }

    public int hashCode() {
        int iHashCode = Double.hashCode(this.amount) * 31;
        String str = this.currencyCode;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.decimalPlaces);
    }

    @NotNull
    public String toString() {
        return "PaymentPriceDetails(amount=" + this.amount + ", currencyCode=" + this.currencyCode + ", decimalPlaces=" + this.decimalPlaces + ")";
    }
}
