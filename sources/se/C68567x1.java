package se;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kz.C42526b;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.bf1;
import md0.ef1;
import md0.j03;
import md0.ke0;
import md0.l50;
import md0.o00;
import md0.x63;
import org.jetbrains.annotations.NotNull;
import p016ak.C1176c;

/* compiled from: BookingServicingPrimaryPropertyCriteriaSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lse/x1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__dateRange", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__coordinates", "d", "__mapBounds", "e", "__destination", PhoneLaunchActivity.TAG, "__children", "g", "__rooms", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: se.x1 */
/* loaded from: classes13.dex */
public final class C68567x1 {

    /* renamed from: a */
    @NotNull
    public static final C68567x1 f274777a = new C68567x1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dateRange;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __coordinates;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mapBounds;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __destination;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __children;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rooms;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: i */
    public static final int f274785i;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyDateRange", C41062e.m123518e("PropertyDateRange")).m146496c(C42526b.f168963a.m133887a()).m146494a());
        __dateRange = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Coordinates", C41062e.m123518e("Coordinates"));
        C1176c c1176c = C1176c.f6008a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c1176c.m3721a()).m146494a());
        __coordinates = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Coordinates", C41062e.m123518e("Coordinates")).m146496c(c1176c.m3721a()).m146494a());
        __mapBounds = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("regionId", companion.m149368a()).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("regionName", companion.m149368a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a(PSRSortAndFilterViewModel.PSRFilterConstants.HOTEL_ID_FILTER, companion.m149368a()).m146484c();
        l50.Companion companion2 = l50.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("coordinates", companion2.m153105a()).m146486e(listM123530q2).m146484c(), new C46499t.a("excludedPropertyIds", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c(), new C46499t.a("mapBounds", C46503v.m146497a(C46503v.m146498b(companion2.m153105a()))).m146486e(listM123530q3).m146484c());
        __destination = listM123530q4;
        bf1.Companion companion3 = bf1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("age", C46503v.m146498b(companion3.m147782a())).m146484c());
        __children = listM123518e;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("adults", C46503v.m146498b(companion3.m147782a())).m146484c(), new C46499t.a("children", C46503v.m146497a(C46503v.m146498b(o00.INSTANCE.m154760a()))).m146486e(listM123518e).m146484c());
        __rooms = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("dateRange", j03.INSTANCE.m151897a()).m146486e(listM123530q).m146484c(), new C46499t.a("destination", C46503v.m146498b(ke0.INSTANCE.m152677a())).m146486e(listM123530q4).m146484c(), new C46499t.a(ShareLogConstants.ROOMS, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(x63.INSTANCE.m162144a())))).m146486e(listM123530q5).m146484c());
        f274785i = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m214475a() {
        return __root;
    }
}
