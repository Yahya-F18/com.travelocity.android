package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentApplePayMerchantValidationInput.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0004R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u000f\u0010\u0004¨\u0006\u0011"}, m122960d2 = {"Lmd0/um2;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "initiativeContext", "b", "validationUrl", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.um2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PaymentApplePayMerchantValidationInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String initiativeContext;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String validationUrl;

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getInitiativeContext() {
        return this.initiativeContext;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getValidationUrl() {
        return this.validationUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentApplePayMerchantValidationInput)) {
            return false;
        }
        PaymentApplePayMerchantValidationInput paymentApplePayMerchantValidationInput = (PaymentApplePayMerchantValidationInput) other;
        return Intrinsics.m123810e(this.initiativeContext, paymentApplePayMerchantValidationInput.initiativeContext) && Intrinsics.m123810e(this.validationUrl, paymentApplePayMerchantValidationInput.validationUrl);
    }

    public int hashCode() {
        return (this.initiativeContext.hashCode() * 31) + this.validationUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentApplePayMerchantValidationInput(initiativeContext=" + this.initiativeContext + ", validationUrl=" + this.validationUrl + ")";
    }
}
