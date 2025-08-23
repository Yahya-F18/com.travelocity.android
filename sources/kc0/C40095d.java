package kc0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.t64;
import md0.w64;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUICustomerNotificationOptionalContextSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lkc0/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__journeyCriteria", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__tripContext", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc0.d */
/* loaded from: classes16.dex */
public final class C40095d {

    /* renamed from: a */
    @NotNull
    public static final C40095d f156008a = new C40095d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyCriteria;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripContext;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: e */
    public static final int f156012e;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUICustomerNotificationOptionalContextJourneyCriteria", C41062e.m123518e("TripsUICustomerNotificationOptionalContextJourneyCriteria")).m146496c(C40094c.f156002a.m120416a()).m146494a());
        __journeyCriteria = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUICustomerNotificationTripContext", C41062e.m123518e("TripsUICustomerNotificationTripContext")).m146496c(C40092a.f155996a.m120414a()).m146494a());
        __tripContext = listM123530q2;
        __root = C41063f.m123530q(new C46499t.a("itineraryNumber", companion.m149368a()).m146484c(), new C46499t.a("journeyCriteria", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(t64.INSTANCE.m158426a())))).m146486e(listM123530q).m146484c(), new C46499t.a("regionId", companion.m149368a()).m146484c(), new C46499t.a("tripContext", w64.INSTANCE.m161599a()).m146486e(listM123530q2).m146484c());
        f156012e = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m120417a() {
        return __root;
    }
}
