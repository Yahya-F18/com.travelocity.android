package p161cs;

import bs.C6933a;
import bs.C6935b;
import bs.C6964p0;
import bs.C6968r0;
import bs.C6970s0;
import bs.C6971t;
import bs.C6972u;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fr.C27910e;
import io.ably.lib.transport.Defaults;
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
import md0.c01;
import md0.da1;
import md0.ea1;
import md0.eb1;
import md0.ef1;
import md0.g01;
import md0.gb1;
import md0.h01;
import md0.j71;
import md0.nk0;
import md0.rq4;
import md0.v33;
import md0.xk0;
import md0.z51;
import md0.z91;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidSeatMapDetailsLoadedQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b0\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0007\u001a\u0004\b2\u00103¨\u00065"}, m122960d2 = {"Lcs/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__travelerInfo", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__journeySelectionDropDown", "d", "__legendButton", "e", "__journeySeatContent", PhoneLaunchActivity.TAG, "__onFlightsJourneySeatAncillaryCabinSuccess", "g", "__errorMessage", "h", "__onFlightsJourneySeatAncillaryCabinFailure", "i", "__journeySeatMapCabinSections", "j", "__content", "k", "__flightsAncillaryDialog", "l", "__seatSelectionErrorMessage", "m", "__seatSelectionForTripMessage", "n", "__seatUnselectionErrorMessage", "o", "__seatUnselectionSuccessMessage", "p", "__selectSeatForNextTravelerMessage", "q", "__onFlightsSeatSelectionToastMessages", "r", "__seatSelectionToastMessages", "s", "__footer", "t", "__onFlightsSeatAncillaryDetailsLoaded", "u", "__seatAncillaryDetails", Defaults.ABLY_VERSION_PARAM, "__flightsAncillary", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cs.b */
/* loaded from: classes14.dex */
public final class C20585b {

    /* renamed from: a */
    @NotNull
    public static final C20585b f70921a = new C20585b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelerInfo;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeySelectionDropDown;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __legendButton;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeySeatContent;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsJourneySeatAncillaryCabinSuccess;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorMessage;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsJourneySeatAncillaryCabinFailure;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeySeatMapCabinSections;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsAncillaryDialog;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatSelectionErrorMessage;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatSelectionForTripMessage;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatUnselectionErrorMessage;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatUnselectionSuccessMessage;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectSeatForNextTravelerMessage;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsSeatSelectionToastMessages;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatSelectionToastMessages;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footer;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsSeatAncillaryDetailsLoaded;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatAncillaryDetails;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsAncillary;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: x */
    public static final int f70944x;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicTabs", C41062e.m123518e("EGDSBasicTabs")).m146496c(C6933a.f36240a.m29751a()).m146494a());
        __travelerInfo = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAncillarySelect", C41062e.m123518e("FlightsAncillarySelect")).m146496c(C27910e.f103303a.m83101a()).m146494a());
        __journeySelectionDropDown = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UIFloatingActionButton", C41063f.m123530q("UIFlightFloatingActionButton", "UIPrimaryFloatingActionButton", "UISecondaryFloatingActionButton")).m146496c(C6964p0.f36378a.m29782a()).m146494a());
        __legendButton = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneySeatContent", C41062e.m123518e("FlightsJourneySeatContent")).m146496c(C6971t.f36412a.m29789a()).m146494a());
        __journeySeatContent = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("journeySeatContent", C46503v.m146498b(z51.INSTANCE.m163234a())).m146486e(listM123530q4).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __onFlightsJourneySeatAncillaryCabinSuccess = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsMessagingCardPlacard", C41062e.m123518e("FlightsMessagingCardPlacard")).m146496c(C6970s0.f36407a.m29788a()).m146494a());
        __errorMessage = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("errorMessage", C46503v.m146498b(j71.INSTANCE.m152014a())).m146486e(listM123530q6).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __onFlightsJourneySeatAncillaryCabinFailure = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneySeatAncillaryCabinSuccess", C41062e.m123518e("FlightsJourneySeatAncillaryCabinSuccess")).m146496c(listM123530q5).m146494a(), new C46501u.a("FlightsJourneySeatAncillaryCabinFailure", C41062e.m123518e("FlightsJourneySeatAncillaryCabinFailure")).m146496c(listM123530q7).m146494a());
        __journeySeatMapCabinSections = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("travelerInfo", xk0.INSTANCE.m162345a()).m146486e(listM123530q).m146484c(), new C46499t.a("journeySelectionDropDown", C46503v.m146498b(h01.INSTANCE.m150815a())).m146486e(listM123530q2).m146484c(), new C46499t.a("legendButton", C46503v.m146498b(rq4.INSTANCE.m156920a())).m146486e(listM123530q3).m146484c(), new C46499t.a("journeySeatMapCabinSections", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(a61.INSTANCE.m147100a())))).m146486e(listM123530q8).m146484c());
        __content = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAncillaryDetailsDialog", C41062e.m123518e("FlightsAncillaryDetailsDialog")).m146496c(C6968r0.f36397a.m29786a()).m146494a());
        __flightsAncillaryDialog = listM123530q10;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSBasicLocalizedText", C41062e.m123518e("EGDSBasicLocalizedText"));
        C6935b c6935b = C6935b.f36249a;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c6935b.m29753a()).m146494a());
        __seatSelectionErrorMessage = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicLocalizedText", C41062e.m123518e("EGDSBasicLocalizedText")).m146496c(c6935b.m29753a()).m146494a());
        __seatSelectionForTripMessage = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicLocalizedText", C41062e.m123518e("EGDSBasicLocalizedText")).m146496c(c6935b.m29753a()).m146494a());
        __seatUnselectionErrorMessage = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicLocalizedText", C41062e.m123518e("EGDSBasicLocalizedText")).m146496c(c6935b.m29753a()).m146494a());
        __seatUnselectionSuccessMessage = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicLocalizedText", C41062e.m123518e("EGDSBasicLocalizedText")).m146496c(c6935b.m29753a()).m146494a());
        __selectSeatForNextTravelerMessage = listM123530q15;
        nk0.Companion companion2 = nk0.INSTANCE;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("seatSelectionErrorMessage", C46503v.m146498b(companion2.m154451a())).m146486e(listM123530q11).m146484c(), new C46499t.a("seatSelectionForTripMessage", C46503v.m146498b(companion2.m154451a())).m146486e(listM123530q12).m146484c(), new C46499t.a("seatUnselectionErrorMessage", C46503v.m146498b(companion2.m154451a())).m146486e(listM123530q13).m146484c(), new C46499t.a("seatUnselectionSuccessMessage", companion2.m154451a()).m146486e(listM123530q14).m146484c(), new C46499t.a("selectSeatForNextTravelerMessage", C46503v.m146498b(companion2.m154451a())).m146486e(listM123530q15).m146484c());
        __onFlightsSeatSelectionToastMessages = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSeatSelectionToastMessages", C41062e.m123518e("FlightsSeatSelectionToastMessages")).m146496c(listM123530q16).m146494a());
        __seatSelectionToastMessages = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSeatAncillaryFooter", C41062e.m123518e("FlightsSeatAncillaryFooter")).m146496c(C6972u.f36427a.m29790a()).m146494a());
        __footer = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("offerIdentifier", companion.m149368a()).m146484c(), new C46499t.a("flightsExperience", C46503v.m146498b(gb1.INSTANCE.m150435a())).m146484c(), new C46499t.a("content", C46503v.m146498b(z91.INSTANCE.m163284a())).m146486e(listM123530q9).m146484c(), new C46499t.a("flightsAncillaryDialog", C46503v.m146498b(c01.INSTANCE.m148072a())).m146486e(listM123530q10).m146484c(), new C46499t.a("seatSelectionToastMessages", eb1.INSTANCE.m149312a()).m146486e(listM123530q17).m146484c(), new C46499t.a("footer", C46503v.m146498b(ea1.INSTANCE.m149300a())).m146486e(listM123530q18).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __onFlightsSeatAncillaryDetailsLoaded = listM123530q19;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSeatAncillaryDetailsLoaded", C41062e.m123518e("FlightsSeatAncillaryDetailsLoaded")).m146496c(listM123530q19).m146494a());
        __seatAncillaryDetails = listM123530q20;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a("seatAncillaryDetails", da1.INSTANCE.m148761a()).m146486e(listM123530q20).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __flightsAncillary = listM123530q21;
        C46499t.a aVar2 = new C46499t.a("flightsAncillary", C46503v.m146498b(g01.INSTANCE.m150252a()));
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160903u3()).m146463b(new C46464b0("ancillaryCriteria")).m146462a(), new C46491p.a(companion3.m160917v3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160931w3()).m146463b(new C46464b0("queryState")).m146462a(), new C46491p.a(companion3.m160945x3()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123530q21).m146484c());
        f70944x = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m60362a() {
        return __root;
    }
}
