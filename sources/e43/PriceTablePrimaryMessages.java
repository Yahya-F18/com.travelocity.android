package e43;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceTablePrimaryMessages.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Le43/k0;", "", "Le43/i0;", "priceTableLineText", "Le43/u;", "priceLineBadge", "<init>", "(Le43/i0;Le43/u;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Le43/i0;", "b", "()Le43/i0;", "Le43/u;", "()Le43/u;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e43.k0, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class PriceTablePrimaryMessages {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final PriceTableLineText priceTableLineText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final PriceTableLineBadge priceLineBadge;

    public PriceTablePrimaryMessages(PriceTableLineText c23961i0, PriceTableLineBadge c23984u) {
        this.priceTableLineText = c23961i0;
        this.priceLineBadge = c23984u;
    }

    /* renamed from: a, reason: from getter */
    public final PriceTableLineBadge getPriceLineBadge() {
        return this.priceLineBadge;
    }

    /* renamed from: b, reason: from getter */
    public final PriceTableLineText getPriceTableLineText() {
        return this.priceTableLineText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceTablePrimaryMessages)) {
            return false;
        }
        PriceTablePrimaryMessages priceTablePrimaryMessages = (PriceTablePrimaryMessages) other;
        return Intrinsics.m123810e(this.priceTableLineText, priceTablePrimaryMessages.priceTableLineText) && Intrinsics.m123810e(this.priceLineBadge, priceTablePrimaryMessages.priceLineBadge);
    }

    public int hashCode() {
        PriceTableLineText c23961i0 = this.priceTableLineText;
        int iHashCode = (c23961i0 == null ? 0 : c23961i0.hashCode()) * 31;
        PriceTableLineBadge c23984u = this.priceLineBadge;
        return iHashCode + (c23984u != null ? c23984u.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceTablePrimaryMessages(priceTableLineText=" + this.priceTableLineText + ", priceLineBadge=" + this.priceLineBadge + ")";
    }
}
