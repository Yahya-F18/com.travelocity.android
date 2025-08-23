package f42;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSeatMapDataExtension.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u001c\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0012\"\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u0012R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0016\u0010\u001e\"\u0004\b\u001f\u0010 R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010!\u001a\u0004\b\u001b\u0010\"\"\u0004\b#\u0010$R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'\"\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lf42/b;", "", "", "selectedTabIndex", "totalTravelerCount", "Lf42/v0;", "currentSelectedSeat", "", "Lf42/u0;", "seatConfirmedDetails", "", "isCabinSuccess", "<init>", "(IILf42/v0;Ljava/util/List;Z)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "(I)V", "b", "d", "Lf42/v0;", "()Lf42/v0;", PhoneLaunchActivity.TAG, "(Lf42/v0;)V", "Ljava/util/List;", "()Ljava/util/List;", "g", "(Ljava/util/List;)V", "e", "Z", "()Z", "setCabinSuccess", "(Z)V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f42.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class RouteLevelState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int selectedTabIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int totalTravelerCount;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public SelectedSeatState currentSelectedSeat;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public List<SeatSelectionDetails> seatConfirmedDetails;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public boolean isCabinSuccess;

    public RouteLevelState(int i14, int i15, SelectedSeatState selectedSeatState, @NotNull List<SeatSelectionDetails> seatConfirmedDetails, boolean z14) {
        Intrinsics.checkNotNullParameter(seatConfirmedDetails, "seatConfirmedDetails");
        this.selectedTabIndex = i14;
        this.totalTravelerCount = i15;
        this.currentSelectedSeat = selectedSeatState;
        this.seatConfirmedDetails = seatConfirmedDetails;
        this.isCabinSuccess = z14;
    }

    /* renamed from: a, reason: from getter */
    public final SelectedSeatState getCurrentSelectedSeat() {
        return this.currentSelectedSeat;
    }

    @NotNull
    /* renamed from: b */
    public final List<SeatSelectionDetails> m78280b() {
        return this.seatConfirmedDetails;
    }

    /* renamed from: c, reason: from getter */
    public final int getSelectedTabIndex() {
        return this.selectedTabIndex;
    }

    /* renamed from: d, reason: from getter */
    public final int getTotalTravelerCount() {
        return this.totalTravelerCount;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIsCabinSuccess() {
        return this.isCabinSuccess;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteLevelState)) {
            return false;
        }
        RouteLevelState routeLevelState = (RouteLevelState) other;
        return this.selectedTabIndex == routeLevelState.selectedTabIndex && this.totalTravelerCount == routeLevelState.totalTravelerCount && Intrinsics.m123810e(this.currentSelectedSeat, routeLevelState.currentSelectedSeat) && Intrinsics.m123810e(this.seatConfirmedDetails, routeLevelState.seatConfirmedDetails) && this.isCabinSuccess == routeLevelState.isCabinSuccess;
    }

    /* renamed from: f */
    public final void m78284f(SelectedSeatState selectedSeatState) {
        this.currentSelectedSeat = selectedSeatState;
    }

    /* renamed from: g */
    public final void m78285g(@NotNull List<SeatSelectionDetails> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.seatConfirmedDetails = list;
    }

    /* renamed from: h */
    public final void m78286h(int i14) {
        this.selectedTabIndex = i14;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.selectedTabIndex) * 31) + Integer.hashCode(this.totalTravelerCount)) * 31;
        SelectedSeatState selectedSeatState = this.currentSelectedSeat;
        return ((((iHashCode + (selectedSeatState == null ? 0 : selectedSeatState.hashCode())) * 31) + this.seatConfirmedDetails.hashCode()) * 31) + Boolean.hashCode(this.isCabinSuccess);
    }

    @NotNull
    public String toString() {
        return "RouteLevelState(selectedTabIndex=" + this.selectedTabIndex + ", totalTravelerCount=" + this.totalTravelerCount + ", currentSelectedSeat=" + this.currentSelectedSeat + ", seatConfirmedDetails=" + this.seatConfirmedDetails + ", isCabinSuccess=" + this.isCabinSuccess + ")";
    }
}
