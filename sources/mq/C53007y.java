package mq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.cb3;
import md0.ef1;
import md0.nc1;
import md0.oz0;
import md0.qh1;
import md0.qz0;
import md0.v51;
import md0.w21;
import md0.yz0;
import org.jetbrains.annotations.NotNull;
import p016ak.C1192h0;

/* compiled from: FlightsActionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lmq/y;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__displayAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__analyticsList", "d", "__flightsDetailCriteria", "e", "__journeySearchCriteria", PhoneLaunchActivity.TAG, "__stepIndicator", "g", "__shoppingContext", "h", "__relativeURI", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq.y */
/* loaded from: classes14.dex */
public final class C53007y {

    /* renamed from: a */
    @NotNull
    public static final C53007y f212499a = new C53007y();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analyticsList;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsDetailCriteria;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeySearchCriteria;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __stepIndicator;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingContext;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __relativeURI;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics"));
        C52920b0 c52920b0 = C52920b0.f212046a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c52920b0.m166405a()).m146494a());
        __displayAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(c52920b0.m166405a()).m146494a());
        __analyticsList = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("journeyContinuationId", C46503v.m146498b(companion.m149368a())).m146484c());
        __flightsDetailCriteria = listM123518e;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneySearchCriteria", C41062e.m123518e("FlightsJourneySearchCriteria")).m146496c(C52945h1.f212179a.m166430a()).m146494a());
        __journeySearchCriteria = listM123530q3;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("journeyContinuationId", C46503v.m146498b(companion.m149368a())).m146484c());
        __stepIndicator = listM123518e2;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingContext", C41062e.m123518e("ShoppingContext")).m146496c(C1192h0.f6081a.m3737a()).m146494a());
        __shoppingContext = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("relativePath", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c());
        __relativeURI = listM123530q5;
        yz0.Companion companion2 = yz0.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("displayAnalytics", companion2.m163129a()).m146486e(listM123530q).m146484c(), new C46499t.a("accessibilityMessage", companion.m149368a()).m146484c(), new C46499t.a("analyticsList", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m163129a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("displayAction", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("flightsDetailCriteria", w21.INSTANCE.m161531a()).m146486e(listM123518e).m146484c(), new C46499t.a("journeySearchCriteria", v51.INSTANCE.m161010a()).m146486e(listM123530q3).m146484c(), new C46499t.a("type", C46503v.m146498b(qz0.INSTANCE.m156493a())).m146484c(), new C46499t.a("displayType", C46503v.m146498b(oz0.INSTANCE.m155308a())).m146484c(), new C46499t.a("stepIndicator", nc1.INSTANCE.m154333a()).m146486e(listM123518e2).m146484c(), new C46499t.a(FlightsConstants.SHOPPING_CONTEXT, cb3.INSTANCE.m148242a()).m146486e(listM123530q4).m146484c(), new C46499t.a("relativeURI", qh1.INSTANCE.m156200a()).m146486e(listM123530q5).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166492a() {
        return __root;
    }
}
