package jm1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutSignal.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ljm1/q1;", "", "Lkotlin/Function0;", "", "updatePaymentMethodAction", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm1.q1, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PaymentConflictSignalPayload {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> updatePaymentMethodAction;

    public PaymentConflictSignalPayload(@NotNull Function0<Unit> updatePaymentMethodAction) {
        Intrinsics.checkNotNullParameter(updatePaymentMethodAction, "updatePaymentMethodAction");
        this.updatePaymentMethodAction = updatePaymentMethodAction;
    }

    @NotNull
    /* renamed from: a */
    public final Function0<Unit> m111447a() {
        return this.updatePaymentMethodAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PaymentConflictSignalPayload) && Intrinsics.m123810e(this.updatePaymentMethodAction, ((PaymentConflictSignalPayload) other).updatePaymentMethodAction);
    }

    public int hashCode() {
        return this.updatePaymentMethodAction.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentConflictSignalPayload(updatePaymentMethodAction=" + this.updatePaymentMethodAction + ")";
    }
}
