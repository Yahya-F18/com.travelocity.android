package w22;

import as.FlightsJourneySeatContentFragment;
import as.FlightsSeatCellFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatSelectionHelper.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJH\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(¨\u0006)"}, m122960d2 = {"Lw22/o1;", "", "Las/g3;", "selectedSeatInfo", "Lw22/l0;", "actionState", "Las/j1$g;", "seatSelectionMessages", "Las/j1$a;", "cabinToastMessages", "", "confirmed", "<init>", "(Las/g3;Lw22/l0;Las/j1$g;Las/j1$a;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Las/g3;Lw22/l0;Las/j1$g;Las/j1$a;Z)Lw22/o1;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Las/g3;", "g", "()Las/g3;", "b", "Lw22/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lw22/l0;", "Las/j1$g;", PhoneLaunchActivity.TAG, "()Las/j1$g;", "d", "Las/j1$a;", "()Las/j1$a;", "e", "Z", "()Z", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w22.o1, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SelectedSeatState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final FlightsSeatCellFragment selectedSeatInfo;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC78746l0 actionState;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final FlightsJourneySeatContentFragment.SeatSelectionMessages seatSelectionMessages;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final FlightsJourneySeatContentFragment.CabinToastMessages cabinToastMessages;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean confirmed;

    public SelectedSeatState() {
        this(null, null, null, null, false, 31, null);
    }

    /* renamed from: b */
    public static /* synthetic */ SelectedSeatState m247393b(SelectedSeatState selectedSeatState, FlightsSeatCellFragment flightsSeatCellFragment, EnumC78746l0 enumC78746l0, FlightsJourneySeatContentFragment.SeatSelectionMessages gVar, FlightsJourneySeatContentFragment.CabinToastMessages aVar, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            flightsSeatCellFragment = selectedSeatState.selectedSeatInfo;
        }
        if ((i14 & 2) != 0) {
            enumC78746l0 = selectedSeatState.actionState;
        }
        if ((i14 & 4) != 0) {
            gVar = selectedSeatState.seatSelectionMessages;
        }
        if ((i14 & 8) != 0) {
            aVar = selectedSeatState.cabinToastMessages;
        }
        if ((i14 & 16) != 0) {
            z14 = selectedSeatState.confirmed;
        }
        boolean z15 = z14;
        FlightsJourneySeatContentFragment.SeatSelectionMessages gVar2 = gVar;
        return selectedSeatState.m247394a(flightsSeatCellFragment, enumC78746l0, gVar2, aVar, z15);
    }

    @NotNull
    /* renamed from: a */
    public final SelectedSeatState m247394a(FlightsSeatCellFragment selectedSeatInfo, @NotNull EnumC78746l0 actionState, FlightsJourneySeatContentFragment.SeatSelectionMessages seatSelectionMessages, FlightsJourneySeatContentFragment.CabinToastMessages cabinToastMessages, boolean confirmed) {
        Intrinsics.checkNotNullParameter(actionState, "actionState");
        return new SelectedSeatState(selectedSeatInfo, actionState, seatSelectionMessages, cabinToastMessages, confirmed);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC78746l0 getActionState() {
        return this.actionState;
    }

    /* renamed from: d, reason: from getter */
    public final FlightsJourneySeatContentFragment.CabinToastMessages getCabinToastMessages() {
        return this.cabinToastMessages;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getConfirmed() {
        return this.confirmed;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedSeatState)) {
            return false;
        }
        SelectedSeatState selectedSeatState = (SelectedSeatState) other;
        return Intrinsics.m123810e(this.selectedSeatInfo, selectedSeatState.selectedSeatInfo) && this.actionState == selectedSeatState.actionState && Intrinsics.m123810e(this.seatSelectionMessages, selectedSeatState.seatSelectionMessages) && Intrinsics.m123810e(this.cabinToastMessages, selectedSeatState.cabinToastMessages) && this.confirmed == selectedSeatState.confirmed;
    }

    /* renamed from: f, reason: from getter */
    public final FlightsJourneySeatContentFragment.SeatSelectionMessages getSeatSelectionMessages() {
        return this.seatSelectionMessages;
    }

    /* renamed from: g, reason: from getter */
    public final FlightsSeatCellFragment getSelectedSeatInfo() {
        return this.selectedSeatInfo;
    }

    public int hashCode() {
        FlightsSeatCellFragment flightsSeatCellFragment = this.selectedSeatInfo;
        int iHashCode = (((flightsSeatCellFragment == null ? 0 : flightsSeatCellFragment.hashCode()) * 31) + this.actionState.hashCode()) * 31;
        FlightsJourneySeatContentFragment.SeatSelectionMessages gVar = this.seatSelectionMessages;
        int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        FlightsJourneySeatContentFragment.CabinToastMessages aVar = this.cabinToastMessages;
        return ((iHashCode2 + (aVar != null ? aVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.confirmed);
    }

    @NotNull
    public String toString() {
        return "SelectedSeatState(selectedSeatInfo=" + this.selectedSeatInfo + ", actionState=" + this.actionState + ", seatSelectionMessages=" + this.seatSelectionMessages + ", cabinToastMessages=" + this.cabinToastMessages + ", confirmed=" + this.confirmed + ")";
    }

    public SelectedSeatState(FlightsSeatCellFragment flightsSeatCellFragment, @NotNull EnumC78746l0 actionState, FlightsJourneySeatContentFragment.SeatSelectionMessages gVar, FlightsJourneySeatContentFragment.CabinToastMessages aVar, boolean z14) {
        Intrinsics.checkNotNullParameter(actionState, "actionState");
        this.selectedSeatInfo = flightsSeatCellFragment;
        this.actionState = actionState;
        this.seatSelectionMessages = gVar;
        this.cabinToastMessages = aVar;
        this.confirmed = z14;
    }

    public /* synthetic */ SelectedSeatState(FlightsSeatCellFragment flightsSeatCellFragment, EnumC78746l0 enumC78746l0, FlightsJourneySeatContentFragment.SeatSelectionMessages gVar, FlightsJourneySeatContentFragment.CabinToastMessages aVar, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : flightsSeatCellFragment, (i14 & 2) != 0 ? EnumC78746l0.f323187e : enumC78746l0, (i14 & 4) != 0 ? null : gVar, (i14 & 8) != 0 ? null : aVar, (i14 & 16) != 0 ? false : z14);
    }
}
