package p706wj;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C50405s2;
import md0.a10;
import md0.ca2;
import md0.cb2;
import md0.ef1;
import md0.fd2;
import md0.h00;
import md0.hs2;
import md0.ic2;
import md0.id2;
import md0.j00;
import md0.jf1;
import md0.kb2;
import md0.oy0;
import md0.pb2;
import md0.qa2;
import md0.qb2;
import md0.rj2;
import md0.s13;
import md0.tc2;
import md0.ua2;
import md0.v33;
import md0.za2;
import org.jetbrains.annotations.NotNull;
import p016ak.C1239y;
import p405le.C43643d;
import p790yw.C86221c;
import p790yw.C86222d;
import p790yw.C86227i;
import p790yw.C86230l;
import p790yw.C86232n;
import p790yw.C86233o;
import p790yw.C86234p;
import p790yw.C86235q;
import p790yw.C86239u;

/* compiled from: PackagePriceSummaryQuerySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b4\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u0007\u001a\u0004\b6\u00107¨\u00069"}, m122960d2 = {"Lwj/s0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__clickAnalytics", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__errorAnalytics", "d", "__flights", "e", "__properties", PhoneLaunchActivity.TAG, "__groundTransfers", "g", "__packages", "h", "__activities", "i", "__products", "j", "__totalPrice", "k", "__checkoutOptions", "l", "__checkoutButtonPrimer", "m", "__pricePresentationDialog", "n", "__displayPrice", "o", "__title", "p", "__strikeThroughPriceDialog", "q", "__priceSummary", "r", "__pricePresentationAndSummary", "s", "__installmentPlan", "t", "__onMishopUIPriceDetailViewSuccess", "u", "__content", Defaults.ABLY_VERSION_PARAM, "__onMishopUIPriceDetailViewFailure", "w", "__priceDetails", "x", "__packageDetails", "y", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wj.s0 */
/* loaded from: classes13.dex */
public final class C79551s0 {

    /* renamed from: a */
    @NotNull
    public static final C79551s0 f328249a = new C79551s0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickAnalytics;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __errorAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __flights;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __properties;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __groundTransfers;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __packages;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __activities;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __products;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __totalPrice;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __checkoutOptions;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __checkoutButtonPrimer;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pricePresentationDialog;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayPrice;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __strikeThroughPriceDialog;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceSummary;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __pricePresentationAndSummary;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __installmentPlan;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMishopUIPriceDetailViewSuccess;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onMishopUIPriceDetailViewFailure;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceDetails;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __packageDetails;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: z */
    public static final int f328274z;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics"));
        C43643d c43643d = C43643d.f174768a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43643d.m137079a()).m146494a());
        __clickAnalytics = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(c43643d.m137079a()).m146494a());
        __errorAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("FlightNaturalKey", C41062e.m123518e("FlightNaturalKey")).m146496c(C86221c.f355889a.m270696a()).m146494a());
        __flights = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyNaturalKey", C41062e.m123518e("PropertyNaturalKey")).m146496c(C86239u.f355980a.m270714a()).m146494a());
        __properties = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("GroundTransfersNaturalKey", C41062e.m123518e("GroundTransfersNaturalKey")).m146496c(C86222d.f355892a.m270697a()).m146494a());
        __groundTransfers = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PackageNaturalKey", C41062e.m123518e("PackageNaturalKey")).m146496c(C86235q.f355965a.m270710a()).m146494a());
        __packages = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("offerToken", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("productToken", C46503v.m146498b(companion.m149368a())).m146484c());
        __activities = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("flights", C46503v.m146497a(C46503v.m146498b(oy0.INSTANCE.m155293a()))).m146486e(listM123530q3).m146484c(), new C46499t.a("properties", C46503v.m146497a(C46503v.m146498b(s13.INSTANCE.m157084a()))).m146486e(listM123530q4).m146484c(), new C46499t.a("groundTransfers", C46503v.m146497a(C46503v.m146498b(jf1.INSTANCE.m152137a()))).m146486e(listM123530q5).m146484c(), new C46499t.a(Constants.SERVICE_PACKAGES, C46503v.m146497a(C46503v.m146498b(rj2.INSTANCE.m156815a()))).m146486e(listM123530q6).m146484c(), new C46499t.a("activities", C46503v.m146497a(C46503v.m146498b(C50405s2.INSTANCE.m157092a()))).m146486e(listM123530q7).m146484c());
        __products = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Money", C41062e.m123518e("Money")).m146496c(C1239y.f6337a.m3784a()).m146494a());
        __totalPrice = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("type", C46503v.m146498b(j00.INSTANCE.m151885b())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __checkoutOptions = listM123530q10;
        C46499t c46499tM146484c2 = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, C46503v.m146498b(companion.m149368a())).m146484c();
        a10.Companion companion2 = a10.INSTANCE;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("clickAnalytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q).m146484c(), new C46499t.a("errorAnalytics", C46503v.m146498b(companion2.m147017a())).m146486e(listM123530q2).m146484c(), new C46499t.a("products", C46503v.m146498b(id2.INSTANCE.m151566a())).m146486e(listM123530q8).m146484c(), new C46499t.a("responseOptions", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(hs2.INSTANCE.m151225a())))).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("totalPrice", tc2.INSTANCE.m158518a()).m146486e(listM123530q9).m146484c(), new C46499t.a("checkoutOptions", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(h00.INSTANCE.m150813a())))).m146486e(listM123530q10).m146484c());
        __checkoutButtonPrimer = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIFullscreenDialog", C41062e.m123518e("MishopUIFullscreenDialog")).m146496c(C86230l.f355928a.m270705a()).m146494a());
        __pricePresentationDialog = listM123530q12;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("MishopUIText", C41062e.m123518e("MishopUIText"));
        C86234p c86234p = C86234p.f355963a;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(c46499tM146484c3, aVar2.m146496c(c86234p.m270709a()).m146494a());
        __displayPrice = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIText", C41062e.m123518e("MishopUIText")).m146496c(c86234p.m270709a()).m146494a());
        __title = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUINonFullscreenDialog", C41062e.m123518e("MishopUINonFullscreenDialog")).m146496c(C86233o.f355952a.m270708a()).m146494a());
        __strikeThroughPriceDialog = listM123530q15;
        C46499t c46499tM146484c4 = new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c();
        ic2.Companion companion3 = ic2.INSTANCE;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(c46499tM146484c4, new C46499t.a("displayPrice", C46503v.m146498b(companion3.m151548a())).m146486e(listM123530q13).m146484c(), new C46499t.a("title", C46503v.m146498b(companion3.m151548a())).m146486e(listM123530q14).m146484c(), new C46499t.a("strikeThroughPriceDialog", cb2.INSTANCE.m148240a()).m146486e(listM123530q15).m146484c());
        __priceSummary = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("pricePresentationDialog", C46503v.m146498b(ua2.INSTANCE.m159055a())).m146486e(listM123530q12).m146484c(), new C46499t.a("priceSummary", C46503v.m146498b(qb2.INSTANCE.m156121a())).m146486e(listM123530q16).m146484c());
        __pricePresentationAndSummary = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIInstallmentPlan", C41062e.m123518e("MishopUIInstallmentPlan")).m146496c(C86232n.f355950a.m270707a()).m146494a());
        __installmentPlan = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("checkoutButtonPrimer", C46503v.m146498b(ca2.INSTANCE.m148226a())).m146486e(listM123530q11).m146484c(), new C46499t.a("pricePresentationAndSummary", C46503v.m146498b(pb2.INSTANCE.m155513a())).m146486e(listM123530q17).m146484c(), new C46499t.a("installmentPlan", za2.INSTANCE.m163300a()).m146486e(listM123530q18).m146484c());
        __onMishopUIPriceDetailViewSuccess = listM123530q19;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIEmptyStateErrorElement", C41062e.m123518e("MishopUIEmptyStateErrorElement")).m146496c(C86227i.f355914a.m270702a()).m146494a());
        __content = listM123530q20;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("content", C46503v.m146498b(qa2.INSTANCE.m156109a())).m146486e(listM123530q20).m146484c());
        __onMishopUIPriceDetailViewFailure = listM123518e;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("MishopUIPriceDetailViewSuccess", C41062e.m123518e("MishopUIPriceDetailViewSuccess")).m146496c(listM123530q19).m146494a(), new C46501u.a("MishopUIPriceDetailViewFailure", C41062e.m123518e("MishopUIPriceDetailViewFailure")).m146496c(listM123518e).m146494a());
        __priceDetails = listM123530q21;
        C46499t.a aVar3 = new C46499t.a("priceDetails", C46503v.m146498b(kb2.INSTANCE.m152635a()));
        fd2.Companion companion4 = fd2.INSTANCE;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(aVar3.m146483b(C41063f.m123530q(new C46491p.a(companion4.m149923g()).m146463b(new C46464b0("multiItemPriceToken")).m146462a(), new C46491p.a(companion4.m149924h()).m146463b(new C46464b0("priceDetailsOptionsInput")).m146462a(), new C46491p.a(companion4.m149925i()).m146463b(new C46464b0("multiItemSessionId")).m146462a(), new C46491p.a(companion4.m149926j()).m146463b(new C46464b0("shoppedProducts")).m146462a())).m146486e(listM123530q21).m146484c());
        __packageDetails = listM123518e2;
        __root = C41062e.m123518e(new C46499t.a("packageDetails", C46503v.m146498b(companion4.m149917a())).m146483b(C41062e.m123518e(new C46491p.a(v33.INSTANCE.m160433M6()).m146463b(new C46464b0("context")).m146462a())).m146486e(listM123518e2).m146484c());
        f328274z = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m250727a() {
        return __root;
    }
}
