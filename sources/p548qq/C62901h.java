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
import md0.a81;
import md0.ef1;
import md0.hd1;
import md0.hk0;
import md0.i31;
import md0.lz0;
import md0.t51;
import md0.y21;
import mq.C53007y;
import org.jetbrains.annotations.NotNull;
import p750xr.C83635f2;
import p750xr.C83657l0;
import p750xr.C83675p2;

/* compiled from: FlightsStandardFareFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lqq/h;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__badges", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__changeFlight", "d", "__changeFlightDialog", "e", "__flightsDetailsAndFaresError", PhoneLaunchActivity.TAG, "__flightsJourneyInformation", "g", "__flightsJourneyPolicies", "h", "__journeyHighlights", "i", "__onViewedAnalyticsList", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qq.h */
/* loaded from: classes14.dex */
public final class C62901h {

    /* renamed from: a */
    @NotNull
    public static final C62901h f250909a = new C62901h();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badges;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __changeFlight;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __changeFlightDialog;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsDetailsAndFaresError;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsJourneyInformation;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsJourneyPolicies;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyHighlights;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onViewedAnalyticsList;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: k */
    public static final int f250919k;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBadge", C41063f.m123530q("EGDSBadgeNotification", "EGDSLoyaltyBadge", "EGDSProgramBadge", "EGDSStandardBadge")).m146496c(C83635f2.f344876a.m263573a()).m146494a());
        __badges = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAction", C41062e.m123518e("FlightsAction")).m146496c(C53007y.f212499a.m166492a()).m146494a());
        __changeFlight = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDialogChangeFlight", C41062e.m123518e("FlightsDialogChangeFlight")).m146496c(C62895b.f250877a.m195821a()).m146494a());
        __changeFlightDialog = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsOnLoadError", C41063f.m123530q("FlightsBannerError", "FlightsServerError", "FlightsSmartShoppingBannerError", "FlightsSmartShoppingOverFilteringError", "FlightsSmartShoppingServerError")).m146496c(C62899f.f250895a.m195825a()).m146494a());
        __flightsDetailsAndFaresError = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDetailedJourneyInformation", C41062e.m123518e("FlightsDetailedJourneyInformation")).m146496c(C83675p2.f345090a.m263613a()).m146494a());
        __flightsJourneyInformation = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsTextSection", C41062e.m123518e("FlightsTextSection")).m146496c(C62900g.f250900a.m195826a()).m146494a());
        __flightsJourneyPolicies = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneyHighlights", C41062e.m123518e("FlightsJourneyHighlights")).m146496c(C62906m.f250944a.m195832a()).m146494a());
        __journeyHighlights = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C83657l0.f345004a.m263595a()).m146494a());
        __onViewedAnalyticsList = listM123530q8;
        __root = C41063f.m123530q(new C46499t.a("badges", C46503v.m146497a(C46503v.m146498b(hk0.INSTANCE.m151098a()))).m146486e(listM123530q).m146484c(), new C46499t.a("changeFlight", C46503v.m146498b(lz0.INSTANCE.m153558a())).m146486e(listM123530q2).m146484c(), new C46499t.a("changeFlightDialog", i31.INSTANCE.m151416a()).m146486e(listM123530q3).m146484c(), new C46499t.a("flightsDetailsAndFaresError", a81.INSTANCE.m147123a()).m146486e(listM123530q4).m146484c(), new C46499t.a("flightsJourneyInformation", y21.INSTANCE.m162622a()).m146486e(listM123530q5).m146484c(), new C46499t.a("flightsJourneyPolicies", hd1.INSTANCE.m151011a()).m146486e(listM123530q6).m146484c(), new C46499t.a("journeyHighlights", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(t51.INSTANCE.m158405a())))).m146486e(listM123530q7).m146484c(), new C46499t.a("onViewedAnalyticsList", C46503v.m146497a(C46503v.m146498b(a10.INSTANCE.m147017a()))).m146486e(listM123530q8).m146484c());
        f250919k = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m195827a() {
        return __root;
    }
}
