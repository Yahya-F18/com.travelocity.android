package mp2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerStepInputFragment;

/* compiled from: RoomState.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0081\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJT\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b#\u0010\"R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010\u0011R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010$\u001a\u0004\b&\u0010\u0011¨\u0006'"}, m122960d2 = {"Lmp2/b;", "", "Lq10/w0;", "adults", "Lq10/d0;", "children", "Lq10/i0;", "infantsOnLap", "infantsInSeat", "", "title", "removeRoomButtonTitle", "<init>", "(Lq10/w0;Lq10/d0;Lq10/i0;Lq10/i0;Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/w0;Lq10/d0;Lq10/i0;Lq10/i0;Ljava/lang/String;Ljava/lang/String;)Lmp2/b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lq10/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/w0;", "b", "Lq10/d0;", "d", "()Lq10/d0;", "Lq10/i0;", PhoneLaunchActivity.TAG, "()Lq10/i0;", "e", "Ljava/lang/String;", "h", "g", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mp2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class RoomState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSTravelerStepInputFragment adults;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSTravelerChildrenFragment children;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EGDSTravelerInfantFragment infantsOnLap;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final EGDSTravelerInfantFragment infantsInSeat;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String removeRoomButtonTitle;

    public RoomState(@NotNull EGDSTravelerStepInputFragment adults, @NotNull EGDSTravelerChildrenFragment children, EGDSTravelerInfantFragment eGDSTravelerInfantFragment, EGDSTravelerInfantFragment eGDSTravelerInfantFragment2, String str, String str2) {
        Intrinsics.checkNotNullParameter(adults, "adults");
        Intrinsics.checkNotNullParameter(children, "children");
        this.adults = adults;
        this.children = children;
        this.infantsOnLap = eGDSTravelerInfantFragment;
        this.infantsInSeat = eGDSTravelerInfantFragment2;
        this.title = str;
        this.removeRoomButtonTitle = str2;
    }

    /* renamed from: b */
    public static /* synthetic */ RoomState m166372b(RoomState roomState, EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, EGDSTravelerInfantFragment eGDSTravelerInfantFragment, EGDSTravelerInfantFragment eGDSTravelerInfantFragment2, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            eGDSTravelerStepInputFragment = roomState.adults;
        }
        if ((i14 & 2) != 0) {
            eGDSTravelerChildrenFragment = roomState.children;
        }
        if ((i14 & 4) != 0) {
            eGDSTravelerInfantFragment = roomState.infantsOnLap;
        }
        if ((i14 & 8) != 0) {
            eGDSTravelerInfantFragment2 = roomState.infantsInSeat;
        }
        if ((i14 & 16) != 0) {
            str = roomState.title;
        }
        if ((i14 & 32) != 0) {
            str2 = roomState.removeRoomButtonTitle;
        }
        String str3 = str;
        String str4 = str2;
        return roomState.m166373a(eGDSTravelerStepInputFragment, eGDSTravelerChildrenFragment, eGDSTravelerInfantFragment, eGDSTravelerInfantFragment2, str3, str4);
    }

    @NotNull
    /* renamed from: a */
    public final RoomState m166373a(@NotNull EGDSTravelerStepInputFragment adults, @NotNull EGDSTravelerChildrenFragment children, EGDSTravelerInfantFragment infantsOnLap, EGDSTravelerInfantFragment infantsInSeat, String title, String removeRoomButtonTitle) {
        Intrinsics.checkNotNullParameter(adults, "adults");
        Intrinsics.checkNotNullParameter(children, "children");
        return new RoomState(adults, children, infantsOnLap, infantsInSeat, title, removeRoomButtonTitle);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EGDSTravelerStepInputFragment getAdults() {
        return this.adults;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final EGDSTravelerChildrenFragment getChildren() {
        return this.children;
    }

    /* renamed from: e, reason: from getter */
    public final EGDSTravelerInfantFragment getInfantsInSeat() {
        return this.infantsInSeat;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoomState)) {
            return false;
        }
        RoomState roomState = (RoomState) other;
        return Intrinsics.m123810e(this.adults, roomState.adults) && Intrinsics.m123810e(this.children, roomState.children) && Intrinsics.m123810e(this.infantsOnLap, roomState.infantsOnLap) && Intrinsics.m123810e(this.infantsInSeat, roomState.infantsInSeat) && Intrinsics.m123810e(this.title, roomState.title) && Intrinsics.m123810e(this.removeRoomButtonTitle, roomState.removeRoomButtonTitle);
    }

    /* renamed from: f, reason: from getter */
    public final EGDSTravelerInfantFragment getInfantsOnLap() {
        return this.infantsOnLap;
    }

    /* renamed from: g, reason: from getter */
    public final String getRemoveRoomButtonTitle() {
        return this.removeRoomButtonTitle;
    }

    /* renamed from: h, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((this.adults.hashCode() * 31) + this.children.hashCode()) * 31;
        EGDSTravelerInfantFragment eGDSTravelerInfantFragment = this.infantsOnLap;
        int iHashCode2 = (iHashCode + (eGDSTravelerInfantFragment == null ? 0 : eGDSTravelerInfantFragment.hashCode())) * 31;
        EGDSTravelerInfantFragment eGDSTravelerInfantFragment2 = this.infantsInSeat;
        int iHashCode3 = (iHashCode2 + (eGDSTravelerInfantFragment2 == null ? 0 : eGDSTravelerInfantFragment2.hashCode())) * 31;
        String str = this.title;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.removeRoomButtonTitle;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "RoomState(adults=" + this.adults + ", children=" + this.children + ", infantsOnLap=" + this.infantsOnLap + ", infantsInSeat=" + this.infantsInSeat + ", title=" + this.title + ", removeRoomButtonTitle=" + this.removeRoomButtonTitle + ")";
    }
}
