package pw2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import u90.RefreshItineraryItem;
import u90.RemoveItineraryItem;

/* compiled from: RefreshRemoveItineraryItemMutation.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lpw2/e;", "", "Lu90/j$c;", "refreshItineraryItemPrimer", "Lu90/o$c;", "removeItineraryItemPrimer", "<init>", "(Lu90/j$c;Lu90/o$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lu90/j$c;", "()Lu90/j$c;", "b", "Lu90/o$c;", "()Lu90/o$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pw2.e, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class RefreshRemoveItineraryItemInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final RefreshItineraryItem.Primer refreshItineraryItemPrimer;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final RemoveItineraryItem.Primer removeItineraryItemPrimer;

    /* JADX WARN: Multi-variable type inference failed */
    public RefreshRemoveItineraryItemInput() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: a, reason: from getter */
    public final RefreshItineraryItem.Primer getRefreshItineraryItemPrimer() {
        return this.refreshItineraryItemPrimer;
    }

    /* renamed from: b, reason: from getter */
    public final RemoveItineraryItem.Primer getRemoveItineraryItemPrimer() {
        return this.removeItineraryItemPrimer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RefreshRemoveItineraryItemInput)) {
            return false;
        }
        RefreshRemoveItineraryItemInput refreshRemoveItineraryItemInput = (RefreshRemoveItineraryItemInput) other;
        return Intrinsics.m123810e(this.refreshItineraryItemPrimer, refreshRemoveItineraryItemInput.refreshItineraryItemPrimer) && Intrinsics.m123810e(this.removeItineraryItemPrimer, refreshRemoveItineraryItemInput.removeItineraryItemPrimer);
    }

    public int hashCode() {
        RefreshItineraryItem.Primer primer = this.refreshItineraryItemPrimer;
        int iHashCode = (primer == null ? 0 : primer.hashCode()) * 31;
        RemoveItineraryItem.Primer primer2 = this.removeItineraryItemPrimer;
        return iHashCode + (primer2 != null ? primer2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RefreshRemoveItineraryItemInput(refreshItineraryItemPrimer=" + this.refreshItineraryItemPrimer + ", removeItineraryItemPrimer=" + this.removeItineraryItemPrimer + ")";
    }

    public RefreshRemoveItineraryItemInput(RefreshItineraryItem.Primer primer, RemoveItineraryItem.Primer primer2) {
        this.refreshItineraryItemPrimer = primer;
        this.removeItineraryItemPrimer = primer2;
    }

    public /* synthetic */ RefreshRemoveItineraryItemInput(RefreshItineraryItem.Primer primer, RemoveItineraryItem.Primer primer2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : primer, (i14 & 2) != 0 ? null : primer2);
    }
}
