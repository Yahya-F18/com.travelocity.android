package p747xo;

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
import md0.ef1;
import md0.h61;
import md0.k61;
import md0.v33;
import md0.x91;
import org.jetbrains.annotations.NotNull;
import p711wo.C80098a;

/* compiled from: AndroidFlightsSearchCodeShareResultsQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lxo/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__listings", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onFlightsLoadedListingResult", "d", "__listingResult", "e", "__flightsSearch", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xo.a */
/* loaded from: classes14.dex */
public final class C83544a {

    /* renamed from: a */
    @NotNull
    public static final C83544a f344422a = new C83544a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __listings;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsLoadedListingResult;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __listingResult;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsSearch;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsStandardOffer", C41062e.m123518e("FlightsStandardOffer")).m146496c(C80098a.f330908a.m252979a()).m146494a());
        __listings = listM123530q;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("listings", C46503v.m146497a(C46503v.m146498b(h61.INSTANCE.m150924a()))).m146486e(listM123530q).m146484c());
        __onFlightsLoadedListingResult = listM123518e;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsLoadedListingResult", C41062e.m123518e("FlightsLoadedListingResult")).m146496c(listM123518e).m146494a());
        __listingResult = listM123530q2;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("listingResult", k61.INSTANCE.m152566a()).m146486e(listM123530q2).m146484c());
        __flightsSearch = listM123518e2;
        C46499t.a aVar = new C46499t.a("flightsSearch", C46503v.m146498b(x91.INSTANCE.m162185a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160402K3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160416L3()).m146463b(new C46464b0("faresSeparationType")).m146462a(), new C46491p.a(companion2.m160444N3()).m146463b(new C46464b0("flightsListingsViewType")).m146462a(), new C46491p.a(companion2.m160458O3()).m146463b(new C46464b0("flightsSearchComponentCriteria")).m146462a(), new C46491p.a(companion2.m160472P3()).m146463b(new C46464b0("flightsSearchContext")).m146462a(), new C46491p.a(companion2.m160486Q3()).m146463b(new C46464b0("flightsSearchExperienceType")).m146462a(), new C46491p.a(companion2.m160500R3()).m146463b(new C46464b0("insuranceCriteria")).m146462a(), new C46491p.a(companion2.m160514S3()).m146463b(new C46464b0("journeyCriteria")).m146462a(), new C46491p.a(companion2.m160528T3()).m146463b(new C46464b0("queryState")).m146462a(), new C46491p.a(companion2.m160542U3()).m146463b(new C46464b0("searchFiltersList")).m146462a(), new C46491p.a(companion2.m160570W3()).m146463b(new C46464b0("searchPreferences")).m146462a(), new C46491p.a(companion2.m160584X3()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a(), new C46491p.a(companion2.m160597Y3()).m146463b(new C46464b0("shoppingSearchCriteria")).m146462a(), new C46491p.a(companion2.m160610Z3()).m146463b(new C46464b0("sideSheetQueryContext")).m146462a(), new C46491p.a(companion2.m160624a4()).m146463b(new C46464b0("sortOption")).m146462a(), new C46491p.a(companion2.m160652c4()).m146463b(new C46464b0("travelerDetails")).m146462a())).m146486e(listM123518e2).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m263257a() {
        return __root;
    }
}
