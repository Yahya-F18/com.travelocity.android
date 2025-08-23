package ha0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import ia0.C33945a;
import ia0.C33947c;
import ja0.TripListResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import la0.C43331a;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.TripsUITripListPaginationInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_TripListQuery.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003*-'B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010\r¨\u00060"}, m122960d2 = {"Lha0/a;", "Lma/y0;", "Lha0/a$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/co4;", "pagination", "", "tripType", "<init>", "(Lmd0/u40;Lma/w0;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ha0.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripListQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f119006e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripsUITripListPaginationInput> pagination;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripType;

    /* compiled from: SharedUIAndroid_TripListQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lha0/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ha0.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m94051a() {
            return "query SharedUIAndroid_TripListQuery($context: ContextInput!, $pagination: TripsUITripListPaginationInput, $tripType: String!) { tripList(context: $context, pagination: $pagination, tripType: $tripType) { __typename ...tripListResponse } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment tripsUiLinkAction on TripsUILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUILinkActionButton on TripsUILinkActionButton { button { __typename ...tripsUIButton } linkAction { __typename ...tripsUiLinkAction } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment tripsUIBadgeText on TripsUIBadgeText { accessibility badge { __typename ...egdsStandardBadge } text }  fragment tripsTruncatedText on TripsUITruncatedText { accessibility truncatedTextGraphic: graphic { __typename ...UIGraphicFragment } text }  fragment enrichedSecondaryGroupText on TripsUIEnrichedSecondaryGroupText { __typename ...egdsGraphicText ...egdsPlainText ...tripsTruncatedText }  fragment enrichedSecondaryGroup on TripsUIEnrichedSecondaryGroup { groupAccessibility: accessibility secondaries { __typename ...enrichedSecondaryGroupText } }  fragment tripsUIEnrichedSecondary on TripsUIEnrichedSecondary { __typename ...egdsGraphicText ...egdsPlainText ...tripsUIBadgeText ...tripsTruncatedText ...enrichedSecondaryGroup }  fragment tripsUITertiaryButton on TripsUITertiaryButton { __typename ...tripsUIButton }  fragment imageGallerySheetToolbar on TripsUIImageGallerySheetToolbar { title closeText closeAccessibility closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } gridViewButton { __typename ...tripsUITertiaryButton } listViewButton { __typename ...tripsUITertiaryButton } }  fragment imageGalleryPrimer on TripsUIImageGalleryPrimer { tripId itemId }  fragment tripsUISheetToolbar on TripsUISheetToolbar { title closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsItemCardGallerySheet on TripsUIItemCardMediaGallerySheet { galleryToolbar { __typename ...imageGallerySheetToolbar } initialLayout primer { __typename ...imageGalleryPrimer } toolbar { __typename ...tripsUISheetToolbar } }  fragment tripsUIItemCardMediaGalleryImageAction on TripsUIItemCardMediaGalleryImageAction { clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } sheet { __typename ...tripsItemCardGallerySheet } }  fragment tripsItemCardGalleryButton on TripsUIItemCardMediaGalleryButton { clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } icon { __typename ...icon } sheet { __typename ...tripsItemCardGallerySheet } text { __typename ...egdsPlainText } }  fragment tripsUIFavoriteToggle on TripsUIFavoriteToggle { isSelected analytics { __typename ...clientSideAnalytics } selectedAccessibilityLabel unselectedAccessibilityLabel }  fragment tripsUIDialog on TripsUIDialog { analytics { __typename ...clientSideImpressionEventAnalytics } accessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } impressionClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUICloseDialogButton on TripsUICloseDialogButton { button { __typename ...tripsUIButton } }  fragment tripsUIRemoveItemFromTripPrimer on TripsUIRemoveItemFromTripPrimer { itemId tripId }  fragment tripsUIRemoveItemFromTripButton on TripsUIRemoveItemFromTripButton { button { __typename ...tripsUIButton } primer { __typename ...tripsUIRemoveItemFromTripPrimer } }  fragment tripsUITripContext on TripsUITripContext { fromTripId toTripId }  fragment tripsUIUpdateTripItemTripPrimer on TripsUIUpdateTripItemTripPrimer { itemId operationType tripContext { __typename ...tripsUITripContext } }  fragment tripsUIUpdateTripItemTripButton on TripsUIUpdateTripItemTripButton { button { __typename ...tripsUIButton } primer { __typename ...tripsUIUpdateTripItemTripPrimer } }  fragment tripsUIRemoveItemFromTripDialogFooter on TripsUIRemoveItemFromTripDialogFooter { buttons { __typename ...tripsUICloseDialogButton ...tripsUIRemoveItemFromTripButton ...tripsUIUpdateTripItemTripButton } layout }  fragment tripsUIRemoveItemFromTripDialog on TripsUIRemoveItemFromTripDialog { content dialog { __typename ...tripsUIDialog } footer { __typename ...tripsUIRemoveItemFromTripDialogFooter } primary }  fragment tripsUIUnsaveTrigger on TripsUIUnsaveTrigger { trigger { __typename ...tripsUIFavoriteToggle } dialog { __typename ...tripsUIRemoveItemFromTripDialog } }  fragment tripsItemCardGallery on TripsUIItemCardMediaGalleryImage { image { __typename ...image } action { __typename ...tripsUIItemCardMediaGalleryImageAction } galleryButton { __typename ...tripsItemCardGalleryButton } identifier badge { __typename ...egdsStandardBadge } unsaveTrigger { __typename ...tripsUIUnsaveTrigger } }  fragment tripsUICarousel on TripsUICarousel { analytics { __typename ...tripsUIClickstreamAnalytics } nextButton { accessibility analytics { __typename ...tripsUIClickstreamAnalytics } } prevButton { accessibility analytics { __typename ...tripsUIClickstreamAnalytics } } accessibilityHeader }  fragment tripsUILinkAction on TripsUILinkAction { accessibility analytics { __typename ...tripsUIClickstreamAnalytics } resource { __typename ...uri } target }  fragment tripsItemCardMediaGalleryImageCarousel on TripsUIItemCardMediaGalleryImageCarousel { carousel { __typename ...tripsUICarousel } items { __typename ...image } imageGalleryButton: galleryButton { __typename ...tripsItemCardGalleryButton } badge { __typename ...egdsStandardBadge } unsaveTrigger { __typename ...tripsUIUnsaveTrigger } action { __typename ...tripsUILinkAction ...tripsUIItemCardMediaGalleryImageAction } identifier }  fragment tripsItemCardMedia on TripsItemCardMedia { __typename ...image ...tripsItemCardGallery ...tripsItemCardMediaGalleryImageCarousel }  fragment tripsUIDatePickerAnalytics on TripsUIDatePickerAnalytics { closeAnalytics { __typename ...clientSideAnalytics } nextPageAnalytics { __typename ...clientSideAnalytics } previousPageAnalytics { __typename ...clientSideAnalytics } submitAnalytics { __typename ...clientSideAnalytics } }  fragment date on Date { day month year }  fragment tripsUIUpdateTripItemDatesPrimer on TripsUIUpdateTripItemDatesPrimer { itemIds tripId }  fragment tripsUIDatePickerAttributes on TripsUIDatePickerAttributes { analytics { __typename ...tripsUIDatePickerAnalytics } buttonText daysBookableInAdvance endDate { __typename ...date } footerText itemType maxDateRange midnightBookingOffset minDateRange productId singleDateSelect startDate { __typename ...date } updateItemDatesPrimer { __typename ...tripsUIUpdateTripItemDatesPrimer } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment uiGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...iconFragment } }  fragment tripsUIMenuItem on TripsUIMenuItem { accessibility title graphic { __typename ...uiGraphicFragment } }  fragment tripsUIItemCardMenuItemChangeDates on TripsUIItemCardMenuItemChangeDates { analytics { __typename ...clientSideAnalytics } datePickerAttributes { __typename ...tripsUIDatePickerAttributes } item { __typename ...tripsUIMenuItem } }  fragment tripsUIPrimaryButton on TripsUIPrimaryButton { __typename ...tripsUIButton }  fragment tripsUICreateTripPrimer on TripsUICreateTripPrimer { itemId operationType tripContext { __typename ...tripsUITripContext } }  fragment tripsUICreateTripAndSaveItemSaveButton on TripsUICreateTripAndSaveItemSaveButton { button { __typename ...tripsUIPrimaryButton } createTripPrimer { __typename ...tripsUICreateTripPrimer } }  fragment tripsUICreateTripSaveButton on TripsUICreateTripSaveButton { button { __typename ...tripsUIPrimaryButton } }  fragment tripsUICreateTripFormSheetSaveButton on TripsUICreateTripFormSheetSaveButton { __typename ...tripsUICreateTripAndSaveItemSaveButton ...tripsUICreateTripSaveButton }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment }  fragment egdsTextInputFieldFragment on EGDSTextInputField { autofill egdsElementId errorMessage instructions label leftIcon { __typename ...icon } placeholder readOnly required rightIcon { __typename ...icon } validations { __typename ...egdsInputValidation } value }  fragment tripsUICreateTripFormSheet on TripsUICreateTripFormSheet { primary secondaries submitButton { __typename ...tripsUICreateTripFormSheetSaveButton } toolbar { __typename ...tripsUISheetToolbar } tripNameInput { __typename ...egdsTextInputFieldFragment } }  fragment tripsUISheetToolbarCreateTripButtonAction on TripsUISheetToolbarCreateTripFormAction { sheet { __typename ...tripsUICreateTripFormSheet } }  fragment tripsUISheetToolbarCreateTripButton on TripsUISheetToolbarCreateTripButton { action { __typename ...tripsUISheetToolbarCreateTripButtonAction } button { __typename ...tripsUITertiaryButton } }  fragment tripsUITripPlanningSheetToolbar on TripsUITripPlanningSheetToolbar { createTripButton { __typename ...tripsUISheetToolbarCreateTripButton } toolbar { __typename ...tripsUISheetToolbar } }  fragment tripsUITripItemContext on TripsUITripItemContext { itemId tripId operationType }  fragment tripsUITripPlanningPrimer on TripsUITripPlanningPrimer { tripsUITripItemContext { __typename ...tripsUITripItemContext } }  fragment tripsUITripPlanningSheet on TripsUITripPlanningSheet { toolbar { __typename ...tripsUITripPlanningSheetToolbar } tripPlanningPrimer { __typename ...tripsUITripPlanningPrimer } }  fragment tripsUIMoveConnectedItemButton on TripsUIMoveConnectedItemButton { button { __typename ...tripsUIButton } planningSheet { __typename ...tripsUITripPlanningSheet } }  fragment tripsUIMoveConnectedItemDialogFooter on TripsUIMoveConnectedItemDialogFooter { buttons { __typename ...tripsUICloseDialogButton ...tripsUIMoveConnectedItemButton } layout }  fragment tripsUIMoveConnectedItemDialog on TripsUIMoveConnectedItemDialog { content dialog { __typename ...tripsUIDialog } footerButtons { __typename ...tripsUIMoveConnectedItemDialogFooter } }  fragment tripsUIItemCardMenuItemMoveConnectedItem on TripsUIItemCardMenuItemMoveConnectedItem { analytics { __typename ...clientSideAnalytics } dialog { __typename ...tripsUIMoveConnectedItemDialog } item { __typename ...tripsUIMenuItem } }  fragment tripsUIUpdateItemPriceAlertsStatePrimer on TripsUIUpdateItemPriceAlertsStatePrimer { alertEnabled itemId subscriptionId tripId }  fragment tripsUIItemCardMenuItemPriceAlerts on TripsUIItemCardMenuItemPriceAlerts { analytics { __typename ...clientSideAnalytics } item { __typename ...tripsUIMenuItem } updateStatePrimer { __typename ...tripsUIUpdateItemPriceAlertsStatePrimer } }  fragment tripsUIItemCardMenuItemRemoveItemFromTrip on TripsUIItemCardMenuItemRemoveItemFromTrip { analytics { __typename ...clientSideAnalytics } dialog { __typename ...tripsUIRemoveItemFromTripDialog } item { __typename ...tripsUIMenuItem } }  fragment dateRange on DateRange { end { __typename ...date } start { __typename ...date } }  fragment tripsUISaveActivityAttributes on TripsSaveActivityAttributes { dateRange { __typename ...dateRange } regionId }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment tripsUISaveCarOfferAttributes on TripsSaveCarOfferAttributes { categoryCode fuelAcCode offerToken searchCriteria { __typename ... on PrimaryCarCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } } transmissionDriveCode typeCode vendorCode }  fragment flightsJourneyCriteria on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferences on FlightsSearchPreferences { advancedFilters airline cabinClass }  fragment primaryFlightCriteria on PrimaryFlightCriteria { journeyCriterias { __typename ...flightsJourneyCriteria } searchPreferences { __typename ...flightsSearchPreferences } travelers { age type } tripType }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment flightSearchCriteria on FlightSearchCriteria { primary { __typename ...primaryFlightCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment tripsUISaveFlightSearchAttributes on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } }  fragment tripsUISavePackageAttributes on TripsSavePackageAttributes { packageOfferId sessionId }  fragment propertyRoom on PropertyRoom { childAges numberOfAdults }  fragment tripsUISaveStayAttributes on TripsSaveStayAttributes { checkInDate { __typename ...date } checkoutDate { __typename ...date } regionId roomConfiguration { __typename ...propertyRoom } }  fragment tripsSaveItemAttributes on TripsSaveItemAttributes { __typename ...tripsUISaveActivityAttributes ...tripsUISaveCarOfferAttributes ...tripsUISaveFlightSearchAttributes ...tripsUISavePackageAttributes ...tripsUISaveStayAttributes }  fragment tripsUIPlannedTripsPrimer on TripsUIPlannedTripsPrimer { attributes { __typename ...tripsSaveItemAttributes } itemId pageLocation }  fragment tripsUIItemCardMenuItemSaveToTrip on TripsUIItemCardMenuItemSaveToTrip { analytics { __typename ...clientSideAnalytics } item { __typename ...tripsUIMenuItem } plannedTripsPrimer { __typename ...tripsUIPlannedTripsPrimer } }  fragment tripsUIItemCardMenuItemUpdateTrip on TripsUIItemCardMenuItemUpdateTrip { analytics { __typename ...clientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } item { __typename ...tripsUIMenuItem } planningSheet { __typename ...tripsUITripPlanningSheet } }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment openEmailAppAction on TripsUIOpenEmailAppAction { analytics { __typename ...clientSideAnalytics } }  fragment tripsUIToast on TripsUIToast { text actionText action { __typename ...uiLinkAction ...openEmailAppAction } analytics { __typename ...clientSideImpressionEventAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsSelectPackagePrimer on TripsUISelectPackagePrimer { sessionId packageOfferId errorToast { __typename ...tripsUIToast } }  fragment tripsUIItemCardMenuViewPackage on TripsUIItemCardMenuViewPackage { analytics { __typename ...clientSideAnalytics } item { __typename ...tripsUIMenuItem } primer { __typename ...tripsSelectPackagePrimer } }  fragment tripsUIMenuItemLink on TripsUIMenuItemLink { item { __typename ...tripsUIMenuItem } action { __typename ...uiLinkAction } linkAction { __typename ...tripsUILinkAction } }  fragment tripsUIItemCardMenuItem on TripsUIItemCardMenuItem { __typename ...tripsUIItemCardMenuItemChangeDates ...tripsUIItemCardMenuItemMoveConnectedItem ...tripsUIItemCardMenuItemPriceAlerts ...tripsUIItemCardMenuItemRemoveItemFromTrip ...tripsUIItemCardMenuItemSaveToTrip ...tripsUIItemCardMenuItemUpdateTrip ...tripsUIItemCardMenuViewPackage ...tripsUIMenuItemLink }  fragment tripsUIGraphicTrigger on TripsUIGraphicTrigger { analytics { __typename ...clientSideAnalytics } graphic { __typename ...uiGraphicFragment } graphTriggerClickstreamAnalytics: clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIMenuTrigger on TripsUIMenuTrigger { __typename ...tripsUIGraphicTrigger ...tripsUITertiaryButton }  fragment tripsUIMenu on TripsUIMenu { trigger { __typename ...tripsUIMenuTrigger } }  fragment tripsUIItemCardMenu on TripsUIItemCardMenu { items { __typename ...tripsUIItemCardMenuItem } menu { __typename ...tripsUIMenu } }  fragment tripsUICanceledItemCard on TripsUICanceledItemCard { accessibility analytics { __typename ...clientSideImpressionEventAnalytics } badge { __typename ...egdsStandardBadge } logo { __typename ...image } enrichedSecondaries { __typename ...tripsUIEnrichedSecondary } media { __typename ...tripsItemCardMedia } menu { __typename ...tripsUIItemCardMenu } primary identifier cancelledCardAction: cardAction { __typename ...uiLinkAction } }  fragment tripsUIInviteToTripSheetPrimer on TripsUIInviteToTripSheetPrimer { tripId }  fragment tripsUIOpenInviteToTripSheetAction on TripsUIOpenInviteToTripSheetAction { clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } primer { __typename ...tripsUIInviteToTripSheetPrimer } }  fragment tripsUIFloatingButtonAction on TripsUIFloatingButtonAction { __typename ...tripsUIOpenInviteToTripSheetAction }  fragment tripsFloatingButton on TripsUIFloatingButton { accessibility disabled primary icon { __typename ...icon } }  fragment tripsUITripListCardFloatingActionButton on TripsUITripListCardFloatingActionButton { action { __typename ...tripsUIFloatingButtonAction } button { __typename ...tripsFloatingButton } }  fragment tripsUITripListFullBleedImageCard on TripsUITripListFullBleedImageCard { accessibilityText: accessibility primaryText: primary background { __typename ...image } badge { __typename ...egdsStandardBadge } cardAction { __typename ...tripsUILinkAction } enrichedSecondariesText: enrichedSecondaries { __typename ...tripsUIEnrichedSecondary } floatingButtons { __typename ...tripsUITripListCardFloatingActionButton } impressionAnalytics { __typename ...tripsUIClickstreamAnalytics } productTypes { __typename ...egdsStandardBadge } }  fragment tripsUITripListCard on TripsUITripListCard { __typename ...tripsUICanceledItemCard ...tripsUITripListFullBleedImageCard }  fragment tripsUITripListSection on TripsUITripListSection { primary cards { __typename ...tripsUITripListCard } }  fragment tripListSuccessResponse on TripsUITripListSuccessResponse { linkAction: action { __typename ...tripsUILinkActionButton } analytics { __typename ...tripsUIClickstreamAnalytics } sections { __typename ...tripsUITripListSection } }  fragment tripsTripListEmptyState on TripsUITripListEmptyState { action { __typename ...tripsUILinkActionButton } analytics { __typename ...tripsUIClickstreamAnalytics } graphic { __typename ...UIGraphicFragment } primary secondaries }  fragment tripListResponse on TripsUITripListResponse { __typename ...tripListSuccessResponse ...tripsTripListEmptyState }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripListQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lha0/a$b;", "Lma/y0$a;", "Lha0/a$c;", "tripList", "<init>", "(Lha0/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lha0/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lha0/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ha0.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TripList tripList;

        public Data(TripList tripList) {
            this.tripList = tripList;
        }

        /* renamed from: a, reason: from getter */
        public final TripList getTripList() {
            return this.tripList;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripList, ((Data) other).tripList);
        }

        public int hashCode() {
            TripList tripList = this.tripList;
            if (tripList == null) {
                return 0;
            }
            return tripList.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripList=" + this.tripList + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripListQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lha0/a$c;", "", "", "__typename", "Lja0/a;", "tripListResponse", "<init>", "(Ljava/lang/String;Lja0/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lja0/a;", "()Lja0/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ha0.a$c, reason: from toString */
    public static final /* data */ class TripList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripListResponse tripListResponse;

        public TripList(@NotNull String __typename, @NotNull TripListResponse tripListResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripListResponse, "tripListResponse");
            this.__typename = __typename;
            this.tripListResponse = tripListResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripListResponse getTripListResponse() {
            return this.tripListResponse;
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
            if (!(other instanceof TripList)) {
                return false;
            }
            TripList tripList = (TripList) other;
            return Intrinsics.m123810e(this.__typename, tripList.__typename) && Intrinsics.m123810e(this.tripListResponse, tripList.tripListResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripListResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripList(__typename=" + this.__typename + ", tripListResponse=" + this.tripListResponse + ")";
        }
    }

    public SharedUIAndroid_TripListQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<TripsUITripListPaginationInput> pagination, @NotNull String tripType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        Intrinsics.checkNotNullParameter(tripType, "tripType");
        this.context = context;
        this.pagination = pagination;
        this.tripType = tripType;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C33945a.f128755a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<TripsUITripListPaginationInput> m94049b() {
        return this.pagination;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTripType() {
        return this.tripType;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m94051a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripListQuery)) {
            return false;
        }
        SharedUIAndroid_TripListQuery sharedUIAndroid_TripListQuery = (SharedUIAndroid_TripListQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_TripListQuery.context) && Intrinsics.m123810e(this.pagination, sharedUIAndroid_TripListQuery.pagination) && Intrinsics.m123810e(this.tripType, sharedUIAndroid_TripListQuery.tripType);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.pagination.hashCode()) * 31) + this.tripType.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "93a03d132ece708c715561a79abfcfe6449a2a3b61970bfa70af9549b158f512";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripListQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C43331a.f173298a.m136728a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C33947c.f128761a.m101026a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripListQuery(context=" + this.context + ", pagination=" + this.pagination + ", tripType=" + this.tripType + ")";
    }
}
