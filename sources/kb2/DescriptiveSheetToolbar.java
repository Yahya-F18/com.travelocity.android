package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSaveCohesionSheetViewData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lkb2/l;", "", "Lkb2/g2;", "sheetToolbar", "Lke/m4;", "analytics", "<init>", "(Lkb2/g2;Lke/m4;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkb2/g2;", "b", "()Lkb2/g2;", "Lke/m4;", "()Lke/m4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.l, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class DescriptiveSheetToolbar {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final TripsToolbarVM sheetToolbar;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final UisPrimeClientSideAnalytics analytics;

    public DescriptiveSheetToolbar(TripsToolbarVM tripsToolbarVM, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        this.sheetToolbar = tripsToolbarVM;
        this.analytics = uisPrimeClientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final UisPrimeClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final TripsToolbarVM getSheetToolbar() {
        return this.sheetToolbar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DescriptiveSheetToolbar)) {
            return false;
        }
        DescriptiveSheetToolbar descriptiveSheetToolbar = (DescriptiveSheetToolbar) other;
        return Intrinsics.m123810e(this.sheetToolbar, descriptiveSheetToolbar.sheetToolbar) && Intrinsics.m123810e(this.analytics, descriptiveSheetToolbar.analytics);
    }

    public int hashCode() {
        TripsToolbarVM tripsToolbarVM = this.sheetToolbar;
        int iHashCode = (tripsToolbarVM == null ? 0 : tripsToolbarVM.hashCode()) * 31;
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics = this.analytics;
        return iHashCode + (uisPrimeClientSideAnalytics != null ? uisPrimeClientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DescriptiveSheetToolbar(sheetToolbar=" + this.sheetToolbar + ", analytics=" + this.analytics + ")";
    }
}
