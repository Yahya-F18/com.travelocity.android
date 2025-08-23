package m00;

import b00.C5814b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import l00.C42569e;
import l00.C42570f;
import l00.C42572h;
import l00.C42573i;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.bl0;
import md0.cf1;
import md0.e63;
import md0.ef1;
import md0.f63;
import md0.rw2;
import md0.sf1;
import md0.sw2;
import md0.v33;
import md0.xy2;
import md0.zp0;
import md0.zq4;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;
import se.C68596z6;

/* compiled from: AndroidProductDetailPageReviewsOverviewComponentQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b(\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0007\u001a\u0004\b*\u0010+¨\u0006-"}, m122960d2 = {"Lm00/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__category", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__superlative", "d", "__heading", "e", "__images", PhoneLaunchActivity.TAG, "__impressionAnalytics", "g", "__noResultsMessage", "h", "__overallRating", "i", "__primaryDisclaimer", "j", "__sectionHeading", "k", "__seeAllReviewsButton", "l", "__heading1", "m", "__items", "n", "__nextButton", "o", "__previousButton", "p", "__carousel", "q", "__tnlFields", "r", "__reviewsOverview", "s", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m00.a */
/* loaded from: classes15.dex */
public final class C45726a {

    /* renamed from: a */
    @NotNull
    public static final C45726a f183611a = new C45726a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __category;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __superlative;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __images;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __noResultsMessage;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __overallRating;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primaryDisclaimer;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sectionHeading;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seeAllReviewsButton;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading1;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __nextButton;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __previousButton;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __carousel;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tnlFields;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewsOverview;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: t */
    public static final int f183630t;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ReviewsCategorySection", C41062e.m123518e("ReviewsCategorySection")).m146496c(C42570f.f169724a.m134154a()).m146494a());
        __category = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText"));
        C68596z6 c68596z6 = C68596z6.f274936a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c68596z6.m214504a()).m146494a());
        __superlative = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(c68596z6.m214504a()).m146494a());
        __heading = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("GuestImages", C41062e.m123518e("GuestImages")).m146496c(C5814b.f30733a.m26296a()).m146494a());
        __images = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __impressionAnalytics = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(c68596z6.m214504a()).m146494a());
        __noResultsMessage = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(c68596z6.m214504a()).m146494a());
        __overallRating = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductTextInfoSection", C41062e.m123518e("ProductTextInfoSection")).m146496c(C42569e.f169717a.m134153a()).m146494a());
        __primaryDisclaimer = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(c68596z6.m214504a()).m146494a());
        __sectionHeading = listM123530q9;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("UISecondaryButton", C41062e.m123518e("UISecondaryButton"));
        C42573i c42573i = C42573i.f169747a;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c42573i.m134157a()).m146494a());
        __seeAllReviewsButton = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(c68596z6.m214504a()).m146494a());
        __heading1 = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ReviewsCarouselCard", C41062e.m123518e("ReviewsCarouselCard")).m146496c(C42572h.f169739a.m134156a()).m146494a());
        __items = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UISecondaryButton", C41062e.m123518e("UISecondaryButton")).m146496c(c42573i.m134157a()).m146494a());
        __nextButton = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UISecondaryButton", C41062e.m123518e("UISecondaryButton")).m146496c(c42573i.m134157a()).m146494a());
        __previousButton = listM123530q14;
        zp0.Companion companion2 = zp0.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a("heading", companion2.m163516a()).m146486e(listM123530q11).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("items", C46503v.m146497a(C46503v.m146498b(sw2.INSTANCE.m158239a()))).m146486e(listM123530q12).m146484c();
        bl0.Companion companion3 = bl0.INSTANCE;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, new C46499t.a("nextButton", companion3.m147853a()).m146486e(listM123530q13).m146484c(), new C46499t.a("previousButton", companion3.m147853a()).m146486e(listM123530q14).m146484c());
        __carousel = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a(Element.JSON_PROPERTY_KEY, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __tnlFields = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("category", e63.INSTANCE.m149257a()).m146486e(listM123530q).m146484c(), new C46499t.a("secondaryDisclaimer", companion.m149368a()).m146484c(), new C46499t.a("superlative", companion2.m163516a()).m146486e(listM123530q2).m146484c(), new C46499t.a("heading", companion2.m163516a()).m146486e(listM123530q3).m146484c(), new C46499t.a("images", sf1.INSTANCE.m157963a()).m146486e(listM123530q4).m146484c(), new C46499t.a("impressionAnalytics", a10.INSTANCE.m147017a()).m146486e(listM123530q5).m146484c(), new C46499t.a("noResultsMessage", companion2.m163516a()).m146486e(listM123530q6).m146484c(), new C46499t.a("overallRating", C46503v.m146497a(C46503v.m146498b(companion2.m163516a()))).m146486e(listM123530q7).m146484c(), new C46499t.a("primaryDisclaimer", xy2.INSTANCE.m162555a()).m146486e(listM123530q8).m146484c(), new C46499t.a("sectionHeading", companion2.m163516a()).m146486e(listM123530q9).m146484c(), new C46499t.a("seeAllReviewsButton", zq4.INSTANCE.m163540a()).m146486e(listM123530q10).m146484c(), new C46499t.a("carousel", rw2.INSTANCE.m157006a()).m146486e(listM123530q15).m146484c(), new C46499t.a("tnlFields", C46503v.m146497a(C46503v.m146498b(cf1.INSTANCE.m148294a()))).m146486e(listM123530q16).m146484c());
        __reviewsOverview = listM123530q17;
        C46499t.a aVar3 = new C46499t.a("reviewsOverview", f63.INSTANCE.m149811a());
        v33.Companion companion4 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar3.m146483b(C41063f.m123530q(new C46491p.a(companion4.m160713g9()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion4.m160727h9()).m146463b(new C46464b0("productIdentifier")).m146462a())).m146486e(listM123530q17).m146484c());
        f183630t = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m144073a() {
        return __root;
    }
}
