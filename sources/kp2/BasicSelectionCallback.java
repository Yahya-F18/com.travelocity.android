package kp2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerInfantFragment;
import q10.EGDSTravelerStepInputFragment;
import q10.EGDSTravelersFragment;

/* compiled from: BasicSelectionCallback.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0081\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJX\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010&\u001a\u0004\b+\u0010(\"\u0004\b,\u0010*R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00067"}, m122960d2 = {"Lkp2/a;", "", "Lq10/w0;", "adults", "Lq10/d0;", "children", "Lq10/i0;", "infantsInSeat", "infantsOnLap", "Lq10/a;", "pets", "Lq10/c1$f;", "travelerNote", "<init>", "(Lq10/w0;Lq10/d0;Lq10/i0;Lq10/i0;Lq10/a;Lq10/c1$f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/w0;Lq10/d0;Lq10/i0;Lq10/i0;Lq10/a;Lq10/c1$f;)Lkp2/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lq10/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/w0;", "setAdults", "(Lq10/w0;)V", "b", "Lq10/d0;", "d", "()Lq10/d0;", "setChildren", "(Lq10/d0;)V", "Lq10/i0;", "e", "()Lq10/i0;", "i", "(Lq10/i0;)V", PhoneLaunchActivity.TAG, "j", "Lq10/a;", "g", "()Lq10/a;", "k", "(Lq10/a;)V", "Lq10/c1$f;", "h", "()Lq10/c1$f;", "setTravelerNote", "(Lq10/c1$f;)V", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kp2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class BasicSelectionCallback {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public EGDSTravelerStepInputFragment adults;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public EGDSTravelerChildrenFragment children;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public EGDSTravelerInfantFragment infantsInSeat;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public EGDSTravelerInfantFragment infantsOnLap;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public EGDSBasicCheckBoxFragment pets;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public EGDSTravelersFragment.TravelerNote travelerNote;

    public BasicSelectionCallback() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* renamed from: b */
    public static /* synthetic */ BasicSelectionCallback m130704b(BasicSelectionCallback basicSelectionCallback, EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, EGDSTravelerInfantFragment eGDSTravelerInfantFragment, EGDSTravelerInfantFragment eGDSTravelerInfantFragment2, EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment, EGDSTravelersFragment.TravelerNote travelerNote, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            eGDSTravelerStepInputFragment = basicSelectionCallback.adults;
        }
        if ((i14 & 2) != 0) {
            eGDSTravelerChildrenFragment = basicSelectionCallback.children;
        }
        if ((i14 & 4) != 0) {
            eGDSTravelerInfantFragment = basicSelectionCallback.infantsInSeat;
        }
        if ((i14 & 8) != 0) {
            eGDSTravelerInfantFragment2 = basicSelectionCallback.infantsOnLap;
        }
        if ((i14 & 16) != 0) {
            eGDSBasicCheckBoxFragment = basicSelectionCallback.pets;
        }
        if ((i14 & 32) != 0) {
            travelerNote = basicSelectionCallback.travelerNote;
        }
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment2 = eGDSBasicCheckBoxFragment;
        EGDSTravelersFragment.TravelerNote travelerNote2 = travelerNote;
        return basicSelectionCallback.m130705a(eGDSTravelerStepInputFragment, eGDSTravelerChildrenFragment, eGDSTravelerInfantFragment, eGDSTravelerInfantFragment2, eGDSBasicCheckBoxFragment2, travelerNote2);
    }

    @NotNull
    /* renamed from: a */
    public final BasicSelectionCallback m130705a(EGDSTravelerStepInputFragment adults, EGDSTravelerChildrenFragment children, EGDSTravelerInfantFragment infantsInSeat, EGDSTravelerInfantFragment infantsOnLap, EGDSBasicCheckBoxFragment pets, EGDSTravelersFragment.TravelerNote travelerNote) {
        return new BasicSelectionCallback(adults, children, infantsInSeat, infantsOnLap, pets, travelerNote);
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
        if (!(other instanceof BasicSelectionCallback)) {
            return false;
        }
        BasicSelectionCallback basicSelectionCallback = (BasicSelectionCallback) other;
        return Intrinsics.m123810e(this.adults, basicSelectionCallback.adults) && Intrinsics.m123810e(this.children, basicSelectionCallback.children) && Intrinsics.m123810e(this.infantsInSeat, basicSelectionCallback.infantsInSeat) && Intrinsics.m123810e(this.infantsOnLap, basicSelectionCallback.infantsOnLap) && Intrinsics.m123810e(this.pets, basicSelectionCallback.pets) && Intrinsics.m123810e(this.travelerNote, basicSelectionCallback.travelerNote);
    }

    /* renamed from: f, reason: from getter */
    public final EGDSTravelerInfantFragment getInfantsOnLap() {
        return this.infantsOnLap;
    }

    /* renamed from: g, reason: from getter */
    public final EGDSBasicCheckBoxFragment getPets() {
        return this.pets;
    }

    /* renamed from: h, reason: from getter */
    public final EGDSTravelersFragment.TravelerNote getTravelerNote() {
        return this.travelerNote;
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
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment = this.pets;
        int iHashCode5 = (iHashCode4 + (eGDSBasicCheckBoxFragment == null ? 0 : eGDSBasicCheckBoxFragment.hashCode())) * 31;
        EGDSTravelersFragment.TravelerNote travelerNote = this.travelerNote;
        return iHashCode5 + (travelerNote != null ? travelerNote.hashCode() : 0);
    }

    /* renamed from: i */
    public final void m130712i(EGDSTravelerInfantFragment eGDSTravelerInfantFragment) {
        this.infantsInSeat = eGDSTravelerInfantFragment;
    }

    /* renamed from: j */
    public final void m130713j(EGDSTravelerInfantFragment eGDSTravelerInfantFragment) {
        this.infantsOnLap = eGDSTravelerInfantFragment;
    }

    /* renamed from: k */
    public final void m130714k(EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment) {
        this.pets = eGDSBasicCheckBoxFragment;
    }

    @NotNull
    public String toString() {
        return "BasicSelectionCallback(adults=" + this.adults + ", children=" + this.children + ", infantsInSeat=" + this.infantsInSeat + ", infantsOnLap=" + this.infantsOnLap + ", pets=" + this.pets + ", travelerNote=" + this.travelerNote + ")";
    }

    public BasicSelectionCallback(EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, EGDSTravelerInfantFragment eGDSTravelerInfantFragment, EGDSTravelerInfantFragment eGDSTravelerInfantFragment2, EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment, EGDSTravelersFragment.TravelerNote travelerNote) {
        this.adults = eGDSTravelerStepInputFragment;
        this.children = eGDSTravelerChildrenFragment;
        this.infantsInSeat = eGDSTravelerInfantFragment;
        this.infantsOnLap = eGDSTravelerInfantFragment2;
        this.pets = eGDSBasicCheckBoxFragment;
        this.travelerNote = travelerNote;
    }

    public /* synthetic */ BasicSelectionCallback(EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, EGDSTravelerInfantFragment eGDSTravelerInfantFragment, EGDSTravelerInfantFragment eGDSTravelerInfantFragment2, EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment, EGDSTravelersFragment.TravelerNote travelerNote, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : eGDSTravelerStepInputFragment, (i14 & 2) != 0 ? null : eGDSTravelerChildrenFragment, (i14 & 4) != 0 ? null : eGDSTravelerInfantFragment, (i14 & 8) != 0 ? null : eGDSTravelerInfantFragment2, (i14 & 16) != 0 ? null : eGDSBasicCheckBoxFragment, (i14 & 32) != 0 ? null : travelerNote);
    }
}
