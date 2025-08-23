package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripItemsToCompareInput.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR%\u0010\u0006\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lmd0/kr3;", "", "", "tripId", "Lma/w0;", "", "tripItemIds", "<init>", "(Ljava/lang/String;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lma/w0;", "()Lma/w0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.kr3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TripItemsToCompareInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> tripItemIds;

    /* JADX WARN: Multi-variable type inference failed */
    public TripItemsToCompareInput(@NotNull String tripId, @NotNull AbstractC46506w0<? extends List<String>> tripItemIds) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(tripItemIds, "tripItemIds");
        this.tripId = tripId;
        this.tripItemIds = tripItemIds;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<String>> m152870b() {
        return this.tripItemIds;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripItemsToCompareInput)) {
            return false;
        }
        TripItemsToCompareInput tripItemsToCompareInput = (TripItemsToCompareInput) other;
        return Intrinsics.m123810e(this.tripId, tripItemsToCompareInput.tripId) && Intrinsics.m123810e(this.tripItemIds, tripItemsToCompareInput.tripItemIds);
    }

    public int hashCode() {
        return (this.tripId.hashCode() * 31) + this.tripItemIds.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripItemsToCompareInput(tripId=" + this.tripId + ", tripItemIds=" + this.tripItemIds + ")";
    }
}
