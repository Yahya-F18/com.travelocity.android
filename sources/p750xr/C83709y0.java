package p750xr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import ma.CompiledCondition;
import md0.a10;
import md0.a41;
import md0.bf1;
import md0.ef1;
import md0.pm0;
import md0.uw0;
import md0.z31;
import org.jetbrains.annotations.NotNull;
import p288he.C31896h0;
import p405le.C43643d;

/* compiled from: FlightsFaresInformationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lxr/y0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__displayAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__fares", "d", "__scrollAnalytics", "e", "__faresScrollAnalytics", PhoneLaunchActivity.TAG, "__revealFaresToggle", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xr.y0 */
/* loaded from: classes14.dex */
public final class C83709y0 {

    /* renamed from: a */
    @NotNull
    public static final C83709y0 f345281a = new C83709y0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __fares;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __scrollAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __faresScrollAnalytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __revealFaresToggle;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43643d.m137079a()).m146494a());
        __displayAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FareInformationCard", C41062e.m123518e("FareInformationCard")).m146496c(C83705x0.f345253a.m263643a()).m146494a());
        __fares = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __scrollAnalytics = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsFaresScrollAnalytics", C41062e.m123518e("FlightsFaresScrollAnalytics")).m146496c(C83712z0.f345300a.m263650a()).m146494a());
        __faresScrollAnalytics = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSExpandoPeek", C41062e.m123518e("EGDSExpandoPeek")).m146496c(C31896h0.f119896a.m94583a()).m146494a());
        __revealFaresToggle = listM123530q5;
        a10.Companion companion2 = a10.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("displayAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m147017a())))).m146482a("currentDisplayAnalytics").m146486e(listM123530q).m146484c(), new C46499t.a("fares", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(uw0.INSTANCE.m159405a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("heading", companion.m149368a()).m146484c(), new C46499t.a("scrollAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m147017a())))).m146486e(listM123530q3).m146484c(), new C46499t.a("subheading", companion.m149368a()).m146484c(), new C46499t.a("totalFareCount", C46503v.m146498b(bf1.INSTANCE.m147782a())).m146484c(), new C46499t.a("faresScrollDirection", a41.INSTANCE.m147074a()).m146484c(), new C46499t.a("faresScrollAnalytics", z31.INSTANCE.m163200a()).m146486e(listM123530q4).m146484c(), new C46499t.a("revealFaresToggle", pm0.INSTANCE.m155710a()).m146485d(C41062e.m123518e(new CompiledCondition("faresOnSearchResultsEnabled", false))).m146486e(listM123530q5).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146485d(C41062e.m123518e(new CompiledCondition("faresOnSearchResultsEnabled", false))).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m263647a() {
        return __root;
    }
}
