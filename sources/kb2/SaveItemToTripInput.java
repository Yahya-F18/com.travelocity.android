package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.GraphQLPairInput;
import md0.TripsPlanInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: SaveItemToTripInput.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R#\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lkb2/a0;", "", "Lmd0/gz3;", "itemInput", "Lma/w0;", "", "Lmd0/df1;", "newTripInputs", "", "tripId", "<init>", "(Lmd0/gz3;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/gz3;", "()Lmd0/gz3;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.a0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SaveItemToTripInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsPlanInput itemInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<GraphQLPairInput>> newTripInputs;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripId;

    /* JADX WARN: Multi-variable type inference failed */
    public SaveItemToTripInput(@NotNull TripsPlanInput itemInput, @NotNull AbstractC46506w0<? extends List<GraphQLPairInput>> newTripInputs, @NotNull AbstractC46506w0<String> tripId) {
        Intrinsics.checkNotNullParameter(itemInput, "itemInput");
        Intrinsics.checkNotNullParameter(newTripInputs, "newTripInputs");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.itemInput = itemInput;
        this.newTripInputs = newTripInputs;
        this.tripId = tripId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final TripsPlanInput getItemInput() {
        return this.itemInput;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<GraphQLPairInput>> m116584b() {
        return this.newTripInputs;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m116585c() {
        return this.tripId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SaveItemToTripInput)) {
            return false;
        }
        SaveItemToTripInput saveItemToTripInput = (SaveItemToTripInput) other;
        return Intrinsics.m123810e(this.itemInput, saveItemToTripInput.itemInput) && Intrinsics.m123810e(this.newTripInputs, saveItemToTripInput.newTripInputs) && Intrinsics.m123810e(this.tripId, saveItemToTripInput.tripId);
    }

    public int hashCode() {
        return (((this.itemInput.hashCode() * 31) + this.newTripInputs.hashCode()) * 31) + this.tripId.hashCode();
    }

    @NotNull
    public String toString() {
        return "SaveItemToTripInput(itemInput=" + this.itemInput + ", newTripInputs=" + this.newTripInputs + ", tripId=" + this.tripId + ")";
    }
}
