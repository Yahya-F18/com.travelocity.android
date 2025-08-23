package p041bc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import lc.C43400a5;
import lc.C43492l2;
import lc.C43531q1;
import lc.C43557t3;
import lc.C43585x;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C46738ae;
import md0.C46911b7;
import md0.C46929ba;
import md0.C47584eg;
import md0.C47756fa;
import md0.C47949g7;
import md0.C47989ge;
import md0.C48157h7;
import md0.C48180hb;
import md0.C48570j7;
import md0.C49216mc;
import md0.C49831pa;
import md0.C50464sc;
import md0.C50858ua;
import md0.C50869uc;
import md0.C51324wk;
import md0.C51449x6;
import md0.EnumC50053qc;
import md0.bl0;
import md0.ef1;
import md0.ok0;
import md0.xm1;
import md0.ye1;
import org.jetbrains.annotations.NotNull;
import p405le.C43663n;
import p405le.C43666o0;
import p405le.C43682z;
import se.C68408k6;

/* compiled from: AffiliatesCuratedTripSuccessResponseFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b<\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u001a\u0010<\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010\u0007R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b=\u0010\u0007\u001a\u0004\b>\u0010?¨\u0006A"}, m122960d2 = {"Lbc/r;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__map", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__impressionAnalytics", "d", "__map1", "e", "__description", PhoneLaunchActivity.TAG, "__heading", "g", "__analytics", "h", "__mapAction", "i", "__action", "j", "__button", "k", "__mapButton", "l", "__mapDarkModeImage", "m", "__mapLightModeImage", "n", "__summary", "o", "__heroCarousel", "p", "__navigationBar", "q", "__tags", "r", "__title", "s", "__location", "t", "__itinerary", "u", "__shopDetails", Defaults.ABLY_VERSION_PARAM, "__summary1", "w", "__moreTripsCarousel", "x", "__button1", "y", "__action1", "z", "__onAffiliatesButton", "A", "__saveItineraryButton", "B", "__saveItineraryDialog", "C", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bc.r */
/* loaded from: classes12.dex */
public final class C6340r {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __saveItineraryButton;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __saveItineraryDialog;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: D */
    public static final int f33046D;

    /* renamed from: a */
    @NotNull
    public static final C6340r f33047a = new C6340r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __map;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __map1;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __description;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heading;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __analytics;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mapAction;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mapButton;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mapDarkModeImage;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __mapLightModeImage;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __summary;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __heroCarousel;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __navigationBar;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tags;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __title;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __location;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __itinerary;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shopDetails;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __summary1;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __moreTripsCarousel;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __button1;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __action1;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onAffiliatesButton;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesCuratedTripMap", C41062e.m123518e("AffiliatesCuratedTripMap")).m146496c(C6339q.f33034a.m27701a()).m146494a());
        __map = listM123530q;
        C46499t c46499tM146484c = new C46499t.a(ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c3 = new C46499t.a("eventName", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C51324wk.Companion companion2 = C51324wk.INSTANCE;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(c46499tM146484c, c46499tM146484c2, c46499tM146484c3, c46499tM146484c4, new C46499t.a("payload", C46503v.m146498b(companion2.m161773a())).m146484c());
        __impressionAnalytics = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSBasicMap", C41062e.m123518e("EGDSBasicMap")).m146496c(C43663n.f174827a.m137099a()).m146494a());
        __map1 = listM123530q3;
        C46499t c46499tM146484c5 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("AffiliatesSpannableText", C41062e.m123518e("AffiliatesSpannableText"));
        C43400a5 c43400a5 = C43400a5.f173468a;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c5, aVar.m146496c(c43400a5.m136804a()).m146494a());
        __description = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesSpannableText", C41062e.m123518e("AffiliatesSpannableText")).m146496c(c43400a5.m136804a()).m146494a());
        __heading = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("eventName", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("payload", C46503v.m146498b(companion2.m161773a())).m146484c());
        __analytics = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("analytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C51449x6.INSTANCE.m162136a())))).m146486e(listM123530q6).m146484c());
        __mapAction = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButtonAction", C41063f.m123530q("AffiliatesAddOrRemoveCollectionItemAction", "AffiliatesAddToCollectionAction", "AffiliatesBackAction", "AffiliatesCancelAction", "AffiliatesCloseAction", "AffiliatesCloseToolbarAction", "AffiliatesCollectionDeleteAction", "AffiliatesCollectionEditAction", "AffiliatesCollectionItemDeleteAction", "AffiliatesCollectionItemEditAction", "AffiliatesCollectionVisibilityEditAction", "AffiliatesCopyLinkAction", "AffiliatesCreateCollectionWithItemAction", "AffiliatesCreateLinkAction", "AffiliatesCreateTagSaveAction", "AffiliatesCustomLinkSaveAction", "AffiliatesDeleteAction", "AffiliatesDownloadImageAction", "AffiliatesEditAction", "AffiliatesInwardLinkAction", "AffiliatesLinkAccountAction", "AffiliatesNavigateAction", "AffiliatesOpenCloseToolbarDialogAction", "AffiliatesOpenMapAction", "AffiliatesOpenMenuAction", "AffiliatesOpenNativeSettingsAction", "AffiliatesOpenPartnerDetailsAction", "AffiliatesOpenToolboxAction", "AffiliatesOutwardLinkAction", "AffiliatesSaveAction", "AffiliatesSelectVideoAction", "AffiliatesShareLinkAction", "AffiliatesShowCollectionFormAction", "AffiliatesShowCollectionItemFormAction", "AffiliatesShowConfirmationDialogAction", "AffiliatesShowDialogAction", "AffiliatesShowDownloadImagesGalleryFormAction", "AffiliatesShowHighlightedReviewsInfoAction", "AffiliatesShowInitiateAddOrRemoveCollectionItemAction", "AffiliatesSignInFirstAction", "AffiliatesSubmitAction", "AffiliatesVanityLinkSaveAction", "AffiliatesViewCollectionAction", "AffiliatesViewStatsAction")).m146496c(C6329k0.f32976a.m27691a()).m146494a());
        __action = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C68408k6.f273984a.m214316a()).m146494a());
        __button = listM123530q9;
        C48157h7.Companion companion3 = C48157h7.INSTANCE;
        C46499t c46499tM146484c6 = new C46499t.a("action", C46503v.m146498b(companion3.m150932a())).m146486e(listM123530q8).m146484c();
        bl0.Companion companion4 = bl0.INSTANCE;
        C46499t c46499tM146484c7 = new C46499t.a("button", C46503v.m146498b(companion4.m147853a())).m146486e(listM123530q9).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("iconPlacement", EnumC50053qc.INSTANCE.m156130a()).m146484c();
        ye1.Companion companion5 = ye1.INSTANCE;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, new C46499t.a("showActionProgress", companion5.m162790a()).m146484c());
        __mapButton = listM123530q10;
        C46499t c46499tM146484c9 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("Image", C41062e.m123518e("Image"));
        C43682z c43682z = C43682z.f174896a;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(c46499tM146484c9, aVar2.m146496c(c43682z.m137118a()).m146494a());
        __mapDarkModeImage = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Image", C41062e.m123518e("Image")).m146496c(c43682z.m137118a()).m146494a());
        __mapLightModeImage = listM123530q12;
        C46499t c46499tM146484c10 = new C46499t.a("map", ok0.INSTANCE.m155079a()).m146486e(listM123530q3).m146484c();
        C47584eg.Companion companion6 = C47584eg.INSTANCE;
        C46499t c46499tM146484c11 = new C46499t.a("description", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion6.m149391a())))).m146486e(listM123530q4).m146484c();
        C46499t c46499tM146484c12 = new C46499t.a("heading", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion6.m149391a())))).m146486e(listM123530q5).m146484c();
        C46499t c46499tM146484c13 = new C46499t.a("mapAction", C47989ge.INSTANCE.m150469a()).m146486e(listM123530q7).m146484c();
        C47949g7.Companion companion7 = C47949g7.INSTANCE;
        C46499t c46499tM146484c14 = new C46499t.a("mapButton", companion7.m150370a()).m146486e(listM123530q10).m146484c();
        xm1.Companion companion8 = xm1.INSTANCE;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(c46499tM146484c10, c46499tM146484c11, c46499tM146484c12, c46499tM146484c13, c46499tM146484c14, new C46499t.a("mapDarkModeImage", companion8.m162376a()).m146486e(listM123530q11).m146484c(), new C46499t.a("mapLightModeImage", companion8.m162376a()).m146486e(listM123530q12).m146484c());
        __summary = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesHeroCarousel", C41062e.m123518e("AffiliatesHeroCarousel")).m146496c(C6343u.f33083a.m27705a()).m146494a());
        __heroCarousel = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesNavigationBar", C41062e.m123518e("AffiliatesNavigationBar")).m146496c(C6309a0.f32876a.m27671a()).m146494a());
        __navigationBar = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesBadge", C41062e.m123518e("AffiliatesBadge")).m146496c(C43585x.f174521a.m136989a()).m146494a());
        __tags = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesSpannableText", C41062e.m123518e("AffiliatesSpannableText")).m146496c(c43400a5.m136804a()).m146494a());
        __title = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesIconText", C41062e.m123518e("AffiliatesIconText")).m146496c(C43492l2.f173968a.m136896a()).m146494a());
        __location = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesCuratedTripItinerary", C41062e.m123518e("AffiliatesCuratedTripItinerary")).m146496c(C6328k.f32972a.m27690a()).m146494a());
        __itinerary = listM123530q19;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesCreatorShop", C41062e.m123518e("AffiliatesCreatorShop")).m146496c(C6312c.f32894a.m27674a()).m146494a());
        __shopDetails = listM123530q20;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesCuratedTripSummary", C41062e.m123518e("AffiliatesCuratedTripSummary")).m146496c(C6341s.f33073a.m27703a()).m146494a());
        __summary1 = listM123530q21;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesCarousel", C41062e.m123518e("AffiliatesCarousel")).m146496c(C6308a.f32869a.m27670a()).m146494a());
        __moreTripsCarousel = listM123530q22;
        List<AbstractC46511z> listM123530q23 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, C41062e.m123518e(ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE)).m146496c(C43666o0.f174847a.m137102a()).m146494a());
        __button1 = listM123530q23;
        List<AbstractC46511z> listM123530q24 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesOutwardLinkAction", C41062e.m123518e("AffiliatesOutwardLinkAction")).m146496c(C43557t3.f174363a.m136961a()).m146494a(), new C46501u.a("AffiliatesShowDialogAction", C41062e.m123518e("AffiliatesShowDialogAction")).m146496c(C6319f0.f32925a.m27681a()).m146494a());
        __action1 = listM123530q24;
        List<AbstractC46511z> listM123530q25 = C41063f.m123530q(new C46499t.a("button", C46503v.m146498b(companion4.m147853a())).m146486e(listM123530q23).m146484c(), new C46499t.a("showActionProgress", companion5.m162790a()).m146484c(), new C46499t.a("action", C46503v.m146498b(companion3.m150932a())).m146486e(listM123530q24).m146484c());
        __onAffiliatesButton = listM123530q25;
        List<AbstractC46511z> listM123530q26 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesButton", C41062e.m123518e("AffiliatesButton")).m146496c(listM123530q25).m146494a());
        __saveItineraryButton = listM123530q26;
        List<AbstractC46511z> listM123530q27 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("AffiliatesDialog", C41062e.m123518e("AffiliatesDialog")).m146496c(C43531q1.f174196a.m136935a()).m146494a());
        __saveItineraryDialog = listM123530q27;
        C46499t c46499tM146484c15 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46499t c46499tM146484c16 = new C46499t.a("map", C46503v.m146498b(C49831pa.INSTANCE.m155486a())).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c17 = new C46499t.a("impressionAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C50869uc.INSTANCE.m159077a())))).m146486e(listM123530q2).m146484c();
        C50858ua.Companion companion9 = C50858ua.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c15, c46499tM146484c16, c46499tM146484c17, new C46499t.a(OTUXParamsKeys.OT_UX_SUMMARY, C46503v.m146498b(companion9.m159049a())).m146486e(listM123530q13).m146484c(), new C46499t.a("heroCarousel", C46503v.m146498b(C49216mc.INSTANCE.m153779a())).m146486e(listM123530q14).m146484c(), new C46499t.a("navigationBar", C46503v.m146498b(C46738ae.INSTANCE.m147198a())).m146486e(listM123530q15).m146484c(), new C46499t.a(C20314k.a.f69535g, C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(C46911b7.INSTANCE.m147674a())))).m146486e(listM123530q16).m146484c(), new C46499t.a("title", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(companion6.m149391a())))).m146486e(listM123530q17).m146484c(), new C46499t.a("location", C46503v.m146498b(C50464sc.INSTANCE.m157228a())).m146486e(listM123530q18).m146484c(), new C46499t.a("itinerary", C46503v.m146498b(C47756fa.INSTANCE.m149852a())).m146486e(listM123530q19).m146484c(), new C46499t.a("shopDetails", C46503v.m146498b(C46929ba.INSTANCE.m147714a())).m146486e(listM123530q20).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_SUMMARY, C46503v.m146498b(companion9.m159049a())).m146486e(listM123530q21).m146484c(), new C46499t.a("moreTripsCarousel", C48570j7.INSTANCE.m152010a()).m146486e(listM123530q22).m146484c(), new C46499t.a("saveItineraryButton", companion7.m150370a()).m146486e(listM123530q26).m146484c(), new C46499t.a("saveItineraryDialog", C48180hb.INSTANCE.m150984a()).m146486e(listM123530q27).m146484c());
        f33046D = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m27702a() {
        return __root;
    }
}
