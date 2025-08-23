package mq;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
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
import md0.a91;
import md0.av2;
import md0.b91;
import md0.c91;
import md0.e91;
import md0.ef1;
import md0.f31;
import md0.fv2;
import md0.j91;
import md0.l71;
import md0.lz0;
import md0.qh1;
import md0.s81;
import md0.sz0;
import md0.wp0;
import md0.y81;
import md0.yz0;
import md0.z81;
import org.jetbrains.annotations.NotNull;
import p016ak.C1200k;
import p405le.C43643d;
import sx.C70151e2;
import sx.C70159g2;

/* compiled from: FlightsPriceSummarySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b<\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0007R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\u0007\u001a\u0004\b>\u0010?¨\u0006A"}, m122960d2 = {"Lmq/u1;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__viewPriceSummary", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__pricePresentation", "d", "__analytics", "e", "__dismiss", PhoneLaunchActivity.TAG, "__tripTotal", "g", "__tripTotalDetails", "h", "__flightsAncillaryAlertDialogList", "i", "__signInMessagingCard", "j", "__bannerMessage", "k", "__title1", "l", "__action", "m", "__entries1", "n", "__action1", "o", "__error", "p", "__breakdown1", "q", "__details", "r", "__entries", "s", "__breakdown", "t", "__entries2", "u", "__totals", Defaults.ABLY_VERSION_PARAM, "__tripTotalPriceDisplay", "w", "__displayAnalytics", "x", "__responseMetric", "y", "__onFlightsLoadedPriceSummary", "z", "__relativeURI", "A", "__clientSideAnalyticsList", "B", "__buttonAction", "C", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq.u1 */
/* loaded from: classes14.dex */
public final class C52997u1 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideAnalyticsList;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __buttonAction;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: a */
    @NotNull
    public static final C52997u1 f212402a = new C52997u1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __viewPriceSummary;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pricePresentation;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dismiss;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripTotal;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripTotalDetails;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsAncillaryAlertDialogList;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __signInMessagingCard;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bannerMessage;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title1;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __entries1;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action1;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __error;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __breakdown1;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __details;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __entries;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __breakdown;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __entries2;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __totals;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripTotalPriceDisplay;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAnalytics;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __responseMetric;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onFlightsLoadedPriceSummary;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __relativeURI;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAction", C41062e.m123518e("FlightsAction")).m146496c(C53007y.f212499a.m166492a()).m146494a());
        __viewPriceSummary = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PricePresentation", C41062e.m123518e("PricePresentation")).m146496c(C70159g2.f280831a.m218868a()).m146494a());
        __pricePresentation = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(C52920b0.f212046a.m166405a()).m146494a());
        __analytics = listM123530q3;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("analytics", C46503v.m146498b(yz0.INSTANCE.m163129a())).m146486e(listM123530q3).m146484c());
        __dismiss = listM123518e;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("roundedPrice", companion.m149368a()).m146484c());
        __tripTotal = listM123530q4;
        z81.Companion companion2 = z81.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("tripTotal", C46503v.m146498b(companion2.m163270a())).m146486e(listM123530q4).m146484c(), new C46499t.a("ratesCurrencyMessage", C46503v.m146498b(companion.m149368a())).m146484c());
        __tripTotalDetails = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDialog", C41062e.m123518e("FlightsDialog")).m146496c(C52976p0.f212316a.m166461a()).m146494a());
        __flightsAncillaryAlertDialogList = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardMessagingCard", C41062e.m123518e("EGDSStandardMessagingCard")).m146496c(C52974o2.f212306a.m166459a()).m146494a());
        __signInMessagingCard = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PricePresentationLineItem", C41062e.m123518e("PricePresentationLineItem")).m146496c(C70151e2.f280791a.m218860a()).m146494a());
        __bannerMessage = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(companion.m149368a())).m146484c());
        __title1 = listM123530q9;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("displayText", companion.m149368a()).m146484c());
        __action = listM123518e2;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(companion.m149368a())).m146484c());
        __entries1 = listM123530q10;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("displayAction", C46503v.m146498b(companion.m149368a())).m146484c());
        __action1 = listM123518e3;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a(GrowthMobileProviderImpl.MESSAGE, C46503v.m146498b(companion.m149368a())).m146484c());
        __error = listM123518e4;
        C46499t c46499tM146484c = new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("entries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m163270a())))).m146486e(listM123530q10).m146484c();
        lz0.Companion companion3 = lz0.INSTANCE;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, new C46499t.a("action", C46503v.m146498b(companion3.m153558a())).m146486e(listM123518e3).m146484c(), new C46499t.a("error", b91.INSTANCE.m147706a()).m146486e(listM123518e4).m146484c());
        __breakdown1 = listM123530q11;
        sz0.Companion companion4 = sz0.INSTANCE;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("action", C46503v.m146498b(companion4.m158287a())).m146486e(listM123518e2).m146484c(), new C46499t.a("breakdown", C46503v.m146498b(c91.INSTANCE.m148190a())).m146486e(listM123530q11).m146484c());
        __details = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("details", a91.INSTANCE.m147135a()).m146486e(listM123530q12).m146484c());
        __entries = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("title", companion2.m163270a()).m146486e(listM123530q9).m146484c(), new C46499t.a("entries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m163270a())))).m146486e(listM123530q13).m146484c());
        __breakdown = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(companion.m149368a())).m146484c());
        __entries2 = listM123530q15;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a("entries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion2.m163270a())))).m146486e(listM123530q15).m146484c());
        __totals = listM123518e5;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsPriceDisplay", C41062e.m123518e("FlightsPriceDisplay")).m146496c(C1200k.f6116a.m3745a()).m146494a());
        __tripTotalPriceDisplay = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __displayAnalytics = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("name", C46503v.m146498b(l71.INSTANCE.m153136a())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __responseMetric = listM123530q18;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("viewPriceSummary", C46503v.m146498b(companion3.m153558a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("pricePresentation", av2.INSTANCE.m147469a()).m146486e(listM123530q2).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("dismiss", C46503v.m146498b(companion4.m158287a())).m146486e(listM123518e).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("tripTotalDetails", C46503v.m146498b(e91.INSTANCE.m149288a())).m146486e(listM123530q5).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("flightsAncillaryAlertDialogList", C46503v.m146497a(C46503v.m146498b(f31.INSTANCE.m149753a()))).m146486e(listM123530q6).m146484c();
        C46499t c46499tM146484c10 = new C46499t.a("signInMessagingCard", wp0.INSTANCE.m161845a()).m146486e(listM123530q7).m146484c();
        C46499t c46499tM146484c11 = new C46499t.a("bannerMessage", fv2.INSTANCE.m150180a()).m146486e(listM123530q8).m146484c();
        y81.Companion companion5 = y81.INSTANCE;
        C46499t c46499tM146484c12 = new C46499t.a("breakdown", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion5.m162706a())))).m146486e(listM123530q14).m146484c();
        C46499t c46499tM146484c13 = new C46499t.a("totals", C46503v.m146497a(C46503v.m146498b(companion5.m162706a()))).m146486e(listM123518e5).m146484c();
        C46499t c46499tM146484c14 = new C46499t.a("tripTotalPriceDisplay", s81.INSTANCE.m157179a()).m146486e(listM123530q16).m146484c();
        C46499t c46499tM146484c15 = new C46499t.a("disclaimers", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion.m149368a())))).m146484c();
        a10.Companion companion6 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, c46499tM146484c10, c46499tM146484c11, c46499tM146484c12, c46499tM146484c13, c46499tM146484c14, c46499tM146484c15, new C46499t.a("displayAnalytics", C46503v.m146497a(C46503v.m146498b(companion6.m147017a()))).m146486e(listM123530q17).m146484c(), new C46499t.a("responseMetric", j91.INSTANCE.m152038a()).m146486e(listM123530q18).m146484c());
        __onFlightsLoadedPriceSummary = listM123530q19;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("relativePath", C46503v.m146498b(companion.m149368a())).m146484c());
        __relativeURI = listM123530q20;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C52931e.f212101a.m166416a()).m146494a());
        __clientSideAnalyticsList = listM123530q21;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(new C46499t.a("displayAction", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("relativeURI", qh1.INSTANCE.m156200a()).m146486e(listM123530q20).m146484c(), new C46499t.a("clientSideAnalyticsList", C46503v.m146497a(C46503v.m146498b(companion6.m147017a()))).m146486e(listM123530q21).m146484c());
        __buttonAction = listM123530q22;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsLoadedPriceSummary", C41062e.m123518e("FlightsLoadedPriceSummary")).m146496c(listM123530q19).m146494a(), new C46499t.a("buttonAction", C46503v.m146498b(companion3.m153558a())).m146486e(listM123530q22).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166482a() {
        return __root;
    }
}
