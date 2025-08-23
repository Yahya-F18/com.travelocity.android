package p384ko;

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
import md0.ci0;
import md0.ef1;
import md0.k04;
import md0.ky2;
import md0.mh0;
import md0.oh0;
import md0.pi0;
import md0.sh0;
import md0.tq4;
import md0.z13;
import md0.zi0;
import org.jetbrains.annotations.NotNull;
import p288he.C31924o0;
import p288he.C31936r0;
import p625ty.C74425g3;
import t30.C71480h4;

/* compiled from: DiscoveryCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b&\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0007\u001a\u0004\b(\u0010)¨\u0006+"}, m122960d2 = {"Lko/v;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__heading", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__media", "d", "__badges", "e", "__detailsList", PhoneLaunchActivity.TAG, "__rating", "g", "__legacyPrice", "h", "__tripSaveItem", "i", "__impression", "j", "__render", "k", "__cardAction", "l", "__starRating", "m", "__uniqueness", "n", "__onGenericDiscoveryCard", "o", "__onDemandSurgeCard", "p", "__onEGDSImageLinkCard", "q", "__onGenericDismissibleDiscoveryCard", "r", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ko.v */
/* loaded from: classes14.dex */
public final class C41005v {

    /* renamed from: a */
    @NotNull
    public static final C41005v f159718a = new C41005v();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __media;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badges;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __detailsList;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rating;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __legacyPrice;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripSaveItem;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impression;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __render;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardAction;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __starRating;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __uniqueness;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onGenericDiscoveryCard;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onDemandSurgeCard;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onEGDSImageLinkCard;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onGenericDismissibleDiscoveryCard;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DiscoveryHeading", C41062e.m123518e("DiscoveryHeading")).m146496c(C40967e0.f159549a.m122822a()).m146494a());
        __heading = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DiscoveryCardMedia", C41063f.m123530q("DiscoveryMediaItem", "DiscoveryMediaGallery")).m146496c(C41003u.f159711a.m122858a()).m146494a());
        __media = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DiscoveryCardBadges", C41062e.m123518e("DiscoveryCardBadges")).m146496c(C41001t.f159700a.m122856a()).m146494a());
        __badges = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DiscoveryDetailsList", C41063f.m123530q("EGDSBulletedList", "EGDSOrderedList", "EGDSTextIconList", "EGDSUnorderedList", "EGDSPlainText", "EnrichedDetailsList", "EGDSSpannableList")).m146496c(C40955a0.f159482a.m122810a()).m146494a());
        __detailsList = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ProductRatingSummary", C41062e.m123518e("ProductRatingSummary")).m146496c(C41002t0.f159705a.m122857a()).m146494a());
        __rating = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyPrice", C41062e.m123518e("PropertyPrice")).m146496c(C74425g3.f300703a.m234476a()).m146494a());
        __legacyPrice = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsSaveItem", C41062e.m123518e("TripsSaveItem")).m146496c(C71480h4.f286462a.m223365a()).m146494a());
        __tripSaveItem = listM123530q7;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C41007w c41007w = C41007w.f159740a;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c41007w.m122862a()).m146494a());
        __impression = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c41007w.m122862a()).m146494a());
        __render = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UILinkAction", C41062e.m123518e("UILinkAction")).m146496c(C40956a1.f159500a.m122811a()).m146494a());
        __cardAction = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSIconRating", C41062e.m123518e("EGDSIconRating")).m146496c(C31924o0.f119984a.m94611a()).m146494a());
        __starRating = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DiscoveryProductUniqueness", C41062e.m123518e("DiscoveryProductUniqueness")).m146496c(C41000s0.f159697a.m122855a()).m146494a());
        __uniqueness = listM123530q12;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("id", companion.m149368a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("heading", ci0.INSTANCE.m148332a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("media", oh0.INSTANCE.m155038a()).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("badges", mh0.INSTANCE.m153852a()).m146486e(listM123530q3).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("detailsList", sh0.INSTANCE.m157999a()).m146486e(listM123530q4).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("rating", ky2.INSTANCE.m152983a()).m146486e(listM123530q5).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("legacyPrice", z13.INSTANCE.m163167a()).m146486e(listM123530q6).m146484c();
        C46499t c46499tM146484c10 = new C46499t.a("tripSaveItem", k04.INSTANCE.m152472a()).m146486e(listM123530q7).m146484c();
        a10.Companion companion2 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, c46499tM146484c10, new C46499t.a("impression", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q8).m146484c(), new C46499t.a("render", companion2.m147017a()).m146486e(listM123530q9).m146484c(), new C46499t.a("cardAction", C46503v.m146498b(tq4.INSTANCE.m158733a())).m146486e(listM123530q10).m146484c(), new C46499t.a("starRating", zi0.INSTANCE.m163407a()).m146486e(listM123530q11).m146484c(), new C46499t.a("uniqueness", pi0.INSTANCE.m155657a()).m146486e(listM123530q12).m146484c());
        __onGenericDiscoveryCard = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DemandSurgeCard", C41062e.m123518e("DemandSurgeCard")).m146496c(C40969f.f159554a.m122824a()).m146494a());
        __onDemandSurgeCard = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSImageLinkCard", C41062e.m123518e("EGDSImageLinkCard")).m146496c(C31936r0.f120026a.m94623a()).m146494a());
        __onEGDSImageLinkCard = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("GenericDismissibleDiscoveryCard", C41062e.m123518e("GenericDismissibleDiscoveryCard")).m146496c(C40971f1.f159564a.m122826a()).m146494a());
        __onGenericDismissibleDiscoveryCard = listM123530q16;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("GenericDiscoveryCard", C41062e.m123518e("GenericDiscoveryCard")).m146496c(listM123530q13).m146494a(), new C46501u.a("DemandSurgeCard", C41062e.m123518e("DemandSurgeCard")).m146496c(listM123530q14).m146494a(), new C46501u.a("EGDSImageLinkCard", C41062e.m123518e("EGDSImageLinkCard")).m146496c(listM123530q15).m146494a(), new C46501u.a("GenericDismissibleDiscoveryCard", C41062e.m123518e("GenericDismissibleDiscoveryCard")).m146496c(listM123530q16).m146494a());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m122860a() {
        return __root;
    }
}
