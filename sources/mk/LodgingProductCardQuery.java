package mk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import h20.C31240a;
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
import md0.PropertyNaturalKeyInput;
import md0.PropertySearchCriteriaInput;
import md0.SearchOfferInput;
import md0.ShoppingContextInput;
import md0.sn3;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p814zk.C87932b;
import p814zk.C87939i;
import qa.InterfaceC62145g;

/* compiled from: LodgingProductCardQuery.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u0000 @2\b\u0012\u0004\u0012\u00020\u00020\u0001:\t39@<A75.1BQ\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020 H\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b&\u0010\u0015J\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010,\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010*HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b5\u0010;\u001a\u0004\b<\u0010=R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\t8\u0006¢\u0006\f\n\u0004\b<\u00108\u001a\u0004\b1\u0010:R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b9\u0010>\u001a\u0004\b7\u0010?¨\u0006B"}, m122960d2 = {"Lmk/a;", "Lma/y0;", "Lmk/a$c;", "Lmd0/u40;", "context", "", "propertyId", "Lmd0/w23;", "searchCriteria", "Lma/w0;", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/t83;", "searchOffer", "", "includeCancellationInfo", "Lmd0/t13;", "propertyNaturalKeyInput", "<init>", "(Lmd0/u40;Ljava/lang/String;Lmd0/w23;Lma/w0;Lmd0/t83;Lma/w0;Lmd0/t13;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/w23;", "e", "()Lmd0/w23;", "d", "Lma/w0;", "g", "()Lma/w0;", "Lmd0/t83;", PhoneLaunchActivity.TAG, "()Lmd0/t83;", "Lmd0/t13;", "()Lmd0/t13;", "h", "i", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mk.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class LodgingProductCardQuery implements InterfaceC46510y0<Data> {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f209751i = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String propertyId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final PropertySearchCriteriaInput searchCriteria;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final SearchOfferInput searchOffer;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includeCancellationInfo;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final PropertyNaturalKeyInput propertyNaturalKeyInput;

    /* compiled from: LodgingProductCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmk/a$a;", "", "", "__typename", "Loy/c1;", "lodgingCard", "<init>", "(Ljava/lang/String;Loy/c1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/c1;", "()Loy/c1;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mk.a$a, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCard lodgingCard;

        public Card(@NotNull String __typename, @NotNull LodgingCard lodgingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCard, "lodgingCard");
            this.__typename = __typename;
            this.lodgingCard = lodgingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCard getLodgingCard() {
            return this.lodgingCard;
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
            if (!(other instanceof Card)) {
                return false;
            }
            Card card = (Card) other;
            return Intrinsics.m123810e(this.__typename, card.__typename) && Intrinsics.m123810e(this.lodgingCard, card.lodgingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Card(__typename=" + this.__typename + ", lodgingCard=" + this.lodgingCard + ")";
        }
    }

    /* compiled from: LodgingProductCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lmk/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mk.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m164754a() {
            return "query LodgingProductCard($context: ContextInput!, $propertyId: String!, $searchCriteria: PropertySearchCriteriaInput!, $shoppingContext: ShoppingContextInput, $searchOffer: SearchOfferInput!, $includeCancellationInfo: Boolean! = false , $propertyNaturalKeyInput: PropertyNaturalKeyInput!) { packageDetails(context: $context) @include(if: $includeCancellationInfo) { propertyCancellationInfo(propertyNaturalKeyInput: $propertyNaturalKeyInput) { __typename ... on MishopUIText { text theme } } } propertyInfo(context: $context, searchCriteria: $searchCriteria, propertyId: $propertyId, shoppingContext: $shoppingContext) { lodgingProduct(searchCriteria: $searchCriteria, searchOffer: $searchOffer) { __typename ... on LodgingProductViewSuccess { card { __typename ...lodgingCard } } } } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsParagraph on EGDSParagraph { text style }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment egdsTextWrapper on EGDSText { __typename ...egdsHeading ...egdsGraphicText ...egdsPlainText ...egdsStylizedText ...egdsIconText ...egdsParagraph ...egdsStandardLink ...egdsSpannableText ...egdsInlineLink }  fragment egdsIconRating on EGDSIconRating { rating accessibility icon { __typename ...icon } }  fragment lodgingCardFeaturedMessage on LodgingCardFeaturedMessage { text icon { __typename ...icon } }  fragment adTransparencyButton on AdTransparencyButton { accessibility disabled primary size icon { __typename ...icon } analyticsPayload actionId }  fragment lodgingCardFeaturedElement on LodgingCardFeaturedElement { __typename ... on LodgingCardFeaturedMessage { __typename ...lodgingCardFeaturedMessage } ... on AdTransparencyButton { __typename ...adTransparencyButton } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment uiGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...iconFragment } }  fragment locationInfo on ProductCardLocationInfo { __typename primaryText { __typename ...egdsGraphicText } subText }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment lodgingCardDateSection on LodgingCardDateSection { messages { __typename ...egdsStylizedTextFragment } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment shoppingLink on ShoppingLink { actionId text trailingIcon { __typename ...icon } accessibility clickStreamAnalytics __typename }  fragment lodgingCardGuestRating on LodgingCardPhrase { phraseParts { __typename ...egdsIconRating ...egdsStylizedTextFragment ...egdsPlainText ...shoppingLink ... on ShoppingActionableIcon { __typename icon { __typename ...icon } actionId } } topRatedSentiment: parts { __typename ... on EGDSGraphicText { text graphic { __typename ...icon } accessibility } } actionIds { __typename ... on ShoppingActionTrigger { __typename accessibility actionId triggerType } } }  fragment lodgingCardRating on LodgingCardRating { badge { __typename ...egdsBadge } phrases { __typename ...lodgingCardGuestRating } }  fragment lodgingCardGuestRatingSection on LodgingCardRatingSectionV2 { __typename ... on LodgingCardRating { __typename ...lodgingCardRating } ... on LodgingCardPhrase { __typename ...lodgingCardGuestRating } }  fragment lodgingCardMoreDetailsTrigger on LodgingCardMoreDetailsTrigger { accessibilityLabel analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } label }  fragment lodgingCardChangeUnitDialogAction on LodgingCardChangeUnitDialogAction { dialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { closeText title } } trigger { __typename ...lodgingCardMoreDetailsTrigger } }  fragment lodgingCardChangeUnitSheetAction on LodgingCardChangeUnitSheetAction { sheet { closeAnalytics { __typename ...clientSideAnalytics } closeText } trigger { __typename ...lodgingCardMoreDetailsTrigger } }  fragment egdsDialogToolbar on EGDSDialogToolbar { closeText title }  fragment lodgingCardUnitDetailsDialogAction on LodgingCardUnitDetailsDialog { dialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { __typename ...egdsDialogToolbar } } trigger { __typename ...lodgingCardMoreDetailsTrigger } }  fragment lodgingCardPropertyDetailsDialogAction on LodgingCardPropertyDetailsDialog { dialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { __typename ...egdsDialogToolbar } } trigger { __typename ...lodgingCardMoreDetailsTrigger } }  fragment lodgingCardPropertyDialogAction on LodgingCardDetailsAction { __typename ... on LodgingCardUnitDetailsDialog { __typename ...lodgingCardUnitDetailsDialogAction } ... on LodgingCardPropertyDetailsDialog { __typename ...lodgingCardPropertyDetailsDialogAction } }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment highlightMessageSpannableText on EGDSSpannableText { text inlineContent { __typename ... on EGDSStylizedText { __typename ...egdsStylizedTextFragment } } }  fragment highlightGraphicMark on Mark { __typename id description token url { __typename ...httpURI } markSize: size }  fragment highlightMessageSpannableListItem on EGDSSpannableListItem { text { __typename ...highlightMessageSpannableText } graphic { __typename ...highlightGraphicMark } }  fragment lodgingCardProductSummarySection on LodgingCardProductSummarySection { heading { __typename ...egdsHeading } guestRatingSectionV2 { __typename ...lodgingCardGuestRatingSection } amenities { icon { __typename ...icon } text } changeActionDialog { __typename ...lodgingCardChangeUnitDialogAction } changeActionSheet { __typename ...lodgingCardChangeUnitSheetAction } detailsAction { __typename ...lodgingCardPropertyDialogAction } detailsLink { __typename ... on ShoppingLink { accessibility actionId text trailingIcon { __typename ...icon } } } footerMessages { listItems { __typename ... on EGDSTextWithMarkListItem { mark { __typename ...mark } style text } } } vendorLogo { __typename ... on Image { __typename ...image } } highlightMessages { __typename ... on EGDSSpannableList { items { __typename ...highlightMessageSpannableListItem } listType } } topRatedSentimentV2: messages { __typename ... on EGDSGraphicText { text graphic { __typename ...icon } accessibility } } }  fragment lodgingCardLinkAction on LodgingCardLinkAction { link { __typename ...egdsStandardLink } }  fragment adaptexCampaignTrackingDetail on AdaptexCampaignTrackingDetail { banditDisplayed campaignId eventTarget eventType }  fragment lodgingCardShoppingButton on ShoppingButton { accessibility actionId actions { accessibility actionId adaptExSuccessActionTracking { __typename ...adaptexCampaignTrackingDetail } analyticsPayload triggerType } buttonType disabled icon { __typename ...icon } primary }  fragment lodgingCardFooterAction on LodgingCardFooterAction { __typename ... on LodgingCardLinkAction { __typename ...lodgingCardLinkAction } ... on ShoppingButton { __typename ...lodgingCardShoppingButton } }  fragment lodgingMediaItem on LodgingMediaItem { media { __typename ... on Image { __typename ...image thumbnailClickAnalytics { __typename ...clientSideAnalytics } } } mediaFit }  fragment lodgingAdaptExEvent on LodgingAdaptExEvent { banditDisplayed eventTarget eventType payloadId }  fragment lodgingAdaptExAnalyticsEvent on LodgingAdaptExAnalyticsEvent { campaignId clientSideAnalytics { __typename ...uisPrimeClientSideAnalytics } events { __typename ...lodgingAdaptExEvent } }  fragment lodgingGalleryCarousel on LodgingGalleryCarousel { accessibilityHeadingText media { __typename id trackingId ...lodgingMediaItem } intersectionAnalytics { __typename ...uisPrimeClientSideAnalytics } imageClickAnalytics { __typename ...uisPrimeClientSideAnalytics } nextButtonText previousButtonText navClickAnalytics { __typename ...clientSideAnalytics } adaptExAnalyticsAttemptEvents { __typename ...lodgingAdaptExAnalyticsEvent } adaptExAnalyticsSuccessEvents { __typename ...lodgingAdaptExAnalyticsEvent } }  fragment lodgingSaveItem on LodgingSaveItem { initialChecked items { itemId } labels { removeLabel saveLabel } messages { removeMessage saveMessage } }  fragment date on Date { day month year }  fragment dateRange on DateRange { end { __typename ...date } start { __typename ...date } }  fragment tripsSaveActivityAttributes on TripsSaveActivityAttributes { dateRange { __typename ...dateRange } regionId }  fragment propertyRoom on PropertyRoom { childAges numberOfAdults }  fragment tripsSaveStayAttributes on TripsSaveStayAttributes { checkInDate { __typename ...date } checkoutDate { __typename ...date } regionId roomConfiguration { __typename ...propertyRoom } }  fragment flightsJourneyCriteria on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferences on FlightsSearchPreferences { advancedFilters airline cabinClass }  fragment primaryFlightCriteria on PrimaryFlightCriteria { journeyCriterias { __typename ...flightsJourneyCriteria } searchPreferences { __typename ...flightsSearchPreferences } travelers { age type } tripType }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment flightSearchCriteria on FlightSearchCriteria { primary { __typename ...primaryFlightCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment tripsSaveFlightSearchAttributes on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment tripsSaveCarOfferAttributes on TripsSaveCarOfferAttributes { categoryCode fuelAcCode offerToken searchCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } transmissionDriveCode typeCode vendorCode }  fragment tripsSavePackageAttributes on TripsSavePackageAttributes { packageOfferId sessionId }  fragment tripsSaveItemProperties on TripsSaveItemProperties { accessibility analytics { __typename ...uisPrimeClientSideAnalytics } }  fragment tripsSaveItemHeartView on TripSaveItemHeartView { heartOutlineType }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment tripsSaveItemButtonView on TripSaveItemButtonView { button { __typename ...uiPrimaryButton ...uiSecondaryButton } }  fragment TripsCoachmark on TripsCoachmark { body button { __typename ...uiPrimaryButton } dismissEventAnalytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } title }  fragment tripsSaveItem on TripsSaveItem { attributes { __typename ...tripsSaveActivityAttributes ...tripsSaveStayAttributes ...tripsSaveFlightSearchAttributes ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } initialChecked itemId remove { __typename ...tripsSaveItemProperties } save { __typename ...tripsSaveItemProperties } source subscriptionAttributes { anchorPrice } viewType { __typename ...tripsSaveItemHeartView ...tripsSaveItemButtonView } coachmark { __typename ...TripsCoachmark } }  fragment adTransparencyTrigger on AdTransparencyTrigger { adTransparencyId adTransparencyButton { __typename ...adTransparencyButton } adTransparencyOverlaySkeleton { title error { description icon { __typename ...icon } button { __typename ...uiPrimaryButton } allowedRetryAttempts exceededAttemptsMessage } } }  fragment clientSideIncludeURLsAnalytics on ClientSideAnalytics { __typename ...clientSideAnalytics urls }  fragment travelAdVideoButton on UIPrimaryButton { accessibility analytics { __typename ...clientSideIncludeURLsAnalytics } primary icon { __typename ...icon } disabled }  fragment travelAdVideo on ExperimentalVideoCustom { actionId description thumbnail { value } url { value } }  fragment travelAdVideoContainer on ExperimentalTravelAdVideoContainer { callToAction { __typename ...travelAdVideoButton } video { __typename ...travelAdVideo } }  fragment lodgingCardMediaSection on LodgingCardMediaSection { badges { primaryBadge { __typename ...egdsStandardBadge } secondaryBadge { __typename ...egdsStandardBadge } } gallery { __typename ...lodgingGalleryCarousel } saveItem { __typename ...lodgingSaveItem } saveTripItem { __typename ...tripsSaveItem } buttons { primaryButton { __typename ...adTransparencyTrigger } } experimentalVideo { __typename ...travelAdVideoContainer } }  fragment displayPrice on DisplayPrice { disclaimer { content title primaryUIButton { __typename ...uiPrimaryButton } } price { formatted accessibilityLabel } role }  fragment lodgingEnrichedMessageActionTrigger on ShoppingActionTrigger { actionId triggerType }  fragment badge on Badge { text theme_temp icon_temp { __typename ...icon } mark { __typename ...mark } }  fragment lodgingEnrichedMessage on LodgingEnrichedMessage { accessibilityLabel actions { __typename ...lodgingEnrichedMessageActionTrigger } icon { __typename ...icon } mark { id description } state value badge { __typename ...badge } }  fragment priceDisplayMessage on PriceDisplayMessage { lineItems { __typename ...displayPrice ...lodgingEnrichedMessage } }  fragment propertyPriceOption on PropertyPriceOption { strikeOut { amount formatted } accessibilityLabel disclaimer { value } priceDisclaimer { content primaryUIButton { accessibility primary } } formattedDisplayPrice displayPrice { formatted } }  fragment lodgingPriceSection on LodgingCardPriceSection { badge { __typename ...egdsStandardBadge } standardBadge { standardBadge { __typename ...egdsStandardBadge } } priceSummary { displayMessagesV2: displayMessages { __typename ...priceDisplayMessage } optionsV2: options { __typename ...propertyPriceOption } priceMessagingV2: priceMessaging { __typename ...lodgingEnrichedMessage } displayMessages { lineItems { __typename ... on DisplayPrice { role price { formatted accessibilityLabel } disclaimer { content primaryUIButton { accessibility primary } } } ... on LodgingEnrichedMessage { value state icon { __typename ...icon } actions { __typename ...lodgingEnrichedMessageActionTrigger } } } } options { displayPrice { formatted } accessibilityLabel priceDisclaimer { content primaryUIButton { accessibility primary } } strikeOut { formatted } } priceMessaging { value } reassuranceMessage { __typename ...lodgingEnrichedMessage } } }  fragment CompareCheckBox on EGDSBasicCheckBox { egdsElementId checkedAnalytics { __typename ...uisPrimeClientSideAnalytics } uncheckedAnalytics { __typename ...uisPrimeClientSideAnalytics } }  fragment lodgingCardCompareSection on LodgingCardCompareSection { compareAction { __typename ...CompareCheckBox } compareAnalytics { __typename ...clientSideIncludeURLsAnalytics } }  fragment ShoppingBasicFunctionParamsPair on ShoppingBasicFunctionParams { key value }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment shoppingProductCardSheet on EGDSSheet { closeAnalytics { linkName referrerId eventType } closeText closeAccessibility sheetType sheetTypes { sheetType viewSize } }  fragment productCardOverLay on ShoppingOverlayContainer { overlayId contentId overlay { __typename ...shoppingProductCardSheet } }  fragment shoppingProductCardSheetListBodySection on ShoppingProductCardSheetListBodySection { items { __typename listItems { __typename style text subText } size } }  fragment cardSheetSectionalShoppingButton on ShoppingButton { __typename buttonActionId: actionId icon { __typename ...icon } primary accessibility }  fragment money on Money { amount currencyInfo { code symbol } formatted }  fragment propertyPrice on PropertyPrice { options { __typename ...propertyPriceOption } lead { __typename ...money } roomNightMessage strikeOut { __typename ...money } displayMessages { __typename ...priceDisplayMessage } multiItemPriceToken strikeOutType total { amount } priceMessaging { __typename ...lodgingEnrichedMessage } reassuranceMessage { __typename ...lodgingEnrichedMessage } }  fragment shoppingProductCardSheetPriceAndButtonFooter on ShoppingProductCardSheetPriceAndButtonFooter { buttonV2 { __typename ...cardSheetSectionalShoppingButton } oldPriceSection { __typename ...propertyPrice } }  fragment productCardSheetListContent on ShoppingProductCardSheetListContent { title subtitle body { __typename ...shoppingProductCardSheetListBodySection } footer { __typename ...shoppingProductCardSheetPriceAndButtonFooter } }  fragment shoppingTab on ShoppingTab { tabId label accessibility contentId clickAnalytics { __typename ...clientSideAnalytics } }  fragment productCardSheetTabularContent on ShoppingProductCardSheetTabularContent { title subtitle cardSheetTabularBody: body { __typename ... on ShoppingTabs { navType selectedTabId tabs { __typename ...shoppingTab } } } footer { __typename ...shoppingProductCardSheetPriceAndButtonFooter } }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment homeTextLinkListItem on HomeTextLinkListItem { text subText action { __typename ...uiLinkAction } }  fragment egdsTextIconListItem on EGDSTextIconListItem { text style icon { __typename ...icon } nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsTextIconLinkListItem on EGDSTextIconLinkListItem { action { accessibility analytics { __typename ...clientSideAnalytics } resource { __typename ...uri } target } icon { __typename ...icon } text }  fragment egdsUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem ...homeTextLinkListItem ...egdsTextIconListItem ...egdsTextIconLinkListItem } __typename }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsTextIconsList on EGDSTextIconList { listItems { __typename ...egdsTextIconListItem } size __typename }  fragment egdsTextList on EGDSTextList { __typename ...egdsUnorderedList ...egdsBulletedList ...egdsTextIconsList }  fragment productCardSheetTabListContent on ShoppingProductCardSheetTabListContent { content { __typename ... on ShoppingProductCardSheetListBodySection { items { __typename ...egdsTextList } } } }  fragment shoppingDisplayPrice on ShoppingDisplayPrice { clickActionId price { formatted accessibilityLabel } role }  fragment shoppingEnrichedMessage on ShoppingEnrichedMessage { state value }  fragment shoppingPriceDisplayMessage on ShoppingPriceDisplayMessage { lineItems { __typename ...shoppingDisplayPrice ...shoppingEnrichedMessage } }  fragment shoppingProductCardSheetSectionLineItem on ShoppingProductCardSheetSectionLineItem { icons { __typename ...icon } price { __typename ... on ShoppingPrice { displayMessages { __typename ...shoppingPriceDisplayMessage } } } texts { __typename ...egdsStylizedText } }  fragment shoppingProductCardSheetSection on ShoppingProductCardSheetSection { lineItems { __typename ... on ShoppingProductCardSheetSectionLineItem { __typename ...shoppingProductCardSheetSectionLineItem } } }  fragment productCardSheetSectionalContent on ShoppingProductCardSheetSectionalContent { button { __typename ...cardSheetSectionalShoppingButton } header { __typename ...egdsSpannableText } sections { __typename ...shoppingProductCardSheetSection } }  fragment productCardContent on ShoppingProductCardContentContainer { contentId content { __typename ...productCardSheetListContent ...productCardSheetTabularContent ...productCardSheetTabListContent ...productCardSheetSectionalContent ... on ShoppingLoadSharedUI { componentName keyValueParams { key value } } } }  fragment shoppingProductCardFooterSection on ShoppingProductCardFooterSection { contents { items { __typename ...shoppingLink ...egdsStylizedText } } actionId }  fragment lodgingCard on LodgingCard { id callOut { text } featuredHeader { header { text } } cardBackgroundTheme: backgroundTheme cardLink { resource { value } target accessibility analytics { __typename urls ...uisPrimeClientSideAnalytics } } impressionAnalytics { event linkName referrerId url } headingSection { heading messages { __typename ...egdsTextWrapper } productRating { __typename ... on EGDSIconRating { __typename ...egdsIconRating } } featuredMessages { __typename ...lodgingCardFeaturedMessage } featuredElements { __typename ...lodgingCardFeaturedElement } amenities { icon { __typename ...icon } text } perkBadges { text theme accessibility graphic { __typename ...uiGraphicFragment } } missingFilters { __typename ...egdsStylizedText } locationInfo { __typename ...locationInfo } standardBadges { __typename ...egdsStandardBadge } tnlFields { __typename ... on GraphQLPair { key value } } } dateSection { __typename ...lodgingCardDateSection } summarySections { __typename ...lodgingCardProductSummarySection } footerActions { __typename ...lodgingCardFooterAction } mediaSection { __typename ...lodgingCardMediaSection } renderAnalytics { __typename ...clientSideIncludeURLsAnalytics } priceSection { __typename ...lodgingPriceSection } compareSection { __typename ...lodgingCardCompareSection } clickActionId shoppingInvokeFunctionParams { __typename ... on ShoppingProductCardFunctionParametersContainers { paramsId keyValueParams { __typename ...ShoppingBasicFunctionParamsPair } } } shoppingJoinListContainer { actions { __typename ... on ShoppingNavigateToOverlay { accessibility analytics { __typename ...clientSideAnalytics } actionId overlayId } ... on ShoppingNavigateToURI { accessibility analytics { __typename ...clientSideAnalytics } actionId resource { value } target useRelativePath event { __typename ...clickStreamEventFragment } } ... on ShoppingInvokeFunction { accessibility actionId analytics { __typename ...clientSideAnalytics } name paramsId functionType functionParams { __typename ...ShoppingBasicFunctionParamsPair } } ... on ShoppingScrollsToView { actionId analytics { __typename ...clientSideAnalytics } targetRef event { __typename ...clickStreamEventFragment } } } overlays { __typename ...productCardOverLay } } contents { __typename ...productCardContent } adaptexSuccessActionTracking { campaignId eventTarget } footer { __typename ...shoppingProductCardFooterSection } tnlFields { key value } }";
        }

        public Companion() {
        }
    }

    /* compiled from: LodgingProductCardQuery.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmk/a$c;", "Lma/y0$a;", "Lmk/a$g;", "packageDetails", "Lmk/a$i;", "propertyInfo", "<init>", "(Lmk/a$g;Lmk/a$i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmk/a$g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmk/a$g;", "e", "Lmk/a$i;", "b", "()Lmk/a$i;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mk.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PackageDetails packageDetails;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyInfo propertyInfo;

        public Data(PackageDetails packageDetails, @NotNull PropertyInfo propertyInfo) {
            Intrinsics.checkNotNullParameter(propertyInfo, "propertyInfo");
            this.packageDetails = packageDetails;
            this.propertyInfo = propertyInfo;
        }

        /* renamed from: a, reason: from getter */
        public final PackageDetails getPackageDetails() {
            return this.packageDetails;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PropertyInfo getPropertyInfo() {
            return this.propertyInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Intrinsics.m123810e(this.packageDetails, data.packageDetails) && Intrinsics.m123810e(this.propertyInfo, data.propertyInfo);
        }

        public int hashCode() {
            PackageDetails packageDetails = this.packageDetails;
            return ((packageDetails == null ? 0 : packageDetails.hashCode()) * 31) + this.propertyInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(packageDetails=" + this.packageDetails + ", propertyInfo=" + this.propertyInfo + ")";
        }
    }

    /* compiled from: LodgingProductCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmk/a$d;", "", "", "__typename", "Lmk/a$e;", "onLodgingProductViewSuccess", "<init>", "(Ljava/lang/String;Lmk/a$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmk/a$e;", "()Lmk/a$e;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mk.a$d, reason: from toString */
    public static final /* data */ class LodgingProduct {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnLodgingProductViewSuccess onLodgingProductViewSuccess;

        public LodgingProduct(@NotNull String __typename, OnLodgingProductViewSuccess onLodgingProductViewSuccess) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onLodgingProductViewSuccess = onLodgingProductViewSuccess;
        }

        /* renamed from: a, reason: from getter */
        public final OnLodgingProductViewSuccess getOnLodgingProductViewSuccess() {
            return this.onLodgingProductViewSuccess;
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
            if (!(other instanceof LodgingProduct)) {
                return false;
            }
            LodgingProduct lodgingProduct = (LodgingProduct) other;
            return Intrinsics.m123810e(this.__typename, lodgingProduct.__typename) && Intrinsics.m123810e(this.onLodgingProductViewSuccess, lodgingProduct.onLodgingProductViewSuccess);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnLodgingProductViewSuccess onLodgingProductViewSuccess = this.onLodgingProductViewSuccess;
            return iHashCode + (onLodgingProductViewSuccess == null ? 0 : onLodgingProductViewSuccess.hashCode());
        }

        @NotNull
        public String toString() {
            return "LodgingProduct(__typename=" + this.__typename + ", onLodgingProductViewSuccess=" + this.onLodgingProductViewSuccess + ")";
        }
    }

    /* compiled from: LodgingProductCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lmk/a$e;", "", "Lmk/a$a;", "card", "<init>", "(Lmk/a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmk/a$a;", "()Lmk/a$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mk.a$e, reason: from toString */
    public static final /* data */ class OnLodgingProductViewSuccess {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Card card;

        public OnLodgingProductViewSuccess(@NotNull Card card) {
            Intrinsics.checkNotNullParameter(card, "card");
            this.card = card;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Card getCard() {
            return this.card;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnLodgingProductViewSuccess) && Intrinsics.m123810e(this.card, ((OnLodgingProductViewSuccess) other).card);
        }

        public int hashCode() {
            return this.card.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnLodgingProductViewSuccess(card=" + this.card + ")";
        }
    }

    /* compiled from: LodgingProductCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmk/a$f;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/sn3;", "theme", "<init>", "(Ljava/lang/String;Lmd0/sn3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/sn3;", "()Lmd0/sn3;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mk.a$f, reason: from toString */
    public static final /* data */ class OnMishopUIText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final sn3 theme;

        public OnMishopUIText(@NotNull String text, sn3 sn3Var) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.theme = sn3Var;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: b, reason: from getter */
        public final sn3 getTheme() {
            return this.theme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMishopUIText)) {
                return false;
            }
            OnMishopUIText onMishopUIText = (OnMishopUIText) other;
            return Intrinsics.m123810e(this.text, onMishopUIText.text) && this.theme == onMishopUIText.theme;
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            sn3 sn3Var = this.theme;
            return iHashCode + (sn3Var == null ? 0 : sn3Var.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnMishopUIText(text=" + this.text + ", theme=" + this.theme + ")";
        }
    }

    /* compiled from: LodgingProductCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lmk/a$g;", "", "", "Lmk/a$h;", "propertyCancellationInfo", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mk.a$g, reason: from toString */
    public static final /* data */ class PackageDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<PropertyCancellationInfo> propertyCancellationInfo;

        public PackageDetails(@NotNull List<PropertyCancellationInfo> propertyCancellationInfo) {
            Intrinsics.checkNotNullParameter(propertyCancellationInfo, "propertyCancellationInfo");
            this.propertyCancellationInfo = propertyCancellationInfo;
        }

        @NotNull
        /* renamed from: a */
        public final List<PropertyCancellationInfo> m164762a() {
            return this.propertyCancellationInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PackageDetails) && Intrinsics.m123810e(this.propertyCancellationInfo, ((PackageDetails) other).propertyCancellationInfo);
        }

        public int hashCode() {
            return this.propertyCancellationInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "PackageDetails(propertyCancellationInfo=" + this.propertyCancellationInfo + ")";
        }
    }

    /* compiled from: LodgingProductCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmk/a$h;", "", "", "__typename", "Lmk/a$f;", "onMishopUIText", "<init>", "(Ljava/lang/String;Lmk/a$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmk/a$f;", "()Lmk/a$f;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mk.a$h, reason: from toString */
    public static final /* data */ class PropertyCancellationInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnMishopUIText onMishopUIText;

        public PropertyCancellationInfo(@NotNull String __typename, OnMishopUIText onMishopUIText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onMishopUIText = onMishopUIText;
        }

        /* renamed from: a, reason: from getter */
        public final OnMishopUIText getOnMishopUIText() {
            return this.onMishopUIText;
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
            if (!(other instanceof PropertyCancellationInfo)) {
                return false;
            }
            PropertyCancellationInfo propertyCancellationInfo = (PropertyCancellationInfo) other;
            return Intrinsics.m123810e(this.__typename, propertyCancellationInfo.__typename) && Intrinsics.m123810e(this.onMishopUIText, propertyCancellationInfo.onMishopUIText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnMishopUIText onMishopUIText = this.onMishopUIText;
            return iHashCode + (onMishopUIText == null ? 0 : onMishopUIText.hashCode());
        }

        @NotNull
        public String toString() {
            return "PropertyCancellationInfo(__typename=" + this.__typename + ", onMishopUIText=" + this.onMishopUIText + ")";
        }
    }

    /* compiled from: LodgingProductCardQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lmk/a$i;", "", "Lmk/a$d;", "lodgingProduct", "<init>", "(Lmk/a$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmk/a$d;", "()Lmk/a$d;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mk.a$i, reason: from toString */
    public static final /* data */ class PropertyInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingProduct lodgingProduct;

        public PropertyInfo(@NotNull LodgingProduct lodgingProduct) {
            Intrinsics.checkNotNullParameter(lodgingProduct, "lodgingProduct");
            this.lodgingProduct = lodgingProduct;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingProduct getLodgingProduct() {
            return this.lodgingProduct;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PropertyInfo) && Intrinsics.m123810e(this.lodgingProduct, ((PropertyInfo) other).lodgingProduct);
        }

        public int hashCode() {
            return this.lodgingProduct.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyInfo(lodgingProduct=" + this.lodgingProduct + ")";
        }
    }

    public LodgingProductCardQuery(@NotNull ContextInput context, @NotNull String propertyId, @NotNull PropertySearchCriteriaInput searchCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull SearchOfferInput searchOffer, @NotNull AbstractC46506w0<Boolean> includeCancellationInfo, @NotNull PropertyNaturalKeyInput propertyNaturalKeyInput) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(searchOffer, "searchOffer");
        Intrinsics.checkNotNullParameter(includeCancellationInfo, "includeCancellationInfo");
        Intrinsics.checkNotNullParameter(propertyNaturalKeyInput, "propertyNaturalKeyInput");
        this.context = context;
        this.propertyId = propertyId;
        this.searchCriteria = searchCriteria;
        this.shoppingContext = shoppingContext;
        this.searchOffer = searchOffer;
        this.includeCancellationInfo = includeCancellationInfo;
        this.propertyNaturalKeyInput = propertyNaturalKeyInput;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C87932b.f363952a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<Boolean> m164746b() {
        return this.includeCancellationInfo;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPropertyId() {
        return this.propertyId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final PropertyNaturalKeyInput getPropertyNaturalKeyInput() {
        return this.propertyNaturalKeyInput;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m164754a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final PropertySearchCriteriaInput getSearchCriteria() {
        return this.searchCriteria;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingProductCardQuery)) {
            return false;
        }
        LodgingProductCardQuery lodgingProductCardQuery = (LodgingProductCardQuery) other;
        return Intrinsics.m123810e(this.context, lodgingProductCardQuery.context) && Intrinsics.m123810e(this.propertyId, lodgingProductCardQuery.propertyId) && Intrinsics.m123810e(this.searchCriteria, lodgingProductCardQuery.searchCriteria) && Intrinsics.m123810e(this.shoppingContext, lodgingProductCardQuery.shoppingContext) && Intrinsics.m123810e(this.searchOffer, lodgingProductCardQuery.searchOffer) && Intrinsics.m123810e(this.includeCancellationInfo, lodgingProductCardQuery.includeCancellationInfo) && Intrinsics.m123810e(this.propertyNaturalKeyInput, lodgingProductCardQuery.propertyNaturalKeyInput);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final SearchOfferInput getSearchOffer() {
        return this.searchOffer;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<ShoppingContextInput> m164751g() {
        return this.shoppingContext;
    }

    public int hashCode() {
        return (((((((((((this.context.hashCode() * 31) + this.propertyId.hashCode()) * 31) + this.searchCriteria.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.searchOffer.hashCode()) * 31) + this.includeCancellationInfo.hashCode()) * 31) + this.propertyNaturalKeyInput.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b2a7190292bcceaf987ecf915be039dd00a0aeb6f6f68412d5a9df774fc9249c";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "LodgingProductCard";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C31240a.f117018a.m93146a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C87939i.f363973a.m276648a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "LodgingProductCardQuery(context=" + this.context + ", propertyId=" + this.propertyId + ", searchCriteria=" + this.searchCriteria + ", shoppingContext=" + this.shoppingContext + ", searchOffer=" + this.searchOffer + ", includeCancellationInfo=" + this.includeCancellationInfo + ", propertyNaturalKeyInput=" + this.propertyNaturalKeyInput + ")";
    }
}
