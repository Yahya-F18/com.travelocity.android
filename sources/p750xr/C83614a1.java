package p750xr;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.ef1;
import md0.g41;
import md0.gb0;
import md0.j41;
import md0.k41;
import md0.l41;
import md0.n71;
import md0.tc2;
import md0.yz0;
import md0.ze1;
import mq.C52920b0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsFlexibleSearchResultCellSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0007\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lxr/a1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__accessibility", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__analytics", "d", "__currencyInfo", "e", "__price1", PhoneLaunchActivity.TAG, "__domain", "g", "__nextSearchCriteria", "h", "__selectAnalytics", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xr.a1 */
/* loaded from: classes14.dex */
public final class C83614a1 {

    /* renamed from: a */
    @NotNull
    public static final C83614a1 f344767a = new C83614a1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __accessibility;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __currencyInfo;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __price1;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __domain;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __nextSearchCriteria;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectAnalytics;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("departureDate", companion.m149368a()).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, companion.m149368a()).m146484c());
        __accessibility = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("departureDateDifferential", companion.m149368a()).m146484c(), new C46499t.a("priceDifferential", companion.m149368a()).m146484c());
        __analytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("symbol", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, C46503v.m146498b(companion.m149368a())).m146484c());
        __currencyInfo = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("amount", C46503v.m146498b(ze1.INSTANCE.m163346a())).m146484c(), new C46499t.a("currencyInfo", gb0.INSTANCE.m150430a()).m146486e(listM123530q3).m146484c());
        __price1 = listM123530q4;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(tc2.INSTANCE.m158518a())).m146486e(listM123530q4).m146484c());
        __domain = listM123518e;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsNextJourneyCriteriaValues", C41062e.m123518e("FlightsNextJourneyCriteriaValues")).m146496c(C83666n1.f345039a.m263604a()).m146494a());
        __nextSearchCriteria = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(C52920b0.f212046a.m166405a()).m146494a());
        __selectAnalytics = listM123530q6;
        __root = C41063f.m123530q(new C46499t.a("valueText", companion.m149368a()).m146484c(), new C46499t.a("labelText", companion.m149368a()).m146484c(), new C46499t.a("theme", C46503v.m146498b(l41.INSTANCE.m153090a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, C46503v.m146498b(g41.INSTANCE.m150324a())).m146486e(listM123530q).m146484c(), new C46499t.a("analytics", j41.INSTANCE.m151959a()).m146486e(listM123530q2).m146484c(), new C46499t.a("domain", k41.INSTANCE.m152538a()).m146486e(listM123518e).m146484c(), new C46499t.a("nextSearchCriteria", n71.INSTANCE.m154271a()).m146486e(listM123530q5).m146484c(), new C46499t.a("selectAnalytics", C46503v.m146498b(yz0.INSTANCE.m163129a())).m146486e(listM123530q6).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m263552a() {
        return __root;
    }
}
