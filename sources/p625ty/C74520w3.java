package p625ty;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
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
import md0.C51324wk;
import md0.C51957zm;
import md0.EnumC50299rk;
import md0.a10;
import md0.ef1;
import md0.gt0;
import md0.i62;
import md0.j32;
import md0.l43;
import md0.m43;
import md0.n43;
import md0.n92;
import md0.o02;
import md0.p12;
import md0.t92;
import md0.th1;
import md0.up0;
import md0.w13;
import md0.wa3;
import md0.wf2;
import md0.x13;
import md0.y13;
import org.jetbrains.annotations.NotNull;
import p405le.C43672r0;
import p405le.C43680x;
import py.C61584f;
import py.C61588g0;
import py.C61600k0;

/* compiled from: RatePlanSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b0\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001d\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0007\u001a\u0004\b2\u00103¨\u00065"}, m122960d2 = {"Lty/w3;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__badge", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__icon", "d", "__amenities", "e", "__clientSideAnalytics", PhoneLaunchActivity.TAG, "__highlightedMessages", "g", "__priceDetails", "h", "__standardBadge1", "i", "__standardBadge", "j", "__loyaltyMessage", "k", "__loyaltyMessages", "l", "__descriptionsV2", "m", "__paymentReassuranceMessage", "n", "__paymentPolicy", "o", "__paymentReassuranceMessage1", "p", "__offerNotifications", "q", "__reserveCallToAction", "r", "__title", "s", "__subtitle", "t", "__etpDialogTopMessage", "u", "__etpPresentedEvent", Defaults.ABLY_VERSION_PARAM, "__shoppingButton", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.w3 */
/* loaded from: classes15.dex */
public final class C74520w3 {

    /* renamed from: a */
    @NotNull
    public static final C74520w3 f301394a = new C74520w3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __amenities;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideAnalytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __highlightedMessages;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceDetails;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __standardBadge1;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __standardBadge;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __loyaltyMessage;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __loyaltyMessages;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __descriptionsV2;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __paymentReassuranceMessage;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __paymentPolicy;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __paymentReassuranceMessage1;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __offerNotifications;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reserveCallToAction;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subtitle;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __etpDialogTopMessage;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __etpPresentedEvent;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingButton;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Badge", C41062e.m123518e("Badge")).m146496c(C61584f.f244857a.m192297a()).m146494a());
        __badge = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __icon = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("additionalInformation", companion.m149368a()).m146484c(), new C46499t.a("category", EnumC50299rk.INSTANCE.m156824a()).m146484c(), new C46499t.a("description", companion.m149368a()).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, th1.INSTANCE.m158586a()).m146486e(listM123530q2).m146484c());
        __amenities = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43672r0.f174872a.m137108a()).m146494a());
        __clientSideAnalytics = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingPlainDialog", C41062e.m123518e("LodgingPlainDialog")).m146496c(C74470o0.f301015a.m234521a()).m146494a());
        __highlightedMessages = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Offer", C41062e.m123518e("Offer")).m146496c(C74441j1.f300830a.m234492a()).m146494a());
        __priceDetails = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("theme", companion.m149368a()).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c());
        __standardBadge1 = listM123530q7;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("standardBadge", C46503v.m146498b(up0.INSTANCE.m159273a())).m146486e(listM123530q7).m146484c());
        __standardBadge = listM123518e;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("LodgingEnrichedMessage", C41062e.m123518e("LodgingEnrichedMessage"));
        C61600k0 c61600k0 = C61600k0.f244984a;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c61600k0.m192313a()).m146494a());
        __loyaltyMessage = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LoyaltyMessages", C41062e.m123518e("LoyaltyMessages")).m146496c(C74527y0.f301450a.m234578a()).m146494a());
        __loyaltyMessages = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyPaymentPolicyDescriptions", C41063f.m123530q("LodgingInstallmentPlan", "PropertyInfoContent")).m146496c(C74413e3.f300632a.m234464a()).m146494a());
        __descriptionsV2 = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingEnrichedMessage", C41062e.m123518e("LodgingEnrichedMessage")).m146496c(c61600k0.m192313a()).m146494a());
        __paymentReassuranceMessage = listM123530q11;
        C46499t c46499tM146484c2 = new C46499t.a(Constants.HOTEL_FILTER_PAYMENT_TYPE_KEY, C46503v.m146498b(y13.INSTANCE.m162611a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("heading", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("descriptionsV2", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(w13.INSTANCE.m161517a())))).m146486e(listM123530q10).m146484c();
        o02.Companion companion2 = o02.INSTANCE;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("paymentReassuranceMessage", companion2.m154764a()).m146486e(listM123530q11).m146484c());
        __paymentPolicy = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingEnrichedMessage", C41062e.m123518e("LodgingEnrichedMessage")).m146496c(c61600k0.m192313a()).m146494a());
        __paymentReassuranceMessage1 = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingNotificationsCard", C41062e.m123518e("LodgingNotificationsCard")).m146496c(C74435i1.f300790a.m234486a()).m146494a());
        __offerNotifications = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EtpDialog", C41062e.m123518e("EtpDialog")).m146496c(C74511v.f301344a.m234562a()).m146494a(), new C46501u.a("LodgingForm", C41062e.m123518e("LodgingForm")).m146496c(C74446k0.f300874a.m234497a()).m146494a(), new C46501u.a("DatelessCheckAvailability", C41062e.m123518e("DatelessCheckAvailability")).m146496c(C74487r.f301116a.m234538a()).m146494a());
        __reserveCallToAction = listM123530q15;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c());
        __title = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c());
        __subtitle = listM123518e3;
        C46499t c46499tM146484c5 = new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.m149368a()).m146484c();
        t92.Companion companion3 = t92.INSTANCE;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(c46499tM146484c5, new C46499t.a("title", companion3.m158482a()).m146486e(listM123518e2).m146484c(), new C46499t.a(NotificationMessage.NOTIF_KEY_SUB_TITLE, companion3.m158482a()).m146486e(listM123518e3).m146484c());
        __etpDialogTopMessage = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("eventName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("payload", C46503v.m146498b(C51324wk.INSTANCE.m161773a())).m146484c());
        __etpPresentedEvent = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingButton", C41062e.m123518e("ShoppingButton")).m146496c(C61588g0.f244921a.m192301a()).m146494a());
        __shoppingButton = listM123530q18;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("name", companion.m149368a()).m146484c(), new C46499t.a("description", companion.m149368a()).m146484c(), new C46499t.a("badge", C51957zm.INSTANCE.m163470a()).m146486e(listM123530q).m146484c(), new C46499t.a(Constants.HOTEL_FILTER_AMENITIES_KEY, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(l43.INSTANCE.m153095a())))).m146485d(C41062e.m123518e(new CompiledCondition("includeFallback", false))).m146486e(listM123530q3).m146484c(), new C46499t.a("clientSideAnalytics", a10.INSTANCE.m147017a()).m146486e(listM123530q4).m146484c(), new C46499t.a("highlightedMessages", C46503v.m146497a(C46503v.m146498b(n43.INSTANCE.m154233a()))).m146486e(listM123530q5).m146484c(), new C46499t.a("priceDetails", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(wf2.INSTANCE.m161715a())))).m146486e(listM123530q6).m146484c(), new C46499t.a("standardBadge", j32.INSTANCE.m151941a()).m146486e(listM123518e).m146484c(), new C46499t.a("confidenceMessage", companion.m149368a()).m146484c(), new C46499t.a("loyaltyMessage", companion2.m154764a()).m146486e(listM123530q8).m146484c(), new C46499t.a("loyaltyMessages", i62.INSTANCE.m151465a()).m146486e(listM123530q9).m146484c(), new C46499t.a("paymentPolicy", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(x13.INSTANCE.m162028a())))).m146486e(listM123530q12).m146484c(), new C46499t.a("paymentReassuranceMessage", companion2.m154764a()).m146486e(listM123530q13).m146484c(), new C46499t.a("offerNotifications", p12.INSTANCE.m155354a()).m146486e(listM123530q14).m146484c(), new C46499t.a("reserveCallToAction", m43.INSTANCE.m153674a()).m146485d(C41062e.m123518e(new CompiledCondition("includeCategorizedListings", false))).m146486e(listM123530q15).m146484c(), new C46499t.a("etpDialogTopMessage", n92.INSTANCE.m154297a()).m146486e(listM123530q16).m146484c(), new C46499t.a("etpPresentedEvent", gt0.INSTANCE.m150709a()).m146486e(listM123530q17).m146484c(), new C46499t.a("shoppingButton", wa3.INSTANCE.m161649a()).m146485d(C41062e.m123518e(new CompiledCondition("includeCategorizedListings", false))).m146486e(listM123530q18).m146484c(), new C46501u.a("RatePlan", C41062e.m123518e("RatePlan")).m146496c(C74516w.f301375a.m234567a()).m146494a());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234571a() {
        return __root;
    }
}
