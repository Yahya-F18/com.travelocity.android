package p290hg;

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
import ma.CompiledCondition;
import md0.a51;
import md0.ef1;
import md0.hd1;
import md0.i81;
import md0.jb1;
import md0.l91;
import md0.n81;
import md0.p41;
import md0.rs2;
import md0.s31;
import md0.t41;
import md0.wz0;
import md0.x81;
import mq.C52916a0;
import mq.C52930d2;
import mq.C52958k2;
import mq.C52991t;
import mq.C52993t1;
import mq.C52997u1;
import org.jetbrains.annotations.NotNull;
import p750xr.C83621c0;
import p750xr.C83639g2;

/* compiled from: PackagesFlightsInformationResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b$\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0007\u001a\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Lhg/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__title", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__pageTitle", "d", "__brandPolicies", "e", "__banners", PhoneLaunchActivity.TAG, "__messagingCards", "g", "__priceSummary", "h", "__flightsSelectedJourneyDetails", "i", "__freeCancellation", "j", "__separateTicketBanner", "k", "__serverErrorMessaging", "l", "__airlineAmenityGroups", "m", "__amenitiesAction", "n", "__hygieneAmenitiesPresentation", "o", "__placementCard", "p", "__flightsInformationPriceMatchPromise", "q", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hg.b */
/* loaded from: classes13.dex */
public final class C32066b {

    /* renamed from: a */
    @NotNull
    public static final C32066b f120535a = new C32066b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pageTitle;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __brandPolicies;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __banners;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __messagingCards;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceSummary;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsSelectedJourneyDetails;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __freeCancellation;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __separateTicketBanner;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __serverErrorMessaging;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __airlineAmenityGroups;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __amenitiesAction;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __hygieneAmenitiesPresentation;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __placementCard;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsInformationPriceMatchPromise;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("shortMessage", companion.m149368a()).m146484c());
        __title = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("title", C46503v.m146498b(l91.INSTANCE.m153165a())).m146486e(listM123518e).m146484c());
        __pageTitle = listM123518e2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FlightsTextSection", C41062e.m123518e("FlightsTextSection"));
        C52930d2 c52930d2 = C52930d2.f212097a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c52930d2.m166415a()).m146494a());
        __brandPolicies = listM123530q;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("FlightsPlacard", C41063f.m123530q("FlightsBadgePlacard", "FlightsCollapsiblePlacard", "FlightsIconPlacard", "FlightsImagePlacard", "FlightsMarkPlacard", "FlightsTextPlacard"));
        C52993t1 c52993t1 = C52993t1.f212375a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c52993t1.m166478a()).m146494a());
        __banners = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsPlacard", C41063f.m123530q("FlightsBadgePlacard", "FlightsCollapsiblePlacard", "FlightsIconPlacard", "FlightsImagePlacard", "FlightsMarkPlacard", "FlightsTextPlacard")).m146496c(c52993t1.m166478a()).m146494a());
        __messagingCards = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsPriceSummary", C41063f.m123530q("FlightsLoadedPriceSummary", "FlightsLoadingPriceSummary")).m146496c(C52997u1.f212402a.m166482a()).m146494a());
        __priceSummary = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsStandardFareSelectedJourneyDetails", C41062e.m123518e("FlightsStandardFareSelectedJourneyDetails")).m146496c(C83639g2.f344893a.m263577a()).m146494a(), new C46501u.a("FlightsBargainFareSelectedJourneyDetails", C41062e.m123518e("FlightsBargainFareSelectedJourneyDetails")).m146496c(C83621c0.f344814a.m263559a()).m146494a());
        __flightsSelectedJourneyDetails = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsPlacard", C41063f.m123530q("FlightsBadgePlacard", "FlightsCollapsiblePlacard", "FlightsIconPlacard", "FlightsImagePlacard", "FlightsMarkPlacard", "FlightsTextPlacard")).m146496c(c52993t1.m166478a()).m146494a());
        __freeCancellation = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsPlacard", C41063f.m123530q("FlightsBadgePlacard", "FlightsCollapsiblePlacard", "FlightsIconPlacard", "FlightsImagePlacard", "FlightsMarkPlacard", "FlightsTextPlacard")).m146496c(c52993t1.m166478a()).m146494a());
        __separateTicketBanner = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsErrorMessagingPresentation", C41063f.m123530q("FlightsActionableErrorMessaging", "FlightsCriticalErrorMessaging", "FlightsInfoMessagingPresentation", "FlightsNoFlightsFoundMessaging", "FlightsNoFlightsFoundWithFilterMessaging", "FlightsSmartNoFlightsFoundMessaging")).m146496c(C52991t.f212370a.m166476a()).m146494a());
        __serverErrorMessaging = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAirlineAmenityGroup", C41062e.m123518e("FlightsAirlineAmenityGroup")).m146496c(C52916a0.f212030a.m166401a()).m146494a());
        __airlineAmenityGroups = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsTextSection", C41062e.m123518e("FlightsTextSection")).m146496c(c52930d2.m166415a()).m146494a());
        __amenitiesAction = listM123530q10;
        C46499t c46499tM146484c3 = new C46499t.a("airlineAmenityGroups", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(wz0.INSTANCE.m161993a())))).m146486e(listM123530q9).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("disclaimerMessage", C46503v.m146498b(companion.m149368a())).m146484c();
        hd1.Companion companion2 = hd1.INSTANCE;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, new C46499t.a("amenitiesAction", companion2.m151011a()).m146486e(listM123530q10).m146484c());
        __hygieneAmenitiesPresentation = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceDropProtectionPresentation", C41063f.m123530q("FarePriceMatchPromiseSelectableCard", "FlightsMessagingCard", "PriceMatchPromiseToggleableCard")).m146496c(C52958k2.f212229a.m166443a()).m146494a());
        __placementCard = listM123530q12;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("placementCard", rs2.INSTANCE.m156944a()).m146486e(listM123530q12).m146484c());
        __flightsInformationPriceMatchPromise = listM123518e3;
        C46499t c46499tM146484c5 = new C46499t.a("pageTitle", i81.INSTANCE.m151489a()).m146485d(C41062e.m123518e(new CompiledCondition("isQuerySplitEnabled", true))).m146486e(listM123518e2).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("brandPolicies", companion2.m151011a()).m146485d(C41062e.m123518e(new CompiledCondition("isQuerySplitEnabled", true))).m146486e(listM123530q).m146484c();
        n81.Companion companion3 = n81.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c5, c46499tM146484c6, new C46499t.a("banners", C46503v.m146497a(C46503v.m146498b(companion3.m154283a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("messagingCards", C46503v.m146497a(C46503v.m146498b(companion3.m154283a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("priceSummary", x81.INSTANCE.m162168a()).m146485d(C41062e.m123518e(new CompiledCondition("isQuerySplitEnabled", true))).m146486e(listM123530q4).m146484c(), new C46499t.a("flightsSelectedJourneyDetails", C46503v.m146497a(C46503v.m146498b(jb1.INSTANCE.m152074a()))).m146485d(C41062e.m123518e(new CompiledCondition("isQuerySplitEnabled", true))).m146486e(listM123530q5).m146484c(), new C46499t.a("freeCancellation", companion3.m154283a()).m146486e(listM123530q6).m146484c(), new C46499t.a("separateTicketBanner", t41.INSTANCE.m158391a()).m146486e(listM123530q7).m146484c(), new C46499t.a("serverErrorMessaging", s31.INSTANCE.m157109a()).m146485d(C41062e.m123518e(new CompiledCondition("isQuerySplitEnabled", true))).m146486e(listM123530q8).m146484c(), new C46499t.a("hygieneAmenitiesPresentation", p41.INSTANCE.m155404a()).m146485d(C41062e.m123518e(new CompiledCondition("isQuerySplitEnabled", true))).m146486e(listM123530q11).m146484c(), new C46499t.a("flightsInformationPriceMatchPromise", a51.INSTANCE.m147088a()).m146485d(C41062e.m123518e(new CompiledCondition("isQuerySplitEnabled", true))).m146486e(listM123518e3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m94949a() {
        return __root;
    }
}
