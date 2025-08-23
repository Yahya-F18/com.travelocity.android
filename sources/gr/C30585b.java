package gr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fr.C27909d;
import fr.C27910e;
import fr.C27912g;
import fr.C27913h;
import fr.C27914i;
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
import md0.b11;
import md0.c01;
import md0.e11;
import md0.ef1;
import md0.g01;
import md0.g51;
import md0.h01;
import md0.l31;
import md0.v33;
import md0.w01;
import md0.z01;
import org.jetbrains.annotations.NotNull;
import p750xr.C83689t0;

/* compiled from: BaggageAncillaryDetailsLoadedQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0007\u001a\u0004\b \u0010!¨\u0006#"}, m122960d2 = {"Lgr/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__baggageDetailsWrapper", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__journeySelect", "d", "__journeyContent", "e", "__onFlightsJourneyBaggageSelectionSuccess", PhoneLaunchActivity.TAG, "__onFlightsJourneyBaggageSelectionFailure", "g", "__journeyAncillaryDetails", "h", "__flightsAncillaryDialog", "i", "__content", "j", "__footer", "k", "__onFlightsBaggageAncillaryDetailsLoaded", "l", "__baggageDetails", "m", "__flightsAncillary", "n", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gr.b */
/* loaded from: classes14.dex */
public final class C30585b {

    /* renamed from: a */
    @NotNull
    public static final C30585b f114263a = new C30585b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __baggageDetailsWrapper;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeySelect;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyContent;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsJourneyBaggageSelectionSuccess;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsJourneyBaggageSelectionFailure;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyAncillaryDetails;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsAncillaryDialog;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footer;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsBaggageAncillaryDetailsLoaded;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __baggageDetails;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsAncillary;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: o */
    public static final int f114277o;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDialogSheet", C41062e.m123518e("FlightsDialogSheet")).m146496c(C83689t0.f345186a.m263627a()).m146494a());
        __baggageDetailsWrapper = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAncillarySelect", C41062e.m123518e("FlightsAncillarySelect")).m146496c(C27910e.f103303a.m83101a()).m146494a());
        __journeySelect = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsBaggageAvailableFlightLegSelection", C41062e.m123518e("FlightsBaggageAvailableFlightLegSelection")).m146496c(C27913h.f103318a.m83104a()).m146494a());
        __journeyContent = listM123530q3;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("journeyContent", C46503v.m146498b(e11.INSTANCE.m149181a())).m146486e(listM123530q3).m146484c());
        __onFlightsJourneyBaggageSelectionSuccess = listM123518e;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneyBaggageSelectionFailure", C41062e.m123518e("FlightsJourneyBaggageSelectionFailure")).m146496c(C27914i.f103326a.m83105a()).m146494a());
        __onFlightsJourneyBaggageSelectionFailure = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneyBaggageSelectionSuccess", C41062e.m123518e("FlightsJourneyBaggageSelectionSuccess")).m146496c(listM123518e).m146494a(), new C46501u.a("FlightsJourneyBaggageSelectionFailure", C41062e.m123518e("FlightsJourneyBaggageSelectionFailure")).m146496c(listM123530q4).m146494a());
        __journeyAncillaryDetails = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAncillaryDetailsDialog", C41062e.m123518e("FlightsAncillaryDetailsDialog")).m146496c(C27909d.f103297a.m83100a()).m146494a());
        __flightsAncillaryDialog = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("journeySelect", h01.INSTANCE.m150815a()).m146486e(listM123530q2).m146484c(), new C46499t.a("journeyAncillaryDetails", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(g51.INSTANCE.m150346a())))).m146486e(listM123530q5).m146484c(), new C46499t.a("flightsAncillaryDialog", c01.INSTANCE.m148072a()).m146486e(listM123530q6).m146484c());
        __content = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsBaggageAncillaryFooter", C41062e.m123518e("FlightsBaggageAncillaryFooter")).m146496c(C27912g.f103311a.m83103a()).m146494a());
        __footer = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("baggageDetailsWrapper", C46503v.m146498b(l31.INSTANCE.m153071a())).m146486e(listM123530q).m146484c(), new C46499t.a("content", C46503v.m146498b(w01.INSTANCE.m161488a())).m146486e(listM123530q7).m146484c(), new C46499t.a("footer", C46503v.m146498b(b11.INSTANCE.m147558a())).m146486e(listM123530q8).m146484c(), new C46499t.a("offerIdentifier", companion.m149368a()).m146484c());
        __onFlightsBaggageAncillaryDetailsLoaded = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsBaggageAncillaryDetailsLoaded", C41062e.m123518e("FlightsBaggageAncillaryDetailsLoaded")).m146496c(listM123530q9).m146494a());
        __baggageDetails = listM123530q10;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("baggageDetails", z01.INSTANCE.m163147a()).m146486e(listM123530q10).m146484c());
        __flightsAncillary = listM123518e2;
        C46499t.a aVar = new C46499t.a("flightsAncillary", C46503v.m146498b(g01.INSTANCE.m150252a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160903u3()).m146463b(new C46464b0("ancillaryCriteria")).m146462a(), new C46491p.a(companion2.m160917v3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160931w3()).m146463b(new C46464b0("queryState")).m146462a(), new C46491p.a(companion2.m160945x3()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123518e2).m146484c());
        f114277o = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m91300a() {
        return __root;
    }
}
