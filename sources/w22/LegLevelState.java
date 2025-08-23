package w22;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o22.AbstractC56850a;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: SeatSelectionHelper.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0081\b\u0018\u00002\u00020\u0001BI\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u0013R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010!\"\u0004\b\"\u0010#R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010$\u001a\u0004\b\u0018\u0010%\"\u0004\b&\u0010'R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010(\u001a\u0004\b\u001f\u0010)\"\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Lw22/g0;", "", "", "selectedTabIndex", "totalTravelerCount", "Luz2/d;", "Lo22/a;", "journeySeatFooter", "Lw22/o1;", "currentSelectedSeat", "", "Lw22/i1;", "seatConfirmedDetails", "<init>", "(IILuz2/d;Lw22/o1;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "d", "i", "(I)V", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Luz2/d;", "()Luz2/d;", "g", "(Luz2/d;)V", "Lw22/o1;", "()Lw22/o1;", PhoneLaunchActivity.TAG, "(Lw22/o1;)V", "Ljava/util/List;", "()Ljava/util/List;", "h", "(Ljava/util/List;)V", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: w22.g0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LegLevelState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public int selectedTabIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int totalTravelerCount;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public AbstractC76863d<? extends AbstractC56850a> journeySeatFooter;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public SelectedSeatState currentSelectedSeat;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public List<SeatConfirmedDetails> seatConfirmedDetails;

    public LegLevelState() {
        this(0, 0, null, null, null, 31, null);
    }

    /* renamed from: a, reason: from getter */
    public final SelectedSeatState getCurrentSelectedSeat() {
        return this.currentSelectedSeat;
    }

    /* renamed from: b */
    public final AbstractC76863d<AbstractC56850a> m247353b() {
        return this.journeySeatFooter;
    }

    @NotNull
    /* renamed from: c */
    public final List<SeatConfirmedDetails> m247354c() {
        return this.seatConfirmedDetails;
    }

    /* renamed from: d, reason: from getter */
    public final int getSelectedTabIndex() {
        return this.selectedTabIndex;
    }

    /* renamed from: e, reason: from getter */
    public final int getTotalTravelerCount() {
        return this.totalTravelerCount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegLevelState)) {
            return false;
        }
        LegLevelState legLevelState = (LegLevelState) other;
        return this.selectedTabIndex == legLevelState.selectedTabIndex && this.totalTravelerCount == legLevelState.totalTravelerCount && Intrinsics.m123810e(this.journeySeatFooter, legLevelState.journeySeatFooter) && Intrinsics.m123810e(this.currentSelectedSeat, legLevelState.currentSelectedSeat) && Intrinsics.m123810e(this.seatConfirmedDetails, legLevelState.seatConfirmedDetails);
    }

    /* renamed from: f */
    public final void m247357f(SelectedSeatState selectedSeatState) {
        this.currentSelectedSeat = selectedSeatState;
    }

    /* renamed from: g */
    public final void m247358g(AbstractC76863d<? extends AbstractC56850a> abstractC76863d) {
        this.journeySeatFooter = abstractC76863d;
    }

    /* renamed from: h */
    public final void m247359h(@NotNull List<SeatConfirmedDetails> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.seatConfirmedDetails = list;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.selectedTabIndex) * 31) + Integer.hashCode(this.totalTravelerCount)) * 31;
        AbstractC76863d<? extends AbstractC56850a> abstractC76863d = this.journeySeatFooter;
        int iHashCode2 = (iHashCode + (abstractC76863d == null ? 0 : abstractC76863d.hashCode())) * 31;
        SelectedSeatState selectedSeatState = this.currentSelectedSeat;
        return ((iHashCode2 + (selectedSeatState != null ? selectedSeatState.hashCode() : 0)) * 31) + this.seatConfirmedDetails.hashCode();
    }

    /* renamed from: i */
    public final void m247360i(int i14) {
        this.selectedTabIndex = i14;
    }

    @NotNull
    public String toString() {
        return "LegLevelState(selectedTabIndex=" + this.selectedTabIndex + ", totalTravelerCount=" + this.totalTravelerCount + ", journeySeatFooter=" + this.journeySeatFooter + ", currentSelectedSeat=" + this.currentSelectedSeat + ", seatConfirmedDetails=" + this.seatConfirmedDetails + ")";
    }

    public LegLevelState(int i14, int i15, AbstractC76863d<? extends AbstractC56850a> abstractC76863d, SelectedSeatState selectedSeatState, @NotNull List<SeatConfirmedDetails> seatConfirmedDetails) {
        Intrinsics.checkNotNullParameter(seatConfirmedDetails, "seatConfirmedDetails");
        this.selectedTabIndex = i14;
        this.totalTravelerCount = i15;
        this.journeySeatFooter = abstractC76863d;
        this.currentSelectedSeat = selectedSeatState;
        this.seatConfirmedDetails = seatConfirmedDetails;
    }

    public /* synthetic */ LegLevelState(int i14, int i15, AbstractC76863d abstractC76863d, SelectedSeatState selectedSeatState, List list, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? 0 : i14, (i16 & 2) != 0 ? 0 : i15, (i16 & 4) != 0 ? null : abstractC76863d, (i16 & 8) != 0 ? null : selectedSeatState, (i16 & 16) != 0 ? new ArrayList() : list);
    }
}
