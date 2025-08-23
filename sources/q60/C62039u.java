package q60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import l50.C42997b;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a54;
import md0.ef1;
import md0.gq3;
import md0.n94;
import n50.C53715a;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIExternalRecommendationsSearchResultsSuccessResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0007\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Lq60/u;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__cards", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__carousel", "d", "__clickstreamAnalytics", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q60.u */
/* loaded from: classes16.dex */
public final class C62039u {

    /* renamed from: a */
    @NotNull
    public static final C62039u f246724a = new C62039u();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cards;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carousel;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickstreamAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: f */
    public static final int f246729f;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIExternalRecommendationSearchResultsCard", C41062e.m123518e("TripsUIExternalRestaurantRecommendationCard")).m146496c(C62037s.f246715a.m193406a()).m146494a());
        __cards = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripCarousel", C41062e.m123518e("TripCarousel")).m146496c(C53715a.f215171a.m168375a()).m146494a());
        __carousel = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsUIClickstreamAnalytics", C41062e.m123518e("TripsUIClickstreamAnalytics")).m146496c(C42997b.f171405a.m135618a()).m146494a());
        __clickstreamAnalytics = listM123530q3;
        __root = C41063f.m123530q(new C46499t.a("cards", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(n94.INSTANCE.m154301a())))).m146486e(listM123530q).m146484c(), new C46499t.a("carousel", C46503v.m146498b(gq3.INSTANCE.m150664a())).m146486e(listM123530q2).m146484c(), new C46499t.a("clickstreamAnalytics", a54.INSTANCE.m147094a()).m146486e(listM123530q3).m146484c());
        f246729f = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m193408a() {
        return __root;
    }
}
