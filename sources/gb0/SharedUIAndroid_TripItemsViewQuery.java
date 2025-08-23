package gb0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import hb0.C31677a;
import hb0.C31680d;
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
import md0.CoordinatesInput;
import md0.TripsItemsGroupInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import t50.TripsUIItemsEmptyState;
import ub0.TripsItemsGroup;
import wb0.C79117a;

/* compiled from: SharedUIAndroid_TripItemsViewQuery.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 72\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004.41+BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00070\n\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0011J'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b#\u0010\u0011J\u0010\u0010%\u001a\u00020$HÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u0010\u0011R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b.\u00103R%\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00070\n8\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b1\u00106R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\n8\u0006¢\u0006\f\n\u0004\b0\u00105\u001a\u0004\b4\u00106¨\u00068"}, m122960d2 = {"Lgb0/a;", "Lma/y0;", "Lgb0/a$b;", "Lmd0/u40;", "context", "", "tripId", "", "Lmd0/zw3;", "groups", "Lma/w0;", C20314k.a.f69535g, "Lmd0/m50;", "travelerLocation", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/util/List;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "d", "Lma/w0;", "()Lma/w0;", PhoneLaunchActivity.TAG, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gb0.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripItemsViewQuery implements InterfaceC46510y0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f108533g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TripsItemsGroupInput> groups;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> tags;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CoordinatesInput> travelerLocation;

    /* compiled from: SharedUIAndroid_TripItemsViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lgb0/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gb0.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m86964a() {
            return "query SharedUIAndroid_TripItemsViewQuery($context: ContextInput!, $tripId: String!, $groups: [TripsItemsGroupInput!]!, $tags: [String!], $travelerLocation: CoordinatesInput) { tripItems(context: $context, tripId: $tripId, groups: $groups, tags: $tags, travelerLocation: $travelerLocation) { itemGroups { __typename ...tripsUIItemsEmptyState ...tripsItemsGroup } } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment icon on Icon { id description size token theme title spotLight }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment uiGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...iconFragment } }  fragment tripsUIItemsEmptyState on TripsUIItemsEmptyState { impressionAnalytics: analytics { __typename ...clientSideImpressionEventAnalytics } button { __typename ...tripsUIButton } buttonAction { __typename ...uiLinkAction } graphic { __typename ...uiGraphicFragment } primary secondaries }  fragment openEmailAppAction on TripsUIOpenEmailAppAction { analytics { __typename ...clientSideAnalytics } }  fragment tripsUIToast on TripsUIToast { text actionText action { __typename ...uiLinkAction ...openEmailAppAction } analytics { __typename ...clientSideImpressionEventAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsSelectPackagePrimer on TripsUISelectPackagePrimer { sessionId packageOfferId errorToast { __typename ...tripsUIToast } }  fragment tripsViewPackageAction on TripsUIViewPackageAction { accessibility analytics { __typename ...clientSideAnalytics } primer { __typename ...tripsSelectPackagePrimer } }  fragment tripsPlannedItemCardAction on TripsUIPlannedItemCardAction { __typename ...uiLinkAction ...tripsViewPackageAction }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment tripsUITertiaryButton on TripsUITertiaryButton { __typename ...tripsUIButton }  fragment imageGallerySheetToolbar on TripsUIImageGallerySheetToolbar { title closeText closeAccessibility closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } gridViewButton { __typename ...tripsUITertiaryButton } listViewButton { __typename ...tripsUITertiaryButton } }  fragment imageGalleryPrimer on TripsUIImageGalleryPrimer { tripId itemId }  fragment tripsUISheetToolbar on TripsUISheetToolbar { title closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsItemCardGallerySheet on TripsUIItemCardMediaGallerySheet { galleryToolbar { __typename ...imageGallerySheetToolbar } initialLayout primer { __typename ...imageGalleryPrimer } toolbar { __typename ...tripsUISheetToolbar } }  fragment tripsUIItemCardMediaGalleryImageAction on TripsUIItemCardMediaGalleryImageAction { clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } sheet { __typename ...tripsItemCardGallerySheet } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment tripsItemCardGalleryButton on TripsUIItemCardMediaGalleryButton { clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } icon { __typename ...icon } sheet { __typename ...tripsItemCardGallerySheet } text { __typename ...egdsPlainText } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment tripsUIFavoriteToggle on TripsUIFavoriteToggle { isSelected analytics { __typename ...clientSideAnalytics } selectedAccessibilityLabel unselectedAccessibilityLabel }  fragment tripsUIDialog on TripsUIDialog { analytics { __typename ...clientSideImpressionEventAnalytics } accessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } impressionClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUICloseDialogButton on TripsUICloseDialogButton { button { __typename ...tripsUIButton } }  fragment tripsUIRemoveItemFromTripPrimer on TripsUIRemoveItemFromTripPrimer { itemId tripId }  fragment tripsUIRemoveItemFromTripButton on TripsUIRemoveItemFromTripButton { button { __typename ...tripsUIButton } primer { __typename ...tripsUIRemoveItemFromTripPrimer } }  fragment tripsUITripContext on TripsUITripContext { fromTripId toTripId }  fragment tripsUIUpdateTripItemTripPrimer on TripsUIUpdateTripItemTripPrimer { itemId operationType tripContext { __typename ...tripsUITripContext } }  fragment tripsUIUpdateTripItemTripButton on TripsUIUpdateTripItemTripButton { button { __typename ...tripsUIButton } primer { __typename ...tripsUIUpdateTripItemTripPrimer } }  fragment tripsUIRemoveItemFromTripDialogFooter on TripsUIRemoveItemFromTripDialogFooter { buttons { __typename ...tripsUICloseDialogButton ...tripsUIRemoveItemFromTripButton ...tripsUIUpdateTripItemTripButton } layout }  fragment tripsUIRemoveItemFromTripDialog on TripsUIRemoveItemFromTripDialog { content dialog { __typename ...tripsUIDialog } footer { __typename ...tripsUIRemoveItemFromTripDialogFooter } primary }  fragment tripsUIUnsaveTrigger on TripsUIUnsaveTrigger { trigger { __typename ...tripsUIFavoriteToggle } dialog { __typename ...tripsUIRemoveItemFromTripDialog } }  fragment tripsItemCardGallery on TripsUIItemCardMediaGalleryImage { image { __typename ...image } action { __typename ...tripsUIItemCardMediaGalleryImageAction } galleryButton { __typename ...tripsItemCardGalleryButton } identifier badge { __typename ...egdsStandardBadge } unsaveTrigger { __typename ...tripsUIUnsaveTrigger } }  fragment tripsUICarousel on TripsUICarousel { analytics { __typename ...tripsUIClickstreamAnalytics } nextButton { accessibility analytics { __typename ...tripsUIClickstreamAnalytics } } prevButton { accessibility analytics { __typename ...tripsUIClickstreamAnalytics } } accessibilityHeader }  fragment tripsUILinkAction on TripsUILinkAction { accessibility analytics { __typename ...tripsUIClickstreamAnalytics } resource { __typename ...uri } target }  fragment tripsItemCardMediaGalleryImageCarousel on TripsUIItemCardMediaGalleryImageCarousel { carousel { __typename ...tripsUICarousel } items { __typename ...image } imageGalleryButton: galleryButton { __typename ...tripsItemCardGalleryButton } badge { __typename ...egdsStandardBadge } unsaveTrigger { __typename ...tripsUIUnsaveTrigger } action { __typename ...tripsUILinkAction ...tripsUIItemCardMediaGalleryImageAction } identifier }  fragment tripsItemCardMedia on TripsItemCardMedia { __typename ...image ...tripsItemCardGallery ...tripsItemCardMediaGalleryImageCarousel }  fragment tripsUIDatePickerAnalytics on TripsUIDatePickerAnalytics { closeAnalytics { __typename ...clientSideAnalytics } nextPageAnalytics { __typename ...clientSideAnalytics } previousPageAnalytics { __typename ...clientSideAnalytics } submitAnalytics { __typename ...clientSideAnalytics } }  fragment date on Date { day month year }  fragment tripsUIUpdateTripItemDatesPrimer on TripsUIUpdateTripItemDatesPrimer { itemIds tripId }  fragment tripsUIDatePickerAttributes on TripsUIDatePickerAttributes { analytics { __typename ...tripsUIDatePickerAnalytics } buttonText daysBookableInAdvance endDate { __typename ...date } footerText itemType maxDateRange midnightBookingOffset minDateRange productId singleDateSelect startDate { __typename ...date } updateItemDatesPrimer { __typename ...tripsUIUpdateTripItemDatesPrimer } }  fragment tripsUIMenuItem on TripsUIMenuItem { accessibility title graphic { __typename ...uiGraphicFragment } }  fragment tripsUIItemCardMenuItemChangeDates on TripsUIItemCardMenuItemChangeDates { analytics { __typename ...clientSideAnalytics } datePickerAttributes { __typename ...tripsUIDatePickerAttributes } item { __typename ...tripsUIMenuItem } }  fragment tripsUIPrimaryButton on TripsUIPrimaryButton { __typename ...tripsUIButton }  fragment tripsUICreateTripPrimer on TripsUICreateTripPrimer { itemId operationType tripContext { __typename ...tripsUITripContext } }  fragment tripsUICreateTripAndSaveItemSaveButton on TripsUICreateTripAndSaveItemSaveButton { button { __typename ...tripsUIPrimaryButton } createTripPrimer { __typename ...tripsUICreateTripPrimer } }  fragment tripsUICreateTripSaveButton on TripsUICreateTripSaveButton { button { __typename ...tripsUIPrimaryButton } }  fragment tripsUICreateTripFormSheetSaveButton on TripsUICreateTripFormSheetSaveButton { __typename ...tripsUICreateTripAndSaveItemSaveButton ...tripsUICreateTripSaveButton }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment }  fragment egdsTextInputFieldFragment on EGDSTextInputField { autofill egdsElementId errorMessage instructions label leftIcon { __typename ...icon } placeholder readOnly required rightIcon { __typename ...icon } validations { __typename ...egdsInputValidation } value }  fragment tripsUICreateTripFormSheet on TripsUICreateTripFormSheet { primary secondaries submitButton { __typename ...tripsUICreateTripFormSheetSaveButton } toolbar { __typename ...tripsUISheetToolbar } tripNameInput { __typename ...egdsTextInputFieldFragment } }  fragment tripsUISheetToolbarCreateTripButtonAction on TripsUISheetToolbarCreateTripFormAction { sheet { __typename ...tripsUICreateTripFormSheet } }  fragment tripsUISheetToolbarCreateTripButton on TripsUISheetToolbarCreateTripButton { action { __typename ...tripsUISheetToolbarCreateTripButtonAction } button { __typename ...tripsUITertiaryButton } }  fragment tripsUITripPlanningSheetToolbar on TripsUITripPlanningSheetToolbar { createTripButton { __typename ...tripsUISheetToolbarCreateTripButton } toolbar { __typename ...tripsUISheetToolbar } }  fragment tripsUITripItemContext on TripsUITripItemContext { itemId tripId operationType }  fragment tripsUITripPlanningPrimer on TripsUITripPlanningPrimer { tripsUITripItemContext { __typename ...tripsUITripItemContext } }  fragment tripsUITripPlanningSheet on TripsUITripPlanningSheet { toolbar { __typename ...tripsUITripPlanningSheetToolbar } tripPlanningPrimer { __typename ...tripsUITripPlanningPrimer } }  fragment tripsUIMoveConnectedItemButton on TripsUIMoveConnectedItemButton { button { __typename ...tripsUIButton } planningSheet { __typename ...tripsUITripPlanningSheet } }  fragment tripsUIMoveConnectedItemDialogFooter on TripsUIMoveConnectedItemDialogFooter { buttons { __typename ...tripsUICloseDialogButton ...tripsUIMoveConnectedItemButton } layout }  fragment tripsUIMoveConnectedItemDialog on TripsUIMoveConnectedItemDialog { content dialog { __typename ...tripsUIDialog } footerButtons { __typename ...tripsUIMoveConnectedItemDialogFooter } }  fragment tripsUIItemCardMenuItemMoveConnectedItem on TripsUIItemCardMenuItemMoveConnectedItem { analytics { __typename ...clientSideAnalytics } dialog { __typename ...tripsUIMoveConnectedItemDialog } item { __typename ...tripsUIMenuItem } }  fragment tripsUIUpdateItemPriceAlertsStatePrimer on TripsUIUpdateItemPriceAlertsStatePrimer { alertEnabled itemId subscriptionId tripId }  fragment tripsUIItemCardMenuItemPriceAlerts on TripsUIItemCardMenuItemPriceAlerts { analytics { __typename ...clientSideAnalytics } item { __typename ...tripsUIMenuItem } updateStatePrimer { __typename ...tripsUIUpdateItemPriceAlertsStatePrimer } }  fragment tripsUIItemCardMenuItemRemoveItemFromTrip on TripsUIItemCardMenuItemRemoveItemFromTrip { analytics { __typename ...clientSideAnalytics } dialog { __typename ...tripsUIRemoveItemFromTripDialog } item { __typename ...tripsUIMenuItem } }  fragment dateRange on DateRange { end { __typename ...date } start { __typename ...date } }  fragment tripsUISaveActivityAttributes on TripsSaveActivityAttributes { dateRange { __typename ...dateRange } regionId }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment tripsUISaveCarOfferAttributes on TripsSaveCarOfferAttributes { categoryCode fuelAcCode offerToken searchCriteria { __typename ... on PrimaryCarCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } } transmissionDriveCode typeCode vendorCode }  fragment flightsJourneyCriteria on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferences on FlightsSearchPreferences { advancedFilters airline cabinClass }  fragment primaryFlightCriteria on PrimaryFlightCriteria { journeyCriterias { __typename ...flightsJourneyCriteria } searchPreferences { __typename ...flightsSearchPreferences } travelers { age type } tripType }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment flightSearchCriteria on FlightSearchCriteria { primary { __typename ...primaryFlightCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment tripsUISaveFlightSearchAttributes on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } }  fragment tripsUISavePackageAttributes on TripsSavePackageAttributes { packageOfferId sessionId }  fragment propertyRoom on PropertyRoom { childAges numberOfAdults }  fragment tripsUISaveStayAttributes on TripsSaveStayAttributes { checkInDate { __typename ...date } checkoutDate { __typename ...date } regionId roomConfiguration { __typename ...propertyRoom } }  fragment tripsSaveItemAttributes on TripsSaveItemAttributes { __typename ...tripsUISaveActivityAttributes ...tripsUISaveCarOfferAttributes ...tripsUISaveFlightSearchAttributes ...tripsUISavePackageAttributes ...tripsUISaveStayAttributes }  fragment tripsUIPlannedTripsPrimer on TripsUIPlannedTripsPrimer { attributes { __typename ...tripsSaveItemAttributes } itemId pageLocation }  fragment tripsUIItemCardMenuItemSaveToTrip on TripsUIItemCardMenuItemSaveToTrip { analytics { __typename ...clientSideAnalytics } item { __typename ...tripsUIMenuItem } plannedTripsPrimer { __typename ...tripsUIPlannedTripsPrimer } }  fragment tripsUIItemCardMenuItemUpdateTrip on TripsUIItemCardMenuItemUpdateTrip { analytics { __typename ...clientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } item { __typename ...tripsUIMenuItem } planningSheet { __typename ...tripsUITripPlanningSheet } }  fragment tripsUIItemCardMenuViewPackage on TripsUIItemCardMenuViewPackage { analytics { __typename ...clientSideAnalytics } item { __typename ...tripsUIMenuItem } primer { __typename ...tripsSelectPackagePrimer } }  fragment tripsUIMenuItemLink on TripsUIMenuItemLink { item { __typename ...tripsUIMenuItem } action { __typename ...uiLinkAction } linkAction { __typename ...tripsUILinkAction } }  fragment tripsUIItemCardMenuItem on TripsUIItemCardMenuItem { __typename ...tripsUIItemCardMenuItemChangeDates ...tripsUIItemCardMenuItemMoveConnectedItem ...tripsUIItemCardMenuItemPriceAlerts ...tripsUIItemCardMenuItemRemoveItemFromTrip ...tripsUIItemCardMenuItemSaveToTrip ...tripsUIItemCardMenuItemUpdateTrip ...tripsUIItemCardMenuViewPackage ...tripsUIMenuItemLink }  fragment tripsUIGraphicTrigger on TripsUIGraphicTrigger { analytics { __typename ...clientSideAnalytics } graphic { __typename ...uiGraphicFragment } graphTriggerClickstreamAnalytics: clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIMenuTrigger on TripsUIMenuTrigger { __typename ...tripsUIGraphicTrigger ...tripsUITertiaryButton }  fragment tripsUIMenu on TripsUIMenu { trigger { __typename ...tripsUIMenuTrigger } }  fragment tripsUIItemCardMenu on TripsUIItemCardMenu { items { __typename ...tripsUIItemCardMenuItem } menu { __typename ...tripsUIMenu } }  fragment tripsUISavedBadge on TripsUISavedBadge { accessibility icon { __typename ...icon } size text }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment tripsUIBadgeText on TripsUIBadgeText { accessibility badge { __typename ...egdsStandardBadge } text }  fragment tripsTruncatedText on TripsUITruncatedText { accessibility truncatedTextGraphic: graphic { __typename ...UIGraphicFragment } text }  fragment enrichedSecondaryGroupText on TripsUIEnrichedSecondaryGroupText { __typename ...egdsGraphicText ...egdsPlainText ...tripsTruncatedText }  fragment enrichedSecondaryGroup on TripsUIEnrichedSecondaryGroup { groupAccessibility: accessibility secondaries { __typename ...enrichedSecondaryGroupText } }  fragment tripsUIEnrichedSecondary on TripsUIEnrichedSecondary { __typename ...egdsGraphicText ...egdsPlainText ...tripsUIBadgeText ...tripsTruncatedText ...enrichedSecondaryGroup }  fragment tripItemPricePrimer on TripsUIItemPricePrimer { itemId }  fragment tripsUIPriceAlertsIconToggle on TripsUIPriceAlertsIconToggle { accessibilityLabel analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } }  fragment tripsUIItemCardPriceAlertsToggle on TripsUIItemCardPriceAlertsToggle { analytics { __typename ...clientSideImpressionEventAnalytics } primer { __typename ...tripsUIUpdateItemPriceAlertsStatePrimer } toggle { __typename ...tripsUIPriceAlertsIconToggle } }  fragment tripsUICommentsAndVotesRetryPrimer on TripsUICommentsAndVotesRetryPrimer { itemId tripId }  fragment tripsUICommentsAndVotesRetryButton on TripsUICommentsAndVotesRetryButton { button { __typename ...tripsUIPrimaryButton analytics { __typename ...clientSideAnalytics } } primer { __typename ...tripsUICommentsAndVotesRetryPrimer } }  fragment tripsUICommentsAndVotesFailureResponse on TripsUICommentsAndVotesFailureResponse { primary secondaries retryButton { __typename ...tripsUICommentsAndVotesRetryButton } }  fragment tripsUIItemCardMediaGalleryButton on TripsUIItemCardMediaGalleryButton { analytics { __typename ...clientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } icon { __typename ...icon } identifier sheet { __typename ...tripsItemCardGallerySheet } }  fragment tripsUIItemCardMediaGalleryImage on TripsUIItemCardMediaGalleryImage { action { __typename ...tripsUIItemCardMediaGalleryImageAction } galleryButton { __typename ...tripsUIItemCardMediaGalleryButton } identifier image { __typename ...image } }  fragment tripsUICommentsAndVotesSheetItemReplayCard on TripsUICommentsAndVotesSheetItemReplayCard { impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } media { __typename ...image ...tripsUIItemCardMediaGalleryImage } mediaPosition primary secondaries { __typename ...tripsUIEnrichedSecondary } }  fragment tripsUICommentsAndVotesSheetPrimer on TripsUICommentsAndVotesSheetPrimer { defaultTab itemId tripId }  fragment tripsUIViewPackageAction on TripsUIViewPackageAction { accessibility analytics { __typename ...clientSideAnalytics } primer { __typename ...tripsSelectPackagePrimer } }  fragment tripsUICommentsAndVotesSheetToolbarButton on TripsUICommentsAndVotesSheetToolbarButton { action { __typename ...tripsUIViewPackageAction ...uiLinkAction } icon { __typename ...icon } label }  fragment tripsUICommentsAndVotesSheetToolbar on TripsUICommentsAndVotesSheetToolbar { button { __typename ...tripsUICommentsAndVotesSheetToolbarButton } toolbar { __typename ...tripsUISheetToolbar } }  fragment tripsUICommentsAndVotesSheet on TripsUICommentsAndVotesSheet { fallback { __typename ...tripsUICommentsAndVotesFailureResponse } itemReplayCard { __typename ...tripsUICommentsAndVotesSheetItemReplayCard } primer { __typename ...tripsUICommentsAndVotesSheetPrimer } toolbar { __typename ...tripsUICommentsAndVotesSheetToolbar } }  fragment tripsUIActionCount on TripsUIActionCount { accessibility analytics { __typename ...clientSideAnalytics } count icon { __typename ...icon } id impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } timestamp }  fragment tripsUIItemCardCommentActionCount on TripsUIItemCardCommentActionCount { sheet { __typename ...tripsUICommentsAndVotesSheet } trigger { __typename ...tripsUIActionCount } }  fragment tripsUIVoteAction on TripsUIVoteAction { itemId tripId }  fragment tripsUIActionCountToggle on TripsUIActionCountToggle { checked checkedAccessibility checkedAnalytics { __typename ...clientSideAnalytics } checkedCount checkedIcon { __typename ...icon } uncheckedAccessibility uncheckedAnalytics { __typename ...clientSideAnalytics } uncheckedCount uncheckedIcon { __typename ...icon } }  fragment tripsUIItemCardVoteActionCount on TripsUIItemCardVoteActionCount { action { __typename ...tripsUIVoteAction } toggle { __typename ...tripsUIActionCountToggle } }  fragment TripsUIItemCardContextualContentPrimer on TripsUIItemCardContextualContentPrimer { itemId }  fragment tripsPlannedItemCard on TripsPlannedItemCard { accessibility plannedCardAction: cardAction { __typename ...tripsPlannedItemCardAction } media { __typename ...tripsItemCardMedia } mediaPosition analytics { __typename ...clientSideImpressionEventAnalytics } menu { __typename ...tripsUIItemCardMenu } badge { __typename ...tripsUISavedBadge } primary enrichedSecondaries { __typename ...tripsUIEnrichedSecondary } itemPricePrimer { __typename ...tripItemPricePrimer } priceAlertsToggle { __typename ...tripsUIItemCardPriceAlertsToggle } commentsAndVotes { __typename ...tripsUIItemCardCommentActionCount ...tripsUIItemCardVoteActionCount } logo { __typename ...image } contextualCardPrimer { __typename ...TripsUIItemCardContextualContentPrimer } identifier }  fragment tripsBookedItemCardAction on TripsUIBookedItemCardAction { __typename ...uiLinkAction ...tripsUILinkAction }  fragment tripsUIAsset on TripsUIAsset { __typename ...icon ... on Illustration { illustrationUrl: url id description egdsElementId } ... on Image { aspectRatio description imageUrl: url thumbnailClickAnalytics { __typename ...clientSideAnalytics } } ... on Mark { __typename description token markUrl: url { __typename ...httpURI } markSize: size } }  fragment tripsUIBookedItemCard on TripsUIBookedItemCard { accessibility bookedCardAction: cardAction { __typename ...tripsBookedItemCardAction } analytics { __typename ...clientSideImpressionEventAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } badge { __typename ...egdsStandardBadge } enrichedSecondaries { __typename ...tripsUIEnrichedSecondary } logo { __typename ...image } media { __typename ...tripsItemCardMedia } mediaPosition menu { __typename ...tripsUIItemCardMenu } contextualCardPrimer { __typename ...TripsUIItemCardContextualContentPrimer } commentsAndVotes { __typename ...tripsUIItemCardCommentActionCount } primary identifier asset { __typename ...tripsUIAsset } }  fragment tripsUICanceledItemCard on TripsUICanceledItemCard { accessibility analytics { __typename ...clientSideImpressionEventAnalytics } badge { __typename ...egdsStandardBadge } logo { __typename ...image } enrichedSecondaries { __typename ...tripsUIEnrichedSecondary } media { __typename ...tripsItemCardMedia } menu { __typename ...tripsUIItemCardMenu } primary identifier cancelledCardAction: cardAction { __typename ...uiLinkAction } }  fragment tripsUISecondaryButton on TripsUISecondaryButton { __typename ...tripsUIButton }  fragment tripsUIBulkChangeDatesButton on TripsUIBulkChangeDatesButton { button { __typename ...tripsUISecondaryButton } datePickerAttributes { __typename ...tripsUIDatePickerAttributes } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment EGDSBasicPillFragment on EGDSBasicPill { __typename accessibility disabled icon { __typename ...iconFragment } id name primary selectAnalytics { __typename ...clientSideAnalytics } deselectAnalytics { __typename ...clientSideAnalytics } selected selectedText value }  fragment tripsUIPillFragment on TripsUIPill { accessibility deselectAnalytics { __typename ...tripsUIClickstreamAnalytics } disabled icon { __typename ...icon } identifier primary selectAnalytics { __typename ...tripsUIClickstreamAnalytics } selected value }  fragment tripsUIFlexibleDateOffsetOptions on TripsUIFlexibleDateOffsetOptions { pills { __typename ...EGDSBasicPillFragment } pillsList { __typename ...tripsUIPillFragment } }  fragment tripsUIDateSelectorBottomContainer on TripsUIDateSelectorBottomContainer { __typename ...tripsUIFlexibleDateOffsetOptions }  fragment tripsDateSelectorClickstreamAnalytics on TripsUIDateSelectorClickstreamAnalytics { closeAnalytics { __typename ...tripsUIClickstreamAnalytics } nextPageAnalytics { __typename ...tripsUIClickstreamAnalytics } previousPageAnalytics { __typename ...tripsUIClickstreamAnalytics } submitAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIDateSelectorAnalytics on TripsUIDateSelectorAnalytics { closeAnalytics { __typename ...clientSideAnalytics } submitAnalytics { __typename ...clientSideAnalytics } }  fragment tripsUIDateSelectorAttributes on TripsUIDateSelectorAttributes { startDateInputLabel endDateInputLabel startDate { __typename ...date } endDate { __typename ...date } locale minDateRange maxDateRange midnightBookingOffset daysBookableInAdvance bottomContainer { __typename ...tripsUIDateSelectorBottomContainer } buttonText clickstreamAnalytics { __typename ...tripsDateSelectorClickstreamAnalytics } analytics { __typename ...tripsUIDateSelectorAnalytics } isSingleDateSelection }  fragment tripsUIBulkFlexibleChangeDateSelector on TripsUIBulkFlexibleChangeDateSelector { dateSelectorAttributes { __typename ...tripsUIDateSelectorAttributes } primer { __typename ...tripsUIUpdateTripItemDatesPrimer } }  fragment tripsUIBulkFlexibleChangeDatesButton on TripsUIBulkFlexibleChangeDatesButton { impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } impressionClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } button { __typename ...tripsUISecondaryButton } dateSelector { __typename ...tripsUIBulkFlexibleChangeDateSelector } }  fragment tripsUICompareItemsPrimer on TripsUICompareItemsPrimer { itemIds tripId }  fragment tripsUICompareItemsSheet on TripsUICompareItemsSheet { primer { __typename ...tripsUICompareItemsPrimer } toolbar { __typename ...tripsUISheetToolbar } }  fragment tripsUICompareItemsButton on TripsUICompareItemsButton { button { __typename ...tripsUISecondaryButton } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } sheet { __typename ...tripsUICompareItemsSheet } }  fragment tripsUINavigateToTabButton on TripsUINavigateToTabButton { button { __typename ...tripsUISecondaryButton } action { __typename ...uiLinkAction } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment tripsUIItemsSectionActionArea on TripsUIItemsSectionActionArea { content { __typename ...tripsUIBulkChangeDatesButton ...tripsUIBulkFlexibleChangeDatesButton ...tripsUICompareItemsButton ...tripsUINavigateToTabButton } }  fragment tripsItemsSection on TripsItemsSection { heading cards { __typename ...tripsPlannedItemCard ...tripsUIBookedItemCard ...tripsUICanceledItemCard } actionArea { __typename ...tripsUIItemsSectionActionArea } }  fragment tripsItemsGroup on TripsItemsGroup { analytics { __typename ...clientSideImpressionEventAnalytics } button { __typename ...tripsUIButton } buttonAction { __typename ...uiLinkAction } heading messages sections { __typename ...tripsItemsSection } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripItemsViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lgb0/a$b;", "Lma/y0$a;", "Lgb0/a$d;", "tripItems", "<init>", "(Lgb0/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lgb0/a$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lgb0/a$d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gb0.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TripItems tripItems;

        public Data(TripItems tripItems) {
            this.tripItems = tripItems;
        }

        /* renamed from: a, reason: from getter */
        public final TripItems getTripItems() {
            return this.tripItems;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripItems, ((Data) other).tripItems);
        }

        public int hashCode() {
            TripItems tripItems = this.tripItems;
            if (tripItems == null) {
                return 0;
            }
            return tripItems.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripItems=" + this.tripItems + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripItemsViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lgb0/a$c;", "", "", "__typename", "Lt50/z2;", "tripsUIItemsEmptyState", "Lub0/a;", "tripsItemsGroup", "<init>", "(Ljava/lang/String;Lt50/z2;Lub0/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lt50/z2;", "()Lt50/z2;", "Lub0/a;", "()Lub0/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gb0.a$c, reason: from toString */
    public static final /* data */ class ItemGroup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsUIItemsEmptyState tripsUIItemsEmptyState;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsItemsGroup tripsItemsGroup;

        public ItemGroup(@NotNull String __typename, TripsUIItemsEmptyState tripsUIItemsEmptyState, TripsItemsGroup tripsItemsGroup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsUIItemsEmptyState = tripsUIItemsEmptyState;
            this.tripsItemsGroup = tripsItemsGroup;
        }

        /* renamed from: a, reason: from getter */
        public final TripsItemsGroup getTripsItemsGroup() {
            return this.tripsItemsGroup;
        }

        /* renamed from: b, reason: from getter */
        public final TripsUIItemsEmptyState getTripsUIItemsEmptyState() {
            return this.tripsUIItemsEmptyState;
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
            if (!(other instanceof ItemGroup)) {
                return false;
            }
            ItemGroup itemGroup = (ItemGroup) other;
            return Intrinsics.m123810e(this.__typename, itemGroup.__typename) && Intrinsics.m123810e(this.tripsUIItemsEmptyState, itemGroup.tripsUIItemsEmptyState) && Intrinsics.m123810e(this.tripsItemsGroup, itemGroup.tripsItemsGroup);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsUIItemsEmptyState tripsUIItemsEmptyState = this.tripsUIItemsEmptyState;
            int iHashCode2 = (iHashCode + (tripsUIItemsEmptyState == null ? 0 : tripsUIItemsEmptyState.hashCode())) * 31;
            TripsItemsGroup tripsItemsGroup = this.tripsItemsGroup;
            return iHashCode2 + (tripsItemsGroup != null ? tripsItemsGroup.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ItemGroup(__typename=" + this.__typename + ", tripsUIItemsEmptyState=" + this.tripsUIItemsEmptyState + ", tripsItemsGroup=" + this.tripsItemsGroup + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripItemsViewQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lgb0/a$d;", "", "", "Lgb0/a$c;", "itemGroups", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gb0.a$d, reason: from toString */
    public static final /* data */ class TripItems {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ItemGroup> itemGroups;

        public TripItems(@NotNull List<ItemGroup> itemGroups) {
            Intrinsics.checkNotNullParameter(itemGroups, "itemGroups");
            this.itemGroups = itemGroups;
        }

        @NotNull
        /* renamed from: a */
        public final List<ItemGroup> m86969a() {
            return this.itemGroups;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripItems) && Intrinsics.m123810e(this.itemGroups, ((TripItems) other).itemGroups);
        }

        public int hashCode() {
            return this.itemGroups.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripItems(itemGroups=" + this.itemGroups + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SharedUIAndroid_TripItemsViewQuery(@NotNull ContextInput context, @NotNull String tripId, @NotNull List<TripsItemsGroupInput> groups, @NotNull AbstractC46506w0<? extends List<String>> tags, @NotNull AbstractC46506w0<CoordinatesInput> travelerLocation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(groups, "groups");
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(travelerLocation, "travelerLocation");
        this.context = context;
        this.tripId = tripId;
        this.groups = groups;
        this.tags = tags;
        this.travelerLocation = travelerLocation;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C31677a.f119102a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final List<TripsItemsGroupInput> m86960b() {
        return this.groups;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<String>> m86961c() {
        return this.tags;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<CoordinatesInput> m86962d() {
        return this.travelerLocation;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m86964a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripItemsViewQuery)) {
            return false;
        }
        SharedUIAndroid_TripItemsViewQuery sharedUIAndroid_TripItemsViewQuery = (SharedUIAndroid_TripItemsViewQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_TripItemsViewQuery.context) && Intrinsics.m123810e(this.tripId, sharedUIAndroid_TripItemsViewQuery.tripId) && Intrinsics.m123810e(this.groups, sharedUIAndroid_TripItemsViewQuery.groups) && Intrinsics.m123810e(this.tags, sharedUIAndroid_TripItemsViewQuery.tags) && Intrinsics.m123810e(this.travelerLocation, sharedUIAndroid_TripItemsViewQuery.travelerLocation);
    }

    public int hashCode() {
        return (((((((this.context.hashCode() * 31) + this.tripId.hashCode()) * 31) + this.groups.hashCode()) * 31) + this.tags.hashCode()) * 31) + this.travelerLocation.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b36c917720b790b5e12813a2bc358afad6c8c07843cf792186e3cf9abbf36514";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripItemsViewQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79117a.f325792a.m249403a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C31680d.f119111a.m94089a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripItemsViewQuery(context=" + this.context + ", tripId=" + this.tripId + ", groups=" + this.groups + ", tags=" + this.tags + ", travelerLocation=" + this.travelerLocation + ")";
    }
}
