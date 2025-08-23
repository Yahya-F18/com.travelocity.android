package mq;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.c51;
import md0.d51;
import md0.ef1;
import md0.ey2;
import md0.f31;
import md0.hd1;
import md0.hk0;
import md0.j81;
import md0.k81;
import md0.l91;
import md0.lz0;
import md0.n11;
import md0.nd1;
import md0.oy0;
import md0.p51;
import md0.r41;
import md0.s01;
import md0.sq4;
import md0.t01;
import md0.th1;
import md0.x71;
import md0.ye1;
import md0.yz0;
import org.jetbrains.annotations.NotNull;
import p750xr.C83655k2;
import p790yw.C86219a;
import p790yw.C86221c;
import p790yw.C86239u;

/* compiled from: FlightsFareChoiceInformationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bF\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0007R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010\u0007R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0007R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0007R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010\u0007R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0007R\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\bG\u0010\u0007\u001a\u0004\bH\u0010I¨\u0006K"}, m122960d2 = {"Lmq/w0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__heading", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__displayAnalytics", "d", "__graphic", "e", "__badges", PhoneLaunchActivity.TAG, "__selectFareAction", "g", "__fareScrollAnalytics", "h", "__chooseFareAction", "i", "__icon", "j", "__amenities", "k", "__collapsedRules", "l", "__icon1", "m", "__amenities1", "n", "__rules", "o", "__expandedRules", "p", "__amenityHierarchyRules", "q", "__formattedMainPrice", "r", "__formattedPrice", "s", "__showMoreAmenitiesToggle", "t", "__baggageFeesInformation", "u", "__recommendation", Defaults.ABLY_VERSION_PARAM, "__items", "w", "__messages", "x", "__displayAction", "y", "__displayAnalytics1", "z", "__onViewedAnalytics", "A", "__changeCancellationMessages", "B", "__flightNaturalKey", "C", "__packagedProductsNaturalKeys", "D", "__flightsOfferNaturalKeys", "E", "__fares", "F", "__dialogs", "G", "__priceMatchPromiseDialogs", "H", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq.w0 */
/* loaded from: classes14.dex */
public final class C53002w0 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __changeCancellationMessages;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightNaturalKey;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __packagedProductsNaturalKeys;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsOfferNaturalKeys;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __fares;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialogs;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceMatchPromiseDialogs;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: a */
    @NotNull
    public static final C53002w0 f212455a = new C53002w0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __graphic;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badges;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __selectFareAction;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __fareScrollAnalytics;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __chooseFareAction;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __amenities;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __collapsedRules;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon1;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __amenities1;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __rules;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __expandedRules;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __amenityHierarchyRules;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __formattedMainPrice;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __formattedPrice;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __showMoreAmenitiesToggle;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __baggageFeesInformation;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __recommendation;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __messages;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAction;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAnalytics1;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onViewedAnalytics;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("longMessage", C46503v.m146498b(companion.m149368a())).m146484c());
        __heading = listM123518e;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics"));
        C52920b0 c52920b0 = C52920b0.f212046a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c52920b0.m166405a()).m146494a());
        __displayAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("UIGraphic", C41063f.m123530q("Icon", "Illustration", "Mark")).m146496c(C52990s2.f212365a.m166475a()).m146494a());
        __graphic = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("graphic", sq4.INSTANCE.m158149a()).m146486e(listM123530q2).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c(), new C46499t.a("theme", companion.m149368a()).m146484c());
        __badges = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("FlightsAction", C41062e.m123518e("FlightsAction"));
        C53007y c53007y = C53007y.f212499a;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c53007y.m166492a()).m146494a());
        __selectFareAction = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(c52920b0.m166405a()).m146494a());
        __fareScrollAnalytics = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAction", C41062e.m123518e("FlightsAction")).m146496c(c53007y.m166492a()).m146494a());
        __chooseFareAction = listM123530q6;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c());
        __icon = listM123518e2;
        th1.Companion companion2 = th1.INSTANCE;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a(IconElement.JSON_PROPERTY_ICON, C46503v.m146498b(companion2.m158586a())).m146486e(listM123518e2).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c());
        __amenities = listM123530q7;
        r41.Companion companion3 = r41.INSTANCE;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a(Constants.HOTEL_FILTER_AMENITIES_KEY, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion3.m156586a())))).m146486e(listM123530q7).m146484c());
        __collapsedRules = listM123518e3;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c());
        __icon1 = listM123518e4;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a(IconElement.JSON_PROPERTY_ICON, C46503v.m146498b(companion2.m158586a())).m146486e(listM123518e4).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c());
        __amenities1 = listM123530q8;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a(Constants.HOTEL_FILTER_AMENITIES_KEY, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion3.m156586a())))).m146486e(listM123530q8).m146484c());
        __rules = listM123518e5;
        C46499t c46499tM146484c3 = new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c();
        c51.Companion companion4 = c51.INSTANCE;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(c46499tM146484c3, new C46499t.a("rules", C46503v.m146498b(companion4.m148142a())).m146486e(listM123518e5).m146484c());
        __expandedRules = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsJourneyAmenitiesWithLabel", C41062e.m123518e("FlightsJourneyAmenitiesWithLabel")).m146496c(C52921b1.f212048a.m166406a()).m146494a());
        __amenityHierarchyRules = listM123530q10;
        List<AbstractC46511z> listM123518e6 = C41062e.m123518e(new C46499t.a("completeText", C46503v.m146498b(companion.m149368a())).m146484c());
        __formattedMainPrice = listM123518e6;
        List<AbstractC46511z> listM123518e7 = C41062e.m123518e(new C46499t.a("completeText", C46503v.m146498b(companion.m149368a())).m146484c());
        __formattedPrice = listM123518e7;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("FlightsToggle", C41062e.m123518e("FlightsToggle"));
        C83655k2 c83655k2 = C83655k2.f344992a;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(c46499tM146484c4, aVar3.m146496c(c83655k2.m263593a()).m146494a());
        __showMoreAmenitiesToggle = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsBaggageInformation", C41062e.m123518e("FlightsBaggageInformation")).m146496c(C52915a.f212025a.m166400a()).m146494a());
        __baggageFeesInformation = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c(), new C46499t.a("type", C46503v.m146498b(t01.INSTANCE.m158306a())).m146484c());
        __recommendation = listM123530q13;
        List<AbstractC46511z> listM123518e8 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __items = listM123518e8;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("completeText", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(k81.INSTANCE.m152589a())))).m146486e(listM123518e8).m146484c());
        __messages = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsToggle", C41062e.m123518e("FlightsToggle")).m146496c(c83655k2.m263593a()).m146494a());
        __displayAction = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(c52920b0.m166405a()).m146494a());
        __displayAnalytics1 = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(c52920b0.m166405a()).m146494a());
        __onViewedAnalytics = listM123530q17;
        C46499t c46499tM146484c5 = new C46499t.a("heading", companion.m149368a()).m146484c();
        j81.Companion companion5 = j81.INSTANCE;
        C46499t c46499tM146484c6 = new C46499t.a(C20312i.f69494e, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion5.m152026a())))).m146486e(listM123530q14).m146484c();
        nd1.Companion companion6 = nd1.INSTANCE;
        C46499t c46499tM146484c7 = new C46499t.a("displayAction", companion6.m154349a()).m146486e(listM123530q15).m146484c();
        yz0.Companion companion7 = yz0.INSTANCE;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, new C46499t.a("displayAnalytics", companion7.m163129a()).m146486e(listM123530q16).m146484c(), new C46499t.a("onViewedAnalytics", companion7.m163129a()).m146486e(listM123530q17).m146484c());
        __changeCancellationMessages = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightNaturalKey", C41062e.m123518e("FlightNaturalKey")).m146496c(C86221c.f355889a.m270696a()).m146494a());
        __flightNaturalKey = listM123530q19;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyNaturalKey", C41062e.m123518e("PropertyNaturalKey")).m146496c(C86239u.f355980a.m270714a()).m146494a(), new C46501u.a("CarNaturalKey", C41062e.m123518e("CarNaturalKey")).m146496c(C86219a.f355878a.m270694a()).m146494a());
        __packagedProductsNaturalKeys = listM123530q20;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a("flightNaturalKey", C46503v.m146498b(oy0.INSTANCE.m155293a())).m146486e(listM123530q19).m146484c(), new C46499t.a("packagedProductsNaturalKeys", C46503v.m146497a(C46503v.m146498b(ey2.INSTANCE.m149671a()))).m146486e(listM123530q20).m146484c());
        __flightsOfferNaturalKeys = listM123530q21;
        C46499t c46499tM146484c8 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("name", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c10 = new C46499t.a("accessibilityMessage", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c11 = new C46499t.a(ConditionArgument.JSON_PROPERTY_IDENTIFIER, C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c12 = new C46499t.a(FlightsConstants.UPSELL_OFFER_TOKEN, C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c13 = new C46499t.a("selected", C46503v.m146498b(ye1.INSTANCE.m162790a())).m146484c();
        C46499t c46499tM146484c14 = new C46499t.a("cabinClass", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c15 = new C46499t.a("cabinClassAndBookingCodes", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c();
        C46499t c46499tM146484c16 = new C46499t.a("badges", C46503v.m146497a(C46503v.m146498b(hk0.INSTANCE.m151098a()))).m146486e(listM123530q3).m146484c();
        lz0.Companion companion8 = lz0.INSTANCE;
        C46499t c46499tM146484c17 = new C46499t.a("selectFareAction", C46503v.m146498b(companion8.m153558a())).m146486e(listM123530q4).m146484c();
        C46499t c46499tM146484c18 = new C46499t.a("fareScrollAnalytics", C46503v.m146498b(companion7.m163129a())).m146486e(listM123530q5).m146484c();
        C46499t c46499tM146484c19 = new C46499t.a("totalPrice", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c20 = new C46499t.a("chooseFareAction", C46503v.m146498b(companion8.m153558a())).m146486e(listM123530q6).m146484c();
        C46499t c46499tM146484c21 = new C46499t.a("collapsedRules", C46503v.m146498b(companion4.m148142a())).m146486e(listM123518e3).m146484c();
        d51.Companion companion9 = d51.INSTANCE;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(c46499tM146484c8, c46499tM146484c9, c46499tM146484c10, c46499tM146484c11, c46499tM146484c12, c46499tM146484c13, c46499tM146484c14, c46499tM146484c15, c46499tM146484c16, c46499tM146484c17, c46499tM146484c18, c46499tM146484c19, c46499tM146484c20, c46499tM146484c21, new C46499t.a("expandedRules", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion9.m148694a())))).m146486e(listM123530q9).m146484c(), new C46499t.a("amenityHierarchyRules", C46503v.m146497a(C46503v.m146498b(companion9.m148694a()))).m146486e(listM123530q10).m146484c(), new C46499t.a("formattedMainPrice", C46503v.m146498b(companion5.m152026a())).m146486e(listM123518e6).m146484c(), new C46499t.a("formattedPrice", C46503v.m146498b(companion5.m152026a())).m146486e(listM123518e7).m146484c(), new C46499t.a("showMoreAmenitiesToggle", companion6.m154349a()).m146486e(listM123530q11).m146484c(), new C46499t.a("baggageFeesInformation", C46503v.m146498b(n11.INSTANCE.m154180a())).m146486e(listM123530q12).m146484c(), new C46499t.a("recommendation", s01.INSTANCE.m157056a()).m146486e(listM123530q13).m146484c(), new C46499t.a("changeCancellationMessages", hd1.INSTANCE.m151011a()).m146486e(listM123530q18).m146484c(), new C46499t.a("multiItemPriceToken", companion.m149368a()).m146484c(), new C46499t.a("packageOfferId", companion.m149368a()).m146484c(), new C46499t.a("flightsOfferNaturalKeys", x71.INSTANCE.m162156a()).m146486e(listM123530q21).m146484c(), new C46501u.a("FlightsPMPJourneyFare", C41062e.m123518e("FlightsPMPJourneyFare")).m146496c(C52981q1.f212334a.m166466a()).m146494a());
        __fares = listM123530q22;
        List<AbstractC46511z> listM123530q23 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDialog", C41062e.m123518e("FlightsDialog")).m146496c(C52976p0.f212316a.m166461a()).m146494a());
        __dialogs = listM123530q23;
        List<AbstractC46511z> listM123530q24 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDialog", C41062e.m123518e("FlightsDialog")).m146496c(C52954j2.f212214a.m166439a()).m146494a());
        __priceMatchPromiseDialogs = listM123530q24;
        C46499t c46499tM146484c22 = new C46499t.a("heading", C46503v.m146498b(l91.INSTANCE.m153165a())).m146486e(listM123518e).m146484c();
        C46499t c46499tM146484c23 = new C46499t.a(GrowthMobileProviderImpl.MESSAGE, C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c24 = new C46499t.a("tripTypePerTraveler", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c25 = new C46499t.a("displayAnalytics", C46503v.m146498b(companion7.m163129a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c26 = new C46499t.a("fares", C46503v.m146497a(C46503v.m146498b(p51.INSTANCE.m155420a()))).m146486e(listM123530q22).m146484c();
        f31.Companion companion10 = f31.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c22, c46499tM146484c23, c46499tM146484c24, c46499tM146484c25, c46499tM146484c26, new C46499t.a("dialogs", C46503v.m146497a(C46503v.m146498b(companion10.m149753a()))).m146486e(listM123530q23).m146484c(), new C46499t.a("priceMatchPromiseDialogs", C46503v.m146497a(C46503v.m146498b(companion10.m149753a()))).m146486e(listM123530q24).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166487a() {
        return __root;
    }
}
