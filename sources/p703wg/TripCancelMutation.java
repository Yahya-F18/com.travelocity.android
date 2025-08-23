package p703wg;

import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.TripItemInput;
import md0.TripsCancellationAttributesInput;
import md0.it3;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p014ah.C0826b0;
import p739xg.C82700d3;
import p739xg.C82710f3;
import p775yg.TripsViewCancel;
import qa.InterfaceC62145g;

/* compiled from: TripCancelMutation.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0086\b\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,2*.B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u00101\u001a\u0004\b2\u00103R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b*\u00105¨\u00067"}, m122960d2 = {"Lwg/b0;", "Lma/q0;", "Lwg/b0$c;", "Lmd0/u40;", "context", "Lmd0/it3;", "cancellationType", "Lmd0/ir3;", "item", "Lma/w0;", "Lmd0/ht3;", "cancellationAttributes", "<init>", "(Lmd0/u40;Lmd0/it3;Lmd0/ir3;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/u40;", "b", "Lmd0/it3;", "()Lmd0/it3;", "Lmd0/ir3;", "d", "()Lmd0/ir3;", "Lma/w0;", "()Lma/w0;", "e", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wg.b0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class TripCancelMutation implements InterfaceC46494q0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final it3 cancellationType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripItemInput item;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripsCancellationAttributesInput> cancellationAttributes;

    /* compiled from: TripCancelMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwg/b0$a;", "", "", "__typename", "Lyg/j0;", "tripsViewCancel", "<init>", "(Ljava/lang/String;Lyg/j0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lyg/j0;", "()Lyg/j0;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wg.b0$a, reason: from toString */
    public static final /* data */ class Cancel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsViewCancel tripsViewCancel;

        public Cancel(@NotNull String __typename, TripsViewCancel tripsViewCancel) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsViewCancel = tripsViewCancel;
        }

        /* renamed from: a, reason: from getter */
        public final TripsViewCancel getTripsViewCancel() {
            return this.tripsViewCancel;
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
            if (!(other instanceof Cancel)) {
                return false;
            }
            Cancel cancel = (Cancel) other;
            return Intrinsics.m123810e(this.__typename, cancel.__typename) && Intrinsics.m123810e(this.tripsViewCancel, cancel.tripsViewCancel);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsViewCancel tripsViewCancel = this.tripsViewCancel;
            return iHashCode + (tripsViewCancel == null ? 0 : tripsViewCancel.hashCode());
        }

        @NotNull
        public String toString() {
            return "Cancel(__typename=" + this.__typename + ", tripsViewCancel=" + this.tripsViewCancel + ")";
        }
    }

    /* compiled from: TripCancelMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwg/b0$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wg.b0$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m250336a() {
            return "mutation tripCancel($context: ContextInput!, $cancellationType: TripsCancellationType!, $item: TripItemInput!, $cancellationAttributes: TripsCancellationAttributesInput) { trip(context: $context) { cancel(cancellationType: $cancellationType, item: $item, cancellationAttributes: $cancellationAttributes) { __typename ...tripsViewCancel } } }  fragment clientSideIncludeUISPrimeAnalytics on ClientSideAnalytics { eventType linkName referrerId urls uisPrimeMessages { messageContent schemaName } }  fragment clickstreamAnalytics on ClickstreamAnalytics { event { clickstreamTraceId eventCategory eventName eventType eventVersion } payload { __typename ... on TripRecommendationModule { title responseId recommendations { id position priceDisplayed currencyCode name } } ... on CheckinCheckoutInstructions { pageName } } }  fragment clientSideImpressionAnalytics on ClientSideImpressionAnalytics { name value uisPrimeAnalytics { __typename ...clientSideIncludeUISPrimeAnalytics eventType } clickstreamAnalytics { __typename ...clickstreamAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment tripsButtonFields on TripsButton { accessibility { label } disabled icon { __typename ...icon } primary width }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsActionFields on TripsAction { analytics { __typename ...uisPrimeClientSideAnalytics } enabledForOfflineView }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment tripsLinkAction on TripsLinkAction { __typename ...tripsActionFields clickstreamAnalytics { __typename ...clickstreamAnalytics } resource { __typename ...uri } target }  fragment coordinates on Coordinates { latitude longitude }  fragment tripsMapData on TripsMapData { center { __typename ...coordinates } zoom }  fragment tripsMapAction on TripsMapAction { data { __typename ...tripsMapData } }  fragment tripsMapDirectionsAction on TripsMapDirectionsAction { data { __typename ...tripsMapData } }  fragment tripsInfoToast on TripsInfoToast { primary impressionTracking { __typename ...clientSideImpressionAnalytics } }  fragment copyToClipboardAction on CopyToClipboardAction { value toast { __typename ...tripsInfoToast } }  fragment tripsNavigateToManageBookingAction on TripsNavigateToManageBookingAction { item { tripItemId tripViewId filter } }  fragment tripsEmbeddedContentItem on TripsEmbeddedContentItem { icon { __typename ...icon } primary action { __typename ...tripsLinkAction } }  fragment tripsEmbeddedContentLineItem on TripsEmbeddedContentLineItem { items { __typename ...tripsEmbeddedContentItem } }  fragment tripsEmbeddedContentList on TripsEmbeddedContentList { items { __typename ...tripsEmbeddedContentLineItem } primary secondaries theme }  fragment tripsEmbeddedContentCard on TripsEmbeddedContentCard { impressionTracking { __typename ...clientSideImpressionAnalytics } items { __typename ...tripsEmbeddedContentList } primary }  fragment tripsCloseDialogAction on TripsCloseDialogAction { __typename ...tripsActionFields }  fragment tripsCloseDialogButton on TripsCloseDialogButton { primary action { __typename ...tripsCloseDialogAction } icon { __typename ...icon } }  fragment tripsFullScreenDialog on TripsFullScreenDialog { heading content { __typename ...tripsEmbeddedContentCard } closeButton { __typename ...tripsCloseDialogButton } }  fragment tripsOpenFullScreenDialogAction on TripsOpenFullScreenDialogAction { dialog { __typename ...tripsFullScreenDialog } }  fragment tripsVirtualAgentInitAction on TripsVirtualAgentInitAction { title clientOverrides { intentArguments { id value } } pageName }  fragment flightsJourneyCriteria on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferences on FlightsSearchPreferences { advancedFilters airline cabinClass }  fragment primaryFlightCriteria on PrimaryFlightCriteria { journeyCriterias { __typename ...flightsJourneyCriteria } searchPreferences { __typename ...flightsSearchPreferences } travelers { age type } tripType }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment date on Date { day month year }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment flightSearchCriteria on FlightSearchCriteria { primary { __typename ...primaryFlightCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment tripsSaveCarOfferAttributes on TripsSaveCarOfferAttributes { categoryCode fuelAcCode offerToken searchCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } transmissionDriveCode typeCode vendorCode }  fragment tripsSavePackageAttributes on TripsSavePackageAttributes { packageOfferId sessionId }  fragment tripsSaveItemToTripAction on TripsSaveItemToTripAction { itemId tripId accessibility { label } saveItemInput { attributes { __typename ... on TripsSaveActivityAttributes { dateRange { end { day month year } start { day month year } } regionId } ... on TripsSaveStayAttributes { checkInDate { day month year } checkoutDate { day month year } regionId roomConfiguration { childAges numberOfAdults } } ... on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } } ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } itemId pageLocation subscriptionAttributes { anchorPrice subscriptionInputs { key value } } tripItem { tripItemId tripViewId } } }  fragment tripsSignal on TripsSignal { type reference }  fragment tripsSignalFieldIdValue on TripsSignalFieldIdValue { id }  fragment tripsSignalFieldIdExistingValues on TripsSignalFieldIdExistingValues { ids prefixes }  fragment tripsSignalValue on TripsSignalValue { value }  fragment tripsSignalPair on TripsSignalPair { key value { __typename ...tripsSignalFieldIdValue ...tripsSignalFieldIdExistingValues ...tripsSignalValue } }  fragment tripsEmitSignal on TripsEmitSignal { signal { __typename ...tripsSignal } values { __typename ...tripsSignalPair } }  fragment tripsUnsaveItemFromTripAction on TripsUnsaveItemFromTripAction { lineOfBusiness tripItem { tripItemId tripViewId filter } accessibility { label } emitSignals { __typename ...tripsEmitSignal } tripEntity }  fragment tripsOpenEmailDrawerAction on TripsOpenEmailDrawerAction { item { tripItemId tripViewId filter } }  fragment tripsOpenEditTripDrawerAction on TripsOpenEditTripDrawerAction { overview { tripViewId filter } }  fragment tripsOpenInviteDrawerAction on TripsOpenInviteDrawerAction { overview { tripViewId filter } }  fragment tripsUpdateTripAction on TripsUpdateTripAction { overview { tripViewId filter } inputIds emitSignals { __typename ...tripsEmitSignal } }  fragment tripsInviteAction on TripsInviteAction { overview { tripViewId filter } inputIds }  fragment tripCreationMetadata on TripCreationMetadata { entryPoint saveItemInput { attributes { __typename ... on TripsSaveActivityAttributes { dateRange { end { day month year } start { day month year } } regionId } ... on TripsSaveStayAttributes { checkInDate { day month year } checkoutDate { day month year } regionId roomConfiguration { childAges numberOfAdults } } ... on TripsSaveFlightSearchAttributes { searchCriteria { __typename ... on FlightSearchCriteria { primary { __typename ... on PrimaryFlightCriteria { journeyCriterias { __typename ... on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType } } searchPreferences { advancedFilters airline cabinClass } travelers { age type } tripType } } } } } ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } itemId pageLocation subscriptionAttributes { anchorPrice subscriptionInputs { key value } } } moveItem { tripItemId tripViewId filter tripEntity } }  fragment tripsOpenCreateNewTripDrawerForItemAction on TripsOpenCreateNewTripDrawerForItemAction { createTripMetadata { __typename ...tripCreationMetadata } }  fragment tripsSaveNewTripAction on TripsSaveNewTripAction { inputIds metadata { __typename ...tripCreationMetadata } }  fragment tripsCreateTripFromItemAction on TripsCreateTripFromItemAction { inputIds saveItemInput { attributes { __typename ... on TripsSaveActivityAttributes { dateRange { end { day month year } start { day month year } } regionId } ... on TripsSaveStayAttributes { checkInDate { day month year } checkoutDate { day month year } regionId roomConfiguration { childAges numberOfAdults } } ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } itemId pageLocation subscriptionAttributes { anchorPrice subscriptionInputs { key value } } } }  fragment tripsNavigateToViewAction on TripsNavigateToViewAction { essentialInfoItem { itemId } inviteId tripItemId tripViewId viewFilter { filter } viewType viewUrl updateHistory displayMode clickstreamAnalytics { __typename ...clickstreamAnalytics } }  fragment tripsOpenMoveTripItemDrawerAction on TripsOpenMoveTripItemDrawerAction { item { tripItemId tripViewId filter tripEntity } }  fragment tripsMoveTripItemData on TripsMoveTripItemData { item { tripItemId tripViewId filter tripEntity } toTripId toTripName }  fragment tripsMoveItemToTripAction on TripsMoveItemToTripAction { data { __typename ...tripsMoveTripItemData } }  fragment tripsOpenSaveToTripDrawerAction on TripsOpenSaveToTripDrawerAction { input { attributes { __typename ... on TripsSaveActivityAttributes { dateRange { end { day month year } start { day month year } } regionId } ... on TripsSaveStayAttributes { checkInDate { day month year } checkoutDate { day month year } regionId roomConfiguration { childAges numberOfAdults } } ... on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } } ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } itemId pageLocation subscriptionAttributes { anchorPrice subscriptionInputs { key value } } } }  fragment tripsSendItineraryEmail on TripsSendItineraryEmail { item { tripItemId tripViewId filter } }  fragment tripsUpdateTrip on TripsUpdateTrip { emitSignals { __typename ...tripsEmitSignal } overview { filter tripViewId } }  fragment tripsCreateEmptyTrip on TripsCreateEmptyTrip { metadata { __typename ...tripCreationMetadata } }  fragment tripsInvite on TripsInvite { overview { filter tripViewId } }  fragment tripsCreateTripFromItem on TripsCreateTripFromItem { input { attributes { __typename ... on TripsSaveActivityAttributes { dateRange { end { day month year } start { day month year } } regionId } ... on TripsSaveStayAttributes { checkInDate { day month year } checkoutDate { day month year } regionId roomConfiguration { childAges numberOfAdults } } ... on TripsSaveFlightSearchAttributes { searchCriteria { __typename ... on FlightSearchCriteria { primary { __typename ... on PrimaryFlightCriteria { journeyCriterias { __typename ... on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType } } searchPreferences { advancedFilters airline cabinClass } travelers { age type } tripType } } } } } ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } itemId pageLocation subscriptionAttributes { anchorPrice subscriptionInputs { key value } } } }  fragment tripsCreateTripFromMovedItem on TripsCreateTripFromMovedItem { item { tripItemId tripViewId filter tripEntity } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment tripsFormAction on TripsFormAction { type validatedInputIds formData { __typename ...tripsSendItineraryEmail ...tripsUpdateTrip ...tripsCreateEmptyTrip ...tripsInvite ...tripsCreateTripFromItem ...tripsCreateTripFromMovedItem } analytics { __typename ...clientSideAnalytics } validatedInputAnalytics { __typename egdsElementId analytics { __typename ...clientSideAnalytics } ... on TripsValidatedInputChangeAnalytics { referenceValue } } }  fragment tripsAcceptInviteAndNavigateToOverviewAction on TripsAcceptInviteAndNavigateToOverviewAction { overview { tripViewId inviteId filter } }  fragment tripsChangeItemDatesAction on TripsChangeItemDatesAction { item { tripItemId tripViewId filter } tripEntity }  fragment tripsOpenChangeDatesDatePickerAction on TripsOpenChangeDatesDatePickerAction { attributes { __typename ... on TripsDatePickerAttributes { changeDatesAction { __typename ...tripsChangeItemDatesAction } itemDates { end { day month year } start { day month year } } buttonText daysBookableInAdvance midnightBookingOffset maxDateRange minDateRange } } }  fragment tripsOpenRequestSystemNotificationDialogAction on TripsOpenRequestSystemNotificationsDialogAction { analytics { __typename ...clientSideAnalytics } }  fragment egdsPlainTextFragment on EGDSPlainText { text }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment tripsStaticContentDrawer on TripsStaticContentDrawer { heading content { __typename ...egdsPlainTextFragment ...image } buttons { __typename ...tripsButtonFields action { analytics { linkName referrerId eventType } enabledForOfflineView } } toolbar { actions { primary { __typename ...tripsButtonFields action { analytics { linkName referrerId eventType } enabledForOfflineView } } secondaries { __typename ...tripsButtonFields action { analytics { linkName referrerId eventType } } } } accessibility { hint label } primary secondaries } }  fragment tripsOpenDrawerAction on TripsOpenDrawerAction { analytics { __typename ...clientSideAnalytics } drawer { __typename ...tripsStaticContentDrawer } }  fragment tripsAddToCalendarEventAttributes on TripsAddToCalendarEventAttributes { address description endDateTime eventTimeZone productId startDateTime title }  fragment tripsAddToCalendarAction on TripsAddToCalendarAction { entries { __typename ...tripsAddToCalendarEventAttributes } tripId }  fragment tripsOpenInviteTripItemDrawerAction on TripsOpenInviteTripItemDrawerAction { item { tripViewId tripItemId } }  fragment tripsShareTripAction on TripsShareTripAction { __typename analytics { __typename ...clientSideAnalytics } enabledForOfflineView tripId pageId }  fragment tripsAction on TripsAction { __typename ...tripsActionFields ...tripsLinkAction ...tripsMapAction ...tripsMapDirectionsAction ...copyToClipboardAction ...tripsNavigateToManageBookingAction ...tripsOpenFullScreenDialogAction ...tripsVirtualAgentInitAction ...tripsSaveItemToTripAction ...tripsUnsaveItemFromTripAction ...tripsOpenEmailDrawerAction ...tripsOpenEditTripDrawerAction ...tripsOpenInviteDrawerAction ...tripsUpdateTripAction ...tripsInviteAction ...tripsOpenCreateNewTripDrawerForItemAction ...tripsSaveNewTripAction ...tripsCreateTripFromItemAction ...tripsNavigateToViewAction ...tripsOpenMoveTripItemDrawerAction ...tripsMoveItemToTripAction ...tripsOpenSaveToTripDrawerAction ...tripsFormAction ...tripsAcceptInviteAndNavigateToOverviewAction ...tripsOpenChangeDatesDatePickerAction ...tripsChangeItemDatesAction ...tripsOpenRequestSystemNotificationDialogAction ...tripsOpenDrawerAction ...tripsAddToCalendarAction ...tripsOpenInviteTripItemDrawerAction ...tripsShareTripAction }  fragment tripsCancelCarAction on TripsCancelCarAction { item { tripItemId tripViewId filter } orderLineNumbers }  fragment tripsCancelInsuranceAction on TripsCancelInsuranceAction { item { tripItemId tripViewId filter } orderLineNumber }  fragment tripsCancelActivityAction on TripsCancelActivityAction { item { tripItemId tripViewId filter } nullableOrderLineNumbers: orderLineNumbers orderNumber }  fragment tripsCancelAssuranceAction on TripsCancelAssuranceAction { item { tripItemId tripViewId filter } orderLineNumber }  fragment tripsDeleteTripAction on TripsDeleteTripAction { overview { tripViewId } }  fragment tripsCancellationAction on TripsCancellationAction { cancellationAttributes { nullableOrderLineNumbers: orderLineNumbers orderNumber penaltyAmount refundAmount } itemToCancel: item { tripItemId tripViewId filter } cancellationType }  fragment tripsDialogButtonAction on TripsAction { __typename ...tripsActionFields ...tripsCancelCarAction ...tripsCancelInsuranceAction ...tripsCancelActivityAction ...tripsCancelAssuranceAction ...tripsDeleteTripAction ...tripsOpenMoveTripItemDrawerAction ...tripsUnsaveItemFromTripAction ...tripsCancellationAction ...tripsSaveItemToTripAction }  fragment tripsDialogButton on TripsButton { __typename ...tripsButtonFields action { __typename ...tripsDialogButtonAction } }  fragment tripsModalDialog on TripsModalDialog { buttonLayout buttons { __typename ...tripsDialogButton } content { __typename ...tripsEmbeddedContentList } heading }  fragment tripsOpenDialogAction on TripsOpenDialogAction { __typename modalDialog { __typename ...tripsModalDialog } }  fragment tripsAddToWalletAction on TripsAddToWalletAction { pointOfSaleOrderReferenceNumber }  fragment tripsMenuListItemAction on TripsAction { __typename ...tripsActionFields ...tripsLinkAction ...tripsOpenDialogAction ...tripsNavigateToViewAction ...tripsSaveItemToTripAction ...tripsOpenEmailDrawerAction ...tripsOpenEditTripDrawerAction ...tripsOpenMoveTripItemDrawerAction ...tripsOpenSaveToTripDrawerAction ...tripsOpenChangeDatesDatePickerAction ...tripsVirtualAgentInitAction ...tripsAddToWalletAction ...tripsAddToCalendarAction ...tripsOpenInviteTripItemDrawerAction }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment tripsMenuListItem on TripsMenuListItem { accessibility { label } action { __typename ...tripsMenuListItemAction } icon { __typename ...icon } paymentType { __typename ...mark } }  fragment tripsPriceAlertAction on TripsPriceAlertAction { __typename ...tripsActionFields alertStatus emitSignals { __typename ...tripsEmitSignal } tripItem { tripItemId tripViewId filter } }  fragment tripsToggleMenuListItem on TripsMenuListItem { accessibility { label } action { __typename ...tripsPriceAlertAction } icon { __typename ...icon } primary }  fragment tripsMenuItemToggle on TripsMenuItemToggle { disabledMenuItem { __typename ...tripsToggleMenuListItem } enabledMenuItem { __typename ...tripsToggleMenuListItem } initialStatus signal { __typename ...tripsSignal } primary text }  fragment tripsMenuItem on TripsMenuItem { __typename primary ...tripsMenuListItem ...tripsMenuItemToggle }  fragment tripsMenu on TripsMenu { items { __typename ...tripsMenuItem } impressionTracking { __typename ...clientSideImpressionAnalytics } }  fragment tripsOpenMenuAction on TripsOpenMenuAction { __typename bottomMenu { __typename ...tripsMenu } }  fragment tripsActionContainerAction on TripsAction { __typename ...tripsOpenDialogAction ...tripsOpenMenuAction }  fragment tripsActionOrActionContainerAction on TripsAction { __typename ...tripsActionFields ...tripsAction ...tripsActionContainerAction }  fragment tripsButton on TripsButton { __typename ...tripsButtonFields buttonAction: action { __typename ...tripsActionOrActionContainerAction } }  fragment tripsInlineActionToast on TripsInlineActionToast { button { __typename ...tripsButton } }  fragment tripsStackedActionToast on TripsStackedActionToast { button { __typename ...tripsButton } }  fragment tripsToast on TripsToast { __typename impressionTracking { __typename ...clientSideImpressionAnalytics } primary ...tripsInlineActionToast ...tripsStackedActionToast }  fragment tripsViewCancel on TripsView { status tripsSideEffects { __typename ...tripsToast ...tripsAction } }";
        }

        public Companion() {
        }
    }

    /* compiled from: TripCancelMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwg/b0$c;", "Lma/q0$a;", "Lwg/b0$d;", UrlParamsAndKeys.tripParam, "<init>", "(Lwg/b0$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwg/b0$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwg/b0$d;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wg.b0$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final Trip trip;

        public Data(@NotNull Trip trip) {
            Intrinsics.checkNotNullParameter(trip, "trip");
            this.trip = trip;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Trip getTrip() {
            return this.trip;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.trip, ((Data) other).trip);
        }

        public int hashCode() {
            return this.trip.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(trip=" + this.trip + ")";
        }
    }

    /* compiled from: TripCancelMutation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwg/b0$d;", "", "Lwg/b0$a;", "cancel", "<init>", "(Lwg/b0$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwg/b0$a;", "()Lwg/b0$a;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wg.b0$d, reason: from toString */
    public static final /* data */ class Trip {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Cancel cancel;

        public Trip(@NotNull Cancel cancel) {
            Intrinsics.checkNotNullParameter(cancel, "cancel");
            this.cancel = cancel;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Cancel getCancel() {
            return this.cancel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Trip) && Intrinsics.m123810e(this.cancel, ((Trip) other).cancel);
        }

        public int hashCode() {
            return this.cancel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Trip(cancel=" + this.cancel + ")";
        }
    }

    public TripCancelMutation(@NotNull ContextInput context, @NotNull it3 cancellationType, @NotNull TripItemInput item, @NotNull AbstractC46506w0<TripsCancellationAttributesInput> cancellationAttributes) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cancellationType, "cancellationType");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(cancellationAttributes, "cancellationAttributes");
        this.context = context;
        this.cancellationType = cancellationType;
        this.item = item;
        this.cancellationAttributes = cancellationAttributes;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<TripsCancellationAttributesInput> m250330a() {
        return this.cancellationAttributes;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82700d3.f341387a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final it3 getCancellationType() {
        return this.cancellationType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final TripItemInput getItem() {
        return this.item;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m250336a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripCancelMutation)) {
            return false;
        }
        TripCancelMutation tripCancelMutation = (TripCancelMutation) other;
        return Intrinsics.m123810e(this.context, tripCancelMutation.context) && this.cancellationType == tripCancelMutation.cancellationType && Intrinsics.m123810e(this.item, tripCancelMutation.item) && Intrinsics.m123810e(this.cancellationAttributes, tripCancelMutation.cancellationAttributes);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.cancellationType.hashCode()) * 31) + this.item.hashCode()) * 31) + this.cancellationAttributes.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "cd824e1902878ba43225f4eeea05c4cdc3c1e0a009b43a5ef39f8dcde10f9269";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "tripCancel";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C0826b0.f4069a.m2671a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82710f3.f341406a.m261222a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "TripCancelMutation(context=" + this.context + ", cancellationType=" + this.cancellationType + ", item=" + this.item + ", cancellationAttributes=" + this.cancellationAttributes + ")";
    }
}
