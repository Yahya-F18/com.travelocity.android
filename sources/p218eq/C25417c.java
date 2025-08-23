package p218eq;

import bs.C6965q;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.a10;
import md0.av2;
import md0.e91;
import md0.ef1;
import md0.f31;
import md0.fv2;
import md0.j91;
import md0.l71;
import md0.lz0;
import md0.p01;
import md0.rc1;
import md0.s81;
import md0.sp0;
import md0.sz0;
import md0.u31;
import md0.wp0;
import md0.y81;
import md0.yz0;
import md0.z81;
import mq.C52920b0;
import mq.C52974o2;
import mq.C52976p0;
import mq.C53007y;
import org.jetbrains.annotations.NotNull;
import p016ak.C1200k;
import p405le.C43643d;
import p750xr.C83656l;
import sx.C70151e2;
import sx.C70159g2;

/* compiled from: FlightDetailPriceSummarySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b(\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0007\u001a\u0004\b*\u0010+¨\u0006-"}, m122960d2 = {"Leq/c;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__viewPriceSummary", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__displayAnalytics", "d", "__pricePresentation", "e", "__analytics", PhoneLaunchActivity.TAG, "__dismiss", "g", "__formattedPrice", "h", "__tripTotal", "i", "__tripTotalDetails", "j", "__tripTotalPriceDisplay", "k", "__stepperDialog", "l", "__signInMessagingCard", "m", "__stackedFooter", "n", "__stepperAction", "o", "__bannerMessage", "p", "__breakdown", "q", "__buttonAction", "r", "__responseMetric", "s", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eq.c */
/* loaded from: classes14.dex */
public final class C25417c {

    /* renamed from: a */
    @NotNull
    public static final C25417c f91623a = new C25417c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __viewPriceSummary;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pricePresentation;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dismiss;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __formattedPrice;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripTotal;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripTotalDetails;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripTotalPriceDisplay;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __stepperDialog;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __signInMessagingCard;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __stackedFooter;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __stepperAction;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bannerMessage;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __breakdown;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __buttonAction;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __responseMetric;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: t */
    public static final int f91642t;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAction", C41062e.m123518e("FlightsAction")).m146496c(C53007y.f212499a.m166492a()).m146494a());
        __viewPriceSummary = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __displayAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PricePresentation", C41062e.m123518e("PricePresentation")).m146496c(C70159g2.f280831a.m218868a()).m146494a());
        __pricePresentation = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(C52920b0.f212046a.m166405a()).m146494a());
        __analytics = listM123530q4;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("analytics", C46503v.m146498b(yz0.INSTANCE.m163129a())).m146486e(listM123530q4).m146484c());
        __dismiss = listM123518e;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSSpannableText", C41062e.m123518e("EGDSSpannableText")).m146496c(C83656l.f345000a.m263594a()).m146494a());
        __formattedPrice = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("roundedPrice", companion.m149368a()).m146484c(), new C46499t.a("formattedPrice", sp0.INSTANCE.m158128a()).m146486e(listM123530q5).m146484c());
        __tripTotal = listM123530q6;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("tripTotal", C46503v.m146498b(z81.INSTANCE.m163270a())).m146486e(listM123530q6).m146484c());
        __tripTotalDetails = listM123518e2;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsPriceDisplay", C41062e.m123518e("FlightsPriceDisplay")).m146496c(C1200k.f6116a.m3745a()).m146494a());
        __tripTotalPriceDisplay = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDialog", C41062e.m123518e("FlightsDialog")).m146496c(C52976p0.f212316a.m166461a()).m146494a());
        __stepperDialog = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardMessagingCard", C41062e.m123518e("EGDSStandardMessagingCard")).m146496c(C52974o2.f212306a.m166459a()).m146494a());
        __signInMessagingCard = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsStepperStackedFooter", C41063f.m123530q("FlightsAncillarySelectedInformationStackedFooter", "FlightsPriceSummaryStackedFooter")).m146496c(C25421g.f91665a.m75378a()).m146494a());
        __stackedFooter = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsExperienceActionButton", C41062e.m123518e("FlightsExperienceActionButton")).m146496c(C6965q.f36383a.m29783a()).m146494a());
        __stepperAction = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PricePresentationLineItem", C41062e.m123518e("PricePresentationLineItem")).m146496c(C70151e2.f280791a.m218860a()).m146494a());
        __bannerMessage = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsPriceSummaryGroup", C41062e.m123518e("FlightsPriceSummaryGroup")).m146496c(C25419e.f91649a.m75376a()).m146494a());
        __breakdown = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAction", C41062e.m123518e("FlightsAction")).m146496c(C25415a.f91613a.m75372a()).m146494a());
        __buttonAction = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("name", C46503v.m146498b(l71.INSTANCE.m153136a())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __responseMetric = listM123530q15;
        C46499t c46499tM146484c = new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c();
        lz0.Companion companion2 = lz0.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c, new C46499t.a("viewPriceSummary", C46503v.m146498b(companion2.m153558a())).m146486e(listM123530q).m146484c(), new C46499t.a("displayAnalytics", C46503v.m146497a(C46503v.m146498b(a10.INSTANCE.m147017a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("selectedAncillaries", C46503v.m146497a(C46503v.m146498b(p01.INSTANCE.m155337a()))).m146484c(), new C46499t.a("pricePresentation", av2.INSTANCE.m147469a()).m146486e(listM123530q3).m146484c(), new C46499t.a("disclaimers", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.m149368a())))).m146484c(), new C46499t.a("dismiss", C46503v.m146498b(sz0.INSTANCE.m158287a())).m146486e(listM123518e).m146484c(), new C46499t.a("tripTotalLabel", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("tripTotalDetails", C46503v.m146498b(e91.INSTANCE.m149288a())).m146486e(listM123518e2).m146484c(), new C46499t.a("tripTotalPriceDisplay", s81.INSTANCE.m157179a()).m146486e(listM123530q7).m146484c(), new C46499t.a("stepperDialog", f31.INSTANCE.m149753a()).m146486e(listM123530q8).m146484c(), new C46499t.a("signInMessagingCard", wp0.INSTANCE.m161845a()).m146486e(listM123530q9).m146484c(), new C46499t.a("stackedFooter", rc1.INSTANCE.m156714a()).m146486e(listM123530q10).m146484c(), new C46499t.a("stepperAction", u31.INSTANCE.m158942a()).m146486e(listM123530q11).m146484c(), new C46499t.a("bannerMessage", fv2.INSTANCE.m150180a()).m146486e(listM123530q12).m146484c(), new C46499t.a("breakdown", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(y81.INSTANCE.m162706a())))).m146486e(listM123530q13).m146484c(), new C46499t.a("buttonAction", C46503v.m146498b(companion2.m153558a())).m146486e(listM123530q14).m146484c(), new C46499t.a("responseMetric", j91.INSTANCE.m152038a()).m146486e(listM123530q15).m146484c());
        f91642t = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m75374a() {
        return __root;
    }
}
