package e52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;

/* compiled from: FlightsAction.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, m122960d2 = {"Le52/d;", "", "", "Llq/j$a;", "list", "Lke/l;", "analytics", "Lke/m4;", "uisPrimeAnalyticsList", "<init>", "(Ljava/util/List;Lke/l;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "Lke/l;", "()Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e52.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsActionAnalytics {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List<ClientActionFragment.AnalyticsList> list;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<UisPrimeClientSideAnalytics> uisPrimeAnalyticsList;

    public FlightsActionAnalytics() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b */
    public final List<ClientActionFragment.AnalyticsList> m70866b() {
        return this.list;
    }

    /* renamed from: c */
    public final List<UisPrimeClientSideAnalytics> m70867c() {
        return this.uisPrimeAnalyticsList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsActionAnalytics)) {
            return false;
        }
        FlightsActionAnalytics flightsActionAnalytics = (FlightsActionAnalytics) other;
        return Intrinsics.m123810e(this.list, flightsActionAnalytics.list) && Intrinsics.m123810e(this.analytics, flightsActionAnalytics.analytics) && Intrinsics.m123810e(this.uisPrimeAnalyticsList, flightsActionAnalytics.uisPrimeAnalyticsList);
    }

    public int hashCode() {
        List<ClientActionFragment.AnalyticsList> list = this.list;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        int iHashCode2 = (iHashCode + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        List<UisPrimeClientSideAnalytics> list2 = this.uisPrimeAnalyticsList;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsActionAnalytics(list=" + this.list + ", analytics=" + this.analytics + ", uisPrimeAnalyticsList=" + this.uisPrimeAnalyticsList + ")";
    }

    public FlightsActionAnalytics(List<ClientActionFragment.AnalyticsList> list, ClientSideAnalytics clientSideAnalytics, List<UisPrimeClientSideAnalytics> list2) {
        this.list = list;
        this.analytics = clientSideAnalytics;
        this.uisPrimeAnalyticsList = list2;
    }

    public /* synthetic */ FlightsActionAnalytics(List list, ClientSideAnalytics clientSideAnalytics, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C41063f.m123527n() : list, (i14 & 2) != 0 ? null : clientSideAnalytics, (i14 & 4) != 0 ? C41063f.m123527n() : list2);
    }
}
