package s30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsAddToWalletAction.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Ls30/r2;", "Lma/m0;", "", "pointOfSaleOrderReferenceNumber", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.r2, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsAddToWalletAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pointOfSaleOrderReferenceNumber;

    public TripsAddToWalletAction(@NotNull String pointOfSaleOrderReferenceNumber) {
        Intrinsics.checkNotNullParameter(pointOfSaleOrderReferenceNumber, "pointOfSaleOrderReferenceNumber");
        this.pointOfSaleOrderReferenceNumber = pointOfSaleOrderReferenceNumber;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getPointOfSaleOrderReferenceNumber() {
        return this.pointOfSaleOrderReferenceNumber;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TripsAddToWalletAction) && Intrinsics.m123810e(this.pointOfSaleOrderReferenceNumber, ((TripsAddToWalletAction) other).pointOfSaleOrderReferenceNumber);
    }

    public int hashCode() {
        return this.pointOfSaleOrderReferenceNumber.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsAddToWalletAction(pointOfSaleOrderReferenceNumber=" + this.pointOfSaleOrderReferenceNumber + ")";
    }
}
