package e43;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceTableLineItemEntry.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Le43/w;", "", "Le43/k0;", "primary", "", "", "secondaries", "<init>", "(Le43/k0;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Le43/k0;", "()Le43/k0;", "b", "Ljava/util/List;", "()Ljava/util/List;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e43.w, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class PriceTableLineItemEntry {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final PriceTablePrimaryMessages primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CharSequence> secondaries;

    /* JADX WARN: Multi-variable type inference failed */
    public PriceTableLineItemEntry(@NotNull PriceTablePrimaryMessages primary, @NotNull List<? extends CharSequence> secondaries) {
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(secondaries, "secondaries");
        this.primary = primary;
        this.secondaries = secondaries;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final PriceTablePrimaryMessages getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: b */
    public final List<CharSequence> m70490b() {
        return this.secondaries;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceTableLineItemEntry)) {
            return false;
        }
        PriceTableLineItemEntry priceTableLineItemEntry = (PriceTableLineItemEntry) other;
        return Intrinsics.m123810e(this.primary, priceTableLineItemEntry.primary) && Intrinsics.m123810e(this.secondaries, priceTableLineItemEntry.secondaries);
    }

    public int hashCode() {
        return (this.primary.hashCode() * 31) + this.secondaries.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceTableLineItemEntry(primary=" + this.primary + ", secondaries=" + this.secondaries + ")";
    }
}
