package yd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpdatePaymentMethodMutationRequestInput.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lyd0/v0;", "", "Lma/w0;", "", "Lyd0/j0;", "bookingParameters", "Lyd0/i0;", "checkoutIdentifier", "Lyd0/p;", "fopItems", "<init>", "(Lma/w0;Lyd0/i0;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Lyd0/i0;", "()Lyd0/i0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yd0.v0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UpdatePaymentMethodMutationRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<PaymentConfigurationItemInput>> bookingParameters;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final PaymentCheckoutIdentifierInput checkoutIdentifier;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FOPItemInput> fopItems;

    /* JADX WARN: Multi-variable type inference failed */
    public UpdatePaymentMethodMutationRequestInput(@NotNull AbstractC46506w0<? extends List<PaymentConfigurationItemInput>> bookingParameters, @NotNull PaymentCheckoutIdentifierInput checkoutIdentifier, @NotNull List<FOPItemInput> fopItems) {
        Intrinsics.checkNotNullParameter(bookingParameters, "bookingParameters");
        Intrinsics.checkNotNullParameter(checkoutIdentifier, "checkoutIdentifier");
        Intrinsics.checkNotNullParameter(fopItems, "fopItems");
        this.bookingParameters = bookingParameters;
        this.checkoutIdentifier = checkoutIdentifier;
        this.fopItems = fopItems;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<PaymentConfigurationItemInput>> m268052a() {
        return this.bookingParameters;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PaymentCheckoutIdentifierInput getCheckoutIdentifier() {
        return this.checkoutIdentifier;
    }

    @NotNull
    /* renamed from: c */
    public final List<FOPItemInput> m268054c() {
        return this.fopItems;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdatePaymentMethodMutationRequestInput)) {
            return false;
        }
        UpdatePaymentMethodMutationRequestInput updatePaymentMethodMutationRequestInput = (UpdatePaymentMethodMutationRequestInput) other;
        return Intrinsics.m123810e(this.bookingParameters, updatePaymentMethodMutationRequestInput.bookingParameters) && Intrinsics.m123810e(this.checkoutIdentifier, updatePaymentMethodMutationRequestInput.checkoutIdentifier) && Intrinsics.m123810e(this.fopItems, updatePaymentMethodMutationRequestInput.fopItems);
    }

    public int hashCode() {
        return (((this.bookingParameters.hashCode() * 31) + this.checkoutIdentifier.hashCode()) * 31) + this.fopItems.hashCode();
    }

    @NotNull
    public String toString() {
        return "UpdatePaymentMethodMutationRequestInput(bookingParameters=" + this.bookingParameters + ", checkoutIdentifier=" + this.checkoutIdentifier + ", fopItems=" + this.fopItems + ")";
    }

    public /* synthetic */ UpdatePaymentMethodMutationRequestInput(AbstractC46506w0 abstractC46506w0, PaymentCheckoutIdentifierInput paymentCheckoutIdentifierInput, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, paymentCheckoutIdentifierInput, list);
    }
}
