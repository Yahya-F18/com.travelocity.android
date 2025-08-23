package yd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentUpdateFOPRequestInput.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR(\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010\u001eR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b!\u0010\u001e¨\u0006\""}, m122960d2 = {"Lyd0/r0;", "", "Lyd0/i0;", "checkoutIdentifier", "", "Lyd0/p;", "fopItems", "Lma/w0;", "", "paymentSessionId", "sessionId", "<init>", "(Lyd0/i0;Ljava/util/List;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyd0/i0;", "()Lyd0/i0;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "getPaymentSessionId$annotations", "()V", "d", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: yd0.r0, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PaymentUpdateFOPRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final PaymentCheckoutIdentifierInput checkoutIdentifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FOPItemInput> fopItems;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> paymentSessionId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> sessionId;

    public PaymentUpdateFOPRequestInput(@NotNull PaymentCheckoutIdentifierInput checkoutIdentifier, @NotNull List<FOPItemInput> fopItems, @NotNull AbstractC46506w0<String> paymentSessionId, @NotNull AbstractC46506w0<String> sessionId) {
        Intrinsics.checkNotNullParameter(checkoutIdentifier, "checkoutIdentifier");
        Intrinsics.checkNotNullParameter(fopItems, "fopItems");
        Intrinsics.checkNotNullParameter(paymentSessionId, "paymentSessionId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.checkoutIdentifier = checkoutIdentifier;
        this.fopItems = fopItems;
        this.paymentSessionId = paymentSessionId;
        this.sessionId = sessionId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final PaymentCheckoutIdentifierInput getCheckoutIdentifier() {
        return this.checkoutIdentifier;
    }

    @NotNull
    /* renamed from: b */
    public final List<FOPItemInput> m268036b() {
        return this.fopItems;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m268037c() {
        return this.paymentSessionId;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m268038d() {
        return this.sessionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentUpdateFOPRequestInput)) {
            return false;
        }
        PaymentUpdateFOPRequestInput paymentUpdateFOPRequestInput = (PaymentUpdateFOPRequestInput) other;
        return Intrinsics.m123810e(this.checkoutIdentifier, paymentUpdateFOPRequestInput.checkoutIdentifier) && Intrinsics.m123810e(this.fopItems, paymentUpdateFOPRequestInput.fopItems) && Intrinsics.m123810e(this.paymentSessionId, paymentUpdateFOPRequestInput.paymentSessionId) && Intrinsics.m123810e(this.sessionId, paymentUpdateFOPRequestInput.sessionId);
    }

    public int hashCode() {
        return (((((this.checkoutIdentifier.hashCode() * 31) + this.fopItems.hashCode()) * 31) + this.paymentSessionId.hashCode()) * 31) + this.sessionId.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentUpdateFOPRequestInput(checkoutIdentifier=" + this.checkoutIdentifier + ", fopItems=" + this.fopItems + ", paymentSessionId=" + this.paymentSessionId + ", sessionId=" + this.sessionId + ")";
    }

    public /* synthetic */ PaymentUpdateFOPRequestInput(PaymentCheckoutIdentifierInput paymentCheckoutIdentifierInput, List list, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(paymentCheckoutIdentifierInput, list, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
