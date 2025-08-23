package kz;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.psr.sortAndFilter.p133vm.PSRSortAndFilterViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.bf1;
import md0.ec0;
import md0.ef1;
import md0.hc0;
import md0.j03;
import md0.jc0;
import md0.k10;
import md0.kc0;
import md0.ke0;
import md0.l50;
import md0.o00;
import md0.px0;
import md0.x63;
import org.jetbrains.annotations.NotNull;
import p016ak.C1176c;
import p405le.C43655j;

/* compiled from: PrimaryPropertyCriteriaSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0007\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lkz/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__coordinates", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__destination", "d", "__dateRange", "e", "__flexibility", PhoneLaunchActivity.TAG, "__start", "g", "__end", "h", "__searchRange", "i", "__flexSearchCriteria", "j", "__children", "k", "__rooms", "l", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kz.a */
/* loaded from: classes15.dex */
public final class C42525a {

    /* renamed from: a */
    @NotNull
    public static final C42525a f168951a = new C42525a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __coordinates;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __destination;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dateRange;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flexibility;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __start;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __end;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchRange;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flexSearchCriteria;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __children;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rooms;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Coordinates", C41062e.m123518e("Coordinates")).m146496c(C1176c.f6008a.m3721a()).m146494a());
        __coordinates = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("regionId", companion.m149368a()).m146484c(), new C46499t.a("regionName", companion.m149368a()).m146484c(), new C46499t.a(PSRSortAndFilterViewModel.PSRFilterConstants.HOTEL_ID_FILTER, companion.m149368a()).m146484c(), new C46499t.a("coordinates", l50.INSTANCE.m153105a()).m146486e(listM123530q).m146484c());
        __destination = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyDateRange", C41062e.m123518e("PropertyDateRange")).m146496c(C42526b.f168963a.m133887a()).m146494a());
        __dateRange = listM123530q3;
        C46499t c46499tM146484c = new C46499t.a("bound", k10.INSTANCE.m152481a()).m146484c();
        bf1.Companion companion2 = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c, new C46499t.a("length", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("unit", C46503v.m146498b(jc0.INSTANCE.m152091a())).m146484c());
        __flexibility = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Date", C41062e.m123518e("Date"));
        C43655j c43655j = C43655j.f174798a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, aVar.m146496c(c43655j.m137091a()).m146494a());
        __start = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Date", C41062e.m123518e("Date")).m146496c(c43655j.m137091a()).m146494a());
        __end = listM123530q6;
        ec0.Companion companion3 = ec0.INSTANCE;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("start", C46503v.m146498b(companion3.m149322a())).m146486e(listM123530q5).m146484c(), new C46499t.a("end", C46503v.m146498b(companion3.m149322a())).m146486e(listM123530q6).m146484c());
        __searchRange = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a(ShoppingDeeplinkValues.PARAMS_FLEXIBILITY, C46503v.m146497a(C46503v.m146498b(hc0.INSTANCE.m150998a()))).m146486e(listM123530q4).m146484c(), new C46499t.a(ShoppingDeeplinkValues.PARAMS_FLEXIBLE_SEARCH_REQUIREMENT, C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c(), new C46499t.a(ShoppingDeeplinkValues.PARAMS_FLEXIBLE_SEARCH_RANGES, C46503v.m146497a(C46503v.m146498b(kc0.INSTANCE.m152647a()))).m146486e(listM123530q7).m146484c());
        __flexSearchCriteria = listM123530q8;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("age", C46503v.m146498b(companion2.m147782a())).m146484c());
        __children = listM123518e;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("adults", C46503v.m146498b(companion2.m147782a())).m146484c(), new C46499t.a("children", C46503v.m146497a(C46503v.m146498b(o00.INSTANCE.m154760a()))).m146486e(listM123518e).m146484c());
        __rooms = listM123530q9;
        __root = C41063f.m123530q(new C46499t.a("destination", C46503v.m146498b(ke0.INSTANCE.m152677a())).m146486e(listM123530q2).m146484c(), new C46499t.a("dateRange", j03.INSTANCE.m151897a()).m146486e(listM123530q3).m146484c(), new C46499t.a("flexSearchCriteria", px0.INSTANCE.m155870a()).m146486e(listM123530q8).m146484c(), new C46499t.a(ShareLogConstants.ROOMS, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(x63.INSTANCE.m162144a())))).m146486e(listM123530q9).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m133886a() {
        return __root;
    }
}
