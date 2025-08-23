package p556qy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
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
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.PropertyDateRangeInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingContextInput;
import md0.dc0;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p588ry.C66833u2;
import p588ry.C66841w2;
import qa.InterfaceC62145g;
import sy.PropertyCleanliness;
import sy.PropertyDetailsReviewSummary;
import sy.PropertyExperimental;
import sy.PropertySaveTripItem;
import sy.PropertySummaryAmenities;
import sy.PropertySummaryBanner;
import sy.PropertySummaryChatbot;
import sy.PropertySummaryHeader;
import sy.PropertySummaryMapTrigger;
import sy.PropertySummarySpaceOverview;
import uy.C76807s;

/* compiled from: PropertySummaryQuery.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u0000 82\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000303-B_\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0007\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b%\u0010\u0013J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020\u001a2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u0013R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b3\u00105R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b0\u00105R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00078\u0006¢\u0006\f\n\u0004\b6\u00104\u001a\u0004\b6\u00105R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00078\u0006¢\u0006\f\n\u0004\b7\u00104\u001a\u0004\b7\u00105¨\u00069"}, m122960d2 = {"Lqy/s;", "Lma/y0;", "Lqy/s$b;", "Lmd0/u40;", "context", "", "propertyId", "Lma/w0;", "Lmd0/k03;", "dateRange", "Lmd0/dc0;", "damageLiability", "Lmd0/w23;", "searchCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "<init>", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "e", PhoneLaunchActivity.TAG, "g", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qy.s, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertySummaryQuery implements InterfaceC46510y0<Data> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final int f252935h = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String propertyId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertyDateRangeInput> dateRange;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<dc0> damageLiability;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* compiled from: PropertySummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lqy/s$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.s$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m197396a() {
            return "query PropertySummary($context: ContextInput!, $propertyId: String!, $dateRange: PropertyDateRangeInput, $damageLiability: DamageLiability, $searchCriteria: PropertySearchCriteriaInput, $shoppingContext: ShoppingContextInput) { propertyInfo(context: $context, searchCriteria: $searchCriteria, propertyId: $propertyId, shoppingContext: $shoppingContext) { __typename ...propertyInfo ...propertySummaryBanner ...propertySummaryHeader ...propertyDetailsReviewSummary ...propertySummarySpaceOverview ...propertySummaryAmenities ...propertyCleanliness ...propertySummaryMapTrigger ...propertySummaryChatbot ...propertySaveTripItem ...propertyExperimental } }  fragment propertyInfo on PropertyInfo { summary { fees { mandatory { body title } optional { body title } } id name } telesales { telesalesNumber { phoneNumber value } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment propertySummaryBanner on PropertyInfo { summary { bannerMessageCard { __typename ...egdsStandardMessagingCard } } }  fragment egdsIconRating on EGDSIconRating { rating accessibility icon { __typename ...icon } }  fragment propertyOverview on PropertyOverview { vipMessaging inventoryType accessibilityLabel label propertyRating { __typename ...egdsIconRating } }  fragment lodgingEnrichedMessageActionTrigger on ShoppingActionTrigger { actionId triggerType }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment badge on Badge { text theme_temp icon_temp { __typename ...icon } mark { __typename ...mark } }  fragment lodgingEnrichedMessage on LodgingEnrichedMessage { accessibilityLabel actions { __typename ...lodgingEnrichedMessageActionTrigger } icon { __typename ...icon } mark { id description } state value badge { __typename ...badge } }  fragment propertySummaryHeader on PropertyInfo { summary { id name latinAlphabetName tagline starRatingIcon { token } overview { __typename ...propertyOverview } featuredMessages { __typename ...lodgingEnrichedMessage } } }  fragment propertyDetailsReviewSummary on PropertyInfo { propertyDetails { reviewSummary { overallScoreWithDescriptionA11y { value icon { __typename ...icon } accessibilityLabel subtexts state } reviewDisclaimerHeading reviewDisclaimerLabel reviewDisclaimerAccessibilityLabel reviewDisclaimerValues { text } strategy } } }  fragment propertyInfoContentHeader on LodgingHeader { text subText mark { __typename ...mark } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment reviewSummaryHighlight on ReviewSummaryHighlight { header { __typename ...egdsGraphicText } content }  fragment highlight on Highlights { icon { __typename ...icon } reviewSummaryHighlight { __typename ...reviewSummaryHighlight } clickAnalytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsThemeProviderConfig on EGDSThemeProviderConfig { isGradient isThemeBase themeProviderColor }  fragment egdsThemeProvider on EGDSThemeProvider { isColorThemeContainer darkMode { __typename ...egdsThemeProviderConfig } lightMode { __typename ...egdsThemeProviderConfig } }  fragment propertyInfoContentItem on PropertyInfoItem { text state background primary { __typename ...egdsGraphicText } moreInfo icon { __typename ...icon } subItems { listItems { text } } highlights { __typename ...highlight } themeProvider { __typename ...egdsThemeProvider } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsHeading on EGDSHeading { text headingType }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment loyaltySpannableText on EGDSSpannableText { inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedTextFragment } text }  fragment propertyInfoContentItems on PropertyInfoContent { infoItems { __typename ...propertyInfoContentItem ...loyaltySpannableText } items { __typename ...propertyInfoContentItem } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment lodgingAdaptExEvent on LodgingAdaptExEvent { banditDisplayed eventTarget eventType payloadId }  fragment lodgingAdaptExAnalyticsEvent on LodgingAdaptExAnalyticsEvent { campaignId clientSideAnalytics { __typename ...uisPrimeClientSideAnalytics } events { __typename ...lodgingAdaptExEvent } }  fragment lodgingDialogToolbar on LodgingDialogToolbar { icon { __typename ...icon } title clientSideAnalytics { __typename ...clientSideAnalytics } }  fragment lodgingDialogTriggerMessage on LodgingDialogTriggerMessage { clientSideAnalytics { __typename ...clientSideAnalytics } icon { __typename ...icon } theme value secondaryValue accessibilityLabel }  fragment propertyInfoContent on PropertyInfoContent { __typename header { __typename ...propertyInfoContentHeader } icon { __typename ...icon } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } jumpLink { icon { __typename ...icon } localizedName } ...propertyInfoContentItems adaptExAttemptEvents { __typename ...lodgingAdaptExAnalyticsEvent } seeMoreAction { __typename ... on MoreInfoDialog { dialog { __typename ...lodgingDialogToolbar } trigger { __typename ...lodgingDialogTriggerMessage } } } adaptExSuccessEvents { __typename ...lodgingAdaptExAnalyticsEvent } }  fragment propertySummarySpaceOverview on PropertyInfo { summary { spaceOverview { __typename ...propertyInfoContent } } }  fragment propertyContentSectionHeader on LodgingHeader { text subText icon { __typename ...icon } headerImage { description url } }  fragment propertyContentExpandoButton on LodgingButton { text accessibilityLabel analytics { __typename ...clientSideAnalytics } }  fragment propertyContentExpando on LodgingExpando { expandButton { __typename ...propertyContentExpandoButton } collapseButton { __typename ...propertyContentExpandoButton } items lines }  fragment egdsExpandoPeekFragment on EGDSExpandoPeek { expandedLabel collapsedLabel expanded collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } expandedAccessibilityText collapsedAccessibilityText items lines }  fragment propertyContentLodgingLinkMessage on LodgingLinkMessage { icon { __typename ...icon } link { referrerId uri { relativePath value } target clientSideAnalytics { __typename ...clientSideAnalytics } } value accessibilityLabel }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment propertyContentItemImages on PropertyContentItemImages { contents { image { __typename ...image } } }  fragment propertyContentItemMarkup on PropertyContentItemMarkup { content { text markupType } }  fragment propertyContentText on PropertyContentText { primary { value subtexts accessibilityLabel badge { __typename ...badge } icon { __typename ...icon } state egdsMark { __typename ...mark } } secondary { value } }  fragment propertyContentItemText on PropertyContentItemText { content { __typename ...propertyContentText } }  fragment propertyContentItemTexts on PropertyContentItemTexts { contents { __typename ...propertyContentText } }  fragment propertyContentItemGraphics on PropertyContentItemGraphics { graphicsV2 { __typename ... on Icon { id description title token } } }  fragment propertyContentLeadingGraphic on PropertyImage { alt image { description url } onClickAction { __typename ... on PropertyImageDetailDialogAction { scrollPageToRef trigger { accessibility analytics { __typename ...clientSideAnalytics } } } } }  fragment lodgingMediaItem on LodgingMediaItem { media { __typename ... on Image { __typename ...image thumbnailClickAnalytics { __typename ...clientSideAnalytics } } } mediaFit }  fragment lodgingGalleryCarousel on LodgingGalleryCarousel { accessibilityHeadingText media { __typename id trackingId ...lodgingMediaItem } intersectionAnalytics { __typename ...uisPrimeClientSideAnalytics } imageClickAnalytics { __typename ...uisPrimeClientSideAnalytics } nextButtonText previousButtonText navClickAnalytics { __typename ...clientSideAnalytics } adaptExAnalyticsAttemptEvents { __typename ...lodgingAdaptExAnalyticsEvent } adaptExAnalyticsSuccessEvents { __typename ...lodgingAdaptExAnalyticsEvent } }  fragment propertyContent on PropertyContent { maxColumns header { __typename ...propertyContentSectionHeader } expando { __typename ...propertyContentExpando } expandoPeek { __typename ...egdsExpandoPeekFragment } items { __typename ...propertyContentLodgingLinkMessage ...propertyContentItemImages ...propertyContentItemMarkup ...propertyContentItemText ...propertyContentItemTexts ...propertyContentItemGraphics } leadingGraphic { __typename ... on PropertyImage { __typename ...propertyContentLeadingGraphic } ... on LodgingGalleryCarousel { __typename ...lodgingGalleryCarousel } } }  fragment propertyTakeoverAmenities on PropertyTakeoverAmenities { amenityClosures { __typename ...propertyInfoContent } highlight { __typename ...propertyInfoContent } property { __typename ...propertyInfoContent } }  fragment amenitiesLinkFragment on PropertyAmenities { amenitiesDialog { trigger { value icon { __typename ...icon } clientSideAnalytics { __typename ...clientSideAnalytics } } toolbar { title } } takeover { __typename ...propertyTakeoverAmenities } }  fragment propertySummaryAmenities on PropertyInfo { summary { amenities(searchCriteria: $searchCriteria) { __typename topAmenities { __typename ...propertyInfoContent } propertyContentPreferences { __typename ...propertyContent } ...amenitiesLinkFragment amenitiesAdaptExSuccessEvents { __typename ...lodgingAdaptExAnalyticsEvent } } } }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment lodgingHeader on LodgingHeader { icon { __typename ...icon } badge { __typename ...badge } egdsStandardBadge { __typename ...egdsStandardBadge } text subText }  fragment egdsDialogToolbar on EGDSDialogToolbar { closeText title }  fragment egdsFullScreenDialog on EGDSFullScreenDialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { __typename ...egdsDialogToolbar } }  fragment propertyContentSectionDialog on PropertyContentSectionDialog { trigger { analytics { linkName referrerId } message } content { inlineContent { __typename ... on EGDSText { text } } } dialog { __typename ...egdsFullScreenDialog } }  fragment propertyContentSectionDetailedDialog on PropertyContentSectionDetailedDialog { dialog { __typename ...egdsFullScreenDialog } trigger { analytics { __typename ...clientSideAnalytics } message } }  fragment propertyContentSectionListTypeDialog on PropertyContentSectionListTypeDialog { listContent: content { __typename ...propertyInfoContent } dialog { __typename ...egdsFullScreenDialog } trigger { analytics { __typename ...clientSideAnalytics } message } }  fragment lodgingLinkMessage on LodgingLinkMessage { accessibilityLabel value link { clientSideAnalytics { __typename ...clientSideAnalytics } uri { value } } icon { __typename ...icon } }  fragment propertyContentSectionAction on PropertyContentSectionAction { __typename ... on PropertyContentSectionDialog { __typename ...propertyContentSectionDialog } ... on PropertyContentSectionDetailedDialog { __typename ...propertyContentSectionDetailedDialog } ... on PropertyContentSectionListTypeDialog { __typename ...propertyContentSectionListTypeDialog } ... on LodgingLinkMessage { __typename ...lodgingLinkMessage } }  fragment propertyContentSectionGroup on PropertyContentSectionGroup { sectionId sectionName sections { sectionId sectionName header { __typename ...lodgingHeader } bodySubSections { maxColumns header { text subText } elementsV2 { maxColumns elements { __typename ...propertyContent ...egdsStandardMessagingCard } } expando { __typename ...propertyContentExpando } actions { __typename ...propertyContentSectionAction } } expandoBodySubSections: expando { __typename ...propertyContentExpando } expandoPeek { __typename ...egdsExpandoPeekFragment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } action { __typename ...propertyContentSectionAction } } expando { __typename ...propertyContentExpando } expandoPeek { __typename ...egdsExpandoPeekFragment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } themeProvider { __typename ...egdsThemeProvider } action { __typename ...propertyContentSectionAction } }  fragment propertyCleanliness on PropertyInfo { propertyContentSectionGroups(damageLiability: $damageLiability, dateRange: $dateRange, searchCriteria: $searchCriteria) { cleanliness { __typename ...propertyContentSectionGroup } } }  fragment coordinates on Coordinates { latitude longitude }  fragment propertyLocation on PropertyLocation { address { addressLine city province countryCode firstAddressLine secondAddressLine } parentRegion { name } coordinates { __typename ...coordinates } multiCityRegion { id } }  fragment propertySummaryMapTrigger on PropertyInfo { summary { location { __typename ...propertyLocation } } }  fragment propertySummaryChatbot on PropertyInfo { summary { lodgingChatbot { header { text } action { primary analytics { __typename ...clientSideAnalytics } } content } } }  fragment date on Date { day month year }  fragment dateRange on DateRange { end { __typename ...date } start { __typename ...date } }  fragment tripsSaveActivityAttributes on TripsSaveActivityAttributes { dateRange { __typename ...dateRange } regionId }  fragment propertyRoom on PropertyRoom { childAges numberOfAdults }  fragment tripsSaveStayAttributes on TripsSaveStayAttributes { checkInDate { __typename ...date } checkoutDate { __typename ...date } regionId roomConfiguration { __typename ...propertyRoom } }  fragment flightsJourneyCriteria on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferences on FlightsSearchPreferences { advancedFilters airline cabinClass }  fragment primaryFlightCriteria on PrimaryFlightCriteria { journeyCriterias { __typename ...flightsJourneyCriteria } searchPreferences { __typename ...flightsSearchPreferences } travelers { age type } tripType }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment flightSearchCriteria on FlightSearchCriteria { primary { __typename ...primaryFlightCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment tripsSaveFlightSearchAttributes on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment tripsSaveCarOfferAttributes on TripsSaveCarOfferAttributes { categoryCode fuelAcCode offerToken searchCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } transmissionDriveCode typeCode vendorCode }  fragment tripsSavePackageAttributes on TripsSavePackageAttributes { packageOfferId sessionId }  fragment tripsSaveItemProperties on TripsSaveItemProperties { accessibility analytics { __typename ...uisPrimeClientSideAnalytics } }  fragment tripsSaveItemHeartView on TripSaveItemHeartView { heartOutlineType }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment tripsSaveItemButtonView on TripSaveItemButtonView { button { __typename ...uiPrimaryButton ...uiSecondaryButton } }  fragment TripsCoachmark on TripsCoachmark { body button { __typename ...uiPrimaryButton } dismissEventAnalytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } title }  fragment tripsSaveItem on TripsSaveItem { attributes { __typename ...tripsSaveActivityAttributes ...tripsSaveStayAttributes ...tripsSaveFlightSearchAttributes ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } initialChecked itemId remove { __typename ...tripsSaveItemProperties } save { __typename ...tripsSaveItemProperties } source subscriptionAttributes { anchorPrice } viewType { __typename ...tripsSaveItemHeartView ...tripsSaveItemButtonView } coachmark { __typename ...TripsCoachmark } }  fragment propertySaveTripItem on PropertyInfo { saveTripItem(searchCriteria: $searchCriteria) { __typename ...tripsSaveItem } }  fragment propertyExperimental on PropertyInfo { experimental { pageLayoutExperimentalFeature { templateName } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PropertySummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lqy/s$b;", "Lma/y0$a;", "Lqy/s$c;", "propertyInfo", "<init>", "(Lqy/s$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lqy/s$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lqy/s$c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.s$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyInfo propertyInfo;

        public Data(@NotNull PropertyInfo propertyInfo) {
            Intrinsics.checkNotNullParameter(propertyInfo, "propertyInfo");
            this.propertyInfo = propertyInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyInfo getPropertyInfo() {
            return this.propertyInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.propertyInfo, ((Data) other).propertyInfo);
        }

        public int hashCode() {
            return this.propertyInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(propertyInfo=" + this.propertyInfo + ")";
        }
    }

    /* compiled from: PropertySummaryQuery.kt */
    @Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b&\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b*\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b(\u00105R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b.\u0010:\u001a\u0004\b6\u0010;R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b%\u0010>R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b1\u0010?\u001a\u0004\b@\u0010AR\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b@\u0010B\u001a\u0004\b<\u0010CR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b8\u0010D\u001a\u0004\b3\u0010ER\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b'\u0010F\u001a\u0004\b,\u0010G¨\u0006H"}, m122960d2 = {"Lqy/s$c;", "", "", "__typename", "Lsy/xk;", "propertyInfo", "Lsy/no;", "propertySummaryBanner", "Lsy/yo;", "propertySummaryHeader", "Lsy/ui;", "propertyDetailsReviewSummary", "Lsy/ip;", "propertySummarySpaceOverview", "Lsy/go;", "propertySummaryAmenities", "Lsy/pe;", "propertyCleanliness", "Lsy/ep;", "propertySummaryMapTrigger", "Lsy/ro;", "propertySummaryChatbot", "Lsy/wn;", "propertySaveTripItem", "Lsy/ej;", "propertyExperimental", "<init>", "(Ljava/lang/String;Lsy/xk;Lsy/no;Lsy/yo;Lsy/ui;Lsy/ip;Lsy/go;Lsy/pe;Lsy/ep;Lsy/ro;Lsy/wn;Lsy/ej;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "l", "b", "Lsy/xk;", "d", "()Lsy/xk;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lsy/no;", "g", "()Lsy/no;", "Lsy/yo;", "i", "()Lsy/yo;", "e", "Lsy/ui;", "()Lsy/ui;", PhoneLaunchActivity.TAG, "Lsy/ip;", "k", "()Lsy/ip;", "Lsy/go;", "()Lsy/go;", "h", "Lsy/pe;", "()Lsy/pe;", "Lsy/ep;", "j", "()Lsy/ep;", "Lsy/ro;", "()Lsy/ro;", "Lsy/wn;", "()Lsy/wn;", "Lsy/ej;", "()Lsy/ej;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.s$c, reason: from toString */
    public static final /* data */ class PropertyInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final sy.PropertyInfo propertyInfo;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySummaryBanner propertySummaryBanner;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySummaryHeader propertySummaryHeader;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyDetailsReviewSummary propertyDetailsReviewSummary;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySummarySpaceOverview propertySummarySpaceOverview;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySummaryAmenities propertySummaryAmenities;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyCleanliness propertyCleanliness;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySummaryMapTrigger propertySummaryMapTrigger;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySummaryChatbot propertySummaryChatbot;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertySaveTripItem propertySaveTripItem;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyExperimental propertyExperimental;

        public PropertyInfo(@NotNull String __typename, @NotNull sy.PropertyInfo propertyInfo, @NotNull PropertySummaryBanner propertySummaryBanner, @NotNull PropertySummaryHeader propertySummaryHeader, @NotNull PropertyDetailsReviewSummary propertyDetailsReviewSummary, @NotNull PropertySummarySpaceOverview propertySummarySpaceOverview, @NotNull PropertySummaryAmenities propertySummaryAmenities, @NotNull PropertyCleanliness propertyCleanliness, @NotNull PropertySummaryMapTrigger propertySummaryMapTrigger, @NotNull PropertySummaryChatbot propertySummaryChatbot, @NotNull PropertySaveTripItem propertySaveTripItem, @NotNull PropertyExperimental propertyExperimental) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyInfo, "propertyInfo");
            Intrinsics.checkNotNullParameter(propertySummaryBanner, "propertySummaryBanner");
            Intrinsics.checkNotNullParameter(propertySummaryHeader, "propertySummaryHeader");
            Intrinsics.checkNotNullParameter(propertyDetailsReviewSummary, "propertyDetailsReviewSummary");
            Intrinsics.checkNotNullParameter(propertySummarySpaceOverview, "propertySummarySpaceOverview");
            Intrinsics.checkNotNullParameter(propertySummaryAmenities, "propertySummaryAmenities");
            Intrinsics.checkNotNullParameter(propertyCleanliness, "propertyCleanliness");
            Intrinsics.checkNotNullParameter(propertySummaryMapTrigger, "propertySummaryMapTrigger");
            Intrinsics.checkNotNullParameter(propertySummaryChatbot, "propertySummaryChatbot");
            Intrinsics.checkNotNullParameter(propertySaveTripItem, "propertySaveTripItem");
            Intrinsics.checkNotNullParameter(propertyExperimental, "propertyExperimental");
            this.__typename = __typename;
            this.propertyInfo = propertyInfo;
            this.propertySummaryBanner = propertySummaryBanner;
            this.propertySummaryHeader = propertySummaryHeader;
            this.propertyDetailsReviewSummary = propertyDetailsReviewSummary;
            this.propertySummarySpaceOverview = propertySummarySpaceOverview;
            this.propertySummaryAmenities = propertySummaryAmenities;
            this.propertyCleanliness = propertyCleanliness;
            this.propertySummaryMapTrigger = propertySummaryMapTrigger;
            this.propertySummaryChatbot = propertySummaryChatbot;
            this.propertySaveTripItem = propertySaveTripItem;
            this.propertyExperimental = propertyExperimental;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyCleanliness getPropertyCleanliness() {
            return this.propertyCleanliness;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PropertyDetailsReviewSummary getPropertyDetailsReviewSummary() {
            return this.propertyDetailsReviewSummary;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final PropertyExperimental getPropertyExperimental() {
            return this.propertyExperimental;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final sy.PropertyInfo getPropertyInfo() {
            return this.propertyInfo;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final PropertySaveTripItem getPropertySaveTripItem() {
            return this.propertySaveTripItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PropertyInfo)) {
                return false;
            }
            PropertyInfo propertyInfo = (PropertyInfo) other;
            return Intrinsics.m123810e(this.__typename, propertyInfo.__typename) && Intrinsics.m123810e(this.propertyInfo, propertyInfo.propertyInfo) && Intrinsics.m123810e(this.propertySummaryBanner, propertyInfo.propertySummaryBanner) && Intrinsics.m123810e(this.propertySummaryHeader, propertyInfo.propertySummaryHeader) && Intrinsics.m123810e(this.propertyDetailsReviewSummary, propertyInfo.propertyDetailsReviewSummary) && Intrinsics.m123810e(this.propertySummarySpaceOverview, propertyInfo.propertySummarySpaceOverview) && Intrinsics.m123810e(this.propertySummaryAmenities, propertyInfo.propertySummaryAmenities) && Intrinsics.m123810e(this.propertyCleanliness, propertyInfo.propertyCleanliness) && Intrinsics.m123810e(this.propertySummaryMapTrigger, propertyInfo.propertySummaryMapTrigger) && Intrinsics.m123810e(this.propertySummaryChatbot, propertyInfo.propertySummaryChatbot) && Intrinsics.m123810e(this.propertySaveTripItem, propertyInfo.propertySaveTripItem) && Intrinsics.m123810e(this.propertyExperimental, propertyInfo.propertyExperimental);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final PropertySummaryAmenities getPropertySummaryAmenities() {
            return this.propertySummaryAmenities;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final PropertySummaryBanner getPropertySummaryBanner() {
            return this.propertySummaryBanner;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final PropertySummaryChatbot getPropertySummaryChatbot() {
            return this.propertySummaryChatbot;
        }

        public int hashCode() {
            return (((((((((((((((((((((this.__typename.hashCode() * 31) + this.propertyInfo.hashCode()) * 31) + this.propertySummaryBanner.hashCode()) * 31) + this.propertySummaryHeader.hashCode()) * 31) + this.propertyDetailsReviewSummary.hashCode()) * 31) + this.propertySummarySpaceOverview.hashCode()) * 31) + this.propertySummaryAmenities.hashCode()) * 31) + this.propertyCleanliness.hashCode()) * 31) + this.propertySummaryMapTrigger.hashCode()) * 31) + this.propertySummaryChatbot.hashCode()) * 31) + this.propertySaveTripItem.hashCode()) * 31) + this.propertyExperimental.hashCode();
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final PropertySummaryHeader getPropertySummaryHeader() {
            return this.propertySummaryHeader;
        }

        @NotNull
        /* renamed from: j, reason: from getter */
        public final PropertySummaryMapTrigger getPropertySummaryMapTrigger() {
            return this.propertySummaryMapTrigger;
        }

        @NotNull
        /* renamed from: k, reason: from getter */
        public final PropertySummarySpaceOverview getPropertySummarySpaceOverview() {
            return this.propertySummarySpaceOverview;
        }

        @NotNull
        /* renamed from: l, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        public String toString() {
            return "PropertyInfo(__typename=" + this.__typename + ", propertyInfo=" + this.propertyInfo + ", propertySummaryBanner=" + this.propertySummaryBanner + ", propertySummaryHeader=" + this.propertySummaryHeader + ", propertyDetailsReviewSummary=" + this.propertyDetailsReviewSummary + ", propertySummarySpaceOverview=" + this.propertySummarySpaceOverview + ", propertySummaryAmenities=" + this.propertySummaryAmenities + ", propertyCleanliness=" + this.propertyCleanliness + ", propertySummaryMapTrigger=" + this.propertySummaryMapTrigger + ", propertySummaryChatbot=" + this.propertySummaryChatbot + ", propertySaveTripItem=" + this.propertySaveTripItem + ", propertyExperimental=" + this.propertyExperimental + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PropertySummaryQuery(@NotNull ContextInput context, @NotNull String propertyId, @NotNull AbstractC46506w0<PropertyDateRangeInput> dateRange, @NotNull AbstractC46506w0<? extends dc0> damageLiability, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(damageLiability, "damageLiability");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        this.context = context;
        this.propertyId = propertyId;
        this.dateRange = dateRange;
        this.damageLiability = damageLiability;
        this.searchCriteria = searchCriteria;
        this.shoppingContext = shoppingContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C66833u2.f267657a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<dc0> m197391b() {
        return this.damageLiability;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<PropertyDateRangeInput> m197392c() {
        return this.dateRange;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPropertyId() {
        return this.propertyId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m197396a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<PropertySearchCriteriaInput> m197394e() {
        return this.searchCriteria;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertySummaryQuery)) {
            return false;
        }
        PropertySummaryQuery propertySummaryQuery = (PropertySummaryQuery) other;
        return Intrinsics.m123810e(this.context, propertySummaryQuery.context) && Intrinsics.m123810e(this.propertyId, propertySummaryQuery.propertyId) && Intrinsics.m123810e(this.dateRange, propertySummaryQuery.dateRange) && Intrinsics.m123810e(this.damageLiability, propertySummaryQuery.damageLiability) && Intrinsics.m123810e(this.searchCriteria, propertySummaryQuery.searchCriteria) && Intrinsics.m123810e(this.shoppingContext, propertySummaryQuery.shoppingContext);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<ShoppingContextInput> m197395f() {
        return this.shoppingContext;
    }

    public int hashCode() {
        return (((((((((this.context.hashCode() * 31) + this.propertyId.hashCode()) * 31) + this.dateRange.hashCode()) * 31) + this.damageLiability.hashCode()) * 31) + this.searchCriteria.hashCode()) * 31) + this.shoppingContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b345cf0aad95dfd6173a17ab105c13a363981966f9c88875de37acb55e10f29c";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PropertySummary";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C76807s.f311638a.m240605a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C66841w2.f267679a.m209570a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PropertySummaryQuery(context=" + this.context + ", propertyId=" + this.propertyId + ", dateRange=" + this.dateRange + ", damageLiability=" + this.damageLiability + ", searchCriteria=" + this.searchCriteria + ", shoppingContext=" + this.shoppingContext + ")";
    }
}
