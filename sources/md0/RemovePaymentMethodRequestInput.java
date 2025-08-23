package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RemovePaymentMethodRequestInput.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lmd0/d53;", "", "Lmd0/lp2;", "paymentMethod", "", "sessionId", "sessionToken", "<init>", "(Lmd0/lp2;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/lp2;", "()Lmd0/lp2;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.d53, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class RemovePaymentMethodRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final PaymentMethodInput paymentMethod;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionToken;

    public RemovePaymentMethodRequestInput(@NotNull PaymentMethodInput paymentMethod, @NotNull String sessionId, @NotNull String sessionToken) {
        Intrinsics.checkNotNullParameter(paymentMethod, "paymentMethod");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        this.paymentMethod = paymentMethod;
        this.sessionId = sessionId;
        this.sessionToken = sessionToken;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final PaymentMethodInput getPaymentMethod() {
        return this.paymentMethod;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemovePaymentMethodRequestInput)) {
            return false;
        }
        RemovePaymentMethodRequestInput removePaymentMethodRequestInput = (RemovePaymentMethodRequestInput) other;
        return Intrinsics.m123810e(this.paymentMethod, removePaymentMethodRequestInput.paymentMethod) && Intrinsics.m123810e(this.sessionId, removePaymentMethodRequestInput.sessionId) && Intrinsics.m123810e(this.sessionToken, removePaymentMethodRequestInput.sessionToken);
    }

    public int hashCode() {
        return (((this.paymentMethod.hashCode() * 31) + this.sessionId.hashCode()) * 31) + this.sessionToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "RemovePaymentMethodRequestInput(paymentMethod=" + this.paymentMethod + ", sessionId=" + this.sessionId + ", sessionToken=" + this.sessionToken + ")";
    }
}
