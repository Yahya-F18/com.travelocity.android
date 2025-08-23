package it2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kb2.TripsSaveItemVM;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CoachMarkData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lit2/a;", "", "Lkb2/s1;", "tripSaveItemVM", "Lit2/h;", "showCoachMarkData", "<init>", "(Lkb2/s1;Lit2/h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkb2/s1;", "b", "()Lkb2/s1;", "d", "(Lkb2/s1;)V", "Lit2/h;", "()Lit2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lit2/h;)V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: it2.a, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class CoachMarkData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public TripsSaveItemVM tripSaveItemVM;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public ShowCoachMarkData showCoachMarkData;

    public CoachMarkData(TripsSaveItemVM tripsSaveItemVM, ShowCoachMarkData showCoachMarkData) {
        this.tripSaveItemVM = tripsSaveItemVM;
        this.showCoachMarkData = showCoachMarkData;
    }

    /* renamed from: a, reason: from getter */
    public final ShowCoachMarkData getShowCoachMarkData() {
        return this.showCoachMarkData;
    }

    /* renamed from: b, reason: from getter */
    public final TripsSaveItemVM getTripSaveItemVM() {
        return this.tripSaveItemVM;
    }

    /* renamed from: c */
    public final void m106117c(ShowCoachMarkData showCoachMarkData) {
        this.showCoachMarkData = showCoachMarkData;
    }

    /* renamed from: d */
    public final void m106118d(TripsSaveItemVM tripsSaveItemVM) {
        this.tripSaveItemVM = tripsSaveItemVM;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CoachMarkData)) {
            return false;
        }
        CoachMarkData coachMarkData = (CoachMarkData) other;
        return Intrinsics.m123810e(this.tripSaveItemVM, coachMarkData.tripSaveItemVM) && Intrinsics.m123810e(this.showCoachMarkData, coachMarkData.showCoachMarkData);
    }

    public int hashCode() {
        TripsSaveItemVM tripsSaveItemVM = this.tripSaveItemVM;
        int iHashCode = (tripsSaveItemVM == null ? 0 : tripsSaveItemVM.hashCode()) * 31;
        ShowCoachMarkData showCoachMarkData = this.showCoachMarkData;
        return iHashCode + (showCoachMarkData != null ? showCoachMarkData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CoachMarkData(tripSaveItemVM=" + this.tripSaveItemVM + ", showCoachMarkData=" + this.showCoachMarkData + ")";
    }
}
