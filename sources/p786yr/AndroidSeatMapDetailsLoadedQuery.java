package p786yr;

import as.EGDSBasicTabsFragment;
import as.EGDSLocalizedTextFragment;
import as.FlightsJourneySeatContentFragment;
import as.FlightsSeatAncillaryFooterFragment;
import as.FlightsUIFloatingActionButtonFragment;
import as.SeatDetailsDialogFragment;
import as.SeatDetailsErrorFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import er.FlightsAncillarySelectFragment;
import io.ably.lib.transport.Defaults;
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
import md0.FlightsAncillaryCriteriaInput;
import md0.ShoppingContextInput;
import md0.gb1;
import md0.i91;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p161cs.C20585b;
import p820zr.C88415a0;
import p820zr.C88424f;
import qa.InterfaceC62145g;

/* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b!\b\u0087\b\u0018\u0000 42\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00170456,789:;<=2>?@ABCDEF*B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b*\u0010/R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b2\u00101\u001a\u0004\b0\u00103¨\u0006G"}, m122960d2 = {"Lyr/b;", "Lma/y0;", "Lyr/b$c;", "Lmd0/u40;", "context", "Lmd0/b01;", "ancillaryCriteria", "Lma/w0;", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/i91;", "queryState", "<init>", "(Lmd0/u40;Lmd0/b01;Lma/w0;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/b01;", "()Lmd0/b01;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "d", "()Lma/w0;", "e", "p", "n", "w", "j", "k", "i", "m", "h", "l", PhoneLaunchActivity.TAG, "s", "o", "q", "r", "t", "u", Defaults.ABLY_VERSION_PARAM, "g", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yr.b, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class AndroidSeatMapDetailsLoadedQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f354649f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightsAncillaryCriteriaInput ancillaryCriteria;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<i91> queryState;

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lyr/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m269982a() {
            return "query androidSeatMapDetailsLoaded($context: ContextInput!, $ancillaryCriteria: FlightsAncillaryCriteriaInput!, $shoppingContext: ShoppingContextInput, $queryState: FlightsQueryState) { flightsAncillary(context: $context, ancillaryCriteria: $ancillaryCriteria, shoppingContext: $shoppingContext, queryState: $queryState) { seatAncillaryDetails { __typename ... on FlightsSeatAncillaryDetailsLoaded { offerIdentifier flightsExperience content { __typename travelerInfo { __typename ...EGDSBasicTabsFragment } journeySelectionDropDown { __typename ...FlightsAncillarySelectFragment } legendButton { __typename ...FlightsUIFloatingActionButtonFragment } journeySeatMapCabinSections { __typename ... on FlightsJourneySeatAncillaryCabinSuccess { journeySeatContent { __typename ...FlightsJourneySeatContentFragment } __typename } ... on FlightsJourneySeatAncillaryCabinFailure { errorMessage { __typename ...SeatDetailsErrorFragment } __typename } } } flightsAncillaryDialog { __typename ...SeatDetailsDialogFragment } seatSelectionToastMessages { __typename ... on FlightsSeatSelectionToastMessages { seatSelectionErrorMessage { __typename ...EGDSLocalizedTextFragment } seatSelectionForTripMessage { __typename ...EGDSLocalizedTextFragment } seatUnselectionErrorMessage { __typename ...EGDSLocalizedTextFragment } seatUnselectionSuccessMessage { __typename ...EGDSLocalizedTextFragment } selectSeatForNextTravelerMessage { __typename ...EGDSLocalizedTextFragment } } } footer { __typename ...FlightsSeatAncillaryFooterFragment } __typename } } __typename } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment EGDSBasicTabsFragment on EGDSBasicTabs { egdsElementId selectedTabId tabs { __typename ... on EGDSBasicTab { tabId label accessibility clickAnalytics { __typename ...clientSideAnalytics } __typename } } __typename }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsBasicOption on EGDSBasicOption { label selected value changeAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicSelect on EGDSBasicSelect { egdsElementId disabled errorMessage icon { __typename ...iconFragment } label options { __typename ...egdsBasicOption } readOnly clickAnalytics { __typename ...clientSideAnalytics } }  fragment FlightsAncillarySelectFragment on FlightsAncillarySelect { optionLabels selectOptions { __typename ...egdsBasicSelect } }  fragment FlightsUIFloatingActionButtonFragment on UIFloatingActionButton { accessibility analytics { __typename ...clientSideAnalytics } primary icon { __typename ...iconFragment } __typename }  fragment FlightsAnalyticsFragment on FlightsAnalytics { linkName referrerId __typename }  fragment EGAnalyticsTrackingFragment on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation clickstreamTraceId }  fragment FlightsClickStreamAnalyticsFragment on FlightsClickStreamAnalytics { event { __typename ...EGAnalyticsTrackingFragment } payload }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment FlightsResourceLinkActionFragment on FlightsResourceLinkAction { resource { __typename ...uri } }  fragment FlightsRedirectOrDialogFragment on FlightsRedirectOrDialog { nextPage { __typename ...uri } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment FlightsSelectionActionFragment on FlightsSelectionAction { value analyticsList { __typename ...uisPrimeClientSideAnalytics } }  fragment InsuranceCriteriaFragment on InsuranceSwitchToggleAction { insuranceCriteria { freePmpCustomerPlacement selectedProductId insuranceContinuationToken insuranceOfferToken } checkedAccessibilityAnnouncement uncheckedAccessibilityAnnouncement jcidWithoutInsurance: jcid }  fragment flightsJourneySearchCriteria on FlightsJourneySearchCriteria { flightsSearchContext { journeysContinuationId tripType originalBookingId previousOriginalBookingId } previousFlightSelections { journeyIndex offerIdentifier } journeyCriteria { departureDate { day month year } destination origin } searchPreferences { advancedFilters airline cabinClass } travelerDetails { ages count travelerType } }  fragment flightsSearchCriteriaChangeAction on FlightsSearchCriteriaChangeAction { accessibility searchCriteria { __typename ...flightsJourneySearchCriteria } }  fragment flightsNavigateToDetailsAction on FlightsNavigateToDetails { __typename accessibility analyticsList { __typename ...uisPrimeClientSideAnalytics } jcid flightsDetailsStepIndicatorJcid: stepIndicatorJcid obid }  fragment flightsBoundNavigationAction on FlightsBoundNavigation { accessibility analyticsList { __typename ...uisPrimeClientSideAnalytics } mipt flightsBoundNavigationJcid: jcid stepIndicatorJcid }  fragment FlightsClickActionFragment on FlightsClickAction { accessibility analyticsList { __typename ...clientSideAnalytics } }  fragment FlightsDialogCloseActionFragment on FlightsDialogCloseAction { accessibility analyticsList { __typename ...clientSideAnalytics } }  fragment FlightNaturalKey on FlightNaturalKey { offerToken productTokens travelers { age type } ancillaryId }  fragment date on Date { day month year }  fragment PropertyNaturalKey on PropertyNaturalKey { checkIn { __typename ...date } checkOut { __typename ...date } id inventoryType noCreditCard ratePlanId ratePlanType roomTypeId rooms { childAges numberOfAdults } petsIncluded shoppingPath }  fragment CarNaturalKey on CarNaturalKey { offerToken }  fragment multiItemSelectProducts on MultiItemSelectProducts { analyticsList { __typename ...clientSideAnalytics } flightsOfferNaturalKeys { flightNaturalKey { __typename ...FlightNaturalKey } packagedProductsNaturalKeys { __typename ...PropertyNaturalKey ...CarNaturalKey } } multiItemPriceToken }  fragment ClientActionFragment on FlightsClientAction { __typename accessibility analyticsList { __typename ...clientSideAnalytics } ...FlightsResourceLinkActionFragment ...FlightsRedirectOrDialogFragment ...FlightsSelectionActionFragment ...InsuranceCriteriaFragment ...flightsSearchCriteriaChangeAction ...flightsNavigateToDetailsAction ...flightsBoundNavigationAction ...FlightsClickActionFragment ...FlightsDialogCloseActionFragment ...multiItemSelectProducts }  fragment FlightsActionButtonFragment on FlightsActionButton { accessibility clientAction { __typename ...ClientActionFragment } disabled flightsButtonIconPosition: iconPosition icon { __typename ...icon } primary flightsButtonStyle: style width analytics { __typename ...clientSideAnalytics } }  fragment FlightsActionLinkFragment on FlightsActionLink { accessibility clientAction { __typename ...ClientActionFragment } disabled primary icon { __typename ...iconFragment } analytics { __typename ...clientSideAnalytics } flightsButtonIconPosition: iconPosition }  fragment FlightsDialogTriggerFragment on FlightsDialogTrigger { dialogAction dialogId dynamicDialogId trigger { __typename ...FlightsActionButtonFragment ...FlightsActionLinkFragment } }  fragment clientSideIncludeUISPrimeAnalytics on ClientSideAnalytics { eventType linkName referrerId urls uisPrimeMessages { messageContent schemaName } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment flightsReturnToPreviousAction on FlightsReturnToPreviousAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment flightsResourceLinkAction on FlightsResourceLinkAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } resource { __typename ...uri } target }  fragment flightsResourceRedirectAction on FlightsResourceRedirectAction { accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } resource { __typename ...uri } }  fragment flightsTriggerDialogOrSheetAction on FlightsTriggerDialogOrSheetAction { accessibility dialogId dialogAction egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } }  fragment FlightsExperienceActionButton on FlightsExperienceActionButton { accessibility analytics { __typename ...clientSideIncludeUISPrimeAnalytics } clientAction { __typename accessibility analyticsList { __typename ...clientSideAnalytics } egcsAnalytics { event { __typename ...clickStreamEventFragment } payload } ...flightsReturnToPreviousAction ...flightsResourceLinkAction ...flightsResourceRedirectAction ...flightsTriggerDialogOrSheetAction } disabled icon { __typename ...icon } iconPosition id primary style width }  fragment EGDSButtonFragment on EGDSButton { __typename ...FlightsDialogTriggerFragment ...FlightsActionButtonFragment ...FlightsExperienceActionButton }  fragment EGDSActionDialogFragment on EGDSActionDialog { __typename footer { __typename buttons { __typename ...EGDSButtonFragment } } }  fragment egdsDialogToolbar on EGDSDialogToolbar { closeText title }  fragment egdsFullScreenDialog on EGDSFullScreenDialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { __typename ...egdsDialogToolbar } }  fragment EGDSDialogFragment on EGDSDialog { __typename closeAnalytics { __typename ...clientSideAnalytics } ...EGDSActionDialogFragment ...egdsFullScreenDialog }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment UIMessagingCardFragment on UIMessagingCard { primary secondaries graphic { __typename ...UIGraphicFragment } }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment flightsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsStylizedText } text }  fragment EGDSElementFragment on EGDSElement { __typename ... on EGDSHeading { text headingType } ... on EGDSParagraph { text style } ...egdsStandardLink ...UIMessagingCardFragment ...FlightsActionButtonFragment ...FlightsDialogTriggerFragment ...egdsBulletedList ...flightsSpannableText ...FlightsActionLinkFragment }  fragment FlightsDialogFragment on FlightsDialog { dialog { __typename ...EGDSDialogFragment } content { __typename ...EGDSElementFragment } dialogId egcsDisplayAnalytics { event { __typename ...clickStreamEventFragment } payload } dynamicDialogId displayAnalytics { __typename ...clientSideAnalytics } }  fragment EGDSLocalizedTextFragment on EGDSBasicLocalizedText { accessibilityTemplate egdsElementId models { key source } template text }  fragment EGDSTextStandardListItemFragment on EGDSTextStandardListItem { text __typename }  fragment EGDSTextIconListItemFragment on EGDSTextIconListItem { icon { __typename ...iconFragment } text __typename }  fragment EGDSTextListItemFragment on EGDSTextListItem { __typename ...EGDSTextStandardListItemFragment ...EGDSTextIconListItemFragment }  fragment EGDSUnorderedListFragment on EGDSUnorderedList { listItems { __typename ...EGDSTextListItemFragment } textListSize: size __typename }  fragment EGDSTextListFragment on EGDSTextList { __typename ...EGDSUnorderedListFragment }  fragment EGDSStylizedTextFragment on EGDSStylizedText { accessibility text theme weight __typename }  fragment EGDSPlainTextFragment on EGDSPlainText { text __typename }  fragment EGDSIconTextFragment on EGDSIconText { icon { __typename ...iconFragment } text __typename }  fragment ActionFragment on UILinkAction { accessibility analytics { linkName referrerId __typename } resource { value __typename } target __typename }  fragment EGDSStandardLinkFragment on EGDSStandardLink { action { __typename ...ActionFragment } standardLinkIcon: icon { __typename ...iconFragment } iconPosition size text __typename }  fragment EGDSSpannableTextContentFragment on EGDSText { __typename ...EGDSStylizedTextFragment ...EGDSPlainTextFragment ...EGDSIconTextFragment ...EGDSStandardLinkFragment }  fragment EGDSSpannableTextItemFragment on EGDSText { __typename ... on EGDSGraphicText { __typename text accessibility graphic { __typename ...iconFragment } } ... on EGDSPlainText { __typename text accessibility } }  fragment EGDSSpannableTextFragment on EGDSSpannableText { text contents { __typename ...EGDSSpannableTextContentFragment } inlineContent { __typename ...EGDSSpannableTextItemFragment } __typename }  fragment EGDSPriceInfoSummaryFragment on FlightsPriceInfoSummary { accessibilityInfo primaryText { __typename ...EGDSSpannableTextFragment } secondaryText { __typename ...EGDSSpannableTextFragment } }  fragment FlightsSeatInfoFragment on FlightsSeatInfo { amenities { __typename ...EGDSTextListFragment } closeSeat { __typename ...FlightsActionButtonFragment } selectSeat { __typename ...FlightsActionButtonFragment } unselectSeat { __typename ...FlightsActionButtonFragment } priceInfoSummary { __typename ...EGDSPriceInfoSummaryFragment } ancillaryToken __typename }  fragment FlightsSeatCellFragment on FlightsSeatCell { accessibilityMessage action { analyticsList { __typename ...FlightsAnalyticsFragment } egcsOnClickAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } type enable icon { __typename ...icon } displayAction __typename } clickAnalytics { __typename ...FlightsAnalyticsFragment } exitRowDialog { __typename ...FlightsDialogFragment } selectedSeatAccessibility { __typename ...EGDSLocalizedTextFragment } icon { __typename ...icon } id isEmpty name theme info { __typename ...FlightsSeatInfoFragment } span variant __typename }  fragment FlightsSeatMapRowFragment on FlightsSeatMapRow { seatMapRowSeats { __typename ...FlightsSeatCellFragment } __typename }  fragment FlightsSeatMapCabinWingDetails on SeatMapCabinWingDetails { startRow endRow __typename }  fragment FlightsSeatMapCabinDimensionDetails on SeatMapCabinDimensionDetails { wingDetails { __typename ...FlightsSeatMapCabinWingDetails } rowsCount columnsCount exitsCount aislesCount __typename }  fragment FlightsSeatMapGridDetailsFragment on FlightsSeatMapGridDetails { seatMapRows { __typename ...FlightsSeatMapRowFragment } cabinDimensionDetails { __typename ...FlightsSeatMapCabinDimensionDetails } __typename }  fragment FlightsSimpleLocalizationTemplateFragment on FlightsSimpleLocalizationTemplate { initialValue template tokens __typename }  fragment FlightsSeatConfirmedDetailsFragment on FlightsSeatsConfirmedDetails { name travelerIndex ancillaryToken __typename }  fragment FlightsJourneySeatContentFragment on FlightsJourneySeatContent { seatMapGridDetails { __typename ...FlightsSeatMapGridDetailsFragment } cabinToastMessages { continueSeatSelectionMessage { __typename ...EGDSLocalizedTextFragment } selectSeatForNextFlightMessage { __typename ...EGDSLocalizedTextFragment } } seatSelectionMessages { seatSelected { __typename ...FlightsSimpleLocalizationTemplateFragment } seatUnselected { __typename ...FlightsSimpleLocalizationTemplateFragment } seatsSelectedForFlight { __typename ...FlightsSimpleLocalizationTemplateFragment } seatsSelectedForTrip { __typename ...FlightsSimpleLocalizationTemplateFragment } __typename } displayAnalytics { __typename ...clientSideAnalytics } seatsConfirmedDetails { __typename ...FlightsSeatConfirmedDetailsFragment } __typename egcsDisplayAnalytics { __typename ...FlightsClickStreamAnalyticsFragment } }  fragment SeatDetailsErrorFragment on FlightsMessagingCardPlacard { messagingCard { __typename ...UIMessagingCardFragment } onViewedAnalyticsList { linkName referrerId __typename } __typename }  fragment SeatDetailsDialogFragment on FlightsAncillaryDetailsDialog { flightsDialogCompleteSelectionClose { __typename ...FlightsDialogFragment } flightsContinueBookingDialog { __typename ...FlightsDialogFragment } __typename }  fragment EGDSHeadingFragment on EGDSHeading { accessibility text headingType __typename }  fragment EGDSGraphicTextFragment on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } __typename }  fragment EGDSParagraphFragment on EGDSParagraph { text style __typename }  fragment EGDSInlineLinkFragment on EGDSInlineLink { action { __typename ...ActionFragment } size text __typename }  fragment EGDSTextFragment on EGDSText { __typename ...EGDSHeadingFragment ...EGDSGraphicTextFragment ...EGDSSpannableTextFragment ...EGDSPlainTextFragment ...EGDSStylizedTextFragment ...EGDSIconTextFragment ...EGDSParagraphFragment ...EGDSStandardLinkFragment ...EGDSInlineLinkFragment }  fragment FlightsSeatLegendVariantFragment on FlightsSeatLegendVariant { title legendCard { accessibilityMessage hasBorder theme icon { __typename ...iconFragment } text { __typename ...EGDSTextFragment } __typename } __typename }  fragment FlightsSeatAncillaryLegendDetailsFooterFragment on FlightsSeatAncillaryLegendDetailsFooter { close { __typename ...FlightsActionButtonFragment } title legendVariants { __typename ...FlightsSeatLegendVariantFragment } __typename }  fragment EGDSPriceLockupFragment on EGDSPriceLockup { accessibilityPrice leadingCaption lockupFormattedPoints lockupPrice priceSubtextBold priceSubtextFirst priceSubtextStandard strikeThroughPrice __typename }  fragment FlightsSeatAncillaryJourneyFooterFragment on FlightsSeatAncillaryJourneyFooter { buttonAction { __typename ...FlightsActionButtonFragment } analyticsList { __typename ...clientSideAnalytics } selectedSeatsSummary { accessibilityMessage label { __typename ...EGDSTextFragment } message { __typename ...EGDSTextFragment } totalPrice { __typename ...EGDSPriceLockupFragment } __typename } __typename }  fragment FlightsSeatAncillaryFooterFragment on FlightsSeatAncillaryFooter { legendFooters { __typename ...FlightsSeatAncillaryLegendDetailsFooterFragment } journeyFooters { __typename ...FlightsSeatAncillaryJourneyFooterFragment } __typename }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001b\u0010!R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\"\u001a\u0004\b\u001f\u0010#R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b\u0018\u0010%¨\u0006&"}, m122960d2 = {"Lyr/b$b;", "", "", "__typename", "Lyr/b$w;", "travelerInfo", "Lyr/b$j;", "journeySelectionDropDown", "Lyr/b$k;", "legendButton", "", "Lyr/b$i;", "journeySeatMapCabinSections", "<init>", "(Ljava/lang/String;Lyr/b$w;Lyr/b$j;Lyr/b$k;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Lyr/b$w;", "d", "()Lyr/b$w;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lyr/b$j;", "()Lyr/b$j;", "Lyr/b$k;", "()Lyr/b$k;", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$b, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TravelerInfo travelerInfo;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final JourneySelectionDropDown journeySelectionDropDown;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final LegendButton legendButton;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<JourneySeatMapCabinSection> journeySeatMapCabinSections;

        public Content(@NotNull String __typename, TravelerInfo travelerInfo, @NotNull JourneySelectionDropDown journeySelectionDropDown, @NotNull LegendButton legendButton, @NotNull List<JourneySeatMapCabinSection> journeySeatMapCabinSections) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(journeySelectionDropDown, "journeySelectionDropDown");
            Intrinsics.checkNotNullParameter(legendButton, "legendButton");
            Intrinsics.checkNotNullParameter(journeySeatMapCabinSections, "journeySeatMapCabinSections");
            this.__typename = __typename;
            this.travelerInfo = travelerInfo;
            this.journeySelectionDropDown = journeySelectionDropDown;
            this.legendButton = legendButton;
            this.journeySeatMapCabinSections = journeySeatMapCabinSections;
        }

        @NotNull
        /* renamed from: a */
        public final List<JourneySeatMapCabinSection> m269983a() {
            return this.journeySeatMapCabinSections;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final JourneySelectionDropDown getJourneySelectionDropDown() {
            return this.journeySelectionDropDown;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final LegendButton getLegendButton() {
            return this.legendButton;
        }

        /* renamed from: d, reason: from getter */
        public final TravelerInfo getTravelerInfo() {
            return this.travelerInfo;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.travelerInfo, content.travelerInfo) && Intrinsics.m123810e(this.journeySelectionDropDown, content.journeySelectionDropDown) && Intrinsics.m123810e(this.legendButton, content.legendButton) && Intrinsics.m123810e(this.journeySeatMapCabinSections, content.journeySeatMapCabinSections);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TravelerInfo travelerInfo = this.travelerInfo;
            return ((((((iHashCode + (travelerInfo == null ? 0 : travelerInfo.hashCode())) * 31) + this.journeySelectionDropDown.hashCode()) * 31) + this.legendButton.hashCode()) * 31) + this.journeySeatMapCabinSections.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", travelerInfo=" + this.travelerInfo + ", journeySelectionDropDown=" + this.journeySelectionDropDown + ", legendButton=" + this.legendButton + ", journeySeatMapCabinSections=" + this.journeySeatMapCabinSections + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lyr/b$c;", "Lma/y0$a;", "Lyr/b$e;", "flightsAncillary", "<init>", "(Lyr/b$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lyr/b$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lyr/b$e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAncillary flightsAncillary;

        public Data(@NotNull FlightsAncillary flightsAncillary) {
            Intrinsics.checkNotNullParameter(flightsAncillary, "flightsAncillary");
            this.flightsAncillary = flightsAncillary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAncillary getFlightsAncillary() {
            return this.flightsAncillary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.flightsAncillary, ((Data) other).flightsAncillary);
        }

        public int hashCode() {
            return this.flightsAncillary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(flightsAncillary=" + this.flightsAncillary + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyr/b$d;", "", "", "__typename", "Las/i6;", "seatDetailsErrorFragment", "<init>", "(Ljava/lang/String;Las/i6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/i6;", "()Las/i6;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$d, reason: from toString */
    public static final /* data */ class ErrorMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SeatDetailsErrorFragment seatDetailsErrorFragment;

        public ErrorMessage(@NotNull String __typename, @NotNull SeatDetailsErrorFragment seatDetailsErrorFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(seatDetailsErrorFragment, "seatDetailsErrorFragment");
            this.__typename = __typename;
            this.seatDetailsErrorFragment = seatDetailsErrorFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SeatDetailsErrorFragment getSeatDetailsErrorFragment() {
            return this.seatDetailsErrorFragment;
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
            if (!(other instanceof ErrorMessage)) {
                return false;
            }
            ErrorMessage errorMessage = (ErrorMessage) other;
            return Intrinsics.m123810e(this.__typename, errorMessage.__typename) && Intrinsics.m123810e(this.seatDetailsErrorFragment, errorMessage.seatDetailsErrorFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.seatDetailsErrorFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorMessage(__typename=" + this.__typename + ", seatDetailsErrorFragment=" + this.seatDetailsErrorFragment + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lyr/b$e;", "", "Lyr/b$p;", "seatAncillaryDetails", "", "__typename", "<init>", "(Lyr/b$p;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyr/b$p;", "()Lyr/b$p;", "b", "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$e, reason: from toString */
    public static final /* data */ class FlightsAncillary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final SeatAncillaryDetails seatAncillaryDetails;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public FlightsAncillary(SeatAncillaryDetails seatAncillaryDetails, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.seatAncillaryDetails = seatAncillaryDetails;
            this.__typename = __typename;
        }

        /* renamed from: a, reason: from getter */
        public final SeatAncillaryDetails getSeatAncillaryDetails() {
            return this.seatAncillaryDetails;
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
            if (!(other instanceof FlightsAncillary)) {
                return false;
            }
            FlightsAncillary flightsAncillary = (FlightsAncillary) other;
            return Intrinsics.m123810e(this.seatAncillaryDetails, flightsAncillary.seatAncillaryDetails) && Intrinsics.m123810e(this.__typename, flightsAncillary.__typename);
        }

        public int hashCode() {
            SeatAncillaryDetails seatAncillaryDetails = this.seatAncillaryDetails;
            return ((seatAncillaryDetails == null ? 0 : seatAncillaryDetails.hashCode()) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsAncillary(seatAncillaryDetails=" + this.seatAncillaryDetails + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyr/b$f;", "", "", "__typename", "Las/e6;", "seatDetailsDialogFragment", "<init>", "(Ljava/lang/String;Las/e6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/e6;", "()Las/e6;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$f, reason: from toString */
    public static final /* data */ class FlightsAncillaryDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SeatDetailsDialogFragment seatDetailsDialogFragment;

        public FlightsAncillaryDialog(@NotNull String __typename, @NotNull SeatDetailsDialogFragment seatDetailsDialogFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(seatDetailsDialogFragment, "seatDetailsDialogFragment");
            this.__typename = __typename;
            this.seatDetailsDialogFragment = seatDetailsDialogFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SeatDetailsDialogFragment getSeatDetailsDialogFragment() {
            return this.seatDetailsDialogFragment;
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
            if (!(other instanceof FlightsAncillaryDialog)) {
                return false;
            }
            FlightsAncillaryDialog flightsAncillaryDialog = (FlightsAncillaryDialog) other;
            return Intrinsics.m123810e(this.__typename, flightsAncillaryDialog.__typename) && Intrinsics.m123810e(this.seatDetailsDialogFragment, flightsAncillaryDialog.seatDetailsDialogFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.seatDetailsDialogFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "FlightsAncillaryDialog(__typename=" + this.__typename + ", seatDetailsDialogFragment=" + this.seatDetailsDialogFragment + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyr/b$g;", "", "", "__typename", "Las/x1;", "flightsSeatAncillaryFooterFragment", "<init>", "(Ljava/lang/String;Las/x1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/x1;", "()Las/x1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$g, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsSeatAncillaryFooterFragment flightsSeatAncillaryFooterFragment;

        public Footer(@NotNull String __typename, @NotNull FlightsSeatAncillaryFooterFragment flightsSeatAncillaryFooterFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsSeatAncillaryFooterFragment, "flightsSeatAncillaryFooterFragment");
            this.__typename = __typename;
            this.flightsSeatAncillaryFooterFragment = flightsSeatAncillaryFooterFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsSeatAncillaryFooterFragment getFlightsSeatAncillaryFooterFragment() {
            return this.flightsSeatAncillaryFooterFragment;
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
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.flightsSeatAncillaryFooterFragment, footer.flightsSeatAncillaryFooterFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsSeatAncillaryFooterFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", flightsSeatAncillaryFooterFragment=" + this.flightsSeatAncillaryFooterFragment + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyr/b$h;", "", "", "__typename", "Las/j1;", "flightsJourneySeatContentFragment", "<init>", "(Ljava/lang/String;Las/j1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/j1;", "()Las/j1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$h, reason: from toString */
    public static final /* data */ class JourneySeatContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsJourneySeatContentFragment flightsJourneySeatContentFragment;

        public JourneySeatContent(@NotNull String __typename, @NotNull FlightsJourneySeatContentFragment flightsJourneySeatContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsJourneySeatContentFragment, "flightsJourneySeatContentFragment");
            this.__typename = __typename;
            this.flightsJourneySeatContentFragment = flightsJourneySeatContentFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsJourneySeatContentFragment getFlightsJourneySeatContentFragment() {
            return this.flightsJourneySeatContentFragment;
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
            if (!(other instanceof JourneySeatContent)) {
                return false;
            }
            JourneySeatContent journeySeatContent = (JourneySeatContent) other;
            return Intrinsics.m123810e(this.__typename, journeySeatContent.__typename) && Intrinsics.m123810e(this.flightsJourneySeatContentFragment, journeySeatContent.flightsJourneySeatContentFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsJourneySeatContentFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneySeatContent(__typename=" + this.__typename + ", flightsJourneySeatContentFragment=" + this.flightsJourneySeatContentFragment + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lyr/b$i;", "", "", "__typename", "Lyr/b$m;", "onFlightsJourneySeatAncillaryCabinSuccess", "Lyr/b$l;", "onFlightsJourneySeatAncillaryCabinFailure", "<init>", "(Ljava/lang/String;Lyr/b$m;Lyr/b$l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lyr/b$m;", "()Lyr/b$m;", "Lyr/b$l;", "()Lyr/b$l;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$i, reason: from toString */
    public static final /* data */ class JourneySeatMapCabinSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnFlightsJourneySeatAncillaryCabinSuccess onFlightsJourneySeatAncillaryCabinSuccess;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnFlightsJourneySeatAncillaryCabinFailure onFlightsJourneySeatAncillaryCabinFailure;

        public JourneySeatMapCabinSection(@NotNull String __typename, OnFlightsJourneySeatAncillaryCabinSuccess onFlightsJourneySeatAncillaryCabinSuccess, OnFlightsJourneySeatAncillaryCabinFailure onFlightsJourneySeatAncillaryCabinFailure) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onFlightsJourneySeatAncillaryCabinSuccess = onFlightsJourneySeatAncillaryCabinSuccess;
            this.onFlightsJourneySeatAncillaryCabinFailure = onFlightsJourneySeatAncillaryCabinFailure;
        }

        /* renamed from: a, reason: from getter */
        public final OnFlightsJourneySeatAncillaryCabinFailure getOnFlightsJourneySeatAncillaryCabinFailure() {
            return this.onFlightsJourneySeatAncillaryCabinFailure;
        }

        /* renamed from: b, reason: from getter */
        public final OnFlightsJourneySeatAncillaryCabinSuccess getOnFlightsJourneySeatAncillaryCabinSuccess() {
            return this.onFlightsJourneySeatAncillaryCabinSuccess;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JourneySeatMapCabinSection)) {
                return false;
            }
            JourneySeatMapCabinSection journeySeatMapCabinSection = (JourneySeatMapCabinSection) other;
            return Intrinsics.m123810e(this.__typename, journeySeatMapCabinSection.__typename) && Intrinsics.m123810e(this.onFlightsJourneySeatAncillaryCabinSuccess, journeySeatMapCabinSection.onFlightsJourneySeatAncillaryCabinSuccess) && Intrinsics.m123810e(this.onFlightsJourneySeatAncillaryCabinFailure, journeySeatMapCabinSection.onFlightsJourneySeatAncillaryCabinFailure);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnFlightsJourneySeatAncillaryCabinSuccess onFlightsJourneySeatAncillaryCabinSuccess = this.onFlightsJourneySeatAncillaryCabinSuccess;
            int iHashCode2 = (iHashCode + (onFlightsJourneySeatAncillaryCabinSuccess == null ? 0 : onFlightsJourneySeatAncillaryCabinSuccess.hashCode())) * 31;
            OnFlightsJourneySeatAncillaryCabinFailure onFlightsJourneySeatAncillaryCabinFailure = this.onFlightsJourneySeatAncillaryCabinFailure;
            return iHashCode2 + (onFlightsJourneySeatAncillaryCabinFailure != null ? onFlightsJourneySeatAncillaryCabinFailure.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "JourneySeatMapCabinSection(__typename=" + this.__typename + ", onFlightsJourneySeatAncillaryCabinSuccess=" + this.onFlightsJourneySeatAncillaryCabinSuccess + ", onFlightsJourneySeatAncillaryCabinFailure=" + this.onFlightsJourneySeatAncillaryCabinFailure + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyr/b$j;", "", "", "__typename", "Ler/o;", "flightsAncillarySelectFragment", "<init>", "(Ljava/lang/String;Ler/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ler/o;", "()Ler/o;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$j, reason: from toString */
    public static final /* data */ class JourneySelectionDropDown {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAncillarySelectFragment flightsAncillarySelectFragment;

        public JourneySelectionDropDown(@NotNull String __typename, @NotNull FlightsAncillarySelectFragment flightsAncillarySelectFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsAncillarySelectFragment, "flightsAncillarySelectFragment");
            this.__typename = __typename;
            this.flightsAncillarySelectFragment = flightsAncillarySelectFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsAncillarySelectFragment getFlightsAncillarySelectFragment() {
            return this.flightsAncillarySelectFragment;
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
            if (!(other instanceof JourneySelectionDropDown)) {
                return false;
            }
            JourneySelectionDropDown journeySelectionDropDown = (JourneySelectionDropDown) other;
            return Intrinsics.m123810e(this.__typename, journeySelectionDropDown.__typename) && Intrinsics.m123810e(this.flightsAncillarySelectFragment, journeySelectionDropDown.flightsAncillarySelectFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsAncillarySelectFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "JourneySelectionDropDown(__typename=" + this.__typename + ", flightsAncillarySelectFragment=" + this.flightsAncillarySelectFragment + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyr/b$k;", "", "", "__typename", "Las/x5;", "flightsUIFloatingActionButtonFragment", "<init>", "(Ljava/lang/String;Las/x5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/x5;", "()Las/x5;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$k, reason: from toString */
    public static final /* data */ class LegendButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsUIFloatingActionButtonFragment flightsUIFloatingActionButtonFragment;

        public LegendButton(@NotNull String __typename, @NotNull FlightsUIFloatingActionButtonFragment flightsUIFloatingActionButtonFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsUIFloatingActionButtonFragment, "flightsUIFloatingActionButtonFragment");
            this.__typename = __typename;
            this.flightsUIFloatingActionButtonFragment = flightsUIFloatingActionButtonFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsUIFloatingActionButtonFragment getFlightsUIFloatingActionButtonFragment() {
            return this.flightsUIFloatingActionButtonFragment;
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
            if (!(other instanceof LegendButton)) {
                return false;
            }
            LegendButton legendButton = (LegendButton) other;
            return Intrinsics.m123810e(this.__typename, legendButton.__typename) && Intrinsics.m123810e(this.flightsUIFloatingActionButtonFragment, legendButton.flightsUIFloatingActionButtonFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsUIFloatingActionButtonFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "LegendButton(__typename=" + this.__typename + ", flightsUIFloatingActionButtonFragment=" + this.flightsUIFloatingActionButtonFragment + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lyr/b$l;", "", "Lyr/b$d;", "errorMessage", "", "__typename", "<init>", "(Lyr/b$d;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyr/b$d;", "()Lyr/b$d;", "b", "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$l, reason: from toString */
    public static final /* data */ class OnFlightsJourneySeatAncillaryCabinFailure {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorMessage errorMessage;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public OnFlightsJourneySeatAncillaryCabinFailure(@NotNull ErrorMessage errorMessage, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.errorMessage = errorMessage;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ErrorMessage getErrorMessage() {
            return this.errorMessage;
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
            if (!(other instanceof OnFlightsJourneySeatAncillaryCabinFailure)) {
                return false;
            }
            OnFlightsJourneySeatAncillaryCabinFailure onFlightsJourneySeatAncillaryCabinFailure = (OnFlightsJourneySeatAncillaryCabinFailure) other;
            return Intrinsics.m123810e(this.errorMessage, onFlightsJourneySeatAncillaryCabinFailure.errorMessage) && Intrinsics.m123810e(this.__typename, onFlightsJourneySeatAncillaryCabinFailure.__typename);
        }

        public int hashCode() {
            return (this.errorMessage.hashCode() * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsJourneySeatAncillaryCabinFailure(errorMessage=" + this.errorMessage + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lyr/b$m;", "", "Lyr/b$h;", "journeySeatContent", "", "__typename", "<init>", "(Lyr/b$h;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyr/b$h;", "()Lyr/b$h;", "b", "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$m, reason: from toString */
    public static final /* data */ class OnFlightsJourneySeatAncillaryCabinSuccess {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final JourneySeatContent journeySeatContent;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public OnFlightsJourneySeatAncillaryCabinSuccess(@NotNull JourneySeatContent journeySeatContent, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(journeySeatContent, "journeySeatContent");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.journeySeatContent = journeySeatContent;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final JourneySeatContent getJourneySeatContent() {
            return this.journeySeatContent;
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
            if (!(other instanceof OnFlightsJourneySeatAncillaryCabinSuccess)) {
                return false;
            }
            OnFlightsJourneySeatAncillaryCabinSuccess onFlightsJourneySeatAncillaryCabinSuccess = (OnFlightsJourneySeatAncillaryCabinSuccess) other;
            return Intrinsics.m123810e(this.journeySeatContent, onFlightsJourneySeatAncillaryCabinSuccess.journeySeatContent) && Intrinsics.m123810e(this.__typename, onFlightsJourneySeatAncillaryCabinSuccess.__typename);
        }

        public int hashCode() {
            return (this.journeySeatContent.hashCode() * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsJourneySeatAncillaryCabinSuccess(journeySeatContent=" + this.journeySeatContent + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001a\u0010\"R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001d\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u001c\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b#\u0010*R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u001b\u001a\u0004\b+\u0010\u0012¨\u0006,"}, m122960d2 = {"Lyr/b$n;", "", "", "offerIdentifier", "Lmd0/gb1;", "flightsExperience", "Lyr/b$b;", "content", "Lyr/b$f;", "flightsAncillaryDialog", "Lyr/b$s;", "seatSelectionToastMessages", "Lyr/b$g;", "footer", "__typename", "<init>", "(Ljava/lang/String;Lmd0/gb1;Lyr/b$b;Lyr/b$f;Lyr/b$s;Lyr/b$g;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Lmd0/gb1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/gb1;", "Lyr/b$b;", "()Lyr/b$b;", "d", "Lyr/b$f;", "()Lyr/b$f;", "Lyr/b$s;", PhoneLaunchActivity.TAG, "()Lyr/b$s;", "Lyr/b$g;", "()Lyr/b$g;", "g", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$n, reason: from toString */
    public static final /* data */ class OnFlightsSeatAncillaryDetailsLoaded {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String offerIdentifier;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final gb1 flightsExperience;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Content content;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsAncillaryDialog flightsAncillaryDialog;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final SeatSelectionToastMessages seatSelectionToastMessages;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final Footer footer;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public OnFlightsSeatAncillaryDetailsLoaded(String str, @NotNull gb1 flightsExperience, @NotNull Content content, @NotNull FlightsAncillaryDialog flightsAncillaryDialog, SeatSelectionToastMessages seatSelectionToastMessages, @NotNull Footer footer, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(flightsExperience, "flightsExperience");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(flightsAncillaryDialog, "flightsAncillaryDialog");
            Intrinsics.checkNotNullParameter(footer, "footer");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.offerIdentifier = str;
            this.flightsExperience = flightsExperience;
            this.content = content;
            this.flightsAncillaryDialog = flightsAncillaryDialog;
            this.seatSelectionToastMessages = seatSelectionToastMessages;
            this.footer = footer;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Content getContent() {
            return this.content;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final FlightsAncillaryDialog getFlightsAncillaryDialog() {
            return this.flightsAncillaryDialog;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final gb1 getFlightsExperience() {
            return this.flightsExperience;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final Footer getFooter() {
            return this.footer;
        }

        /* renamed from: e, reason: from getter */
        public final String getOfferIdentifier() {
            return this.offerIdentifier;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightsSeatAncillaryDetailsLoaded)) {
                return false;
            }
            OnFlightsSeatAncillaryDetailsLoaded onFlightsSeatAncillaryDetailsLoaded = (OnFlightsSeatAncillaryDetailsLoaded) other;
            return Intrinsics.m123810e(this.offerIdentifier, onFlightsSeatAncillaryDetailsLoaded.offerIdentifier) && this.flightsExperience == onFlightsSeatAncillaryDetailsLoaded.flightsExperience && Intrinsics.m123810e(this.content, onFlightsSeatAncillaryDetailsLoaded.content) && Intrinsics.m123810e(this.flightsAncillaryDialog, onFlightsSeatAncillaryDetailsLoaded.flightsAncillaryDialog) && Intrinsics.m123810e(this.seatSelectionToastMessages, onFlightsSeatAncillaryDetailsLoaded.seatSelectionToastMessages) && Intrinsics.m123810e(this.footer, onFlightsSeatAncillaryDetailsLoaded.footer) && Intrinsics.m123810e(this.__typename, onFlightsSeatAncillaryDetailsLoaded.__typename);
        }

        /* renamed from: f, reason: from getter */
        public final SeatSelectionToastMessages getSeatSelectionToastMessages() {
            return this.seatSelectionToastMessages;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            String str = this.offerIdentifier;
            int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.flightsExperience.hashCode()) * 31) + this.content.hashCode()) * 31) + this.flightsAncillaryDialog.hashCode()) * 31;
            SeatSelectionToastMessages seatSelectionToastMessages = this.seatSelectionToastMessages;
            return ((((iHashCode + (seatSelectionToastMessages != null ? seatSelectionToastMessages.hashCode() : 0)) * 31) + this.footer.hashCode()) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsSeatAncillaryDetailsLoaded(offerIdentifier=" + this.offerIdentifier + ", flightsExperience=" + this.flightsExperience + ", content=" + this.content + ", flightsAncillaryDialog=" + this.flightsAncillaryDialog + ", seatSelectionToastMessages=" + this.seatSelectionToastMessages + ", footer=" + this.footer + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&¨\u0006'"}, m122960d2 = {"Lyr/b$o;", "", "Lyr/b$q;", "seatSelectionErrorMessage", "Lyr/b$r;", "seatSelectionForTripMessage", "Lyr/b$t;", "seatUnselectionErrorMessage", "Lyr/b$u;", "seatUnselectionSuccessMessage", "Lyr/b$v;", "selectSeatForNextTravelerMessage", "<init>", "(Lyr/b$q;Lyr/b$r;Lyr/b$t;Lyr/b$u;Lyr/b$v;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lyr/b$q;", "()Lyr/b$q;", "b", "Lyr/b$r;", "()Lyr/b$r;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lyr/b$t;", "()Lyr/b$t;", "d", "Lyr/b$u;", "()Lyr/b$u;", "e", "Lyr/b$v;", "()Lyr/b$v;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$o, reason: from toString */
    public static final /* data */ class OnFlightsSeatSelectionToastMessages {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final SeatSelectionErrorMessage seatSelectionErrorMessage;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final SeatSelectionForTripMessage seatSelectionForTripMessage;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final SeatUnselectionErrorMessage seatUnselectionErrorMessage;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final SeatUnselectionSuccessMessage seatUnselectionSuccessMessage;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final SelectSeatForNextTravelerMessage selectSeatForNextTravelerMessage;

        public OnFlightsSeatSelectionToastMessages(@NotNull SeatSelectionErrorMessage seatSelectionErrorMessage, @NotNull SeatSelectionForTripMessage seatSelectionForTripMessage, @NotNull SeatUnselectionErrorMessage seatUnselectionErrorMessage, SeatUnselectionSuccessMessage seatUnselectionSuccessMessage, @NotNull SelectSeatForNextTravelerMessage selectSeatForNextTravelerMessage) {
            Intrinsics.checkNotNullParameter(seatSelectionErrorMessage, "seatSelectionErrorMessage");
            Intrinsics.checkNotNullParameter(seatSelectionForTripMessage, "seatSelectionForTripMessage");
            Intrinsics.checkNotNullParameter(seatUnselectionErrorMessage, "seatUnselectionErrorMessage");
            Intrinsics.checkNotNullParameter(selectSeatForNextTravelerMessage, "selectSeatForNextTravelerMessage");
            this.seatSelectionErrorMessage = seatSelectionErrorMessage;
            this.seatSelectionForTripMessage = seatSelectionForTripMessage;
            this.seatUnselectionErrorMessage = seatUnselectionErrorMessage;
            this.seatUnselectionSuccessMessage = seatUnselectionSuccessMessage;
            this.selectSeatForNextTravelerMessage = selectSeatForNextTravelerMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SeatSelectionErrorMessage getSeatSelectionErrorMessage() {
            return this.seatSelectionErrorMessage;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final SeatSelectionForTripMessage getSeatSelectionForTripMessage() {
            return this.seatSelectionForTripMessage;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final SeatUnselectionErrorMessage getSeatUnselectionErrorMessage() {
            return this.seatUnselectionErrorMessage;
        }

        /* renamed from: d, reason: from getter */
        public final SeatUnselectionSuccessMessage getSeatUnselectionSuccessMessage() {
            return this.seatUnselectionSuccessMessage;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final SelectSeatForNextTravelerMessage getSelectSeatForNextTravelerMessage() {
            return this.selectSeatForNextTravelerMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnFlightsSeatSelectionToastMessages)) {
                return false;
            }
            OnFlightsSeatSelectionToastMessages onFlightsSeatSelectionToastMessages = (OnFlightsSeatSelectionToastMessages) other;
            return Intrinsics.m123810e(this.seatSelectionErrorMessage, onFlightsSeatSelectionToastMessages.seatSelectionErrorMessage) && Intrinsics.m123810e(this.seatSelectionForTripMessage, onFlightsSeatSelectionToastMessages.seatSelectionForTripMessage) && Intrinsics.m123810e(this.seatUnselectionErrorMessage, onFlightsSeatSelectionToastMessages.seatUnselectionErrorMessage) && Intrinsics.m123810e(this.seatUnselectionSuccessMessage, onFlightsSeatSelectionToastMessages.seatUnselectionSuccessMessage) && Intrinsics.m123810e(this.selectSeatForNextTravelerMessage, onFlightsSeatSelectionToastMessages.selectSeatForNextTravelerMessage);
        }

        public int hashCode() {
            int iHashCode = ((((this.seatSelectionErrorMessage.hashCode() * 31) + this.seatSelectionForTripMessage.hashCode()) * 31) + this.seatUnselectionErrorMessage.hashCode()) * 31;
            SeatUnselectionSuccessMessage seatUnselectionSuccessMessage = this.seatUnselectionSuccessMessage;
            return ((iHashCode + (seatUnselectionSuccessMessage == null ? 0 : seatUnselectionSuccessMessage.hashCode())) * 31) + this.selectSeatForNextTravelerMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnFlightsSeatSelectionToastMessages(seatSelectionErrorMessage=" + this.seatSelectionErrorMessage + ", seatSelectionForTripMessage=" + this.seatSelectionForTripMessage + ", seatUnselectionErrorMessage=" + this.seatUnselectionErrorMessage + ", seatUnselectionSuccessMessage=" + this.seatUnselectionSuccessMessage + ", selectSeatForNextTravelerMessage=" + this.selectSeatForNextTravelerMessage + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyr/b$p;", "", "", "__typename", "Lyr/b$n;", "onFlightsSeatAncillaryDetailsLoaded", "<init>", "(Ljava/lang/String;Lyr/b$n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lyr/b$n;", "()Lyr/b$n;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$p, reason: from toString */
    public static final /* data */ class SeatAncillaryDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnFlightsSeatAncillaryDetailsLoaded onFlightsSeatAncillaryDetailsLoaded;

        public SeatAncillaryDetails(@NotNull String __typename, OnFlightsSeatAncillaryDetailsLoaded onFlightsSeatAncillaryDetailsLoaded) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onFlightsSeatAncillaryDetailsLoaded = onFlightsSeatAncillaryDetailsLoaded;
        }

        /* renamed from: a, reason: from getter */
        public final OnFlightsSeatAncillaryDetailsLoaded getOnFlightsSeatAncillaryDetailsLoaded() {
            return this.onFlightsSeatAncillaryDetailsLoaded;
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
            if (!(other instanceof SeatAncillaryDetails)) {
                return false;
            }
            SeatAncillaryDetails seatAncillaryDetails = (SeatAncillaryDetails) other;
            return Intrinsics.m123810e(this.__typename, seatAncillaryDetails.__typename) && Intrinsics.m123810e(this.onFlightsSeatAncillaryDetailsLoaded, seatAncillaryDetails.onFlightsSeatAncillaryDetailsLoaded);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnFlightsSeatAncillaryDetailsLoaded onFlightsSeatAncillaryDetailsLoaded = this.onFlightsSeatAncillaryDetailsLoaded;
            return iHashCode + (onFlightsSeatAncillaryDetailsLoaded == null ? 0 : onFlightsSeatAncillaryDetailsLoaded.hashCode());
        }

        @NotNull
        public String toString() {
            return "SeatAncillaryDetails(__typename=" + this.__typename + ", onFlightsSeatAncillaryDetailsLoaded=" + this.onFlightsSeatAncillaryDetailsLoaded + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyr/b$q;", "", "", "__typename", "Las/f;", "eGDSLocalizedTextFragment", "<init>", "(Ljava/lang/String;Las/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/f;", "()Las/f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$q, reason: from toString */
    public static final /* data */ class SeatSelectionErrorMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSLocalizedTextFragment eGDSLocalizedTextFragment;

        public SeatSelectionErrorMessage(@NotNull String __typename, @NotNull EGDSLocalizedTextFragment eGDSLocalizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSLocalizedTextFragment, "eGDSLocalizedTextFragment");
            this.__typename = __typename;
            this.eGDSLocalizedTextFragment = eGDSLocalizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSLocalizedTextFragment getEGDSLocalizedTextFragment() {
            return this.eGDSLocalizedTextFragment;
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
            if (!(other instanceof SeatSelectionErrorMessage)) {
                return false;
            }
            SeatSelectionErrorMessage seatSelectionErrorMessage = (SeatSelectionErrorMessage) other;
            return Intrinsics.m123810e(this.__typename, seatSelectionErrorMessage.__typename) && Intrinsics.m123810e(this.eGDSLocalizedTextFragment, seatSelectionErrorMessage.eGDSLocalizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSLocalizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatSelectionErrorMessage(__typename=" + this.__typename + ", eGDSLocalizedTextFragment=" + this.eGDSLocalizedTextFragment + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyr/b$r;", "", "", "__typename", "Las/f;", "eGDSLocalizedTextFragment", "<init>", "(Ljava/lang/String;Las/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/f;", "()Las/f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$r, reason: from toString */
    public static final /* data */ class SeatSelectionForTripMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSLocalizedTextFragment eGDSLocalizedTextFragment;

        public SeatSelectionForTripMessage(@NotNull String __typename, @NotNull EGDSLocalizedTextFragment eGDSLocalizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSLocalizedTextFragment, "eGDSLocalizedTextFragment");
            this.__typename = __typename;
            this.eGDSLocalizedTextFragment = eGDSLocalizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSLocalizedTextFragment getEGDSLocalizedTextFragment() {
            return this.eGDSLocalizedTextFragment;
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
            if (!(other instanceof SeatSelectionForTripMessage)) {
                return false;
            }
            SeatSelectionForTripMessage seatSelectionForTripMessage = (SeatSelectionForTripMessage) other;
            return Intrinsics.m123810e(this.__typename, seatSelectionForTripMessage.__typename) && Intrinsics.m123810e(this.eGDSLocalizedTextFragment, seatSelectionForTripMessage.eGDSLocalizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSLocalizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatSelectionForTripMessage(__typename=" + this.__typename + ", eGDSLocalizedTextFragment=" + this.eGDSLocalizedTextFragment + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyr/b$s;", "", "", "__typename", "Lyr/b$o;", "onFlightsSeatSelectionToastMessages", "<init>", "(Ljava/lang/String;Lyr/b$o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lyr/b$o;", "()Lyr/b$o;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$s, reason: from toString */
    public static final /* data */ class SeatSelectionToastMessages {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnFlightsSeatSelectionToastMessages onFlightsSeatSelectionToastMessages;

        public SeatSelectionToastMessages(@NotNull String __typename, @NotNull OnFlightsSeatSelectionToastMessages onFlightsSeatSelectionToastMessages) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onFlightsSeatSelectionToastMessages, "onFlightsSeatSelectionToastMessages");
            this.__typename = __typename;
            this.onFlightsSeatSelectionToastMessages = onFlightsSeatSelectionToastMessages;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnFlightsSeatSelectionToastMessages getOnFlightsSeatSelectionToastMessages() {
            return this.onFlightsSeatSelectionToastMessages;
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
            if (!(other instanceof SeatSelectionToastMessages)) {
                return false;
            }
            SeatSelectionToastMessages seatSelectionToastMessages = (SeatSelectionToastMessages) other;
            return Intrinsics.m123810e(this.__typename, seatSelectionToastMessages.__typename) && Intrinsics.m123810e(this.onFlightsSeatSelectionToastMessages, seatSelectionToastMessages.onFlightsSeatSelectionToastMessages);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onFlightsSeatSelectionToastMessages.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatSelectionToastMessages(__typename=" + this.__typename + ", onFlightsSeatSelectionToastMessages=" + this.onFlightsSeatSelectionToastMessages + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyr/b$t;", "", "", "__typename", "Las/f;", "eGDSLocalizedTextFragment", "<init>", "(Ljava/lang/String;Las/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/f;", "()Las/f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$t, reason: from toString */
    public static final /* data */ class SeatUnselectionErrorMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSLocalizedTextFragment eGDSLocalizedTextFragment;

        public SeatUnselectionErrorMessage(@NotNull String __typename, @NotNull EGDSLocalizedTextFragment eGDSLocalizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSLocalizedTextFragment, "eGDSLocalizedTextFragment");
            this.__typename = __typename;
            this.eGDSLocalizedTextFragment = eGDSLocalizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSLocalizedTextFragment getEGDSLocalizedTextFragment() {
            return this.eGDSLocalizedTextFragment;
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
            if (!(other instanceof SeatUnselectionErrorMessage)) {
                return false;
            }
            SeatUnselectionErrorMessage seatUnselectionErrorMessage = (SeatUnselectionErrorMessage) other;
            return Intrinsics.m123810e(this.__typename, seatUnselectionErrorMessage.__typename) && Intrinsics.m123810e(this.eGDSLocalizedTextFragment, seatUnselectionErrorMessage.eGDSLocalizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSLocalizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatUnselectionErrorMessage(__typename=" + this.__typename + ", eGDSLocalizedTextFragment=" + this.eGDSLocalizedTextFragment + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyr/b$u;", "", "", "__typename", "Las/f;", "eGDSLocalizedTextFragment", "<init>", "(Ljava/lang/String;Las/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/f;", "()Las/f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$u, reason: from toString */
    public static final /* data */ class SeatUnselectionSuccessMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSLocalizedTextFragment eGDSLocalizedTextFragment;

        public SeatUnselectionSuccessMessage(@NotNull String __typename, @NotNull EGDSLocalizedTextFragment eGDSLocalizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSLocalizedTextFragment, "eGDSLocalizedTextFragment");
            this.__typename = __typename;
            this.eGDSLocalizedTextFragment = eGDSLocalizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSLocalizedTextFragment getEGDSLocalizedTextFragment() {
            return this.eGDSLocalizedTextFragment;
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
            if (!(other instanceof SeatUnselectionSuccessMessage)) {
                return false;
            }
            SeatUnselectionSuccessMessage seatUnselectionSuccessMessage = (SeatUnselectionSuccessMessage) other;
            return Intrinsics.m123810e(this.__typename, seatUnselectionSuccessMessage.__typename) && Intrinsics.m123810e(this.eGDSLocalizedTextFragment, seatUnselectionSuccessMessage.eGDSLocalizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSLocalizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeatUnselectionSuccessMessage(__typename=" + this.__typename + ", eGDSLocalizedTextFragment=" + this.eGDSLocalizedTextFragment + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyr/b$v;", "", "", "__typename", "Las/f;", "eGDSLocalizedTextFragment", "<init>", "(Ljava/lang/String;Las/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/f;", "()Las/f;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$v, reason: from toString */
    public static final /* data */ class SelectSeatForNextTravelerMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSLocalizedTextFragment eGDSLocalizedTextFragment;

        public SelectSeatForNextTravelerMessage(@NotNull String __typename, @NotNull EGDSLocalizedTextFragment eGDSLocalizedTextFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSLocalizedTextFragment, "eGDSLocalizedTextFragment");
            this.__typename = __typename;
            this.eGDSLocalizedTextFragment = eGDSLocalizedTextFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSLocalizedTextFragment getEGDSLocalizedTextFragment() {
            return this.eGDSLocalizedTextFragment;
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
            if (!(other instanceof SelectSeatForNextTravelerMessage)) {
                return false;
            }
            SelectSeatForNextTravelerMessage selectSeatForNextTravelerMessage = (SelectSeatForNextTravelerMessage) other;
            return Intrinsics.m123810e(this.__typename, selectSeatForNextTravelerMessage.__typename) && Intrinsics.m123810e(this.eGDSLocalizedTextFragment, selectSeatForNextTravelerMessage.eGDSLocalizedTextFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSLocalizedTextFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectSeatForNextTravelerMessage(__typename=" + this.__typename + ", eGDSLocalizedTextFragment=" + this.eGDSLocalizedTextFragment + ")";
        }
    }

    /* compiled from: AndroidSeatMapDetailsLoadedQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lyr/b$w;", "", "", "__typename", "Las/a;", "eGDSBasicTabsFragment", "<init>", "(Ljava/lang/String;Las/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/a;", "()Las/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yr.b$w, reason: from toString */
    public static final /* data */ class TravelerInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSBasicTabsFragment eGDSBasicTabsFragment;

        public TravelerInfo(@NotNull String __typename, @NotNull EGDSBasicTabsFragment eGDSBasicTabsFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSBasicTabsFragment, "eGDSBasicTabsFragment");
            this.__typename = __typename;
            this.eGDSBasicTabsFragment = eGDSBasicTabsFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSBasicTabsFragment getEGDSBasicTabsFragment() {
            return this.eGDSBasicTabsFragment;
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
            if (!(other instanceof TravelerInfo)) {
                return false;
            }
            TravelerInfo travelerInfo = (TravelerInfo) other;
            return Intrinsics.m123810e(this.__typename, travelerInfo.__typename) && Intrinsics.m123810e(this.eGDSBasicTabsFragment, travelerInfo.eGDSBasicTabsFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSBasicTabsFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "TravelerInfo(__typename=" + this.__typename + ", eGDSBasicTabsFragment=" + this.eGDSBasicTabsFragment + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidSeatMapDetailsLoadedQuery(@NotNull ContextInput context, @NotNull FlightsAncillaryCriteriaInput ancillaryCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<? extends i91> queryState) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ancillaryCriteria, "ancillaryCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(queryState, "queryState");
        this.context = context;
        this.ancillaryCriteria = ancillaryCriteria;
        this.shoppingContext = shoppingContext;
        this.queryState = queryState;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FlightsAncillaryCriteriaInput getAncillaryCriteria() {
        return this.ancillaryCriteria;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C88424f.f366037a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<i91> m269980c() {
        return this.queryState;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<ShoppingContextInput> m269981d() {
        return this.shoppingContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m269982a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidSeatMapDetailsLoadedQuery)) {
            return false;
        }
        AndroidSeatMapDetailsLoadedQuery androidSeatMapDetailsLoadedQuery = (AndroidSeatMapDetailsLoadedQuery) other;
        return Intrinsics.m123810e(this.context, androidSeatMapDetailsLoadedQuery.context) && Intrinsics.m123810e(this.ancillaryCriteria, androidSeatMapDetailsLoadedQuery.ancillaryCriteria) && Intrinsics.m123810e(this.shoppingContext, androidSeatMapDetailsLoadedQuery.shoppingContext) && Intrinsics.m123810e(this.queryState, androidSeatMapDetailsLoadedQuery.queryState);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.ancillaryCriteria.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.queryState.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "07237879cfed94129040203e12d8c128ebc3c827e885109826036dc307ad1ae9";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidSeatMapDetailsLoaded";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C20585b.f70921a.m60362a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C88415a0.f366016a.m278168a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidSeatMapDetailsLoadedQuery(context=" + this.context + ", ancillaryCriteria=" + this.ancillaryCriteria + ", shoppingContext=" + this.shoppingContext + ", queryState=" + this.queryState + ")";
    }

    public /* synthetic */ AndroidSeatMapDetailsLoadedQuery(ContextInput contextInput, FlightsAncillaryCriteriaInput b01Var, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, b01Var, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
