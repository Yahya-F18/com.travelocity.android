package p556qy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.flights.shared.FlightsConstants;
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
import md0.ProductIdentifierInput;
import md0.PropertyMarketingInfoInput;
import md0.PropertySearchCriteriaInput;
import md0.PropertyTravelAdTrackingInfoInput;
import md0.SearchOfferInput;
import md0.ShoppingContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p588ry.C66795m1;
import p588ry.C66805o1;
import qa.InterfaceC62145g;
import sy.LodgingPriceInsight;
import sy.PropertyLevelMessagingSection;
import sy.PropertyLevelOffersCard;
import sy.PropertyLevelOffersMessage;
import sy.PropertyLevelTripSummary;
import sy.PropertyUnitCategorization;
import sy.SpaceDetailsFragment;
import sy.VipMessagingCardV2Fragment;
import sy.VipMessagingFragment;
import sy.VipPerksMessaging;
import uy.C76798j;

/* compiled from: PropertyOffersQuery.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0087\b\u0018\u0000 L2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003:=7BÛ\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0007\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0007\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0007\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u0007\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0007\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0007\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0007\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u001eJ'\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0015H\u0016¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b/\u0010\u001eJ\u0010\u00101\u001a\u000200HÖ\u0001¢\u0006\u0004\b1\u00102J\u001a\u00105\u001a\u00020\u00152\b\u00104\u001a\u0004\u0018\u000103HÖ\u0003¢\u0006\u0004\b5\u00106R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b7\u00109R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010\u001eR\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\bA\u0010>\u001a\u0004\bB\u0010@R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00078\u0006¢\u0006\f\n\u0004\bC\u0010>\u001a\u0004\bD\u0010@R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00078\u0006¢\u0006\f\n\u0004\bE\u0010>\u001a\u0004\bF\u0010@R\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00078\u0006¢\u0006\f\n\u0004\bG\u0010>\u001a\u0004\bH\u0010@R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\b?\u0010>\u001a\u0004\bI\u0010@R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00078\u0006¢\u0006\f\n\u0004\b<\u0010>\u001a\u0004\bG\u0010@R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\b=\u0010KR\u0017\u0010\u0017\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\bB\u0010J\u001a\u0004\bC\u0010KR\u001f\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00078\u0006¢\u0006\f\n\u0004\bH\u0010>\u001a\u0004\bA\u0010@R\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00078\u0006¢\u0006\f\n\u0004\bD\u0010>\u001a\u0004\bE\u0010@R\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00078\u0006¢\u0006\f\n\u0004\bF\u0010>\u001a\u0004\b:\u0010@¨\u0006M"}, m122960d2 = {"Lqy/j;", "Lma/y0;", "Lqy/j$b;", "Lmd0/u40;", "context", "", "propertyId", "Lma/w0;", "Lmd0/jx2;", "productIdentifier", "Lmd0/w23;", "searchCriteria", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/m33;", "travelAdTrackingInfo", "Lmd0/t83;", "searchOffer", "referrer", "Lmd0/q13;", "marketing", "", "includeCategorizedListings", "includeLodgingOffersPriceDetails", "includeFallback", "includeUnits", "includeAllOffersInclude", "<init>", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;ZZLma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", "i", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "h", "()Lma/w0;", "d", "k", "e", "m", PhoneLaunchActivity.TAG, "n", "g", "l", "j", "Z", "()Z", "o", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qy.j, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertyOffersQuery implements InterfaceC46510y0<Data> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: p */
    public static final int f252813p = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String propertyId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ProductIdentifierInput> productIdentifier;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertyTravelAdTrackingInfoInput> travelAdTrackingInfo;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<SearchOfferInput> searchOffer;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> referrer;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertyMarketingInfoInput> marketing;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final boolean includeCategorizedListings;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final boolean includeLodgingOffersPriceDetails;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includeFallback;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includeUnits;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> includeAllOffersInclude;

    /* compiled from: PropertyOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lqy/j$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.j$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m197291a() {
            return "query PropertyOffers($context: ContextInput!, $propertyId: String!, $productIdentifier: ProductIdentifierInput, $searchCriteria: PropertySearchCriteriaInput, $shoppingContext: ShoppingContextInput, $travelAdTrackingInfo: PropertyTravelAdTrackingInfoInput, $searchOffer: SearchOfferInput, $referrer: String, $marketing: PropertyMarketingInfoInput, $includeCategorizedListings: Boolean!, $includeLodgingOffersPriceDetails: Boolean!, $includeFallback: Boolean = false , $includeUnits: Boolean = false , $includeAllOffersInclude: Boolean = true ) { propertyOffers(context: $context, propertyId: $propertyId, productIdentifier: $productIdentifier, searchCriteria: $searchCriteria, shoppingContext: $shoppingContext, travelAdTrackingInfo: $travelAdTrackingInfo, searchOffer: $searchOffer, referrer: $referrer, marketing: $marketing) { __typename ...vipMessagingFragment ...vipMessagingCardV2Fragment ...propertyLevelOffersMessage ...propertyLevelMessagingSection ...propertyLevelOffersCard ...propertyLevelTripSummary ...spaceDetailsFragment ...propertyUnitCategorization ...vipPerksMessaging ...lodgingPriceInsight clickstreamEvents } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment propertyHighlightSection on LodgingHeader { text subText egdsStandardBadge { __typename ...egdsStandardBadge } icon { __typename ...icon } mark { __typename ...mark } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment propertyHighlightSectionFragment on PropertyHighlightSection { accessibilityLabel header { __typename ...propertyHighlightSection } subSections { description contents { icon { __typename ...icon } value } } footerLink { icon { __typename ...icon } link { uri { relativePath value } target clientSideAnalytics { __typename ...clientSideAnalytics } } value } }  fragment vipMessagingFragment on OfferDetails { propertyHighlightSection { __typename ...propertyHighlightSectionFragment } }  fragment lodgingEnrichedMessageActionTrigger on ShoppingActionTrigger { actionId triggerType }  fragment badge on Badge { text theme_temp icon_temp { __typename ...icon } mark { __typename ...mark } }  fragment lodgingEnrichedMessage on LodgingEnrichedMessage { accessibilityLabel actions { __typename ...lodgingEnrichedMessageActionTrigger } icon { __typename ...icon } mark { id description } state value badge { __typename ...badge } }  fragment propertyHighlightMultiSectionFragment on PropertyHighlightSection { accessibilityLabel header { text mark { __typename ...mark } } subSections { description title { __typename ...lodgingEnrichedMessage } contents { __typename ...lodgingEnrichedMessage } footerLink { accessibilityLabel value icon { __typename ...icon } link { clientSideAnalytics { __typename ...clientSideAnalytics } uri { value } } } } }  fragment vipMessagingCardV2Fragment on OfferDetails { propertyHighlightMultiSection: propertyHighlightSection { __typename ...propertyHighlightMultiSectionFragment } }  fragment messagingResultTitle on MessagingResultTitle { text egdsMark { __typename ...mark } icon { __typename ...icon } }  fragment messagingAction on MessagingAction { text linkUrl actionDetails { action details title accessibilityLabel } analytics { __typename ...clientSideAnalytics } }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment messageResult on MessageResult { title { __typename ...messagingResultTitle } subtitle { __typename ...messagingResultTitle } action { primary { __typename ...messagingAction } secondary { __typename ...messagingAction } } index type featuredImage { __typename ...image } footerText }  fragment propertyLevelOffersMessage on OfferDetails { propertyLevelOffersMessage { __typename ...messageResult } }  fragment ShoppingActionableIconFragment on ShoppingActionableIcon { __typename icon { __typename ...icon } actionId }  fragment ShoppingBannerStaticContainerFragment on ShoppingBannerStaticContainer { dismissAction { __typename ...ShoppingActionableIconFragment } }  fragment ShoppingBannerExpandoContainerFragment on ShoppingBannerExpandoContainer { expanded }  fragment adaptexCampaignTrackingDetail on AdaptexCampaignTrackingDetail { banditDisplayed campaignId eventTarget eventType }  fragment lodgingCardShoppingButton on ShoppingButton { accessibility actionId actions { accessibility actionId adaptExSuccessActionTracking { __typename ...adaptexCampaignTrackingDetail } analyticsPayload triggerType } buttonType disabled icon { __typename ...icon } primary }  fragment ShoppingLinkFragment on ShoppingLink { actionId text trailingIcon { id __typename } __typename }  fragment ShoppingBannerActionFragment on ShoppingBannerAction { placement type { __typename ... on ShoppingButton { __typename ...lodgingCardShoppingButton } ... on ShoppingLink { __typename ...ShoppingLinkFragment } } }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment ShoppingBannerMessageFragment on ShoppingBannerMessage { actionIcon { __typename ...ShoppingActionableIconFragment } type { __typename ... on EGDSPlainText { __typename ...egdsPlainText } } }  fragment ShoppingBannerContentFragment on ShoppingBannerContent { actions { __typename ...ShoppingBannerActionFragment } badges { __typename ...egdsStandardBadge } graphic { __typename ...UIGraphicFragment } title { __typename ...ShoppingBannerMessageFragment } subtitle { __typename ...ShoppingBannerMessageFragment } supportingText { __typename ...ShoppingBannerMessageFragment } }  fragment ShoppingBannerOverlayContentPlainFragment on ShoppingBannerOverlayContentPlain { actionTriggers { __typename ... on ShoppingButton { __typename ...lodgingCardShoppingButton } ... on ShoppingLink { __typename ...ShoppingLinkFragment } } message title }  fragment ShoppingBannerOverlayContentGroupFragment on ShoppingBannerOverlayContentGroup { contentId content { __typename ... on ShoppingBannerOverlayContentPlain { __typename ...ShoppingBannerOverlayContentPlainFragment } } }  fragment shoppingNavigateToOverlay on ShoppingNavigateToOverlay { actionId analytics { __typename ...clientSideAnalytics } accessibility overlayId }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment shoppingNavigateToURI on ShoppingNavigateToURI { accessibility actionId analytics { __typename ...clientSideAnalytics } resource { __typename value ... on HttpURI { value relativePath } } target event { __typename ...clickStreamEventFragment } }  fragment shoppingScrollsToView on ShoppingScrollsToView { __typename actionId analytics { __typename ...clientSideAnalytics } event { __typename ...clickStreamEventFragment } targetRef }  fragment functionParams on ShoppingBasicFunctionParams { key value }  fragment shoppingInvokeFunction on ShoppingInvokeFunction { accessibility analytics { __typename ...clientSideAnalytics } actionId paramsId name functionType functionParams { __typename ...functionParams } }  fragment shoppingOverlay on ShoppingOverlay { __typename ... on EGDSSheet { closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } sheetType sheetTypes { sheetType viewSize __typename } } }  fragment shoppingOverlayContainer on ShoppingOverlayContainer { __typename contentId overlayId overlay { __typename ...shoppingOverlay } }  fragment shoppingProductJoinListContainer on ShoppingJoinListContainer { actions { __typename ... on ShoppingNavigateToOverlay { __typename ...shoppingNavigateToOverlay } ... on ShoppingNavigateToURI { __typename ...shoppingNavigateToURI } ... on ShoppingScrollsToView { __typename ...shoppingScrollsToView } ... on ShoppingInvokeFunction { __typename ...shoppingInvokeFunction } } overlays { __typename ...shoppingOverlayContainer } }  fragment egdsThemeProviderConfig on EGDSThemeProviderConfig { isGradient isThemeBase themeProviderColor }  fragment egdsThemeProvider on EGDSThemeProvider { isColorThemeContainer darkMode { __typename ...egdsThemeProviderConfig } lightMode { __typename ...egdsThemeProviderConfig } }  fragment ShoppingBannerThemeFragment on ShoppingBannerTheme { backgroundTheme themeProvider { __typename ...egdsThemeProvider } }  fragment ShoppingBannerFragment on ShoppingBanner { container { __typename ... on ShoppingBannerStaticContainer { __typename ...ShoppingBannerStaticContainerFragment } ... on ShoppingBannerExpandoContainer { __typename ...ShoppingBannerExpandoContainerFragment } } shoppingBannerContent: content { __typename ...ShoppingBannerContentFragment } shoppingBannerImpressionAnalytics: impressionAnalytics overlayContents { __typename ...ShoppingBannerOverlayContentGroupFragment } shoppingJoinListContainer { __typename ...shoppingProductJoinListContainer } theme { __typename ...ShoppingBannerThemeFragment } }  fragment propertyLevelMessagingSection on OfferDetails { propertyLevelMessagingSection { __typename ...ShoppingBannerFragment } }  fragment insurtechDialogTriggerAction on InsurTechDialogTriggerAction { accessibility analytics { __typename ...clientSideAnalytics } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment insurtechExperienceDialogTrigger on InsurTechExperienceDialogTrigger { accessibility analytics { __typename ...clientSideAnalytics } clientAction { __typename ...insurtechDialogTriggerAction } insurtechDialogAction: dialogAction insurtechDialogId: dialogId disabled primary triggerType icon { __typename ...iconFragment } }  fragment oneKeyStandardMessagingCard on EGDSStandardMessagingCard { message heading graphic { __typename ... on Icon { __typename ...icon } ... on Mark { description token } ... on Illustration { id description url } } rightIcon { __typename ...icon } links { text action { target resource { value } analytics { __typename ...clientSideAnalytics } } } buttons { __typename ... on UIPrimaryButton { action { __typename ... on UILinkAction { target resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } ... on UITertiaryButton { action { __typename ... on UILinkAction { target resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } ...insurtechExperienceDialogTrigger } background impressionTracking { __typename ...clientSideAnalytics } }  fragment propertyLevelOffersCard on OfferDetails { propertyLevelOffersCard { __typename ...oneKeyStandardMessagingCard } }  fragment lodgingHeader on LodgingHeader { icon { __typename ...icon } badge { __typename ...badge } egdsStandardBadge { __typename ...egdsStandardBadge } text subText }  fragment propertyPriceOption on PropertyPriceOption { strikeOut { amount formatted } accessibilityLabel disclaimer { value } priceDisclaimer { content primaryUIButton { accessibility primary } } formattedDisplayPrice displayPrice { formatted } }  fragment money on Money { amount currencyInfo { code symbol } formatted }  fragment egdsButtonFragment on EGDSButton { accessibility disabled primary icon { __typename ...iconFragment } }  fragment uiTertiaryButtonFragment on UITertiaryButton { __typename egdsElementId ... on EGDSButton { __typename ...egdsButtonFragment } }  fragment lodgingDialogTriggerMessage on LodgingDialogTriggerMessage { clientSideAnalytics { __typename ...clientSideAnalytics } icon { __typename ...icon } theme value secondaryValue accessibilityLabel }  fragment displayPriceWithTrigger on DisplayPrice { disclaimer { content title tertiaryUIButton { __typename ...uiTertiaryButtonFragment } trigger { __typename ...lodgingDialogTriggerMessage } } price { formatted accessibilityLabel } role }  fragment priceDisplayMessageWithTrigger on PriceDisplayMessage { lineItems { __typename ...displayPriceWithTrigger ...lodgingEnrichedMessage } }  fragment propertyPriceOnPropertyOffers on PropertyPrice { options { __typename ...propertyPriceOption } lead { __typename ...money } roomNightMessage strikeOut { __typename ...money } displayMessages { __typename ...priceDisplayMessageWithTrigger } multiItemPriceToken strikeOutType total { amount } priceMessaging { __typename ...lodgingEnrichedMessage } reassuranceMessage { __typename ...lodgingEnrichedMessage } }  fragment tripSummaryContent on TripSummaryContent { header { __typename ...lodgingHeader } price { __typename ...propertyPriceOnPropertyOffers } summary { __typename ...lodgingEnrichedMessage } installmentPlanOptions { totalPrice } }  fragment propertyLevelTripSummary on OfferDetails { tripSummary { __typename ...tripSummaryContent } }  fragment spaceDetailsHeader on SpaceDetails { header { text } summary }  fragment spaceDetailsSpaces on SpaceDetails { spaces { name description icons { __typename ...icon } } }  fragment propertyImage on PropertyImage { alt fallbackImage { url } image { description url } subjectId }  fragment spaceDetailsFloorPlan on SpaceDetails { floorPlan { images { __typename ...propertyImage } toolbar { icon { __typename ...icon } title } trigger { value } } }  fragment spaceDetailsFragment on OfferDetails { spaceDetails { __typename ...spaceDetailsHeader ...spaceDetailsSpaces ...spaceDetailsFloorPlan } }  fragment propertyGalleryImage on Image { aspectRatio description url id thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment clientSideIncludeUISPrimeAnalytics on ClientSideAnalytics { eventType linkName referrerId urls uisPrimeMessages { messageContent schemaName } }  fragment propertyImageGallery on PropertyImageGallery { gallery: images { trackingId imageId image { __typename ...propertyGalleryImage } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } onClickAction { __typename ... on PropertyImageDetailDialogAction { trigger { accessibility analytics { __typename ...clientSideIncludeUISPrimeAnalytics } } } } } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uITertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment lodgingDialogToolbar on LodgingDialogToolbar { icon { __typename ...icon } title clientSideAnalytics { __typename ...clientSideAnalytics } }  fragment lodgingPlainDialog on LodgingPlainDialog { content primaryUIButton { __typename ...uiPrimaryButton } secondaryUIButton { __typename ...uiSecondaryButton } tertiaryUIButton { __typename ...uITertiaryButton } title toolbar { __typename ...lodgingDialogToolbar } trigger { __typename ...lodgingDialogTriggerMessage } }  fragment selectPackageActionInput on SelectPackageActionInput { packageOfferId }  fragment lodgingTextInput on LodgingTextInput { name value }  fragment lodgingAdaptExEvent on LodgingAdaptExEvent { banditDisplayed eventTarget eventType payloadId }  fragment lodgingAdaptExAnalyticsEvent on LodgingAdaptExAnalyticsEvent { campaignId clientSideAnalytics { __typename ...uisPrimeClientSideAnalytics } events { __typename ...lodgingAdaptExEvent } }  fragment lodgingForm on LodgingForm { inputs { __typename ...lodgingTextInput } submit { text accessibilityLabel analytics { __typename ...clientSideAnalytics } lodgingRecommendationClickstreamEvent { recommendationResponseId } adaptExSuccessActionTracking { __typename ...adaptexCampaignTrackingDetail } adaptExSuccessEvents { __typename ...lodgingAdaptExAnalyticsEvent } } }  fragment priceSummaryLineItem on PriceSummaryLineItem { name { primary secondary primaryMessage { __typename ...lodgingEnrichedMessage } secondaryMessages { __typename ...lodgingEnrichedMessage } } value { primary secondary primaryMessage { __typename ...lodgingEnrichedMessage } secondaryMessages { __typename ...lodgingEnrichedMessage } } }  fragment priceSummary on PriceSummary { heading disclaimers { __typename ...lodgingEnrichedMessage } priceSummaryHeading { __typename ...lodgingEnrichedMessage } sections { heading items { __typename ...priceSummaryLineItem } footer { __typename ...priceSummaryLineItem } sectionHeading { __typename ...lodgingEnrichedMessage } sectionFooter { footerMessages { __typename ...lodgingEnrichedMessage } } } footer { heading messages } }  fragment egdsText on EGDSText { text }  fragment additionalInformationPopoverTextSection on AdditionalInformationPopoverTextSection { text { __typename ...egdsText } }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsPriceUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsOrderedList on EGDSOrderedList { size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment additionalInformationPopoverListSection on AdditionalInformationPopoverListSection { content { __typename items { text } ...egdsPriceUnorderedList ...egdsOrderedList } }  fragment additionalInformationPopoverGridSection on AdditionalInformationPopoverGridSection { subSections { header { name { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } } items { name { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } secondaryMessages { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } enrichedValue { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } secondaryMessages { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } } } }  fragment additionalInformationPopoverSection on AdditionalInformationPopoverSection { __typename ...additionalInformationPopoverTextSection ...additionalInformationPopoverListSection ...additionalInformationPopoverGridSection }  fragment additionalInformationPopover on AdditionalInformationPopover { primary closeLabel icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } secondaries enrichedSecondaries { __typename ...additionalInformationPopoverSection } }  fragment priceLineHeading on PriceLineHeading { primary additionalInfo { __typename ...additionalInformationPopover } icon { __typename ...icon } size }  fragment pricePresentationAdditionalInformationPopover on PricePresentationAdditionalInformationPopover { primary closeLabel icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } enrichedSecondaries { __typename ...additionalInformationPopoverSection } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsStackedDialogFooter on EGDSStackedDialogFooter { buttons { __typename ...egdsButton } }  fragment egdsDialogFooter on EGDSDialogFooter { __typename ...egdsStackedDialogFooter }  fragment pricePresentationAdditionalInformationDialog on PricePresentationAdditionalInformationDialog { closeAnalytics { __typename ...clientSideAnalytics } enrichedSecondaries { __typename ...additionalInformationPopoverSection } footer { __typename ...egdsDialogFooter } icon { __typename ...icon } openAnalytics { __typename ...clientSideAnalytics } }  fragment priceLineText on PriceLineText { primary theme weight additionalInfo { __typename ...additionalInformationPopover } additionalInformation { __typename ...pricePresentationAdditionalInformationPopover ...pricePresentationAdditionalInformationDialog } graphic { __typename ...UIGraphicFragment } icon { __typename ...icon } }  fragment APIIcon on Icon { __typename description id iconSize: size theme title token withBackground }  fragment priceLineBadge on PriceLineBadge { badge { __typename accessibility egdsElementId size text theme graphic { __typename ...APIIcon ...mark } } }  fragment inlinePriceLineText on InlinePriceLineText { inlineItems { __typename ...priceLineText } }  fragment pricePresentationLineItemMessage on PricePresentationLineItemMessage { __typename ...priceLineHeading ...priceLineText ...priceLineBadge ...inlinePriceLineText }  fragment pricePresentationLineItemEntry on PricePresentationLineItemEntry { primaryMessage { __typename ...pricePresentationLineItemMessage } secondaryMessages { __typename ...pricePresentationLineItemMessage } }  fragment pricePresentationLineItem on PricePresentationLineItem { name { __typename ...pricePresentationLineItemEntry } enrichedValue { __typename ...pricePresentationLineItemEntry } }  fragment pricePresentationSubSection on PricePresentationSubSection { header { __typename ...pricePresentationLineItem } items { __typename ...pricePresentationLineItem } }  fragment pricePresentationSection on PricePresentationSection { header { __typename ...pricePresentationLineItem } subSections { __typename ...pricePresentationSubSection } }  fragment pricePresentationFooter on PricePresentationFooter { header messages { __typename ...pricePresentationLineItemMessage } }  fragment pricePresentationTitle on PricePresentationTitle { primary }  fragment pricePresentation on PricePresentation { header { primary } sections { __typename ...pricePresentationSection } footer { __typename ...pricePresentationFooter } title { __typename ...pricePresentationTitle } }  fragment pricePresentationDialog on PricePresentationDialog { toolbar { __typename ...lodgingDialogToolbar } trigger { accessibilityLabel } }  fragment displayPrice on DisplayPrice { disclaimer { content title primaryUIButton { __typename ...uiPrimaryButton } } price { formatted accessibilityLabel } role }  fragment priceDisplayMessage on PriceDisplayMessage { lineItems { __typename ...displayPrice ...lodgingEnrichedMessage } }  fragment propertyPrice on PropertyPrice { options { __typename ...propertyPriceOption } lead { __typename ...money } roomNightMessage strikeOut { __typename ...money } displayMessages { __typename ...priceDisplayMessage } multiItemPriceToken strikeOutType total { amount } priceMessaging { __typename ...lodgingEnrichedMessage } reassuranceMessage { __typename ...lodgingEnrichedMessage } }  fragment date on Date { day month year }  fragment PropertyNaturalKey on PropertyNaturalKey { checkIn { __typename ...date } checkOut { __typename ...date } id inventoryType noCreditCard ratePlanId ratePlanType roomTypeId rooms { childAges numberOfAdults } petsIncluded shoppingPath }  fragment HotelOfferNaturalKey on PropertyNaturalKey { __typename ...PropertyNaturalKey businessModelType }  fragment OfferToken on OfferToken { lineOfBusiness token }  fragment LodgingPrepareCheckoutAction on LodgingPrepareCheckoutAction { offerTokens { __typename ...OfferToken } checkoutOptions { type value } totalPrice { __typename ...money } analyticsList { __typename ...uisPrimeClientSideAnalytics } moreDetailsAnalyticsList { __typename ...uisPrimeClientSideAnalytics } analytics { __typename ...clientSideAnalytics } adaptExSuccessEvents { __typename ...lodgingAdaptExAnalyticsEvent } }  fragment offer on Offer { action { __typename ...selectPackageActionInput } availability { available minRoomsLeft scarcityMessage } cancellationPolicy { cancellationWindow { day hour minute month year fullDateFormat } type } dealMarker deposit { amount } depositPolicies etpModalPolicies dynamicRateRule { description discountPercent discountType } fees { included description } mandatoryFees { dailyFees { __typename ...money } totalFees { __typename ...money } } noCreditCard offerBookButton { __typename ...lodgingForm } paymentModel priceBreakDownSummary { __typename ...priceSummary } pricePresentation @include(if: $includeLodgingOffersPriceDetails) { __typename ...pricePresentation } pricePresentationDialog @include(if: $includeLodgingOffersPriceDetails) { __typename ...pricePresentationDialog } pointsApplied price { __typename ...propertyPrice } priceAfterLoyaltyPointsApplied { options { __typename ...propertyPriceOption } lead { __typename ...money } } pricingScheme { type } propertyNaturalKeys { __typename ...HotelOfferNaturalKey } roomTypeId showTotalPrice sourceType totalPriceMessage lodgingPrepareCheckout { action { __typename ...LodgingPrepareCheckoutAction } } }  fragment uiGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...iconFragment } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment loyaltySpannableText on EGDSSpannableText { inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedTextFragment } text }  fragment loyaltySpannableListItem on EGDSSpannableListItem { graphic { __typename ...uiGraphicFragment } text { __typename ...loyaltySpannableText } }  fragment loyaltySpannableList on EGDSSpannableList { items { __typename ...loyaltySpannableListItem } listType }  fragment loyaltyMessages on LoyaltyMessages { impressionAnalytics { __typename ...clientSideAnalytics } messages { __typename ...loyaltySpannableList } }  fragment propertyInfoContentHeader on LodgingHeader { text subText mark { __typename ...mark } }  fragment reviewSummaryHighlight on ReviewSummaryHighlight { header { __typename ...egdsGraphicText } content }  fragment highlight on Highlights { icon { __typename ...icon } reviewSummaryHighlight { __typename ...reviewSummaryHighlight } clickAnalytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment propertyInfoContentItem on PropertyInfoItem { text state background primary { __typename ...egdsGraphicText } moreInfo icon { __typename ...icon } subItems { listItems { text } } highlights { __typename ...highlight } themeProvider { __typename ...egdsThemeProvider } }  fragment propertyInfoContentItems on PropertyInfoContent { infoItems { __typename ...propertyInfoContentItem ...loyaltySpannableText } items { __typename ...propertyInfoContentItem } }  fragment propertyInfoContent on PropertyInfoContent { __typename header { __typename ...propertyInfoContentHeader } icon { __typename ...icon } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } jumpLink { icon { __typename ...icon } localizedName } ...propertyInfoContentItems adaptExAttemptEvents { __typename ...lodgingAdaptExAnalyticsEvent } seeMoreAction { __typename ... on MoreInfoDialog { dialog { __typename ...lodgingDialogToolbar } trigger { __typename ...lodgingDialogTriggerMessage } } } adaptExSuccessEvents { __typename ...lodgingAdaptExAnalyticsEvent } }  fragment lodgingInstallmentPlan on LodgingInstallmentPlan { installmentPlanDetails { __typename ... on AffirmInstallmentPlanDetails { apiKey elementAttributes { key value } } } }  fragment propertyPaymentPolicyDescriptions on PropertyPaymentPolicyDescriptions { __typename ... on PropertyInfoContent { __typename ...propertyInfoContent } ... on LodgingInstallmentPlan { __typename ...lodgingInstallmentPlan } }  fragment lodgingPlainMessage on LodgingPlainMessage { value }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment lodgingStepIndicator on LodgingStepIndicator { accessibilityLabel steppers { text { text } state track { text { text accessibility } position } } }  fragment primaryInfo on PrimaryInfo { heading { text } subheading { text } }  fragment secondaryInfo on SecondaryInfo { title { text } message }  fragment messageSections on LodgingPolicy { messageSections { primaryInfo { __typename ...primaryInfo } secondaryInfo { __typename ...secondaryInfo } } }  fragment lodgingPolicy on LodgingPolicy { __typename title { text } stepIndicator { __typename ...lodgingStepIndicator } ...messageSections policyClientSideAnalytics { __typename ...clientSideAnalytics } }  fragment lodgingDetailedTimeline on LodgingDetailedTimeline { title { __typename ... on EGDSStylizedText { __typename ...egdsStylizedText } ... on EGDSGraphicText { __typename ...egdsGraphicText } } policies { __typename ...lodgingPolicy } footerMessage { __typename ...lodgingEnrichedMessage } }  fragment lodgingPolicyDialog on LodgingPolicyDialog { analyticsPayload policyContent { __typename ...lodgingDetailedTimeline } trigger { __typename ...lodgingDialogTriggerMessage } toolbar { __typename ...lodgingDialogToolbar } }  fragment ratePlanMessages on RatePlanMessage { __typename ...lodgingEnrichedMessage ...lodgingPlainDialog ...lodgingPlainMessage ...lodgingPolicyDialog }  fragment offerNotifications on LodgingNotificationsCard { header { __typename ...lodgingHeader } messages { __typename ...ratePlanMessages } }  fragment etpDialog on EtpDialog { content { messages { __typename ...egdsGraphicText } } trigger { value accessibilityLabel clientSideAnalytics { __typename ...clientSideAnalytics } } toolbar { clientSideAnalytics { __typename ...clientSideAnalytics } } }  fragment datelessCheckAvailability on DatelessCheckAvailability { checkAvailabilityButton { primary accessibility } }  fragment freeCancellation on RatePlan { highlightedMessages { __typename ...ratePlanMessages } }  fragment ratePlan on RatePlan { __typename id name description badge { __typename ...badge } amenities @include(if: $includeFallback) { additionalInformation category description icon { __typename ...icon } } clientSideAnalytics { __typename ...uisPrimeClientSideAnalytics } highlightedMessages { __typename ...lodgingPlainDialog } priceDetails { __typename ...offer } standardBadge { standardBadge { theme text } } confidenceMessage loyaltyMessage { __typename ...lodgingEnrichedMessage } loyaltyMessages { __typename ...loyaltyMessages } paymentPolicy { paymentType heading descriptionsV2 { __typename ...propertyPaymentPolicyDescriptions } paymentReassuranceMessage { __typename ...lodgingEnrichedMessage } } paymentReassuranceMessage { __typename ...lodgingEnrichedMessage } offerNotifications { __typename ...offerNotifications } reserveCallToAction @include(if: $includeCategorizedListings) { __typename ...etpDialog ...lodgingForm ...datelessCheckAvailability } etpDialogTopMessage { accessibilityLabel title { text } subtitle { text } } etpPresentedEvent { eventName payload } shoppingButton @include(if: $includeCategorizedListings) { __typename ...lodgingCardShoppingButton } ...freeCancellation }  fragment egdsElement on EGDSElement { egdsElementId }  fragment propertyContentSectionHeader on LodgingHeader { text subText icon { __typename ...icon } headerImage { description url } }  fragment propertyContentExpandoButton on LodgingButton { text accessibilityLabel analytics { __typename ...clientSideAnalytics } }  fragment propertyContentExpando on LodgingExpando { expandButton { __typename ...propertyContentExpandoButton } collapseButton { __typename ...propertyContentExpandoButton } items lines }  fragment egdsExpandoPeekFragment on EGDSExpandoPeek { expandedLabel collapsedLabel expanded collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } expandedAccessibilityText collapsedAccessibilityText items lines }  fragment propertyContentLodgingLinkMessage on LodgingLinkMessage { icon { __typename ...icon } link { referrerId uri { relativePath value } target clientSideAnalytics { __typename ...clientSideAnalytics } } value accessibilityLabel }  fragment propertyContentItemImages on PropertyContentItemImages { contents { image { __typename ...image } } }  fragment propertyContentItemMarkup on PropertyContentItemMarkup { content { text markupType } }  fragment propertyContentText on PropertyContentText { primary { value subtexts accessibilityLabel badge { __typename ...badge } icon { __typename ...icon } state egdsMark { __typename ...mark } } secondary { value } }  fragment propertyContentItemText on PropertyContentItemText { content { __typename ...propertyContentText } }  fragment propertyContentItemTexts on PropertyContentItemTexts { contents { __typename ...propertyContentText } }  fragment propertyContentItemGraphics on PropertyContentItemGraphics { graphicsV2 { __typename ... on Icon { id description title token } } }  fragment propertyContentLeadingGraphic on PropertyImage { alt image { description url } onClickAction { __typename ... on PropertyImageDetailDialogAction { scrollPageToRef trigger { accessibility analytics { __typename ...clientSideAnalytics } } } } }  fragment lodgingMediaItem on LodgingMediaItem { media { __typename ... on Image { __typename ...image thumbnailClickAnalytics { __typename ...clientSideAnalytics } } } mediaFit }  fragment lodgingGalleryCarousel on LodgingGalleryCarousel { accessibilityHeadingText media { __typename id trackingId ...lodgingMediaItem } intersectionAnalytics { __typename ...uisPrimeClientSideAnalytics } imageClickAnalytics { __typename ...uisPrimeClientSideAnalytics } nextButtonText previousButtonText navClickAnalytics { __typename ...clientSideAnalytics } adaptExAnalyticsAttemptEvents { __typename ...lodgingAdaptExAnalyticsEvent } adaptExAnalyticsSuccessEvents { __typename ...lodgingAdaptExAnalyticsEvent } }  fragment propertyContent on PropertyContent { maxColumns header { __typename ...propertyContentSectionHeader } expando { __typename ...propertyContentExpando } expandoPeek { __typename ...egdsExpandoPeekFragment } items { __typename ...propertyContentLodgingLinkMessage ...propertyContentItemImages ...propertyContentItemMarkup ...propertyContentItemText ...propertyContentItemTexts ...propertyContentItemGraphics } leadingGraphic { __typename ... on PropertyImage { __typename ...propertyContentLeadingGraphic } ... on LodgingGalleryCarousel { __typename ...lodgingGalleryCarousel } } }  fragment highlightedAttribute on HighlightedAttribute { icon { __typename ...icon } text }  fragment highlightedAttributesSection on HighlightedAttributesSection { accessibilityLabel attributes { __typename ...highlightedAttribute } impressionAnalytics { __typename ...clientSideAnalytics } }  fragment propertyUnitDetailsDialog on PropertyUnitDetailsDialog { content { details { header { subText text } contents { heading items { text } } } baseDialogFeatures { listItems { text icon { __typename ...icon } style } } dialogFeatures { listItems { text icon { __typename ...icon } style } } ratePlanTitle { __typename ...lodgingHeader } } toolbar { __typename ...lodgingDialogToolbar } trigger { __typename ...lodgingDialogTriggerMessage } }  fragment lodgingButton on LodgingButton { analytics { __typename ...clientSideAnalytics } text }  fragment egdsTextIconListItem on EGDSTextIconListItem { text style icon { __typename ...icon } nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsTextIconLinkListItem on EGDSTextIconLinkListItem { action { accessibility analytics { __typename ...clientSideAnalytics } resource { __typename ...uri } target } icon { __typename ...icon } text }  fragment egdsTextListItem on EGDSTextListItem { __typename ...egdsTextStandardListItem ...egdsTextIconListItem ...egdsTextIconLinkListItem }  fragment lodgingComplexDialog on LodgingComplexDialog { content { content title { text subText } } primaryUIButton { __typename ...uiPrimaryButton } toolbar { __typename ...lodgingDialogToolbar } trigger { __typename ...lodgingDialogTriggerMessage } }  fragment lodgingOfferSelectionHeader on LodgingOfferSelectionHeader { title { text subText } dialog { __typename ...lodgingComplexDialog } complexDialog { __typename ...lodgingPolicyDialog } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment egdsIconRating on EGDSIconRating { rating accessibility icon { __typename ...icon } }  fragment shoppingLink on ShoppingLink { actionId text trailingIcon { __typename ...icon } accessibility clickStreamAnalytics __typename }  fragment lodgingCardGuestRating on LodgingCardPhrase { phraseParts { __typename ...egdsIconRating ...egdsStylizedTextFragment ...egdsPlainText ...shoppingLink ... on ShoppingActionableIcon { __typename icon { __typename ...icon } actionId } } topRatedSentiment: parts { __typename ... on EGDSGraphicText { text graphic { __typename ...icon } accessibility } } actionIds { __typename ... on ShoppingActionTrigger { __typename accessibility actionId triggerType } } }  fragment lodgingCardRating on LodgingCardRating { badge { __typename ...egdsBadge } phrases { __typename ...lodgingCardGuestRating } }  fragment lodgingCardGuestRatingSection on LodgingCardRatingSectionV2 { __typename ... on LodgingCardRating { __typename ...lodgingCardRating } ... on LodgingCardPhrase { __typename ...lodgingCardGuestRating } }  fragment lodgingReviewSection on LodgingReviewSection { items { __typename ...egdsTextListItem } itemsHeader { __typename ...lodgingOfferSelectionHeader } rating { __typename ...lodgingCardGuestRatingSection } }  fragment propertyUnit on PropertyUnit { description id header { text } unitGallery { __typename ...propertyImageGallery } ratePlans { __typename ...ratePlan } matchingFilterIds roomAmenities { header { text icon { __typename ...icon } } bodySubSections { elements { __typename ...egdsElement ...propertyContent } contents { __typename ...propertyContent } maxColumns } } roomHighlights { __typename header { __typename ...lodgingHeader } adaptExAttemptEvents { __typename ...lodgingAdaptExAnalyticsEvent } ...propertyInfoContentItems } roomHighlightsV2 { __typename ...highlightedAttributesSection } features { text graphic { __typename ...icon ...mark } icon { id } } detailsDialog { __typename ...propertyUnitDetailsDialog } availabilityCallToAction { __typename ...lodgingButton ...lodgingPlainMessage } spaceDetails { header { __typename ...lodgingHeader } summary spaces { name description icons { __typename ...icon } } } lodgingReview { __typename ...lodgingReviewSection } shoppingJoinListContainer { __typename ...shoppingProductJoinListContainer } }  fragment lodgingStickyButton on LodgingStickyButton { analytics { __typename ...clientSideAnalytics } text }  fragment propertyInfoItem on PropertyInfoItem { text moreInfo icon { __typename ...icon } graphic { __typename ...icon ...mark } moreInfoDialog { __typename ...lodgingPlainDialog } theme }  fragment lodgingExpandoItemsCard on LodgingExpandoItemsCard { background expando { collapsedLabel collapseAnalytics { __typename ...clientSideAnalytics } expandedLabel expandAnalytics { __typename ...clientSideAnalytics } } header { __typename ...lodgingHeader } items { text icon { __typename ...icon } } }  fragment lodgingOfferOption on LodgingOfferOption { clientSideAnalytics { linkName referrerId } description dialog { __typename ...lodgingPlainDialog } enabled optionId price subText selected }  fragment lodgingEgdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } accessibility }  fragment lodgingCategorizedUnit on LodgingCategorizedUnit { unitId header { __typename ...lodgingHeader } featureHeader { __typename ...egdsHeading } baseFeatures { primary { text graphic { __typename ... on Icon { __typename ...icon } } } } features { __typename ...propertyInfoItem } footerButton { __typename ...egdsButton } footerText { text impressionAnalytics { linkName referrerId eventType uisPrimeMessages { messageContent schemaName } } accessibilityLabel } highlightedMessages { __typename ...ratePlanMessages } expandoItemsCard { __typename ...lodgingExpandoItemsCard } primaryHeader { __typename ...lodgingOfferSelectionHeader } secondaryHeader { __typename ...lodgingOfferSelectionHeader } tertiaryHeader { __typename ...lodgingOfferSelectionHeader } primarySelections { primarySelection { __typename ...lodgingOfferOption } secondarySelections { secondarySelection { __typename ...lodgingOfferOption } tertiarySelections { __typename ...lodgingOfferOption } } propertyUnit { __typename ...propertyUnit } } lodgingReview { __typename ...lodgingReviewSection } roomDifferentiators { __typename ...highlightedAttributesSection } generatedHighlights { __typename ...lodgingEgdsGraphicText } tnlFields { key value } }  fragment shoppingContext on ShoppingContext { multiItem { id packageType } }  fragment egdsFilterPill on EGDSBasicPill { __typename accessibility disabled icon { __typename ...iconFragment } id name primary selectAnalytics { __typename ...clientSideAnalytics } deselectAnalytics { __typename ...clientSideAnalytics } selected selectedText value }  fragment lodgingOfferFilters on LodgingOfferFilters { accessibilityHeader filterPills { __typename ...egdsFilterPill } heading { __typename ...egdsHeading } impressionTracking { __typename ...clientSideAnalytics } liveAnnounce }  fragment displayPriceSummaryItem on DisplayPriceSummaryItem { leadPrice { __typename ...lodgingEnrichedMessage } priceLabel { __typename ...lodgingEnrichedMessage } }  fragment totalPriceSummary on TotalPriceSummary { amount { value } label { value } }  fragment uiToggle on UIToggle { checked enabled label checkedLabel uncheckedLabel checkedAccessibilityLabel uncheckedAccessibilityLabel checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment egdsStandardSwitch on EGDSStandardSwitch { id enabled checked checkedLabel uncheckedLabel checkedDescription uncheckedDescription checkedAccessibilityLabel uncheckedAccessibilityLabel checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment listingsToggle on ListingsToggle { button analytics { toggled { __typename ...clientSideAnalytics } untoggled { __typename ...clientSideAnalytics } } localizationMap { __typename ... on GraphQLPair { key value } } }  fragment offerCategoryMessage on OfferCategoryMessage { icon { __typename ...icon } message { __typename ...egdsStylizedText } }  fragment offerCategory on OfferCategory { actionId heading { text } media { __typename ... on Image { __typename ...image } } messages { __typename ...offerCategoryMessage } impressionAnalytics { __typename ...clientSideAnalytics } }  fragment offerCategoryOverlayContentBodyCategorizedOffers on OfferCategoryOverlayContentBodyCategorizedOffers { messages { __typename ...offerCategoryMessage } offerIdentifiers offerFilters { __typename ...lodgingOfferFilters } }  fragment offerCategoryHeading on OfferCategoryHeading { text }  fragment offerCategoryOverlayContent on OfferCategoryOverlayContent { body { __typename ...offerCategoryOverlayContentBodyCategorizedOffers } heading { __typename ...offerCategoryHeading } }  fragment lodgingShoppingNavigateToOverlay on ShoppingNavigateToOverlay { actionId overlayId analytics { __typename ...clientSideAnalytics } }  fragment allOffersSection on AllOffersSection { actionId impressionAnalytics { __typename ...clientSideAnalytics } primaryButton { __typename ...uiPrimaryButton } }  fragment offerCategoriesSection on OfferCategoriesSection { heading offerCategories { __typename ...offerCategory } overlayContents { content { __typename ...offerCategoryOverlayContent } contentId } shoppingJoinListContainer { actions { __typename ...lodgingShoppingNavigateToOverlay } overlays { contentId overlayId overlay { __typename ... on EGDSSheet { closeAnalytics { __typename ...clientSideAnalytics } } } } } allOffersSection { __typename ...allOffersSection } }  fragment additionalFeesRow on AdditionalFeesRow { name value }  fragment additionalFeesSectionContent on AdditionalFeesSectionContent { __typename ...additionalFeesRow ...egdsPlainText }  fragment additionalFeesSection on AdditionalFeesSection { title content { __typename ...additionalFeesSectionContent } }  fragment lodgingAdditionalFeesContent on LodgingAdditionalFeesContent { title body { __typename ...additionalFeesSection } }  fragment additionalFeesFragment on ShoppingOfferDetailsContentContainer { content { __typename ...lodgingAdditionalFeesContent } contentId }  fragment allOffersInclude on AllOffersInclude { badges { __typename ...egdsStandardBadge } expando { __typename ... on EGDSExpandoPeek { collapsedLabel expandedLabel expanded collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } items } } header impressionAnalytics { eventType linkName referrerId uisPrimeMessages { messageContent schemaName } } }  fragment propertyUnitCategorization on OfferDetails { id soldOut units @include(if: $includeUnits) { __typename ...propertyUnit } includedPerks { header { text accessibilityLabel icon { __typename ...icon } } icon { __typename ...icon } iconAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } } items { text graphic { __typename ...icon ...mark } } } stickyBar @include(if: $includeFallback) { propertyPrice { __typename ...propertyPrice } stickyButton { __typename ...lodgingStickyButton } displayPrice price { __typename ...propertyPriceOption } qualifier subText } listings @include(if: $includeFallback) { __typename ...messageResult } categorizedListings @include(if: $includeCategorizedListings) { __typename ...lodgingCategorizedUnit ...lodgingHeader } legalBanner @include(if: $includeFallback) { title { text } subtitle { text } type } errorMessage { title { text theme } } offerLevelMessages { __typename ...messageResult } shoppingContext { __typename ...shoppingContext } offerFilters { __typename ...lodgingOfferFilters } propertyHighlightSection { label header { mark { __typename ...mark } icon { __typename ...icon } } subSections { description } } singleUnitOffer @include(if: $includeFallback) { id displayPrice { __typename ...displayPriceSummaryItem } totalPrice { __typename ...totalPriceSummary } ratePlans { __typename ...ratePlan } } singleUnitOfferDialog { trigger { value secondaryValue } } spaceDetails { header { text } floorPlan { images { __typename ...propertyImage } } spaces { name description icons { __typename ...icon } } summary } loyaltyDiscount { pointsToggle { __typename ...uiToggle } } lodgingOneKeyBurnSwitch { switchGraphic: graphic { __typename ... on Icon { __typename ...icon } ... on Mark { description token } } switch { __typename ...egdsStandardSwitch } impressionTracking { __typename ...clientSideAnalytics } } listingsToggle { __typename ...listingsToggle } experimentalOfferCategoriesSection { __typename ...offerCategoriesSection } clickstreamEvents tnlFields { key value } contents { __typename ...additionalFeesFragment } shoppingJoinListContainer { __typename ...shoppingProductJoinListContainer } allOffersInclude @include(if: $includeAllOffersInclude) { __typename ...allOffersInclude } }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment egdsDialogToolbar on EGDSDialogToolbar { closeText title }  fragment egdsFullScreenDialog on EGDSFullScreenDialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { __typename ...egdsDialogToolbar } }  fragment propertyContentSectionDialog on PropertyContentSectionDialog { trigger { analytics { linkName referrerId } message } content { inlineContent { __typename ... on EGDSText { text } } } dialog { __typename ...egdsFullScreenDialog } }  fragment propertyContentSectionDetailedDialog on PropertyContentSectionDetailedDialog { dialog { __typename ...egdsFullScreenDialog } trigger { analytics { __typename ...clientSideAnalytics } message } }  fragment propertyContentSectionListTypeDialog on PropertyContentSectionListTypeDialog { listContent: content { __typename ...propertyInfoContent } dialog { __typename ...egdsFullScreenDialog } trigger { analytics { __typename ...clientSideAnalytics } message } }  fragment lodgingLinkMessage on LodgingLinkMessage { accessibilityLabel value link { clientSideAnalytics { __typename ...clientSideAnalytics } uri { value } } icon { __typename ...icon } }  fragment propertyContentSectionAction on PropertyContentSectionAction { __typename ... on PropertyContentSectionDialog { __typename ...propertyContentSectionDialog } ... on PropertyContentSectionDetailedDialog { __typename ...propertyContentSectionDetailedDialog } ... on PropertyContentSectionListTypeDialog { __typename ...propertyContentSectionListTypeDialog } ... on LodgingLinkMessage { __typename ...lodgingLinkMessage } }  fragment propertyContentSectionGroup on PropertyContentSectionGroup { sectionId sectionName sections { sectionId sectionName header { __typename ...lodgingHeader } bodySubSections { maxColumns header { text subText } elementsV2 { maxColumns elements { __typename ...propertyContent ...egdsStandardMessagingCard } } expando { __typename ...propertyContentExpando } actions { __typename ...propertyContentSectionAction } } expandoBodySubSections: expando { __typename ...propertyContentExpando } expandoPeek { __typename ...egdsExpandoPeekFragment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } action { __typename ...propertyContentSectionAction } } expando { __typename ...propertyContentExpando } expandoPeek { __typename ...egdsExpandoPeekFragment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } themeProvider { __typename ...egdsThemeProvider } action { __typename ...propertyContentSectionAction } }  fragment vipPerksMessaging on OfferDetails { propertyContentSectionGroup { __typename ...propertyContentSectionGroup } }  fragment priceInsightDisclaimer on PriceInsightDisclaimer { title { text theme weight size decorative accessibility } description { text theme weight size decorative accessibility } openEvent { __typename ...uisPrimeClientSideAnalytics } closeEvent { __typename ...uisPrimeClientSideAnalytics } }  fragment priceInsightExpandoCard on EGDSExpandoCard { collapseAnalytics { __typename ...clientSideAnalytics } collapsedLabel expandAnalytics { __typename ...clientSideAnalytics } expandedLabel expanded subtitle }  fragment priceInsightFooter on EGDSPlainText { __typename text accessibility }  fragment egdsToast on EGDSToast { text }  fragment lodgingPriceInsightsTrackingToast on LodgingPriceInsightsTrackingToast { impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } toast { __typename ...egdsToast } type }  fragment lodgingPriceInsightTrackingAction on LodgingPriceInsightTrackingAction { description { __typename ...egdsStylizedText } actionType impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } priceInsightsTrackingToasts { __typename ...lodgingPriceInsightsTrackingToast } priceTrackingButton { __typename ...uiPrimaryButton } }  fragment lodgingPriceInsightTrackingView on LodgingPriceInsightTrackingView { actions { __typename ...lodgingPriceInsightTrackingAction } showBottomSheet subscriptionId subscriptionStatus }  fragment priceInsightCard on PriceInsightCard { expando { __typename ...priceInsightExpandoCard } footer { __typename ...priceInsightFooter } rangeIndicator { accessibility milestones { label { size text weight __typename } } segments { pins { badge { accessibility text } percentage } style theme } } priceInsightTrackingView { __typename ...lodgingPriceInsightTrackingView } }  fragment lodgingPriceInsight on OfferDetails { priceInsight { analyticsPayload contents { contentId content { __typename ...priceInsightDisclaimer } } card { __typename ...priceInsightCard } detailsLink { __typename ...shoppingLink } shoppingJoinListContainer { __typename ...shoppingProductJoinListContainer } tnlFields { key value } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PropertyOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lqy/j$b;", "Lma/y0$a;", "Lqy/j$c;", "propertyOffers", "<init>", "(Lqy/j$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lqy/j$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lqy/j$c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.j$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PropertyOffers propertyOffers;

        public Data(PropertyOffers propertyOffers) {
            this.propertyOffers = propertyOffers;
        }

        /* renamed from: a, reason: from getter */
        public final PropertyOffers getPropertyOffers() {
            return this.propertyOffers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.propertyOffers, ((Data) other).propertyOffers);
        }

        public int hashCode() {
            PropertyOffers propertyOffers = this.propertyOffers;
            if (propertyOffers == null) {
                return 0;
            }
            return propertyOffers.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(propertyOffers=" + this.propertyOffers + ")";
        }
    }

    /* compiled from: PropertyOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b&\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u001dR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b%\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b3\u00105R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b+\u00108R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b/\u0010;R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b6\u0010>R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b1\u0010?\u001a\u0004\b<\u0010@R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b-\u0010A\u001a\u0004\b9\u0010BR\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bC\u0010ER\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b'\u0010F\u001a\u0004\b(\u0010G¨\u0006H"}, m122960d2 = {"Lqy/j$c;", "", "", "__typename", "", "clickstreamEvents", "Lsy/b00;", "vipMessagingFragment", "Lsy/yz;", "vipMessagingCardV2Fragment", "Lsy/ql;", "propertyLevelOffersMessage", "Lsy/kl;", "propertyLevelMessagingSection", "Lsy/nl;", "propertyLevelOffersCard", "Lsy/tl;", "propertyLevelTripSummary", "Lsy/ry;", "spaceDetailsFragment", "Lsy/np;", "propertyUnitCategorization", "Lsy/e00;", "vipPerksMessaging", "Lsy/k8;", "lodgingPriceInsight", "<init>", "(Ljava/lang/String;Ljava/util/List;Lsy/b00;Lsy/yz;Lsy/ql;Lsy/kl;Lsy/nl;Lsy/tl;Lsy/ry;Lsy/np;Lsy/e00;Lsy/k8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "l", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lsy/b00;", "j", "()Lsy/b00;", "d", "Lsy/yz;", "i", "()Lsy/yz;", "e", "Lsy/ql;", "()Lsy/ql;", PhoneLaunchActivity.TAG, "Lsy/kl;", "()Lsy/kl;", "g", "Lsy/nl;", "()Lsy/nl;", "h", "Lsy/tl;", "()Lsy/tl;", "Lsy/ry;", "()Lsy/ry;", "Lsy/np;", "()Lsy/np;", "k", "Lsy/e00;", "()Lsy/e00;", "Lsy/k8;", "()Lsy/k8;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.j$c, reason: from toString */
    public static final /* data */ class PropertyOffers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> clickstreamEvents;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final VipMessagingFragment vipMessagingFragment;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final VipMessagingCardV2Fragment vipMessagingCardV2Fragment;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyLevelOffersMessage propertyLevelOffersMessage;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyLevelMessagingSection propertyLevelMessagingSection;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyLevelOffersCard propertyLevelOffersCard;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyLevelTripSummary propertyLevelTripSummary;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final SpaceDetailsFragment spaceDetailsFragment;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyUnitCategorization propertyUnitCategorization;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        @NotNull
        public final VipPerksMessaging vipPerksMessaging;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingPriceInsight lodgingPriceInsight;

        public PropertyOffers(@NotNull String __typename, @NotNull List<String> clickstreamEvents, @NotNull VipMessagingFragment vipMessagingFragment, @NotNull VipMessagingCardV2Fragment vipMessagingCardV2Fragment, @NotNull PropertyLevelOffersMessage propertyLevelOffersMessage, @NotNull PropertyLevelMessagingSection propertyLevelMessagingSection, @NotNull PropertyLevelOffersCard propertyLevelOffersCard, @NotNull PropertyLevelTripSummary propertyLevelTripSummary, @NotNull SpaceDetailsFragment spaceDetailsFragment, @NotNull PropertyUnitCategorization propertyUnitCategorization, @NotNull VipPerksMessaging vipPerksMessaging, @NotNull LodgingPriceInsight lodgingPriceInsight) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clickstreamEvents, "clickstreamEvents");
            Intrinsics.checkNotNullParameter(vipMessagingFragment, "vipMessagingFragment");
            Intrinsics.checkNotNullParameter(vipMessagingCardV2Fragment, "vipMessagingCardV2Fragment");
            Intrinsics.checkNotNullParameter(propertyLevelOffersMessage, "propertyLevelOffersMessage");
            Intrinsics.checkNotNullParameter(propertyLevelMessagingSection, "propertyLevelMessagingSection");
            Intrinsics.checkNotNullParameter(propertyLevelOffersCard, "propertyLevelOffersCard");
            Intrinsics.checkNotNullParameter(propertyLevelTripSummary, "propertyLevelTripSummary");
            Intrinsics.checkNotNullParameter(spaceDetailsFragment, "spaceDetailsFragment");
            Intrinsics.checkNotNullParameter(propertyUnitCategorization, "propertyUnitCategorization");
            Intrinsics.checkNotNullParameter(vipPerksMessaging, "vipPerksMessaging");
            Intrinsics.checkNotNullParameter(lodgingPriceInsight, "lodgingPriceInsight");
            this.__typename = __typename;
            this.clickstreamEvents = clickstreamEvents;
            this.vipMessagingFragment = vipMessagingFragment;
            this.vipMessagingCardV2Fragment = vipMessagingCardV2Fragment;
            this.propertyLevelOffersMessage = propertyLevelOffersMessage;
            this.propertyLevelMessagingSection = propertyLevelMessagingSection;
            this.propertyLevelOffersCard = propertyLevelOffersCard;
            this.propertyLevelTripSummary = propertyLevelTripSummary;
            this.spaceDetailsFragment = spaceDetailsFragment;
            this.propertyUnitCategorization = propertyUnitCategorization;
            this.vipPerksMessaging = vipPerksMessaging;
            this.lodgingPriceInsight = lodgingPriceInsight;
        }

        @NotNull
        /* renamed from: a */
        public final List<String> m197293a() {
            return this.clickstreamEvents;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final LodgingPriceInsight getLodgingPriceInsight() {
            return this.lodgingPriceInsight;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final PropertyLevelMessagingSection getPropertyLevelMessagingSection() {
            return this.propertyLevelMessagingSection;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final PropertyLevelOffersCard getPropertyLevelOffersCard() {
            return this.propertyLevelOffersCard;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final PropertyLevelOffersMessage getPropertyLevelOffersMessage() {
            return this.propertyLevelOffersMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PropertyOffers)) {
                return false;
            }
            PropertyOffers propertyOffers = (PropertyOffers) other;
            return Intrinsics.m123810e(this.__typename, propertyOffers.__typename) && Intrinsics.m123810e(this.clickstreamEvents, propertyOffers.clickstreamEvents) && Intrinsics.m123810e(this.vipMessagingFragment, propertyOffers.vipMessagingFragment) && Intrinsics.m123810e(this.vipMessagingCardV2Fragment, propertyOffers.vipMessagingCardV2Fragment) && Intrinsics.m123810e(this.propertyLevelOffersMessage, propertyOffers.propertyLevelOffersMessage) && Intrinsics.m123810e(this.propertyLevelMessagingSection, propertyOffers.propertyLevelMessagingSection) && Intrinsics.m123810e(this.propertyLevelOffersCard, propertyOffers.propertyLevelOffersCard) && Intrinsics.m123810e(this.propertyLevelTripSummary, propertyOffers.propertyLevelTripSummary) && Intrinsics.m123810e(this.spaceDetailsFragment, propertyOffers.spaceDetailsFragment) && Intrinsics.m123810e(this.propertyUnitCategorization, propertyOffers.propertyUnitCategorization) && Intrinsics.m123810e(this.vipPerksMessaging, propertyOffers.vipPerksMessaging) && Intrinsics.m123810e(this.lodgingPriceInsight, propertyOffers.lodgingPriceInsight);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final PropertyLevelTripSummary getPropertyLevelTripSummary() {
            return this.propertyLevelTripSummary;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final PropertyUnitCategorization getPropertyUnitCategorization() {
            return this.propertyUnitCategorization;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final SpaceDetailsFragment getSpaceDetailsFragment() {
            return this.spaceDetailsFragment;
        }

        public int hashCode() {
            return (((((((((((((((((((((this.__typename.hashCode() * 31) + this.clickstreamEvents.hashCode()) * 31) + this.vipMessagingFragment.hashCode()) * 31) + this.vipMessagingCardV2Fragment.hashCode()) * 31) + this.propertyLevelOffersMessage.hashCode()) * 31) + this.propertyLevelMessagingSection.hashCode()) * 31) + this.propertyLevelOffersCard.hashCode()) * 31) + this.propertyLevelTripSummary.hashCode()) * 31) + this.spaceDetailsFragment.hashCode()) * 31) + this.propertyUnitCategorization.hashCode()) * 31) + this.vipPerksMessaging.hashCode()) * 31) + this.lodgingPriceInsight.hashCode();
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final VipMessagingCardV2Fragment getVipMessagingCardV2Fragment() {
            return this.vipMessagingCardV2Fragment;
        }

        @NotNull
        /* renamed from: j, reason: from getter */
        public final VipMessagingFragment getVipMessagingFragment() {
            return this.vipMessagingFragment;
        }

        @NotNull
        /* renamed from: k, reason: from getter */
        public final VipPerksMessaging getVipPerksMessaging() {
            return this.vipPerksMessaging;
        }

        @NotNull
        /* renamed from: l, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        public String toString() {
            return "PropertyOffers(__typename=" + this.__typename + ", clickstreamEvents=" + this.clickstreamEvents + ", vipMessagingFragment=" + this.vipMessagingFragment + ", vipMessagingCardV2Fragment=" + this.vipMessagingCardV2Fragment + ", propertyLevelOffersMessage=" + this.propertyLevelOffersMessage + ", propertyLevelMessagingSection=" + this.propertyLevelMessagingSection + ", propertyLevelOffersCard=" + this.propertyLevelOffersCard + ", propertyLevelTripSummary=" + this.propertyLevelTripSummary + ", spaceDetailsFragment=" + this.spaceDetailsFragment + ", propertyUnitCategorization=" + this.propertyUnitCategorization + ", vipPerksMessaging=" + this.vipPerksMessaging + ", lodgingPriceInsight=" + this.lodgingPriceInsight + ")";
        }
    }

    public PropertyOffersQuery(@NotNull ContextInput context, @NotNull String propertyId, @NotNull AbstractC46506w0<ProductIdentifierInput> productIdentifier, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<PropertyTravelAdTrackingInfoInput> travelAdTrackingInfo, @NotNull AbstractC46506w0<SearchOfferInput> searchOffer, @NotNull AbstractC46506w0<String> referrer, @NotNull AbstractC46506w0<PropertyMarketingInfoInput> marketing, boolean z14, boolean z15, @NotNull AbstractC46506w0<Boolean> includeFallback, @NotNull AbstractC46506w0<Boolean> includeUnits, @NotNull AbstractC46506w0<Boolean> includeAllOffersInclude) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(productIdentifier, "productIdentifier");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(travelAdTrackingInfo, "travelAdTrackingInfo");
        Intrinsics.checkNotNullParameter(searchOffer, "searchOffer");
        Intrinsics.checkNotNullParameter(referrer, "referrer");
        Intrinsics.checkNotNullParameter(marketing, "marketing");
        Intrinsics.checkNotNullParameter(includeFallback, "includeFallback");
        Intrinsics.checkNotNullParameter(includeUnits, "includeUnits");
        Intrinsics.checkNotNullParameter(includeAllOffersInclude, "includeAllOffersInclude");
        this.context = context;
        this.propertyId = propertyId;
        this.productIdentifier = productIdentifier;
        this.searchCriteria = searchCriteria;
        this.shoppingContext = shoppingContext;
        this.travelAdTrackingInfo = travelAdTrackingInfo;
        this.searchOffer = searchOffer;
        this.referrer = referrer;
        this.marketing = marketing;
        this.includeCategorizedListings = z14;
        this.includeLodgingOffersPriceDetails = z15;
        this.includeFallback = includeFallback;
        this.includeUnits = includeUnits;
        this.includeAllOffersInclude = includeAllOffersInclude;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C66795m1.f267557a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<Boolean> m197278b() {
        return this.includeAllOffersInclude;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIncludeCategorizedListings() {
        return this.includeCategorizedListings;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<Boolean> m197280d() {
        return this.includeFallback;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m197291a();
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIncludeLodgingOffersPriceDetails() {
        return this.includeLodgingOffersPriceDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyOffersQuery)) {
            return false;
        }
        PropertyOffersQuery propertyOffersQuery = (PropertyOffersQuery) other;
        return Intrinsics.m123810e(this.context, propertyOffersQuery.context) && Intrinsics.m123810e(this.propertyId, propertyOffersQuery.propertyId) && Intrinsics.m123810e(this.productIdentifier, propertyOffersQuery.productIdentifier) && Intrinsics.m123810e(this.searchCriteria, propertyOffersQuery.searchCriteria) && Intrinsics.m123810e(this.shoppingContext, propertyOffersQuery.shoppingContext) && Intrinsics.m123810e(this.travelAdTrackingInfo, propertyOffersQuery.travelAdTrackingInfo) && Intrinsics.m123810e(this.searchOffer, propertyOffersQuery.searchOffer) && Intrinsics.m123810e(this.referrer, propertyOffersQuery.referrer) && Intrinsics.m123810e(this.marketing, propertyOffersQuery.marketing) && this.includeCategorizedListings == propertyOffersQuery.includeCategorizedListings && this.includeLodgingOffersPriceDetails == propertyOffersQuery.includeLodgingOffersPriceDetails && Intrinsics.m123810e(this.includeFallback, propertyOffersQuery.includeFallback) && Intrinsics.m123810e(this.includeUnits, propertyOffersQuery.includeUnits) && Intrinsics.m123810e(this.includeAllOffersInclude, propertyOffersQuery.includeAllOffersInclude);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<Boolean> m197282f() {
        return this.includeUnits;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<PropertyMarketingInfoInput> m197283g() {
        return this.marketing;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<ProductIdentifierInput> m197284h() {
        return this.productIdentifier;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.context.hashCode() * 31) + this.propertyId.hashCode()) * 31) + this.productIdentifier.hashCode()) * 31) + this.searchCriteria.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.travelAdTrackingInfo.hashCode()) * 31) + this.searchOffer.hashCode()) * 31) + this.referrer.hashCode()) * 31) + this.marketing.hashCode()) * 31) + Boolean.hashCode(this.includeCategorizedListings)) * 31) + Boolean.hashCode(this.includeLodgingOffersPriceDetails)) * 31) + this.includeFallback.hashCode()) * 31) + this.includeUnits.hashCode()) * 31) + this.includeAllOffersInclude.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getPropertyId() {
        return this.propertyId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "b0bbb7375d8ac4635a9af56b1511c0710b921c9a25273de597fc69a0948b3c1f";
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<String> m197286j() {
        return this.referrer;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<PropertySearchCriteriaInput> m197287k() {
        return this.searchCriteria;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<SearchOfferInput> m197288l() {
        return this.searchOffer;
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC46506w0<ShoppingContextInput> m197289m() {
        return this.shoppingContext;
    }

    @NotNull
    /* renamed from: n */
    public final AbstractC46506w0<PropertyTravelAdTrackingInfoInput> m197290n() {
        return this.travelAdTrackingInfo;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PropertyOffers";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C76798j.f311595a.m240596a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C66805o1.f267583a.m209504a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PropertyOffersQuery(context=" + this.context + ", propertyId=" + this.propertyId + ", productIdentifier=" + this.productIdentifier + ", searchCriteria=" + this.searchCriteria + ", shoppingContext=" + this.shoppingContext + ", travelAdTrackingInfo=" + this.travelAdTrackingInfo + ", searchOffer=" + this.searchOffer + ", referrer=" + this.referrer + ", marketing=" + this.marketing + ", includeCategorizedListings=" + this.includeCategorizedListings + ", includeLodgingOffersPriceDetails=" + this.includeLodgingOffersPriceDetails + ", includeFallback=" + this.includeFallback + ", includeUnits=" + this.includeUnits + ", includeAllOffersInclude=" + this.includeAllOffersInclude + ")";
    }
}
