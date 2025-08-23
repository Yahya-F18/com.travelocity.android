package gr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fr.C27912g;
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
import md0.ef1;
import md0.g01;
import md0.v33;
import md0.z01;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaggageAncillaryDetailsFooterQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lgr/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__footer", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onFlightsBaggageAncillaryDetailsSelectionChange", "d", "__baggageDetails", "e", "__flightsAncillary", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gr.a */
/* loaded from: classes14.dex */
public final class C30584a {

    /* renamed from: a */
    @NotNull
    public static final C30584a f114256a = new C30584a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footer;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsBaggageAncillaryDetailsSelectionChange;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __baggageDetails;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsAncillary;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f114262g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsBaggageAncillaryFooter", C41062e.m123518e("FlightsBaggageAncillaryFooter")).m146496c(C27912g.f103311a.m83103a()).m146494a());
        __footer = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("footer", C46503v.m146498b(b11.INSTANCE.m147558a())).m146486e(listM123530q).m146484c());
        __onFlightsBaggageAncillaryDetailsSelectionChange = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsBaggageAncillaryDetailsSelectionChange", C41062e.m123518e("FlightsBaggageAncillaryDetailsSelectionChange")).m146496c(listM123518e).m146494a());
        __baggageDetails = listM123530q2;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("baggageDetails", z01.INSTANCE.m163147a()).m146486e(listM123530q2).m146484c());
        __flightsAncillary = listM123518e2;
        C46499t.a aVar = new C46499t.a("flightsAncillary", C46503v.m146498b(g01.INSTANCE.m150252a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160903u3()).m146463b(new C46464b0("ancillaryCriteria")).m146462a(), new C46491p.a(companion2.m160917v3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160931w3()).m146463b(new C46464b0("queryState")).m146462a(), new C46491p.a(companion2.m160945x3()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a())).m146486e(listM123518e2).m146484c());
        f114262g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m91299a() {
        return __root;
    }
}
