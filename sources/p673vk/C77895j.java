package p673vk;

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
import md0.ef1;
import md0.vp0;
import org.jetbrains.annotations.NotNull;
import p288he.C31876c0;
import p288he.C31941s1;

/* compiled from: EGDSLinkListFragmentSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lvk/j;", "", "<init>", "()V", "", "Lma/z;", "b", "Ljava/util/List;", "__listItems", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "__root", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vk.j */
/* loaded from: classes13.dex */
public final class C77895j {

    /* renamed from: a */
    @NotNull
    public static final C77895j f319090a = new C77895j();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __listItems;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final List<AbstractC46511z> __root;

    /* renamed from: d */
    public static final int f319093d;

    static {
        ef1.Companion companion = ef1.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46501u.a("EGDSStandardLink", C41062e.m123518e("EGDSStandardLink")).m146496c(C31941s1.f120045a.m94628a()).m146494a());
        __listItems = listM123530q;
        __root = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.m149368a())).m146484c(), new C46499t.a("listItems", C46503v.m146498b(C46503v.m146497a(C46503v.m146498b(vp0.INSTANCE.m161314a())))).m146486e(listM123530q).m146484c(), new C46501u.a("EGDSElement", C41063f.m123530q("ActivitySearchForm", "AgencyServiceChargeBanner", "CarSearchForm", "CruiseSearchForm", "DurationSpanSelector", "EGDSBadgeNotification", "EGDSBasicCheckBox", "EGDSBasicLocalizedText", "EGDSBasicOption", "EGDSBasicSelect", "EGDSBasicStepInput", "EGDSBasicTab", "EGDSBasicTabs", "EGDSBasicTravelerSelector", "EGDSBulletedList", "EGDSCardinalLocalizedText", "EGDSComposableTextElementSectionContainer", "EGDSCompositeLocalizedText", "EGDSEmailInputField", "EGDSErrorSummary", "EGDSHeading", "EGDSImageLink", "EGDSImageLinkCard", "EGDSInfantSeatRadioButton", "EGDSLinkList", "EGDSLocalizedTextTemplate", "EGDSLoyaltyBadge", "EGDSNumberInputField", "EGDSOrderedList", "EGDSOverlayButton", "EGDSParagraph", "EGDSPasswordInputField", "EGDSProgramBadge", "EGDSRoomsTravelerSelector", "EGDSSearchFormButton", "EGDSSearchFormDatePickerField", "EGDSSearchFormInputField", "EGDSSearchFormLocationField", "EGDSSearchFormLocationsField", "EGDSSearchFormTravelersField", "EGDSSectionContainer", "EGDSSpannableText", "EGDSStandardBadge", "EGDSStandardLink", "EGDSStandardMessagingCard", "EGDSTextAreaInputField", "EGDSTextIconLinkListItem", "EGDSTextIconList", "EGDSTextIconListItem", "EGDSTextInputField", "EGDSTextListSection", "EGDSTextSection", "EGDSTextStandardListItem", "EGDSTextWithMarkListItem", "EGDSToast", "EGDSTravelerChildAgeSelect", "EGDSTravelerInfantSeatSelection", "EGDSTravelerStepInput", "EGDSTypeaheadInputField", "EGDSUnorderedList", "FlightsActionButton", "FlightsActionCheckbox", "FlightsActionLink", "FlightsDialogTrigger", "FlightSearchForm", "FlightSearchInputForm", "GroundTransportationSearchForm", "HomeTextLinkListItem", "IdentityBasicBlock", "IdentityButton", "IdentityConsentNestedCheckBox", "IdentityEmailInputField", "IdentityImage", "IdentityImageGallery", "IdentityInfoLinkComponent", "IdentityLegalConsentNestedCheckBox", "IdentityLegalConsentPopupComponent", "IdentityPasswordStrengthComponent", "IdentityResendButton", "IdentitySingleColumnComponentLayout", "IdentitySocialButton", "IdentityText", "Illustration", "LodgingSearchForm", "PackagesSearchForm", "ProfileAccountLink", "ProfileActionButtonCard", "ProfileBulletedList", "ProfileEGDSSectionContainer", "ProfileFormHorizontalContainer", "ProfileFormSection", "ProfileLink", "ProfileNumberField", "ProfilePhoneNumberField", "ProfileRadioButton", "ProfileRadioButtonGroup", "ProfileSelectField", "ProfileSlimCard", "ProfileSwitchOption", "ProfileTextField", "SearchFormDurationSpanField", "TripsMediaGallery", "TripsValidatedInput", "UIBanner", "UIEmptyState", "UIMessagingCard", ProfileCompletenessDataTransformerKt.PRIMARY_BUTTON_TYPE, "UIPrimaryFloatingActionButton", "UISecondaryButton", "UISecondaryFloatingActionButton", ProfileCompletenessDataTransformerKt.SECONDARY_BUTTON_TYPE)).m146496c(C31876c0.f119828a.m94563a()).m146494a());
        f319093d = 8;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC46511z> m244865a() {
        return __root;
    }
}
