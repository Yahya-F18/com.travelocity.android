package mq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.profilecompleteness.ProfileCompletenessDataTransformerKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import md0.C51324wk;
import md0.a10;
import md0.cm0;
import md0.dk0;
import md0.ef1;
import md0.f21;
import md0.hm0;
import md0.j31;
import org.jetbrains.annotations.NotNull;
import p405le.C43637a;
import p405le.C43643d;

/* compiled from: FlightsDialogFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0007R\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0007R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0007\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lmq/p0;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__dialog", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__content", "d", "__event", "e", "__egcsDisplayAnalytics", PhoneLaunchActivity.TAG, "__displayAnalytics", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mq.p0 */
/* loaded from: classes14.dex */
public final class C52976p0 {

    /* renamed from: a */
    @NotNull
    public static final C52976p0 f212316a = new C52976p0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __dialog;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __content;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __event;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __egcsDisplayAnalytics;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __displayAnalytics;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSDialog", C41063f.m123530q("AdditionalInformationPopoverDialogSection", "ClientSideErrorRepresentationDialog", "EGDSActionDialog", "EGDSFullScreenDialog", "EGDSLoaderDialog", "EGDSSpannableDialog", "PriceInsightsExistingTrackingDialogAction", "PriceInsightsTrackingRetryDialogAction", "SeeAllCategoriesDialog", "ValuePropositionBannerDisclosurePopover")).m146496c(C52959l.f212238a.m166444a()).m146494a());
        __dialog = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSElement", C41063f.m123530q("ActivitySearchForm", "AgencyServiceChargeBanner", "CarSearchForm", "CruiseSearchForm", "DurationSpanSelector", "EGDSBadgeNotification", "EGDSBasicCheckBox", "EGDSBasicLocalizedText", "EGDSBasicOption", "EGDSBasicSelect", "EGDSBasicStepInput", "EGDSBasicTab", "EGDSBasicTabs", "EGDSBasicTravelerSelector", "EGDSBulletedList", "EGDSCardinalLocalizedText", "EGDSComposableTextElementSectionContainer", "EGDSCompositeLocalizedText", "EGDSEmailInputField", "EGDSErrorSummary", "EGDSHeading", "EGDSImageLink", "EGDSImageLinkCard", "EGDSInfantSeatRadioButton", "EGDSLinkList", "EGDSLocalizedTextTemplate", "EGDSLoyaltyBadge", "EGDSNumberInputField", "EGDSOrderedList", "EGDSOverlayButton", "EGDSParagraph", "EGDSPasswordInputField", "EGDSProgramBadge", "EGDSRoomsTravelerSelector", "EGDSSearchFormButton", "EGDSSearchFormDatePickerField", "EGDSSearchFormInputField", "EGDSSearchFormLocationField", "EGDSSearchFormLocationsField", "EGDSSearchFormTravelersField", "EGDSSectionContainer", "EGDSSpannableText", "EGDSStandardBadge", "EGDSStandardLink", "EGDSStandardMessagingCard", "EGDSTextAreaInputField", "EGDSTextIconLinkListItem", "EGDSTextIconList", "EGDSTextIconListItem", "EGDSTextInputField", "EGDSTextListSection", "EGDSTextSection", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem", "EGDSToast", "EGDSTravelerChildAgeSelect", "EGDSTravelerInfantSeatSelection", "EGDSTravelerStepInput", "EGDSTypeaheadInputField", "EGDSUnorderedList", "FlightsActionButton", "FlightsActionCheckbox", "FlightsActionLink", "FlightsDialogTrigger", "FlightSearchForm", "FlightSearchInputForm", "GroundTransportationSearchForm", "HomeTextLinkListItem", "IdentityBasicBlock", "IdentityButton", "IdentityConsentNestedCheckBox", "IdentityEmailInputField", "IdentityImage", "IdentityImageGallery", "IdentityInfoLinkComponent", "IdentityLegalConsentNestedCheckBox", "IdentityLegalConsentPopupComponent", "IdentityPasswordStrengthComponent", "IdentityResendButton", "IdentitySingleColumnComponentLayout", "IdentitySocialButton", "IdentityText", "Illustration", "LodgingSearchForm", "PackagesSearchForm", "ProfileAccountLink", "ProfileActionButtonCard", "ProfileBulletedList", "ProfileEGDSSectionContainer", "ProfileFormHorizontalContainer", "ProfileFormSection", "ProfileLink", "ProfileNumberField", "ProfilePhoneNumberField", "ProfileRadioButton", "ProfileRadioButtonGroup", "ProfileSelectField", "ProfileSlimCard", "ProfileSwitchOption", "ProfileTextField", "SearchFormDurationSpanField", "TripsMediaGallery", "TripsValidatedInput", "UIBanner", "UIEmptyState", "UIMessagingCard", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UIPrimaryFloatingActionButton", "UISecondaryButton", "UISecondaryFloatingActionButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C52963m.f212259a.m166448a()).m146494a());
        __content = listM123530q2;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGClickstreamEvent", C41062e.m123518e("EGClickstreamEvent")).m146496c(C43637a.f174749a.m137073a()).m146494a());
        __event = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("event", C46503v.m146498b(dk0.INSTANCE.m148885a())).m146486e(listM123530q3).m146484c(), new C46499t.a("payload", C46503v.m146498b(C51324wk.INSTANCE.m161773a())).m146484c());
        __egcsDisplayAnalytics = listM123530q4;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("ClientSideAnalytics", C41062e.m123518e("ClientSideAnalytics")).m146496c(C43643d.f174768a.m137079a()).m146494a());
        __displayAnalytics = listM123530q5;
        __root = C41063f.m123530q(new C46499t.a("dialog", C46503v.m146498b(cm0.INSTANCE.m148392a())).m146486e(listM123530q).m146484c(), new C46499t.a("content", C46503v.m146497a(C46503v.m146498b(hm0.INSTANCE.m151135a()))).m146486e(listM123530q2).m146484c(), new C46499t.a("dialogId", C46503v.m146498b(j31.INSTANCE.m151938a())).m146484c(), new C46499t.a("egcsDisplayAnalytics", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(f21.INSTANCE.m149733a())))).m146486e(listM123530q4).m146484c(), new C46499t.a("dynamicDialogId", companion.m149368a()).m146484c(), new C46499t.a("displayAnalytics", a10.INSTANCE.m147017a()).m146486e(listM123530q5).m146484c());
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m166461a() {
        return __root;
    }
}
