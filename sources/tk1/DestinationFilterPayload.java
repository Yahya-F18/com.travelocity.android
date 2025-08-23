package tk1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p237fc.AffiliatesTravelShopDestinationData;

/* compiled from: AffiliatesSignals.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ltk1/c;", "", "", "isFiltered", "Lfc/p1;", "selectedFilterData", "<init>", "(ZLfc/p1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "b", "()Z", "Lfc/p1;", "()Lfc/p1;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tk1.c, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DestinationFilterPayload {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isFiltered;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final AffiliatesTravelShopDestinationData selectedFilterData;

    /* JADX WARN: Multi-variable type inference failed */
    public DestinationFilterPayload() {
        this(false, null, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final AffiliatesTravelShopDestinationData getSelectedFilterData() {
        return this.selectedFilterData;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsFiltered() {
        return this.isFiltered;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DestinationFilterPayload)) {
            return false;
        }
        DestinationFilterPayload destinationFilterPayload = (DestinationFilterPayload) other;
        return this.isFiltered == destinationFilterPayload.isFiltered && Intrinsics.m123810e(this.selectedFilterData, destinationFilterPayload.selectedFilterData);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isFiltered) * 31;
        AffiliatesTravelShopDestinationData affiliatesTravelShopDestinationData = this.selectedFilterData;
        return iHashCode + (affiliatesTravelShopDestinationData == null ? 0 : affiliatesTravelShopDestinationData.hashCode());
    }

    @NotNull
    public String toString() {
        return "DestinationFilterPayload(isFiltered=" + this.isFiltered + ", selectedFilterData=" + this.selectedFilterData + ")";
    }

    public DestinationFilterPayload(boolean z14, AffiliatesTravelShopDestinationData affiliatesTravelShopDestinationData) {
        this.isFiltered = z14;
        this.selectedFilterData = affiliatesTravelShopDestinationData;
    }

    public /* synthetic */ DestinationFilterPayload(boolean z14, AffiliatesTravelShopDestinationData affiliatesTravelShopDestinationData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? null : affiliatesTravelShopDestinationData);
    }
}
