package e43;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceTableLineItem.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Le43/v;", "", "Le43/w;", "name", "enrichedValue", "<init>", "(Le43/w;Le43/w;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Le43/w;", "b", "()Le43/w;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e43.v, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class PriceTableLineItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final PriceTableLineItemEntry name;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final PriceTableLineItemEntry enrichedValue;

    public PriceTableLineItem(@NotNull PriceTableLineItemEntry name, PriceTableLineItemEntry priceTableLineItemEntry) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.enrichedValue = priceTableLineItemEntry;
    }

    /* renamed from: a, reason: from getter */
    public final PriceTableLineItemEntry getEnrichedValue() {
        return this.enrichedValue;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final PriceTableLineItemEntry getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceTableLineItem)) {
            return false;
        }
        PriceTableLineItem priceTableLineItem = (PriceTableLineItem) other;
        return Intrinsics.m123810e(this.name, priceTableLineItem.name) && Intrinsics.m123810e(this.enrichedValue, priceTableLineItem.enrichedValue);
    }

    public int hashCode() {
        int iHashCode = this.name.hashCode() * 31;
        PriceTableLineItemEntry priceTableLineItemEntry = this.enrichedValue;
        return iHashCode + (priceTableLineItemEntry == null ? 0 : priceTableLineItemEntry.hashCode());
    }

    @NotNull
    public String toString() {
        return "PriceTableLineItem(name=" + this.name + ", enrichedValue=" + this.enrichedValue + ")";
    }
}
