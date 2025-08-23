package e43;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceTableRow.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Le43/x0;", "Le43/l0;", "Le43/x;", "Le43/w;", "name", "enrichedValue", "<init>", "(Le43/w;Le43/w;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Le43/w;", "getName", "()Le43/w;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e43.x0, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class PriceTableSubsectionHeaderRow extends AbstractC23967l0 implements InterfaceC23990x {

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final PriceTableLineItemEntry name;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final PriceTableLineItemEntry enrichedValue;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PriceTableSubsectionHeaderRow(@NotNull PriceTableLineItemEntry name, PriceTableLineItemEntry priceTableLineItemEntry) {
        super(EnumC23973o0.f84207g, null);
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.enrichedValue = priceTableLineItemEntry;
    }

    @Override // e43.InterfaceC23990x
    /* renamed from: a, reason: from getter */
    public PriceTableLineItemEntry getEnrichedValue() {
        return this.enrichedValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceTableSubsectionHeaderRow)) {
            return false;
        }
        PriceTableSubsectionHeaderRow priceTableSubsectionHeaderRow = (PriceTableSubsectionHeaderRow) other;
        return Intrinsics.m123810e(this.name, priceTableSubsectionHeaderRow.name) && Intrinsics.m123810e(this.enrichedValue, priceTableSubsectionHeaderRow.enrichedValue);
    }

    @Override // e43.InterfaceC23990x
    @NotNull
    public PriceTableLineItemEntry getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        PriceTableLineItemEntry priceTableLineItemEntry = this.enrichedValue;
        return iHashCode + (priceTableLineItemEntry == null ? 0 : priceTableLineItemEntry.hashCode());
    }

    @NotNull
    public String toString() {
        return "PriceTableSubsectionHeaderRow(name=" + this.name + ", enrichedValue=" + this.enrichedValue + ")";
    }
}
