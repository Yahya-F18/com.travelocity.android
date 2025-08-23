package fj;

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
import md0.lz0;
import md0.oz0;
import md0.p01;
import md0.qh1;
import md0.sz0;
import md0.wp0;
import md0.y81;
import md0.yz0;
import md0.z81;
import mq.C52920b0;
import mq.C52974o2;
import mq.C52976p0;
import org.jetbrains.annotations.NotNull;
import p405le.C43643d;
import sx.C70151e2;
import sx.C70159g2;

/* compiled from: PriceSummaryFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b<\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0007R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\u0007\u001a\u0004\b>\u0010?¨\u0006A"}, m122960d2 = {"Lfj/j;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__relativeURI", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__clientSideAnalyticsList", "d", "__viewPriceSummary", "e", "__displayAnalytics", PhoneLaunchActivity.TAG, "__pricePresentation", "g", "__analytics", "h", "__dismiss", "i", "__tripTotal", "j", "__tripTotalDetails", "k", "__flightsAncillaryAlertDialogList", "l", "__signInMessagingCard", "m", "__bannerMessage", "n", "__title1", "o", "__action", "p", "__entries1", "q", "__action1", "r", "__error", "s", "__breakdown1", "t", "__details", "u", "__entries", Defaults.ABLY_VERSION_PARAM, "__breakdown", "w", "__title3", "x", "__entries2", "y", "__totals", "z", "__relativeURI1", "A", "__clientSideAnalyticsList1", "B", "__buttonAction", "C", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fj.j */
/* loaded from: classes13.dex */
public final class C27339j {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideAnalyticsList1;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __buttonAction;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: D */
    public static final int f100519D;

    /* renamed from: a */
    @NotNull
    public static final C27339j f100520a = new C27339j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __relativeURI;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clientSideAnalyticsList;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __viewPriceSummary;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAnalytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pricePresentation;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dismiss;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripTotal;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tripTotalDetails;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flightsAncillaryAlertDialogList;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __signInMessagingCard;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bannerMessage;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title1;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __entries1;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action1;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __error;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __breakdown1;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __details;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __entries;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __breakdown;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title3;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __entries2;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __totals;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __relativeURI1;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("relativePath", C46503v.m146498b(companion.m149368a())).m146484c());
        __relativeURI = listM123530q;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C27337h c27337h = C27337h.f100508a;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c27337h.m81256a()).m146494a());
        __clientSideAnalyticsList = listM123530q2;
        oz0.Companion companion2 = oz0.INSTANCE;
        C46499t c46499tM146484c2 = new C46499t.a("displayType", C46503v.m146498b(companion2.m155308a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("displayAction", C46503v.m146498b(companion.m149368a())).m146484c();
        qh1.Companion companion3 = qh1.INSTANCE;
        C46499t c46499tM146484c4 = new C46499t.a("relativeURI", companion3.m156200a()).m146486e(listM123530q).m146484c();
        a10.Companion companion4 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("clientSideAnalyticsList", C46503v.m146497a(C46503v.m146498b(companion4.m147017a()))).m146486e(listM123530q2).m146484c());
        __viewPriceSummary = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __displayAnalytics = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PricePresentation", C41062e.m123518e("PricePresentation")).m146496c(C70159g2.f280831a.m218868a()).m146494a());
        __pricePresentation = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsAnalytics", C41062e.m123518e("FlightsAnalytics")).m146496c(C52920b0.f212046a.m166405a()).m146494a());
        __analytics = listM123530q6;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("analytics", C46503v.m146498b(yz0.INSTANCE.m163129a())).m146486e(listM123530q6).m146484c());
        __dismiss = listM123518e;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("roundedPrice", companion.m149368a()).m146484c());
        __tripTotal = listM123530q7;
        z81.Companion companion5 = z81.INSTANCE;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("tripTotal", C46503v.m146498b(companion5.m163270a())).m146486e(listM123530q7).m146484c(), new C46499t.a("ratesCurrencyMessage", C46503v.m146498b(companion.m149368a())).m146484c());
        __tripTotalDetails = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightsDialog", C41062e.m123518e("FlightsDialog")).m146496c(C52976p0.f212316a.m166461a()).m146494a());
        __flightsAncillaryAlertDialogList = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardMessagingCard", C41062e.m123518e("EGDSStandardMessagingCard")).m146496c(C52974o2.f212306a.m166459a()).m146494a());
        __signInMessagingCard = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PricePresentationLineItem", C41062e.m123518e("PricePresentationLineItem")).m146496c(C70151e2.f280791a.m218860a()).m146494a());
        __bannerMessage = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(companion.m149368a())).m146484c());
        __title1 = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("displayText", companion.m149368a()).m146484c(), new C46499t.a("accessibilityMessage", companion.m149368a()).m146484c());
        __action = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(companion.m149368a())).m146484c());
        __entries1 = listM123530q14;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("displayAction", C46503v.m146498b(companion.m149368a())).m146484c());
        __action1 = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a(GrowthMobileProviderImpl.MESSAGE, C46503v.m146498b(companion.m149368a())).m146484c());
        __error = listM123518e3;
        C46499t c46499tM146484c5 = new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("entries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion5.m163270a())))).m146486e(listM123530q14).m146484c();
        lz0.Companion companion6 = lz0.INSTANCE;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(c46499tM146484c5, c46499tM146484c6, new C46499t.a("action", C46503v.m146498b(companion6.m153558a())).m146486e(listM123518e2).m146484c(), new C46499t.a("error", b91.INSTANCE.m147706a()).m146486e(listM123518e3).m146484c());
        __breakdown1 = listM123530q15;
        sz0.Companion companion7 = sz0.INSTANCE;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("action", C46503v.m146498b(companion7.m158287a())).m146486e(listM123530q13).m146484c(), new C46499t.a("breakdown", C46503v.m146498b(c91.INSTANCE.m148190a())).m146486e(listM123530q15).m146484c());
        __details = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("details", a91.INSTANCE.m147135a()).m146486e(listM123530q16).m146484c());
        __entries = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("title", companion5.m163270a()).m146486e(listM123530q12).m146484c(), new C46499t.a("entries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion5.m163270a())))).m146486e(listM123530q17).m146484c());
        __breakdown = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(companion.m149368a())).m146484c());
        __title3 = listM123530q19;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a(PillElement.JSON_PROPERTY_LABEL, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(AppsFlyerConstants.PRICE, C46503v.m146498b(companion.m149368a())).m146484c());
        __entries2 = listM123530q20;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a("title", companion5.m163270a()).m146486e(listM123530q19).m146484c(), new C46499t.a("entries", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion5.m163270a())))).m146486e(listM123530q20).m146484c());
        __totals = listM123530q21;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("relativePath", C46503v.m146498b(companion.m149368a())).m146484c());
        __relativeURI1 = listM123530q22;
        List<AbstractC46511z> listM123530q23 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c27337h.m81256a()).m146494a());
        __clientSideAnalyticsList1 = listM123530q23;
        List<AbstractC46511z> listM123530q24 = C41063f.m123530q(new C46499t.a("displayType", C46503v.m146498b(companion2.m155308a())).m146484c(), new C46499t.a("displayAction", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("relativeURI", companion3.m156200a()).m146486e(listM123530q22).m146484c(), new C46499t.a("clientSideAnalyticsList", C46503v.m146497a(C46503v.m146498b(companion4.m147017a()))).m146486e(listM123530q23).m146484c());
        __buttonAction = listM123530q24;
        C46499t c46499tM146484c7 = new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("viewPriceSummary", C46503v.m146498b(companion6.m153558a())).m146486e(listM123530q3).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("displayAnalytics", C46503v.m146497a(C46503v.m146498b(companion4.m147017a()))).m146486e(listM123530q4).m146484c();
        C46499t c46499tM146484c10 = new C46499t.a("selectedAncillaries", C46503v.m146497a(C46503v.m146498b(p01.INSTANCE.m155337a()))).m146484c();
        C46499t c46499tM146484c11 = new C46499t.a("pricePresentation", av2.INSTANCE.m147469a()).m146486e(listM123530q5).m146484c();
        C46499t c46499tM146484c12 = new C46499t.a("dismiss", C46503v.m146498b(companion7.m158287a())).m146486e(listM123518e).m146484c();
        C46499t c46499tM146484c13 = new C46499t.a("tripTotalDetails", C46503v.m146498b(e91.INSTANCE.m149288a())).m146486e(listM123530q8).m146484c();
        C46499t c46499tM146484c14 = new C46499t.a("flightsAncillaryAlertDialogList", C46503v.m146497a(C46503v.m146498b(f31.INSTANCE.m149753a()))).m146486e(listM123530q9).m146484c();
        C46499t c46499tM146484c15 = new C46499t.a("signInMessagingCard", wp0.INSTANCE.m161845a()).m146486e(listM123530q10).m146484c();
        C46499t c46499tM146484c16 = new C46499t.a("bannerMessage", fv2.INSTANCE.m150180a()).m146486e(listM123530q11).m146484c();
        y81.Companion companion8 = y81.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, c46499tM146484c10, c46499tM146484c11, c46499tM146484c12, c46499tM146484c13, c46499tM146484c14, c46499tM146484c15, c46499tM146484c16, new C46499t.a("breakdown", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion8.m162706a())))).m146486e(listM123530q18).m146484c(), new C46499t.a("totals", C46503v.m146497a(C46503v.m146498b(companion8.m162706a()))).m146486e(listM123530q21).m146484c(), new C46499t.a("buttonAction", C46503v.m146498b(companion6.m153558a())).m146486e(listM123530q24).m146484c());
        f100519D = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m81258a() {
        return __root;
    }
}
