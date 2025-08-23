package p713wq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.details.oneClickFareUpgrade.FlightsOneClickFareUpgradeCardItem;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.b51;
import md0.d81;
import md0.e81;
import md0.ef1;
import md0.hl0;
import md0.v33;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p678vq.C78207d;
import p678vq.C78208e;

/* compiled from: FlightsOneClickFareUpgradeLoadingQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lwq/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__oneClickFareUpgrade", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__oneClickFareUpgradeCard", "d", "__onFlightsOneClickFareUpgradeCardLoading", "e", "__flightsOneClickFareUpgrade", PhoneLaunchActivity.TAG, "__flightsDetail", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wq.b */
/* loaded from: classes14.dex */
public final class C80233b {

    /* renamed from: a */
    @NotNull
    public static final C80233b f331709a = new C80233b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __oneClickFareUpgrade;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __oneClickFareUpgradeCard;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsOneClickFareUpgradeCardLoading;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsOneClickFareUpgrade;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsDetail;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f331716h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSCarousel", C41062e.m123518e("EGDSCarousel")).m146496c(C78208e.f320352a.m245633a()).m146494a());
        __oneClickFareUpgrade = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(FlightsOneClickFareUpgradeCardItem.f51820ID, C41062e.m123518e(FlightsOneClickFareUpgradeCardItem.f51820ID)).m146496c(C78207d.f320347a.m245632a()).m146494a());
        __oneClickFareUpgradeCard = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("isSplitTicketBannerAvailable", ye1.INSTANCE.m162790a()).m146484c());
        __onFlightsOneClickFareUpgradeCardLoading = listM123518e;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("oneClickFareUpgrade", hl0.INSTANCE.m151114a()).m146486e(listM123530q).m146484c(), new C46499t.a("oneClickFareUpgradeCard", C46503v.m146497a(C46503v.m146498b(d81.INSTANCE.m148737a()))).m146486e(listM123530q2).m146484c(), new C46501u.a("FlightsOneClickFareUpgradeCardLoading", C41062e.m123518e("FlightsOneClickFareUpgradeCardLoading")).m146496c(listM123518e).m146494a());
        __flightsOneClickFareUpgrade = listM123530q3;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("flightsOneClickFareUpgrade", e81.INSTANCE.m149276a()).m146486e(listM123530q3).m146484c());
        __flightsDetail = listM123518e2;
        C46499t.a aVar = new C46499t.a("flightsDetail", C46503v.m146498b(b51.INSTANCE.m147654a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160959y3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160973z3()).m146463b(new C46464b0("flightsDetailComponentsCriteria")).m146462a(), new C46491p.a(companion2.m160262A3()).m146463b(new C46464b0("flightsDetailCriteria")).m146462a(), new C46491p.a(companion2.m160290C3()).m146463b("LOADING").m146462a(), new C46491p.a(companion2.m160304D3()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123518e2).m146484c());
        f331716h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m253564a() {
        return __root;
    }
}
