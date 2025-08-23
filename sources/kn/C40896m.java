package kn;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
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
import md0.EnumC46996bm;
import md0.a10;
import md0.dl0;
import md0.ef1;
import md0.gf0;
import md0.hl0;
import md0.hw0;
import md0.il0;
import md0.mf0;
import md0.of0;
import md0.qk0;
import md0.qr4;
import md0.tf1;
import md0.uf1;
import md0.v33;
import md0.xm1;
import org.jetbrains.annotations.NotNull;
import p215en.C25223u;
import p215en.C25225v;
import p405le.C43643d;
import p405le.C43657k;

/* compiled from: ExploreGuidesByFiltersQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b*\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0007\u001a\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lkn/m;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__heading", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__thumbnailClickAnalytics", "d", "__image", "e", "__onEGDSImageCard", PhoneLaunchActivity.TAG, "__card", "g", "__onEGDSCardCarouselItem", "h", "__items", "i", "__carousel", "j", "__impression", "k", "__interaction", "l", "__discoverDestinations", "m", "__impression1", "n", "__filters", "o", "__card1", "p", "__guides", "q", "__onExploreGuidesByFilter", "r", "__guidesResponse", "s", "__exploreGuides", "t", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kn.m */
/* loaded from: classes14.dex */
public final class C40896m {

    /* renamed from: a */
    @NotNull
    public static final C40896m f159209a = new C40896m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __thumbnailClickAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSImageCard;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __card;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSCardCarouselItem;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carousel;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impression;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __interaction;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __discoverDestinations;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impression1;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __filters;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __card1;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __guides;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onExploreGuidesByFilter;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __guidesResponse;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __exploreGuides;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: u */
    public static final int f159229u;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DestinationRecommendationHeading", C41062e.m123518e("DestinationRecommendationHeading")).m146496c(C25225v.f90813a.m74894a()).m146494a());
        __heading = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43643d.m137079a()).m146494a());
        __thumbnailClickAnalytics = listM123530q2;
        C46499t c46499tM146484c2 = new C46499t.a(ImageElement.JSON_PROPERTY_ASPECT_RATIO, EnumC46996bm.INSTANCE.m147866a()).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("url", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146484c();
        a10.Companion companion2 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("thumbnailClickAnalytics", companion2.m147017a()).m146486e(listM123530q2).m146484c());
        __image = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("title", companion.m149368a()).m146484c(), new C46499t.a("subTitle", companion.m149368a()).m146484c(), new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, xm1.INSTANCE.m162376a()).m146486e(listM123530q3).m146484c(), new C46499t.a("description", companion.m149368a()).m146484c(), new C46499t.a("id", companion.m149368a()).m146484c());
        __onEGDSImageCard = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSImageCard", C41062e.m123518e("EGDSImageCard")).m146496c(listM123530q4).m146494a());
        __card = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("id", companion.m149368a()).m146484c(), new C46499t.a("card", C46503v.m146498b(dl0.INSTANCE.m148897a())).m146486e(listM123530q5).m146484c());
        __onEGDSCardCarouselItem = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSCardCarouselItem", C41062e.m123518e("EGDSCardCarouselItem")).m146496c(listM123530q6).m146494a());
        __items = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("carouselId", companion.m149368a()).m146484c(), new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(il0.INSTANCE.m151671a())))).m146486e(listM123530q7).m146484c());
        __carousel = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __impression = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __interaction = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("heading", C46503v.m146498b(of0.INSTANCE.m155009a())).m146486e(listM123530q).m146484c(), new C46499t.a("carousel", C46503v.m146498b(hl0.INSTANCE.m151114a())).m146486e(listM123530q8).m146484c(), new C46499t.a("impression", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q9).m146484c(), new C46499t.a("interaction", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q10).m146484c());
        __discoverDestinations = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __impression1 = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicPill", C41062e.m123518e("EGDSBasicPill")).m146496c(C43657k.f174804a.m137093a()).m146494a());
        __filters = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DestinationRecommendationCard", C41062e.m123518e("DestinationRecommendationCard")).m146496c(C25223u.f90796a.m74892a()).m146494a());
        __card1 = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("parentId", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.m149368a())))).m146484c(), new C46499t.a("card", C46503v.m146498b(gf0.INSTANCE.m150488a())).m146486e(listM123530q14).m146484c());
        __guides = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("filters", C46503v.m146497a(C46503v.m146498b(qk0.INSTANCE.m156239a()))).m146486e(listM123530q13).m146484c(), new C46499t.a("guides", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(tf1.INSTANCE.m158556a())))).m146486e(listM123530q15).m146484c());
        __onExploreGuidesByFilter = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ExploreGuidesByFilter", C41062e.m123518e("ExploreGuidesByFilter")).m146496c(listM123530q16).m146494a());
        __guidesResponse = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("impression", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q12).m146484c(), new C46499t.a("guidesResponse", C46503v.m146498b(uf1.INSTANCE.m159134a())).m146486e(listM123530q17).m146484c());
        __exploreGuides = listM123530q18;
        C46499t.a aVar2 = new C46499t.a("discoverDestinations", mf0.INSTANCE.m153823a());
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41063f.m123530q(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160596Y2()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160609Z2()).m146463b(new C46464b0("pageType")).m146462a())).m146486e(listM123530q11).m146484c(), new C46499t.a("exploreGuides", hw0.INSTANCE.m151281a()).m146483b(C41062e.m123518e(new C46491p.a(companion3.m160749j3()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123530q18).m146484c());
        f159229u = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m122648a() {
        return __root;
    }
}
