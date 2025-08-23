package p623tu;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import lu.C45329e1;
import lu.C45335g;
import lu.C45340h0;
import lu.C45344i0;
import lu.C45348j0;
import lu.C45353k1;
import lu.C45378t;
import lu.C45389w1;
import lu.C45394y0;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.br1;
import md0.dw1;
import md0.ef1;
import md0.es1;
import md0.fw1;
import md0.gt1;
import md0.hk0;
import md0.is1;
import md0.it1;
import md0.mv1;
import md0.ru1;
import md0.v33;
import md0.vw1;
import md0.wr1;
import md0.ww1;
import md0.xu1;
import md0.z93;
import org.jetbrains.annotations.NotNull;
import p493ou.C58365b0;
import p493ou.C58367d;
import su.C69719a;
import su.C69721c;

/* compiled from: InsuranceQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\"\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0007\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Ltu/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__banners", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__badge", "d", "__residencyCard", "e", "__residency", PhoneLaunchActivity.TAG, "__socialProofCard", "g", "__header", "h", "__messageInfo", "i", "__dialogs", "j", "__testimonial", "k", "__contentSections", "l", "__bottomInfo", "m", "__egClickstreamAnalytics", "n", "__views", "o", "__shopInsurtechOffers", "p", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tu.a */
/* loaded from: classes15.dex */
public final class C74135a {

    /* renamed from: a */
    @NotNull
    public static final C74135a f299603a = new C74135a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __banners;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __residencyCard;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __residency;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __socialProofCard;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __messageInfo;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialogs;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __testimonial;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __contentSections;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bottomInfo;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __egClickstreamAnalytics;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __views;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shopInsurtechOffers;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechBanner", C41062e.m123518e("InsurtechBanner")).m146496c(C45335g.f182137a.m143112a()).m146494a());
        __banners = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBadge", C41063f.m123530q("EGDSBadgeNotification", "EGDSLoyaltyBadge", "EGDSProgramBadge", "EGDSStandardBadge")).m146496c(C69719a.f279343a.m217696a()).m146494a());
        __badge = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechMessagingCard", C41062e.m123518e("InsurtechMessagingCard")).m146496c(C69721c.f279347a.m217698a()).m146494a());
        __residencyCard = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechResidencyModule", C41062e.m123518e("InsurtechResidencyModule")).m146496c(C45394y0.f182382a.m143171a()).m146494a());
        __residency = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechStandardMessagingCard", C41062e.m123518e("InsurtechStandardMessagingCard")).m146496c(C45344i0.f182169a.m143121a()).m146494a());
        __socialProofCard = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechModuleHeading", C41062e.m123518e("InsurtechModuleHeading")).m146496c(C45348j0.f182187a.m143125a()).m146494a());
        __header = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechConstantInfo", C41062e.m123518e("InsurtechConstantInfo")).m146496c(C45340h0.f182156a.m143117a()).m146494a());
        __messageInfo = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechDialog", C41062e.m123518e("InsurtechDialog")).m146496c(C45378t.f182306a.m143155a()).m146494a());
        __dialogs = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechTestimonial", C41062e.m123518e("InsurtechTestimonial")).m146496c(C45389w1.f182366a.m143166a()).m146494a());
        __testimonial = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechSection", C41062e.m123518e("InsurtechSection")).m146496c(C45329e1.f182115a.m143106a()).m146494a());
        __contentSections = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechShoppingModuleBottomInfo", C41062e.m123518e("InsurtechShoppingModuleBottomInfo")).m146496c(C45353k1.f182207a.m143130a()).m146494a());
        __bottomInfo = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechClickstreamAnalyticsData", C41062e.m123518e("InsurtechClickstreamAnalyticsData")).m146496c(C58367d.f232234a.m182635a()).m146494a());
        __egClickstreamAnalytics = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("InsurtechViewModule", C41063f.m123530q("InsurtechNudgeAcceptanceView", "InsurtechNudgeRejectedCollapsedView", "InsurtechNudgeRejectedView")).m146496c(C58365b0.f232224a.m182633a()).m146494a());
        __views = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("banners", C46503v.m146497a(C46503v.m146498b(br1.INSTANCE.m147952a()))).m146486e(listM123530q).m146484c(), new C46499t.a("badge", hk0.INSTANCE.m151098a()).m146486e(listM123530q2).m146484c(), new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("residencyCard", gt1.INSTANCE.m150711a()).m146486e(listM123530q3).m146484c(), new C46499t.a("residency", ru1.INSTANCE.m156978a()).m146486e(listM123530q4).m146484c(), new C46499t.a("socialProofCard", dw1.INSTANCE.m149096a()).m146486e(listM123530q5).m146484c(), new C46499t.a("header", it1.INSTANCE.m151779a()).m146486e(listM123530q6).m146484c(), new C46499t.a("messageInfo", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(es1.INSTANCE.m149572a())))).m146486e(listM123530q7).m146484c(), new C46499t.a("dialogs", C46503v.m146497a(C46503v.m146498b(is1.INSTANCE.m151769a()))).m146486e(listM123530q8).m146484c(), new C46499t.a("testimonial", fw1.INSTANCE.m150194a()).m146486e(listM123530q9).m146484c(), new C46499t.a("contentSections", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(xu1.INSTANCE.m162495a())))).m146486e(listM123530q10).m146484c(), new C46499t.a("bottomInfo", mv1.INSTANCE.m154092a()).m146486e(listM123530q11).m146484c(), new C46499t.a("egClickstreamAnalytics", C46503v.m146497a(C46503v.m146498b(wr1.INSTANCE.m161881a()))).m146486e(listM123530q12).m146484c(), new C46499t.a("viewId", vw1.INSTANCE.m161427a()).m146484c(), new C46499t.a("views", C46503v.m146497a(C46503v.m146498b(ww1.INSTANCE.m161957a()))).m146486e(listM123530q13).m146484c());
        __shopInsurtechOffers = listM123530q14;
        C46499t.a aVar = new C46499t.a("shopInsurtechOffers", C46503v.m146498b(z93.INSTANCE.m163288a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160853q9()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160867r9()).m146463b(C41077t.m123594n(TuplesKt.m122991a("insurtechClientId", new C46464b0("insurtechClientId")), TuplesKt.m122991a("residencyDetails", new C46464b0("residencyDetails")), TuplesKt.m122991a("residencyState", new C46464b0("residencyState")), TuplesKt.m122991a("sessionIdentifier", new C46464b0("sessionId")))).m146462a())).m146486e(listM123530q14).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m233762a() {
        return __root;
    }
}
