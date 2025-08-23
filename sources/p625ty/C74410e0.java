package p625ty;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeMicroMessage;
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
import md0.a12;
import md0.bl0;
import md0.cf1;
import md0.e13;
import md0.ef1;
import md0.gh1;
import md0.h32;
import md0.n43;
import md0.r02;
import md0.r33;
import md0.s12;
import md0.s22;
import md0.sm0;
import md0.sq4;
import md0.t12;
import md0.tm0;
import md0.v32;
import md0.vr0;
import md0.wr0;
import md0.x22;
import org.jetbrains.annotations.NotNull;
import p288he.C31920n0;
import p288he.C31943t;
import p405le.C43680x;
import py.C61601k1;
import py.C61606m0;

/* compiled from: LodgingCategorizedUnitSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b:\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001a\u00108\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010\u0007R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010\u0007R\u001d\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b;\u0010\u0007\u001a\u0004\b<\u0010=¨\u0006?"}, m122960d2 = {"Lty/e0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__header", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__featureHeader", "d", "__onIcon", "e", "__graphic", PhoneLaunchActivity.TAG, "__primary", "g", "__baseFeatures", "h", "__features", "i", "__footerButton", "j", "__uisPrimeMessages", "k", "__impressionAnalytics", "l", "__footerText", "m", "__highlightedMessages", "n", "__expandoItemsCard", "o", "__primaryHeader", "p", "__secondaryHeader", "q", "__tertiaryHeader", "r", "__primarySelection", "s", "__secondarySelection", "t", "__tertiarySelections", "u", "__secondarySelections", Defaults.ABLY_VERSION_PARAM, "__propertyUnit", "w", "__primarySelections", "x", "__lodgingReview", "y", "__roomDifferentiators", "z", "__generatedHighlights", "A", "__tnlFields", "B", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.e0 */
/* loaded from: classes15.dex */
public final class C74410e0 {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tnlFields;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: a */
    @NotNull
    public static final C74410e0 f300596a = new C74410e0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __featureHeader;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __onIcon;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __graphic;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primary;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __baseFeatures;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __features;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footerButton;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __uisPrimeMessages;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __impressionAnalytics;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __footerText;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __highlightedMessages;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __expandoItemsCard;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primaryHeader;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondaryHeader;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tertiaryHeader;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primarySelection;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondarySelection;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __tertiarySelections;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __secondarySelections;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __propertyUnit;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __primarySelections;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __lodgingReview;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __roomDifferentiators;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __generatedHighlights;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingHeader", C41062e.m123518e("LodgingHeader")).m146496c(C61606m0.f245010a.m192319a()).m146494a());
        __header = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSHeading", C41062e.m123518e("EGDSHeading")).m146496c(C31920n0.f119972a.m94607a()).m146494a());
        __featureHeader = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(C43680x.f174892a.m137116a()).m146494a());
        __onIcon = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(listM123530q3).m146494a());
        __graphic = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("graphic", C46503v.m146498b(sq4.INSTANCE.m158149a())).m146486e(listM123530q4).m146484c());
        __primary = listM123530q5;
        sm0.Companion companion2 = sm0.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a("primary", companion2.m158074a()).m146486e(listM123530q5).m146484c());
        __baseFeatures = listM123518e;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyInfoItem", C41062e.m123518e("PropertyInfoItem")).m146496c(C74514v2.f301361a.m234565a()).m146494a());
        __features = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSButton", C41063f.m123530q("EGDSOverlayButton", "EGDSSearchFormButton", "FlightsActionButton", "FlightsDialogTrigger", "FlightsExperienceActionButton", "FlightsSmartShoppingActionButton", "InsurTechExperienceDialogTrigger", "PackageUIActionDialogFooterButton", "PackageUIHideSearchFormAction", "PackageUITravelGuideButton", "SupplyCancelWaiverActionButton", "SupplyContentLinkStyleButton", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UISecondaryButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C31943t.f120053a.m94630a()).m146494a());
        __footerButton = listM123530q7;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a(UisPrimeMicroMessage.JSON_PROPERTY_MESSAGE_CONTENT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeMicroMessage.JSON_PROPERTY_SCHEMA_NAME, C46503v.m146498b(companion.m149368a())).m146484c());
        __uisPrimeMessages = listM123530q8;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a(ProductTemplateFailureEventKeys.EVENT_TYPE, vr0.INSTANCE.m161353a()).m146484c(), new C46499t.a("uisPrimeMessages", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(wr0.INSTANCE.m161879a())))).m146486e(listM123530q8).m146484c());
        __impressionAnalytics = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c(), new C46499t.a("impressionAnalytics", a10.INSTANCE.m147017a()).m146486e(listM123530q9).m146484c(), new C46499t.a(ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, companion.m149368a()).m146484c());
        __footerText = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("RatePlanMessage", C41063f.m123530q("LodgingPolicyDialog", "LodgingPlainDialog", "LodgingEnrichedMessage", "LodgingPlainMessage", "LodgingPolicyPopover")).m146496c(C61601k1.f244990a.m192314a()).m146494a());
        __highlightedMessages = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingExpandoItemsCard", C41062e.m123518e("LodgingExpandoItemsCard")).m146496c(C74440j0.f300822a.m234491a()).m146494a());
        __expandoItemsCard = listM123530q12;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("LodgingOfferSelectionHeader", C41062e.m123518e("LodgingOfferSelectionHeader"));
        C74464n0 c74464n0 = C74464n0.f300982a;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c74464n0.m234515a()).m146494a());
        __primaryHeader = listM123530q13;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingOfferSelectionHeader", C41062e.m123518e("LodgingOfferSelectionHeader")).m146496c(c74464n0.m234515a()).m146494a());
        __secondaryHeader = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingOfferSelectionHeader", C41062e.m123518e("LodgingOfferSelectionHeader")).m146496c(c74464n0.m234515a()).m146494a());
        __tertiaryHeader = listM123530q15;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar2 = new C46501u.a("LodgingOfferOption", C41062e.m123518e("LodgingOfferOption"));
        C74458m0 c74458m0 = C74458m0.f300943a;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(c74458m0.m234509a()).m146494a());
        __primarySelection = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingOfferOption", C41062e.m123518e("LodgingOfferOption")).m146496c(c74458m0.m234509a()).m146494a());
        __secondarySelection = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingOfferOption", C41062e.m123518e("LodgingOfferOption")).m146496c(c74458m0.m234509a()).m146494a());
        __tertiarySelections = listM123530q18;
        s12.Companion companion3 = s12.INSTANCE;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("secondarySelection", companion3.m157082a()).m146486e(listM123530q17).m146484c(), new C46499t.a("tertiarySelections", C46503v.m146497a(C46503v.m146498b(companion3.m157082a()))).m146486e(listM123530q18).m146484c());
        __secondarySelections = listM123530q19;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyUnit", C41062e.m123518e("PropertyUnit")).m146496c(C74509u3.f301310a.m234560a()).m146494a());
        __propertyUnit = listM123530q20;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a("primarySelection", companion3.m157082a()).m146486e(listM123530q16).m146484c(), new C46499t.a("secondarySelections", C46503v.m146497a(C46503v.m146498b(h32.INSTANCE.m150880a()))).m146486e(listM123530q19).m146484c(), new C46499t.a("propertyUnit", C46503v.m146498b(r33.INSTANCE.m156575a())).m146486e(listM123530q20).m146484c());
        __primarySelections = listM123530q21;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingReviewSection", C41062e.m123518e("LodgingReviewSection")).m146496c(C74500t0.f301255a.m234551a()).m146494a());
        __lodgingReview = listM123530q22;
        List<AbstractC46511z> listM123530q23 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("HighlightedAttributesSection", C41062e.m123518e("HighlightedAttributesSection")).m146496c(C74526y.f301446a.m234577a()).m146494a());
        __roomDifferentiators = listM123530q23;
        List<AbstractC46511z> listM123530q24 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSGraphicText", C41062e.m123518e("EGDSGraphicText")).m146496c(C74434i0.f300786a.m234485a()).m146494a());
        __generatedHighlights = listM123530q24;
        List<AbstractC46511z> listM123530q25 = C41063f.m123530q(new C46499t.a(Element.JSON_PROPERTY_KEY, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("value", C46503v.m146498b(companion.m149368a())).m146484c());
        __tnlFields = listM123530q25;
        C46499t c46499tM146484c3 = new C46499t.a("unitId", companion.m149368a()).m146484c();
        C46499t c46499tM146484c4 = new C46499t.a("header", a12.INSTANCE.m147021a()).m146486e(listM123530q).m146484c();
        C46499t c46499tM146484c5 = new C46499t.a("featureHeader", tm0.INSTANCE.m158659a()).m146486e(listM123530q2).m146484c();
        e13.Companion companion4 = e13.INSTANCE;
        C46499t c46499tM146484c6 = new C46499t.a("baseFeatures", C46503v.m146497a(C46503v.m146498b(companion4.m149185a()))).m146486e(listM123518e).m146484c();
        C46499t c46499tM146484c7 = new C46499t.a("features", C46503v.m146497a(C46503v.m146498b(companion4.m149185a()))).m146486e(listM123530q6).m146484c();
        C46499t c46499tM146484c8 = new C46499t.a("footerButton", bl0.INSTANCE.m147853a()).m146486e(listM123530q7).m146484c();
        C46499t c46499tM146484c9 = new C46499t.a("footerText", v32.INSTANCE.m159532a()).m146486e(listM123530q10).m146484c();
        C46499t c46499tM146484c10 = new C46499t.a("highlightedMessages", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(n43.INSTANCE.m154233a())))).m146486e(listM123530q11).m146484c();
        C46499t c46499tM146484c11 = new C46499t.a("expandoItemsCard", r02.INSTANCE.m156515a()).m146486e(listM123530q12).m146484c();
        t12.Companion companion5 = t12.INSTANCE;
        __root = C41063f.m123530q(c46499tM146484c3, c46499tM146484c4, c46499tM146484c5, c46499tM146484c6, c46499tM146484c7, c46499tM146484c8, c46499tM146484c9, c46499tM146484c10, c46499tM146484c11, new C46499t.a("primaryHeader", companion5.m158331a()).m146486e(listM123530q13).m146484c(), new C46499t.a("secondaryHeader", companion5.m158331a()).m146486e(listM123530q14).m146484c(), new C46499t.a("tertiaryHeader", companion5.m158331a()).m146486e(listM123530q15).m146484c(), new C46499t.a("primarySelections", C46503v.m146497a(C46503v.m146498b(s22.INSTANCE.m157097a()))).m146486e(listM123530q21).m146484c(), new C46499t.a("lodgingReview", x22.INSTANCE.m162050a()).m146486e(listM123530q22).m146484c(), new C46499t.a("roomDifferentiators", gh1.INSTANCE.m150523a()).m146486e(listM123530q23).m146484c(), new C46499t.a("generatedHighlights", C46503v.m146497a(C46503v.m146498b(companion2.m158074a()))).m146486e(listM123530q24).m146484c(), new C46499t.a("tnlFields", C46503v.m146497a(C46503v.m146498b(cf1.INSTANCE.m148294a()))).m146486e(listM123530q25).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234461a() {
        return __root;
    }
}
