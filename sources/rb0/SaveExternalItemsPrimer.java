package rb0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SaveExternalItemsPrimer.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001b\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Lrb0/t2;", "Lma/m0;", "", "tripId", "", "itemIdsToAdd", "itemIdsToRemove", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rb0.t2, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SaveExternalItemsPrimer implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> itemIdsToAdd;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> itemIdsToRemove;

    public SaveExternalItemsPrimer(@NotNull String tripId, @NotNull List<String> itemIdsToAdd, @NotNull List<String> itemIdsToRemove) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(itemIdsToAdd, "itemIdsToAdd");
        Intrinsics.checkNotNullParameter(itemIdsToRemove, "itemIdsToRemove");
        this.tripId = tripId;
        this.itemIdsToAdd = itemIdsToAdd;
        this.itemIdsToRemove = itemIdsToRemove;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m199077a() {
        return this.itemIdsToAdd;
    }

    @NotNull
    /* renamed from: b */
    public final List<String> m199078b() {
        return this.itemIdsToRemove;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SaveExternalItemsPrimer)) {
            return false;
        }
        SaveExternalItemsPrimer saveExternalItemsPrimer = (SaveExternalItemsPrimer) other;
        return Intrinsics.m123810e(this.tripId, saveExternalItemsPrimer.tripId) && Intrinsics.m123810e(this.itemIdsToAdd, saveExternalItemsPrimer.itemIdsToAdd) && Intrinsics.m123810e(this.itemIdsToRemove, saveExternalItemsPrimer.itemIdsToRemove);
    }

    public int hashCode() {
        return (((this.tripId.hashCode() * 31) + this.itemIdsToAdd.hashCode()) * 31) + this.itemIdsToRemove.hashCode();
    }

    @NotNull
    public String toString() {
        return "SaveExternalItemsPrimer(tripId=" + this.tripId + ", itemIdsToAdd=" + this.itemIdsToAdd + ", itemIdsToRemove=" + this.itemIdsToRemove + ")";
    }
}
