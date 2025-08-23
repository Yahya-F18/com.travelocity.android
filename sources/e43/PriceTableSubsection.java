package e43;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceTableSubsection.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Le43/w0;", "", "Le43/v;", "header", "", "items", "<init>", "(Le43/v;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Le43/v;", "()Le43/v;", "b", "Ljava/util/List;", "()Ljava/util/List;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e43.w0, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class PriceTableSubsection {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final PriceTableLineItem header;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PriceTableLineItem> items;

    public PriceTableSubsection(PriceTableLineItem priceTableLineItem, @NotNull List<PriceTableLineItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.header = priceTableLineItem;
        this.items = items;
    }

    /* renamed from: a, reason: from getter */
    public final PriceTableLineItem getHeader() {
        return this.header;
    }

    @NotNull
    /* renamed from: b */
    public final List<PriceTableLineItem> m70492b() {
        return this.items;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceTableSubsection)) {
            return false;
        }
        PriceTableSubsection priceTableSubsection = (PriceTableSubsection) other;
        return Intrinsics.m123810e(this.header, priceTableSubsection.header) && Intrinsics.m123810e(this.items, priceTableSubsection.items);
    }

    public int hashCode() {
        PriceTableLineItem priceTableLineItem = this.header;
        return ((priceTableLineItem == null ? 0 : priceTableLineItem.hashCode()) * 31) + this.items.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceTableSubsection(header=" + this.header + ", items=" + this.items + ")";
    }
}
