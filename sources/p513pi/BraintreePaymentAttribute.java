package p513pi;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BraintreePaymentAttribute.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0016B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lpi/f;", "Lma/m0;", "", "clientToken", "deepLinkFallbackUrl", "returnUrl", "Lpi/f$a;", "paymentSubMethodAttribute", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lpi/f$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, "g", "Lpi/f$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lpi/f$a;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.f, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BraintreePaymentAttribute implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String clientToken;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String deepLinkFallbackUrl;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String returnUrl;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final PaymentSubMethodAttribute paymentSubMethodAttribute;

    /* compiled from: BraintreePaymentAttribute.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lpi/f$a;", "", "", "__typename", "Lpi/w;", "payPalPaymentSubMethodAttribute", "<init>", "(Ljava/lang/String;Lpi/w;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lpi/w;", "()Lpi/w;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pi.f$a, reason: from toString */
    public static final /* data */ class PaymentSubMethodAttribute {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PayPalPaymentSubMethodAttribute payPalPaymentSubMethodAttribute;

        public PaymentSubMethodAttribute(@NotNull String __typename, PayPalPaymentSubMethodAttribute payPalPaymentSubMethodAttribute) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.payPalPaymentSubMethodAttribute = payPalPaymentSubMethodAttribute;
        }

        /* renamed from: a, reason: from getter */
        public final PayPalPaymentSubMethodAttribute getPayPalPaymentSubMethodAttribute() {
            return this.payPalPaymentSubMethodAttribute;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentSubMethodAttribute)) {
                return false;
            }
            PaymentSubMethodAttribute paymentSubMethodAttribute = (PaymentSubMethodAttribute) other;
            return Intrinsics.m123810e(this.__typename, paymentSubMethodAttribute.__typename) && Intrinsics.m123810e(this.payPalPaymentSubMethodAttribute, paymentSubMethodAttribute.payPalPaymentSubMethodAttribute);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PayPalPaymentSubMethodAttribute payPalPaymentSubMethodAttribute = this.payPalPaymentSubMethodAttribute;
            return iHashCode + (payPalPaymentSubMethodAttribute == null ? 0 : payPalPaymentSubMethodAttribute.hashCode());
        }

        @NotNull
        public String toString() {
            return "PaymentSubMethodAttribute(__typename=" + this.__typename + ", payPalPaymentSubMethodAttribute=" + this.payPalPaymentSubMethodAttribute + ")";
        }
    }

    public BraintreePaymentAttribute(String str, String str2, String str3, @NotNull PaymentSubMethodAttribute paymentSubMethodAttribute) {
        Intrinsics.checkNotNullParameter(paymentSubMethodAttribute, "paymentSubMethodAttribute");
        this.clientToken = str;
        this.deepLinkFallbackUrl = str2;
        this.returnUrl = str3;
        this.paymentSubMethodAttribute = paymentSubMethodAttribute;
    }

    /* renamed from: a, reason: from getter */
    public final String getClientToken() {
        return this.clientToken;
    }

    /* renamed from: b, reason: from getter */
    public final String getDeepLinkFallbackUrl() {
        return this.deepLinkFallbackUrl;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PaymentSubMethodAttribute getPaymentSubMethodAttribute() {
        return this.paymentSubMethodAttribute;
    }

    /* renamed from: d, reason: from getter */
    public final String getReturnUrl() {
        return this.returnUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BraintreePaymentAttribute)) {
            return false;
        }
        BraintreePaymentAttribute braintreePaymentAttribute = (BraintreePaymentAttribute) other;
        return Intrinsics.m123810e(this.clientToken, braintreePaymentAttribute.clientToken) && Intrinsics.m123810e(this.deepLinkFallbackUrl, braintreePaymentAttribute.deepLinkFallbackUrl) && Intrinsics.m123810e(this.returnUrl, braintreePaymentAttribute.returnUrl) && Intrinsics.m123810e(this.paymentSubMethodAttribute, braintreePaymentAttribute.paymentSubMethodAttribute);
    }

    public int hashCode() {
        String str = this.clientToken;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.deepLinkFallbackUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.returnUrl;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.paymentSubMethodAttribute.hashCode();
    }

    @NotNull
    public String toString() {
        return "BraintreePaymentAttribute(clientToken=" + this.clientToken + ", deepLinkFallbackUrl=" + this.deepLinkFallbackUrl + ", returnUrl=" + this.returnUrl + ", paymentSubMethodAttribute=" + this.paymentSubMethodAttribute + ")";
    }
}
