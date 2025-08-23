package p750xr;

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
import md0.b61;
import md0.ef1;
import md0.hd1;
import md0.lz0;
import md0.s51;
import md0.t51;
import mq.C52930d2;
import mq.C52931e;
import mq.C52937f1;
import mq.C52949i1;
import mq.C53007y;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsBargainFareSelectedJourneyDetailsSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxr/c0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__changeFlight", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__flightsJourneyHeaders", "d", "__flightsJourneySummary", "e", "__journeyHighlights", PhoneLaunchActivity.TAG, "__flightsJourneyPolicies", "g", "__onViewedAnalyticsList", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xr.c0 */
/* loaded from: classes14.dex */
public final class C83621c0 {

    /* renamed from: a */
    @NotNull
    public static final C83621c0 f344814a = new C83621c0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __changeFlight;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsJourneyHeaders;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsJourneySummary;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyHighlights;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsJourneyPolicies;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onViewedAnalyticsList;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAction", C41062e.m123518e("FlightsAction")).m146496c(C53007y.f212499a.m166492a()).m146494a());
        __changeFlight = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneyHeaders", C41062e.m123518e("FlightsJourneyHeaders")).m146496c(C52937f1.f212142a.m166422a()).m146494a());
        __flightsJourneyHeaders = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneySummary", C41063f.m123530q("FlightsBargainJourneySummary", "LoadedFlightsStandardJourneySummary", "LoadingFlightsStandardJourneySummary")).m146496c(C52949i1.f212195a.m166434a()).m146494a());
        __flightsJourneySummary = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("flightsJourneyHeaders", C46503v.m146498b(s51.INSTANCE.m157135a())).m146486e(listM123530q2).m146484c(), new C46499t.a("flightsJourneySummary", C46503v.m146498b(b61.INSTANCE.m147666a())).m146486e(listM123530q3).m146484c());
        __journeyHighlights = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsTextSection", C41062e.m123518e("FlightsTextSection")).m146496c(C52930d2.f212097a.m166415a()).m146494a());
        __flightsJourneyPolicies = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C52931e.f212101a.m166416a()).m146494a());
        __onViewedAnalyticsList = listM123530q6;
        __root = C41063f.m123530q(new C46499t.a("changeFlight", C46503v.m146498b(lz0.INSTANCE.m153558a())).m146486e(listM123530q).m146484c(), new C46499t.a("journeyHighlights", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(t51.INSTANCE.m158405a())))).m146486e(listM123530q4).m146484c(), new C46499t.a("flightsJourneyPolicies", hd1.INSTANCE.m151011a()).m146486e(listM123530q5).m146484c(), new C46499t.a("onViewedAnalyticsList", C46503v.m146497a(C46503v.m146498b(a10.INSTANCE.m147017a()))).m146486e(listM123530q6).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m263559a() {
        return __root;
    }
}
