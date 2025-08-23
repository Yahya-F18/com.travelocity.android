package p266gc;

import com.expedia.bookings.androidcommon.uilistitem.UIListItemIds;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import lc.C43401a6;
import lc.C43477j3;
import lc.C43508n2;
import lc.C43557t3;
import lc.C43581w3;
import lc.C43598y4;
import lc.C43601z;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C46714aa;
import md0.C46911b7;
import md0.C46929ba;
import md0.C46974bi;
import md0.C47175cg;
import md0.C47187ci;
import md0.C47380dg;
import md0.C47584eg;
import md0.C47788fg;
import md0.C47799fi;
import md0.C47949g7;
import md0.C48570j7;
import md0.C48776k7;
import md0.C49022le;
import md0.C49638od;
import md0.C49854pe;
import md0.C50464sc;
import md0.C50696th;
import md0.C51282wd;
import md0.C51449x6;
import md0.C51490xd;
import md0.bm0;
import md0.ef1;
import md0.sn3;
import md0.sq4;
import md0.tn3;
import md0.u82;
import md0.wp0;
import md0.xm1;
import md0.ym0;
import md0.zp0;
import org.jetbrains.annotations.NotNull;
import p041bc.C6308a;
import p288he.C31945t1;
import p405le.C43644d0;
import p405le.C43680x;
import p405le.C43682z;

/* compiled from: SuccessResponseSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\bH\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0007R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010\u0007R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010\u0007R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010\u0007R\u001a\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010\u0007R\u001a\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010\u0007R\u001a\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010\u0007R\u001d\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\bI\u0010\u0007\u001a\u0004\bJ\u0010K¨\u0006M"}, m122960d2 = {"Lgc/q0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__card", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__cardLinkAction", "d", "__graphic", "e", "__text", PhoneLaunchActivity.TAG, "__itemCount", "g", "__collections", "h", "__collectionsSection", "i", "__card1", "j", "__action", "k", "__seeMoreTravelShopsCard", "l", "__items", "m", "__nextButton", "n", "__previousButton", "o", "__currentPicks", "p", "__destinationFilter", "q", "__dismissButton", "r", "__impressionAnalytics", "s", "__shareButton", "t", "__inlineContent", "u", "__creatorBio", Defaults.ABLY_VERSION_PARAM, "__creatorBioBadges", "w", "__creatorImage", "x", "__action1", "y", "__mark", "z", "__socialPlatformLinks", "A", "__expandableCreatorBio", "B", "__inlineContent1", "C", "__partnerEngagementText", "D", "__creator", "E", "__shopImage", "F", "__shopDetails", "G", "__shopHeader", "H", "__curatedTrips", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gc.q0 */
/* loaded from: classes12.dex */
public final class C29313q0 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __expandableCreatorBio;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __inlineContent1;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __partnerEngagementText;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __creator;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shopImage;

    /* renamed from: F, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shopDetails;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shopHeader;

    /* renamed from: H, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __curatedTrips;

    /* renamed from: I, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: J */
    public static final int f109300J;

    /* renamed from: a */
    @NotNull
    public static final C29313q0 f109301a = new C29313q0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __card;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __cardLinkAction;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __graphic;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __text;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __itemCount;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __collections;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __collectionsSection;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __card1;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __seeMoreTravelShopsCard;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __items;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __nextButton;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __previousButton;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __currentPicks;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __destinationFilter;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dismissButton;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shareButton;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __inlineContent;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __creatorBio;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __creatorBioBadges;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __creatorImage;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action1;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mark;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __socialPlatformLinks;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSImageCard", C41062e.m123518e("EGDSImageCard")).m146496c(C29309o0.f109273a.m87207a()).m146494a());
        __card = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesViewTravelerCollectionAction", C41062e.m123518e("AffiliatesViewTravelerCollectionAction")).m146496c(C29307n0.f109264a.m87205a()).m146494a());
        __cardLinkAction = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __graphic = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a(Constants.HOTEL_FILTER_ACCESSIBILITY, companion.m149368a()).m146484c(), new C46499t.a("decorative", bm0.INSTANCE.m147872a()).m146484c(), new C46499t.a("size", companion.m149368a()).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("theme", sn3.INSTANCE.m158101a()).m146484c(), new C46499t.a(TextElement.JSON_PROPERTY_WEIGHT, tn3.INSTANCE.m158686a()).m146484c());
        __text = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("graphic", C46503v.m146498b(sq4.INSTANCE.m158149a())).m146486e(listM123530q3).m146484c(), new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(zp0.INSTANCE.m163516a())).m146486e(listM123530q4).m146484c());
        __itemCount = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.m149368a()).m146484c(), new C46499t.a("card", C46503v.m146498b(ym0.INSTANCE.m162906a())).m146486e(listM123530q).m146484c(), new C46499t.a("cardLinkAction", C46503v.m146498b(C49638od.INSTANCE.m154980a())).m146486e(listM123530q2).m146484c(), new C46499t.a("collectionHandle", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("collectionId", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("itemCount", C46503v.m146498b(C50464sc.INSTANCE.m157228a())).m146486e(listM123530q5).m146484c());
        __collections = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("titleHeadingAccessibilityLabel", companion.m149368a()).m146484c(), new C46499t.a(UIListItemIds.DEALS_COLLECTION_CAROUSEL, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C50696th.INSTANCE.m158582a())))).m146486e(listM123530q6).m146484c(), new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c());
        __collectionsSection = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardMessagingCard", C41062e.m123518e("EGDSStandardMessagingCard")).m146496c(C31945t1.f120060a.m94632a()).m146494a());
        __card1 = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesNavigateAction", C41062e.m123518e("AffiliatesNavigateAction")).m146496c(C43477j3.f173878a.m136881a()).m146494a());
        __action = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("card", C46503v.m146498b(wp0.INSTANCE.m161845a())).m146486e(listM123530q8).m146484c(), new C46499t.a("action", C46503v.m146498b(C51490xd.INSTANCE.m162242a())).m146486e(listM123530q9).m146484c());
        __seeMoreTravelShopsCard = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesImageCarouselItem", C41062e.m123518e("AffiliatesImageCarouselItem")).m146496c(C29304m.f109250a.m87202a()).m146494a());
        __items = listM123530q11;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("AffiliatesPagingButton", C41062e.m123518e("AffiliatesPagingButton"));
        C43581w3 c43581w3 = C43581w3.f174504a;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43581w3.m136985a()).m146494a());
        __nextButton = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesPagingButton", C41062e.m123518e("AffiliatesPagingButton")).m146496c(c43581w3.m136985a()).m146494a());
        __previousButton = listM123530q13;
        C46499t c46499tM146484c2 = new C46499t.a("items", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C48776k7.INSTANCE.m152574a())))).m146486e(listM123530q11).m146484c();
        C49854pe.Companion companion2 = C49854pe.INSTANCE;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(c46499tM146484c2, new C46499t.a("nextButton", C46503v.m146498b(companion2.m155601a())).m146486e(listM123530q12).m146484c(), new C46499t.a("previousButton", C46503v.m146498b(companion2.m155601a())).m146486e(listM123530q13).m146484c(), new C46499t.a("title", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("titleHeadingAccessibilityLabel", companion.m149368a()).m146484c());
        __currentPicks = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesTravelerShopDestinationFilter", C41062e.m123518e("AffiliatesTravelerShopDestinationFilter")).m146496c(C29281a0.f109139a.m87179a()).m146494a());
        __destinationFilter = listM123530q15;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton"));
        C43601z c43601z = C43601z.f174594a;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(c46499tM146484c3, aVar2.m146496c(c43601z.m137005a()).m146494a());
        __dismissButton = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesImpressionAnalyticEvent", C41062e.m123518e("AffiliatesImpressionAnalyticEvent")).m146496c(C43508n2.f174054a.m136912a()).m146494a());
        __impressionAnalytics = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton")).m146496c(c43601z.m137005a()).m146494a());
        __shareButton = listM123530q18;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __inlineContent = listM123518e;
        C47788fg.Companion companion3 = C47788fg.INSTANCE;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("inlineContent", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion3.m149963a())))).m146486e(listM123518e).m146484c());
        __creatorBio = listM123518e2;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesBadge", C41062e.m123518e("AffiliatesBadge")).m146496c(C29284c.f109154a.m87182a()).m146494a());
        __creatorBioBadges = listM123530q19;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("Image", C41062e.m123518e("Image"));
        C43682z c43682z = C43682z.f174896a;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(c46499tM146484c4, aVar3.m146496c(c43682z.m137118a()).m146494a());
        __creatorImage = listM123530q20;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesOutwardLinkAction", C41062e.m123518e("AffiliatesOutwardLinkAction")).m146496c(C43557t3.f174363a.m136961a()).m146494a());
        __action1 = listM123530q21;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(C43644d0.f174770a.m137080a()).m146494a());
        __mark = listM123530q22;
        List<AbstractC46511z> listM123530q23 = C41063f.m123530q(new C46499t.a("action", C46503v.m146498b(C49022le.INSTANCE.m153225a())).m146486e(listM123530q21).m146484c(), new C46499t.a("mark", C46503v.m146498b(u82.INSTANCE.m159029a())).m146486e(listM123530q22).m146484c(), new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.m149368a()).m146484c());
        __socialPlatformLinks = listM123530q23;
        List<AbstractC46511z> listM123530q24 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesSpannableExpandoText", C41062e.m123518e("AffiliatesSpannableExpandoText")).m146496c(C43598y4.f174579a.m137002a()).m146494a());
        __expandableCreatorBio = listM123530q24;
        List<AbstractC46511z> listM123518e3 = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c());
        __inlineContent1 = listM123518e3;
        List<AbstractC46511z> listM123518e4 = C41062e.m123518e(new C46499t.a("inlineContent", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion3.m149963a())))).m146486e(listM123518e3).m146484c());
        __partnerEngagementText = listM123518e4;
        C47584eg.Companion companion4 = C47584eg.INSTANCE;
        C46499t c46499tM146484c5 = new C46499t.a("creatorBio", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion4.m149391a())))).m146486e(listM123518e2).m146484c();
        C46499t c46499tM146484c6 = new C46499t.a("creatorBioBadges", C46503v.m146497a(C46503v.m146498b(C46911b7.INSTANCE.m147674a()))).m146486e(listM123530q19).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("creatorHandle", C46503v.m146498b(companion.m149368a())).m146484c();
        xm1.Companion companion5 = xm1.INSTANCE;
        List<AbstractC46511z> listM123530q25 = C41063f.m123530q(c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, new C46499t.a("creatorImage", C46503v.m146498b(companion5.m162376a())).m146486e(listM123530q20).m146484c(), new C46499t.a("creatorName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("socialPlatformLinks", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C47175cg.INSTANCE.m148306a())))).m146486e(listM123530q23).m146484c(), new C46499t.a("expandableCreatorBio", C47380dg.INSTANCE.m148835a()).m146486e(listM123530q24).m146484c(), new C46499t.a("partnerEngagementText", companion4.m149391a()).m146486e(listM123518e4).m146484c());
        __creator = listM123530q25;
        List<AbstractC46511z> listM123530q26 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(c43682z.m137118a()).m146494a());
        __shopImage = listM123530q26;
        List<AbstractC46511z> listM123530q27 = C41063f.m123530q(new C46499t.a("creator", C46503v.m146498b(C46714aa.INSTANCE.m147143a())).m146486e(listM123530q25).m146484c(), new C46499t.a("shopImage", C46503v.m146498b(companion5.m162376a())).m146486e(listM123530q26).m146484c(), new C46499t.a("shopName", C46503v.m146498b(companion.m149368a())).m146484c());
        __shopDetails = listM123530q27;
        List<AbstractC46511z> listM123530q28 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesTravelerCommonHeader", C41062e.m123518e("AffiliatesTravelerCommonHeader")).m146496c(C43401a6.f173472a.m136805a()).m146494a());
        __shopHeader = listM123530q28;
        List<AbstractC46511z> listM123530q29 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesCarousel", C41062e.m123518e("AffiliatesCarousel")).m146496c(C6308a.f32869a.m27670a()).m146494a());
        __curatedTrips = listM123530q29;
        C46499t c46499tM146484c8 = new C46499t.a("collectionsSection", C46503v.m146498b(C46974bi.INSTANCE.m147818a())).m146486e(listM123530q7).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("seeMoreTravelShopsCard", C51282wd.INSTANCE.m161680a()).m146486e(listM123530q10).m146484c();
        C48570j7.Companion companion6 = C48570j7.INSTANCE;
        C46499t c46499tM146484c10 = new C46499t.a("currentPicks", companion6.m152010a()).m146486e(listM123530q14).m146484c();
        C46499t c46499tM146484c11 = new C46499t.a("destinationFilter", C47799fi.INSTANCE.m149990a()).m146486e(listM123530q15).m146484c();
        C47949g7.Companion companion7 = C47949g7.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c8, c46499tM146484c9, c46499tM146484c10, c46499tM146484c11, new C46499t.a("dismissButton", C46503v.m146498b(companion7.m150370a())).m146486e(listM123530q16).m146484c(), new C46499t.a("impressionAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C51449x6.INSTANCE.m162136a())))).m146486e(listM123530q17).m146484c(), new C46499t.a("shareButton", C46503v.m146498b(companion7.m150370a())).m146486e(listM123530q18).m146484c(), new C46499t.a("shopDetails", C46503v.m146498b(C46929ba.INSTANCE.m147714a())).m146486e(listM123530q27).m146484c(), new C46499t.a("visuallyHiddenSummaryHeadingAccessibilityLabel", companion.m149368a()).m146484c(), new C46499t.a("shopHeader", C46503v.m146498b(C47187ci.INSTANCE.m148330a())).m146486e(listM123530q28).m146484c(), new C46499t.a("curatedTrips", companion6.m152010a()).m146486e(listM123530q29).m146484c());
        f109300J = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m87211a() {
        return __root;
    }
}
