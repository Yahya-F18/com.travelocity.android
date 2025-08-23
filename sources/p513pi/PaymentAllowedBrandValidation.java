package p513pi;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentAllowedBrandValidation.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\t¨\u0006\u0019"}, m122960d2 = {"Lpi/f0;", "Lma/m0;", "", "", "allowedValues", "errorMessage", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "b", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pi.f0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class PaymentAllowedBrandValidation implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> allowedValues;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String errorMessage;

    public PaymentAllowedBrandValidation(@NotNull List<String> allowedValues, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(allowedValues, "allowedValues");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.allowedValues = allowedValues;
        this.errorMessage = errorMessage;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m187744a() {
        return this.allowedValues;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentAllowedBrandValidation)) {
            return false;
        }
        PaymentAllowedBrandValidation paymentAllowedBrandValidation = (PaymentAllowedBrandValidation) other;
        return Intrinsics.m123810e(this.allowedValues, paymentAllowedBrandValidation.allowedValues) && Intrinsics.m123810e(this.errorMessage, paymentAllowedBrandValidation.errorMessage);
    }

    public int hashCode() {
        return (this.allowedValues.hashCode() * 31) + this.errorMessage.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentAllowedBrandValidation(allowedValues=" + this.allowedValues + ", errorMessage=" + this.errorMessage + ")";
    }
}
