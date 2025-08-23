package s30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsChangeSaveItemState.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\t¨\u0006\u0018"}, m122960d2 = {"Ls30/o4;", "Lma/m0;", "", "toggleState", "", "saveItemId", "<init>", "(ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Z", "b", "()Z", "e", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.o4, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsChangeSaveItemState implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean toggleState;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String saveItemId;

    public TripsChangeSaveItemState(boolean z14, @NotNull String saveItemId) {
        Intrinsics.checkNotNullParameter(saveItemId, "saveItemId");
        this.toggleState = z14;
        this.saveItemId = saveItemId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getSaveItemId() {
        return this.saveItemId;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getToggleState() {
        return this.toggleState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsChangeSaveItemState)) {
            return false;
        }
        TripsChangeSaveItemState tripsChangeSaveItemState = (TripsChangeSaveItemState) other;
        return this.toggleState == tripsChangeSaveItemState.toggleState && Intrinsics.m123810e(this.saveItemId, tripsChangeSaveItemState.saveItemId);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.toggleState) * 31) + this.saveItemId.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsChangeSaveItemState(toggleState=" + this.toggleState + ", saveItemId=" + this.saveItemId + ")";
    }
}
