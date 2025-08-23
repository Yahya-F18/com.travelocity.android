package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSaveItemInput.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lmd0/n04;", "", "Lma/w0;", "", "anchorPrice", "Lmd0/qz3;", "productSearchCriteria", "<init>", "(Lma/w0;Lmd0/qz3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "getAnchorPrice", "()Lma/w0;", "b", "Lmd0/qz3;", "getProductSearchCriteria", "()Lmd0/qz3;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.n04, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TripsSaveItemInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> anchorPrice;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsProductSearchCriteriaInput productSearchCriteria;

    public TripsSaveItemInput(@NotNull AbstractC46506w0<String> anchorPrice, @NotNull TripsProductSearchCriteriaInput productSearchCriteria) {
        Intrinsics.checkNotNullParameter(anchorPrice, "anchorPrice");
        Intrinsics.checkNotNullParameter(productSearchCriteria, "productSearchCriteria");
        this.anchorPrice = anchorPrice;
        this.productSearchCriteria = productSearchCriteria;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsSaveItemInput)) {
            return false;
        }
        TripsSaveItemInput tripsSaveItemInput = (TripsSaveItemInput) other;
        return Intrinsics.m123810e(this.anchorPrice, tripsSaveItemInput.anchorPrice) && Intrinsics.m123810e(this.productSearchCriteria, tripsSaveItemInput.productSearchCriteria);
    }

    public int hashCode() {
        return (this.anchorPrice.hashCode() * 31) + this.productSearchCriteria.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsSaveItemInput(anchorPrice=" + this.anchorPrice + ", productSearchCriteria=" + this.productSearchCriteria + ")";
    }
}
