package sx;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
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
import md0.ct2;
import md0.ef1;
import md0.ft2;
import md0.ht2;
import md0.i10;
import md0.it2;
import md0.ku2;
import md0.sp0;
import md0.tm0;
import md0.w00;
import md0.ys0;
import md0.zp0;
import org.jetbrains.annotations.NotNull;
import p288he.C31920n0;
import p288he.C31933q1;
import p288he.C31960x1;

/* compiled from: APIPriceInsightsCardSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b.\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001d\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0007\u001a\u0004\b0\u00101¨\u00063"}, m122960d2 = {"Lsx/r;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__accessibility", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__accessibility1", "d", "__title", "e", "__subTitle", PhoneLaunchActivity.TAG, "__disclaimerToolTip", "g", "__cardTitle", "h", "__cardSubTitle", "i", "__cardSubHeading", "j", "__cardTitleDescription", "k", "__cardSubTitleText", "l", "__cardSubTitleDescription", "m", "__cardSubTitleDescriptionText", "n", "__header", "o", "__forecast", "p", "__content", "q", "__displayAnalyticsList", "r", "__onClickAnalyticsList", "s", "__errorAnalytics", "t", "__errorMessaging", "u", "__priceInsightsTrackingToast", Defaults.ABLY_VERSION_PARAM, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sx.r */
/* loaded from: classes15.dex */
public final class C70192r {

    /* renamed from: a */
    @NotNull
    public static final C70192r f281002a = new C70192r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __accessibility;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __accessibility1;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __subTitle;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __disclaimerToolTip;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardTitle;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardSubTitle;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardSubHeading;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardTitleDescription;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardSubTitleText;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardSubTitleDescription;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardSubTitleDescriptionText;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __forecast;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAnalyticsList;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onClickAnalyticsList;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorAnalytics;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorMessaging;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceInsightsTrackingToast;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientAccessibility", C41062e.m123518e("ClientAccessibility"));
        C70132a c70132a = C70132a.f280728a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c70132a.m218841a()).m146494a());
        __accessibility = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientAccessibility", C41062e.m123518e("ClientAccessibility")).m146496c(c70132a.m218841a()).m146494a());
        __accessibility1 = listM123530q2;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __title = listM123518e;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __subTitle = listM123518e2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceInsightsCardDisclaimerToolTip", C41062e.m123518e("PriceInsightsCardDisclaimerToolTip")).m146496c(C70183o.f280945a.m218892a()).m146494a());
        __disclaimerToolTip = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading"));
        C31920n0 c31920n0 = C31920n0.f119972a;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c31920n0.m94607a()).m146494a());
        __cardTitle = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading")).m146496c(c31920n0.m94607a()).m146494a());
        __cardSubTitle = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading")).m146496c(c31920n0.m94607a()).m146494a());
        __cardSubHeading = listM123530q6;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("EGDSSpannableText", C41062e.m123518e("EGDSSpannableText"));
        C31933q1 c31933q1 = C31933q1.f120015a;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c3, aVar3.m146496c(c31933q1.m94620a()).m146494a());
        __cardTitleDescription = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSpannableText", C41062e.m123518e("EGDSSpannableText")).m146496c(c31933q1.m94620a()).m146494a());
        __cardSubTitleText = listM123530q8;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar4 = new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText"));
        C31960x1 c31960x1 = C31960x1.f120128a;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(c46499tM146484c4, aVar4.m146496c(c31960x1.m94647a()).m146494a());
        __cardSubTitleDescription = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(c31960x1.m94647a()).m146494a());
        __cardSubTitleDescriptionText = listM123530q10;
        w00.Companion companion2 = w00.INSTANCE;
        C46499t c46499tM146484c5 = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion2.m161486a()).m146486e(listM123530q2).m146484c();
        zp0.Companion companion3 = zp0.INSTANCE;
        C46499t c46499tM146484c6 = new C46499t.a("title", C46503v.m146498b(companion3.m163516a())).m146482a("titleText").m146486e(listM123518e).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("subTitle", C46503v.m146498b(companion3.m163516a())).m146482a("subTitleText").m146486e(listM123518e2).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("disclaimerToolTip", ft2.INSTANCE.m150156a()).m146486e(listM123530q3).m146484c();
        tm0.Companion companion4 = tm0.INSTANCE;
        C46499t c46499tM146484c9 = new C46499t.a("cardTitle", C46503v.m146498b(companion4.m158659a())).m146486e(listM123530q4).m146484c();
        C46499t c46499tM146484c10 = new C46499t.a("cardSubTitle", C46503v.m146498b(companion4.m158659a())).m146486e(listM123530q5).m146484c();
        C46499t c46499tM146484c11 = new C46499t.a("cardSubHeading", companion4.m158659a()).m146486e(listM123530q6).m146484c();
        sp0.Companion companion5 = sp0.INSTANCE;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, c46499tM146484c10, c46499tM146484c11, new C46499t.a("cardTitleDescription", companion5.m158128a()).m146486e(listM123530q7).m146484c(), new C46499t.a("cardSubTitleText", companion5.m158128a()).m146486e(listM123530q8).m146484c(), new C46499t.a("cardSubTitleDescription", C46503v.m146498b(companion3.m163516a())).m146486e(listM123530q9).m146484c(), new C46499t.a("cardSubTitleDescriptionText", companion3.m163516a()).m146486e(listM123530q10).m146484c());
        __header = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceInsightsCardForecast", C41062e.m123518e("PriceInsightsCardForecast")).m146496c(C70186p.f280961a.m218895a()).m146494a());
        __forecast = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceInsightsGraphBasedContent", C41062e.m123518e("PriceInsightsGraphBasedContent")).m146496c(C70204v.f281072a.m218913a()).m146494a(), new C46501u.a("PriceInsightsTextBasedContent", C41062e.m123518e("PriceInsightsTextBasedContent")).m146496c(C70161h0.f280841a.m218870a()).m146494a());
        __content = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("event", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __displayAnalyticsList = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __onClickAnalyticsList = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("event", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c());
        __errorAnalytics = listM123530q16;
        i10.Companion companion6 = i10.INSTANCE;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("errorAnalytics", C46503v.m146498b(companion6.m151380a())).m146486e(listM123530q16).m146484c());
        __errorMessaging = listM123518e3;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PriceInsightsTrackingToast", C41062e.m123518e("PriceInsightsTrackingToast")).m146496c(C70194r1.f281026a.m218903a()).m146494a());
        __priceInsightsTrackingToast = listM123530q17;
        __root = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion2.m161486a()).m146486e(listM123530q).m146484c(), new C46499t.a("header", it2.INSTANCE.m151781a()).m146486e(listM123530q11).m146484c(), new C46499t.a("forecast", ht2.INSTANCE.m151243a()).m146486e(listM123530q12).m146484c(), new C46499t.a("content", ct2.INSTANCE.m148505a()).m146486e(listM123530q13).m146484c(), new C46499t.a("displayAnalyticsList", C46503v.m146497a(C46503v.m146498b(companion6.m151380a()))).m146486e(listM123530q14).m146484c(), new C46499t.a("onClickAnalyticsList", C46503v.m146497a(C46503v.m146498b(a10.INSTANCE.m147017a()))).m146486e(listM123530q15).m146484c(), new C46499t.a("errorMessaging", ys0.INSTANCE.m163006a()).m146486e(listM123518e3).m146484c(), new C46499t.a("priceInsightsTrackingToast", ku2.INSTANCE.m152914a()).m146486e(listM123530q17).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m218901a() {
        return __root;
    }
}
