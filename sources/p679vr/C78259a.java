package p679vr;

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
import md0.c31;
import md0.ef1;
import md0.i81;
import md0.j81;
import md0.k61;
import md0.l91;
import md0.s31;
import md0.v33;
import md0.x91;
import mq.C52991t;
import org.jetbrains.annotations.NotNull;
import p651ur.C76247a;
import p651ur.C76248b;

/* compiled from: FlightListingsLoadedQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0007\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lvr/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__noListingMessaging", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__listingResult", "d", "__detailsAndFaresInformation", "e", "__title", PhoneLaunchActivity.TAG, "__disclaimerSubTitle", "g", "__date", "h", "__pageTitle", "i", "__flightsSearch", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vr.a */
/* loaded from: classes14.dex */
public final class C78259a {

    /* renamed from: a */
    @NotNull
    public static final C78259a f320563a = new C78259a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __noListingMessaging;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __listingResult;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __detailsAndFaresInformation;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __disclaimerSubTitle;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __date;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pageTitle;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsSearch;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: k */
    public static final int f320573k;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsErrorMessagingPresentation", C41063f.m123530q("FlightsActionableErrorMessaging", "FlightsCriticalErrorMessaging", "FlightsInfoMessagingPresentation", "FlightsNoFlightsFoundMessaging", "FlightsNoFlightsFoundWithFilterMessaging", "FlightsSmartNoFlightsFoundMessaging")).m146496c(C52991t.f212370a.m166476a()).m146494a());
        __noListingMessaging = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsLoadedListingResult", C41062e.m123518e("FlightsLoadedListingResult")).m146496c(C76248b.f309305a.m238860a()).m146494a());
        __listingResult = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDetailsAndFaresPresentationElements", C41062e.m123518e("FlightsDetailsAndFaresPresentationElements")).m146496c(C76247a.f309301a.m238859a()).m146494a());
        __detailsAndFaresInformation = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("longMessage", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("shortMessage", companion.m149368a()).m146484c());
        __title = listM123530q4;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("completeText", C46503v.m146498b(companion.m149368a())).m146484c());
        __disclaimerSubTitle = listM123518e;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("longMessage", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("shortMessage", companion.m149368a()).m146484c());
        __date = listM123530q5;
        l91.Companion companion2 = l91.INSTANCE;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("title", C46503v.m146498b(companion2.m153165a())).m146486e(listM123530q4).m146484c(), new C46499t.a("disclaimerSubTitle", j81.INSTANCE.m152026a()).m146486e(listM123518e).m146484c(), new C46499t.a("date", companion2.m153165a()).m146486e(listM123530q5).m146484c());
        __pageTitle = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("noListingMessaging", s31.INSTANCE.m157109a()).m146486e(listM123530q).m146484c(), new C46499t.a("listingResult", k61.INSTANCE.m152566a()).m146486e(listM123530q2).m146484c(), new C46499t.a("detailsAndFaresInformation", C46503v.m146497a(C46503v.m146498b(c31.INSTANCE.m148114a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("pageTitle", i81.INSTANCE.m151489a()).m146486e(listM123530q6).m146484c());
        __flightsSearch = listM123530q7;
        C46499t.a aVar = new C46499t.a("flightsSearch", C46503v.m146498b(x91.INSTANCE.m162185a()));
        v33.Companion companion3 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion3.m160402K3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion3.m160416L3()).m146463b(new C46464b0("faresSeparationType")).m146462a(), new C46491p.a(companion3.m160444N3()).m146463b(new C46464b0("flightsListingsViewType")).m146462a(), new C46491p.a(companion3.m160458O3()).m146463b(new C46464b0("flightsSearchComponentCriteriaInput")).m146462a(), new C46491p.a(companion3.m160472P3()).m146463b(new C46464b0("flightsSearchContext")).m146462a(), new C46491p.a(companion3.m160500R3()).m146463b(new C46464b0("insuranceCriteria")).m146462a(), new C46491p.a(companion3.m160514S3()).m146463b(new C46464b0("journeyCriteria")).m146462a(), new C46491p.a(companion3.m160556V3()).m146463b(new C46464b0("searchPagination")).m146462a(), new C46491p.a(companion3.m160584X3()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a(), new C46491p.a(companion3.m160597Y3()).m146463b(new C46464b0("shoppingSearchCriteria")).m146462a(), new C46491p.a(companion3.m160638b4()).m146463b(new C46464b0("toastContext")).m146462a(), new C46491p.a(companion3.m160652c4()).m146463b(new C46464b0("travelerDetails")).m146462a())).m146486e(listM123530q7).m146484c());
        f320573k = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m245820a() {
        return __root;
    }
}
