package fo;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import jo.DiscoveryItemsGroup;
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
import md0.DiscoveryRecommendationContextInput;
import md0.ki0;
import md0.nh0;
import md0.si0;
import md0.ti0;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p269go.C30422b2;
import p269go.C30497z1;
import p413lo.C44438d;
import qa.InterfaceC62145g;

/* compiled from: DiscoveryRecommendationsModuleQuery.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001c\b\u0086\b\u0018\u0000 H2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003461BW\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u0017J'\u0010!\u001a\u00020 2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b)\u0010\u0017J\u0010\u0010+\u001a\u00020*HÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010/\u001a\u00020\u001e2\b\u0010.\u001a\u0004\u0018\u00010-HÖ\u0003¢\u0006\u0004\b/\u00100R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b6\u00108\u001a\u0004\b9\u0010:R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b9\u0010;\u001a\u0004\b<\u0010=R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b<\u0010>\u001a\u0004\b?\u0010\u0017R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bA\u0010C\u001a\u0004\bD\u0010ER\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00128\u0006¢\u0006\f\n\u0004\bD\u0010F\u001a\u0004\b4\u0010G¨\u0006I"}, m122960d2 = {"Lfo/d;", "Lma/y0;", "Lfo/d$b;", "Lmd0/nh0;", "cardContentSize", "Lmd0/u40;", "ctx", "", "Lmd0/si0;", "input", "Lmd0/ki0;", "offeringType", "", "placementId", "Lmd0/ri0;", "recommendationContext", "Lmd0/ti0;", "strategy", "Lma/w0;", "configurationIdentifier", "<init>", "(Lmd0/nh0;Lmd0/u40;Ljava/util/List;Lmd0/ki0;Ljava/lang/String;Lmd0/ri0;Lmd0/ti0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/nh0;", "()Lmd0/nh0;", "b", "Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/u40;", "Ljava/util/List;", "d", "()Ljava/util/List;", "Lmd0/ki0;", "e", "()Lmd0/ki0;", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "Lmd0/ri0;", "g", "()Lmd0/ri0;", "Lmd0/ti0;", "h", "()Lmd0/ti0;", "Lma/w0;", "()Lma/w0;", "i", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fo.d, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DiscoveryRecommendationsModuleQuery implements InterfaceC46510y0<Data> {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final nh0 cardContentSize;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput ctx;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<si0> input;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final ki0 offeringType;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String placementId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final DiscoveryRecommendationContextInput recommendationContext;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final ti0 strategy;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> configurationIdentifier;

    /* compiled from: DiscoveryRecommendationsModuleQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lfo/d$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fo.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m82452a() {
            return "query DiscoveryRecommendationsModule($cardContentSize: DiscoveryCardContentSize!, $ctx: ContextInput!, $input: [DiscoveryRecommendationInputContext!]!, $offeringType: DiscoveryOfferingType!, $placementId: String!, $recommendationContext: DiscoveryRecommendationContextInput!, $strategy: DiscoveryRecommendationStrategy!, $configurationIdentifier: String) { recommendationsModule(contentSize: $cardContentSize, context: $ctx, input: $input, offeringType: $offeringType, placementId: $placementId, recommendationContext: $recommendationContext, strategy: $strategy, configurationIdentifier: $configurationIdentifier) { __typename ...discoveryItemsGroup } }  fragment discoveryHeading on DiscoveryHeading { title titleAccessibilityLabel subTitle subTitleAccessibilityLabel highlight highlightAccessibilityLabel }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment discoveryMessagingBanner on DiscoveryMessagingBanner { accessibility graphic { __typename ...UIGraphicFragment } text theme trailingIcon { __typename ...icon } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment discoverySecondaryHeading on DiscoverySecondaryHeading { __typename ... on DiscoveryMessagingBanner { __typename ...discoveryMessagingBanner } ... on EGDSPlainText { __typename ...egdsPlainText } }  fragment propertyDetailPOI on EGDSImageCard { __typename description id image { __typename aspectRatio url description } subTitle title }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsImageLink on EGDSImageLink { image { __typename ...image } egdsElementId action { __typename ...uiLinkAction } }  fragment egdsImageLinkCard on EGDSImageLinkCard { description egdsElementId subTitle title link { __typename ...egdsImageLink } }  fragment egdsImageCard on EGDSImageCard { description id image { __typename ...image } subTitle title }  fragment egdsCardCarouselItem on EGDSCardCarouselItem { id card { __typename ...propertyDetailPOI ...egdsStandardMessagingCard ...egdsImageLinkCard ...egdsImageCard } }  fragment egdsMediaCarouselItem on EGDSMediaCarouselItem { id media { media { __typename ... on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } } } } }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiButton on UIButton { __typename ...uiPrimaryButton ...uiSecondaryButton }  fragment carouselButton on CarouselButton { button { __typename ...uiButton } action { __typename ...uiLinkAction } }  fragment discoverMoreItem on DiscoverMoreItem { card { __typename ...egdsImageLinkCard } icon { __typename ...icon } id }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment homeTextLinkListItem on HomeTextLinkListItem { text subText action { __typename ...uiLinkAction } }  fragment egdsTextIconListItem on EGDSTextIconListItem { text style icon { __typename ...icon } nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsTextIconLinkListItem on EGDSTextIconLinkListItem { action { accessibility analytics { __typename ...clientSideAnalytics } resource { __typename ...uri } target } icon { __typename ...icon } text }  fragment egdsUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem ...homeTextLinkListItem ...egdsTextIconListItem ...egdsTextIconLinkListItem } __typename }  fragment egdsInlineDialogFooter on EGDSInlineDialogFooter { buttons { primary } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsBasicSectionHeading on EGDSBasicSectionHeading { heading { __typename ...egdsHeading } subheading graphic { __typename ...UIGraphicFragment } }  fragment valuePropositionBannerDisclosurePopover on ValuePropositionBannerDisclosurePopover { closeAnalytics { __typename ...clientSideAnalytics } details { __typename ...egdsUnorderedList } footer { __typename ...egdsInlineDialogFooter } header { __typename ...egdsBasicSectionHeading } }  fragment valuePropositionBannerDisclosure on ValuePropositionBannerDisclosure { content { __typename ...valuePropositionBannerDisclosurePopover } icon { __typename ...icon } openAnalytics { __typename ...clientSideAnalytics } }  fragment valuePropBannerCardItem on ValuePropBannerCardItem { card { __typename ...egdsStandardMessagingCard } disclosure { __typename ...valuePropositionBannerDisclosure } }  fragment propertyTypesOffersAction on PropertyTypesOffersAction { accessibility propertyTypesContext analytics { __typename ...clientSideAnalytics } view }  fragment homeCarouselItem on HomeCarouselItem { id egdsCard: card { __typename ...propertyDetailPOI ...egdsStandardMessagingCard ...egdsImageLinkCard ...egdsImageCard } homeAction { __typename ...propertyTypesOffersAction } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsCarousel on EGDSCarousel { carouselId items { __typename ...egdsCardCarouselItem ...egdsMediaCarouselItem ...carouselButton ...discoverMoreItem ...valuePropBannerCardItem ...homeCarouselItem } previousButton { __typename ...egdsButton } nextButton { __typename ...egdsButton } }  fragment egdsExpandoCardFragment on EGDSExpandoCard { collapseAnalytics { __typename ...clientSideAnalytics } collapsedLabel expandAnalytics { __typename ...clientSideAnalytics } expanded expandedLabel subtitle }  fragment discoveryContainer on DiscoveryContainer { itemsLayout { __typename ...egdsCarousel } wrapper { __typename ...egdsExpandoCardFragment } }  fragment egdsPlainTextFragment on EGDSPlainText { text }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment egdsSpannableTextFragment on EGDSSpannableText { text contents { __typename ...egdsPlainTextFragment ...egdsStylizedTextFragment } }  fragment discoveryAttribution on DiscoveryAttribution { closeContent { __typename ...egdsButton } content { __typename ...egdsSpannableTextFragment } showContent { __typename ...egdsButton } }  fragment discoveryMediaItem on DiscoveryMediaItem { attribution { __typename ...discoveryAttribution } media { __typename ... on Image { __typename ...image } } }  fragment discoveryMediaGallery on DiscoveryMediaGallery { carousel { __typename ...egdsCarousel } items { __typename ...discoveryMediaItem } }  fragment discoveryCardMedia on DiscoveryCardMedia { __typename ... on DiscoveryMediaItem { __typename ...discoveryMediaItem } ... on DiscoveryMediaGallery { __typename ...discoveryMediaGallery } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment adTransparencyButton on AdTransparencyButton { accessibility disabled primary size icon { __typename ...icon } analyticsPayload actionId }  fragment adTransparencyTrigger on AdTransparencyTrigger { adTransparencyId adTransparencyButton { __typename ...adTransparencyButton } adTransparencyOverlaySkeleton { title error { description icon { __typename ...icon } button { __typename ...uiPrimaryButton } allowedRetryAttempts exceededAttemptsMessage } } }  fragment discoveryCardBadges on DiscoveryCardBadges { heading { __typename ...egdsBadge } price { __typename ...egdsBadge } adBadge { __typename ...egdsStandardBadge ...adTransparencyTrigger } }  fragment discoveryIcon on Icon { description id theme token }  fragment discoveryEGDSTextIconList on EGDSTextIconList { listItems { style text icon { __typename ...discoveryIcon } nestedLevelOneList { __typename ...egdsNestedLevelOneList } } }  fragment discoveryAdditionalDescription on EGDSText { __typename ... on EGDSPlainText { __typename accessibility text } ... on EGDSText { text __typename } }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment egdsSpannableListItem on EGDSSpannableListItem { __typename text { __typename ...egdsSpannableText } }  fragment egdsSpannableList on EGDSSpannableList { __typename items { __typename ...egdsSpannableListItem } listType }  fragment discoveryDetailsList on DiscoveryDetailsList { __typename ... on EGDSBulletedList { listItems { text } } ... on EGDSTextIconList { __typename ...discoveryEGDSTextIconList } ... on EGDSUnorderedList { listItems { __typename ... on EGDSTextStandardListItem { text } ... on EGDSTextIconListItem { __typename text nestedLevelOneList { items { __typename ... on EGDSNestedLevelOneIconListItem { icon { __typename ...discoveryIcon } } } } } } } ... on EnrichedDetailsList { additionalDescription { __typename ...discoveryAdditionalDescription } list { __typename ... on EGDSTextIconList { __typename ...discoveryEGDSTextIconList } } } ... on EGDSSpannableList { __typename ...egdsSpannableList } }  fragment productRatingLink on ProductRatingLink { action { text } link { __typename ...egdsStandardLink } }  fragment discoveryRatingSummary on ProductRatingSummary { accessibilityLabel icon { __typename ...icon } primary secondary supportingMessages { __typename ... on EGDSPlainText { text } ... on ProductRatingLink { __typename ...productRatingLink } } theme }  fragment propertyPriceOption on PropertyPriceOption { strikeOut { amount formatted } accessibilityLabel disclaimer { value } priceDisclaimer { content primaryUIButton { accessibility primary } } formattedDisplayPrice displayPrice { formatted } }  fragment money on Money { amount currencyInfo { code symbol } formatted }  fragment displayPrice on DisplayPrice { disclaimer { content title primaryUIButton { __typename ...uiPrimaryButton } } price { formatted accessibilityLabel } role }  fragment lodgingEnrichedMessageActionTrigger on ShoppingActionTrigger { actionId triggerType }  fragment badge on Badge { text theme_temp icon_temp { __typename ...icon } mark { __typename ...mark } }  fragment lodgingEnrichedMessage on LodgingEnrichedMessage { accessibilityLabel actions { __typename ...lodgingEnrichedMessageActionTrigger } icon { __typename ...icon } mark { id description } state value badge { __typename ...badge } }  fragment priceDisplayMessage on PriceDisplayMessage { lineItems { __typename ...displayPrice ...lodgingEnrichedMessage } }  fragment propertyPrice on PropertyPrice { options { __typename ...propertyPriceOption } lead { __typename ...money } roomNightMessage strikeOut { __typename ...money } displayMessages { __typename ...priceDisplayMessage } multiItemPriceToken strikeOutType total { amount } priceMessaging { __typename ...lodgingEnrichedMessage } reassuranceMessage { __typename ...lodgingEnrichedMessage } }  fragment date on Date { day month year }  fragment dateRange on DateRange { end { __typename ...date } start { __typename ...date } }  fragment tripsSaveActivityAttributes on TripsSaveActivityAttributes { dateRange { __typename ...dateRange } regionId }  fragment propertyRoom on PropertyRoom { childAges numberOfAdults }  fragment tripsSaveStayAttributes on TripsSaveStayAttributes { checkInDate { __typename ...date } checkoutDate { __typename ...date } regionId roomConfiguration { __typename ...propertyRoom } }  fragment flightsJourneyCriteria on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferences on FlightsSearchPreferences { advancedFilters airline cabinClass }  fragment primaryFlightCriteria on PrimaryFlightCriteria { journeyCriterias { __typename ...flightsJourneyCriteria } searchPreferences { __typename ...flightsSearchPreferences } travelers { age type } tripType }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment flightSearchCriteria on FlightSearchCriteria { primary { __typename ...primaryFlightCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment tripsSaveFlightSearchAttributes on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment tripsSaveCarOfferAttributes on TripsSaveCarOfferAttributes { categoryCode fuelAcCode offerToken searchCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } transmissionDriveCode typeCode vendorCode }  fragment tripsSavePackageAttributes on TripsSavePackageAttributes { packageOfferId sessionId }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsSaveItemProperties on TripsSaveItemProperties { accessibility analytics { __typename ...uisPrimeClientSideAnalytics } }  fragment tripsSaveItemHeartView on TripSaveItemHeartView { heartOutlineType }  fragment tripsSaveItemButtonView on TripSaveItemButtonView { button { __typename ...uiPrimaryButton ...uiSecondaryButton } }  fragment TripsCoachmark on TripsCoachmark { body button { __typename ...uiPrimaryButton } dismissEventAnalytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } title }  fragment tripsSaveItem on TripsSaveItem { attributes { __typename ...tripsSaveActivityAttributes ...tripsSaveStayAttributes ...tripsSaveFlightSearchAttributes ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } initialChecked itemId remove { __typename ...tripsSaveItemProperties } save { __typename ...tripsSaveItemProperties } source subscriptionAttributes { anchorPrice } viewType { __typename ...tripsSaveItemHeartView ...tripsSaveItemButtonView } coachmark { __typename ...TripsCoachmark } }  fragment discoveryClientSideAnalytics on ClientSideAnalytics { eventType linkName referrerId uisPrimeMessages { messageContent schemaName } urls }  fragment discoveryUILinkAction on UILinkAction { accessibility analytics { __typename ...discoveryClientSideAnalytics } resource { __typename ...uri } target useRelativePath }  fragment egdsIconRating on EGDSIconRating { rating accessibility icon { __typename ...icon } }  fragment discoveryProductUniqueness on DiscoveryProductUniqueness { details { __typename ...egdsSpannableList } }  fragment discoveryDSSecondaryButtonFragment on DiscoverySecondaryButton { primary action { __typename ... on DemandSurgeOpenSheetAction { analytics { __typename ...discoveryClientSideAnalytics } } } }  fragment discoveryButtonFragment on DiscoveryButton { __typename ...discoveryDSSecondaryButtonFragment }  fragment demandSurgeSheetFragment on EGDSSheet { sheetTypes { sheetType viewSize } closeAnalytics { __typename ...discoveryClientSideAnalytics } closeText }  fragment demandSurgeBusiestEventDateSectionFragment on DemandSurgeBusiestEventDateSection { badge { __typename ...egdsBadge } busiestEventDate }  fragment demandSurgeEventInformationAndLabelsSectionFragment on DemandSurgeEventInformationAndLabelsSection { busiestEventDateSection { __typename ...demandSurgeBusiestEventDateSectionFragment } eventDescription eventLabels { __typename ...egdsBadge } eventTitle }  fragment discoveryText on DiscoveryText { __typename ... on EGDSParagraph { __typename ...egdsParagraph } ... on EGDSGraphicText { __typename ...egdsGraphicText } ... on EGDSPlainText { __typename ...egdsPlainText } ... on EGDSSpannableText { __typename ...egdsSpannableText } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment demandSurgeContentSectionFragment on DemandSurgeContentSection { graphic { __typename ...UIGraphicFragment } primary rightIcon { __typename ...iconFragment } secondaries { __typename ...discoveryText } }  fragment demandSurgeContentItemFragment on DemandSurgeContentItem { __typename ...demandSurgeContentSectionFragment }  fragment demandSurgeTripTrendsCardFragment on DemandSurgeTripTrendsCard { action { __typename ...discoveryUILinkAction } contentItems { __typename ...demandSurgeContentItemFragment } }  fragment demandSurgeTripTrendsSectionFragment on DemandSurgeTripTrendsSection { primary secondaries { __typename ...discoveryText } tripTrendsCards { __typename ...demandSurgeTripTrendsCardFragment } }  fragment demandSurgeSheetContentFragment on DemandSurgeSheetContent { eventInformationAndLabels { __typename ...demandSurgeEventInformationAndLabelsSectionFragment } tripTrends { __typename ...demandSurgeTripTrendsSectionFragment } }  fragment demandSurgeDetailedContentFragment on DemandSurgeDetailedContent { button { __typename ...discoveryButtonFragment } sheet { __typename ...demandSurgeSheetFragment } sheetContent { __typename ...demandSurgeSheetContentFragment } }  fragment demandSurgeCard on DemandSurgeCard { detailedContent { __typename ...demandSurgeDetailedContentFragment } dismiss { accessibility analytics { __typename ...discoveryClientSideAnalytics } } graphic { __typename ...UIGraphicFragment } impressionTracking { __typename ...discoveryClientSideAnalytics } primary secondaries { __typename ...discoveryText } }  fragment genericDismissibleDiscoveryCardContext on GenericDismissibleDiscoveryCardContext { elementId ttl { day month year } }  fragment bundleAndSaveOpenSheetActionFragment on BundleAndSaveOpenSheetAction { accessibility analytics { __typename ...clientSideAnalytics } clickAnalytics }  fragment demandSurgeOpenSheetActionFragment on DemandSurgeOpenSheetAction { accessibility analytics { __typename ...clientSideAnalytics } }  fragment discoveryUILinkActionFragment on DiscoveryUILinkAction { accessibility clickAnalytics resource { __typename ...uri } target }  fragment discoveryButtonActionFragment on DiscoveryButtonAction { __typename ...uiLinkAction ...bundleAndSaveOpenSheetActionFragment ...demandSurgeOpenSheetActionFragment ...discoveryUILinkActionFragment }  fragment discoveryPrimaryButtonFragment on DiscoveryPrimaryButton { primary action { __typename ...discoveryButtonActionFragment } }  fragment discoverySecondaryButtonFragment on DiscoverySecondaryButton { primary action { __typename ...discoveryButtonActionFragment } }  fragment genericDismissibleDiscoverButtonFragment on DiscoveryButton { __typename ...discoveryPrimaryButtonFragment ...discoverySecondaryButtonFragment }  fragment genericDismissibleDiscoverySheetFragment on EGDSSheet { sheetTypes { sheetType viewSize } closeAnalytics { __typename ...clientSideAnalytics } closeText }  fragment genericDismissibleDiscoverySheetToolbar on EGDSToolbar { navigation { analytics { __typename ...clientSideAnalytics } } title { primary } }  fragment bundleAndSaveSheetContentFragment on BundleAndSaveSheetContent { button { __typename ...genericDismissibleDiscoverButtonFragment } closeSheetAnalytics secondaries { __typename ...discoveryText } toolbar { __typename ...genericDismissibleDiscoverySheetToolbar } }  fragment genericDismissibleDiscoveryDetailedContent on GenericDismissibleDiscoveryDetailedContent { button { __typename ...genericDismissibleDiscoverButtonFragment } sheet { __typename ...genericDismissibleDiscoverySheetFragment } sheetContent { __typename ...bundleAndSaveSheetContentFragment ...demandSurgeSheetContentFragment } }  fragment genericDismissibleDiscoveryCard on GenericDismissibleDiscoveryCard { backgroundTheme cardContext { __typename ...genericDismissibleDiscoveryCardContext } detailedContent { __typename ...genericDismissibleDiscoveryDetailedContent } dismiss { accessibility analytics { __typename ...clientSideAnalytics } } graphic { __typename ...UIGraphicFragment } impressionAnalytics impressionTracking { __typename ...clientSideAnalytics } primary secondaries { __typename ...discoveryText } }  fragment discoveryCard on DiscoveryCard { __typename ... on GenericDiscoveryCard { __typename id heading { __typename ...discoveryHeading } media { __typename ...discoveryCardMedia } badges { __typename ...discoveryCardBadges } detailsList { __typename ...discoveryDetailsList } rating { __typename ...discoveryRatingSummary } legacyPrice { __typename ...propertyPrice } tripSaveItem { __typename ...tripsSaveItem } impression { __typename ...discoveryClientSideAnalytics } render { __typename ...discoveryClientSideAnalytics } cardAction { __typename ...discoveryUILinkAction } starRating { __typename ...egdsIconRating } uniqueness { __typename ...discoveryProductUniqueness } } ... on DemandSurgeCard { __typename ...demandSurgeCard } ... on EGDSImageLinkCard { __typename ...egdsImageLinkCard } ... on GenericDismissibleDiscoveryCard { __typename ...genericDismissibleDiscoveryCard } }  fragment discoveryStandardLink on EGDSStandardLink { text disabled size iconPosition icon { __typename ...icon } action { accessibility resource { __typename ...uri } target analytics { __typename ...discoveryClientSideAnalytics } } }  fragment egdsText on EGDSText { text }  fragment footerPlainTextFragment on EGDSPlainText { text accessibility }  fragment footerTitleSpannableText on EGDSSpannableText { text inlineContent { __typename ... on EGDSStylizedText { __typename ...egdsStylizedTextFragment } ... on EGDSPlainText { __typename ...footerPlainTextFragment } } }  fragment discoveryFooterSection on DiscoveryFooterSection { action { __typename ... on EGDSStandardLink { __typename ...discoveryStandardLink } } disclaimerText { __typename ...egdsText } subtitle { __typename ...egdsText } title { __typename ...footerTitleSpannableText } }  fragment discoverySlimCard on DiscoverySlimCard { action { __typename ... on UILinkAction { __typename ...uiLinkAction } } graphic { __typename ...UIGraphicFragment } impressionTracking { __typename ...clientSideAnalytics } primary rightIcon { __typename ...iconFragment } secondaries { __typename ... on EGDSGraphicText { __typename ...egdsGraphicText } ... on EGDSPlainText { __typename ...egdsPlainText } } }  fragment discoveryFooter on DiscoveryFooter { __typename ... on DiscoveryFooterSection { __typename ...discoveryFooterSection } ... on DiscoverySlimCard { __typename ...discoverySlimCard } }  fragment discoveryItemsGroup on DiscoveryItemsGroup { heading { __typename ...discoveryHeading } secondaryHeading { __typename ...discoverySecondaryHeading } container { __typename ... on EGDSCarousel { __typename ...egdsCarousel } ... on DiscoveryContainer { __typename ...discoveryContainer } } cards { __typename ...discoveryCard } impression { __typename ...discoveryClientSideAnalytics } footer { __typename ...discoveryFooter } footerLink { __typename ...discoveryStandardLink } }";
        }

        public Companion() {
        }
    }

    /* compiled from: DiscoveryRecommendationsModuleQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lfo/d$b;", "Lma/y0$a;", "Lfo/d$c;", "recommendationsModule", "<init>", "(Lfo/d$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lfo/d$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfo/d$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fo.d$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final RecommendationsModule recommendationsModule;

        public Data(RecommendationsModule recommendationsModule) {
            this.recommendationsModule = recommendationsModule;
        }

        /* renamed from: a, reason: from getter */
        public final RecommendationsModule getRecommendationsModule() {
            return this.recommendationsModule;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.recommendationsModule, ((Data) other).recommendationsModule);
        }

        public int hashCode() {
            RecommendationsModule recommendationsModule = this.recommendationsModule;
            if (recommendationsModule == null) {
                return 0;
            }
            return recommendationsModule.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(recommendationsModule=" + this.recommendationsModule + ")";
        }
    }

    /* compiled from: DiscoveryRecommendationsModuleQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lfo/d$c;", "", "", "__typename", "Ljo/y5;", "discoveryItemsGroup", "<init>", "(Ljava/lang/String;Ljo/y5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/y5;", "()Ljo/y5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fo.d$c, reason: from toString */
    public static final /* data */ class RecommendationsModule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryItemsGroup discoveryItemsGroup;

        public RecommendationsModule(@NotNull String __typename, @NotNull DiscoveryItemsGroup discoveryItemsGroup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryItemsGroup, "discoveryItemsGroup");
            this.__typename = __typename;
            this.discoveryItemsGroup = discoveryItemsGroup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryItemsGroup getDiscoveryItemsGroup() {
            return this.discoveryItemsGroup;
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
            if (!(other instanceof RecommendationsModule)) {
                return false;
            }
            RecommendationsModule recommendationsModule = (RecommendationsModule) other;
            return Intrinsics.m123810e(this.__typename, recommendationsModule.__typename) && Intrinsics.m123810e(this.discoveryItemsGroup, recommendationsModule.discoveryItemsGroup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryItemsGroup.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecommendationsModule(__typename=" + this.__typename + ", discoveryItemsGroup=" + this.discoveryItemsGroup + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DiscoveryRecommendationsModuleQuery(@NotNull nh0 cardContentSize, @NotNull ContextInput ctx, @NotNull List<? extends si0> input, @NotNull ki0 offeringType, @NotNull String placementId, @NotNull DiscoveryRecommendationContextInput recommendationContext, @NotNull ti0 strategy, @NotNull AbstractC46506w0<String> configurationIdentifier) {
        Intrinsics.checkNotNullParameter(cardContentSize, "cardContentSize");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(offeringType, "offeringType");
        Intrinsics.checkNotNullParameter(placementId, "placementId");
        Intrinsics.checkNotNullParameter(recommendationContext, "recommendationContext");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(configurationIdentifier, "configurationIdentifier");
        this.cardContentSize = cardContentSize;
        this.ctx = ctx;
        this.input = input;
        this.offeringType = offeringType;
        this.placementId = placementId;
        this.recommendationContext = recommendationContext;
        this.strategy = strategy;
        this.configurationIdentifier = configurationIdentifier;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final nh0 getCardContentSize() {
        return this.cardContentSize;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C30497z1.f113930a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m82445b() {
        return this.configurationIdentifier;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ContextInput getCtx() {
        return this.ctx;
    }

    @NotNull
    /* renamed from: d */
    public final List<si0> m82447d() {
        return this.input;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m82452a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final ki0 getOfferingType() {
        return this.offeringType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryRecommendationsModuleQuery)) {
            return false;
        }
        DiscoveryRecommendationsModuleQuery discoveryRecommendationsModuleQuery = (DiscoveryRecommendationsModuleQuery) other;
        return this.cardContentSize == discoveryRecommendationsModuleQuery.cardContentSize && Intrinsics.m123810e(this.ctx, discoveryRecommendationsModuleQuery.ctx) && Intrinsics.m123810e(this.input, discoveryRecommendationsModuleQuery.input) && this.offeringType == discoveryRecommendationsModuleQuery.offeringType && Intrinsics.m123810e(this.placementId, discoveryRecommendationsModuleQuery.placementId) && Intrinsics.m123810e(this.recommendationContext, discoveryRecommendationsModuleQuery.recommendationContext) && this.strategy == discoveryRecommendationsModuleQuery.strategy && Intrinsics.m123810e(this.configurationIdentifier, discoveryRecommendationsModuleQuery.configurationIdentifier);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getPlacementId() {
        return this.placementId;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final DiscoveryRecommendationContextInput getRecommendationContext() {
        return this.recommendationContext;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final ti0 getStrategy() {
        return this.strategy;
    }

    public int hashCode() {
        return (((((((((((((this.cardContentSize.hashCode() * 31) + this.ctx.hashCode()) * 31) + this.input.hashCode()) * 31) + this.offeringType.hashCode()) * 31) + this.placementId.hashCode()) * 31) + this.recommendationContext.hashCode()) * 31) + this.strategy.hashCode()) * 31) + this.configurationIdentifier.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "82ffa9c18f49a020201c30c4ed29d33b6faa2e35ea6c9512e7b9d4e8fe61f6e9";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "DiscoveryRecommendationsModule";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C44438d.f178421a.m139887a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C30422b2.f113785a.m90861a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "DiscoveryRecommendationsModuleQuery(cardContentSize=" + this.cardContentSize + ", ctx=" + this.ctx + ", input=" + this.input + ", offeringType=" + this.offeringType + ", placementId=" + this.placementId + ", recommendationContext=" + this.recommendationContext + ", strategy=" + this.strategy + ", configurationIdentifier=" + this.configurationIdentifier + ")";
    }

    public /* synthetic */ DiscoveryRecommendationsModuleQuery(nh0 nh0Var, ContextInput contextInput, List list, ki0 ki0Var, String str, DiscoveryRecommendationContextInput discoveryRecommendationContextInput, ti0 ti0Var, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(nh0Var, contextInput, list, ki0Var, str, discoveryRecommendationContextInput, ti0Var, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
