package h50;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g50.C28888a;
import g50.C28889b;
import g50.C28890c;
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
import md0.ef1;
import md0.p34;
import md0.r34;
import md0.s34;
import md0.t34;
import md0.v33;
import md0.y44;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharedUIAndroid_BabyQuipCarouselQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lh50/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__carousel", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__items", "d", "__categoriesCarousel", "e", "__exploreButton", PhoneLaunchActivity.TAG, "__babyQuipCarousel", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h50.a */
/* loaded from: classes16.dex */
public final class C31363a {

    /* renamed from: a */
    @NotNull
    public static final C31363a f117500a = new C31363a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carousel;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __categoriesCarousel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __exploreButton;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __babyQuipCarousel;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f117507h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUICarousel", C41062e.m123518e("TripsUICarousel")).m146496c(C28890c.f107182a.m86046a()).m146494a());
        __carousel = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIBabyQuipCarouselItem", C41062e.m123518e("TripsUIBabyQuipCarouselItem")).m146496c(C28889b.f107176a.m86045a()).m146494a());
        __items = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("carousel", C46503v.m146498b(y44.INSTANCE.m162660a())).m146486e(listM123530q).m146484c(), new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(s34.INSTANCE.m157115a())))).m146486e(listM123530q2).m146484c());
        __categoriesCarousel = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIBabyQuipCarouselButton", C41062e.m123518e("TripsUIBabyQuipCarouselButton")).m146496c(C28888a.f107169a.m86044a()).m146494a());
        __exploreButton = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("primary", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("secondaries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.m149368a())))).m146484c(), new C46499t.a("categoriesCarousel", C46503v.m146498b(p34.INSTANCE.m155392a())).m146486e(listM123530q3).m146484c(), new C46499t.a("exploreButton", r34.INSTANCE.m156577a()).m146486e(listM123530q4).m146484c());
        __babyQuipCarousel = listM123530q5;
        C46499t.a aVar = new C46499t.a("babyQuipCarousel", t34.INSTANCE.m158381a());
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160900u0()).m146463b(new C46464b0("babyQuipCarouselRequest")).m146462a(), new C46491p.a(companion2.m160914v0()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123530q5).m146484c());
        f117507h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m93462a() {
        return __root;
    }
}
