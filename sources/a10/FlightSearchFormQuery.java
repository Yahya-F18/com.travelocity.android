package a10;

import b10.C5850a;
import b10.C5853d;
import c10.FlightSearchFormFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import e10.C23835a;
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
import md0.FlightSearchCriteriaInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: FlightSearchFormQuery.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004.02+Bo\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u0005\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b#\u0010\u0012J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u000b2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b2\u0010/\u001a\u0004\b.\u00101R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00058\u0006¢\u0006\f\n\u0004\b0\u0010/\u001a\u0004\b2\u00101R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00058\u0006¢\u0006\f\n\u0004\b3\u0010/\u001a\u0004\b4\u00101R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00058\u0006¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b3\u00101¨\u00066"}, m122960d2 = {"La10/a;", "Lma/y0;", "La10/a$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/uy0;", "flightSearchCriteria", "", "", "features", "", "fixedTravelers", "includeFlightType", "includeCabinClass", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "d", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a10.a, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class FlightSearchFormQuery implements InterfaceC46510y0<Data> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final int f498h = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<FlightSearchCriteriaInput> flightSearchCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> features;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> fixedTravelers;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includeFlightType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includeCabinClass;

    /* compiled from: FlightSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"La10/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a10.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m307a() {
            return "query FlightSearchFormQuery($context: ContextInput!, $flightSearchCriteria: FlightSearchCriteriaInput, $features: [String!], $fixedTravelers: Boolean, $includeFlightType: Boolean = false , $includeCabinClass: Boolean = false ) { searchForm(context: $context) { flight(flightSearchCriteria: $flightSearchCriteria, features: $features, fixedTravelers: $fixedTravelers) { __typename ...FlightSearchFormFragment } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment SearchFormClientSideAnalyticsFragment on ClientSideAnalytics { linkName referrerId eventType }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment EGDSBasicOptionFragment on EGDSBasicOption { label selected value changeAnalytics { __typename ...clientSideAnalytics } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment FlightsResourceLinkActionFragment on FlightsResourceLinkAction { resource { __typename ...uri } }  fragment FlightsRedirectOrDialogFragment on FlightsRedirectOrDialog { nextPage { __typename ...uri } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment FlightsSelectionActionFragment on FlightsSelectionAction { value analyticsList { __typename ...uisPrimeClientSideAnalytics } }  fragment InsuranceCriteriaFragment on InsuranceSwitchToggleAction { insuranceCriteria { freePmpCustomerPlacement selectedProductId insuranceContinuationToken insuranceOfferToken } checkedAccessibilityAnnouncement uncheckedAccessibilityAnnouncement jcidWithoutInsurance: jcid }  fragment flightsJourneySearchCriteria on FlightsJourneySearchCriteria { flightsSearchContext { journeysContinuationId tripType originalBookingId previousOriginalBookingId } previousFlightSelections { journeyIndex offerIdentifier } journeyCriteria { departureDate { day month year } destination origin } searchPreferences { advancedFilters airline cabinClass } travelerDetails { ages count travelerType } }  fragment flightsSearchCriteriaChangeAction on FlightsSearchCriteriaChangeAction { accessibility searchCriteria { __typename ...flightsJourneySearchCriteria } }  fragment flightsNavigateToDetailsAction on FlightsNavigateToDetails { __typename accessibility analyticsList { __typename ...uisPrimeClientSideAnalytics } jcid flightsDetailsStepIndicatorJcid: stepIndicatorJcid obid }  fragment flightsBoundNavigationAction on FlightsBoundNavigation { accessibility analyticsList { __typename ...uisPrimeClientSideAnalytics } mipt flightsBoundNavigationJcid: jcid stepIndicatorJcid }  fragment FlightsClickActionFragment on FlightsClickAction { accessibility analyticsList { __typename ...clientSideAnalytics } }  fragment FlightsDialogCloseActionFragment on FlightsDialogCloseAction { accessibility analyticsList { __typename ...clientSideAnalytics } }  fragment FlightNaturalKey on FlightNaturalKey { offerToken productTokens travelers { age type } ancillaryId }  fragment date on Date { day month year }  fragment PropertyNaturalKey on PropertyNaturalKey { checkIn { __typename ...date } checkOut { __typename ...date } id inventoryType noCreditCard ratePlanId ratePlanType roomTypeId rooms { childAges numberOfAdults } petsIncluded shoppingPath }  fragment CarNaturalKey on CarNaturalKey { offerToken }  fragment multiItemSelectProducts on MultiItemSelectProducts { analyticsList { __typename ...clientSideAnalytics } flightsOfferNaturalKeys { flightNaturalKey { __typename ...FlightNaturalKey } packagedProductsNaturalKeys { __typename ...PropertyNaturalKey ...CarNaturalKey } } multiItemPriceToken }  fragment ClientActionFragment on FlightsClientAction { __typename accessibility analyticsList { __typename ...clientSideAnalytics } ...FlightsResourceLinkActionFragment ...FlightsRedirectOrDialogFragment ...FlightsSelectionActionFragment ...InsuranceCriteriaFragment ...flightsSearchCriteriaChangeAction ...flightsNavigateToDetailsAction ...flightsBoundNavigationAction ...FlightsClickActionFragment ...FlightsDialogCloseActionFragment ...multiItemSelectProducts }  fragment FlightsActionButtonFragment on FlightsActionButton { accessibility clientAction { __typename ...ClientActionFragment } disabled flightsButtonIconPosition: iconPosition icon { __typename ...icon } primary flightsButtonStyle: style width analytics { __typename ...clientSideAnalytics } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment FlightsActionLinkFragment on FlightsActionLink { accessibility clientAction { __typename ...ClientActionFragment } disabled primary icon { __typename ...iconFragment } analytics { __typename ...clientSideAnalytics } flightsButtonIconPosition: iconPosition }  fragment FlightsDialogTriggerFragment on FlightsDialogTrigger { dialogAction dialogId dynamicDialogId trigger { __typename ...FlightsActionButtonFragment ...FlightsActionLinkFragment } }  fragment clientSideIncludeUISPrimeAnalytics on ClientSideAnalytics { eventType linkName referrerId urls uisPrimeMessages { messageContent schemaName } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment flightsReturnToPreviousAction on FlightsReturnToPreviousAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment flightsResourceLinkAction on FlightsResourceLinkAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } resource { __typename ...uri } target }  fragment flightsResourceRedirectAction on FlightsResourceRedirectAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } resource { __typename ...uri } }  fragment flightsTriggerDialogOrSheetAction on FlightsTriggerDialogOrSheetAction { accessibility dialogId dialogAction egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment FlightsExperienceActionButton on FlightsExperienceActionButton { accessibility analytics { __typename ...clientSideIncludeUISPrimeAnalytics } clientAction { __typename accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } ...flightsReturnToPreviousAction ...flightsResourceLinkAction ...flightsResourceRedirectAction ...flightsTriggerDialogOrSheetAction } disabled icon { __typename ...icon } iconPosition id primary style width }  fragment EGDSButtonFragment on EGDSButton { __typename ...FlightsDialogTriggerFragment ...FlightsActionButtonFragment ...FlightsExperienceActionButton }  fragment EGDSPrimaryButtonFragment on UIPrimaryButton { __typename egdsElementId ...EGDSButtonFragment }  fragment EGDSSearchFormSelectActionFragment on EGDSSearchFormSelectAction { analytics { __typename ...SearchFormClientSideAnalyticsFragment } options { __typename ...EGDSBasicOptionFragment } apply { __typename ...EGDSPrimaryButtonFragment } accessibility }  fragment egdsSearchFormInputField on EGDSSearchFormInputField { egdsElementId value label placeholder leftIcon { __typename ...icon } action { __typename ...EGDSSearchFormSelectActionFragment } }  fragment templateModel on TemplateModel { key source }  fragment egdsBasicLocalizedText on EGDSBasicLocalizedText { egdsElementId models { __typename ...templateModel } template text }  fragment cardinalTemplate on CardinalTemplate { category template }  fragment egdsCardinalLocalizedText on EGDSCardinalLocalizedText { egdsElementId models { __typename ...templateModel } templates { __typename ...cardinalTemplate } secondaryTemplates { __typename ...cardinalTemplate } accessibilityTemplates { __typename ...cardinalTemplate } text }  fragment compositeLocalizedTextModel on CompositeLocalizedTextModel { key localizedFragment { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText } }  fragment egdsCompositeLocalizedText on EGDSCompositeLocalizedText { egdsElementId models { __typename ...compositeLocalizedTextModel } template text }  fragment egdsLocalizedText on EGDSLocalizedText { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText ...egdsCompositeLocalizedText }  fragment ClientSideImpressionEventAnalyticsFragment on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment EGDSErrorSummaryFragment on EGDSErrorSummary { egdsElementId goToErrorLinkText goToFirstErrorLinkText heading headingTemplate { __typename ...egdsLocalizedText } body { text } impressionAnalytics { __typename ...ClientSideImpressionEventAnalyticsFragment } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment EGDSTravelerStepInputFragment on EGDSTravelerStepInput { decreaseAnalytics { __typename ...clientSideAnalytics } decreaseText decreaseTextTemplate { __typename ...egdsLocalizedText } egdsElementId increaseAnalytics { __typename ...clientSideAnalytics } increaseText increaseTextTemplate { __typename ...egdsLocalizedText } key label max min step subLabel value }  fragment EGDSTravelerChildAgeSelectFragment on EGDSTravelerChildAgeSelect { disabled errorMessage label options { __typename ...EGDSBasicOptionFragment } labelTemplate { __typename ...egdsBasicLocalizedText } }  fragment EGDSTravelerChildrenFragment on EGDSTravelerChildren { ageTemplate { __typename ...EGDSTravelerChildAgeSelectFragment } ages { __typename ...EGDSTravelerChildAgeSelectFragment } count { __typename ...EGDSTravelerStepInputFragment } }  fragment EGDSTravelerInfantFragment on EGDSTravelerInfant { ageTemplate { __typename ...EGDSTravelerChildAgeSelectFragment } ages { __typename ...EGDSTravelerChildAgeSelectFragment } count { __typename ...EGDSTravelerStepInputFragment } }  fragment EGDSTravelerSelectorRoomFragment on EGDSTravelerSelectorRoom { adults { __typename ...EGDSTravelerStepInputFragment } children { __typename ...EGDSTravelerChildrenFragment } infantsInSeat { __typename ...EGDSTravelerInfantFragment } infantsOnLap { __typename ...EGDSTravelerInfantFragment } label { __typename ...egdsLocalizedText } removeRoomButton { __typename ...egdsButton } travelerNote { __typename ...egdsLocalizedText } }  fragment EGDSMinLengthInputValidationFragment on EGDSMinLengthInputValidation { errorMessage minLength }  fragment EGDSMaxLengthInputValidationFragment on EGDSMaxLengthInputValidation { errorMessage maxLength }  fragment EGDSTravelersInputValidationFragment on EGDSTravelersInputValidation { type maxCount errorMessage errorSummary { __typename ...EGDSErrorSummaryFragment } infantsInSeatPerAdult minAgeToHoldInfant }  fragment EGDSRequiredInputValidationFragment on EGDSRequiredInputValidation { errorMessage }  fragment EGDSSameValueInputValidationFragment on EGDSSameValueInputValidation { errorMessage }  fragment EGDSRangeInputValidationFragment on EGDSRangeInputValidation { min max errorMessage }  fragment EGDSInputValidationFragment on EGDSInputValidation { __typename ...EGDSMinLengthInputValidationFragment ...EGDSMaxLengthInputValidationFragment ...EGDSTravelersInputValidationFragment ...EGDSRequiredInputValidationFragment ...EGDSSameValueInputValidationFragment ...EGDSRangeInputValidationFragment }  fragment EGDSRoomsTravelerSelectorFragment on EGDSRoomsTravelerSelector { title doneButton { __typename ...egdsButton } closeButton { __typename ...egdsButton } addAnotherRoomButton { __typename ...egdsButton } egdsElementId maxRoomCount rooms { __typename ...EGDSTravelerSelectorRoomFragment } validations { __typename ...EGDSInputValidationFragment } }  fragment EGDSBasicCheckBoxFragment on EGDSBasicCheckBox { description enabled errorMessage name state required label { text } checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment EGDSTravelersFragment on EGDSTravelers { adults { __typename ...EGDSTravelerStepInputFragment } children { __typename ...EGDSTravelerChildrenFragment } infantsInSeat { __typename ...EGDSTravelerInfantFragment } infantsOnLap { __typename ...EGDSTravelerInfantFragment } pets { __typename ...EGDSBasicCheckBoxFragment } travelerNote { __typename ...egdsLocalizedText } }  fragment EGDSBasicTravelerSelectorFragment on EGDSBasicTravelerSelector { doneButton { __typename ...egdsButton } closeButton { __typename ...egdsButton } title subTitles travelers { __typename ...EGDSTravelersFragment } egdsElementId validations { __typename ...EGDSInputValidationFragment } }  fragment EGDSOpenTravelerSelectorActionFragment on EGDSOpenTravelerSelectorAction { analytics { __typename ...clientSideAnalytics } travelerSelector { __typename ...EGDSRoomsTravelerSelectorFragment ...EGDSBasicTravelerSelectorFragment } }  fragment searchToolsCompositeLocalizedTextModel on CompositeLocalizedTextModel { key localizedFragment { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText } models { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText } }  fragment searchToolsEgdsCompositeLocalizedText on EGDSCompositeLocalizedText { egdsElementId models { __typename ...searchToolsCompositeLocalizedTextModel } template text }  fragment searchToolsEgdsLocalizedText on EGDSLocalizedText { __typename ...egdsBasicLocalizedText ...egdsCardinalLocalizedText ...searchToolsEgdsCompositeLocalizedText }  fragment egdsSearchFormTravelersField on EGDSSearchFormTravelersField { action { __typename ...EGDSOpenTravelerSelectorActionFragment } travelSelectorElementId: egdsElementId errorMessage instructions travelSelectorLabel: label labelTemplate { __typename ...searchToolsEgdsLocalizedText } leftIcon { __typename ...icon } placeholder required readOnly rightIcon { __typename ...icon } validations { __typename ...EGDSInputValidationFragment } value }  fragment EGDSSubmitSearchFormActionFragment on EGDSSubmitSearchFormAction { analytics { __typename ...SearchFormClientSideAnalyticsFragment } }  fragment EGDSSearchFormButtonFragment on EGDSSearchFormButton { accessibility analytics { __typename ...SearchFormClientSideAnalyticsFragment } disabled icon { __typename ...icon } onClick { __typename ...EGDSSubmitSearchFormActionFragment } primary style }  fragment TypeaheadInfoFragment on TypeaheadInfo { client isDestination lineOfBusiness maxNumberOfResults packageType personalize regionType regionId typeaheadFeatures emptyResultsPlaceholder }  fragment OpenTypeaheadActionFragment on OpenTypeaheadAction { analytics { __typename ...SearchFormClientSideAnalyticsFragment } info { __typename ...TypeaheadInfoFragment } }  fragment egdsSearchFormSelectedLocation on EGDSSearchFormSelectedLocation { text value }  fragment coordinates on Coordinates { latitude longitude }  fragment egdsSearchFormLocationField on EGDSSearchFormLocationField { action { __typename ...OpenTypeaheadActionFragment } egdsElementId errorMessage instructions label labelTemplate { __typename ...egdsLocalizedText } leftIcon { __typename ...icon } placeholder required rightIcon { __typename ...icon } validations { __typename ...EGDSInputValidationFragment } changeAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } closeAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } regionId value multiLocations { __typename ...egdsSearchFormSelectedLocation } debounceRate airportCode coordinates { __typename ...coordinates } pinnedPropertyId }  fragment EGDSSecondaryButtonSwapperFragment on UISecondaryButton { egdsElementId accessibility disabled primary icon { __typename ...iconFragment } analytics { __typename ...SearchFormClientSideAnalyticsFragment } }  fragment EGDSSearchFormLocationsFieldFragment on EGDSSearchFormLocationsField { egdsElementId origin { __typename ...egdsSearchFormLocationField } destination { __typename ...egdsSearchFormLocationField } horizontalSwapper { __typename ...EGDSSecondaryButtonSwapperFragment } verticalSwapper { __typename ...EGDSSecondaryButtonSwapperFragment } validations { __typename ...EGDSInputValidationFragment } }  fragment egdsDatePickerContent on EGDSDatePickerContent { accessibility dateKey text theme }  fragment egdsPlainTextFragment on EGDSPlainText { text }  fragment egdsBasicPillFragment on EGDSBasicPill { __typename accessibility disabled icon { __typename ...iconFragment } id name primary selectAnalytics { __typename ... on ClientSideAnalytics { linkName referrerId eventType } } deselectAnalytics { __typename ... on ClientSideAnalytics { linkName referrerId eventType } } selected selectedText value }  fragment EGDSDatePickerFlexibilityCalendarContentFragment on EGDSDatePickerFlexibilityCalendarContent { title { __typename ...egdsPlainTextFragment } formElementId flexibleDateOptions { __typename ...egdsBasicPillFragment } }  fragment egdsBasicTab on EGDSBasicTab { tabId label accessibility clickAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicTabs on EGDSBasicTabs { selectedTabId tabs { __typename ...egdsBasicTab } }  fragment clientSideIncludeURLsAnalytics on ClientSideAnalytics { __typename ...clientSideAnalytics urls }  fragment egdsBasicCheckBox on EGDSBasicCheckBox { name checkboxLabel: label { text } egdsElementId description state enabled errorMessage value checkboxRequired: required checkedAnalytics { __typename ...clientSideIncludeURLsAnalytics } uncheckedAnalytics { __typename ...clientSideIncludeURLsAnalytics } }  fragment EGDSDatePickerFlexibleNightsFragment on EGDSDatePickerFlexibleNights { heading includeWeekend { __typename ...egdsBasicCheckBox } options { __typename ...egdsBasicPillFragment } }  fragment egdsToggleButton on EGDSToggleButton { primary subText name icon { __typename ...icon } selected selectedAnalytics { __typename ...clientSideAnalytics } unselectedAnalytics { __typename ...clientSideAnalytics } }  fragment egdsToggleButtonGroup on EGDSToggleButtonGroup { options { __typename ...egdsToggleButton } }  fragment EGDSDatePickerFlexibleMonthsFragment on EGDSDatePickerFlexibleMonths { heading subHeading toggleOptions: options { __typename ...egdsToggleButtonGroup } }  fragment EGDSDatePickerFlexibilityDatesContentFragment on EGDSDatePickerFlexibilityDatesContent { nightsSelection { __typename ...EGDSDatePickerFlexibleNightsFragment } monthsSelection { __typename ...EGDSDatePickerFlexibleMonthsFragment } }  fragment EGDSDatePickerFlexibilityContentFragment on EGDSDatePickerFlexibilityContent { calendarContent { __typename ...EGDSDatePickerFlexibilityCalendarContentFragment } contentSelector { __typename ...egdsBasicTabs } flexibleDatesContent { __typename ...EGDSDatePickerFlexibilityDatesContentFragment } flexibilityLabel { __typename ...egdsCardinalLocalizedText } }  fragment EGDSDateRangePickerFragment on EGDSDateRangePicker { buttonText clearButtonText dateFormat dateRangeFormat { template models { source } } datePickerContent { __typename ...egdsDatePickerContent } endDatePlaceholderText firstDayOfWeek footerText maxNumberOfDaysSelected sameDaySelectionAllowed selectedEndDate { __typename ...date } selectedStartDate { __typename ...date } showClearDatesButton startDatePlaceholderText validDaysLowerBoundInclusive { __typename ...date } validDaysUpperBoundInclusive { __typename ...date } submitButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } startDateButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } endDateButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } clearDatesButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } nextButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } previousButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } flexibleDateContent { __typename ...EGDSDatePickerFlexibilityContentFragment } }  fragment EGDSSingleDatePickerFragment on EGDSSingleDatePicker { buttonText clearButtonText clearDatesButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } dateFormat datePickerContent { __typename ...egdsDatePickerContent } firstDayOfWeek footerText selectedStartDate { __typename ...date } showClearDatesButton startDateButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } startDatePlaceholderText submitButtonAnalytics { __typename ...SearchFormClientSideAnalyticsFragment } validDaysLowerBoundInclusive { __typename ...date } validDaysUpperBoundInclusive { __typename ...date } __typename }  fragment EGDSOpenDatePickerActionFragment on EGDSOpenDatePickerAction { accessibility analytics { __typename ...SearchFormClientSideAnalyticsFragment } datePicker { __typename ...EGDSDateRangePickerFragment ...EGDSSingleDatePickerFragment } }  fragment egdsSearchFormDatePickerField on EGDSSearchFormDatePickerField { action { __typename ...EGDSOpenDatePickerActionFragment } egdsElementId errorMessage instructions label labelTemplate { __typename ...egdsLocalizedText } leftIcon { __typename ...icon } placeholder required rightIcon { __typename ...icon } validations { __typename ...EGDSInputValidationFragment } value }  fragment SearchLocationAnalyticsFragment on SearchLocationAnalytics { close itemSelected open recommendationSelected recommendationsPresented }  fragment UIPrimaryFloatingActionButtonFragment on UIPrimaryFloatingActionButton { accessibility action { analytics { __typename ...clientSideAnalytics } } badge disabled egdsElementId icon { __typename ...icon } primary }  fragment SearchLocationContentFragment on SearchLocationContent { categories { address airport alternate attraction city history hotel metroStation nearby popular trainStation trending trendingSearch } clearInput { __typename ...UIPrimaryFloatingActionButtonFragment } close { accessibility analytics { __typename ...SearchFormClientSideAnalyticsFragment } egdsElementId primary } currentLocation { disabledAccessibility disabledText locationText } }  fragment SearchLocationFragment on SearchLocation { analytics { __typename ...SearchLocationAnalyticsFragment } content { __typename ...SearchLocationContentFragment } }  fragment FlightSearchFormTravelersCompositionFragment on FlightSearchFormTravelersComposition { label labelTemplate { __typename ...searchToolsEgdsLocalizedText } title }  fragment EGDSStylizedTextFragment on EGDSStylizedText { accessibility text theme weight __typename }  fragment EGDSPlainTextFragment on EGDSPlainText { text __typename }  fragment EGDSIconTextFragment on EGDSIconText { icon { __typename ...iconFragment } text __typename }  fragment ActionFragment on UILinkAction { accessibility analytics { linkName referrerId __typename } resource { value __typename } target __typename }  fragment EGDSStandardLinkFragment on EGDSStandardLink { action { __typename ...ActionFragment } standardLinkIcon: icon { __typename ...iconFragment } iconPosition size text __typename }  fragment EGDSSpannableTextContentFragment on EGDSText { __typename ...EGDSStylizedTextFragment ...EGDSPlainTextFragment ...EGDSIconTextFragment ...EGDSStandardLinkFragment }  fragment EGDSSpannableTextItemFragment on EGDSText { __typename ... on EGDSGraphicText { __typename text accessibility graphic { __typename ...iconFragment } } ... on EGDSPlainText { __typename text accessibility } }  fragment EGDSSpannableTextFragment on EGDSSpannableText { text contents { __typename ...EGDSSpannableTextContentFragment } inlineContent { __typename ...EGDSSpannableTextItemFragment } __typename }  fragment egdsTextGraphicFragment on EGDSText { __typename ... on EGDSGraphicText { text accessibility graphic { __typename ...iconFragment } } ... on EGDSPlainText { text accessibility } ... on EGDSBasicLocalizedText { text template accessibilityTemplate models { key source } egdsElementId } ... on EGDSCardinalLocalizedText { text accessibilityText egdsElementId models { key source } templates { category template } } }  fragment EGDSSearchPlaybackFragment on EGDSSearchPlayback { primary { __typename text ... on EGDSSpannableText { __typename ...EGDSSpannableTextFragment } } primaryTemplate { __typename ...egdsLocalizedText } secondaries { __typename ...egdsTextGraphicFragment } showAction { __typename ... on EGDSShowSearchFormAction { accessibility analytics { linkName referrerId } icon { token id } } } hideButton { __typename ...egdsButton } }  fragment EGDSCheckBoxFragment on EGDSCheckBox { __typename ...EGDSBasicCheckBoxFragment }  fragment SoftPackagesFragment on SoftPackages { actionURL addCar { __typename ...EGDSCheckBoxFragment } addFlight { __typename ...EGDSCheckBoxFragment } addHotel { __typename ...EGDSCheckBoxFragment } origin { __typename ...egdsSearchFormLocationField } datesForHotelStay { __typename ...egdsSearchFormDatePickerField } maxNumberOfDaysSelected maxBookableTravelers maxTravelersErrorMessage maxDateRangeErrorMessage validDaysUpperBoundInclusive { day month year __typename } __typename }  fragment FlightSearchFormFragment on FlightSearchForm { egdsElementId actionURL localDateFormat maxAllowedLegs flightTypeSelector @include(if: $includeFlightType) { __typename ...egdsSearchFormInputField } errorSummary { __typename ...EGDSErrorSummaryFragment } elements { __typename ...egdsSearchFormTravelersField ...egdsSearchFormInputField @include(if: $includeCabinClass) } search { __typename ...EGDSSearchFormButtonFragment } addLeg { __typename ...egdsButton } removeLeg { __typename ...egdsButton } legHeading { __typename ...egdsBasicLocalizedText } legs { id locations { __typename ...EGDSSearchFormLocationsFieldFragment } date { __typename ...egdsSearchFormDatePickerField } } searchLocation { __typename ...SearchLocationFragment } searchFormAnalytics { __typename datePrefillImpression { __typename ...clientSideAnalytics } } travelersComposition { __typename ...FlightSearchFormTravelersCompositionFragment } playback { __typename ...EGDSSearchPlaybackFragment } softPackages { __typename ...SoftPackagesFragment } }";
        }

        public Companion() {
        }
    }

    /* compiled from: FlightSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"La10/a$b;", "Lma/y0$a;", "La10/a$d;", "searchForm", "<init>", "(La10/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "La10/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()La10/a$d;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a10.a$b, reason: from toString */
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

    /* compiled from: FlightSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"La10/a$c;", "", "", "__typename", "Lc10/a;", "flightSearchFormFragment", "<init>", "(Ljava/lang/String;Lc10/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lc10/a;", "()Lc10/a;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a10.a$c, reason: from toString */
    public static final /* data */ class Flight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FlightSearchFormFragment flightSearchFormFragment;

        public Flight(@NotNull String __typename, FlightSearchFormFragment flightSearchFormFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.flightSearchFormFragment = flightSearchFormFragment;
        }

        /* renamed from: a, reason: from getter */
        public final FlightSearchFormFragment getFlightSearchFormFragment() {
            return this.flightSearchFormFragment;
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
            if (!(other instanceof Flight)) {
                return false;
            }
            Flight flight = (Flight) other;
            return Intrinsics.m123810e(this.__typename, flight.__typename) && Intrinsics.m123810e(this.flightSearchFormFragment, flight.flightSearchFormFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            FlightSearchFormFragment flightSearchFormFragment = this.flightSearchFormFragment;
            return iHashCode + (flightSearchFormFragment == null ? 0 : flightSearchFormFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "Flight(__typename=" + this.__typename + ", flightSearchFormFragment=" + this.flightSearchFormFragment + ")";
        }
    }

    /* compiled from: FlightSearchFormQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"La10/a$d;", "", "La10/a$c;", Constants.PRODUCT_FLIGHT, "<init>", "(La10/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "La10/a$c;", "()La10/a$c;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a10.a$d, reason: from toString */
    public static final /* data */ class SearchForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Flight flight;

        public SearchForm(@NotNull Flight flight) {
            Intrinsics.checkNotNullParameter(flight, "flight");
            this.flight = flight;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Flight getFlight() {
            return this.flight;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SearchForm) && Intrinsics.m123810e(this.flight, ((SearchForm) other).flight);
        }

        public int hashCode() {
            return this.flight.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchForm(flight=" + this.flight + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FlightSearchFormQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<FlightSearchCriteriaInput> flightSearchCriteria, @NotNull AbstractC46506w0<? extends List<String>> features, @NotNull AbstractC46506w0<Boolean> fixedTravelers, @NotNull AbstractC46506w0<Boolean> includeFlightType, @NotNull AbstractC46506w0<Boolean> includeCabinClass) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(flightSearchCriteria, "flightSearchCriteria");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(fixedTravelers, "fixedTravelers");
        Intrinsics.checkNotNullParameter(includeFlightType, "includeFlightType");
        Intrinsics.checkNotNullParameter(includeCabinClass, "includeCabinClass");
        this.context = context;
        this.flightSearchCriteria = flightSearchCriteria;
        this.features = features;
        this.fixedTravelers = fixedTravelers;
        this.includeFlightType = includeFlightType;
        this.includeCabinClass = includeCabinClass;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C5850a.f30944a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<String>> m301b() {
        return this.features;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<Boolean> m302c() {
        return this.fixedTravelers;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<FlightSearchCriteriaInput> m303d() {
        return this.flightSearchCriteria;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m307a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<Boolean> m304e() {
        return this.includeCabinClass;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightSearchFormQuery)) {
            return false;
        }
        FlightSearchFormQuery flightSearchFormQuery = (FlightSearchFormQuery) other;
        return Intrinsics.m123810e(this.context, flightSearchFormQuery.context) && Intrinsics.m123810e(this.flightSearchCriteria, flightSearchFormQuery.flightSearchCriteria) && Intrinsics.m123810e(this.features, flightSearchFormQuery.features) && Intrinsics.m123810e(this.fixedTravelers, flightSearchFormQuery.fixedTravelers) && Intrinsics.m123810e(this.includeFlightType, flightSearchFormQuery.includeFlightType) && Intrinsics.m123810e(this.includeCabinClass, flightSearchFormQuery.includeCabinClass);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<Boolean> m305f() {
        return this.includeFlightType;
    }

    public int hashCode() {
        return (((((((((this.context.hashCode() * 31) + this.flightSearchCriteria.hashCode()) * 31) + this.features.hashCode()) * 31) + this.fixedTravelers.hashCode()) * 31) + this.includeFlightType.hashCode()) * 31) + this.includeCabinClass.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "79c1155f06eef4d9d0827228aad892d032b29b72e97409398369e4e847addebf";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "FlightSearchFormQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C23835a.f83571a.m70088a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C5853d.f30953a.m26467a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "FlightSearchFormQuery(context=" + this.context + ", flightSearchCriteria=" + this.flightSearchCriteria + ", features=" + this.features + ", fixedTravelers=" + this.fixedTravelers + ", includeFlightType=" + this.includeFlightType + ", includeCabinClass=" + this.includeCabinClass + ")";
    }
}
