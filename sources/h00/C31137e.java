package h00;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import g00.C28672f;
import g00.C28674h;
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
import ma.CompiledCondition;
import md0.C51324wk;
import md0.a04;
import md0.b04;
import md0.ef1;
import md0.hl0;
import md0.il0;
import md0.tm0;
import md0.v33;
import md0.zz3;
import org.jetbrains.annotations.NotNull;
import p288he.C31920n0;

/* compiled from: TripsReviewCollectionQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0007\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lh00/e;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__items", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__carousel", "d", "__heading", "e", "__reviewsCarousel", PhoneLaunchActivity.TAG, "__reviewsSheet", "g", "__tripsReviewCollection", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: h00.e */
/* loaded from: classes15.dex */
public final class C31137e {

    /* renamed from: a */
    @NotNull
    public static final C31137e f116681a = new C31137e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carousel;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewsCarousel;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewsSheet;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripsReviewCollection;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsReviewCollectionCarouselCard", C41062e.m123518e("TripsReviewCollectionCarouselCard")).m146496c(C28672f.f106384a.m85416a()).m146494a());
        __items = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(il0.INSTANCE.m151671a())))).m146486e(listM123530q).m146484c());
        __carousel = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading")).m146496c(C31920n0.f119972a.m94607a()).m146494a());
        __heading = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("carousel", C46503v.m146498b(hl0.INSTANCE.m151114a())).m146486e(listM123518e).m146484c(), new C46499t.a("heading", tm0.INSTANCE.m158659a()).m146486e(listM123530q2).m146484c(), new C46499t.a("presentedAnalytics", C51324wk.INSTANCE.m161773a()).m146484c());
        __reviewsCarousel = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsReviewCollectionSheet", C41062e.m123518e("TripsReviewCollectionSheet")).m146496c(C28674h.f106395a.m85418a()).m146494a());
        __reviewsSheet = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("reviewsCarousel", zz3.INSTANCE.m163688a()).m146485d(C41062e.m123518e(new CompiledCondition("includeCarousel", false))).m146486e(listM123530q3).m146484c(), new C46499t.a("reviewsSheet", b04.INSTANCE.m147550a()).m146485d(C41062e.m123518e(new CompiledCondition("includeSheet", false))).m146486e(listM123530q4).m146484c());
        __tripsReviewCollection = listM123530q5;
        C46499t.a aVar = new C46499t.a("tripsReviewCollection", C46503v.m146498b(a04.INSTANCE.m147011a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160814nc()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160828oc()).m146463b(new C46464b0("ctaLocation")).m146462a())).m146486e(listM123530q5).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m92869a() {
        return __root;
    }
}
