package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IncentiveContextInput.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lmd0/sn1;", "", "", "customerPlacementId", "Lma/w0;", "Lmd0/gk1;", "loginScenario", "<init>", "(Ljava/lang/String;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lma/w0;", "()Lma/w0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.sn1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class IncentiveContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String customerPlacementId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<gk1> loginScenario;

    /* JADX WARN: Multi-variable type inference failed */
    public IncentiveContextInput(@NotNull String customerPlacementId, @NotNull AbstractC46506w0<? extends gk1> loginScenario) {
        Intrinsics.checkNotNullParameter(customerPlacementId, "customerPlacementId");
        Intrinsics.checkNotNullParameter(loginScenario, "loginScenario");
        this.customerPlacementId = customerPlacementId;
        this.loginScenario = loginScenario;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCustomerPlacementId() {
        return this.customerPlacementId;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<gk1> m158093b() {
        return this.loginScenario;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IncentiveContextInput)) {
            return false;
        }
        IncentiveContextInput incentiveContextInput = (IncentiveContextInput) other;
        return Intrinsics.m123810e(this.customerPlacementId, incentiveContextInput.customerPlacementId) && Intrinsics.m123810e(this.loginScenario, incentiveContextInput.loginScenario);
    }

    public int hashCode() {
        return (this.customerPlacementId.hashCode() * 31) + this.loginScenario.hashCode();
    }

    @NotNull
    public String toString() {
        return "IncentiveContextInput(customerPlacementId=" + this.customerPlacementId + ", loginScenario=" + this.loginScenario + ")";
    }
}
