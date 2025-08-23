package p784yp;

import aq.C5069a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import md0.b51;
import md0.ef1;
import md0.mc1;
import md0.r93;
import md0.s31;
import md0.tc1;
import md0.uc1;
import md0.v33;
import md0.z41;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsInfoSiteLoadingQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lyp/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__steps", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__flightsStepperToolbarTitles", "d", "__serverErrorMessaging", "e", "__selectedJourneyMetadata", PhoneLaunchActivity.TAG, "__flightsClientMetadata", "g", "__onFlightsInformationResponse", "h", "__flightsDetail", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yp.a */
/* loaded from: classes14.dex */
public final class C85865a {

    /* renamed from: a */
    @NotNull
    public static final C85865a f354108a = new C85865a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __steps;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsStepperToolbarTitles;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __serverErrorMessaging;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectedJourneyMetadata;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsClientMetadata;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsInformationResponse;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsDetail;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: j */
    public static final int f354117j;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("step", C46503v.m146498b(mc1.INSTANCE.m153786a())).m146484c());
        __steps = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("steps", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(tc1.INSTANCE.m158516a())))).m146486e(listM123530q).m146484c());
        __flightsStepperToolbarTitles = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsErrorMessagingPresentation", C41063f.m123530q("FlightsActionableErrorMessaging", "FlightsCriticalErrorMessaging", "FlightsInfoMessagingPresentation", "FlightsNoFlightsFoundMessaging", "FlightsNoFlightsFoundWithFilterMessaging", "FlightsSmartNoFlightsFoundMessaging")).m146496c(C5069a.f27524a.m23991a()).m146494a());
        __serverErrorMessaging = listM123530q2;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("journeyContinuationId", companion.m149368a()).m146484c());
        __selectedJourneyMetadata = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("selectedJourneyMetadata", C46503v.m146498b(r93.INSTANCE.m156678a())).m146486e(listM123518e2).m146484c());
        __flightsClientMetadata = listM123518e3;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("flightsStepperToolbarTitles", uc1.INSTANCE.m159081a()).m146486e(listM123518e).m146484c(), new C46499t.a("serverErrorMessaging", s31.INSTANCE.m157109a()).m146486e(listM123530q2).m146484c(), new C46499t.a("flightsClientMetadata", C46503v.m146498b(z41.INSTANCE.m163220a())).m146486e(listM123518e3).m146484c());
        __onFlightsInformationResponse = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsInformationResponse", C41062e.m123518e("FlightsInformationResponse")).m146496c(listM123530q3).m146494a());
        __flightsDetail = listM123530q4;
        C46499t.a aVar = new C46499t.a("flightsDetail", C46503v.m146498b(b51.INSTANCE.m147654a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160959y3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160973z3()).m146463b(new C46464b0("flightsDetailComponentsCriteria")).m146462a(), new C46491p.a(companion2.m160262A3()).m146463b(new C46464b0("flightsDetailCriteria")).m146462a(), new C46491p.a(companion2.m160276B3()).m146463b(new C46464b0("insuranceCriteria")).m146462a(), new C46491p.a(companion2.m160290C3()).m146463b(new C46464b0("queryState")).m146462a())).m146486e(listM123530q4).m146484c());
        f354117j = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m269580a() {
        return __root;
    }
}
