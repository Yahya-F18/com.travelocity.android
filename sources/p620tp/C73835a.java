package p620tp;

import aq.C5069a;
import bs.C6935b;
import bs.C6964p0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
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
import md0.a61;
import md0.da1;
import md0.eb1;
import md0.ef1;
import md0.f21;
import md0.g01;
import md0.m81;
import md0.nk0;
import md0.oc1;
import md0.ra1;
import md0.rq4;
import md0.s31;
import md0.sd1;
import md0.ua1;
import md0.v33;
import md0.y91;
import np.C55802g0;
import np.C55824z;
import org.jetbrains.annotations.NotNull;
import p602sp.C69513b;
import p602sp.C69514c;
import p602sp.C69516e;
import p602sp.C69517f;
import p602sp.C69519h;

/* compiled from: FlightsSeatAncillaryDetailsLoadedQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b$\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0007\u001a\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Ltp/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__flightsJourneyPills", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__journeySeatMapCabinSections", "d", "__legendButton", "e", "__travelerTabs", PhoneLaunchActivity.TAG, "__content", "g", "__egcsDisplayAnalytics", "h", "__errorMessage", "i", "__footer", "j", "__seatAccessibilityMessages", "k", "__seatUnselectionErrorMessage", "l", "__seatSelectionErrorMessage", "m", "__seatSelectionToastMessages", "n", "__onFlightsSeatDetailsLoaded", "o", "__seatSelection", "p", "__flightsAncillary", "q", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tp.a */
/* loaded from: classes14.dex */
public final class C73835a {

    /* renamed from: a */
    @NotNull
    public static final C73835a f298302a = new C73835a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsJourneyPills;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeySeatMapCabinSections;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __legendButton;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelerTabs;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __egcsDisplayAnalytics;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorMessage;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footer;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatAccessibilityMessages;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatUnselectionErrorMessage;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatSelectionErrorMessage;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatSelectionToastMessages;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsSeatDetailsLoaded;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatSelection;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsAncillary;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: r */
    public static final int f298319r;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsPill", C41062e.m123518e("FlightsPill")).m146496c(C55802g0.f221253a.m174074a()).m146494a());
        __flightsJourneyPills = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneySeatAncillaryCabinSuccess", C41062e.m123518e("FlightsJourneySeatAncillaryCabinSuccess")).m146496c(C69514c.f278610a.m217132a()).m146494a(), new C46501u.a("FlightsJourneySeatCabinFailure", C41062e.m123518e("FlightsJourneySeatCabinFailure")).m146496c(C69513b.f278606a.m217131a()).m146494a());
        __journeySeatMapCabinSections = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UIFloatingActionButton", C41063f.m123530q("UIFlightFloatingActionButton", "UIPrimaryFloatingActionButton", "UISecondaryFloatingActionButton")).m146496c(C6964p0.f36378a.m29782a()).m146494a());
        __legendButton = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsTravelerTabs", C41062e.m123518e("FlightsTravelerTabs")).m146496c(C69519h.f278644a.m217137a()).m146494a());
        __travelerTabs = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("flightsJourneyPills", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(m81.INSTANCE.m153730a())))).m146486e(listM123530q).m146484c(), new C46499t.a("journeySeatMapCabinSections", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(a61.INSTANCE.m147100a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("legendButton", C46503v.m146498b(rq4.INSTANCE.m156920a())).m146486e(listM123530q3).m146484c(), new C46499t.a("onLoadAccessibilityMessage", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("seatCellTravelerLabel", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c(), new C46499t.a("travelerTabs", sd1.INSTANCE.m157246a()).m146486e(listM123530q4).m146484c());
        __content = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsClickStreamAnalytics", C41062e.m123518e("FlightsClickStreamAnalytics")).m146496c(C55824z.f221392a.m174096a()).m146494a());
        __egcsDisplayAnalytics = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsErrorMessagingPresentation", C41063f.m123530q("FlightsActionableErrorMessaging", "FlightsCriticalErrorMessaging", "FlightsInfoMessagingPresentation", "FlightsNoFlightsFoundMessaging", "FlightsNoFlightsFoundWithFilterMessaging", "FlightsSmartNoFlightsFoundMessaging")).m146496c(C5069a.f27524a.m23991a()).m146494a());
        __errorMessage = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSeatFooter", C41062e.m123518e("FlightsSeatFooter")).m146496c(C69517f.f278631a.m217135a()).m146494a());
        __footer = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSeatAccessibilityMessages", C41062e.m123518e("FlightsSeatAccessibilityMessages")).m146496c(C69516e.f278626a.m217134a()).m146494a());
        __seatAccessibilityMessages = listM123530q9;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSBasicLocalizedText", C41062e.m123518e("EGDSBasicLocalizedText"));
        C6935b c6935b = C6935b.f36249a;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c6935b.m29753a()).m146494a());
        __seatUnselectionErrorMessage = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicLocalizedText", C41062e.m123518e("EGDSBasicLocalizedText")).m146496c(c6935b.m29753a()).m146494a());
        __seatSelectionErrorMessage = listM123530q11;
        nk0.Companion companion2 = nk0.INSTANCE;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("seatUnselectionErrorMessage", C46503v.m146498b(companion2.m154451a())).m146486e(listM123530q10).m146484c(), new C46499t.a("seatSelectionErrorMessage", C46503v.m146498b(companion2.m154451a())).m146486e(listM123530q11).m146484c());
        __seatSelectionToastMessages = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("content", C46503v.m146498b(ra1.INSTANCE.m156686a())).m146486e(listM123530q5).m146484c(), new C46499t.a("egcsDisplayAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(f21.INSTANCE.m149733a())))).m146486e(listM123530q6).m146484c(), new C46499t.a("errorIdentifier", oc1.INSTANCE.m154971a()).m146484c(), new C46499t.a("errorMessage", s31.INSTANCE.m157109a()).m146486e(listM123530q7).m146484c(), new C46499t.a("footer", C46503v.m146498b(ua1.INSTANCE.m159053a())).m146486e(listM123530q8).m146484c(), new C46499t.a("seatAccessibilityMessages", C46503v.m146498b(y91.INSTANCE.m162720a())).m146486e(listM123530q9).m146484c(), new C46499t.a("seatSelectionToastMessages", eb1.INSTANCE.m149312a()).m146486e(listM123530q12).m146484c(), new C46499t.a("offerIdentifier", companion.m149368a()).m146484c());
        __onFlightsSeatDetailsLoaded = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSeatDetailsLoaded", C41062e.m123518e("FlightsSeatDetailsLoaded")).m146496c(listM123530q13).m146494a());
        __seatSelection = listM123530q14;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("seatSelection", da1.INSTANCE.m148761a()).m146486e(listM123530q14).m146484c());
        __flightsAncillary = listM123518e;
        C46499t.a aVar2 = new C46499t.a("flightsAncillary", C46503v.m146498b(g01.INSTANCE.m150252a()));
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160903u3()).m146463b(new C46464b0("ancillaryCriteria")).m146462a(), new C46491p.a(companion3.m160917v3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160931w3()).m146463b(new C46464b0("queryState")).m146462a(), new C46491p.a(companion3.m160945x3()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123518e).m146484c());
        f298319r = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m232910a() {
        return __root;
    }
}
