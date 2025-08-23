package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsViewHeaderVM.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lkb2/l2;", "", "", "primary", "", "secondaries", "Lkb2/g2;", "toolbar", "<init>", "(Ljava/lang/String;Ljava/util/List;Lkb2/g2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkb2/g2;", "()Lkb2/g2;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.l2, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsViewHeaderVM {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<String> secondaries;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final TripsToolbarVM toolbar;

    public TripsViewHeaderVM() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: b */
    public final List<String> m116749b() {
        return this.secondaries;
    }

    /* renamed from: c, reason: from getter */
    public final TripsToolbarVM getToolbar() {
        return this.toolbar;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsViewHeaderVM)) {
            return false;
        }
        TripsViewHeaderVM tripsViewHeaderVM = (TripsViewHeaderVM) other;
        return Intrinsics.m123810e(this.primary, tripsViewHeaderVM.primary) && Intrinsics.m123810e(this.secondaries, tripsViewHeaderVM.secondaries) && Intrinsics.m123810e(this.toolbar, tripsViewHeaderVM.toolbar);
    }

    public int hashCode() {
        String str = this.primary;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.secondaries;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        TripsToolbarVM tripsToolbarVM = this.toolbar;
        return iHashCode2 + (tripsToolbarVM != null ? tripsToolbarVM.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsViewHeaderVM(primary=" + this.primary + ", secondaries=" + this.secondaries + ", toolbar=" + this.toolbar + ")";
    }

    public TripsViewHeaderVM(String str, List<String> list, TripsToolbarVM tripsToolbarVM) {
        this.primary = str;
        this.secondaries = list;
        this.toolbar = tripsToolbarVM;
    }

    public /* synthetic */ TripsViewHeaderVM(String str, List list, TripsToolbarVM tripsToolbarVM, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? null : tripsToolbarVM);
    }
}
