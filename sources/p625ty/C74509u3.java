package p625ty;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C50518sm;
import md0.a12;
import md0.a13;
import md0.bf1;
import md0.c13;
import md0.e13;
import md0.ef1;
import md0.fl3;
import md0.g03;
import md0.gh1;
import md0.gl3;
import md0.hy1;
import md0.k43;
import md0.l02;
import md0.nb3;
import md0.pz2;
import md0.qz2;
import md0.sq4;
import md0.th1;
import md0.x22;
import md0.yz2;
import org.jetbrains.annotations.NotNull;
import p029ay.C5711j;
import p288he.C31876c0;
import p405le.C43644d0;
import p405le.C43680x;
import py.C61586f1;
import py.C61605m;
import py.C61606m0;
import py.C61615p0;

/* compiled from: PropertyUnitSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b6\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0007R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0007R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0007R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0007R\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0007R\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0007R\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u0007R\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u0007R\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\u0007R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u0007R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u0007R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010\u0007R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0007R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010\u0007R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u0007R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u0010\u0007R\u001a\u00106\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010\u0007R\u001d\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0007\u001a\u0004\b8\u00109¨\u0006;"}, m122960d2 = {"Lty/u3;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__header", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__unitGallery", "d", "__ratePlans", "e", "__icon", PhoneLaunchActivity.TAG, "__header1", "g", "__elements", "h", "__contents", "i", "__bodySubSections", "j", "__roomAmenities", "k", "__header2", "l", "__adaptExAttemptEvents", "m", "__roomHighlights", "n", "__roomHighlightsV2", "o", "__graphic", "p", "__icon1", "q", "__features", "r", "__detailsDialog", "s", "__availabilityCallToAction", "t", "__header3", "u", "__icons", Defaults.ABLY_VERSION_PARAM, "__spaces", "w", "__spaceDetails", "x", "__lodgingReview", "y", "__shoppingJoinListContainer", "z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ty.u3 */
/* loaded from: classes15.dex */
public final class C74509u3 {

    /* renamed from: a */
    @NotNull
    public static final C74509u3 f301310a = new C74509u3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __unitGallery;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __ratePlans;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header1;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __elements;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __contents;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __bodySubSections;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __roomAmenities;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header2;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __adaptExAttemptEvents;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __roomHighlights;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __roomHighlightsV2;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __graphic;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icon1;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __features;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __detailsDialog;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __availabilityCallToAction;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __header3;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __icons;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __spaces;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __spaceDetails;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __lodgingReview;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __shoppingJoinListContainer;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c());
        __header = listM123518e;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyImageGallery", C41062e.m123518e("PropertyImageGallery")).m146496c(C74508u2.f301301a.m234559a()).m146494a());
        __unitGallery = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("RatePlan", C41062e.m123518e("RatePlan")).m146496c(C74520w3.f301394a.m234571a()).m146494a());
        __ratePlans = listM123530q2;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar = new C46501u.a("Icon", C41062e.m123518e("Icon"));
        C43680x c43680x = C43680x.f174892a;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c, aVar.m146496c(c43680x.m137116a()).m146494a());
        __icon = listM123530q3;
        C46499t c46499tM146484c2 = new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, companion.m149368a()).m146484c();
        th1.Companion companion2 = th1.INSTANCE;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(c46499tM146484c2, new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion2.m158586a()).m146486e(listM123530q3).m146484c());
        __header1 = listM123530q4;
        C46499t c46499tM146484c3 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u c46501uM146494a = new C46501u.a("EGDSElement", C41063f.m123530q("ActivitySearchForm", "AgencyServiceChargeBanner", "CarSearchForm", "CruiseSearchForm", "DurationSpanSelector", "EGDSBadgeNotification", "EGDSBasicCheckBox", "EGDSBasicLocalizedText", "EGDSBasicOption", "EGDSBasicSelect", "EGDSBasicStepInput", "EGDSBasicTab", "EGDSBasicTabs", "EGDSBasicTravelerSelector", "EGDSBulletedList", "EGDSCardinalLocalizedText", "EGDSComposableTextElementSectionContainer", "EGDSCompositeLocalizedText", "EGDSEmailInputField", "EGDSErrorSummary", "EGDSHeading", "EGDSImageLink", "EGDSImageLinkCard", "EGDSInfantSeatRadioButton", "EGDSLinkList", "EGDSLocalizedTextTemplate", "EGDSLoyaltyBadge", "EGDSNumberInputField", "EGDSOrderedList", "EGDSOverlayButton", "EGDSParagraph", "EGDSPasswordInputField", "EGDSProgramBadge", "EGDSRoomsTravelerSelector", "EGDSSearchFormButton", "EGDSSearchFormDatePickerField", "EGDSSearchFormInputField", "EGDSSearchFormLocationField", "EGDSSearchFormLocationsField", "EGDSSearchFormTravelersField", "EGDSSectionContainer", "EGDSSpannableText", "EGDSStandardBadge", "EGDSStandardLink", "EGDSStandardMessagingCard", "EGDSTextAreaInputField", "EGDSTextIconLinkListItem", "EGDSTextIconList", "EGDSTextIconListItem", "EGDSTextInputField", "EGDSTextListSection", "EGDSTextSection", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem", "EGDSToast", "EGDSTravelerChildAgeSelect", "EGDSTravelerInfantSeatSelection", "EGDSTravelerStepInput", "EGDSTypeaheadInputField", "EGDSUnorderedList", "FlightsActionButton", "FlightsActionCheckbox", "FlightsActionLink", "FlightsDialogTrigger", "FlightSearchForm", "FlightSearchInputForm", "GroundTransportationSearchForm", "HomeTextLinkListItem", "IdentityBasicBlock", "IdentityButton", "IdentityConsentNestedCheckBox", "IdentityEmailInputField", "IdentityImage", "IdentityImageGallery", "IdentityInfoLinkComponent", "IdentityLegalConsentNestedCheckBox", "IdentityLegalConsentPopupComponent", "IdentityPasswordStrengthComponent", "IdentityResendButton", "IdentitySingleColumnComponentLayout", "IdentitySocialButton", "IdentityText", "Illustration", "LodgingSearchForm", "PackagesSearchForm", "ProfileAccountLink", "ProfileActionButtonCard", "ProfileBulletedList", "ProfileEGDSSectionContainer", "ProfileFormHorizontalContainer", "ProfileFormSection", "ProfileLink", "ProfileNumberField", "ProfilePhoneNumberField", "ProfileRadioButton", "ProfileRadioButtonGroup", "ProfileSelectField", "ProfileSlimCard", "ProfileSwitchOption", "ProfileTextField", "SearchFormDurationSpanField", "TripsMediaGallery", "TripsValidatedInput", "UIBanner", "UIEmptyState", "UIMessagingCard", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UIPrimaryFloatingActionButton", "UISecondaryButton", "UISecondaryFloatingActionButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C31876c0.f119828a.m94563a()).m146494a();
        C46501u.a aVar2 = new C46501u.a(ProductDetailsIdentifiers.TEST_TAG_PROPERTY_CONTENT, C41062e.m123518e(ProductDetailsIdentifiers.TEST_TAG_PROPERTY_CONTENT));
        C74448k2 c74448k2 = C74448k2.f300886a;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(c46499tM146484c3, c46501uM146494a, aVar2.m146496c(c74448k2.m234499a()).m146494a());
        __elements = listM123530q5;
        List<AbstractC46511z> listM123530q6 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a(ProductDetailsIdentifiers.TEST_TAG_PROPERTY_CONTENT, C41062e.m123518e(ProductDetailsIdentifiers.TEST_TAG_PROPERTY_CONTENT)).m146496c(c74448k2.m234499a()).m146494a());
        __contents = listM123530q6;
        List<AbstractC46511z> listM123530q7 = C41063f.m123530q(new C46499t.a("elements", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(qz2.INSTANCE.m156498a())))).m146486e(listM123530q5).m146484c(), new C46499t.a("contents", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(pz2.INSTANCE.m155903a())))).m146486e(listM123530q6).m146484c(), new C46499t.a("maxColumns", C46503v.m146498b(bf1.INSTANCE.m147782a())).m146484c());
        __bodySubSections = listM123530q7;
        a12.Companion companion3 = a12.INSTANCE;
        List<AbstractC46511z> listM123530q8 = C41063f.m123530q(new C46499t.a("header", companion3.m147021a()).m146486e(listM123530q4).m146484c(), new C46499t.a("bodySubSections", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(g03.INSTANCE.m150256a())))).m146486e(listM123530q7).m146484c());
        __roomAmenities = listM123530q8;
        C46499t c46499tM146484c4 = new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c();
        C46501u.a aVar3 = new C46501u.a("LodgingHeader", C41062e.m123518e("LodgingHeader"));
        C61606m0 c61606m0 = C61606m0.f245010a;
        List<AbstractC46511z> listM123530q9 = C41063f.m123530q(c46499tM146484c4, aVar3.m146496c(c61606m0.m192319a()).m146494a());
        __header2 = listM123530q9;
        List<AbstractC46511z> listM123530q10 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingAdaptExAnalyticsEvent", C41062e.m123518e("LodgingAdaptExAnalyticsEvent")).m146496c(C61605m.f245006a.m192318a()).m146494a());
        __adaptExAttemptEvents = listM123530q10;
        List<AbstractC46511z> listM123530q11 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("header", companion3.m147021a()).m146486e(listM123530q9).m146484c(), new C46499t.a("adaptExAttemptEvents", C46503v.m146497a(C46503v.m146498b(hy1.INSTANCE.m151326a()))).m146486e(listM123530q10).m146484c(), new C46501u.a("PropertyInfoContent", C41062e.m123518e("PropertyInfoContent")).m146496c(C61586f1.f244914a.m192299a()).m146494a());
        __roomHighlights = listM123530q11;
        List<AbstractC46511z> listM123530q12 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("HighlightedAttributesSection", C41062e.m123518e("HighlightedAttributesSection")).m146496c(C74526y.f301446a.m234577a()).m146494a());
        __roomHighlightsV2 = listM123530q12;
        List<AbstractC46511z> listM123530q13 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a(), new C46501u.a("Mark", C41062e.m123518e("Mark")).m146496c(C43644d0.f174770a.m137080a()).m146494a());
        __graphic = listM123530q13;
        List<AbstractC46511z> listM123518e2 = C41062e.m123518e(new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c());
        __icon1 = listM123518e2;
        List<AbstractC46511z> listM123530q14 = C41063f.m123530q(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("graphic", sq4.INSTANCE.m158149a()).m146486e(listM123530q13).m146484c(), new C46499t.a(IconElement.JSON_PROPERTY_ICON, companion2.m158586a()).m146486e(listM123518e2).m146484c());
        __features = listM123530q14;
        List<AbstractC46511z> listM123530q15 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("PropertyUnitDetailsDialog", C41062e.m123518e("PropertyUnitDetailsDialog")).m146496c(C74503t3.f301270a.m234554a()).m146494a());
        __detailsDialog = listM123530q15;
        List<AbstractC46511z> listM123530q16 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingButton", C41062e.m123518e("LodgingButton")).m146496c(C74404d0.f300569a.m234455a()).m146494a(), new C46501u.a("LodgingPlainMessage", C41062e.m123518e("LodgingPlainMessage")).m146496c(C61615p0.f245044a.m192328a()).m146494a());
        __availabilityCallToAction = listM123530q16;
        List<AbstractC46511z> listM123530q17 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingHeader", C41062e.m123518e("LodgingHeader")).m146496c(c61606m0.m192319a()).m146494a());
        __header3 = listM123530q17;
        List<AbstractC46511z> listM123530q18 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("Icon", C41062e.m123518e("Icon")).m146496c(c43680x.m137116a()).m146494a());
        __icons = listM123530q18;
        List<AbstractC46511z> listM123530q19 = C41063f.m123530q(new C46499t.a("name", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("description", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c(), new C46499t.a("icons", C46503v.m146497a(C46503v.m146498b(companion2.m158586a()))).m146486e(listM123530q18).m146484c());
        __spaces = listM123530q19;
        List<AbstractC46511z> listM123530q20 = C41063f.m123530q(new C46499t.a("header", C46503v.m146498b(companion3.m147021a())).m146486e(listM123530q17).m146484c(), new C46499t.a(OTUXParamsKeys.OT_UX_SUMMARY, C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c(), new C46499t.a("spaces", C46503v.m146497a(C46503v.m146498b(gl3.INSTANCE.m150597a()))).m146486e(listM123530q19).m146484c());
        __spaceDetails = listM123530q20;
        List<AbstractC46511z> listM123530q21 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("LodgingReviewSection", C41062e.m123518e("LodgingReviewSection")).m146496c(C74500t0.f301255a.m234551a()).m146494a());
        __lodgingReview = listM123530q21;
        List<AbstractC46511z> listM123530q22 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ShoppingJoinListContainer", C41062e.m123518e("ShoppingJoinListContainer")).m146496c(C5711j.f30331a.m25976a()).m146494a());
        __shoppingJoinListContainer = listM123530q22;
        __root = C41063f.m123530q(new C46499t.a("description", companion.m149368a()).m146484c(), new C46499t.a("id", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("header", companion3.m147021a()).m146486e(listM123518e).m146484c(), new C46499t.a("unitGallery", a13.INSTANCE.m147023a()).m146486e(listM123530q).m146484c(), new C46499t.a("ratePlans", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(k43.INSTANCE.m152542a())))).m146486e(listM123530q2).m146484c(), new C46499t.a("matchingFilterIds", C46503v.m146497a(C46503v.m146498b(companion.m149368a()))).m146484c(), new C46499t.a("roomAmenities", yz2.INSTANCE.m163133a()).m146486e(listM123530q8).m146484c(), new C46499t.a("roomHighlights", c13.INSTANCE.m148090a()).m146486e(listM123530q11).m146484c(), new C46499t.a("roomHighlightsV2", gh1.INSTANCE.m150523a()).m146486e(listM123530q12).m146484c(), new C46499t.a("features", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(e13.INSTANCE.m149185a())))).m146486e(listM123530q14).m146484c(), new C46499t.a("detailsDialog", l02.INSTANCE.m153013a()).m146486e(listM123530q15).m146484c(), new C46499t.a("availabilityCallToAction", C50518sm.INSTANCE.m158072a()).m146486e(listM123530q16).m146484c(), new C46499t.a("spaceDetails", fl3.INSTANCE.m150043a()).m146486e(listM123530q20).m146484c(), new C46499t.a("lodgingReview", x22.INSTANCE.m162050a()).m146486e(listM123530q21).m146484c(), new C46499t.a("shoppingJoinListContainer", nb3.INSTANCE.m154323a()).m146486e(listM123530q22).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m234560a() {
        return __root;
    }
}
