package p187ds;

import bs.C6938c0;
import bs.C6965q;
import bs.C6967r;
import bs.C6970s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import md0.a10;
import md0.da1;
import md0.e01;
import md0.ef1;
import md0.g01;
import md0.ia1;
import md0.j71;
import md0.l31;
import md0.o01;
import md0.oa1;
import md0.th1;
import md0.u31;
import md0.v33;
import md0.z01;
import mq.C52927d;
import mq.C52932e0;
import org.jetbrains.annotations.NotNull;
import p750xr.C83689t0;

/* compiled from: AndroidFlightsAncillarySummaryLoadingQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b,\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001d\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u0007\u001a\u0004\b.\u0010/¨\u00061"}, m122960d2 = {"Lds/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__onFlightsAncillarySummaryCardLoading", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__ancillarySummaryCard", "d", "__baggageDetailsWrapper", "e", "__errorMessage", PhoneLaunchActivity.TAG, "__onFlightsBaggageAncillaryDetailsLoading", "g", "__baggageDetails", "h", "__seatDetailsWrapper", "i", "__errorMessage1", "j", "__onFlightsSeatAncillaryDetailsLoading", "k", "__seatAncillaryDetails", "l", "__seatDetailsWrapper1", "m", "__displayAnalytics", "n", "__icon", "o", "__reloadButton", "p", "__onFlightsSeatAncillaryMediaContentError", "q", "__error", "r", "__onFlightsSeatCellDetailsLoading", "s", "__seatCellDetails", "t", "__flightsAncillary", "u", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ds.b */
/* loaded from: classes14.dex */
public final class C23054b {

    /* renamed from: a */
    @NotNull
    public static final C23054b f79917a = new C23054b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsAncillarySummaryCardLoading;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __ancillarySummaryCard;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __baggageDetailsWrapper;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorMessage;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsBaggageAncillaryDetailsLoading;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __baggageDetails;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatDetailsWrapper;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorMessage1;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsSeatAncillaryDetailsLoading;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatAncillaryDetails;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatDetailsWrapper1;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAnalytics;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reloadButton;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsSeatAncillaryMediaContentError;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __error;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsSeatCellDetailsLoading;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatCellDetails;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsAncillary;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: v */
    public static final int f79938v;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c());
        __onFlightsAncillarySummaryCardLoading = listM123518e;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAncillarySummaryCardLoading", C41062e.m123518e("FlightsAncillarySummaryCardLoading")).m146496c(listM123518e).m146494a());
        __ancillarySummaryCard = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FlightsDialogSheet", C41062e.m123518e("FlightsDialogSheet"));
        C83689t0 c83689t0 = C83689t0.f345186a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c83689t0.m263627a()).m146494a());
        __baggageDetailsWrapper = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAncillaryErrorMessage", C41062e.m123518e("FlightsAncillaryErrorMessage")).m146496c(C52932e0.f212104a.m166417a()).m146494a());
        __errorMessage = listM123530q3;
        l31.Companion companion2 = l31.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("baggageDetailsWrapper", C46503v.m146498b(companion2.m153071a())).m146486e(listM123530q2).m146484c(), new C46499t.a("errorMessage", C46503v.m146498b(e01.INSTANCE.m149155a())).m146486e(listM123530q3).m146484c());
        __onFlightsBaggageAncillaryDetailsLoading = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsBaggageAncillaryDetailsLoading", C41062e.m123518e("FlightsBaggageAncillaryDetailsLoading")).m146496c(listM123530q4).m146494a());
        __baggageDetails = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDialogSheet", C41062e.m123518e("FlightsDialogSheet")).m146496c(c83689t0.m263627a()).m146494a());
        __seatDetailsWrapper = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsMessagingCardPlacard", C41062e.m123518e("FlightsMessagingCardPlacard")).m146496c(C6970s0.f36407a.m29788a()).m146494a());
        __errorMessage1 = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("seatDetailsWrapper", C46503v.m146498b(companion2.m153071a())).m146486e(listM123530q6).m146484c(), new C46499t.a("errorMessage", C46503v.m146498b(j71.INSTANCE.m152014a())).m146486e(listM123530q7).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __onFlightsSeatAncillaryDetailsLoading = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSeatAncillaryDetailsLoading", C41062e.m123518e("FlightsSeatAncillaryDetailsLoading")).m146496c(listM123530q8).m146494a());
        __seatAncillaryDetails = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDialogSheet", C41062e.m123518e("FlightsDialogSheet")).m146496c(C6938c0.f36263a.m29756a()).m146494a());
        __seatDetailsWrapper1 = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C52927d.f212077a.m166412a()).m146494a());
        __displayAnalytics = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C6967r.f36394a.m29785a()).m146494a());
        __icon = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsExperienceActionButton", C41062e.m123518e("FlightsExperienceActionButton")).m146496c(C6965q.f36383a.m29783a()).m146494a());
        __reloadButton = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("displayAnalytics", C46503v.m146497a(C46503v.m146498b(a10.INSTANCE.m147017a()))).m146486e(listM123530q11).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, C46503v.m146498b(th1.INSTANCE.m158586a())).m146486e(listM123530q12).m146484c(), new C46499t.a("reloadButton", C46503v.m146498b(u31.INSTANCE.m158942a())).m146486e(listM123530q13).m146484c(), new C46499t.a("subText", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __onFlightsSeatAncillaryMediaContentError = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSeatAncillaryMediaContentError", C41062e.m123518e("FlightsSeatAncillaryMediaContentError")).m146496c(listM123530q14).m146494a());
        __error = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("seatDetailsWrapper", C46503v.m146498b(companion2.m153071a())).m146486e(listM123530q10).m146484c(), new C46499t.a("error", ia1.INSTANCE.m151515a()).m146486e(listM123530q15).m146484c());
        __onFlightsSeatCellDetailsLoading = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSeatCellDetailsLoading", C41062e.m123518e("FlightsSeatCellDetailsLoading")).m146496c(listM123530q16).m146494a());
        __seatCellDetails = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("ancillarySummaryCard", o01.INSTANCE.m154762a()).m146486e(listM123530q).m146484c(), new C46499t.a("baggageDetails", z01.INSTANCE.m163147a()).m146486e(listM123530q5).m146484c(), new C46499t.a("seatAncillaryDetails", da1.INSTANCE.m148761a()).m146486e(listM123530q9).m146484c(), new C46499t.a("seatCellDetails", oa1.INSTANCE.m154940a()).m146486e(listM123530q17).m146484c());
        __flightsAncillary = listM123530q18;
        C46499t.a aVar2 = new C46499t.a("flightsAncillary", C46503v.m146498b(g01.INSTANCE.m150252a()));
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar2.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160903u3()).m146463b(new C46464b0("ancillaryCriteria")).m146462a(), new C46491p.a(companion3.m160917v3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160931w3()).m146463b(new C46464b0("queryState")).m146462a(), new C46491p.a(companion3.m160945x3()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123530q18).m146484c());
        f79938v = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m67567a() {
        return __root;
    }
}
