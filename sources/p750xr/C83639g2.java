package p750xr;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.b61;
import md0.ef1;
import md0.fq0;
import md0.hd1;
import md0.hk0;
import md0.i31;
import md0.kz0;
import md0.lz0;
import md0.s51;
import md0.sw0;
import md0.t51;
import md0.un3;
import md0.y21;
import md0.yz0;
import mq.C52920b0;
import mq.C52930d2;
import mq.C52931e;
import mq.C52937f1;
import mq.C52949i1;
import mq.C53007y;
import org.jetbrains.annotations.NotNull;
import p288he.C31887f;

/* compiled from: FlightsStandardFareSelectedJourneyDetailsSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b*\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0007\u001a\u0004\b,\u0010-¨\u0006/"}, m122960d2 = {"Lxr/g2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__fareDetails", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__flightsJourneyInformation", "d", "__changeFlight", "e", "__accessibilityActionMessage", PhoneLaunchActivity.TAG, "__clientSideAnalyticsList", "g", "__changeFare", "h", "__actions", "i", "__displayedAnalytics", "j", "__changeFlightDialog", "k", "__flightsJourneyPolicies", "l", "__badges", "m", "__flightsJourneyHeaders", "n", "__flightsJourneySummary", "o", "__journeyHighlights", "p", "__onViewedAnalyticsList", "q", "__text", "r", "__onTextWrapper", "s", "__upsellFareUpdatedMessage", "t", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xr.g2 */
/* loaded from: classes14.dex */
public final class C83639g2 {

    /* renamed from: a */
    @NotNull
    public static final C83639g2 f344893a = new C83639g2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __fareDetails;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsJourneyInformation;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __changeFlight;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __accessibilityActionMessage;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideAnalyticsList;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __changeFare;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actions;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayedAnalytics;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __changeFlightDialog;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsJourneyPolicies;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badges;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsJourneyHeaders;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsJourneySummary;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeyHighlights;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onViewedAnalyticsList;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __text;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onTextWrapper;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __upsellFareUpdatedMessage;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FareDetails", C41062e.m123518e("FareDetails")).m146496c(C83676q.f345097a.m263614a()).m146494a());
        __fareDetails = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDetailedJourneyInformation", C41062e.m123518e("FlightsDetailedJourneyInformation")).m146496c(C83638g1.f344886a.m263576a()).m146494a());
        __flightsJourneyInformation = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FlightsAction", C41062e.m123518e("FlightsAction"));
        C53007y c53007y = C53007y.f212499a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c53007y.m166492a()).m146494a());
        __changeFlight = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("onCompletion", companion.m149368a()).m146484c(), new C46499t.a("usage", companion.m149368a()).m146484c());
        __accessibilityActionMessage = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C52931e c52931e = C52931e.f212101a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c52931e.m166416a()).m146494a());
        __clientSideAnalyticsList = listM123530q5;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u c46501uM146494a = new C46501u.a("FlightsAction", C41062e.m123518e("FlightsAction")).m146496c(c53007y.m166492a()).m146494a();
        C46499t c46499tM146484c4 = new C46499t.a("accessibilityActionMessage", kz0.INSTANCE.m152995a()).m146486e(listM123530q4).m146484c();
        a10.Companion companion2 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(c46499tM146484c3, c46501uM146494a, c46499tM146484c4, new C46499t.a("clientSideAnalyticsList", C46503v.m146497a(C46503v.m146498b(companion2.m147017a()))).m146486e(listM123530q5).m146484c());
        __changeFare = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAction", C41062e.m123518e("FlightsAction")).m146496c(c53007y.m166492a()).m146494a());
        __actions = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(C52920b0.f212046a.m166405a()).m146494a());
        __displayedAnalytics = listM123530q8;
        lz0.Companion companion3 = lz0.INSTANCE;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("actions", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion3.m153558a())))).m146486e(listM123530q7).m146484c(), new C46499t.a(GrowthMobileProviderImpl.MESSAGE, companion.m149368a()).m146484c(), new C46499t.a("displayedAnalytics", yz0.INSTANCE.m163129a()).m146486e(listM123530q8).m146484c());
        __changeFlightDialog = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsTextSection", C41062e.m123518e("FlightsTextSection")).m146496c(C52930d2.f212097a.m166415a()).m146494a());
        __flightsJourneyPolicies = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBadge", C41063f.m123530q("EGDSBadgeNotification", "EGDSLoyaltyBadge", "EGDSProgramBadge", "EGDSStandardBadge")).m146496c(C31887f.f119866a.m94574a()).m146494a());
        __badges = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneyHeaders", C41062e.m123518e("FlightsJourneyHeaders")).m146496c(C52937f1.f212142a.m166422a()).m146494a());
        __flightsJourneyHeaders = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneySummary", C41063f.m123530q("FlightsBargainJourneySummary", "LoadedFlightsStandardJourneySummary", "LoadingFlightsStandardJourneySummary")).m146496c(C52949i1.f212195a.m166434a()).m146494a());
        __flightsJourneySummary = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("flightsJourneyHeaders", C46503v.m146498b(s51.INSTANCE.m157135a())).m146486e(listM123530q12).m146484c(), new C46499t.a("flightsJourneySummary", C46503v.m146498b(b61.INSTANCE.m147666a())).m146486e(listM123530q13).m146484c());
        __journeyHighlights = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c52931e.m166416a()).m146494a());
        __onViewedAnalyticsList = listM123530q15;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __text = listM123518e;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("accessibilityMessage", companion.m149368a()).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(fq0.INSTANCE.m150115a())).m146486e(listM123518e).m146484c());
        __onTextWrapper = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TextWrapper", C41062e.m123518e("TextWrapper")).m146496c(listM123530q16).m146494a());
        __upsellFareUpdatedMessage = listM123530q17;
        __root = C41063f.m123530q(new C46499t.a("fareDetails", C46503v.m146498b(sw0.INSTANCE.m158235a())).m146486e(listM123530q).m146484c(), new C46499t.a("flightsJourneyInformation", y21.INSTANCE.m162622a()).m146486e(listM123530q2).m146484c(), new C46499t.a("changeFlight", C46503v.m146498b(companion3.m153558a())).m146486e(listM123530q3).m146484c(), new C46499t.a("changeFare", companion3.m153558a()).m146486e(listM123530q6).m146484c(), new C46499t.a("changeFlightDialog", i31.INSTANCE.m151416a()).m146486e(listM123530q9).m146484c(), new C46499t.a("flightsJourneyPolicies", hd1.INSTANCE.m151011a()).m146486e(listM123530q10).m146484c(), new C46499t.a("badges", C46503v.m146497a(C46503v.m146498b(hk0.INSTANCE.m151098a()))).m146486e(listM123530q11).m146484c(), new C46499t.a("journeyHighlights", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(t51.INSTANCE.m158405a())))).m146486e(listM123530q14).m146484c(), new C46499t.a("onViewedAnalyticsList", C46503v.m146497a(C46503v.m146498b(companion2.m147017a()))).m146486e(listM123530q15).m146484c(), new C46499t.a("upsellFareUpdatedMessage", un3.INSTANCE.m159255a()).m146486e(listM123530q17).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m263577a() {
        return __root;
    }
}
