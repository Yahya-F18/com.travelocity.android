package p625ty;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import ma.CompiledCondition;
import md0.a23;
import md0.ak0;
import md0.av2;
import md0.bf1;
import md0.cv2;
import md0.ef1;
import md0.el3;
import md0.ex0;
import md0.i32;
import md0.j22;
import md0.j43;
import md0.k22;
import md0.lz2;
import md0.mv2;
import md0.nz2;
import md0.oz2;
import md0.p45;
import md0.r82;
import md0.rv2;
import md0.s13;
import md0.sv2;
import md0.tc2;
import md0.v13;
import md0.w02;
import md0.ye1;
import md0.z13;
import md0.ze1;
import org.jetbrains.annotations.NotNull;
import p016ak.C1239y;
import py.C61592h1;
import sx.C70135a2;
import sx.C70159g2;

/* compiled from: OfferSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b2\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001d\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0007\u001a\u0004\b4\u00105¨\u00067"}, m122960d2 = {"Lty/j1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__action", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__availability", "d", "__cancellationWindow", "e", "__cancellationPolicy", PhoneLaunchActivity.TAG, "__deposit", "g", "__dynamicRateRule", "h", "__fees", "i", "__dailyFees", "j", "__totalFees", "k", "__mandatoryFees", "l", "__offerBookButton", "m", "__priceBreakDownSummary", "n", "__pricePresentation", "o", "__pricePresentationDialog", "p", "__price", "q", "__options", "r", "__lead", "s", "__priceAfterLoyaltyPointsApplied", "t", "__pricingScheme", "u", "__propertyNaturalKeys", Defaults.ABLY_VERSION_PARAM, "__action1", "w", "__lodgingPrepareCheckout", "x", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.j1 */
/* loaded from: classes15.dex */
public final class C74441j1 {

    /* renamed from: a */
    @NotNull
    public static final C74441j1 f300830a = new C74441j1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __availability;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cancellationWindow;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cancellationPolicy;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __deposit;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dynamicRateRule;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __fees;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dailyFees;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __totalFees;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mandatoryFees;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __offerBookButton;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceBreakDownSummary;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pricePresentation;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pricePresentationDialog;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __price;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __options;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __lead;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceAfterLoyaltyPointsApplied;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pricingScheme;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyNaturalKeys;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action1;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __lodgingPrepareCheckout;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("SelectPackageActionInput", C41062e.m123518e("SelectPackageActionInput")).m146496c(C74402c4.f300562a.m234453a()).m146494a());
        __action = listM123530q;
        ye1.Companion companion2 = ye1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("available", C46503v.m146498b(companion2.m162790a())).m146484c();
        bf1.Companion companion3 = bf1.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, new C46499t.a("minRoomsLeft", companion3.m147782a()).m146484c(), new C46499t.a("scarcityMessage", companion.m149368a()).m146484c());
        __availability = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("day", C46503v.m146498b(companion3.m147782a())).m146484c(), new C46499t.a("hour", C46503v.m146498b(companion3.m147782a())).m146484c(), new C46499t.a("minute", C46503v.m146498b(companion3.m147782a())).m146484c(), new C46499t.a("month", C46503v.m146498b(companion3.m147782a())).m146484c(), new C46499t.a("year", C46503v.m146498b(companion3.m147782a())).m146484c(), new C46499t.a("fullDateFormat", companion.m149368a()).m146484c());
        __cancellationWindow = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("cancellationWindow", p45.INSTANCE.m155414a()).m146486e(listM123530q3).m146484c(), new C46499t.a("type", C46503v.m146498b(oz2.INSTANCE.m155316a())).m146484c());
        __cancellationPolicy = listM123530q4;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("amount", C46503v.m146498b(ze1.INSTANCE.m163346a())).m146484c());
        __deposit = listM123518e;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("description", companion.m149368a()).m146484c(), new C46499t.a("discountPercent", companion3.m147782a()).m146484c(), new C46499t.a("discountType", j43.INSTANCE.m151970a()).m146484c());
        __dynamicRateRule = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("included", companion2.m162790a()).m146484c(), new C46499t.a("description", companion.m149368a()).m146484c());
        __fees = listM123530q6;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Money", C41062e.m123518e("Money"));
        C1239y c1239y = C1239y.f6337a;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c2, aVar.m146496c(c1239y.m3784a()).m146494a());
        __dailyFees = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Money", C41062e.m123518e("Money")).m146496c(c1239y.m3784a()).m146494a());
        __totalFees = listM123530q8;
        tc2.Companion companion4 = tc2.INSTANCE;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("dailyFees", C46503v.m146498b(companion4.m158518a())).m146486e(listM123530q7).m146484c(), new C46499t.a("totalFees", C46503v.m146498b(companion4.m158518a())).m146486e(listM123530q8).m146484c());
        __mandatoryFees = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingForm", C41062e.m123518e("LodgingForm")).m146496c(C74446k0.f300874a.m234497a()).m146494a());
        __offerBookButton = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceSummary", C41062e.m123518e("PriceSummary")).m146496c(C74489r1.f301128a.m234540a()).m146494a());
        __priceBreakDownSummary = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PricePresentation", C41062e.m123518e("PricePresentation")).m146496c(C70159g2.f280831a.m218868a()).m146494a());
        __pricePresentation = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PricePresentationDialog", C41062e.m123518e("PricePresentationDialog")).m146496c(C70135a2.f280735a.m218844a()).m146494a());
        __pricePresentationDialog = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyPrice", C41062e.m123518e("PropertyPrice")).m146496c(C74425g3.f300703a.m234476a()).m146494a());
        __price = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyPriceOption", C41062e.m123518e("PropertyPriceOption")).m146496c(C61592h1.f244948a.m192305a()).m146494a());
        __options = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Money", C41062e.m123518e("Money")).m146496c(c1239y.m3784a()).m146494a());
        __lead = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146497a(C46503v.m146498b(a23.INSTANCE.m147043a()))).m146486e(listM123530q15).m146484c(), new C46499t.a("lead", companion4.m158518a()).m146486e(listM123530q16).m146484c());
        __priceAfterLoyaltyPointsApplied = listM123530q17;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("type", C46503v.m146498b(sv2.INSTANCE.m158226a())).m146484c());
        __pricingScheme = listM123518e2;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyNaturalKey", C41062e.m123518e("PropertyNaturalKey")).m146496c(C74531z.f301470a.m234582a()).m146494a());
        __propertyNaturalKeys = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingPrepareCheckoutAction", C41062e.m123518e("LodgingPrepareCheckoutAction")).m146496c(C74488r0.f301119a.m234539a()).m146494a());
        __action1 = listM123530q19;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("action", C46503v.m146498b(k22.INSTANCE.m152500a())).m146486e(listM123530q19).m146484c());
        __lodgingPrepareCheckout = listM123518e3;
        C46499t c46499tM146484c3 = new C46499t.a("action", i32.INSTANCE.m151418a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("availability", lz2.INSTANCE.m153562a()).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("cancellationPolicy", nz2.INSTANCE.m154750a()).m146486e(listM123530q4).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("dealMarker", companion.m149368a()).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("deposit", companion4.m158518a()).m146486e(listM123518e).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("depositPolicies", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.m149368a())))).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("etpModalPolicies", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c();
        C46499t c46499tM146484c10 = new C46499t.a("dynamicRateRule", ak0.INSTANCE.m147283a()).m146486e(listM123530q5).m146484c();
        C46499t c46499tM146484c11 = new C46499t.a("fees", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(ex0.INSTANCE.m149650a())))).m146486e(listM123530q6).m146484c();
        C46499t c46499tM146484c12 = new C46499t.a("mandatoryFees", r82.INSTANCE.m156639a()).m146486e(listM123530q9).m146484c();
        C46499t c46499tM146484c13 = new C46499t.a("noCreditCard", C46503v.m146498b(companion2.m162790a())).m146484c();
        C46499t c46499tM146484c14 = new C46499t.a("offerBookButton", w02.INSTANCE.m161490a()).m146486e(listM123530q10).m146484c();
        C46499t c46499tM146484c15 = new C46499t.a("paymentModel", v13.INSTANCE.m159491a()).m146484c();
        C46499t c46499tM146484c16 = new C46499t.a("priceBreakDownSummary", mv2.INSTANCE.m154094a()).m146486e(listM123530q11).m146484c();
        C46499t c46499tM146484c17 = new C46499t.a("pricePresentation", av2.INSTANCE.m147469a()).m146485d(C41062e.m123518e(new CompiledCondition("includeLodgingOffersPriceDetails", false))).m146486e(listM123530q12).m146484c();
        C46499t c46499tM146484c18 = new C46499t.a("pricePresentationDialog", cv2.INSTANCE.m148529a()).m146485d(C41062e.m123518e(new CompiledCondition("includeLodgingOffersPriceDetails", false))).m146486e(listM123530q13).m146484c();
        C46499t c46499tM146484c19 = new C46499t.a("pointsApplied", companion.m149368a()).m146484c();
        z13.Companion companion5 = z13.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, c46499tM146484c10, c46499tM146484c11, c46499tM146484c12, c46499tM146484c13, c46499tM146484c14, c46499tM146484c15, c46499tM146484c16, c46499tM146484c17, c46499tM146484c18, c46499tM146484c19, new C46499t.a(AppsFlyerConstants.PRICE, companion5.m163167a()).m146486e(listM123530q14).m146484c(), new C46499t.a("priceAfterLoyaltyPointsApplied", companion5.m163167a()).m146486e(listM123530q17).m146484c(), new C46499t.a("pricingScheme", rv2.INSTANCE.m156992a()).m146486e(listM123518e2).m146484c(), new C46499t.a("propertyNaturalKeys", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(s13.INSTANCE.m157084a())))).m146486e(listM123530q18).m146484c(), new C46499t.a("roomTypeId", companion.m149368a()).m146484c(), new C46499t.a("showTotalPrice", companion2.m162790a()).m146484c(), new C46499t.a("sourceType", el3.INSTANCE.m149485a()).m146484c(), new C46499t.a("totalPriceMessage", companion.m149368a()).m146484c(), new C46499t.a("lodgingPrepareCheckout", j22.INSTANCE.m151923a()).m146486e(listM123518e3).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234492a() {
        return __root;
    }
}
