package x10;

import b20.C5871a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.PropertySearchCriteriaInput;
import md0.v33;
import md0.zl2;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import y10.C84587a;
import y10.C84592f;
import z10.LodgingSearchFormFragment;

/* compiled from: LodgingSearchFormQuery.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006.4032+B]\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u0005\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b#\u0010\u0012J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b.\u00101R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00058\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b2\u00101R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00058\u0006¢\u0006\f\n\u0004\b0\u0010/\u001a\u0004\b3\u00101¨\u00065"}, m122960d2 = {"Lx10/a;", "Lma/y0;", "Lx10/a$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/w23;", "propertySearchCriteriaInput", "", "", "features", "", "includeProductSelector", "Lmd0/zl2;", "pageLocation", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "e", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PhoneLaunchActivity.TAG, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x10.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingSearchFormQuery implements InterfaceC46510y0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f336584g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertySearchCriteriaInput> propertySearchCriteriaInput;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> features;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includeProductSelector;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<zl2> pageLocation;

    /* compiled from: LodgingSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lx10/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x10.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m257879a() {
            return "query LodgingSearchFormQuery($context: ContextInput!, $propertySearchCriteriaInput: PropertySearchCriteriaInput, $features: [String!], $includeProductSelector: Boolean = false , $pageLocation: PageLocation) { searchForm(context: $context, pageLocation: $pageLocation) { productSelector @include(if: $includeProductSelector) { products { __typename ...Product } } lodging(propertySearchCriteria: $propertySearchCriteriaInput, features: $features) { __typename ...LodgingSearchFormFragment } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment Product on SearchFormProduct { id label selected type clickAnalytics { __typename ...clientSideAnalytics } }  fragment SearchFormClientSideAnalyticsFragment on ClientSideAnalytics { linkName referrerId eventType }  fragment icon on Icon { id description size token theme title spotLight }  fragment EGDSSubmitSearchFormActionFragment on EGDSSubmitSearchFormAction { analytics { __typename ...SearchFormClientSideAnalyticsFragment } }  fragment EGDSSearchFormButtonFragment on EGDSSearchFormButton { accessibility analytics { __typename ...SearchFormClientSideAnalyticsFragment } disabled icon { __typename ...icon } onClick { __typename ...EGDSSubmitSearchFormActionFragment } primary style }  fragment TypeaheadInfoFragment on TypeaheadInfo { client isDestination lineOfBusiness maxNumberOfResults packageType personalize regionType regionId typeaheadFeatures emptyResultsPlaceholder }  fragment OpenTypeaheadActionFragment on OpenTypeaheadAction { analytics { __typename ...SearchFormClientSideAnalyticsFragment } info { __typename ...TypeaheadInfoFragment } }  fragment templateModel on TemplateModel { key source }  fragment egdsBasicLocalizedText on EGDSBasicLocalizedText { egdsElementId models { __typename ...templateModel } template text }  fragment cardinalTemplate on CardinalTemplate { category template }  fragment egdsCardinalLocalizedText on EGDSCardinalLocalizedText { egdsElementId models { __typename ...templateModel } templates { __typename ...cardinalTemplate } secondaryTemplates { __typename ...cardinalTemplate } accessibilityTemplates { __typename ...cardinalTemplate } text }  fragment compositeLocalizedTextModel on CompositeLocalizedTextModel { key localizedFragment { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText } }  fragment egdsCompositeLocalizedText on EGDSCompositeLocalizedText { egdsElementId models { __typename ...compositeLocalizedTextModel } template text }  fragment egdsLocalizedText on EGDSLocalizedText { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText ...egdsCompositeLocalizedText }  fragment EGDSMinLengthInputValidationFragment on EGDSMinLengthInputValidation { errorMessage minLength }  fragment EGDSMaxLengthInputValidationFragment on EGDSMaxLengthInputValidation { errorMessage maxLength }  fragment ClientSideImpressionEventAnalyticsFragment on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment EGDSErrorSummaryFragment on EGDSErrorSummary { egdsElementId goToErrorLinkText goToFirstErrorLinkText heading headingTemplate { __typename ...egdsLocalizedText } body { text } impressionAnalytics { __typename ...ClientSideImpressionEventAnalyticsFragment } }  fragment EGDSTravelersInputValidationFragment on EGDSTravelersInputValidation { type maxCount errorMessage errorSummary { __typename ...EGDSErrorSummaryFragment } infantsInSeatPerAdult minAgeToHoldInfant }  fragment EGDSRequiredInputValidationFragment on EGDSRequiredInputValidation { errorMessage }  fragment EGDSSameValueInputValidationFragment on EGDSSameValueInputValidation { errorMessage }  fragment EGDSRangeInputValidationFragment on EGDSRangeInputValidation { min max errorMessage }  fragment EGDSInputValidationFragment on EGDSInputValidation { __typename ...EGDSMinLengthInputValidationFragment ...EGDSMaxLengthInputValidationFragment ...EGDSTravelersInputValidationFragment ...EGDSRequiredInputValidationFragment ...EGDSSameValueInputValidationFragment ...EGDSRangeInputValidationFragment }  fragment egdsSearchFormSelectedLocation on EGDSSearchFormSelectedLocation { text value }  fragment coordinates on Coordinates { latitude longitude }  fragment egdsSearchFormLocationField on EGDSSearchFormLocationField { action { __typename ...OpenTypeaheadActionFragment } egdsElementId errorMessage instructions label labelTemplate { __typename ...egdsLocalizedText } leftIcon { __typename ...icon } placeholder required rightIcon { __typename ...icon } validations { __typename ...EGDSInputValidationFragment } changeAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } closeAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } regionId value multiLocations { __typename ...egdsSearchFormSelectedLocation } debounceRate airportCode coordinates { __typename ...coordinates } pinnedPropertyId }  fragment egdsDatePickerContent on EGDSDatePickerContent { accessibility dateKey text theme }  fragment date on Date { day month year }  fragment egdsPlainTextFragment on EGDSPlainText { text }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsBasicPillFragment on EGDSBasicPill { __typename accessibility disabled icon { __typename ...iconFragment } id name primary selectAnalytics { __typename ... on ClientSideAnalytics { linkName referrerId eventType } } deselectAnalytics { __typename ... on ClientSideAnalytics { linkName referrerId eventType } } selected selectedText value }  fragment EGDSDatePickerFlexibilityCalendarContentFragment on EGDSDatePickerFlexibilityCalendarContent { title { __typename ...egdsPlainTextFragment } formElementId flexibleDateOptions { __typename ...egdsBasicPillFragment } }  fragment egdsBasicTab on EGDSBasicTab { tabId label accessibility clickAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicTabs on EGDSBasicTabs { selectedTabId tabs { __typename ...egdsBasicTab } }  fragment clientSideIncludeURLsAnalytics on ClientSideAnalytics { __typename ...clientSideAnalytics urls }  fragment egdsBasicCheckBox on EGDSBasicCheckBox { name checkboxLabel: label { text } egdsElementId description state enabled errorMessage value checkboxRequired: required checkedAnalytics { __typename ...clientSideIncludeURLsAnalytics } uncheckedAnalytics { __typename ...clientSideIncludeURLsAnalytics } }  fragment EGDSDatePickerFlexibleNightsFragment on EGDSDatePickerFlexibleNights { heading includeWeekend { __typename ...egdsBasicCheckBox } options { __typename ...egdsBasicPillFragment } }  fragment egdsToggleButton on EGDSToggleButton { primary subText name icon { __typename ...icon } selected selectedAnalytics { __typename ...clientSideAnalytics } unselectedAnalytics { __typename ...clientSideAnalytics } }  fragment egdsToggleButtonGroup on EGDSToggleButtonGroup { options { __typename ...egdsToggleButton } }  fragment EGDSDatePickerFlexibleMonthsFragment on EGDSDatePickerFlexibleMonths { heading subHeading toggleOptions: options { __typename ...egdsToggleButtonGroup } }  fragment EGDSDatePickerFlexibilityDatesContentFragment on EGDSDatePickerFlexibilityDatesContent { nightsSelection { __typename ...EGDSDatePickerFlexibleNightsFragment } monthsSelection { __typename ...EGDSDatePickerFlexibleMonthsFragment } }  fragment EGDSDatePickerFlexibilityContentFragment on EGDSDatePickerFlexibilityContent { calendarContent { __typename ...EGDSDatePickerFlexibilityCalendarContentFragment } contentSelector { __typename ...egdsBasicTabs } flexibleDatesContent { __typename ...EGDSDatePickerFlexibilityDatesContentFragment } flexibilityLabel { __typename ...egdsCardinalLocalizedText } }  fragment EGDSDateRangePickerFragment on EGDSDateRangePicker { buttonText clearButtonText dateFormat dateRangeFormat { template models { source } } datePickerContent { __typename ...egdsDatePickerContent } endDatePlaceholderText firstDayOfWeek footerText maxNumberOfDaysSelected sameDaySelectionAllowed selectedEndDate { __typename ...date } selectedStartDate { __typename ...date } showClearDatesButton startDatePlaceholderText validDaysLowerBoundInclusive { __typename ...date } validDaysUpperBoundInclusive { __typename ...date } submitButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } startDateButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } endDateButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } clearDatesButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } nextButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } previousButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } flexibleDateContent { __typename ...EGDSDatePickerFlexibilityContentFragment } }  fragment EGDSSingleDatePickerFragment on EGDSSingleDatePicker { buttonText clearButtonText clearDatesButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } dateFormat datePickerContent { __typename ...egdsDatePickerContent } firstDayOfWeek footerText selectedStartDate { __typename ...date } showClearDatesButton startDateButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } startDatePlaceholderText submitButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } validDaysLowerBoundInclusive { __typename ...date } validDaysUpperBoundInclusive { __typename ...date } __typename }  fragment EGDSOpenDatePickerActionFragment on EGDSOpenDatePickerAction { accessibility analytics { __typename ...SearchFormClientSideAnalyticsFragment } datePicker { __typename ...EGDSDateRangePickerFragment ...EGDSSingleDatePickerFragment } }  fragment egdsSearchFormDatePickerField on EGDSSearchFormDatePickerField { action { __typename ...EGDSOpenDatePickerActionFragment } egdsElementId errorMessage instructions label labelTemplate { __typename ...egdsLocalizedText } leftIcon { __typename ...icon } placeholder required rightIcon { __typename ...icon } validations { __typename ...EGDSInputValidationFragment } value }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment EGDSTravelerStepInputFragment on EGDSTravelerStepInput { decreaseAnalytics { __typename ...clientSideAnalytics } decreaseText decreaseTextTemplate { __typename ...egdsLocalizedText } egdsElementId increaseAnalytics { __typename ...clientSideAnalytics } increaseText increaseTextTemplate { __typename ...egdsLocalizedText } key label max min step subLabel value }  fragment EGDSBasicOptionFragment on EGDSBasicOption { label selected value changeAnalytics { __typename ...clientSideAnalytics } }  fragment EGDSTravelerChildAgeSelectFragment on EGDSTravelerChildAgeSelect { disabled errorMessage label options { __typename ...EGDSBasicOptionFragment } labelTemplate { __typename ...egdsBasicLocalizedText } }  fragment EGDSTravelerChildrenFragment on EGDSTravelerChildren { ageTemplate { __typename ...EGDSTravelerChildAgeSelectFragment } ages { __typename ...EGDSTravelerChildAgeSelectFragment } count { __typename ...EGDSTravelerStepInputFragment } }  fragment EGDSTravelerInfantFragment on EGDSTravelerInfant { ageTemplate { __typename ...EGDSTravelerChildAgeSelectFragment } ages { __typename ...EGDSTravelerChildAgeSelectFragment } count { __typename ...EGDSTravelerStepInputFragment } }  fragment EGDSTravelerSelectorRoomFragment on EGDSTravelerSelectorRoom { adults { __typename ...EGDSTravelerStepInputFragment } children { __typename ...EGDSTravelerChildrenFragment } infantsInSeat { __typename ...EGDSTravelerInfantFragment } infantsOnLap { __typename ...EGDSTravelerInfantFragment } label { __typename ...egdsLocalizedText } removeRoomButton { __typename ...egdsButton } travelerNote { __typename ...egdsLocalizedText } }  fragment EGDSRoomsTravelerSelectorFragment on EGDSRoomsTravelerSelector { title doneButton { __typename ...egdsButton } closeButton { __typename ...egdsButton } addAnotherRoomButton { __typename ...egdsButton } egdsElementId maxRoomCount rooms { __typename ...EGDSTravelerSelectorRoomFragment } validations { __typename ...EGDSInputValidationFragment } }  fragment EGDSBasicCheckBoxFragment on EGDSBasicCheckBox { description enabled errorMessage name state required label { text } checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment EGDSTravelersFragment on EGDSTravelers { adults { __typename ...EGDSTravelerStepInputFragment } children { __typename ...EGDSTravelerChildrenFragment } infantsInSeat { __typename ...EGDSTravelerInfantFragment } infantsOnLap { __typename ...EGDSTravelerInfantFragment } pets { __typename ...EGDSBasicCheckBoxFragment } travelerNote { __typename ...egdsLocalizedText } }  fragment EGDSBasicTravelerSelectorFragment on EGDSBasicTravelerSelector { doneButton { __typename ...egdsButton } closeButton { __typename ...egdsButton } title subTitles travelers { __typename ...EGDSTravelersFragment } egdsElementId validations { __typename ...EGDSInputValidationFragment } }  fragment EGDSOpenTravelerSelectorActionFragment on EGDSOpenTravelerSelectorAction { analytics { __typename ...clientSideAnalytics } travelerSelector { __typename ...EGDSRoomsTravelerSelectorFragment ...EGDSBasicTravelerSelectorFragment } }  fragment searchToolsCompositeLocalizedTextModel on CompositeLocalizedTextModel { key localizedFragment { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText } models { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText } }  fragment searchToolsEgdsCompositeLocalizedText on EGDSCompositeLocalizedText { egdsElementId models { __typename ...searchToolsCompositeLocalizedTextModel } template text }  fragment searchToolsEgdsLocalizedText on EGDSLocalizedText { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText ...searchToolsEgdsCompositeLocalizedText }  fragment egdsSearchFormTravelersField on EGDSSearchFormTravelersField { action { __typename ...EGDSOpenTravelerSelectorActionFragment } travelSelectorElementId: egdsElementId errorMessage instructions travelSelectorLabel: label labelTemplate { __typename ...searchToolsEgdsLocalizedText } leftIcon { __typename ...icon } placeholder required readOnly rightIcon { __typename ...icon } validations { __typename ...EGDSInputValidationFragment } value }  fragment EGDSSearchFormElementFragment on EGDSSearchFormElement { __typename ...egdsSearchFormLocationField ...egdsSearchFormDatePickerField ...egdsSearchFormTravelersField }  fragment EGDSStylizedTextFragment on EGDSStylizedText { accessibility text theme weight __typename }  fragment EGDSPlainTextFragment on EGDSPlainText { text __typename }  fragment EGDSIconTextFragment on EGDSIconText { icon { __typename ...iconFragment } text __typename }  fragment ActionFragment on UILinkAction { accessibility analytics { linkName referrerId __typename } resource { value __typename } target __typename }  fragment EGDSStandardLinkFragment on EGDSStandardLink { action { __typename ...ActionFragment } standardLinkIcon: icon { __typename ...iconFragment } iconPosition size text __typename }  fragment EGDSSpannableTextContentFragment on EGDSText { __typename ...EGDSStylizedTextFragment ...EGDSPlainTextFragment ...EGDSIconTextFragment ...EGDSStandardLinkFragment }  fragment EGDSSpannableTextItemFragment on EGDSText { __typename ... on EGDSGraphicText { __typename text accessibility graphic { __typename ...iconFragment } } ... on EGDSPlainText { __typename text accessibility } }  fragment EGDSSpannableTextFragment on EGDSSpannableText { text contents { __typename ...EGDSSpannableTextContentFragment } inlineContent { __typename ...EGDSSpannableTextItemFragment } __typename }  fragment egdsTextGraphicFragment on EGDSText { __typename ... on EGDSGraphicText { text accessibility graphic { __typename ...iconFragment } } ... on EGDSPlainText { text accessibility } ... on EGDSBasicLocalizedText { text template accessibilityTemplate models { key source } egdsElementId } ... on EGDSCardinalLocalizedText { text accessibilityText egdsElementId models { key source } templates { category template } } }  fragment EGDSSearchPlaybackFragment on EGDSSearchPlayback { primary { __typename text ... on EGDSSpannableText { __typename ...EGDSSpannableTextFragment } } primaryTemplate { __typename ...egdsLocalizedText } secondaries { __typename ...egdsTextGraphicFragment } showAction { __typename ... on EGDSShowSearchFormAction { accessibility analytics { linkName referrerId } icon { token id } } } hideButton { __typename ...egdsButton } }  fragment LodgingSearchFormInputIdsFragment on LodgingSearchFormInputIds { dateRangeInputId destinationInputId shoppingSearchCriteriaIds travelerSelectorId }  fragment SearchLocationAnalyticsFragment on SearchLocationAnalytics { close itemSelected open recommendationSelected recommendationsPresented }  fragment UIPrimaryFloatingActionButtonFragment on UIPrimaryFloatingActionButton { accessibility action { analytics { __typename ...clientSideAnalytics } } badge disabled egdsElementId icon { __typename ...icon } primary }  fragment SearchLocationContentFragment on SearchLocationContent { categories { address airport alternate attraction city history hotel metroStation nearby popular trainStation trending trendingSearch } clearInput { __typename ...UIPrimaryFloatingActionButtonFragment } close { accessibility analytics { __typename ...SearchFormClientSideAnalyticsFragment } egdsElementId primary } currentLocation { disabledAccessibility disabledText locationText } }  fragment SearchLocationFragment on SearchLocation { analytics { __typename ...SearchLocationAnalyticsFragment } content { __typename ...SearchLocationContentFragment } }  fragment EGUisMicroMessageFragment on EGUisMicroMessage { messageContent schemaName }  fragment SearchFormAdaptExSuccessEventFragment on SearchFormAdaptExSuccessEvent { datePrefill { __typename ...EGUisMicroMessageFragment } }  fragment EGDSCheckBoxFragment on EGDSCheckBox { __typename ...EGDSBasicCheckBoxFragment }  fragment SoftPackagesFragment on SoftPackages { actionURL addCar { __typename ...EGDSCheckBoxFragment } addFlight { __typename ...EGDSCheckBoxFragment } addHotel { __typename ...EGDSCheckBoxFragment } origin { __typename ...egdsSearchFormLocationField } datesForHotelStay { __typename ...egdsSearchFormDatePickerField } maxNumberOfDaysSelected maxBookableTravelers maxTravelersErrorMessage maxDateRangeErrorMessage validDaysUpperBoundInclusive { day month year __typename } __typename }  fragment EGDSSearchFormMoreInfoTriggerSheetFragment on EGDSSheet { closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } sheetTypes { __typename ... on EGDSSheetTypePerViewSize { sheetType viewSize } } }  fragment EGDSSearchFormMoreInfoTriggerFragment on EGDSMoreInfoTrigger { text icon { __typename ...icon } triggerAction { accessibility text analytics { __typename ...clientSideAnalytics } sheet { __typename ...EGDSSearchFormMoreInfoTriggerSheetFragment } } }  fragment SearchFormMessagingFragment on SearchFormMessaging { primary moreInfoTrigger { __typename ...EGDSSearchFormMoreInfoTriggerFragment } illustration { description url id } }  fragment LodgingSearchFormAnalyticsFragment on LodgingSearchFormAnalytics { datePrefillImpression { __typename ...clientSideAnalytics } }  fragment LodgingSearchFormFragment on LodgingSearchForm { button { __typename ...EGDSSearchFormButtonFragment } elements { __typename ...EGDSSearchFormElementFragment } playback { __typename ...EGDSSearchPlaybackFragment } search { __typename ...EGDSSearchFormButtonFragment } errorSummary { __typename ...EGDSErrorSummaryFragment } lodgingSearchFormInputIds { __typename ...LodgingSearchFormInputIdsFragment } searchLocation { __typename ...SearchLocationFragment } adaptExSuccessEvent { __typename ...SearchFormAdaptExSuccessEventFragment } softPackages { __typename ...SoftPackagesFragment } valuePropMessage { __typename ...SearchFormMessagingFragment } searchFormAnalytics { __typename ...LodgingSearchFormAnalyticsFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: LodgingSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lx10/a$b;", "Lma/y0$a;", "Lx10/a$f;", "searchForm", "<init>", "(Lx10/a$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lx10/a$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx10/a$f;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x10.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchForm searchForm;

        public Data(@NotNull SearchForm searchForm) {
            Intrinsics.checkNotNullParameter(searchForm, "searchForm");
            this.searchForm = searchForm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SearchForm getSearchForm() {
            return this.searchForm;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.searchForm, ((Data) other).searchForm);
        }

        public int hashCode() {
            return this.searchForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(searchForm=" + this.searchForm + ")";
        }
    }

    /* compiled from: LodgingSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx10/a$c;", "", "", "__typename", "Lz10/q;", "lodgingSearchFormFragment", "<init>", "(Ljava/lang/String;Lz10/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz10/q;", "()Lz10/q;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x10.a$c, reason: from toString */
    public static final /* data */ class Lodging {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LodgingSearchFormFragment lodgingSearchFormFragment;

        public Lodging(@NotNull String __typename, LodgingSearchFormFragment lodgingSearchFormFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.lodgingSearchFormFragment = lodgingSearchFormFragment;
        }

        /* renamed from: a, reason: from getter */
        public final LodgingSearchFormFragment getLodgingSearchFormFragment() {
            return this.lodgingSearchFormFragment;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Lodging)) {
                return false;
            }
            Lodging lodging = (Lodging) other;
            return Intrinsics.m123810e(this.__typename, lodging.__typename) && Intrinsics.m123810e(this.lodgingSearchFormFragment, lodging.lodgingSearchFormFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LodgingSearchFormFragment lodgingSearchFormFragment = this.lodgingSearchFormFragment;
            return iHashCode + (lodgingSearchFormFragment == null ? 0 : lodgingSearchFormFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Lodging(__typename=" + this.__typename + ", lodgingSearchFormFragment=" + this.lodgingSearchFormFragment + ")";
        }
    }

    /* compiled from: LodgingSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lx10/a$d;", "", "", "__typename", "Lz10/f0;", "product", "<init>", "(Ljava/lang/String;Lz10/f0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lz10/f0;", "()Lz10/f0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x10.a$d, reason: from toString */
    public static final /* data */ class Product {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final z10.Product product;

        public Product(@NotNull String __typename, @NotNull z10.Product product) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(product, "product");
            this.__typename = __typename;
            this.product = product;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final z10.Product getProduct() {
            return this.product;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Product)) {
                return false;
            }
            Product product = (Product) other;
            return Intrinsics.m123810e(this.__typename, product.__typename) && Intrinsics.m123810e(this.product, product.product);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.product.hashCode();
        }

        @NotNull
        public String toString() {
            return "Product(__typename=" + this.__typename + ", product=" + this.product + ")";
        }
    }

    /* compiled from: LodgingSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lx10/a$e;", "", "", "Lx10/a$d;", "products", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x10.a$e, reason: from toString */
    public static final /* data */ class ProductSelector {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Product> products;

        public ProductSelector(@NotNull List<Product> products) {
            Intrinsics.checkNotNullParameter(products, "products");
            this.products = products;
        }

        @NotNull
        /* renamed from: a */
        public final List<Product> m257885a() {
            return this.products;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ProductSelector) && Intrinsics.m123810e(this.products, ((ProductSelector) other).products);
        }

        public int hashCode() {
            return this.products.hashCode();
        }

        @NotNull
        public String toString() {
            return "ProductSelector(products=" + this.products + ")";
        }
    }

    /* compiled from: LodgingSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lx10/a$f;", "", "Lx10/a$e;", "productSelector", "Lx10/a$c;", "lodging", "<init>", "(Lx10/a$e;Lx10/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx10/a$e;", "b", "()Lx10/a$e;", "Lx10/a$c;", "()Lx10/a$c;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x10.a$f, reason: from toString */
    public static final /* data */ class SearchForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final ProductSelector productSelector;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Lodging lodging;

        public SearchForm(ProductSelector productSelector, @NotNull Lodging lodging) {
            Intrinsics.checkNotNullParameter(lodging, "lodging");
            this.productSelector = productSelector;
            this.lodging = lodging;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Lodging getLodging() {
            return this.lodging;
        }

        /* renamed from: b, reason: from getter */
        public final ProductSelector getProductSelector() {
            return this.productSelector;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchForm)) {
                return false;
            }
            SearchForm searchForm = (SearchForm) other;
            return Intrinsics.m123810e(this.productSelector, searchForm.productSelector) && Intrinsics.m123810e(this.lodging, searchForm.lodging);
        }

        public int hashCode() {
            ProductSelector productSelector = this.productSelector;
            return ((productSelector == null ? 0 : productSelector.hashCode()) * 31) + this.lodging.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchForm(productSelector=" + this.productSelector + ", lodging=" + this.lodging + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LodgingSearchFormQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> propertySearchCriteriaInput, @NotNull AbstractC46506w0<? extends List<String>> features, @NotNull AbstractC46506w0<Boolean> includeProductSelector, @NotNull AbstractC46506w0<? extends zl2> pageLocation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(propertySearchCriteriaInput, "propertySearchCriteriaInput");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(includeProductSelector, "includeProductSelector");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        this.context = context;
        this.propertySearchCriteriaInput = propertySearchCriteriaInput;
        this.features = features;
        this.includeProductSelector = includeProductSelector;
        this.pageLocation = pageLocation;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C84587a.f348346a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<String>> m257875b() {
        return this.features;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<Boolean> m257876c() {
        return this.includeProductSelector;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<zl2> m257877d() {
        return this.pageLocation;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m257879a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<PropertySearchCriteriaInput> m257878e() {
        return this.propertySearchCriteriaInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingSearchFormQuery)) {
            return false;
        }
        LodgingSearchFormQuery lodgingSearchFormQuery = (LodgingSearchFormQuery) other;
        return Intrinsics.m123810e(this.context, lodgingSearchFormQuery.context) && Intrinsics.m123810e(this.propertySearchCriteriaInput, lodgingSearchFormQuery.propertySearchCriteriaInput) && Intrinsics.m123810e(this.features, lodgingSearchFormQuery.features) && Intrinsics.m123810e(this.includeProductSelector, lodgingSearchFormQuery.includeProductSelector) && Intrinsics.m123810e(this.pageLocation, lodgingSearchFormQuery.pageLocation);
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.propertySearchCriteriaInput.hashCode()) * 31) + this.features.hashCode()) * 31) + this.includeProductSelector.hashCode()) * 31) + this.pageLocation.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "41f4d5e8d0fb3ae1dc2a1745631e8da041ea4b5410041c73e0da06b644b1119a";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "LodgingSearchFormQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C5871a.f30987a.m26521a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C84592f.f348361a.m266251a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "LodgingSearchFormQuery(context=" + this.context + ", propertySearchCriteriaInput=" + this.propertySearchCriteriaInput + ", features=" + this.features + ", includeProductSelector=" + this.includeProductSelector + ", pageLocation=" + this.pageLocation + ")";
    }
}
