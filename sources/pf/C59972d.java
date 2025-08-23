package pf;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C47521e5;
import md0.C48113h0;
import md0.C48138h4;
import md0.C48531j1;
import md0.C48736k1;
import md0.C48964l4;
import md0.C50615t3;
import md0.C51431x3;
import md0.C51830z;
import md0.a10;
import md0.ef1;
import md0.fq0;
import md0.hk0;
import md0.k04;
import md0.l50;
import md0.no0;
import md0.oe1;
import md0.qr4;
import md0.th1;
import md0.xm1;
import md0.ze1;
import md0.zp0;
import org.jetbrains.annotations.NotNull;
import p016ak.C1176c;
import p288he.C31887f;
import p288he.C31901i1;
import p288he.C31960x1;
import p405le.C43643d;
import p743xk.C83082f;
import p743xk.C83099m;
import se.C68596z6;
import t30.C71480h4;

/* compiled from: ActivitySelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b4\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u0007\u001a\u0004\b6\u00107¨\u00069"}, m122960d2 = {"Lpf/d;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__primary", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__secondary", "d", "__badges", "e", "__volumePricing", PhoneLaunchActivity.TAG, "__freeCancellationFeature", "g", "__features", "h", "__duration", "i", "__image", "j", "__clickAnalytics", "k", "__clickAction", "l", "__location", "m", "__locations", "n", "__redemption", "o", "__score", "p", "__averageScorePhraseParts", "q", "__disclaimer", "r", "__reviewRatingBadge", "s", "__reviewSuperlative", "t", "__reviewSummary", "u", "__priceLockup", Defaults.ABLY_VERSION_PARAM, "__disclaimer1", "w", "__leadTicketPrice", "x", "__saveItem", "y", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pf.d */
/* loaded from: classes13.dex */
public final class C59972d {

    /* renamed from: a */
    @NotNull
    public static final C59972d f238395a = new C59972d();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondary;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __badges;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __volumePricing;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __freeCancellationFeature;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __features;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __duration;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __image;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickAnalytics;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __clickAction;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __location;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __locations;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __redemption;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __score;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __averageScorePhraseParts;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __disclaimer;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewRatingBadge;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewSuperlative;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __reviewSummary;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __priceLockup;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __disclaimer1;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __leadTicketPrice;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __saveItem;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("ActivityBadge", C41062e.m123518e("ActivityBadge"));
        C83082f c83082f = C83082f.f342885a;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c83082f.m262291a()).m146494a());
        __primary = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityBadge", C41062e.m123518e("ActivityBadge")).m146496c(c83082f.m262291a()).m146494a());
        __secondary = listM123530q2;
        C48113h0.Companion companion2 = C48113h0.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("primary", companion2.m150811a()).m146486e(listM123530q).m146484c(), new C46499t.a("secondary", companion2.m150811a()).m146486e(listM123530q2).m146484c());
        __badges = listM123530q3;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("description", C46503v.m146498b(companion.m149368a())).m146484c());
        __volumePricing = listM123518e;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(C68596z6.f274936a.m214504a()).m146494a());
        __freeCancellationFeature = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("volumePricing", th1.INSTANCE.m158586a()).m146486e(listM123518e).m146484c(), new C46499t.a("freeCancellationFeature", fq0.INSTANCE.m150115a()).m146486e(listM123530q4).m146484c());
        __features = listM123530q5;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("formatted", companion.m149368a()).m146484c());
        __duration = listM123518e2;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a("url", C46503v.m146498b(qr4.INSTANCE.m156363a())).m146484c());
        __image = listM123518e3;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __clickAnalytics = listM123530q6;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("clickAnalytics", a10.INSTANCE.m147017a()).m146486e(listM123530q6).m146484c());
        __clickAction = listM123518e4;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("Coordinates", C41062e.m123518e("Coordinates"));
        C1176c c1176c = C1176c.f6008a;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c1176c.m3721a()).m146494a());
        __location = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Coordinates", C41062e.m123518e("Coordinates")).m146496c(c1176c.m3721a()).m146494a());
        __locations = listM123530q8;
        l50.Companion companion3 = l50.INSTANCE;
        List<AbstractC46511z> listM123518e5 = C41062e.m123518e(new C46499t.a("locations", C46503v.m146497a(C46503v.m146498b(companion3.m153105a()))).m146486e(listM123530q8).m146484c());
        __redemption = listM123518e5;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("raw", C46503v.m146498b(ze1.INSTANCE.m163346a())).m146484c(), new C46499t.a("formatted", C46503v.m146498b(companion.m149368a())).m146484c());
        __score = listM123530q9;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText"));
        C31960x1 c31960x1 = C31960x1.f120128a;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(c46499tM146484c3, aVar3.m146496c(c31960x1.m94647a()).m146494a());
        __averageScorePhraseParts = listM123530q10;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar4 = new C46501u.a("ActivityDisclaimerDialog", C41062e.m123518e("ActivityDisclaimerDialog"));
        C83099m c83099m = C83099m.f343002a;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(c46499tM146484c4, aVar4.m146496c(c83099m.m262308a()).m146494a());
        __disclaimer = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBadge", C41063f.m123530q("EGDSBadgeNotification", "EGDSLoyaltyBadge", "EGDSProgramBadge", "EGDSStandardBadge")).m146496c(C31887f.f119866a.m94574a()).m146494a());
        __reviewRatingBadge = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStylizedText", C41062e.m123518e("EGDSStylizedText")).m146496c(c31960x1.m94647a()).m146494a());
        __reviewSuperlative = listM123530q13;
        C46499t c46499tM146484c5 = new C46499t.a("score", C46503v.m146498b(oe1.INSTANCE.m154995a())).m146486e(listM123530q9).m146484c();
        zp0.Companion companion4 = zp0.INSTANCE;
        C46499t c46499tM146484c6 = new C46499t.a("averageScorePhraseParts", C46503v.m146497a(C46503v.m146498b(companion4.m163516a()))).m146486e(listM123530q10).m146484c();
        C48531j1.Companion companion5 = C48531j1.INSTANCE;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(c46499tM146484c5, c46499tM146484c6, new C46499t.a("disclaimer", companion5.m151903a()).m146486e(listM123530q11).m146484c(), new C46499t.a("reviewRatingBadge", hk0.INSTANCE.m151098a()).m146486e(listM123530q12).m146484c(), new C46499t.a("reviewSuperlative", companion4.m163516a()).m146486e(listM123530q13).m146484c(), new C46499t.a("total", C46503v.m146498b(companion.m149368a())).m146484c());
        __reviewSummary = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSPriceLockup", C41062e.m123518e("EGDSPriceLockup")).m146496c(C31901i1.f119911a.m94588a()).m146494a());
        __priceLockup = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ActivityDisclaimerDialog", C41062e.m123518e("ActivityDisclaimerDialog")).m146496c(c83099m.m262308a()).m146494a());
        __disclaimer1 = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("priceLockup", no0.INSTANCE.m154523a()).m146486e(listM123530q15).m146484c(), new C46499t.a("disclaimer", companion5.m151903a()).m146486e(listM123530q16).m146484c());
        __leadTicketPrice = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("TripsSaveItem", C41062e.m123518e("TripsSaveItem")).m146496c(C71480h4.f286462a.m223365a()).m146494a());
        __saveItem = listM123530q18;
        __root = C41063f.m123530q(new C46499t.a("badges", C47521e5.INSTANCE.m149235a()).m146486e(listM123530q3).m146484c(), new C46499t.a("features", C46503v.m146498b(C48964l4.INSTANCE.m153083a())).m146486e(listM123530q5).m146484c(), new C46499t.a("description", companion.m149368a()).m146484c(), new C46499t.a(HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, C46503v.m146498b(C48736k1.INSTANCE.m152476a())).m146486e(listM123518e2).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, xm1.INSTANCE.m162376a()).m146486e(listM123518e3).m146484c(), new C46499t.a("clickAction", C51830z.INSTANCE.m163139a()).m146486e(listM123518e4).m146484c(), new C46499t.a("name", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("location", companion3.m153105a()).m146486e(listM123530q7).m146484c(), new C46499t.a("redemption", C51431x3.INSTANCE.m162083a()).m146486e(listM123518e5).m146484c(), new C46499t.a("reviewSummary", C48138h4.INSTANCE.m150890a()).m146486e(listM123530q14).m146484c(), new C46499t.a("leadTicketPrice", C46503v.m146498b(C50615t3.INSTANCE.m158370a())).m146486e(listM123530q17).m146484c(), new C46499t.a("thirdPartyPartnerName", companion.m149368a()).m146484c(), new C46499t.a("saveItem", k04.INSTANCE.m152472a()).m146486e(listM123530q18).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m187353a() {
        return __root;
    }
}
