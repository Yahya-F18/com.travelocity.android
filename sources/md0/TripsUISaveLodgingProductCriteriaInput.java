package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUISaveLodgingProductCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\f8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0004R\u001f\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000f\u001a\u0004\b\u0015\u0010\u0010¨\u0006\u0017"}, m122960d2 = {"Lmd0/kk4;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lma/w0;", "Lmd0/lc0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "dateRange", "b", "Ljava/lang/String;", "itemId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "regionId", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.kk4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TripsUISaveLodgingProductCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DateRangeInput> dateRange;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itemId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> regionId;

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<DateRangeInput> m152758a() {
        return this.dateRange;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m152760c() {
        return this.regionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUISaveLodgingProductCriteriaInput)) {
            return false;
        }
        TripsUISaveLodgingProductCriteriaInput tripsUISaveLodgingProductCriteriaInput = (TripsUISaveLodgingProductCriteriaInput) other;
        return Intrinsics.m123810e(this.dateRange, tripsUISaveLodgingProductCriteriaInput.dateRange) && Intrinsics.m123810e(this.itemId, tripsUISaveLodgingProductCriteriaInput.itemId) && Intrinsics.m123810e(this.regionId, tripsUISaveLodgingProductCriteriaInput.regionId);
    }

    public int hashCode() {
        return (((this.dateRange.hashCode() * 31) + this.itemId.hashCode()) * 31) + this.regionId.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsUISaveLodgingProductCriteriaInput(dateRange=" + this.dateRange + ", itemId=" + this.itemId + ", regionId=" + this.regionId + ")";
    }
}
