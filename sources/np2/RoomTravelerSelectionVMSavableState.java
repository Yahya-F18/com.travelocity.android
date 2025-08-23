package np2;

import androidx.compose.foundation.lazy.LazyListState;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mp2.RoomState;
import org.jetbrains.annotations.NotNull;

/* compiled from: RoomTravelerSelectionVMSavableState.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lnp2/f;", "", "", "Lmp2/b;", ShareLogConstants.ROOMS, "", "attemptToClose", "Landroidx/compose/foundation/lazy/LazyListState;", "listState", "<init>", "(Ljava/util/List;ZLandroidx/compose/foundation/lazy/LazyListState;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "b", "Z", "()Z", "Landroidx/compose/foundation/lazy/LazyListState;", "()Landroidx/compose/foundation/lazy/LazyListState;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: np2.f, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class RoomTravelerSelectionVMSavableState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<RoomState> rooms;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean attemptToClose;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final LazyListState listState;

    public RoomTravelerSelectionVMSavableState(@NotNull List<RoomState> rooms, boolean z14, @NotNull LazyListState listState) {
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        Intrinsics.checkNotNullParameter(listState, "listState");
        this.rooms = rooms;
        this.attemptToClose = z14;
        this.listState = listState;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getAttemptToClose() {
        return this.attemptToClose;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final LazyListState getListState() {
        return this.listState;
    }

    @NotNull
    /* renamed from: c */
    public final List<RoomState> m174197c() {
        return this.rooms;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoomTravelerSelectionVMSavableState)) {
            return false;
        }
        RoomTravelerSelectionVMSavableState roomTravelerSelectionVMSavableState = (RoomTravelerSelectionVMSavableState) other;
        return Intrinsics.m123810e(this.rooms, roomTravelerSelectionVMSavableState.rooms) && this.attemptToClose == roomTravelerSelectionVMSavableState.attemptToClose && Intrinsics.m123810e(this.listState, roomTravelerSelectionVMSavableState.listState);
    }

    public int hashCode() {
        return (((this.rooms.hashCode() * 31) + Boolean.hashCode(this.attemptToClose)) * 31) + this.listState.hashCode();
    }

    @NotNull
    public String toString() {
        return "RoomTravelerSelectionVMSavableState(rooms=" + this.rooms + ", attemptToClose=" + this.attemptToClose + ", listState=" + this.listState + ")";
    }
}
