package p416lw;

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
import md0.ah2;
import md0.ef1;
import md0.eh2;
import md0.gh2;
import md0.vp0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OffersRecommendationCarouselSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Llw/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__cards", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__container", "d", "__heading", "e", "__impression", PhoneLaunchActivity.TAG, "__moreOffers", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lw.c */
/* loaded from: classes15.dex */
public final class C45468c {

    /* renamed from: a */
    @NotNull
    public static final C45468c f182668a = new C45468c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cards;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __container;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impression;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __moreOffers;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("OffersRecommendationCard", C41062e.m123518e("OffersRecommendationCard")).m146496c(C45466a.f182635a.m143293a()).m146494a());
        __cards = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("OffersRecommendationContainer", C41062e.m123518e("EGDSCarousel")).m146496c(C45470e.f182678a.m143297a()).m146494a());
        __container = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("OffersRecommendationHeading", C41062e.m123518e("OffersRecommendationHeading")).m146496c(C45471f.f182683a.m143298a()).m146494a());
        __heading = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C45469d.f182675a.m143296a()).m146494a());
        __impression = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardLink", C41062e.m123518e("EGDSStandardLink")).m146496c(C45473h.f182688a.m143300a()).m146494a());
        __moreOffers = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("cards", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ah2.INSTANCE.m147251a())))).m146486e(listM123530q).m146484c(), new C46499t.a("container", eh2.INSTANCE.m149414a()).m146486e(listM123530q2).m146484c(), new C46499t.a("heading", gh2.INSTANCE.m150525a()).m146486e(listM123530q3).m146484c(), new C46499t.a("impression", a10.INSTANCE.m147017a()).m146486e(listM123530q4).m146484c(), new C46499t.a("moreOffers", vp0.INSTANCE.m161314a()).m146486e(listM123530q5).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m143295a() {
        return __root;
    }
}
