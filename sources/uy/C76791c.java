package uy;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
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
import md0.a10;
import md0.a23;
import md0.cf1;
import md0.ef1;
import md0.fj0;
import md0.g33;
import md0.ig2;
import md0.k43;
import md0.n32;
import md0.nf3;
import md0.p03;
import md0.r12;
import md0.r33;
import md0.v33;
import md0.z13;
import org.jetbrains.annotations.NotNull;
import p625ty.C74425g3;
import p625ty.C74493s;
import p625ty.C74520w3;

/* compiled from: BottomBarQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b$\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0007\u001a\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Luy/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__price", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__propertyPrice", "d", "__analytics", "e", "__stickyButton", PhoneLaunchActivity.TAG, "__stickyBar", "g", "__displayPrice", "h", "__ratePlans", "i", "__singleUnitOffer", "j", "__onLodgingCategorizedUnit", "k", "__categorizedListings", "l", "__ratePlans1", "m", "__units", "n", "__onGraphQLPair", "o", "__tnlFields", "p", "__propertyOffers", "q", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uy.c */
/* loaded from: classes15.dex */
public final class C76791c {

    /* renamed from: a */
    @NotNull
    public static final C76791c f311534a = new C76791c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __price;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyPrice;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __stickyButton;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __stickyBar;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayPrice;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __ratePlans;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __singleUnitOffer;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onLodgingCategorizedUnit;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __categorizedListings;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __ratePlans1;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __units;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onGraphQLPair;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tnlFields;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyOffers;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: r */
    public static final int f311551r;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("formattedDisplayPrice", companion.m149368a()).m146484c());
        __price = listM123518e;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyPrice", C41062e.m123518e("PropertyPrice")).m146496c(C74425g3.f300703a.m234476a()).m146494a());
        __propertyPrice = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __analytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c(), new C46499t.a("targetRef", g33.INSTANCE.m150313a()).m146484c(), new C46499t.a("analytics", a10.INSTANCE.m147017a()).m146486e(listM123530q2).m146484c());
        __stickyButton = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a(AppsFlyerConstants.PRICE, a23.INSTANCE.m147043a()).m146486e(listM123518e).m146484c(), new C46499t.a("propertyPrice", z13.INSTANCE.m163167a()).m146486e(listM123530q).m146484c(), new C46499t.a("stickyButton", n32.INSTANCE.m154215a()).m146486e(listM123530q3).m146484c());
        __stickyBar = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DisplayPriceSummaryItem", C41062e.m123518e("DisplayPriceSummaryItem")).m146496c(C74493s.f301161a.m234544a()).m146494a());
        __displayPrice = listM123530q5;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("RatePlan", C41062e.m123518e("RatePlan"));
        C74520w3 c74520w3 = C74520w3.f301394a;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c74520w3.m234571a()).m146494a());
        __ratePlans = listM123530q6;
        C46499t c46499tM146484c2 = new C46499t.a("displayPrice", fj0.INSTANCE.m150008a()).m146486e(listM123530q5).m146484c();
        k43.Companion companion2 = k43.INSTANCE;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("ratePlans", C46503v.m146497a(C46503v.m146498b(companion2.m152542a()))).m146486e(listM123530q6).m146484c());
        __singleUnitOffer = listM123530q7;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("unitId", companion.m149368a()).m146484c());
        __onLodgingCategorizedUnit = listM123518e2;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingCategorizedUnit", C41062e.m123518e("LodgingCategorizedUnit")).m146496c(listM123518e2).m146494a());
        __categorizedListings = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("RatePlan", C41062e.m123518e("RatePlan")).m146496c(c74520w3.m234571a()).m146494a());
        __ratePlans1 = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("ratePlans", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m152542a())))).m146486e(listM123530q9).m146484c());
        __units = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a(Element.JSON_PROPERTY_KEY, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __onGraphQLPair = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("GraphQLPair", C41062e.m123518e("GraphQLPair")).m146496c(listM123530q11).m146494a());
        __tnlFields = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("stickyBar", p03.INSTANCE.m155342a()).m146486e(listM123530q4).m146484c(), new C46499t.a("singleUnitOffer", nf3.INSTANCE.m154393a()).m146486e(listM123530q7).m146484c(), new C46499t.a("categorizedListings", C46503v.m146497a(C46503v.m146498b(r12.INSTANCE.m156535a()))).m146486e(listM123530q8).m146484c(), new C46499t.a("units", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(r33.INSTANCE.m156575a())))).m146485d(C41062e.m123518e(new CompiledCondition("includeUnitRatePlans", false))).m146486e(listM123530q10).m146484c(), new C46499t.a("tnlFields", C46503v.m146497a(C46503v.m146498b(cf1.INSTANCE.m148294a()))).m146486e(listM123530q12).m146484c(), new C46499t.a("clickstreamEvents", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C51324wk.INSTANCE.m161773a())))).m146484c());
        __propertyOffers = listM123530q13;
        C46499t.a aVar2 = new C46499t.a("propertyOffers", ig2.INSTANCE.m151610a());
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160546U7()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160588X7()).m146463b(new C46464b0("propertyId")).m146462a(), new C46491p.a(companion3.m160601Y7()).m146463b(new C46464b0("referrer")).m146462a(), new C46491p.a(companion3.m160614Z7()).m146463b(new C46464b0("searchCriteria")).m146462a(), new C46491p.a(companion3.m160642b8()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123530q13).m146484c());
        f311551r = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m240589a() {
        return __root;
    }
}
