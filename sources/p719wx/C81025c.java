package p719wx;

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
import md0.ef1;
import md0.gu2;
import md0.kt2;
import md0.np1;
import md0.v33;
import md0.ys2;
import org.jetbrains.annotations.NotNull;
import p791yx.C86327a;
import sx.C70157g0;

/* compiled from: PriceInsightSubscriptionsQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lwx/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__elements", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__items", "d", "__priceInsightsTrackingCarousel", "e", "__priceInsights", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wx.c */
/* loaded from: classes15.dex */
public final class C81025c {

    /* renamed from: a */
    @NotNull
    public static final C81025c f334705a = new C81025c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __elements;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceInsightsTrackingCarousel;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceInsights;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("PriceInsightsCarouselTrackingCard", C41062e.m123518e("PriceInsightsCarouselTrackingCard"));
        C70157g0 c70157g0 = C70157g0.f280815a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c70157g0.m218866a()).m146494a());
        __elements = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DealsTrackingCard", C41062e.m123518e("DealsTrackingCard")).m146496c(C86327a.f356241a.m270962a()).m146494a(), new C46501u.a("PriceInsightsCarouselTrackingCard", C41062e.m123518e("PriceInsightsCarouselTrackingCard")).m146496c(c70157g0.m218866a()).m146494a());
        __items = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("heading", companion.m149368a()).m146484c(), new C46499t.a("elements", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(kt2.INSTANCE.m152894a())))).m146486e(listM123530q).m146484c(), new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(np1.INSTANCE.m154541a())))).m146486e(listM123530q2).m146484c());
        __priceInsightsTrackingCarousel = listM123530q3;
        C46499t.a aVar2 = new C46499t.a("priceInsightsTrackingCarousel", gu2.INSTANCE.m150729a());
        ys2.Companion companion2 = ys2.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(aVar2.m146483b(C41062e.m123518e(new C46491p.a(companion2.m163020d()).m146463b(new C46464b0("trackingCardTypes")).m146462a())).m146486e(listM123530q3).m146484c());
        __priceInsights = listM123518e;
        __root = C41062e.m123518e(new C46499t.a("priceInsights", companion2.m163017a()).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160837p7()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m256277a() {
        return __root;
    }
}
