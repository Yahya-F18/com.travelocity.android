package p703wg;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p014ah.C0851v;
import p739xg.C82704e2;
import p739xg.C82719h2;
import p775yg.TripsRecentSearchesCarouselResponseSuccess;
import qa.InterfaceC62145g;

/* compiled from: RecentCarouselSearchesQuery.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0086\b\u0018\u0000 &2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004&'(#B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001b\u0010\tJ\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00102\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%¨\u0006)"}, m122960d2 = {"Lwg/v;", "Lma/y0;", "Lwg/v$b;", "Lmd0/u40;", "context", "<init>", "(Lmd0/u40;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wg.v, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class RecentCarouselSearchesQuery implements InterfaceC46510y0<Data> {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: RecentCarouselSearchesQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwg/v$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wg.v$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m250522a() {
            return "query recentCarouselSearches($context: ContextInput!) { trips(context: $context) { recentSearches { __typename ...tripsRecentSearchesCarouselResponseSuccess } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment tripsCarouselSubHeader on TripsCarouselSubHeader { __typename ...egdsGraphicText ...egdsPlainText }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsActionFields on TripsAction { analytics { __typename ...uisPrimeClientSideAnalytics } enabledForOfflineView }  fragment clickstreamAnalytics on ClickstreamAnalytics { event { clickstreamTraceId eventCategory eventName eventType eventVersion } payload { __typename ... on TripRecommendationModule { title responseId recommendations { id position priceDisplayed currencyCode name } } ... on CheckinCheckoutInstructions { pageName } } }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment tripsLinkAction on TripsLinkAction { __typename ...tripsActionFields clickstreamAnalytics { __typename ...clickstreamAnalytics } resource { __typename ...uri } target }  fragment coordinates on Coordinates { latitude longitude }  fragment tripsMapData on TripsMapData { center { __typename ...coordinates } zoom }  fragment tripsMapAction on TripsMapAction { data { __typename ...tripsMapData } }  fragment tripsMapDirectionsAction on TripsMapDirectionsAction { data { __typename ...tripsMapData } }  fragment clientSideIncludeUISPrimeAnalytics on ClientSideAnalytics { eventType linkName referrerId urls uisPrimeMessages { messageContent schemaName } }  fragment clientSideImpressionAnalytics on ClientSideImpressionAnalytics { name value uisPrimeAnalytics { __typename ...clientSideIncludeUISPrimeAnalytics eventType } clickstreamAnalytics { __typename ...clickstreamAnalytics } }  fragment tripsInfoToast on TripsInfoToast { primary impressionTracking { __typename ...clientSideImpressionAnalytics } }  fragment copyToClipboardAction on CopyToClipboardAction { value toast { __typename ...tripsInfoToast } }  fragment tripsNavigateToManageBookingAction on TripsNavigateToManageBookingAction { item { tripItemId tripViewId filter } }  fragment tripsEmbeddedContentItem on TripsEmbeddedContentItem { icon { __typename ...icon } primary action { __typename ...tripsLinkAction } }  fragment tripsEmbeddedContentLineItem on TripsEmbeddedContentLineItem { items { __typename ...tripsEmbeddedContentItem } }  fragment tripsEmbeddedContentList on TripsEmbeddedContentList { items { __typename ...tripsEmbeddedContentLineItem } primary secondaries theme }  fragment tripsEmbeddedContentCard on TripsEmbeddedContentCard { impressionTracking { __typename ...clientSideImpressionAnalytics } items { __typename ...tripsEmbeddedContentList } primary }  fragment tripsCloseDialogAction on TripsCloseDialogAction { __typename ...tripsActionFields }  fragment tripsCloseDialogButton on TripsCloseDialogButton { primary action { __typename ...tripsCloseDialogAction } icon { __typename ...icon } }  fragment tripsFullScreenDialog on TripsFullScreenDialog { heading content { __typename ...tripsEmbeddedContentCard } closeButton { __typename ...tripsCloseDialogButton } }  fragment tripsOpenFullScreenDialogAction on TripsOpenFullScreenDialogAction { dialog { __typename ...tripsFullScreenDialog } }  fragment tripsVirtualAgentInitAction on TripsVirtualAgentInitAction { title clientOverrides { intentArguments { id value } } pageName }  fragment flightsJourneyCriteria on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferences on FlightsSearchPreferences { advancedFilters airline cabinClass }  fragment primaryFlightCriteria on PrimaryFlightCriteria { journeyCriterias { __typename ...flightsJourneyCriteria } searchPreferences { __typename ...flightsSearchPreferences } travelers { age type } tripType }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment date on Date { day month year }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment flightSearchCriteria on FlightSearchCriteria { primary { __typename ...primaryFlightCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment tripsSaveCarOfferAttributes on TripsSaveCarOfferAttributes { categoryCode fuelAcCode offerToken searchCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } transmissionDriveCode typeCode vendorCode }  fragment tripsSavePackageAttributes on TripsSavePackageAttributes { packageOfferId sessionId }  fragment tripsSaveItemToTripAction on TripsSaveItemToTripAction { itemId tripId accessibility { label } saveItemInput { attributes { __typename ... on TripsSaveActivityAttributes { dateRange { end { day month year } start { day month year } } regionId } ... on TripsSaveStayAttributes { checkInDate { day month year } checkoutDate { day month year } regionId roomConfiguration { childAges numberOfAdults } } ... on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } } ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } itemId pageLocation subscriptionAttributes { anchorPrice subscriptionInputs { key value } } tripItem { tripItemId tripViewId } } }  fragment tripsSignal on TripsSignal { type reference }  fragment tripsSignalFieldIdValue on TripsSignalFieldIdValue { id }  fragment tripsSignalFieldIdExistingValues on TripsSignalFieldIdExistingValues { ids prefixes }  fragment tripsSignalValue on TripsSignalValue { value }  fragment tripsSignalPair on TripsSignalPair { key value { __typename ...tripsSignalFieldIdValue ...tripsSignalFieldIdExistingValues ...tripsSignalValue } }  fragment tripsEmitSignal on TripsEmitSignal { signal { __typename ...tripsSignal } values { __typename ...tripsSignalPair } }  fragment tripsUnsaveItemFromTripAction on TripsUnsaveItemFromTripAction { lineOfBusiness tripItem { tripItemId tripViewId filter } accessibility { label } emitSignals { __typename ...tripsEmitSignal } tripEntity }  fragment tripsOpenEmailDrawerAction on TripsOpenEmailDrawerAction { item { tripItemId tripViewId filter } }  fragment tripsOpenEditTripDrawerAction on TripsOpenEditTripDrawerAction { overview { tripViewId filter } }  fragment tripsOpenInviteDrawerAction on TripsOpenInviteDrawerAction { overview { tripViewId filter } }  fragment tripsUpdateTripAction on TripsUpdateTripAction { overview { tripViewId filter } inputIds emitSignals { __typename ...tripsEmitSignal } }  fragment tripsInviteAction on TripsInviteAction { overview { tripViewId filter } inputIds }  fragment tripCreationMetadata on TripCreationMetadata { entryPoint saveItemInput { attributes { __typename ... on TripsSaveActivityAttributes { dateRange { end { day month year } start { day month year } } regionId } ... on TripsSaveStayAttributes { checkInDate { day month year } checkoutDate { day month year } regionId roomConfiguration { childAges numberOfAdults } } ... on TripsSaveFlightSearchAttributes { searchCriteria { __typename ... on FlightSearchCriteria { primary { __typename ... on PrimaryFlightCriteria { journeyCriterias { __typename ... on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType } } searchPreferences { advancedFilters airline cabinClass } travelers { age type } tripType } } } } } ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } itemId pageLocation subscriptionAttributes { anchorPrice subscriptionInputs { key value } } } moveItem { tripItemId tripViewId filter tripEntity } }  fragment tripsOpenCreateNewTripDrawerForItemAction on TripsOpenCreateNewTripDrawerForItemAction { createTripMetadata { __typename ...tripCreationMetadata } }  fragment tripsSaveNewTripAction on TripsSaveNewTripAction { inputIds metadata { __typename ...tripCreationMetadata } }  fragment tripsCreateTripFromItemAction on TripsCreateTripFromItemAction { inputIds saveItemInput { attributes { __typename ... on TripsSaveActivityAttributes { dateRange { end { day month year } start { day month year } } regionId } ... on TripsSaveStayAttributes { checkInDate { day month year } checkoutDate { day month year } regionId roomConfiguration { childAges numberOfAdults } } ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } itemId pageLocation subscriptionAttributes { anchorPrice subscriptionInputs { key value } } } }  fragment tripsNavigateToViewAction on TripsNavigateToViewAction { essentialInfoItem { itemId } inviteId tripItemId tripViewId viewFilter { filter } viewType viewUrl updateHistory displayMode clickstreamAnalytics { __typename ...clickstreamAnalytics } }  fragment tripsOpenMoveTripItemDrawerAction on TripsOpenMoveTripItemDrawerAction { item { tripItemId tripViewId filter tripEntity } }  fragment tripsMoveTripItemData on TripsMoveTripItemData { item { tripItemId tripViewId filter tripEntity } toTripId toTripName }  fragment tripsMoveItemToTripAction on TripsMoveItemToTripAction { data { __typename ...tripsMoveTripItemData } }  fragment tripsOpenSaveToTripDrawerAction on TripsOpenSaveToTripDrawerAction { input { attributes { __typename ... on TripsSaveActivityAttributes { dateRange { end { day month year } start { day month year } } regionId } ... on TripsSaveStayAttributes { checkInDate { day month year } checkoutDate { day month year } regionId roomConfiguration { childAges numberOfAdults } } ... on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } } ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } itemId pageLocation subscriptionAttributes { anchorPrice subscriptionInputs { key value } } } }  fragment tripsSendItineraryEmail on TripsSendItineraryEmail { item { tripItemId tripViewId filter } }  fragment tripsUpdateTrip on TripsUpdateTrip { emitSignals { __typename ...tripsEmitSignal } overview { filter tripViewId } }  fragment tripsCreateEmptyTrip on TripsCreateEmptyTrip { metadata { __typename ...tripCreationMetadata } }  fragment tripsInvite on TripsInvite { overview { filter tripViewId } }  fragment tripsCreateTripFromItem on TripsCreateTripFromItem { input { attributes { __typename ... on TripsSaveActivityAttributes { dateRange { end { day month year } start { day month year } } regionId } ... on TripsSaveStayAttributes { checkInDate { day month year } checkoutDate { day month year } regionId roomConfiguration { childAges numberOfAdults } } ... on TripsSaveFlightSearchAttributes { searchCriteria { __typename ... on FlightSearchCriteria { primary { __typename ... on PrimaryFlightCriteria { journeyCriterias { __typename ... on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType } } searchPreferences { advancedFilters airline cabinClass } travelers { age type } tripType } } } } } ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } itemId pageLocation subscriptionAttributes { anchorPrice subscriptionInputs { key value } } } }  fragment tripsCreateTripFromMovedItem on TripsCreateTripFromMovedItem { item { tripItemId tripViewId filter tripEntity } }  fragment tripsFormAction on TripsFormAction { type validatedInputIds formData { __typename ...tripsSendItineraryEmail ...tripsUpdateTrip ...tripsCreateEmptyTrip ...tripsInvite ...tripsCreateTripFromItem ...tripsCreateTripFromMovedItem } analytics { __typename ...clientSideAnalytics } validatedInputAnalytics { __typename egdsElementId analytics { __typename ...clientSideAnalytics } ... on TripsValidatedInputChangeAnalytics { referenceValue } } }  fragment tripsAcceptInviteAndNavigateToOverviewAction on TripsAcceptInviteAndNavigateToOverviewAction { overview { tripViewId inviteId filter } }  fragment tripsChangeItemDatesAction on TripsChangeItemDatesAction { item { tripItemId tripViewId filter } tripEntity }  fragment tripsOpenChangeDatesDatePickerAction on TripsOpenChangeDatesDatePickerAction { attributes { __typename ... on TripsDatePickerAttributes { changeDatesAction { __typename ...tripsChangeItemDatesAction } itemDates { end { day month year } start { day month year } } buttonText daysBookableInAdvance midnightBookingOffset maxDateRange minDateRange } } }  fragment tripsOpenRequestSystemNotificationDialogAction on TripsOpenRequestSystemNotificationsDialogAction { analytics { __typename ...clientSideAnalytics } }  fragment egdsPlainTextFragment on EGDSPlainText { text }  fragment tripsButtonFields on TripsButton { accessibility { label } disabled icon { __typename ...icon } primary width }  fragment tripsStaticContentDrawer on TripsStaticContentDrawer { heading content { __typename ...egdsPlainTextFragment ...image } buttons { __typename ...tripsButtonFields action { analytics { linkName referrerId eventType } enabledForOfflineView } } toolbar { actions { primary { __typename ...tripsButtonFields action { analytics { linkName referrerId eventType } enabledForOfflineView } } secondaries { __typename ...tripsButtonFields action { analytics { linkName referrerId eventType } } } } accessibility { hint label } primary secondaries } }  fragment tripsOpenDrawerAction on TripsOpenDrawerAction { analytics { __typename ...clientSideAnalytics } drawer { __typename ...tripsStaticContentDrawer } }  fragment tripsAddToCalendarEventAttributes on TripsAddToCalendarEventAttributes { address description endDateTime eventTimeZone productId startDateTime title }  fragment tripsAddToCalendarAction on TripsAddToCalendarAction { entries { __typename ...tripsAddToCalendarEventAttributes } tripId }  fragment tripsOpenInviteTripItemDrawerAction on TripsOpenInviteTripItemDrawerAction { item { tripViewId tripItemId } }  fragment tripsShareTripAction on TripsShareTripAction { __typename analytics { __typename ...clientSideAnalytics } enabledForOfflineView tripId pageId }  fragment tripsAction on TripsAction { __typename ...tripsActionFields ...tripsLinkAction ...tripsMapAction ...tripsMapDirectionsAction ...copyToClipboardAction ...tripsNavigateToManageBookingAction ...tripsOpenFullScreenDialogAction ...tripsVirtualAgentInitAction ...tripsSaveItemToTripAction ...tripsUnsaveItemFromTripAction ...tripsOpenEmailDrawerAction ...tripsOpenEditTripDrawerAction ...tripsOpenInviteDrawerAction ...tripsUpdateTripAction ...tripsInviteAction ...tripsOpenCreateNewTripDrawerForItemAction ...tripsSaveNewTripAction ...tripsCreateTripFromItemAction ...tripsNavigateToViewAction ...tripsOpenMoveTripItemDrawerAction ...tripsMoveItemToTripAction ...tripsOpenSaveToTripDrawerAction ...tripsFormAction ...tripsAcceptInviteAndNavigateToOverviewAction ...tripsOpenChangeDatesDatePickerAction ...tripsChangeItemDatesAction ...tripsOpenRequestSystemNotificationDialogAction ...tripsOpenDrawerAction ...tripsAddToCalendarAction ...tripsOpenInviteTripItemDrawerAction ...tripsShareTripAction }  fragment tripsCancelCarAction on TripsCancelCarAction { item { tripItemId tripViewId filter } orderLineNumbers }  fragment tripsCancelInsuranceAction on TripsCancelInsuranceAction { item { tripItemId tripViewId filter } orderLineNumber }  fragment tripsCancelActivityAction on TripsCancelActivityAction { item { tripItemId tripViewId filter } nullableOrderLineNumbers: orderLineNumbers orderNumber }  fragment tripsCancelAssuranceAction on TripsCancelAssuranceAction { item { tripItemId tripViewId filter } orderLineNumber }  fragment tripsDeleteTripAction on TripsDeleteTripAction { overview { tripViewId } }  fragment tripsCancellationAction on TripsCancellationAction { cancellationAttributes { nullableOrderLineNumbers: orderLineNumbers orderNumber penaltyAmount refundAmount } itemToCancel: item { tripItemId tripViewId filter } cancellationType }  fragment tripsDialogButtonAction on TripsAction { __typename ...tripsActionFields ...tripsCancelCarAction ...tripsCancelInsuranceAction ...tripsCancelActivityAction ...tripsCancelAssuranceAction ...tripsDeleteTripAction ...tripsOpenMoveTripItemDrawerAction ...tripsUnsaveItemFromTripAction ...tripsCancellationAction ...tripsSaveItemToTripAction }  fragment tripsDialogButton on TripsButton { __typename ...tripsButtonFields action { __typename ...tripsDialogButtonAction } }  fragment tripsModalDialog on TripsModalDialog { buttonLayout buttons { __typename ...tripsDialogButton } content { __typename ...tripsEmbeddedContentList } heading }  fragment tripsOpenDialogAction on TripsOpenDialogAction { __typename modalDialog { __typename ...tripsModalDialog } }  fragment tripsAddToWalletAction on TripsAddToWalletAction { pointOfSaleOrderReferenceNumber }  fragment tripsMenuListItemAction on TripsAction { __typename ...tripsActionFields ...tripsLinkAction ...tripsOpenDialogAction ...tripsNavigateToViewAction ...tripsSaveItemToTripAction ...tripsOpenEmailDrawerAction ...tripsOpenEditTripDrawerAction ...tripsOpenMoveTripItemDrawerAction ...tripsOpenSaveToTripDrawerAction ...tripsOpenChangeDatesDatePickerAction ...tripsVirtualAgentInitAction ...tripsAddToWalletAction ...tripsAddToCalendarAction ...tripsOpenInviteTripItemDrawerAction }  fragment tripsMenuListItem on TripsMenuListItem { accessibility { label } action { __typename ...tripsMenuListItemAction } icon { __typename ...icon } paymentType { __typename ...mark } }  fragment tripsPriceAlertAction on TripsPriceAlertAction { __typename ...tripsActionFields alertStatus emitSignals { __typename ...tripsEmitSignal } tripItem { tripItemId tripViewId filter } }  fragment tripsToggleMenuListItem on TripsMenuListItem { accessibility { label } action { __typename ...tripsPriceAlertAction } icon { __typename ...icon } primary }  fragment tripsMenuItemToggle on TripsMenuItemToggle { disabledMenuItem { __typename ...tripsToggleMenuListItem } enabledMenuItem { __typename ...tripsToggleMenuListItem } initialStatus signal { __typename ...tripsSignal } primary text }  fragment tripsMenuItem on TripsMenuItem { __typename primary ...tripsMenuListItem ...tripsMenuItemToggle }  fragment tripsMenu on TripsMenu { items { __typename ...tripsMenuItem } impressionTracking { __typename ...clientSideImpressionAnalytics } }  fragment tripsOpenMenuAction on TripsOpenMenuAction { __typename bottomMenu { __typename ...tripsMenu } }  fragment tripsActionContainerAction on TripsAction { __typename ...tripsOpenDialogAction ...tripsOpenMenuAction }  fragment tripsActionOrActionContainerAction on TripsAction { __typename ...tripsActionFields ...tripsAction ...tripsActionContainerAction }  fragment tripsImageTopCard on TripsImageTopCard { __typename primary secondaries accessibility { label } background { __typename ...image } action { __typename ...tripsActionOrActionContainerAction } impressionTracking { __typename ...clientSideImpressionAnalytics } }  fragment tripsText on TripsText { __typename ...egdsGraphicText ...egdsPlainText }  fragment tripsDismissAction on TripsDismissAction { analytics { __typename ...clientSideAnalytics } enabledForOfflineView icon { __typename ...icon } }  fragment tripsSlimCard on TripsSlimCard { primary secondaries slimCardSubTexts: subTexts { __typename ...tripsText } accessibility { label } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } ... on Illustration { link: url description id } } action { __typename ...tripsActionOrActionContainerAction } dismissAction { __typename ...tripsDismissAction } cardId impressionTracking { __typename ...clientSideImpressionAnalytics } }  fragment tripsCarouselContainer on TripsCarouselContainer { __typename heading subheading { __typename ...tripsCarouselSubHeader } elements { __typename ...tripsImageTopCard ...tripsSlimCard } impressionTracking { __typename ...clientSideImpressionAnalytics } }  fragment tripsRecentSearchesCarouselResponseSuccess on TripsRecentSearchesResponseSuccess { heading carousel { __typename ...tripsCarouselContainer } }";
        }

        public Companion() {
        }
    }

    /* compiled from: RecentCarouselSearchesQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwg/v$b;", "Lma/y0$a;", "Lwg/v$d;", "trips", "<init>", "(Lwg/v$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwg/v$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwg/v$d;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wg.v$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Trips trips;

        public Data(@NotNull Trips trips) {
            Intrinsics.checkNotNullParameter(trips, "trips");
            this.trips = trips;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Trips getTrips() {
            return this.trips;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.trips, ((Data) other).trips);
        }

        public int hashCode() {
            return this.trips.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(trips=" + this.trips + ")";
        }
    }

    /* compiled from: RecentCarouselSearchesQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwg/v$c;", "", "", "__typename", "Lyg/y;", "tripsRecentSearchesCarouselResponseSuccess", "<init>", "(Ljava/lang/String;Lyg/y;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lyg/y;", "()Lyg/y;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wg.v$c, reason: from toString */
    public static final /* data */ class RecentSearches {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsRecentSearchesCarouselResponseSuccess tripsRecentSearchesCarouselResponseSuccess;

        public RecentSearches(@NotNull String __typename, TripsRecentSearchesCarouselResponseSuccess c85377y) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsRecentSearchesCarouselResponseSuccess = c85377y;
        }

        /* renamed from: a, reason: from getter */
        public final TripsRecentSearchesCarouselResponseSuccess getTripsRecentSearchesCarouselResponseSuccess() {
            return this.tripsRecentSearchesCarouselResponseSuccess;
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
            if (!(other instanceof RecentSearches)) {
                return false;
            }
            RecentSearches recentSearches = (RecentSearches) other;
            return Intrinsics.m123810e(this.__typename, recentSearches.__typename) && Intrinsics.m123810e(this.tripsRecentSearchesCarouselResponseSuccess, recentSearches.tripsRecentSearchesCarouselResponseSuccess);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsRecentSearchesCarouselResponseSuccess c85377y = this.tripsRecentSearchesCarouselResponseSuccess;
            return iHashCode + (c85377y == null ? 0 : c85377y.hashCode());
        }

        @NotNull
        public String toString() {
            return "RecentSearches(__typename=" + this.__typename + ", tripsRecentSearchesCarouselResponseSuccess=" + this.tripsRecentSearchesCarouselResponseSuccess + ")";
        }
    }

    /* compiled from: RecentCarouselSearchesQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwg/v$d;", "", "Lwg/v$c;", "recentSearches", "<init>", "(Lwg/v$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwg/v$c;", "()Lwg/v$c;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wg.v$d, reason: from toString */
    public static final /* data */ class Trips {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final RecentSearches recentSearches;

        public Trips(@NotNull RecentSearches recentSearches) {
            Intrinsics.checkNotNullParameter(recentSearches, "recentSearches");
            this.recentSearches = recentSearches;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RecentSearches getRecentSearches() {
            return this.recentSearches;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Trips) && Intrinsics.m123810e(this.recentSearches, ((Trips) other).recentSearches);
        }

        public int hashCode() {
            return this.recentSearches.hashCode();
        }

        @NotNull
        public String toString() {
            return "Trips(recentSearches=" + this.recentSearches + ")";
        }
    }

    public RecentCarouselSearchesQuery(@NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82704e2.f341395a, false, 1, null);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String document() {
        return INSTANCE.m250522a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RecentCarouselSearchesQuery) && Intrinsics.m123810e(this.context, ((RecentCarouselSearchesQuery) other).context);
    }

    public int hashCode() {
        return this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "9f03e7ae71240e015a221f943395498a4d0cd7e8af0968bca3b919c8187e8573";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "recentCarouselSearches";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C0851v.f4167a.m2696a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82719h2.f341421a.m261237a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "RecentCarouselSearchesQuery(context=" + this.context + ")";
    }
}
