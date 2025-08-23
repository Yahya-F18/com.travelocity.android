package s90;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import ga0.C29199a;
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
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import t50.TripsUIItemsEmptyState;
import t90.C71925a;
import t90.C71927c;
import u90.TripsUIItineraryFailureResponse;
import u90.TripsUIItineraryLoadingResponse;
import u90.TripsUIItinerarySuccessResponse;

/* compiled from: SharedUIAndroid_TripItineraryQuery.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003+-(BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n0\u0007¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b \u0010\u000fJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u000fR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R%\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b/\u0010.\u001a\u0004\b+\u00100¨\u00062"}, m122960d2 = {"Ls90/a;", "Lma/y0;", "Ls90/a$b;", "Lmd0/u40;", "context", "", "tripId", "Lma/w0;", "", "isRecommendationsEnabled", "", C20314k.a.f69535g, "<init>", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "d", "()Lma/w0;", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s90.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripItineraryQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f272328f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> isRecommendationsEnabled;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> tags;

    /* compiled from: SharedUIAndroid_TripItineraryQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ls90/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s90.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m213708a() {
            return "query SharedUIAndroid_TripItineraryQuery($context: ContextInput!, $tripId: String!, $isRecommendationsEnabled: Boolean, $tags: [String!]) { tripItinerary(context: $context, tripId: $tripId, isRecommendationsEnabled: $isRecommendationsEnabled, tags: $tags) { __typename ...tripsUIItemsEmptyState ...tripsUIItinerarySuccessResponse ...tripsUIItineraryFailureResponse ...tripsUIItineraryLoadingResponse } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment icon on Icon { id description size token theme title spotLight }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment uiGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...iconFragment } }  fragment tripsUIItemsEmptyState on TripsUIItemsEmptyState { impressionAnalytics: analytics { __typename ...clientSideImpressionEventAnalytics } button { __typename ...tripsUIButton } buttonAction { __typename ...uiLinkAction } graphic { __typename ...uiGraphicFragment } primary secondaries }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment tripsUIBadgeText on TripsUIBadgeText { accessibility badge { __typename ...egdsStandardBadge } text }  fragment tripsTruncatedText on TripsUITruncatedText { accessibility truncatedTextGraphic: graphic { __typename ...UIGraphicFragment } text }  fragment enrichedSecondaryGroupText on TripsUIEnrichedSecondaryGroupText { __typename ...egdsGraphicText ...egdsPlainText ...tripsTruncatedText }  fragment enrichedSecondaryGroup on TripsUIEnrichedSecondaryGroup { groupAccessibility: accessibility secondaries { __typename ...enrichedSecondaryGroupText } }  fragment tripsUIEnrichedSecondary on TripsUIEnrichedSecondary { __typename ...egdsGraphicText ...egdsPlainText ...tripsUIBadgeText ...tripsTruncatedText ...enrichedSecondaryGroup }  fragment tripsUIMenuItem on TripsUIMenuItem { accessibility title graphic { __typename ...uiGraphicFragment } }  fragment refreshItineraryItem on TripsUIItemCardMenuItemRefreshItineraryItem { analytics { __typename ...clientSideAnalytics } item { __typename ...tripsUIMenuItem } primer { itineraryId itineraryItemId } }  fragment removeItineraryItem on TripsUIItemCardMenuItemRemoveItemFromItinerary { analytics { __typename ...clientSideAnalytics } item { __typename ...tripsUIMenuItem } primer { itineraryId itineraryItemId } }  fragment tripsUITripContext on TripsUITripContext { fromTripId toTripId }  fragment tripsUIUpdateTripItemTripPrimer on TripsUIUpdateTripItemTripPrimer { itemId operationType tripContext { __typename ...tripsUITripContext } }  fragment unSaveItemFromItinerary on TripsUIItemCardMenuItemUnSaveItemFromItinerary { analytics { __typename ...clientSideAnalytics } item { __typename ...tripsUIMenuItem } primer { __typename ...tripsUIUpdateTripItemTripPrimer } }  fragment tripsUINotePrimer on TripsUINotePrimer { date noteId tripId }  fragment tripsUISheetToolbar on TripsUISheetToolbar { title closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUINoteSheet on TripsUINoteSheet { primer { __typename ...tripsUINotePrimer } toolbar { __typename ...tripsUISheetToolbar } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIItemCardMenuItemEditNote on TripsUIItemCardMenuItemEditNote { clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } item { __typename ...tripsUIMenuItem } sheet { __typename ...tripsUINoteSheet } }  fragment tripsUIDialog on TripsUIDialog { analytics { __typename ...clientSideImpressionEventAnalytics } accessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } impressionClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUICloseDialogButton on TripsUICloseDialogButton { button { __typename ...tripsUIButton } }  fragment tripsUIPrimaryButton on TripsUIPrimaryButton { __typename ...tripsUIButton }  fragment openEmailAppAction on TripsUIOpenEmailAppAction { analytics { __typename ...clientSideAnalytics } }  fragment tripsUIToast on TripsUIToast { text actionText action { __typename ...uiLinkAction ...openEmailAppAction } analytics { __typename ...clientSideImpressionEventAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment deleteNotePrimer on TripsUIDeleteNotePrimer { noteId }  fragment tripsUIDeleteNoteDialogSubmitButton on TripsUIDeleteNoteDialogSubmitButton { button { __typename ...tripsUIPrimaryButton } errorToast { __typename ...tripsUIToast } primer { __typename ...deleteNotePrimer } }  fragment deleteNoteDialogFooterButton on TripsUIDeleteNoteDialogFooterButton { __typename ...tripsUICloseDialogButton ...tripsUIDeleteNoteDialogSubmitButton }  fragment TripsUIDeleteNoteDialog on TripsUIDeleteNoteDialog { content dialog { __typename ...tripsUIDialog } footerButtons { __typename ...deleteNoteDialogFooterButton } }  fragment deleteItineraryNote on TripsUIItemCardMenuItemDeleteNote { clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } dialog { __typename ...TripsUIDeleteNoteDialog } item { __typename ...tripsUIMenuItem } }  fragment tripsUIGraphicTrigger on TripsUIGraphicTrigger { analytics { __typename ...clientSideAnalytics } graphic { __typename ...uiGraphicFragment } graphTriggerClickstreamAnalytics: clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUITertiaryButton on TripsUITertiaryButton { __typename ...tripsUIButton }  fragment tripsUIMenuTrigger on TripsUIMenuTrigger { __typename ...tripsUIGraphicTrigger ...tripsUITertiaryButton }  fragment tripsUIMenu on TripsUIMenu { trigger { __typename ...tripsUIMenuTrigger } }  fragment tripsUIItineraryCardMenu on TripsUIItineraryCardMenu { items { __typename ...refreshItineraryItem ...removeItineraryItem ...unSaveItemFromItinerary ...tripsUIItemCardMenuItemEditNote ...deleteItineraryNote } menu { __typename ...tripsUIMenu } }  fragment tripsUILinkAction on TripsUILinkAction { accessibility analytics { __typename ...tripsUIClickstreamAnalytics } resource { __typename ...uri } target }  fragment tripsBookedItemCardAction on TripsUIBookedItemCardAction { __typename ...uiLinkAction ...tripsUILinkAction }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment imageGallerySheetToolbar on TripsUIImageGallerySheetToolbar { title closeText closeAccessibility closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } gridViewButton { __typename ...tripsUITertiaryButton } listViewButton { __typename ...tripsUITertiaryButton } }  fragment imageGalleryPrimer on TripsUIImageGalleryPrimer { tripId itemId }  fragment tripsItemCardGallerySheet on TripsUIItemCardMediaGallerySheet { galleryToolbar { __typename ...imageGallerySheetToolbar } initialLayout primer { __typename ...imageGalleryPrimer } toolbar { __typename ...tripsUISheetToolbar } }  fragment tripsUIItemCardMediaGalleryImageAction on TripsUIItemCardMediaGalleryImageAction { clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } sheet { __typename ...tripsItemCardGallerySheet } }  fragment tripsItemCardGalleryButton on TripsUIItemCardMediaGalleryButton { clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } icon { __typename ...icon } sheet { __typename ...tripsItemCardGallerySheet } text { __typename ...egdsPlainText } }  fragment tripsUIFavoriteToggle on TripsUIFavoriteToggle { isSelected analytics { __typename ...clientSideAnalytics } selectedAccessibilityLabel unselectedAccessibilityLabel }  fragment tripsUIRemoveItemFromTripPrimer on TripsUIRemoveItemFromTripPrimer { itemId tripId }  fragment tripsUIRemoveItemFromTripButton on TripsUIRemoveItemFromTripButton { button { __typename ...tripsUIButton } primer { __typename ...tripsUIRemoveItemFromTripPrimer } }  fragment tripsUIUpdateTripItemTripButton on TripsUIUpdateTripItemTripButton { button { __typename ...tripsUIButton } primer { __typename ...tripsUIUpdateTripItemTripPrimer } }  fragment tripsUIRemoveItemFromTripDialogFooter on TripsUIRemoveItemFromTripDialogFooter { buttons { __typename ...tripsUICloseDialogButton ...tripsUIRemoveItemFromTripButton ...tripsUIUpdateTripItemTripButton } layout }  fragment tripsUIRemoveItemFromTripDialog on TripsUIRemoveItemFromTripDialog { content dialog { __typename ...tripsUIDialog } footer { __typename ...tripsUIRemoveItemFromTripDialogFooter } primary }  fragment tripsUIUnsaveTrigger on TripsUIUnsaveTrigger { trigger { __typename ...tripsUIFavoriteToggle } dialog { __typename ...tripsUIRemoveItemFromTripDialog } }  fragment tripsItemCardGallery on TripsUIItemCardMediaGalleryImage { image { __typename ...image } action { __typename ...tripsUIItemCardMediaGalleryImageAction } galleryButton { __typename ...tripsItemCardGalleryButton } identifier badge { __typename ...egdsStandardBadge } unsaveTrigger { __typename ...tripsUIUnsaveTrigger } }  fragment tripsUICarousel on TripsUICarousel { analytics { __typename ...tripsUIClickstreamAnalytics } nextButton { accessibility analytics { __typename ...tripsUIClickstreamAnalytics } } prevButton { accessibility analytics { __typename ...tripsUIClickstreamAnalytics } } accessibilityHeader }  fragment tripsItemCardMediaGalleryImageCarousel on TripsUIItemCardMediaGalleryImageCarousel { carousel { __typename ...tripsUICarousel } items { __typename ...image } imageGalleryButton: galleryButton { __typename ...tripsItemCardGalleryButton } badge { __typename ...egdsStandardBadge } unsaveTrigger { __typename ...tripsUIUnsaveTrigger } action { __typename ...tripsUILinkAction ...tripsUIItemCardMediaGalleryImageAction } identifier }  fragment tripsItemCardMedia on TripsItemCardMedia { __typename ...image ...tripsItemCardGallery ...tripsItemCardMediaGalleryImageCarousel }  fragment tripsUIDatePickerAnalytics on TripsUIDatePickerAnalytics { closeAnalytics { __typename ...clientSideAnalytics } nextPageAnalytics { __typename ...clientSideAnalytics } previousPageAnalytics { __typename ...clientSideAnalytics } submitAnalytics { __typename ...clientSideAnalytics } }  fragment date on Date { day month year }  fragment tripsUIUpdateTripItemDatesPrimer on TripsUIUpdateTripItemDatesPrimer { itemIds tripId }  fragment tripsUIDatePickerAttributes on TripsUIDatePickerAttributes { analytics { __typename ...tripsUIDatePickerAnalytics } buttonText daysBookableInAdvance endDate { __typename ...date } footerText itemType maxDateRange midnightBookingOffset minDateRange productId singleDateSelect startDate { __typename ...date } updateItemDatesPrimer { __typename ...tripsUIUpdateTripItemDatesPrimer } }  fragment tripsUIItemCardMenuItemChangeDates on TripsUIItemCardMenuItemChangeDates { analytics { __typename ...clientSideAnalytics } datePickerAttributes { __typename ...tripsUIDatePickerAttributes } item { __typename ...tripsUIMenuItem } }  fragment tripsUICreateTripPrimer on TripsUICreateTripPrimer { itemId operationType tripContext { __typename ...tripsUITripContext } }  fragment tripsUICreateTripAndSaveItemSaveButton on TripsUICreateTripAndSaveItemSaveButton { button { __typename ...tripsUIPrimaryButton } createTripPrimer { __typename ...tripsUICreateTripPrimer } }  fragment tripsUICreateTripSaveButton on TripsUICreateTripSaveButton { button { __typename ...tripsUIPrimaryButton } }  fragment tripsUICreateTripFormSheetSaveButton on TripsUICreateTripFormSheetSaveButton { __typename ...tripsUICreateTripAndSaveItemSaveButton ...tripsUICreateTripSaveButton }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment }  fragment egdsTextInputFieldFragment on EGDSTextInputField { autofill egdsElementId errorMessage instructions label leftIcon { __typename ...icon } placeholder readOnly required rightIcon { __typename ...icon } validations { __typename ...egdsInputValidation } value }  fragment tripsUICreateTripFormSheet on TripsUICreateTripFormSheet { primary secondaries submitButton { __typename ...tripsUICreateTripFormSheetSaveButton } toolbar { __typename ...tripsUISheetToolbar } tripNameInput { __typename ...egdsTextInputFieldFragment } }  fragment tripsUISheetToolbarCreateTripButtonAction on TripsUISheetToolbarCreateTripFormAction { sheet { __typename ...tripsUICreateTripFormSheet } }  fragment tripsUISheetToolbarCreateTripButton on TripsUISheetToolbarCreateTripButton { action { __typename ...tripsUISheetToolbarCreateTripButtonAction } button { __typename ...tripsUITertiaryButton } }  fragment tripsUITripPlanningSheetToolbar on TripsUITripPlanningSheetToolbar { createTripButton { __typename ...tripsUISheetToolbarCreateTripButton } toolbar { __typename ...tripsUISheetToolbar } }  fragment tripsUITripItemContext on TripsUITripItemContext { itemId tripId operationType }  fragment tripsUITripPlanningPrimer on TripsUITripPlanningPrimer { tripsUITripItemContext { __typename ...tripsUITripItemContext } }  fragment tripsUITripPlanningSheet on TripsUITripPlanningSheet { toolbar { __typename ...tripsUITripPlanningSheetToolbar } tripPlanningPrimer { __typename ...tripsUITripPlanningPrimer } }  fragment tripsUIMoveConnectedItemButton on TripsUIMoveConnectedItemButton { button { __typename ...tripsUIButton } planningSheet { __typename ...tripsUITripPlanningSheet } }  fragment tripsUIMoveConnectedItemDialogFooter on TripsUIMoveConnectedItemDialogFooter { buttons { __typename ...tripsUICloseDialogButton ...tripsUIMoveConnectedItemButton } layout }  fragment tripsUIMoveConnectedItemDialog on TripsUIMoveConnectedItemDialog { content dialog { __typename ...tripsUIDialog } footerButtons { __typename ...tripsUIMoveConnectedItemDialogFooter } }  fragment tripsUIItemCardMenuItemMoveConnectedItem on TripsUIItemCardMenuItemMoveConnectedItem { analytics { __typename ...clientSideAnalytics } dialog { __typename ...tripsUIMoveConnectedItemDialog } item { __typename ...tripsUIMenuItem } }  fragment tripsUIUpdateItemPriceAlertsStatePrimer on TripsUIUpdateItemPriceAlertsStatePrimer { alertEnabled itemId subscriptionId tripId }  fragment tripsUIItemCardMenuItemPriceAlerts on TripsUIItemCardMenuItemPriceAlerts { analytics { __typename ...clientSideAnalytics } item { __typename ...tripsUIMenuItem } updateStatePrimer { __typename ...tripsUIUpdateItemPriceAlertsStatePrimer } }  fragment tripsUIItemCardMenuItemRemoveItemFromTrip on TripsUIItemCardMenuItemRemoveItemFromTrip { analytics { __typename ...clientSideAnalytics } dialog { __typename ...tripsUIRemoveItemFromTripDialog } item { __typename ...tripsUIMenuItem } }  fragment dateRange on DateRange { end { __typename ...date } start { __typename ...date } }  fragment tripsUISaveActivityAttributes on TripsSaveActivityAttributes { dateRange { __typename ...dateRange } regionId }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment tripsUISaveCarOfferAttributes on TripsSaveCarOfferAttributes { categoryCode fuelAcCode offerToken searchCriteria { __typename ... on PrimaryCarCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } } transmissionDriveCode typeCode vendorCode }  fragment flightsJourneyCriteria on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferences on FlightsSearchPreferences { advancedFilters airline cabinClass }  fragment primaryFlightCriteria on PrimaryFlightCriteria { journeyCriterias { __typename ...flightsJourneyCriteria } searchPreferences { __typename ...flightsSearchPreferences } travelers { age type } tripType }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment flightSearchCriteria on FlightSearchCriteria { primary { __typename ...primaryFlightCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment tripsUISaveFlightSearchAttributes on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } }  fragment tripsUISavePackageAttributes on TripsSavePackageAttributes { packageOfferId sessionId }  fragment propertyRoom on PropertyRoom { childAges numberOfAdults }  fragment tripsUISaveStayAttributes on TripsSaveStayAttributes { checkInDate { __typename ...date } checkoutDate { __typename ...date } regionId roomConfiguration { __typename ...propertyRoom } }  fragment tripsSaveItemAttributes on TripsSaveItemAttributes { __typename ...tripsUISaveActivityAttributes ...tripsUISaveCarOfferAttributes ...tripsUISaveFlightSearchAttributes ...tripsUISavePackageAttributes ...tripsUISaveStayAttributes }  fragment tripsUIPlannedTripsPrimer on TripsUIPlannedTripsPrimer { attributes { __typename ...tripsSaveItemAttributes } itemId pageLocation }  fragment tripsUIItemCardMenuItemSaveToTrip on TripsUIItemCardMenuItemSaveToTrip { analytics { __typename ...clientSideAnalytics } item { __typename ...tripsUIMenuItem } plannedTripsPrimer { __typename ...tripsUIPlannedTripsPrimer } }  fragment tripsUIItemCardMenuItemUpdateTrip on TripsUIItemCardMenuItemUpdateTrip { analytics { __typename ...clientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } item { __typename ...tripsUIMenuItem } planningSheet { __typename ...tripsUITripPlanningSheet } }  fragment tripsSelectPackagePrimer on TripsUISelectPackagePrimer { sessionId packageOfferId errorToast { __typename ...tripsUIToast } }  fragment tripsUIItemCardMenuViewPackage on TripsUIItemCardMenuViewPackage { analytics { __typename ...clientSideAnalytics } item { __typename ...tripsUIMenuItem } primer { __typename ...tripsSelectPackagePrimer } }  fragment tripsUIMenuItemLink on TripsUIMenuItemLink { item { __typename ...tripsUIMenuItem } action { __typename ...uiLinkAction } linkAction { __typename ...tripsUILinkAction } }  fragment tripsUIItemCardMenuItem on TripsUIItemCardMenuItem { __typename ...tripsUIItemCardMenuItemChangeDates ...tripsUIItemCardMenuItemMoveConnectedItem ...tripsUIItemCardMenuItemPriceAlerts ...tripsUIItemCardMenuItemRemoveItemFromTrip ...tripsUIItemCardMenuItemSaveToTrip ...tripsUIItemCardMenuItemUpdateTrip ...tripsUIItemCardMenuViewPackage ...tripsUIMenuItemLink }  fragment tripsUIItemCardMenu on TripsUIItemCardMenu { items { __typename ...tripsUIItemCardMenuItem } menu { __typename ...tripsUIMenu } }  fragment TripsUIItemCardContextualContentPrimer on TripsUIItemCardContextualContentPrimer { itemId }  fragment tripsUICommentsAndVotesRetryPrimer on TripsUICommentsAndVotesRetryPrimer { itemId tripId }  fragment tripsUICommentsAndVotesRetryButton on TripsUICommentsAndVotesRetryButton { button { __typename ...tripsUIPrimaryButton analytics { __typename ...clientSideAnalytics } } primer { __typename ...tripsUICommentsAndVotesRetryPrimer } }  fragment tripsUICommentsAndVotesFailureResponse on TripsUICommentsAndVotesFailureResponse { primary secondaries retryButton { __typename ...tripsUICommentsAndVotesRetryButton } }  fragment tripsUIItemCardMediaGalleryButton on TripsUIItemCardMediaGalleryButton { analytics { __typename ...clientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } icon { __typename ...icon } identifier sheet { __typename ...tripsItemCardGallerySheet } }  fragment tripsUIItemCardMediaGalleryImage on TripsUIItemCardMediaGalleryImage { action { __typename ...tripsUIItemCardMediaGalleryImageAction } galleryButton { __typename ...tripsUIItemCardMediaGalleryButton } identifier image { __typename ...image } }  fragment tripsUICommentsAndVotesSheetItemReplayCard on TripsUICommentsAndVotesSheetItemReplayCard { impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } media { __typename ...image ...tripsUIItemCardMediaGalleryImage } mediaPosition primary secondaries { __typename ...tripsUIEnrichedSecondary } }  fragment tripsUICommentsAndVotesSheetPrimer on TripsUICommentsAndVotesSheetPrimer { defaultTab itemId tripId }  fragment tripsUIViewPackageAction on TripsUIViewPackageAction { accessibility analytics { __typename ...clientSideAnalytics } primer { __typename ...tripsSelectPackagePrimer } }  fragment tripsUICommentsAndVotesSheetToolbarButton on TripsUICommentsAndVotesSheetToolbarButton { action { __typename ...tripsUIViewPackageAction ...uiLinkAction } icon { __typename ...icon } label }  fragment tripsUICommentsAndVotesSheetToolbar on TripsUICommentsAndVotesSheetToolbar { button { __typename ...tripsUICommentsAndVotesSheetToolbarButton } toolbar { __typename ...tripsUISheetToolbar } }  fragment tripsUICommentsAndVotesSheet on TripsUICommentsAndVotesSheet { fallback { __typename ...tripsUICommentsAndVotesFailureResponse } itemReplayCard { __typename ...tripsUICommentsAndVotesSheetItemReplayCard } primer { __typename ...tripsUICommentsAndVotesSheetPrimer } toolbar { __typename ...tripsUICommentsAndVotesSheetToolbar } }  fragment tripsUIActionCount on TripsUIActionCount { accessibility analytics { __typename ...clientSideAnalytics } count icon { __typename ...icon } id impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } timestamp }  fragment tripsUIItemCardCommentActionCount on TripsUIItemCardCommentActionCount { sheet { __typename ...tripsUICommentsAndVotesSheet } trigger { __typename ...tripsUIActionCount } }  fragment tripsUIAsset on TripsUIAsset { __typename ...icon ... on Illustration { illustrationUrl: url id description egdsElementId } ... on Image { aspectRatio description imageUrl: url thumbnailClickAnalytics { __typename ...clientSideAnalytics } } ... on Mark { __typename description token markUrl: url { __typename ...httpURI } markSize: size } }  fragment tripsUIBookedItemCard on TripsUIBookedItemCard { accessibility bookedCardAction: cardAction { __typename ...tripsBookedItemCardAction } analytics { __typename ...clientSideImpressionEventAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } badge { __typename ...egdsStandardBadge } enrichedSecondaries { __typename ...tripsUIEnrichedSecondary } logo { __typename ...image } media { __typename ...tripsItemCardMedia } mediaPosition menu { __typename ...tripsUIItemCardMenu } contextualCardPrimer { __typename ...TripsUIItemCardContextualContentPrimer } commentsAndVotes { __typename ...tripsUIItemCardCommentActionCount } primary identifier asset { __typename ...tripsUIAsset } }  fragment tripsUISaveTripItemsPrimer on TripsUISaveTripItemsPrimer { tripId itemId startDate { __typename ...date } endDate { __typename ...date } regionId }  fragment tripsUISaveItineraryItem on TripsUISaveItineraryItem { primer { __typename ...tripsUISaveTripItemsPrimer } }  fragment tripsUIUnsaveItineraryItem on TripsUIUnsaveItineraryItem { primer { __typename ...tripsUIUpdateTripItemTripPrimer } }  fragment tripsUIItineraryItemSaveToggle on TripsUIItineraryItemSaveToggle { __typename toggle { __typename ...tripsUIFavoriteToggle } ...tripsUISaveItineraryItem ...tripsUIUnsaveItineraryItem }  fragment tripItemPricePrimer on TripsUIItemPricePrimer { itemId }  fragment tripsUIBookableItineraryItemCard on TripsUIBookableItineraryItemCard { primary accessibility action { __typename ...uiLinkAction } enrichedSecondaries { __typename ...tripsUIEnrichedSecondary } media { __typename ...tripsItemCardMedia } saveToggle { __typename ...tripsUIItineraryItemSaveToggle } itemPricePrimer { __typename ...tripItemPricePrimer } }  fragment tripsUIItineraryItem on TripsUIItineraryItem { itineraryItemId title enrichedSecondaries { __typename ...tripsUIEnrichedSecondary } icon { __typename ...iconFragment } menu { __typename ...tripsUIItineraryCardMenu } card { __typename ...tripsUIBookedItemCard ...tripsUIBookableItineraryItemCard } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripCarousel on TripCarousel { header accessibilityHeader peek analytics { __typename ...clientSideAnalytics } nextButton { accessibility } prevButton { accessibility } }  fragment tripsUISecondaryButton on TripsUISecondaryButton { __typename ...tripsUIButton }  fragment tripsEGDSPlainText on EGDSPlainText { text accessibility }  fragment tripsUIItineraryExploreMoreItem on TripsUIItineraryExploreMoreItem { button { __typename ...tripsUISecondaryButton } graphic { __typename ...uiGraphicFragment } primary buttonAction { __typename ...uiLinkAction } secondaryTexts { __typename ...tripsEGDSPlainText } }  fragment tripsViewPackageAction on TripsUIViewPackageAction { accessibility analytics { __typename ...clientSideAnalytics } primer { __typename ...tripsSelectPackagePrimer } }  fragment tripsPlannedItemCardAction on TripsUIPlannedItemCardAction { __typename ...uiLinkAction ...tripsViewPackageAction }  fragment tripsUIRatingText on TripsUIRatingText { accessibility primary secondary }  fragment tripsUIItinerarySavedItemSecondary on TripsUIItinerarySavedItemSecondary { __typename ...egdsGraphicText ...egdsPlainText ...image ...tripsUIRatingText ...tripsTruncatedText }  fragment tripsUITripScheduleTripItemPrimer on TripsUITripScheduleTripItemPrimer { tripId itemId scheduleDate: date }  fragment tripsUITripScheduleItineraryItemPrimer on TripsUITripScheduleItineraryItemPrimer { itineraryId itineraryItemId scheduleDate: date }  fragment tripsUITripScheduleItemPrimer on TripsUITripScheduleItemPrimer { __typename ...tripsUITripScheduleTripItemPrimer ...tripsUITripScheduleItineraryItemPrimer }  fragment tripsUIScheduleItemSheet on TripsUIScheduleItemSheet { toolbar { __typename ...tripsUISheetToolbar } primer { __typename ...tripsUITripScheduleItemPrimer } }  fragment tripsUIScheduleItemTrigger on TripsUIScheduleItemTrigger { button { __typename ...tripsUIButton } sheet { __typename ...tripsUIScheduleItemSheet } }  fragment tripsUIItinerarySavedItemTrigger on TripsUIItinerarySavedItemTrigger { __typename ...tripsUIUnsaveTrigger ...tripsUIScheduleItemTrigger }  fragment tripsUIItinerarySavedItem on TripsUIItinerarySavedItem { accessibility cardAction { __typename ...tripsPlannedItemCardAction } image { __typename ...image } pricePrimer { __typename ...tripItemPricePrimer } primary secondaries { __typename ...tripsUIItinerarySavedItemSecondary } trigger { __typename ...tripsUIItinerarySavedItemTrigger } unsaveTrigger { __typename ...tripsUIUnsaveTrigger } }  fragment tripsUIItineraryCarouselItem on TripsUIItineraryCarouselItem { __typename identifier ...tripsUIItineraryExploreMoreItem ...tripsUIItinerarySavedItem }  fragment tripsUIItineraryCarousel on TripsUIItineraryCarousel { carousel { __typename ...tripCarousel } identifier items { __typename ...tripsUIItineraryCarouselItem } }  fragment tripsUIItineraryExpandoContent on TripsUIItineraryExpandoContent { __typename ...tripsUIItineraryCarousel }  fragment egdsExpando on EGDSExpando { collapsedLabel expanded expandedLabel collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } }  fragment tripsUIGraphicExpando on TripsUIGraphicExpando { expando { __typename ...egdsExpando } graphic { __typename ...uiGraphicFragment } }  fragment tripsUIItineraryExpandoSectionItem on TripsUIItineraryExpandoSectionItem { content { __typename ...tripsUIItineraryExpandoContent } expando { __typename ...tripsUIGraphicExpando } }  fragment tripsUIRestaurantRecommendationsPrimer on TripsUIRestaurantRecommendationsPrimer { filters tripId externalType }  fragment tripsUIItineraryExternalRestaurantRecommendationItem on TripsUIItineraryExternalRestaurantRecommendationItem { analytics { __typename ...clientSideImpressionEventAnalytics } identifier loadingText primer { __typename ...tripsUIRestaurantRecommendationsPrimer } }  fragment tripsUIItineraryActionButtonAction on TripsUIItineraryActionButtonAction { __typename ...tripsUINoteSheet ...tripsUIScheduleItemSheet }  fragment tripsUIItineraryActionButton on TripsUIItineraryActionButton { action { __typename ...tripsUIItineraryActionButtonAction } button { __typename ...tripsUIButton } }  fragment tripsUIItineraryActionButtonItem on TripsUIItineraryActionButtonItem { buttons { __typename ...tripsUIItineraryActionButton } icon { __typename ...icon } identifier }  fragment tripsUIExpandoCard on TripsUIExpandoCard { collapseAnalytics { __typename ...tripsUIClickstreamAnalytics } collapsedLabel expandAnalytics { __typename ...tripsUIClickstreamAnalytics } expandedLabel expanded subtitle triggerPosition headingGraphic { __typename ...UIGraphicFragment } }  fragment tripsUIExternalAISearchPrimer on TripsUIExternalAISearchPrimer { tripId }  fragment tripsUIItineraryExternalRecommendationExpandoItem on TripsUIItineraryExternalRecommendationExpandoItem { expando { __typename ...tripsUIExpandoCard } externalAISearchPrimer { __typename ...tripsUIExternalAISearchPrimer } externalRecommendationsPrimer { __typename ...tripsUIRestaurantRecommendationsPrimer } identifier loadingClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } loadingText }  fragment tripsUIItinerarySectionItem on TripsUIItinerarySectionItem { __typename identifier ...tripsUIItineraryItem ...tripsUIItineraryExpandoSectionItem ...tripsUIItineraryExternalRestaurantRecommendationItem ...tripsUIItineraryActionButtonItem ...tripsUIItineraryExternalRecommendationExpandoItem }  fragment tripsUIItinerarySection on TripsUIItinerarySection { content heading headingAccessibilityText sectionItems { __typename ...tripsUIItinerarySectionItem } }  fragment egdsBasicPillFragment on EGDSBasicPill { __typename accessibility disabled icon { __typename ...iconFragment } id name primary selectAnalytics { __typename ... on ClientSideAnalytics { linkName referrerId eventType } } deselectAnalytics { __typename ... on ClientSideAnalytics { linkName referrerId eventType } } selected selectedText value }  fragment tripsUICreateTripItineraryTemplatePrimer on TripsUICreateTripItineraryTemplatePrimer { tripId pollingInterval }  fragment tripsUIItineraryBuilderPreferencesSubmitButton on TripsUIItineraryBuilderPreferencesSubmitButton { button { __typename ...tripsUIPrimaryButton } primer { __typename ...tripsUICreateTripItineraryTemplatePrimer } errorToast { __typename ...tripsUIToast } }  fragment egdsTextAreaInputField on EGDSTextAreaInputField { isDisabled: disabled egdsElementId errorMessage instructions label leftIcon { __typename ...icon } minRows maxRows placeholder readOnly required rightIcon { __typename ...icon } value validations { __typename ...egdsInputValidation } }  fragment tripsUIItineraryBuilderPreferencesTextArea on TripsUIItineraryBuilderPreferencesTextArea { analytics { __typename ...clientSideAnalytics } description textArea { __typename ...egdsTextAreaInputField } }  fragment tripsUIItineraryBuilderPreferencesSheetToolbar on TripsUIItineraryBuilderPreferencesSheetToolbar { action { __typename ...tripsUISheetToolbar } clearButton { __typename ...tripsUITertiaryButton } }  fragment tripsUIItineraryBuilderPreferencesSheet on TripsUIItineraryBuilderPreferencesSheet { graphic { __typename ...UIGraphicFragment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } preferences { __typename ...egdsBasicPillFragment } primary secondaries submitButton { __typename ...tripsUIItineraryBuilderPreferencesSubmitButton } textArea { __typename ...tripsUIItineraryBuilderPreferencesTextArea } toolbar { __typename ...tripsUIItineraryBuilderPreferencesSheetToolbar } }  fragment egdsStandardSwitch on EGDSStandardSwitch { id enabled checked checkedLabel uncheckedLabel checkedDescription uncheckedDescription checkedAccessibilityLabel uncheckedAccessibilityLabel checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment tripsUIItineraryBuilderPreferencesSelectionAction on TripsUIItineraryBuilderPreferencesSelectionAction { sheet { __typename ...tripsUIItineraryBuilderPreferencesSheet } switch { __typename ...egdsStandardSwitch } }  fragment tripsUIItineraryBuilderPreferencesAction on TripsUIItineraryBuilderPreferencesAction { __typename ...tripsUIItineraryBuilderPreferencesSelectionAction }  fragment tripsUIItineraryBuilderPreferencesReplayAction on TripsUIItineraryBuilderPreferencesReplayAction { button { __typename ...tripsUITertiaryButton } sheet { __typename ...tripsUIItineraryBuilderPreferencesSheet } }  fragment tripsUIItineraryBuilderPreferencesReplay on TripsUIItineraryBuilderPreferencesReplay { action { __typename ...tripsUIItineraryBuilderPreferencesReplayAction } badges { __typename ...egdsStandardBadge } }  fragment tripsUIItineraryBuilderPreferencesCard on TripsUIItineraryBuilderPreferencesCard { action { __typename ...tripsUIItineraryBuilderPreferencesAction } content graphic { __typename ...UIGraphicFragment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } replay { __typename ...tripsUIItineraryBuilderPreferencesReplay } }  fragment tripsUIItineraryAIRecommendationsActionSwitch on TripsUIItineraryAIRecommendationsActionSwitch { switch { __typename ...egdsStandardSwitch } primer { __typename ...tripsUICreateTripItineraryTemplatePrimer } errorToast { __typename ...tripsUIToast } }  fragment tripsUIItineraryBuilderRecommendationsCard on TripsUIItineraryBuilderRecommendationsCard { action { __typename ...tripsUIItineraryAIRecommendationsActionSwitch } content graphic { __typename ...UIGraphicFragment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment tripsUIItineraryBuilderRecommendationsErrorAction on TripsUIItineraryBuilderRecommendationsErrorAction { __typename ...tripsUIItineraryAIRecommendationsActionSwitch ...tripsUIItineraryBuilderPreferencesSelectionAction }  fragment tripsUIItineraryBuilderRecommendationsErrorCard on TripsUIItineraryBuilderRecommendationsErrorCard { action { __typename ...tripsUIItineraryBuilderRecommendationsErrorAction } content graphic { __typename ...UIGraphicFragment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment tripsUIItineraryBuilderHeadingCard on TripsUIItineraryBuilderCard { __typename ...tripsUIItineraryBuilderPreferencesCard ...tripsUIItineraryBuilderRecommendationsCard ...tripsUIItineraryBuilderRecommendationsErrorCard }  fragment tripsUIItinerarySuccessResponse on TripsUIItinerarySuccessResponse { sections { __typename ...tripsUIItinerarySection } card { __typename ...tripsUIItineraryBuilderHeadingCard } }  fragment tripsUIItineraryFailureResponse on TripsUIItineraryFailureResponse { failurePrimary: primary retryButton { button { __typename analytics { __typename ...uisPrimeClientSideAnalytics } ...tripsUIButton } tripsItineraryPrimer { tripId } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment tripsUIItineraryLoadingResponse on TripsUIItineraryLoadingResponse { card { __typename ...tripsUIItineraryBuilderHeadingCard } sections { __typename ...tripsUIItinerarySection } pollingInterval }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripItineraryQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ls90/a$b;", "Lma/y0$a;", "Ls90/a$c;", "tripItinerary", "<init>", "(Ls90/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ls90/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls90/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s90.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripItinerary tripItinerary;

        public Data(@NotNull TripItinerary tripItinerary) {
            Intrinsics.checkNotNullParameter(tripItinerary, "tripItinerary");
            this.tripItinerary = tripItinerary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripItinerary getTripItinerary() {
            return this.tripItinerary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripItinerary, ((Data) other).tripItinerary);
        }

        public int hashCode() {
            return this.tripItinerary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripItinerary=" + this.tripItinerary + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripItineraryQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001a\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b\u001d\u0010$¨\u0006%"}, m122960d2 = {"Ls90/a$c;", "", "", "__typename", "Lt50/z2;", "tripsUIItemsEmptyState", "Lu90/c6;", "tripsUIItinerarySuccessResponse", "Lu90/q4;", "tripsUIItineraryFailureResponse", "Lu90/h5;", "tripsUIItineraryLoadingResponse", "<init>", "(Ljava/lang/String;Lt50/z2;Lu90/c6;Lu90/q4;Lu90/h5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Lt50/z2;", "()Lt50/z2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lu90/c6;", "d", "()Lu90/c6;", "Lu90/q4;", "()Lu90/q4;", "Lu90/h5;", "()Lu90/h5;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s90.a$c, reason: from toString */
    public static final /* data */ class TripItinerary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TripsUIItemsEmptyState tripsUIItemsEmptyState;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsUIItinerarySuccessResponse tripsUIItinerarySuccessResponse;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TripsUIItineraryFailureResponse tripsUIItineraryFailureResponse;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final TripsUIItineraryLoadingResponse tripsUIItineraryLoadingResponse;

        public TripItinerary(@NotNull String __typename, TripsUIItemsEmptyState tripsUIItemsEmptyState, TripsUIItinerarySuccessResponse tripsUIItinerarySuccessResponse, TripsUIItineraryFailureResponse tripsUIItineraryFailureResponse, TripsUIItineraryLoadingResponse tripsUIItineraryLoadingResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tripsUIItemsEmptyState = tripsUIItemsEmptyState;
            this.tripsUIItinerarySuccessResponse = tripsUIItinerarySuccessResponse;
            this.tripsUIItineraryFailureResponse = tripsUIItineraryFailureResponse;
            this.tripsUIItineraryLoadingResponse = tripsUIItineraryLoadingResponse;
        }

        /* renamed from: a, reason: from getter */
        public final TripsUIItemsEmptyState getTripsUIItemsEmptyState() {
            return this.tripsUIItemsEmptyState;
        }

        /* renamed from: b, reason: from getter */
        public final TripsUIItineraryFailureResponse getTripsUIItineraryFailureResponse() {
            return this.tripsUIItineraryFailureResponse;
        }

        /* renamed from: c, reason: from getter */
        public final TripsUIItineraryLoadingResponse getTripsUIItineraryLoadingResponse() {
            return this.tripsUIItineraryLoadingResponse;
        }

        /* renamed from: d, reason: from getter */
        public final TripsUIItinerarySuccessResponse getTripsUIItinerarySuccessResponse() {
            return this.tripsUIItinerarySuccessResponse;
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
            if (!(other instanceof TripItinerary)) {
                return false;
            }
            TripItinerary tripItinerary = (TripItinerary) other;
            return Intrinsics.m123810e(this.__typename, tripItinerary.__typename) && Intrinsics.m123810e(this.tripsUIItemsEmptyState, tripItinerary.tripsUIItemsEmptyState) && Intrinsics.m123810e(this.tripsUIItinerarySuccessResponse, tripItinerary.tripsUIItinerarySuccessResponse) && Intrinsics.m123810e(this.tripsUIItineraryFailureResponse, tripItinerary.tripsUIItineraryFailureResponse) && Intrinsics.m123810e(this.tripsUIItineraryLoadingResponse, tripItinerary.tripsUIItineraryLoadingResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TripsUIItemsEmptyState tripsUIItemsEmptyState = this.tripsUIItemsEmptyState;
            int iHashCode2 = (iHashCode + (tripsUIItemsEmptyState == null ? 0 : tripsUIItemsEmptyState.hashCode())) * 31;
            TripsUIItinerarySuccessResponse tripsUIItinerarySuccessResponse = this.tripsUIItinerarySuccessResponse;
            int iHashCode3 = (iHashCode2 + (tripsUIItinerarySuccessResponse == null ? 0 : tripsUIItinerarySuccessResponse.hashCode())) * 31;
            TripsUIItineraryFailureResponse tripsUIItineraryFailureResponse = this.tripsUIItineraryFailureResponse;
            int iHashCode4 = (iHashCode3 + (tripsUIItineraryFailureResponse == null ? 0 : tripsUIItineraryFailureResponse.hashCode())) * 31;
            TripsUIItineraryLoadingResponse tripsUIItineraryLoadingResponse = this.tripsUIItineraryLoadingResponse;
            return iHashCode4 + (tripsUIItineraryLoadingResponse != null ? tripsUIItineraryLoadingResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "TripItinerary(__typename=" + this.__typename + ", tripsUIItemsEmptyState=" + this.tripsUIItemsEmptyState + ", tripsUIItinerarySuccessResponse=" + this.tripsUIItinerarySuccessResponse + ", tripsUIItineraryFailureResponse=" + this.tripsUIItineraryFailureResponse + ", tripsUIItineraryLoadingResponse=" + this.tripsUIItineraryLoadingResponse + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SharedUIAndroid_TripItineraryQuery(@NotNull ContextInput context, @NotNull String tripId, @NotNull AbstractC46506w0<Boolean> isRecommendationsEnabled, @NotNull AbstractC46506w0<? extends List<String>> tags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(isRecommendationsEnabled, "isRecommendationsEnabled");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.context = context;
        this.tripId = tripId;
        this.isRecommendationsEnabled = isRecommendationsEnabled;
        this.tags = tags;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C71925a.f288345a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<String>> m213705b() {
        return this.tags;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<Boolean> m213707d() {
        return this.isRecommendationsEnabled;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m213708a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripItineraryQuery)) {
            return false;
        }
        SharedUIAndroid_TripItineraryQuery sharedUIAndroid_TripItineraryQuery = (SharedUIAndroid_TripItineraryQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_TripItineraryQuery.context) && Intrinsics.m123810e(this.tripId, sharedUIAndroid_TripItineraryQuery.tripId) && Intrinsics.m123810e(this.isRecommendationsEnabled, sharedUIAndroid_TripItineraryQuery.isRecommendationsEnabled) && Intrinsics.m123810e(this.tags, sharedUIAndroid_TripItineraryQuery.tags);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.tripId.hashCode()) * 31) + this.isRecommendationsEnabled.hashCode()) * 31) + this.tags.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "de97058019a2168e1cdae5248f23c88a775b82a94c05100ef0137e84afd05173";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripItineraryQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C29199a.f108350a.m86902a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C71927c.f288351a.m224507a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripItineraryQuery(context=" + this.context + ", tripId=" + this.tripId + ", isRecommendationsEnabled=" + this.isRecommendationsEnabled + ", tags=" + this.tags + ")";
    }

    public /* synthetic */ SharedUIAndroid_TripItineraryQuery(ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, str, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
