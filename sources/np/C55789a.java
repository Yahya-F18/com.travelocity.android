package np;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.bf1;
import md0.cp3;
import md0.ef1;
import md0.f21;
import md0.fp3;
import md0.g31;
import md0.gq1;
import md0.j31;
import md0.oy0;
import md0.pr4;
import md0.v51;
import md0.x71;
import mq.C52927d;
import org.jetbrains.annotations.NotNull;
import p405le.C43679w;

/* compiled from: BagsClientActionFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b0\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0007\u001a\u0004\b2\u00103¨\u00065"}, m122960d2 = {"Lnp/a;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__analyticsList", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__onFlightsTriggerDialogOrSheetAction", "d", "__onFlightsCreditSelectionAction", "e", "__resource", PhoneLaunchActivity.TAG, "__egcsOnClickAnalytics", "g", "__onFlightsResourceLinkAction", "h", "__onFlightsSelectionAction", "i", "__searchCriteria", "j", "__onFlightsSearchCriteriaChangeAction", "k", "__onFlightsBoundNavigation", "l", "__nextPage", "m", "__packagesUrl", "n", "__onFlightsNavigateToDetails", "o", "__travelers", "p", "__flightNaturalKey", "q", "__flightsOfferNaturalKeys", "r", "__onMultiItemSelectProducts", "s", "__onMultiItemSelectPackage", "t", "__insuranceCriteria", "u", "__onInsuranceSwitchToggleAction", Defaults.ABLY_VERSION_PARAM, "__egcsAnalytics", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: np.a */
/* loaded from: classes14.dex */
public final class C55789a {

    /* renamed from: a */
    @NotNull
    public static final C55789a f221162a = new C55789a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analyticsList;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsTriggerDialogOrSheetAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsCreditSelectionAction;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __resource;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __egcsOnClickAnalytics;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsResourceLinkAction;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsSelectionAction;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __searchCriteria;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsSearchCriteriaChangeAction;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsBoundNavigation;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __nextPage;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __packagesUrl;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsNavigateToDetails;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __travelers;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightNaturalKey;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsOfferNaturalKeys;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMultiItemSelectProducts;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMultiItemSelectPackage;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __insuranceCriteria;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onInsuranceSwitchToggleAction;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __egcsAnalytics;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: x */
    public static final int f221185x;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C52927d.f212077a.m166412a()).m146494a());
        __analyticsList = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("dialogAction", C46503v.m146498b(g31.INSTANCE.m150305a())).m146484c(), new C46499t.a("dialogId", C46503v.m146498b(j31.INSTANCE.m151938a())).m146482a("dialogTriggerDialogId").m146484c());
        __onFlightsTriggerDialogOrSheetAction = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(UrlParamsAndKeys.obidParam, C46503v.m146498b(companion.m149368a())).m146484c());
        __onFlightsCreditSelectionAction = listM123518e;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("HttpURI", C41062e.m123518e("HttpURI"));
        C43679w c43679w = C43679w.f174890a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43679w.m137115a()).m146494a());
        __resource = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("FlightsClickStreamAnalytics", C41062e.m123518e("FlightsClickStreamAnalytics"));
        C55824z c55824z = C55824z.f221392a;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c55824z.m174096a()).m146494a());
        __egcsOnClickAnalytics = listM123530q4;
        pr4.Companion companion2 = pr4.INSTANCE;
        C46499t c46499tM146484c3 = new C46499t.a("resource", C46503v.m146498b(companion2.m155782a())).m146486e(listM123530q3).m146484c();
        f21.Companion companion3 = f21.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c3, new C46499t.a("egcsOnClickAnalytics", C46503v.m146497a(C46503v.m146498b(companion3.m149733a()))).m146486e(listM123530q4).m146484c());
        __onFlightsResourceLinkAction = listM123530q5;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __onFlightsSelectionAction = listM123518e2;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneySearchCriteria", C41062e.m123518e("FlightsJourneySearchCriteria")).m146496c(C55808j0.f221289a.m174080a()).m146494a());
        __searchCriteria = listM123530q6;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("searchCriteria", v51.INSTANCE.m161010a()).m146486e(listM123530q6).m146484c());
        __onFlightsSearchCriteriaChangeAction = listM123518e3;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("jcid", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("mipt", companion.m149368a()).m146484c(), new C46499t.a("pageId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("stepIndicatorJcid", C46503v.m146498b(companion.m149368a())).m146484c());
        __onFlightsBoundNavigation = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("HttpURI", C41062e.m123518e("HttpURI")).m146496c(c43679w.m137115a()).m146494a());
        __nextPage = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("HttpURI", C41062e.m123518e("HttpURI")).m146496c(c43679w.m137115a()).m146494a());
        __packagesUrl = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("dialogId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("nextPage", C46503v.m146498b(companion2.m155782a())).m146486e(listM123530q8).m146484c(), new C46499t.a("packagesUrl", companion2.m155782a()).m146486e(listM123530q9).m146484c());
        __onFlightsNavigateToDetails = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("age", bf1.INSTANCE.m147782a()).m146484c(), new C46499t.a("type", C46503v.m146498b(fp3.INSTANCE.m150108a())).m146484c());
        __travelers = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("offerToken", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("productTokens", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.m149368a())))).m146484c(), new C46499t.a("travelers", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(cp3.INSTANCE.m148438a())))).m146486e(listM123530q11).m146484c());
        __flightNaturalKey = listM123530q12;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("flightNaturalKey", C46503v.m146498b(oy0.INSTANCE.m155293a())).m146486e(listM123530q12).m146484c());
        __flightsOfferNaturalKeys = listM123518e4;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("flightsOfferNaturalKeys", C46503v.m146498b(x71.INSTANCE.m162156a())).m146486e(listM123518e4).m146484c(), new C46499t.a("multiItemPriceToken", companion.m149368a()).m146484c(), new C46499t.a("multiItemSessionId", C46503v.m146498b(companion.m149368a())).m146484c());
        __onMultiItemSelectProducts = listM123530q13;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a("packageOfferId", C46503v.m146498b(companion.m149368a())).m146484c());
        __onMultiItemSelectPackage = listM123518e5;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("freePmpCustomerPlacement", companion.m149368a()).m146484c(), new C46499t.a("selectedProductId", companion.m149368a()).m146484c());
        __insuranceCriteria = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("insuranceCriteria", gq1.INSTANCE.m150660a()).m146486e(listM123530q14).m146484c(), new C46499t.a("jcid", companion.m149368a()).m146482a("jcidValue").m146484c(), new C46499t.a("checkedAccessibilityAnnouncement", companion.m149368a()).m146484c(), new C46499t.a("uncheckedAccessibilityAnnouncement", companion.m149368a()).m146484c());
        __onInsuranceSwitchToggleAction = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsClickStreamAnalytics", C41062e.m123518e("FlightsClickStreamAnalytics")).m146496c(c55824z.m174096a()).m146494a());
        __egcsAnalytics = listM123530q16;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("analyticsList", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(a10.INSTANCE.m147017a())))).m146486e(listM123530q).m146484c(), new C46501u.a("FlightsTriggerDialogOrSheetAction", C41062e.m123518e("FlightsTriggerDialogOrSheetAction")).m146496c(listM123530q2).m146494a(), new C46501u.a("FlightsCreditSelectionAction", C41062e.m123518e("FlightsCreditSelectionAction")).m146496c(listM123518e).m146494a(), new C46501u.a("FlightsResourceLinkAction", C41062e.m123518e("FlightsResourceLinkAction")).m146496c(listM123530q5).m146494a(), new C46501u.a("FlightsSelectionAction", C41062e.m123518e("FlightsSelectionAction")).m146496c(listM123518e2).m146494a(), new C46501u.a("FlightsSearchCriteriaChangeAction", C41062e.m123518e("FlightsSearchCriteriaChangeAction")).m146496c(listM123518e3).m146494a(), new C46501u.a("FlightsBoundNavigation", C41062e.m123518e("FlightsBoundNavigation")).m146496c(listM123530q7).m146494a(), new C46501u.a("FlightsNavigateToDetails", C41062e.m123518e("FlightsNavigateToDetails")).m146496c(listM123530q10).m146494a(), new C46501u.a("MultiItemSelectProducts", C41062e.m123518e("MultiItemSelectProducts")).m146496c(listM123530q13).m146494a(), new C46501u.a("MultiItemSelectPackage", C41062e.m123518e("MultiItemSelectPackage")).m146496c(listM123518e5).m146494a(), new C46501u.a("InsuranceSwitchToggleAction", C41062e.m123518e("InsuranceSwitchToggleAction")).m146496c(listM123530q15).m146494a(), new C46499t.a("egcsAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion3.m149733a())))).m146486e(listM123530q16).m146484c());
        f221185x = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m174061a() {
        return __root;
    }
}
