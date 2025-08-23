package qc2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicCheckBoxFragment;
import q10.EGDSTravelerChildrenFragment;
import q10.EGDSTravelerStepInputFragment;
import q10.EGDSTravelersFragment;

/* compiled from: LodgingTravelerBasicSelectionData.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ@\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lqc2/a;", "", "Lq10/w0;", "adults", "Lq10/d0;", "children", "Lq10/a;", "pets", "Lq10/c1$f;", "travelerNote", "<init>", "(Lq10/w0;Lq10/d0;Lq10/a;Lq10/c1$f;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lq10/w0;Lq10/d0;Lq10/a;Lq10/c1$f;)Lqc2/a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lq10/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lq10/w0;", "setAdults", "(Lq10/w0;)V", "b", "Lq10/d0;", "d", "()Lq10/d0;", "setChildren", "(Lq10/d0;)V", "Lq10/a;", "e", "()Lq10/a;", "g", "(Lq10/a;)V", "Lq10/c1$f;", PhoneLaunchActivity.TAG, "()Lq10/c1$f;", "setTravelerNote", "(Lq10/c1$f;)V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qc2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingTravelerBasicSelectionData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public EGDSTravelerStepInputFragment adults;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public EGDSTravelerChildrenFragment children;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public EGDSBasicCheckBoxFragment pets;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public EGDSTravelersFragment.TravelerNote travelerNote;

    public LodgingTravelerBasicSelectionData() {
        this(null, null, null, null, 15, null);
    }

    /* renamed from: b */
    public static /* synthetic */ LodgingTravelerBasicSelectionData m193769b(LodgingTravelerBasicSelectionData lodgingTravelerBasicSelectionData, EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment, EGDSTravelersFragment.TravelerNote travelerNote, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            eGDSTravelerStepInputFragment = lodgingTravelerBasicSelectionData.adults;
        }
        if ((i14 & 2) != 0) {
            eGDSTravelerChildrenFragment = lodgingTravelerBasicSelectionData.children;
        }
        if ((i14 & 4) != 0) {
            eGDSBasicCheckBoxFragment = lodgingTravelerBasicSelectionData.pets;
        }
        if ((i14 & 8) != 0) {
            travelerNote = lodgingTravelerBasicSelectionData.travelerNote;
        }
        return lodgingTravelerBasicSelectionData.m193770a(eGDSTravelerStepInputFragment, eGDSTravelerChildrenFragment, eGDSBasicCheckBoxFragment, travelerNote);
    }

    @NotNull
    /* renamed from: a */
    public final LodgingTravelerBasicSelectionData m193770a(EGDSTravelerStepInputFragment adults, EGDSTravelerChildrenFragment children, EGDSBasicCheckBoxFragment pets, EGDSTravelersFragment.TravelerNote travelerNote) {
        return new LodgingTravelerBasicSelectionData(adults, children, pets, travelerNote);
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
    public final EGDSBasicCheckBoxFragment getPets() {
        return this.pets;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingTravelerBasicSelectionData)) {
            return false;
        }
        LodgingTravelerBasicSelectionData lodgingTravelerBasicSelectionData = (LodgingTravelerBasicSelectionData) other;
        return Intrinsics.m123810e(this.adults, lodgingTravelerBasicSelectionData.adults) && Intrinsics.m123810e(this.children, lodgingTravelerBasicSelectionData.children) && Intrinsics.m123810e(this.pets, lodgingTravelerBasicSelectionData.pets) && Intrinsics.m123810e(this.travelerNote, lodgingTravelerBasicSelectionData.travelerNote);
    }

    /* renamed from: f, reason: from getter */
    public final EGDSTravelersFragment.TravelerNote getTravelerNote() {
        return this.travelerNote;
    }

    /* renamed from: g */
    public final void m193775g(EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment) {
        this.pets = eGDSBasicCheckBoxFragment;
    }

    public int hashCode() {
        EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment = this.adults;
        int iHashCode = (eGDSTravelerStepInputFragment == null ? 0 : eGDSTravelerStepInputFragment.hashCode()) * 31;
        EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment = this.children;
        int iHashCode2 = (iHashCode + (eGDSTravelerChildrenFragment == null ? 0 : eGDSTravelerChildrenFragment.hashCode())) * 31;
        EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment = this.pets;
        int iHashCode3 = (iHashCode2 + (eGDSBasicCheckBoxFragment == null ? 0 : eGDSBasicCheckBoxFragment.hashCode())) * 31;
        EGDSTravelersFragment.TravelerNote travelerNote = this.travelerNote;
        return iHashCode3 + (travelerNote != null ? travelerNote.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingTravelerBasicSelectionData(adults=" + this.adults + ", children=" + this.children + ", pets=" + this.pets + ", travelerNote=" + this.travelerNote + ")";
    }

    public LodgingTravelerBasicSelectionData(EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment, EGDSTravelersFragment.TravelerNote travelerNote) {
        this.adults = eGDSTravelerStepInputFragment;
        this.children = eGDSTravelerChildrenFragment;
        this.pets = eGDSBasicCheckBoxFragment;
        this.travelerNote = travelerNote;
    }

    public /* synthetic */ LodgingTravelerBasicSelectionData(EGDSTravelerStepInputFragment eGDSTravelerStepInputFragment, EGDSTravelerChildrenFragment eGDSTravelerChildrenFragment, EGDSBasicCheckBoxFragment eGDSBasicCheckBoxFragment, EGDSTravelersFragment.TravelerNote travelerNote, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : eGDSTravelerStepInputFragment, (i14 & 2) != 0 ? null : eGDSTravelerChildrenFragment, (i14 & 4) != 0 ? null : eGDSBasicCheckBoxFragment, (i14 & 8) != 0 ? null : travelerNote);
    }
}
