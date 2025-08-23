package p161cs;

import bs.C6973v;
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
import md0.da1;
import md0.ea1;
import md0.ef1;
import md0.fa1;
import md0.g01;
import md0.v33;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatFooterOnSelectionQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcs/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__journeyFooters", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__footer", "d", "__onFlightsSeatAncillaryDetailsOnSelection", "e", "__seatAncillaryDetails", PhoneLaunchActivity.TAG, "__flightsAncillary", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cs.d */
/* loaded from: classes14.dex */
public final class C20587d {

    /* renamed from: a */
    @NotNull
    public static final C20587d f70949a = new C20587d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyFooters;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footer;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsSeatAncillaryDetailsOnSelection;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seatAncillaryDetails;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsAncillary;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: h */
    public static final int f70956h;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSeatAncillaryJourneyFooter", C41062e.m123518e("FlightsSeatAncillaryJourneyFooter")).m146496c(C6973v.f36432a.m29791a()).m146494a());
        __journeyFooters = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("journeyFooters", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(fa1.INSTANCE.m149856a())))).m146486e(listM123530q).m146484c());
        __footer = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("footer", C46503v.m146498b(ea1.INSTANCE.m149300a())).m146486e(listM123518e).m146484c());
        __onFlightsSeatAncillaryDetailsOnSelection = listM123518e2;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSeatAncillaryDetailsOnSelection", C41062e.m123518e("FlightsSeatAncillaryDetailsOnSelection")).m146496c(listM123518e2).m146494a());
        __seatAncillaryDetails = listM123530q2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("seatAncillaryDetails", da1.INSTANCE.m148761a()).m146486e(listM123530q2).m146484c());
        __flightsAncillary = listM123518e3;
        C46499t.a aVar = new C46499t.a("flightsAncillary", C46503v.m146498b(g01.INSTANCE.m150252a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160903u3()).m146463b(new C46464b0("ancillaryCriteria")).m146462a(), new C46491p.a(companion2.m160917v3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160945x3()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123518e3).m146484c());
        f70956h = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m60364a() {
        return __root;
    }
}
