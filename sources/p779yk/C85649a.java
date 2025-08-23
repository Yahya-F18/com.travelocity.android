package p779yk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import md0.C46871b1;
import md0.C47320d5;
import md0.C50194r1;
import md0.a10;
import md0.ef1;
import md0.fq0;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p288he.C31920n0;
import p405le.C43643d;
import p743xk.C83126z0;

/* compiled from: ActivityCrossSellQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lyk/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__heading", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__activityTiles", "d", "__analyticsList", "e", "__group", PhoneLaunchActivity.TAG, "__activityCrossSellSearch", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yk.a */
/* loaded from: classes13.dex */
public final class C85649a {

    /* renamed from: a */
    @NotNull
    public static final C85649a f353268a = new C85649a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activityTiles;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analyticsList;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __group;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activityCrossSellSearch;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f353275h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading")).m146496c(C31920n0.f119972a.m94607a()).m146494a());
        __heading = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Activity", C41062e.m123518e("Activity")).m146496c(C83126z0.f343155a.m262335a()).m146494a());
        __activityTiles = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __analyticsList = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("heading", fq0.INSTANCE.m150115a()).m146486e(listM123530q).m146484c(), new C46499t.a("activityTiles", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C47320d5.INSTANCE.m148686a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("analyticsList", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(a10.INSTANCE.m147017a())))).m146486e(listM123530q3).m146484c());
        __group = listM123530q4;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("group", C46503v.m146498b(C50194r1.INSTANCE.m156529a())).m146486e(listM123530q4).m146484c());
        __activityCrossSellSearch = listM123518e;
        C46499t.a aVar = new C46499t.a("activityCrossSellSearch", C46503v.m146498b(C46871b1.INSTANCE.m147554a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160773l()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160787m()).m146463b(new C46464b0("dateRange")).m146462a(), new C46491p.a(companion2.m160801n()).m146463b(new C46464b0("destination")).m146462a(), new C46491p.a(companion2.m160815o()).m146463b(new C46464b0("filters")).m146462a(), new C46491p.a(companion2.m160829p()).m146463b(new C46464b0("pinnedActivityIds")).m146462a(), new C46491p.a(companion2.m160843q()).m146463b(new C46464b0("selectedOffers")).m146462a(), new C46491p.a(companion2.m160857r()).m146463b(new C46464b0("shoppingPath")).m146462a(), new C46491p.a(companion2.m160871s()).m146463b(new C46464b0("travelers")).m146462a())).m146486e(listM123518e).m146484c());
        f353275h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m269072a() {
        return __root;
    }
}
