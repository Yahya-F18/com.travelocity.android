package f42;

import as.FlightsSeatCellFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w22.EnumC78746l0;

/* compiled from: FlightsSeatMapDataExtension.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ0\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lf42/v0;", "", "Las/g3;", "selectedSeatInfo", "Lw22/l0;", "actionState", "", "confirmed", "<init>", "(Las/g3;Lw22/l0;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Las/g3;Lw22/l0;Z)Lf42/v0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Las/g3;", "e", "()Las/g3;", "b", "Lw22/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lw22/l0;", "Z", "d", "()Z", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f42.v0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SelectedSeatState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final FlightsSeatCellFragment selectedSeatInfo;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC78746l0 actionState;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean confirmed;

    public SelectedSeatState() {
        this(null, null, false, 7, null);
    }

    /* renamed from: b */
    public static /* synthetic */ SelectedSeatState m78384b(SelectedSeatState selectedSeatState, FlightsSeatCellFragment c5213g3, EnumC78746l0 enumC78746l0, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            c5213g3 = selectedSeatState.selectedSeatInfo;
        }
        if ((i14 & 2) != 0) {
            enumC78746l0 = selectedSeatState.actionState;
        }
        if ((i14 & 4) != 0) {
            z14 = selectedSeatState.confirmed;
        }
        return selectedSeatState.m78385a(c5213g3, enumC78746l0, z14);
    }

    @NotNull
    /* renamed from: a */
    public final SelectedSeatState m78385a(FlightsSeatCellFragment selectedSeatInfo, @NotNull EnumC78746l0 actionState, boolean confirmed) {
        Intrinsics.checkNotNullParameter(actionState, "actionState");
        return new SelectedSeatState(selectedSeatInfo, actionState, confirmed);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC78746l0 getActionState() {
        return this.actionState;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getConfirmed() {
        return this.confirmed;
    }

    /* renamed from: e, reason: from getter */
    public final FlightsSeatCellFragment getSelectedSeatInfo() {
        return this.selectedSeatInfo;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedSeatState)) {
            return false;
        }
        SelectedSeatState selectedSeatState = (SelectedSeatState) other;
        return Intrinsics.m123810e(this.selectedSeatInfo, selectedSeatState.selectedSeatInfo) && this.actionState == selectedSeatState.actionState && this.confirmed == selectedSeatState.confirmed;
    }

    public int hashCode() {
        FlightsSeatCellFragment c5213g3 = this.selectedSeatInfo;
        return ((((c5213g3 == null ? 0 : c5213g3.hashCode()) * 31) + this.actionState.hashCode()) * 31) + Boolean.hashCode(this.confirmed);
    }

    @NotNull
    public String toString() {
        return "SelectedSeatState(selectedSeatInfo=" + this.selectedSeatInfo + ", actionState=" + this.actionState + ", confirmed=" + this.confirmed + ")";
    }

    public SelectedSeatState(FlightsSeatCellFragment c5213g3, @NotNull EnumC78746l0 actionState, boolean z14) {
        Intrinsics.checkNotNullParameter(actionState, "actionState");
        this.selectedSeatInfo = c5213g3;
        this.actionState = actionState;
        this.confirmed = z14;
    }

    public /* synthetic */ SelectedSeatState(FlightsSeatCellFragment c5213g3, EnumC78746l0 enumC78746l0, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : c5213g3, (i14 & 2) != 0 ? EnumC78746l0.f323187e : enumC78746l0, (i14 & 4) != 0 ? false : z14);
    }
}
