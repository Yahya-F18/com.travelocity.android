package p548qq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.ef1;
import md0.f21;
import md0.jb1;
import md0.kb1;
import np.C55824z;
import org.jetbrains.annotations.NotNull;
import p750xr.C83657l0;

/* compiled from: JourneySummaryLoadedFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lqq/l;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__egcsDisplayAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onViewedAnalyticsList", "d", "__flightsSelectedJourneyDetails", "e", "__flightsSelectedJourneyInformation", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qq.l */
/* loaded from: classes14.dex */
public final class C62905l {

    /* renamed from: a */
    @NotNull
    public static final C62905l f250937a = new C62905l();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __egcsDisplayAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onViewedAnalyticsList;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsSelectedJourneyDetails;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsSelectedJourneyInformation;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f250943g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsClickStreamAnalytics", C41062e.m123518e("FlightsClickStreamAnalytics")).m146496c(C55824z.f221392a.m174096a()).m146494a());
        __egcsDisplayAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C83657l0.f345004a.m263595a()).m146494a());
        __onViewedAnalyticsList = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("egcsDisplayAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(f21.INSTANCE.m149733a())))).m146486e(listM123530q).m146484c(), new C46499t.a("onViewedAnalyticsList", C46503v.m146497a(C46503v.m146498b(a10.INSTANCE.m147017a()))).m146486e(listM123530q2).m146484c(), new C46501u.a("FlightsStandardFareSelectedJourneyDetailsWithoutFareInformation", C41062e.m123518e("FlightsStandardFareSelectedJourneyDetailsWithoutFareInformation")).m146496c(C62901h.f250909a.m195827a()).m146494a(), new C46501u.a("FlightsBargainFareSelectedJourneyDetails", C41062e.m123518e("FlightsBargainFareSelectedJourneyDetails")).m146496c(C62896c.f250882a.m195822a()).m146494a());
        __flightsSelectedJourneyDetails = listM123530q3;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("flightsSelectedJourneyDetails", C46503v.m146497a(C46503v.m146498b(jb1.INSTANCE.m152074a()))).m146486e(listM123530q3).m146484c());
        __flightsSelectedJourneyInformation = listM123518e;
        __root = C41062e.m123518e(new C46499t.a("flightsSelectedJourneyInformation", kb1.INSTANCE.m152633a()).m146486e(listM123518e).m146484c());
        f250943g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m195831a() {
        return __root;
    }
}
