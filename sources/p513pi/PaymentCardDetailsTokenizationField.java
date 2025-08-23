package p513pi;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentCardDetailsTokenizationField.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0015\u0010\b¨\u0006\u0016"}, m122960d2 = {"Lpi/h1;", "Lma/m0;", "", "accessTokenForCardTokenization", "cardTokenizationServiceURI", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.h1, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PaymentCardDetailsTokenizationField implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessTokenForCardTokenization;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String cardTokenizationServiceURI;

    public PaymentCardDetailsTokenizationField(@NotNull String accessTokenForCardTokenization, @NotNull String cardTokenizationServiceURI) {
        Intrinsics.checkNotNullParameter(accessTokenForCardTokenization, "accessTokenForCardTokenization");
        Intrinsics.checkNotNullParameter(cardTokenizationServiceURI, "cardTokenizationServiceURI");
        this.accessTokenForCardTokenization = accessTokenForCardTokenization;
        this.cardTokenizationServiceURI = cardTokenizationServiceURI;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessTokenForCardTokenization() {
        return this.accessTokenForCardTokenization;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getCardTokenizationServiceURI() {
        return this.cardTokenizationServiceURI;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentCardDetailsTokenizationField)) {
            return false;
        }
        PaymentCardDetailsTokenizationField paymentCardDetailsTokenizationField = (PaymentCardDetailsTokenizationField) other;
        return Intrinsics.m123810e(this.accessTokenForCardTokenization, paymentCardDetailsTokenizationField.accessTokenForCardTokenization) && Intrinsics.m123810e(this.cardTokenizationServiceURI, paymentCardDetailsTokenizationField.cardTokenizationServiceURI);
    }

    public int hashCode() {
        return (this.accessTokenForCardTokenization.hashCode() * 31) + this.cardTokenizationServiceURI.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentCardDetailsTokenizationField(accessTokenForCardTokenization=" + this.accessTokenForCardTokenization + ", cardTokenizationServiceURI=" + this.cardTokenizationServiceURI + ")";
    }
}
