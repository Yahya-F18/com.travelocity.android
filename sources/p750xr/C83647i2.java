package p750xr;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import md0.b31;
import md0.ef1;
import md0.fq0;
import md0.g21;
import md0.g91;
import md0.hd1;
import md0.hk0;
import md0.j81;
import md0.k81;
import md0.l31;
import md0.l81;
import md0.no0;
import md0.p41;
import md0.qr4;
import md0.s61;
import md0.s81;
import md0.u71;
import md0.u82;
import md0.ub1;
import md0.v31;
import md0.v41;
import md0.vb1;
import md0.w31;
import md0.w71;
import md0.wz0;
import md0.x41;
import md0.xm1;
import md0.y71;
import md0.yz0;
import md0.z71;
import mq.C52916a0;
import mq.C52920b0;
import mq.C52952j0;
import mq.C52988s0;
import org.jetbrains.annotations.NotNull;
import p016ak.C1200k;
import p247fs.C27941c;
import p288he.C31887f;
import p288he.C31901i1;
import p405le.C43643d;
import p405le.C43644d0;

/* compiled from: FlightsStandardOfferSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bH\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0007R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010\u0007R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0007R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0007R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010\u0007R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0007R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010\u0007R\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\bI\u0010\u0007\u001a\u0004\bJ\u0010K¨\u0006M"}, m122960d2 = {"Lxr/i2;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__detailsAndFares", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__items", "d", "__departureAndArrivalTime", "e", "__image", PhoneLaunchActivity.TAG, "__airlines", "g", "__airlineAmenityGroups", "h", "__onViewedAnalytics", "i", "__displayAction", "j", "__hygieneAmenitiesPresentation", "k", "__trigger", "l", "__dialogSheet", "m", "__journeys", "n", "__priceDisplay", "o", "__mainPrice", "p", "__subPrice", "q", "__mark", "r", "__loyaltyEarnMessage", "s", "__priceLockup", "t", "__subTexts", "u", "__pricingInformation", Defaults.ABLY_VERSION_PARAM, "__badgesList", "w", "__onViewedAnalyticsList", "x", "__onCollapseAnalytics", "y", "__onExpandAnalytics", "z", "__flightsOfferAnalytics", "A", "__onClickAnalyticsList", "B", "__sponsoredAirline", "C", "__sheet", "D", "__clientAction", "E", "__actionLink", "F", "__offerInfoLink", "G", "__sponsoredUpsell", "H", "__flightsShoppingOfferContent", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xr.i2 */
/* loaded from: classes14.dex */
public final class C83647i2 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onClickAnalyticsList;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sponsoredAirline;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sheet;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientAction;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actionLink;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __offerInfoLink;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __sponsoredUpsell;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsShoppingOfferContent;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: a */
    @NotNull
    public static final C83647i2 f344945a = new C83647i2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __detailsAndFares;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __departureAndArrivalTime;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __airlines;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __airlineAmenityGroups;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onViewedAnalytics;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAction;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __hygieneAmenitiesPresentation;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __trigger;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialogSheet;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __journeys;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceDisplay;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mainPrice;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subPrice;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mark;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __loyaltyEarnMessage;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceLockup;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subTexts;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pricingInformation;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badgesList;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onViewedAnalyticsList;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onCollapseAnalytics;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onExpandAnalytics;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsOfferAnalytics;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDetailsAndFaresPresentation", C41062e.m123518e("FlightsDetailsAndFaresPresentation")).m146496c(C83681r0.f345134a.m263619a()).m146494a());
        __detailsAndFares = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("styles", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(l81.INSTANCE.m153152a())))).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __items = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(k81.INSTANCE.m152589a())))).m146486e(listM123530q2).m146484c());
        __departureAndArrivalTime = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("url", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146484c());
        __image = listM123518e2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, C46503v.m146498b(xm1.INSTANCE.m162376a())).m146486e(listM123518e2).m146484c());
        __airlines = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAirlineAmenityGroup", C41062e.m123518e("FlightsAirlineAmenityGroup")).m146496c(C52916a0.f212030a.m166401a()).m146494a());
        __airlineAmenityGroups = listM123530q4;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics"));
        C52920b0 c52920b0 = C52920b0.f212046a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c52920b0.m166405a()).m146494a());
        __onViewedAnalytics = listM123530q5;
        C46499t c46499tM146484c2 = new C46499t.a("heading", companion.m149368a()).m146484c();
        yz0.Companion companion2 = yz0.INSTANCE;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("onViewedAnalytics", companion2.m163129a()).m146486e(listM123530q5).m146484c());
        __displayAction = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("airlineAmenityGroups", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(wz0.INSTANCE.m161993a())))).m146486e(listM123530q4).m146484c(), new C46499t.a("disclaimerMessage", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("displayAction", hd1.INSTANCE.m151011a()).m146486e(listM123530q6).m146484c());
        __hygieneAmenitiesPresentation = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsExperienceDialogTrigger", C41062e.m123518e("FlightsExperienceDialogTrigger")).m146496c(C83701w0.f345238a.m263639a()).m146494a());
        __trigger = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDialogSheet", C41062e.m123518e("FlightsDialogSheet")).m146496c(C83696v.f345223a.m263634a()).m146494a());
        __dialogSheet = listM123530q9;
        C46499t c46499tM146484c3 = new C46499t.a("detailsAndFares", b31.INSTANCE.m147618a()).m146486e(listM123530q).m146484c();
        j81.Companion companion3 = j81.INSTANCE;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(c46499tM146484c3, new C46499t.a("departureAndArrivalTime", C46503v.m146498b(companion3.m152026a())).m146486e(listM123518e).m146484c(), new C46499t.a("differentDayArrival", companion.m149368a()).m146484c(), new C46499t.a("departureAndArrivalLocations", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("durationAndStops", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("flightOperatedBy", companion.m149368a()).m146484c(), new C46499t.a("layoverInformation", companion.m149368a()).m146484c(), new C46499t.a("airlines", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(v41.INSTANCE.m160994a())))).m146486e(listM123530q3).m146484c(), new C46499t.a("urgencyMessage", companion.m149368a()).m146484c(), new C46499t.a("hygieneAmenitiesMessage", companion.m149368a()).m146484c(), new C46499t.a("hygieneAmenitiesPresentation", p41.INSTANCE.m155404a()).m146486e(listM123530q7).m146484c(), new C46499t.a("trigger", w31.INSTANCE.m161547a()).m146486e(listM123530q8).m146484c(), new C46499t.a("dialogSheet", l31.INSTANCE.m153071a()).m146486e(listM123530q9).m146484c());
        __journeys = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsPriceDisplay", C41062e.m123518e("FlightsPriceDisplay")).m146496c(C1200k.f6116a.m3745a()).m146494a());
        __priceDisplay = listM123530q11;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("completeText", C46503v.m146498b(companion.m149368a())).m146484c());
        __mainPrice = listM123518e3;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("completeText", C46503v.m146498b(companion.m149368a())).m146484c());
        __subPrice = listM123518e4;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(C43644d0.f174770a.m137080a()).m146494a());
        __mark = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("subLabel", companion.m149368a()).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("mark", u82.INSTANCE.m159029a()).m146486e(listM123530q12).m146484c());
        __loyaltyEarnMessage = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSPriceLockup", C41062e.m123518e("EGDSPriceLockup")).m146496c(C31901i1.f119911a.m94588a()).m146494a());
        __priceLockup = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(C52988s0.f212358a.m166473a()).m146494a());
        __subTexts = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("mainPrice", C46503v.m146498b(companion3.m152026a())).m146486e(listM123518e3).m146484c(), new C46499t.a("subPrice", companion3.m152026a()).m146486e(listM123518e4).m146484c(), new C46499t.a("loyaltyEarnMessage", s61.INSTANCE.m157147a()).m146486e(listM123530q13).m146484c(), new C46499t.a("tripType", companion.m149368a()).m146484c(), new C46499t.a("priceLockup", C46503v.m146498b(no0.INSTANCE.m154523a())).m146486e(listM123530q14).m146484c(), new C46499t.a("subText", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c(), new C46499t.a("subTexts", C46503v.m146497a(C46503v.m146498b(fq0.INSTANCE.m150115a()))).m146486e(listM123530q15).m146484c());
        __pricingInformation = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBadge", C41063f.m123530q("EGDSBadgeNotification", "EGDSLoyaltyBadge", "EGDSProgramBadge", "EGDSStandardBadge")).m146496c(C31887f.f119866a.m94574a()).m146494a());
        __badgesList = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(c52920b0.m166405a()).m146494a());
        __onViewedAnalyticsList = listM123530q18;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(c46499tM146484c4, aVar2.m146496c(c43643d.m137079a()).m146494a());
        __onCollapseAnalytics = listM123530q19;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __onExpandAnalytics = listM123530q20;
        C46499t c46499tM146484c5 = new C46499t.a("onViewedAnalyticsList", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m163129a())))).m146486e(listM123530q18).m146484c();
        a10.Companion companion4 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(c46499tM146484c5, new C46499t.a("onCollapseAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion4.m147017a())))).m146486e(listM123530q19).m146484c(), new C46499t.a("onExpandAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion4.m147017a())))).m146486e(listM123530q20).m146484c());
        __flightsOfferAnalytics = listM123530q21;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(c52920b0.m166405a()).m146494a());
        __onClickAnalyticsList = listM123530q22;
        List<AbstractC46511z> listM123530q23 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsOfferSponsoredAirline", C41062e.m123518e("FlightsOfferSponsoredAirline")).m146496c(C83674p1.f345085a.m263612a()).m146494a());
        __sponsoredAirline = listM123530q23;
        List<AbstractC46511z> listM123530q24 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsSheetType", C41062e.m123518e("FlightsSheetType")).m146496c(C27941c.f103489a.m83255a()).m146494a());
        __sheet = listM123530q24;
        List<AbstractC46511z> listM123530q25 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsClickAction", C41062e.m123518e("FlightsClickAction")).m146496c(C52952j0.f212209a.m166437a()).m146494a());
        __clientAction = listM123530q25;
        List<AbstractC46511z> listM123530q26 = C41063f.m123530q(new C46499t.a("primary", companion.m149368a()).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("clientAction", C46503v.m146498b(g21.INSTANCE.m150284a())).m146486e(listM123530q25).m146484c());
        __actionLink = listM123530q26;
        List<AbstractC46511z> listM123530q27 = C41063f.m123530q(new C46499t.a("sheet", ub1.INSTANCE.m159069a()).m146486e(listM123530q24).m146484c(), new C46499t.a("actionLink", C46503v.m146498b(v31.INSTANCE.m159530a())).m146486e(listM123530q26).m146484c());
        __offerInfoLink = listM123530q27;
        List<AbstractC46511z> listM123530q28 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsOfferSponsoredUpsell", C41062e.m123518e("FlightsOfferSponsoredUpsell")).m146496c(C83678q1.f345107a.m263616a()).m146494a());
        __sponsoredUpsell = listM123530q28;
        List<AbstractC46511z> listM123530q29 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsShoppingOfferContent", C41062e.m123518e("FlightsShoppingOfferContent")).m146496c(C83706x1.f345264a.m263644a()).m146494a());
        __flightsShoppingOfferContent = listM123530q29;
        __root = C41063f.m123530q(new C46499t.a("pinnedOfferMessage", companion.m149368a()).m146484c(), new C46499t.a("journeyContinuationId", companion.m149368a()).m146484c(), new C46499t.a("journeys", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(w71.INSTANCE.m161605a())))).m146486e(listM123530q10).m146484c(), new C46499t.a("priceDisplay", s81.INSTANCE.m157179a()).m146486e(listM123530q11).m146484c(), new C46499t.a("pricingInformation", C46503v.m146498b(g91.INSTANCE.m150408a())).m146486e(listM123530q16).m146484c(), new C46499t.a("badgesList", C46503v.m146497a(C46503v.m146498b(hk0.INSTANCE.m151098a()))).m146486e(listM123530q17).m146484c(), new C46499t.a("flightsOfferAnalytics", C46503v.m146498b(u71.INSTANCE.m159015a())).m146486e(listM123530q21).m146484c(), new C46499t.a("onClickAnalyticsList", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m163129a())))).m146486e(listM123530q22).m146484c(), new C46499t.a("accessibilityMessage", companion.m149368a()).m146484c(), new C46499t.a("offerIdentifier", companion.m149368a()).m146484c(), new C46499t.a("sponsoredAirline", y71.INSTANCE.m162690a()).m146486e(listM123530q23).m146484c(), new C46499t.a("offerInfoLink", x41.INSTANCE.m162112a()).m146486e(listM123530q27).m146484c(), new C46499t.a("sponsoredUpsell", z71.INSTANCE.m163258a()).m146486e(listM123530q28).m146484c(), new C46499t.a("flightsShoppingOfferContent", vb1.INSTANCE.m161095a()).m146486e(listM123530q29).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m263585a() {
        return __root;
    }
}
