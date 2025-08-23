package p513pi;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PayPalPaymentSubMethodAttribute.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0016\u001a\u0004\b\u0018\u0010\r¨\u0006!"}, m122960d2 = {"Lpi/w;", "Lma/m0;", "", "amount", "currency", "", "enablePayPalAppSwitch", CancelUrlParams.intent, "userAction", "paymentSubMethodUrn", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "g", "h", "i", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.w, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PayPalPaymentSubMethodAttribute implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String amount;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String currency;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean enablePayPalAppSwitch;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String intent;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String userAction;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String paymentSubMethodUrn;

    public PayPalPaymentSubMethodAttribute(String str, String str2, boolean z14, String str3, String str4, @NotNull String paymentSubMethodUrn) {
        Intrinsics.checkNotNullParameter(paymentSubMethodUrn, "paymentSubMethodUrn");
        this.amount = str;
        this.currency = str2;
        this.enablePayPalAppSwitch = z14;
        this.intent = str3;
        this.userAction = str4;
        this.paymentSubMethodUrn = paymentSubMethodUrn;
    }

    /* renamed from: a, reason: from getter */
    public final String getAmount() {
        return this.amount;
    }

    /* renamed from: b, reason: from getter */
    public final String getCurrency() {
        return this.currency;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getEnablePayPalAppSwitch() {
        return this.enablePayPalAppSwitch;
    }

    /* renamed from: d, reason: from getter */
    public final String getIntent() {
        return this.intent;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPaymentSubMethodUrn() {
        return this.paymentSubMethodUrn;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PayPalPaymentSubMethodAttribute)) {
            return false;
        }
        PayPalPaymentSubMethodAttribute payPalPaymentSubMethodAttribute = (PayPalPaymentSubMethodAttribute) other;
        return Intrinsics.m123810e(this.amount, payPalPaymentSubMethodAttribute.amount) && Intrinsics.m123810e(this.currency, payPalPaymentSubMethodAttribute.currency) && this.enablePayPalAppSwitch == payPalPaymentSubMethodAttribute.enablePayPalAppSwitch && Intrinsics.m123810e(this.intent, payPalPaymentSubMethodAttribute.intent) && Intrinsics.m123810e(this.userAction, payPalPaymentSubMethodAttribute.userAction) && Intrinsics.m123810e(this.paymentSubMethodUrn, payPalPaymentSubMethodAttribute.paymentSubMethodUrn);
    }

    /* renamed from: f, reason: from getter */
    public final String getUserAction() {
        return this.userAction;
    }

    public int hashCode() {
        String str = this.amount;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.currency;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.enablePayPalAppSwitch)) * 31;
        String str3 = this.intent;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.userAction;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.paymentSubMethodUrn.hashCode();
    }

    @NotNull
    public String toString() {
        return "PayPalPaymentSubMethodAttribute(amount=" + this.amount + ", currency=" + this.currency + ", enablePayPalAppSwitch=" + this.enablePayPalAppSwitch + ", intent=" + this.intent + ", userAction=" + this.userAction + ", paymentSubMethodUrn=" + this.paymentSubMethodUrn + ")";
    }
}
