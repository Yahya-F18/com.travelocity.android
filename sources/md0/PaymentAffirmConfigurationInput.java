package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentAffirmConfigurationInput.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\u0014R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lmd0/qm2;", "", "Lma/w0;", "", "checkoutId", "failureReason", "providerConfirmationStatus", "<init>", "(Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.qm2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PaymentAffirmConfigurationInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> checkoutId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> failureReason;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> providerConfirmationStatus;

    public PaymentAffirmConfigurationInput() {
        this(null, null, null, 7, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m156275a() {
        return this.checkoutId;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m156276b() {
        return this.failureReason;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m156277c() {
        return this.providerConfirmationStatus;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PaymentAffirmConfigurationInput)) {
            return false;
        }
        PaymentAffirmConfigurationInput paymentAffirmConfigurationInput = (PaymentAffirmConfigurationInput) other;
        return Intrinsics.m123810e(this.checkoutId, paymentAffirmConfigurationInput.checkoutId) && Intrinsics.m123810e(this.failureReason, paymentAffirmConfigurationInput.failureReason) && Intrinsics.m123810e(this.providerConfirmationStatus, paymentAffirmConfigurationInput.providerConfirmationStatus);
    }

    public int hashCode() {
        return (((this.checkoutId.hashCode() * 31) + this.failureReason.hashCode()) * 31) + this.providerConfirmationStatus.hashCode();
    }

    @NotNull
    public String toString() {
        return "PaymentAffirmConfigurationInput(checkoutId=" + this.checkoutId + ", failureReason=" + this.failureReason + ", providerConfirmationStatus=" + this.providerConfirmationStatus + ")";
    }

    public PaymentAffirmConfigurationInput(@NotNull AbstractC46506w0<String> checkoutId, @NotNull AbstractC46506w0<String> failureReason, @NotNull AbstractC46506w0<String> providerConfirmationStatus) {
        Intrinsics.checkNotNullParameter(checkoutId, "checkoutId");
        Intrinsics.checkNotNullParameter(failureReason, "failureReason");
        Intrinsics.checkNotNullParameter(providerConfirmationStatus, "providerConfirmationStatus");
        this.checkoutId = checkoutId;
        this.failureReason = failureReason;
        this.providerConfirmationStatus = providerConfirmationStatus;
    }

    public /* synthetic */ PaymentAffirmConfigurationInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03);
    }
}
