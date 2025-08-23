package n60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import o60.C57020e;
import o60.C57023h;
import org.jetbrains.annotations.NotNull;
import p60.TripUIExternalRecommendationsResponse;
import qa.InterfaceC62145g;
import u60.C74866b;

/* compiled from: SharedUIAndroid_ExternalRecommendationsQuery.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004+.-(B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b+\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010,\u001a\u0004\b.\u0010\u000eR%\u0010\n\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b-\u00100¨\u00062"}, m122960d2 = {"Ln60/b;", "Lma/y0;", "Ln60/b$b;", "Lmd0/u40;", "context", "", "externalType", "tripId", "Lma/w0;", "", "filters", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lma/w0;", "()Lma/w0;", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n60.b, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_ExternalRecommendationsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f215213f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String externalType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> filters;

    /* compiled from: SharedUIAndroid_ExternalRecommendationsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ln60/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n60.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m168423a() {
            return "query SharedUIAndroid_ExternalRecommendations($context: ContextInput!, $externalType: String!, $tripId: String!, $filters: [String!]) { tripsExternalRecommendations(context: $context) { externalRecommendations(context: $context, externalType: $externalType, tripId: $tripId, filters: $filters) { __typename ...tripUIExternalRecommendationsResponse } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIPrimaryButton on TripsUIPrimaryButton { __typename ...tripsUIButton }  fragment tripsUISecondaryButton on TripsUISecondaryButton { __typename ...tripsUIButton }  fragment tripsUITertiaryButton on TripsUITertiaryButton { __typename ...tripsUIButton }  fragment tripsUIOption on TripsUIOption { changeAnalytics { __typename ...tripsUIClickstreamAnalytics } identifier label selected value }  fragment tripsUISelect on TripsUISelect { clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } disabled errorMessage icon { __typename ...icon } identifier label options { __typename ...tripsUIOption } readOnly required value }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment tripsUIDialog on TripsUIDialog { analytics { __typename ...clientSideImpressionEventAnalytics } accessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } impressionClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIExternalProductItemPrimer on TripsUICreateExternalProductItemPrimer { tripId itemType itemData { __typename ... on GraphQLPair { key value } } }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment openEmailAppAction on TripsUIOpenEmailAppAction { analytics { __typename ...clientSideAnalytics } }  fragment tripsUIToast on TripsUIToast { text actionText action { __typename ...uiLinkAction ...openEmailAppAction } analytics { __typename ...clientSideImpressionEventAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIExternalRecommendationItemSaveButton on TripsUIExternalRecommendationItemSaveButton { button { __typename ...tripsUIPrimaryButton } primer { __typename ...tripsUIExternalProductItemPrimer } errorToast { __typename ...tripsUIToast } }  fragment tripUICloseDialogButton on TripsUICloseDialogButton { button { __typename ...tripsUITertiaryButton } }  fragment tripsUIExternalRecommendationItemDialogFooterButton on TripsUIExternalRecommendationItemDialogFooterButton { __typename ...tripsUIExternalRecommendationItemSaveButton ...tripUICloseDialogButton }  fragment tripsUIExternalRecommendationItemAddToItineraryButtonDialog on TripsUIExternalRecommendationItemAddToItineraryButtonDialog { header dateOptions { __typename ...tripsUISelect } timeOptions { __typename ...tripsUISelect } disclaimer { __typename ...egdsGraphicText } dialog { __typename ...tripsUIDialog } footerButtons { __typename ...tripsUIExternalRecommendationItemDialogFooterButton } }  fragment tripsUIExternalRecommendationItemAddToItineraryButton on TripsUIExternalRecommendationItemAddToItineraryButton { button { __typename ...tripsUIPrimaryButton ...tripsUISecondaryButton ...tripsUITertiaryButton } action { __typename ...tripsUIExternalRecommendationItemAddToItineraryButtonDialog } }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment tripsUiLinkAction on TripsUILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUISpotlightCardAvatar on TripsUISpotlightCardAvatar { avatar { __typename ... on TripsUIImageAvatar { image { __typename ...image } } } linkText action { __typename ...tripsUiLinkAction } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment tripsUIDisclaimerDialog on TripsUIDisclaimerDialog { primary closeButton { __typename ... on TripsUICloseDialogButton { button { __typename ...tripsUITertiaryButton ...tripsUIPrimaryButton } } } dialog { __typename ... on TripsUIDialog { accessibility analytics { __typename ...clientSideImpressionEventAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } } } secondaries { __typename ...egdsPlainText ...egdsSpannableText } }  fragment tripsMoreInfoTrigger on TripsUIMoreInfoTrigger { analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } text clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUISpotlightCardMoreInfoTrigger on TripsUISpotlightCardMoreInfoTrigger { dialog { __typename ...tripsUIDisclaimerDialog } trigger { __typename ...tripsMoreInfoTrigger } }  fragment tripsUISpotlightCardFooterAction on TripsUISpotlightCardFooterAction { __typename ...tripsUISpotlightCardAvatar ...tripsUISpotlightCardMoreInfoTrigger }  fragment tripsUISpotlight on TripsUISpotlight { text logo { __typename ...UIGraphicFragment } footerAction { __typename ...tripsUISpotlightCardFooterAction } }  fragment imageGallerySheetToolbar on TripsUIImageGallerySheetToolbar { title closeText closeAccessibility closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } gridViewButton { __typename ...tripsUITertiaryButton } listViewButton { __typename ...tripsUITertiaryButton } }  fragment imageGalleryPrimer on TripsUIImageGalleryPrimer { tripId itemId }  fragment tripsUISheetToolbar on TripsUISheetToolbar { title closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsItemCardGallerySheet on TripsUIItemCardMediaGallerySheet { galleryToolbar { __typename ...imageGallerySheetToolbar } initialLayout primer { __typename ...imageGalleryPrimer } toolbar { __typename ...tripsUISheetToolbar } }  fragment tripsUIItemCardMediaGalleryImageAction on TripsUIItemCardMediaGalleryImageAction { clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } sheet { __typename ...tripsItemCardGallerySheet } }  fragment tripsItemCardGalleryButton on TripsUIItemCardMediaGalleryButton { clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } icon { __typename ...icon } sheet { __typename ...tripsItemCardGallerySheet } text { __typename ...egdsPlainText } }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment tripsUIFavoriteToggle on TripsUIFavoriteToggle { isSelected analytics { __typename ...clientSideAnalytics } selectedAccessibilityLabel unselectedAccessibilityLabel }  fragment tripsUICloseDialogButton on TripsUICloseDialogButton { button { __typename ...tripsUIButton } }  fragment tripsUIRemoveItemFromTripPrimer on TripsUIRemoveItemFromTripPrimer { itemId tripId }  fragment tripsUIRemoveItemFromTripButton on TripsUIRemoveItemFromTripButton { button { __typename ...tripsUIButton } primer { __typename ...tripsUIRemoveItemFromTripPrimer } }  fragment tripsUITripContext on TripsUITripContext { fromTripId toTripId }  fragment tripsUIUpdateTripItemTripPrimer on TripsUIUpdateTripItemTripPrimer { itemId operationType tripContext { __typename ...tripsUITripContext } }  fragment tripsUIUpdateTripItemTripButton on TripsUIUpdateTripItemTripButton { button { __typename ...tripsUIButton } primer { __typename ...tripsUIUpdateTripItemTripPrimer } }  fragment tripsUIRemoveItemFromTripDialogFooter on TripsUIRemoveItemFromTripDialogFooter { buttons { __typename ...tripsUICloseDialogButton ...tripsUIRemoveItemFromTripButton ...tripsUIUpdateTripItemTripButton } layout }  fragment tripsUIRemoveItemFromTripDialog on TripsUIRemoveItemFromTripDialog { content dialog { __typename ...tripsUIDialog } footer { __typename ...tripsUIRemoveItemFromTripDialogFooter } primary }  fragment tripsUIUnsaveTrigger on TripsUIUnsaveTrigger { trigger { __typename ...tripsUIFavoriteToggle } dialog { __typename ...tripsUIRemoveItemFromTripDialog } }  fragment tripsItemCardGallery on TripsUIItemCardMediaGalleryImage { image { __typename ...image } action { __typename ...tripsUIItemCardMediaGalleryImageAction } galleryButton { __typename ...tripsItemCardGalleryButton } identifier badge { __typename ...egdsStandardBadge } unsaveTrigger { __typename ...tripsUIUnsaveTrigger } }  fragment tripsUICarousel on TripsUICarousel { analytics { __typename ...tripsUIClickstreamAnalytics } nextButton { accessibility analytics { __typename ...tripsUIClickstreamAnalytics } } prevButton { accessibility analytics { __typename ...tripsUIClickstreamAnalytics } } accessibilityHeader }  fragment tripsUILinkAction on TripsUILinkAction { accessibility analytics { __typename ...tripsUIClickstreamAnalytics } resource { __typename ...uri } target }  fragment tripsItemCardMediaGalleryImageCarousel on TripsUIItemCardMediaGalleryImageCarousel { carousel { __typename ...tripsUICarousel } items { __typename ...image } imageGalleryButton: galleryButton { __typename ...tripsItemCardGalleryButton } badge { __typename ...egdsStandardBadge } unsaveTrigger { __typename ...tripsUIUnsaveTrigger } action { __typename ...tripsUILinkAction ...tripsUIItemCardMediaGalleryImageAction } identifier }  fragment tripsItemCardMedia on TripsItemCardMedia { __typename ...image ...tripsItemCardGallery ...tripsItemCardMediaGalleryImageCarousel }  fragment tripsUIExternalItemImageRating on TripsUIExternalItemImageRating { accessibility rating { __typename ...image } text trailingText }  fragment egdsIconRating on EGDSIconRating { rating accessibility icon { __typename ...icon } }  fragment tripsUIExternalItemIconRating on TripsUIExternalItemIconRating { accessibility text trailingText rating { __typename ...egdsIconRating } }  fragment tripsUIExternalRating on TripsUIExternalRating { __typename ...tripsUIExternalItemImageRating ...tripsUIExternalItemIconRating }  fragment tripsUIBadgeText on TripsUIBadgeText { accessibility badge { __typename ...egdsStandardBadge } text }  fragment tripsTruncatedText on TripsUITruncatedText { accessibility truncatedTextGraphic: graphic { __typename ...UIGraphicFragment } text }  fragment enrichedSecondaryGroupText on TripsUIEnrichedSecondaryGroupText { __typename ...egdsGraphicText ...egdsPlainText ...tripsTruncatedText }  fragment enrichedSecondaryGroup on TripsUIEnrichedSecondaryGroup { groupAccessibility: accessibility secondaries { __typename ...enrichedSecondaryGroupText } }  fragment tripsUIEnrichedSecondary on TripsUIEnrichedSecondary { __typename ...egdsGraphicText ...egdsPlainText ...tripsUIBadgeText ...tripsTruncatedText ...enrichedSecondaryGroup }  fragment tripsUIExternalRecommendationCardAction on TripsUIExternalRecommendationCardAction { __typename ...tripsUILinkAction }  fragment tripUIExternalRestaurantRecommendationCard on TripsUIExternalRestaurantRecommendationCard { addToItineraryButton { __typename ...tripsUIExternalRecommendationItemAddToItineraryButton } spotlightCard { __typename ...tripsUISpotlight } media { __typename ...tripsItemCardMedia } primary rating { __typename ...tripsUIExternalRating } secondaries { __typename ...tripsUIEnrichedSecondary } logo { __typename ...UIGraphicFragment } action { __typename ...tripsUIExternalRecommendationCardAction } accessibility }  fragment tripsUIExternalRecommendationSearchResultsCard on TripsUIExternalRecommendationSearchResultsCard { __typename ...tripUIExternalRestaurantRecommendationCard }  fragment tripCarousel on TripCarousel { header accessibilityHeader peek analytics { __typename ...clientSideAnalytics } nextButton { accessibility } prevButton { accessibility } }  fragment tripsUIExternalRecommendationsSearchResultsSuccessResponse on TripsUIExternalRecommendationsSearchResultsSuccessResponse { cards { __typename ...tripsUIExternalRecommendationSearchResultsCard } carousel { __typename ...tripCarousel } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIMessagingCard on TripsUIMessagingCard { primary secondaries icon { __typename ...UIGraphicFragment } }  fragment tripsUIRestaurantAISearchPrimer on TripsUIRestaurantAISearchPrimer { tripId }  fragment tripsUIExternalRecommendationAISearchSheet on TripsUIExternalRecommendationAISearchSheet { toolbar { __typename ...tripsUISheetToolbar } card { __typename ...tripsUIMessagingCard } primer { __typename ...tripsUIRestaurantAISearchPrimer } }  fragment tripsUIItineraryExternalRecommendationItemAISearchButton on TripsUIItineraryExternalRecommendationItemAISearchButton { button { __typename ...tripsUIPrimaryButton ...tripsUISecondaryButton ...tripsUITertiaryButton } action { __typename ...tripsUIExternalRecommendationAISearchSheet } }  fragment tripsUIRestaurantRecommendationsPrimer on TripsUIRestaurantRecommendationsPrimer { filters tripId externalType }  fragment tripsUIExternalRecommendationRefreshButton on TripsUIExternalRecommendationRefreshButton { button { __typename ...tripsUISecondaryButton } primer { __typename ...tripsUIRestaurantRecommendationsPrimer } }  fragment tripsUIExternalRecommendationClearSearchButton on TripsUIExternalRecommendationClearSearchButton { button { __typename ...tripsUISecondaryButton } primer { __typename ...tripsUIRestaurantRecommendationsPrimer } }  fragment tripUIExternalRecommendationSearchErrorButton on TripsUIExternalRecommendationSearchErrorButton { __typename ...tripsUIItineraryExternalRecommendationItemAISearchButton ...tripsUIExternalRecommendationRefreshButton ...tripsUIExternalRecommendationClearSearchButton }  fragment tripsUIExternalRecommendationsSearchResultsErrorResponse on TripsUIExternalRecommendationsSearchResultsErrorResponse { button { __typename ...tripUIExternalRecommendationSearchErrorButton } graphic { __typename ...UIGraphicFragment } primary secondaries clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripUIExternalRecommendationsResponse on TripsUIExternalRecommendationsResponse { __typename ...tripsUIExternalRecommendationsSearchResultsSuccessResponse ...tripsUIExternalRecommendationsSearchResultsErrorResponse }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_ExternalRecommendationsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ln60/b$b;", "Lma/y0$a;", "Ln60/b$d;", "tripsExternalRecommendations", "<init>", "(Ln60/b$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ln60/b$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ln60/b$d;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n60.b$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsExternalRecommendations tripsExternalRecommendations;

        public Data(@NotNull TripsExternalRecommendations tripsExternalRecommendations) {
            Intrinsics.checkNotNullParameter(tripsExternalRecommendations, "tripsExternalRecommendations");
            this.tripsExternalRecommendations = tripsExternalRecommendations;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsExternalRecommendations getTripsExternalRecommendations() {
            return this.tripsExternalRecommendations;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripsExternalRecommendations, ((Data) other).tripsExternalRecommendations);
        }

        public int hashCode() {
            return this.tripsExternalRecommendations.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripsExternalRecommendations=" + this.tripsExternalRecommendations + ")";
        }
    }

    /* compiled from: SharedUIAndroid_ExternalRecommendationsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ln60/b$c;", "", "", "__typename", "Lp60/f;", "tripUIExternalRecommendationsResponse", "<init>", "(Ljava/lang/String;Lp60/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lp60/f;", "()Lp60/f;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n60.b$c, reason: from toString */
    public static final /* data */ class ExternalRecommendations {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripUIExternalRecommendationsResponse tripUIExternalRecommendationsResponse;

        public ExternalRecommendations(@NotNull String __typename, @NotNull TripUIExternalRecommendationsResponse tripUIExternalRecommendationsResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripUIExternalRecommendationsResponse, "tripUIExternalRecommendationsResponse");
            this.__typename = __typename;
            this.tripUIExternalRecommendationsResponse = tripUIExternalRecommendationsResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripUIExternalRecommendationsResponse getTripUIExternalRecommendationsResponse() {
            return this.tripUIExternalRecommendationsResponse;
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
            if (!(other instanceof ExternalRecommendations)) {
                return false;
            }
            ExternalRecommendations externalRecommendations = (ExternalRecommendations) other;
            return Intrinsics.m123810e(this.__typename, externalRecommendations.__typename) && Intrinsics.m123810e(this.tripUIExternalRecommendationsResponse, externalRecommendations.tripUIExternalRecommendationsResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripUIExternalRecommendationsResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExternalRecommendations(__typename=" + this.__typename + ", tripUIExternalRecommendationsResponse=" + this.tripUIExternalRecommendationsResponse + ")";
        }
    }

    /* compiled from: SharedUIAndroid_ExternalRecommendationsQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ln60/b$d;", "", "Ln60/b$c;", "externalRecommendations", "<init>", "(Ln60/b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln60/b$c;", "()Ln60/b$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n60.b$d, reason: from toString */
    public static final /* data */ class TripsExternalRecommendations {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ExternalRecommendations externalRecommendations;

        public TripsExternalRecommendations(@NotNull ExternalRecommendations externalRecommendations) {
            Intrinsics.checkNotNullParameter(externalRecommendations, "externalRecommendations");
            this.externalRecommendations = externalRecommendations;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ExternalRecommendations getExternalRecommendations() {
            return this.externalRecommendations;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof TripsExternalRecommendations) && Intrinsics.m123810e(this.externalRecommendations, ((TripsExternalRecommendations) other).externalRecommendations);
        }

        public int hashCode() {
            return this.externalRecommendations.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsExternalRecommendations(externalRecommendations=" + this.externalRecommendations + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SharedUIAndroid_ExternalRecommendationsQuery(@NotNull ContextInput context, @NotNull String externalType, @NotNull String tripId, @NotNull AbstractC46506w0<? extends List<String>> filters) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(externalType, "externalType");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(filters, "filters");
        this.context = context;
        this.externalType = externalType;
        this.tripId = tripId;
        this.filters = filters;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C57020e.f225987a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getExternalType() {
        return this.externalType;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<String>> m168421c() {
        return this.filters;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m168423a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_ExternalRecommendationsQuery)) {
            return false;
        }
        SharedUIAndroid_ExternalRecommendationsQuery sharedUIAndroid_ExternalRecommendationsQuery = (SharedUIAndroid_ExternalRecommendationsQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_ExternalRecommendationsQuery.context) && Intrinsics.m123810e(this.externalType, sharedUIAndroid_ExternalRecommendationsQuery.externalType) && Intrinsics.m123810e(this.tripId, sharedUIAndroid_ExternalRecommendationsQuery.tripId) && Intrinsics.m123810e(this.filters, sharedUIAndroid_ExternalRecommendationsQuery.filters);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.externalType.hashCode()) * 31) + this.tripId.hashCode()) * 31) + this.filters.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "1902e2ef5d2a0adb854c230446d54a951bd88ddd375db9d0c68abf7c20b2e44c";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_ExternalRecommendations";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C74866b.f302672a.m235146a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C57023h.f225996a.m177839a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_ExternalRecommendationsQuery(context=" + this.context + ", externalType=" + this.externalType + ", tripId=" + this.tripId + ", filters=" + this.filters + ")";
    }
}
