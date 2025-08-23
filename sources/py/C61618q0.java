package py;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a23;
import md0.c22;
import md0.da3;
import md0.ef1;
import md0.j32;
import md0.ne1;
import md0.o02;
import md0.ps2;
import md0.qs2;
import md0.tc2;
import md0.th1;
import md0.up0;
import md0.xq4;
import md0.z13;
import org.jetbrains.annotations.NotNull;
import p288he.C31937r1;
import p405le.C43680x;
import sx.C70170j1;

/* compiled from: LodgingPriceSectionSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b4\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u0007\u001a\u0004\b6\u00107¨\u00069"}, m122960d2 = {"Lpy/q0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__badge", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__standardBadge1", "d", "__standardBadge", "e", "__displayMessages", PhoneLaunchActivity.TAG, "__options", "g", "__priceMessaging", "h", "__price", "i", "__primaryUIButton", "j", "__disclaimer", "k", "__onDisplayPrice", "l", "__icon", "m", "__actions", "n", "__onLodgingEnrichedMessage", "o", "__lineItems", "p", "__displayMessages1", "q", "__displayPrice", "r", "__primaryUIButton1", "s", "__priceDisclaimer", "t", "__strikeOut", "u", "__options1", Defaults.ABLY_VERSION_PARAM, "__priceMessaging1", "w", "__reassuranceMessage", "x", "__priceSummary", "y", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: py.q0 */
/* loaded from: classes15.dex */
public final class C61618q0 {

    /* renamed from: a */
    @NotNull
    public static final C61618q0 f245054a = new C61618q0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badge;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __standardBadge1;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __standardBadge;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayMessages;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __options;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceMessaging;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __price;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primaryUIButton;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __disclaimer;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onDisplayPrice;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __actions;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onLodgingEnrichedMessage;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __lineItems;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayMessages1;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayPrice;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primaryUIButton1;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceDisclaimer;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __strikeOut;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __options1;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceMessaging1;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reassuranceMessage;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceSummary;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("EGDSStandardBadge", C41062e.m123518e("EGDSStandardBadge"));
        C31937r1 c31937r1 = C31937r1.f120029a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c31937r1.m94624a()).m146494a());
        __badge = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardBadge", C41062e.m123518e("EGDSStandardBadge")).m146496c(c31937r1.m94624a()).m146494a());
        __standardBadge1 = listM123530q2;
        up0.Companion companion2 = up0.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("standardBadge", C46503v.m146498b(companion2.m159273a())).m146486e(listM123530q2).m146484c());
        __standardBadge = listM123518e;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceDisplayMessage", C41062e.m123518e("PriceDisplayMessage")).m146496c(C70170j1.f280876a.m218879a()).m146494a());
        __displayMessages = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyPriceOption", C41062e.m123518e("PropertyPriceOption")).m146496c(C61592h1.f244948a.m192305a()).m146494a());
        __options = listM123530q4;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("LodgingEnrichedMessage", C41062e.m123518e("LodgingEnrichedMessage"));
        C61600k0 c61600k0 = C61600k0.f244984a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c61600k0.m192313a()).m146494a());
        __priceMessaging = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("formatted", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.m149368a()).m146484c());
        __price = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c());
        __primaryUIButton = listM123530q7;
        C46499t c46499tM146484c3 = new C46499t.a("content", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.m149368a())))).m146484c();
        xq4.Companion companion3 = xq4.INSTANCE;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(c46499tM146484c3, new C46499t.a("primaryUIButton", companion3.m162441a()).m146486e(listM123530q7).m146484c());
        __disclaimer = listM123530q8;
        C46499t c46499tM146484c4 = new C46499t.a("role", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(ne1.INSTANCE.m154363a())).m146486e(listM123530q6).m146484c();
        c22.Companion companion4 = c22.INSTANCE;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(c46499tM146484c4, c46499tM146484c5, new C46499t.a("disclaimer", companion4.m148102a()).m146486e(listM123530q8).m146484c());
        __onDisplayPrice = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __icon = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingActionTrigger", C41062e.m123518e("ShoppingActionTrigger")).m146496c(C61597j0.f244970a.m192310a()).m146494a());
        __actions = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("state", companion.m149368a()).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, th1.INSTANCE.m158586a()).m146486e(listM123530q10).m146484c(), new C46499t.a("actions", C46503v.m146497a(C46503v.m146498b(da3.INSTANCE.m148765a()))).m146486e(listM123530q11).m146484c());
        __onLodgingEnrichedMessage = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("DisplayPrice", C41062e.m123518e("DisplayPrice")).m146496c(listM123530q9).m146494a(), new C46501u.a("LodgingEnrichedMessage", C41062e.m123518e("LodgingEnrichedMessage")).m146496c(listM123530q12).m146494a());
        __lineItems = listM123530q13;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("lineItems", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(qs2.INSTANCE.m156371a())))).m146486e(listM123530q13).m146484c());
        __displayMessages1 = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("formatted", C46503v.m146498b(companion.m149368a())).m146484c());
        __displayPrice = listM123518e3;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("primary", companion.m149368a()).m146484c());
        __primaryUIButton1 = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("content", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.m149368a())))).m146484c(), new C46499t.a("primaryUIButton", companion3.m162441a()).m146486e(listM123530q14).m146484c());
        __priceDisclaimer = listM123530q15;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("formatted", C46503v.m146498b(companion.m149368a())).m146484c());
        __strikeOut = listM123518e4;
        tc2.Companion companion5 = tc2.INSTANCE;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("displayPrice", companion5.m158518a()).m146486e(listM123518e3).m146484c(), new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.m149368a()).m146484c(), new C46499t.a("priceDisclaimer", companion4.m148102a()).m146486e(listM123530q15).m146484c(), new C46499t.a("strikeOut", companion5.m158518a()).m146486e(listM123518e4).m146484c());
        __options1 = listM123530q16;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __priceMessaging1 = listM123518e5;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingEnrichedMessage", C41062e.m123518e("LodgingEnrichedMessage")).m146496c(c61600k0.m192313a()).m146494a());
        __reassuranceMessage = listM123530q17;
        ps2.Companion companion6 = ps2.INSTANCE;
        C46499t c46499tM146484c6 = new C46499t.a("displayMessages", C46503v.m146497a(C46503v.m146498b(companion6.m155790a()))).m146482a("displayMessagesV2").m146486e(listM123530q3).m146484c();
        a23.Companion companion7 = a23.INSTANCE;
        C46499t c46499tM146484c7 = new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146497a(C46503v.m146498b(companion7.m147043a()))).m146482a("optionsV2").m146486e(listM123530q4).m146484c();
        o02.Companion companion8 = o02.INSTANCE;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(c46499tM146484c6, c46499tM146484c7, new C46499t.a("priceMessaging", C46503v.m146497a(C46503v.m146498b(companion8.m154764a()))).m146482a("priceMessagingV2").m146486e(listM123530q5).m146484c(), new C46499t.a("displayMessages", C46503v.m146497a(C46503v.m146498b(companion6.m155790a()))).m146486e(listM123518e2).m146484c(), new C46499t.a(UrlParamsAndKeys.optionsParam, C46503v.m146497a(C46503v.m146498b(companion7.m147043a()))).m146486e(listM123530q16).m146484c(), new C46499t.a("priceMessaging", C46503v.m146497a(C46503v.m146498b(companion8.m154764a()))).m146486e(listM123518e5).m146484c(), new C46499t.a("reassuranceMessage", companion8.m154764a()).m146486e(listM123530q17).m146484c());
        __priceSummary = listM123530q18;
        __root = C41063f.m123530q(new C46499t.a("badge", companion2.m159273a()).m146486e(listM123530q).m146484c(), new C46499t.a("standardBadge", j32.INSTANCE.m151941a()).m146486e(listM123518e).m146484c(), new C46499t.a("priceSummary", z13.INSTANCE.m163167a()).m146486e(listM123530q18).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m192331a() {
        return __root;
    }
}
