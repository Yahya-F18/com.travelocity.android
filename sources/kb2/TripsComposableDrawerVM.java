package kb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import za2.ClientSideImpressionAnalytics;

/* compiled from: TripsComposableDrawerVM.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lkb2/q0;", "", "Lkb2/l2;", "header", "", "Lkb2/s0;", "elements", "Lza2/c;", "impressionAnalytics", "<init>", "(Lkb2/l2;Ljava/util/List;Lza2/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkb2/l2;", "b", "()Lkb2/l2;", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lza2/c;", "()Lza2/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.q0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsComposableDrawerVM {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final TripsViewHeaderVM header;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<InterfaceC39110s0> elements;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final ClientSideImpressionAnalytics impressionAnalytics;

    public TripsComposableDrawerVM() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a */
    public final List<InterfaceC39110s0> m116807a() {
        return this.elements;
    }

    /* renamed from: b, reason: from getter */
    public final TripsViewHeaderVM getHeader() {
        return this.header;
    }

    /* renamed from: c, reason: from getter */
    public final ClientSideImpressionAnalytics getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsComposableDrawerVM)) {
            return false;
        }
        TripsComposableDrawerVM tripsComposableDrawerVM = (TripsComposableDrawerVM) other;
        return Intrinsics.m123810e(this.header, tripsComposableDrawerVM.header) && Intrinsics.m123810e(this.elements, tripsComposableDrawerVM.elements) && Intrinsics.m123810e(this.impressionAnalytics, tripsComposableDrawerVM.impressionAnalytics);
    }

    public int hashCode() {
        TripsViewHeaderVM tripsViewHeaderVM = this.header;
        int iHashCode = (tripsViewHeaderVM == null ? 0 : tripsViewHeaderVM.hashCode()) * 31;
        List<InterfaceC39110s0> list = this.elements;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ClientSideImpressionAnalytics clientSideImpressionAnalytics = this.impressionAnalytics;
        return iHashCode2 + (clientSideImpressionAnalytics != null ? clientSideImpressionAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsComposableDrawerVM(header=" + this.header + ", elements=" + this.elements + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TripsComposableDrawerVM(TripsViewHeaderVM tripsViewHeaderVM, List<? extends InterfaceC39110s0> list, ClientSideImpressionAnalytics clientSideImpressionAnalytics) {
        this.header = tripsViewHeaderVM;
        this.elements = list;
        this.impressionAnalytics = clientSideImpressionAnalytics;
    }

    public /* synthetic */ TripsComposableDrawerVM(TripsViewHeaderVM tripsViewHeaderVM, List list, ClientSideImpressionAnalytics clientSideImpressionAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : tripsViewHeaderVM, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? null : clientSideImpressionAnalytics);
    }
}
