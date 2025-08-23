package sx1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerStepInputFragment;
import q10.EGDSTravelersFragment;

/* compiled from: Callbacks.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJL\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010$\u001a\u0004\b)\u0010&\"\u0004\b*\u0010(R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Lsx1/a;", "", "Lq10/w0;", "adults", "Lq10/d0;", "children", "Lq10/i0;", "infantsInSeat", "infantsOnLap", "Lq10/c1$f;", "travelerNote", "<init>", "(Lq10/w0;Lq10/d0;Lq10/i0;Lq10/i0;Lq10/c1$f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/w0;Lq10/d0;Lq10/i0;Lq10/i0;Lq10/c1$f;)Lsx1/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lq10/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/w0;", "setAdults", "(Lq10/w0;)V", "b", "Lq10/d0;", "d", "()Lq10/d0;", "setChildren", "(Lq10/d0;)V", "Lq10/i0;", "e", "()Lq10/i0;", "h", "(Lq10/i0;)V", PhoneLaunchActivity.TAG, "i", "Lq10/c1$f;", "g", "()Lq10/c1$f;", "setTravelerNote", "(Lq10/c1$f;)V", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sx1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class DealsTravelerSelectionCallback {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public EGDSTravelerStepInputFragment adults;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public EGDSTravelerChildrenFragment children;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public EGDSTravelerInfantFragment infantsInSeat;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public EGDSTravelerInfantFragment infantsOnLap;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public EGDSTravelersFragment.TravelerNote travelerNote;

    public DealsTravelerSelectionCallback() {
        this(null, null, null, null, null, 31, null);
    }

    /* renamed from: b */
    public static /* synthetic */ DealsTravelerSelectionCallback m218934b(DealsTravelerSelectionCallback dealsTravelerSelectionCallback, EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, EGDSTravelerInfantFragment eGDSTravelerInfantFragment, EGDSTravelerInfantFragment eGDSTravelerInfantFragment2, EGDSTravelersFragment.TravelerNote travelerNote, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            eGDSTravelerStepInputFragment = dealsTravelerSelectionCallback.adults;
        }
        if ((i14 & 2) != 0) {
            eGDSTravelerChildrenFragment = dealsTravelerSelectionCallback.children;
        }
        if ((i14 & 4) != 0) {
            eGDSTravelerInfantFragment = dealsTravelerSelectionCallback.infantsInSeat;
        }
        if ((i14 & 8) != 0) {
            eGDSTravelerInfantFragment2 = dealsTravelerSelectionCallback.infantsOnLap;
        }
        if ((i14 & 16) != 0) {
            travelerNote = dealsTravelerSelectionCallback.travelerNote;
        }
        EGDSTravelersFragment.TravelerNote travelerNote2 = travelerNote;
        EGDSTravelerInfantFragment eGDSTravelerInfantFragment3 = eGDSTravelerInfantFragment;
        return dealsTravelerSelectionCallback.m218935a(eGDSTravelerStepInputFragment, eGDSTravelerChildrenFragment, eGDSTravelerInfantFragment3, eGDSTravelerInfantFragment2, travelerNote2);
    }

    @NotNull
    /* renamed from: a */
    public final DealsTravelerSelectionCallback m218935a(EGDSTravelerStepInputFragment adults, EGDSTravelerChildrenFragment children, EGDSTravelerInfantFragment infantsInSeat, EGDSTravelerInfantFragment infantsOnLap, EGDSTravelersFragment.TravelerNote travelerNote) {
        return new DealsTravelerSelectionCallback(adults, children, infantsInSeat, infantsOnLap, travelerNote);
    }

    /* renamed from: c, reason: from getter */
    public final EGDSTravelerStepInputFragment getAdults() {
        return this.adults;
    }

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
        if (!(other instanceof DealsTravelerSelectionCallback)) {
            return false;
        }
        DealsTravelerSelectionCallback dealsTravelerSelectionCallback = (DealsTravelerSelectionCallback) other;
        return Intrinsics.m123810e(this.adults, dealsTravelerSelectionCallback.adults) && Intrinsics.m123810e(this.children, dealsTravelerSelectionCallback.children) && Intrinsics.m123810e(this.infantsInSeat, dealsTravelerSelectionCallback.infantsInSeat) && Intrinsics.m123810e(this.infantsOnLap, dealsTravelerSelectionCallback.infantsOnLap) && Intrinsics.m123810e(this.travelerNote, dealsTravelerSelectionCallback.travelerNote);
    }

    /* renamed from: f, reason: from getter */
    public final EGDSTravelerInfantFragment getInfantsOnLap() {
        return this.infantsOnLap;
    }

    /* renamed from: g, reason: from getter */
    public final EGDSTravelersFragment.TravelerNote getTravelerNote() {
        return this.travelerNote;
    }

    /* renamed from: h */
    public final void m218941h(EGDSTravelerInfantFragment eGDSTravelerInfantFragment) {
        this.infantsInSeat = eGDSTravelerInfantFragment;
    }

    public int hashCode() {
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = this.adults;
        int iHashCode = (eGDSTravelerStepInputFragment == null ? 0 : eGDSTravelerStepInputFragment.hashCode()) * 31;
        EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment = this.children;
        int iHashCode2 = (iHashCode + (eGDSTravelerChildrenFragment == null ? 0 : eGDSTravelerChildrenFragment.hashCode())) * 31;
        EGDSTravelerInfantFragment eGDSTravelerInfantFragment = this.infantsInSeat;
        int iHashCode3 = (iHashCode2 + (eGDSTravelerInfantFragment == null ? 0 : eGDSTravelerInfantFragment.hashCode())) * 31;
        EGDSTravelerInfantFragment eGDSTravelerInfantFragment2 = this.infantsOnLap;
        int iHashCode4 = (iHashCode3 + (eGDSTravelerInfantFragment2 == null ? 0 : eGDSTravelerInfantFragment2.hashCode())) * 31;
        EGDSTravelersFragment.TravelerNote travelerNote = this.travelerNote;
        return iHashCode4 + (travelerNote != null ? travelerNote.hashCode() : 0);
    }

    /* renamed from: i */
    public final void m218942i(EGDSTravelerInfantFragment eGDSTravelerInfantFragment) {
        this.infantsOnLap = eGDSTravelerInfantFragment;
    }

    @NotNull
    public String toString() {
        return "DealsTravelerSelectionCallback(adults=" + this.adults + ", children=" + this.children + ", infantsInSeat=" + this.infantsInSeat + ", infantsOnLap=" + this.infantsOnLap + ", travelerNote=" + this.travelerNote + ")";
    }

    public DealsTravelerSelectionCallback(EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, EGDSTravelerInfantFragment eGDSTravelerInfantFragment, EGDSTravelerInfantFragment eGDSTravelerInfantFragment2, EGDSTravelersFragment.TravelerNote travelerNote) {
        this.adults = eGDSTravelerStepInputFragment;
        this.children = eGDSTravelerChildrenFragment;
        this.infantsInSeat = eGDSTravelerInfantFragment;
        this.infantsOnLap = eGDSTravelerInfantFragment2;
        this.travelerNote = travelerNote;
    }

    public /* synthetic */ DealsTravelerSelectionCallback(EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, EGDSTravelerInfantFragment eGDSTravelerInfantFragment, EGDSTravelerInfantFragment eGDSTravelerInfantFragment2, EGDSTravelersFragment.TravelerNote travelerNote, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : eGDSTravelerStepInputFragment, (i14 & 2) != 0 ? null : eGDSTravelerChildrenFragment, (i14 & 4) != 0 ? null : eGDSTravelerInfantFragment, (i14 & 8) != 0 ? null : eGDSTravelerInfantFragment2, (i14 & 16) != 0 ? null : travelerNote);
    }
}
