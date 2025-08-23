package mq;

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
import md0.ey2;
import md0.oy0;
import md0.x71;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;
import p790yw.C86219a;
import p790yw.C86221c;
import p790yw.C86239u;

/* compiled from: MultiItemSelectProductsSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lmq/g2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analyticsList", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__flightNaturalKey", "d", "__packagedProductsNaturalKeys", "e", "__flightsOfferNaturalKeys", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq.g2 */
/* loaded from: classes14.dex */
public final class C52942g2 {

    /* renamed from: a */
    @NotNull
    public static final C52942g2 f212165a = new C52942g2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analyticsList;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightNaturalKey;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __packagedProductsNaturalKeys;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsOfferNaturalKeys;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __analyticsList = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightNaturalKey", C41062e.m123518e("FlightNaturalKey")).m146496c(C86221c.f355889a.m270696a()).m146494a());
        __flightNaturalKey = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyNaturalKey", C41062e.m123518e("PropertyNaturalKey")).m146496c(C86239u.f355980a.m270714a()).m146494a(), new C46501u.a("CarNaturalKey", C41062e.m123518e("CarNaturalKey")).m146496c(C86219a.f355878a.m270694a()).m146494a());
        __packagedProductsNaturalKeys = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("flightNaturalKey", C46503v.m146498b(oy0.INSTANCE.m155293a())).m146486e(listM123530q2).m146484c(), new C46499t.a("packagedProductsNaturalKeys", C46503v.m146497a(C46503v.m146498b(ey2.INSTANCE.m149671a()))).m146486e(listM123530q3).m146484c());
        __flightsOfferNaturalKeys = listM123530q4;
        __root = C41063f.m123530q(new C46499t.a("analyticsList", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(a10.INSTANCE.m147017a())))).m146486e(listM123530q).m146484c(), new C46499t.a("flightsOfferNaturalKeys", C46503v.m146498b(x71.INSTANCE.m162156a())).m146486e(listM123530q4).m146484c(), new C46499t.a("multiItemPriceToken", companion.m149368a()).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166427a() {
        return __root;
    }
}
