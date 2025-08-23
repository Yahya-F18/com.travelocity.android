package jp;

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
import md0.b31;
import md0.c31;
import md0.ef1;
import md0.rz0;
import md0.v33;
import md0.x91;
import mq.C53010z;
import org.jetbrains.annotations.NotNull;
import p323ip.C35266d;

/* compiled from: FlightsDetailsFSRQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0007\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Ljp/b;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__detailsAndFares", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__detailsAndFaresInformation", "d", "__failedRequestMessaging", "e", "__flightsSearch", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jp.b */
/* loaded from: classes14.dex */
public final class C37724b {

    /* renamed from: a */
    @NotNull
    public static final C37724b f144816a = new C37724b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __detailsAndFares;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __detailsAndFaresInformation;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __failedRequestMessaging;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsSearch;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: g */
    public static final int f144822g;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDetailsAndFaresPresentation", C41062e.m123518e("FlightsDetailsAndFaresPresentation")).m146496c(C35266d.f134684a.m105486a()).m146494a());
        __detailsAndFares = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("journeyContinuationId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("detailsAndFares", b31.INSTANCE.m147618a()).m146486e(listM123530q).m146484c());
        __detailsAndFaresInformation = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsActionableErrorMessaging", C41062e.m123518e("FlightsActionableErrorMessaging")).m146496c(C53010z.f212519a.m166495a()).m146494a());
        __failedRequestMessaging = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("detailsAndFaresInformation", C46503v.m146497a(C46503v.m146498b(c31.INSTANCE.m148114a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("failedRequestMessaging", rz0.INSTANCE.m157040a()).m146486e(listM123530q3).m146484c());
        __flightsSearch = listM123530q4;
        C46499t.a aVar = new C46499t.a("flightsSearch", C46503v.m146498b(x91.INSTANCE.m162185a()));
        v33.Companion companion2 = v33.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.m160402K3()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.m160416L3()).m146463b(new C46464b0("faresSeparationType")).m146462a(), new C46491p.a(companion2.m160458O3()).m146463b(new C46464b0("flightsSearchComponentCriteria")).m146462a(), new C46491p.a(companion2.m160472P3()).m146463b(new C46464b0("flightsSearchContext")).m146462a(), new C46491p.a(companion2.m160486Q3()).m146463b(new C46464b0("flightsSearchExperienceType")).m146462a(), new C46491p.a(companion2.m160514S3()).m146463b(new C46464b0("journeyCriteria")).m146462a(), new C46491p.a(companion2.m160528T3()).m146463b(new C46464b0("queryState")).m146462a(), new C46491p.a(companion2.m160542U3()).m146463b(new C46464b0("searchFiltersList")).m146462a(), new C46491p.a(companion2.m160556V3()).m146463b(new C46464b0("searchPagination")).m146462a(), new C46491p.a(companion2.m160570W3()).m146463b(new C46464b0("searchPreferences")).m146462a(), new C46491p.a(companion2.m160584X3()).m146463b(new C46464b0(FlightsConstants.SHOPPING_CONTEXT)).m146462a(), new C46491p.a(companion2.m160597Y3()).m146463b(new C46464b0("shoppingSearchCriteria")).m146462a(), new C46491p.a(companion2.m160610Z3()).m146463b(new C46464b0("sideSheetQueryContext")).m146462a(), new C46491p.a(companion2.m160624a4()).m146463b(new C46464b0("sortOption")).m146462a(), new C46491p.a(companion2.m160652c4()).m146463b(new C46464b0("travelerDetails")).m146462a())).m146486e(listM123530q4).m146484c());
        f144822g = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m112925a() {
        return __root;
    }
}
