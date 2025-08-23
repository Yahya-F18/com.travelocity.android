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
import md0.ProductIdentifierInput;
import md0.PropertyMarketingInfoInput;
import md0.PropertySearchCriteriaInput;
import md0.PropertyTravelAdTrackingInfoInput;
import md0.SearchOfferInput;
import md0.ShoppingContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p588ry.C66763g;
import p588ry.C66773i;
import qa.InterfaceC62145g;
import sy.PropertyUnitCategorization;
import uy.C76790b;

/* compiled from: AndroidPropertyOffersPropertyInfoQuery.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0087\b\u0018\u0000 L2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003:>7BÛ\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0005\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0005\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0005\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0005\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0005\u0012\u0010\b\u0002\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0005\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0005¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001f\u0010\u001eJ\u000f\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u001eJ'\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u0015H\u0016¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u0010\u0010/\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b/\u0010\u001eJ\u0010\u00101\u001a\u000200HÖ\u0001¢\u0006\u0004\b1\u00102J\u001a\u00105\u001a\u00020\u00152\b\u00104\u001a\u0004\u0018\u000103HÖ\u0003¢\u0006\u0004\b5\u00106R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b7\u00109R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00058\u0006¢\u0006\f\n\u0004\b>\u0010;\u001a\u0004\b?\u0010=R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010\u001eR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00058\u0006¢\u0006\f\n\u0004\bC\u0010;\u001a\u0004\bD\u0010=R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00058\u0006¢\u0006\f\n\u0004\bE\u0010;\u001a\u0004\bF\u0010=R\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00058\u0006¢\u0006\f\n\u0004\b<\u0010;\u001a\u0004\bG\u0010=R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00058\u0006¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\bH\u0010=R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00058\u0006¢\u0006\f\n\u0004\bB\u0010;\u001a\u0004\bI\u0010=R\u0017\u0010\u0016\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\bD\u0010J\u001a\u0004\b>\u0010KR\u0017\u0010\u0017\u001a\u00020\u00158\u0006¢\u0006\f\n\u0004\bF\u0010J\u001a\u0004\bC\u0010KR\u001f\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00058\u0006¢\u0006\f\n\u0004\bG\u0010;\u001a\u0004\b@\u0010=R\u001f\u0010\u0019\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00058\u0006¢\u0006\f\n\u0004\bH\u0010;\u001a\u0004\bE\u0010=R\u001f\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00058\u0006¢\u0006\f\n\u0004\bI\u0010;\u001a\u0004\b:\u0010=¨\u0006M"}, m122960d2 = {"Lqy/b;", "Lma/y0;", "Lqy/b$b;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/q13;", "marketing", "Lmd0/jx2;", "productIdentifier", "", "propertyId", "referrer", "Lmd0/w23;", "searchCriteria", "Lmd0/t83;", "searchOffer", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/m33;", "travelAdTrackingInfo", "", "includeCategorizedListings", "includeLodgingOffersPriceDetails", "includeFallback", "includeUnits", "includeAllOffersInclude", "<init>", "(Lmd0/u40;Lma/w0;Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;ZZLma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "g", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "d", "Ljava/lang/String;", "i", "e", "j", PhoneLaunchActivity.TAG, "k", "l", "m", "n", "Z", "()Z", "o", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qy.b, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class AndroidPropertyOffersPropertyInfoQuery implements InterfaceC46510y0<Data> {

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: p */
    public static final int f252626p = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertyMarketingInfoInput> marketing;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ProductIdentifierInput> productIdentifier;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String propertyId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> referrer;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<SearchOfferInput> searchOffer;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ShoppingContextInput> shoppingContext;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PropertyTravelAdTrackingInfoInput> travelAdTrackingInfo;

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

    /* compiled from: AndroidPropertyOffersPropertyInfoQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lqy/b$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m197111a() {
            return "query androidPropertyOffersPropertyInfo($context: ContextInput!, $marketing: PropertyMarketingInfoInput, $productIdentifier: ProductIdentifierInput, $propertyId: String!, $referrer: String, $searchCriteria: PropertySearchCriteriaInput, $searchOffer: SearchOfferInput, $shoppingContext: ShoppingContextInput, $travelAdTrackingInfo: PropertyTravelAdTrackingInfoInput, $includeCategorizedListings: Boolean!, $includeLodgingOffersPriceDetails: Boolean!, $includeFallback: Boolean = true , $includeUnits: Boolean = true , $includeAllOffersInclude: Boolean = true ) { propertyOffers(context: $context, marketing: $marketing, productIdentifier: $productIdentifier, propertyId: $propertyId, referrer: $referrer, searchCriteria: $searchCriteria, searchOffer: $searchOffer, shoppingContext: $shoppingContext, travelAdTrackingInfo: $travelAdTrackingInfo) { __typename ...propertyUnitCategorization } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment propertyGalleryImage on Image { aspectRatio description url id thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment clientSideIncludeUISPrimeAnalytics on ClientSideAnalytics { eventType linkName referrerId urls uisPrimeMessages { messageContent schemaName } }  fragment propertyImageGallery on PropertyImageGallery { gallery: images { trackingId imageId image { __typename ...propertyGalleryImage } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } onClickAction { __typename ... on PropertyImageDetailDialogAction { trigger { accessibility analytics { __typename ...clientSideIncludeUISPrimeAnalytics } } } } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment badge on Badge { text theme_temp icon_temp { __typename ...icon } mark { __typename ...mark } }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uITertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment lodgingDialogToolbar on LodgingDialogToolbar { icon { __typename ...icon } title clientSideAnalytics { __typename ...clientSideAnalytics } }  fragment lodgingDialogTriggerMessage on LodgingDialogTriggerMessage { clientSideAnalytics { __typename ...clientSideAnalytics } icon { __typename ...icon } theme value secondaryValue accessibilityLabel }  fragment lodgingPlainDialog on LodgingPlainDialog { content primaryUIButton { __typename ...uiPrimaryButton } secondaryUIButton { __typename ...uiSecondaryButton } tertiaryUIButton { __typename ...uITertiaryButton } title toolbar { __typename ...lodgingDialogToolbar } trigger { __typename ...lodgingDialogTriggerMessage } }  fragment selectPackageActionInput on SelectPackageActionInput { packageOfferId }  fragment money on Money { amount currencyInfo { code symbol } formatted }  fragment lodgingTextInput on LodgingTextInput { name value }  fragment adaptexCampaignTrackingDetail on AdaptexCampaignTrackingDetail { banditDisplayed campaignId eventTarget eventType }  fragment lodgingAdaptExEvent on LodgingAdaptExEvent { banditDisplayed eventTarget eventType payloadId }  fragment lodgingAdaptExAnalyticsEvent on LodgingAdaptExAnalyticsEvent { campaignId clientSideAnalytics { __typename ...uisPrimeClientSideAnalytics } events { __typename ...lodgingAdaptExEvent } }  fragment lodgingForm on LodgingForm { inputs { __typename ...lodgingTextInput } submit { text accessibilityLabel analytics { __typename ...clientSideAnalytics } lodgingRecommendationClickstreamEvent { recommendationResponseId } adaptExSuccessActionTracking { __typename ...adaptexCampaignTrackingDetail } adaptExSuccessEvents { __typename ...lodgingAdaptExAnalyticsEvent } } }  fragment lodgingEnrichedMessageActionTrigger on ShoppingActionTrigger { actionId triggerType }  fragment lodgingEnrichedMessage on LodgingEnrichedMessage { accessibilityLabel actions { __typename ...lodgingEnrichedMessageActionTrigger } icon { __typename ...icon } mark { id description } state value badge { __typename ...badge } }  fragment priceSummaryLineItem on PriceSummaryLineItem { name { primary secondary primaryMessage { __typename ...lodgingEnrichedMessage } secondaryMessages { __typename ...lodgingEnrichedMessage } } value { primary secondary primaryMessage { __typename ...lodgingEnrichedMessage } secondaryMessages { __typename ...lodgingEnrichedMessage } } }  fragment priceSummary on PriceSummary { heading disclaimers { __typename ...lodgingEnrichedMessage } priceSummaryHeading { __typename ...lodgingEnrichedMessage } sections { heading items { __typename ...priceSummaryLineItem } footer { __typename ...priceSummaryLineItem } sectionHeading { __typename ...lodgingEnrichedMessage } sectionFooter { footerMessages { __typename ...lodgingEnrichedMessage } } } footer { heading messages } }  fragment egdsText on EGDSText { text }  fragment additionalInformationPopoverTextSection on AdditionalInformationPopoverTextSection { text { __typename ...egdsText } }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsPriceUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsOrderedList on EGDSOrderedList { size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment additionalInformationPopoverListSection on AdditionalInformationPopoverListSection { content { __typename items { text } ...egdsPriceUnorderedList ...egdsOrderedList } }  fragment additionalInformationPopoverGridSection on AdditionalInformationPopoverGridSection { subSections { header { name { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } } items { name { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } secondaryMessages { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } enrichedValue { primaryMessage { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } secondaryMessages { __typename ... on PriceLineHeading { primary } ... on PriceLineText { primary theme weight } } } } } }  fragment additionalInformationPopoverSection on AdditionalInformationPopoverSection { __typename ...additionalInformationPopoverTextSection ...additionalInformationPopoverListSection ...additionalInformationPopoverGridSection }  fragment additionalInformationPopover on AdditionalInformationPopover { primary closeLabel icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } secondaries enrichedSecondaries { __typename ...additionalInformationPopoverSection } }  fragment priceLineHeading on PriceLineHeading { primary additionalInfo { __typename ...additionalInformationPopover } icon { __typename ...icon } size }  fragment pricePresentationAdditionalInformationPopover on PricePresentationAdditionalInformationPopover { primary closeLabel icon { __typename ...icon } analytics { __typename ...clientSideAnalytics } enrichedSecondaries { __typename ...additionalInformationPopoverSection } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsStackedDialogFooter on EGDSStackedDialogFooter { buttons { __typename ...egdsButton } }  fragment egdsDialogFooter on EGDSDialogFooter { __typename ...egdsStackedDialogFooter }  fragment pricePresentationAdditionalInformationDialog on PricePresentationAdditionalInformationDialog { closeAnalytics { __typename ...clientSideAnalytics } enrichedSecondaries { __typename ...additionalInformationPopoverSection } footer { __typename ...egdsDialogFooter } icon { __typename ...icon } openAnalytics { __typename ...clientSideAnalytics } }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment priceLineText on PriceLineText { primary theme weight additionalInfo { __typename ...additionalInformationPopover } additionalInformation { __typename ...pricePresentationAdditionalInformationPopover ...pricePresentationAdditionalInformationDialog } graphic { __typename ...UIGraphicFragment } icon { __typename ...icon } }  fragment APIIcon on Icon { __typename description id iconSize: size theme title token withBackground }  fragment priceLineBadge on PriceLineBadge { badge { __typename accessibility egdsElementId size text theme graphic { __typename ...APIIcon ...mark } } }  fragment inlinePriceLineText on InlinePriceLineText { inlineItems { __typename ...priceLineText } }  fragment pricePresentationLineItemMessage on PricePresentationLineItemMessage { __typename ...priceLineHeading ...priceLineText ...priceLineBadge ...inlinePriceLineText }  fragment pricePresentationLineItemEntry on PricePresentationLineItemEntry { primaryMessage { __typename ...pricePresentationLineItemMessage } secondaryMessages { __typename ...pricePresentationLineItemMessage } }  fragment pricePresentationLineItem on PricePresentationLineItem { name { __typename ...pricePresentationLineItemEntry } enrichedValue { __typename ...pricePresentationLineItemEntry } }  fragment pricePresentationSubSection on PricePresentationSubSection { header { __typename ...pricePresentationLineItem } items { __typename ...pricePresentationLineItem } }  fragment pricePresentationSection on PricePresentationSection { header { __typename ...pricePresentationLineItem } subSections { __typename ...pricePresentationSubSection } }  fragment pricePresentationFooter on PricePresentationFooter { header messages { __typename ...pricePresentationLineItemMessage } }  fragment pricePresentationTitle on PricePresentationTitle { primary }  fragment pricePresentation on PricePresentation { header { primary } sections { __typename ...pricePresentationSection } footer { __typename ...pricePresentationFooter } title { __typename ...pricePresentationTitle } }  fragment pricePresentationDialog on PricePresentationDialog { toolbar { __typename ...lodgingDialogToolbar } trigger { accessibilityLabel } }  fragment propertyPriceOption on PropertyPriceOption { strikeOut { amount formatted } accessibilityLabel disclaimer { value } priceDisclaimer { content primaryUIButton { accessibility primary } } formattedDisplayPrice displayPrice { formatted } }  fragment displayPrice on DisplayPrice { disclaimer { content title primaryUIButton { __typename ...uiPrimaryButton } } price { formatted accessibilityLabel } role }  fragment priceDisplayMessage on PriceDisplayMessage { lineItems { __typename ...displayPrice ...lodgingEnrichedMessage } }  fragment propertyPrice on PropertyPrice { options { __typename ...propertyPriceOption } lead { __typename ...money } roomNightMessage strikeOut { __typename ...money } displayMessages { __typename ...priceDisplayMessage } multiItemPriceToken strikeOutType total { amount } priceMessaging { __typename ...lodgingEnrichedMessage } reassuranceMessage { __typename ...lodgingEnrichedMessage } }  fragment date on Date { day month year }  fragment PropertyNaturalKey on PropertyNaturalKey { checkIn { __typename ...date } checkOut { __typename ...date } id inventoryType noCreditCard ratePlanId ratePlanType roomTypeId rooms { childAges numberOfAdults } petsIncluded shoppingPath }  fragment HotelOfferNaturalKey on PropertyNaturalKey { __typename ...PropertyNaturalKey businessModelType }  fragment OfferToken on OfferToken { lineOfBusiness token }  fragment LodgingPrepareCheckoutAction on LodgingPrepareCheckoutAction { offerTokens { __typename ...OfferToken } checkoutOptions { type value } totalPrice { __typename ...money } analyticsList { __typename ...uisPrimeClientSideAnalytics } moreDetailsAnalyticsList { __typename ...uisPrimeClientSideAnalytics } analytics { __typename ...clientSideAnalytics } adaptExSuccessEvents { __typename ...lodgingAdaptExAnalyticsEvent } }  fragment offer on Offer { action { __typename ...selectPackageActionInput } availability { available minRoomsLeft scarcityMessage } cancellationPolicy { cancellationWindow { day hour minute month year fullDateFormat } type } dealMarker deposit { amount } depositPolicies etpModalPolicies dynamicRateRule { description discountPercent discountType } fees { included description } mandatoryFees { dailyFees { __typename ...money } totalFees { __typename ...money } } noCreditCard offerBookButton { __typename ...lodgingForm } paymentModel priceBreakDownSummary { __typename ...priceSummary } pricePresentation @include(if: $includeLodgingOffersPriceDetails) { __typename ...pricePresentation } pricePresentationDialog @include(if: $includeLodgingOffersPriceDetails) { __typename ...pricePresentationDialog } pointsApplied price { __typename ...propertyPrice } priceAfterLoyaltyPointsApplied { options { __typename ...propertyPriceOption } lead { __typename ...money } } pricingScheme { type } propertyNaturalKeys { __typename ...HotelOfferNaturalKey } roomTypeId showTotalPrice sourceType totalPriceMessage lodgingPrepareCheckout { action { __typename ...LodgingPrepareCheckoutAction } } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment uiGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...iconFragment } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsHeading on EGDSHeading { text headingType }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment loyaltySpannableText on EGDSSpannableText { inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedTextFragment } text }  fragment loyaltySpannableListItem on EGDSSpannableListItem { graphic { __typename ...uiGraphicFragment } text { __typename ...loyaltySpannableText } }  fragment loyaltySpannableList on EGDSSpannableList { items { __typename ...loyaltySpannableListItem } listType }  fragment loyaltyMessages on LoyaltyMessages { impressionAnalytics { __typename ...clientSideAnalytics } messages { __typename ...loyaltySpannableList } }  fragment propertyInfoContentHeader on LodgingHeader { text subText mark { __typename ...mark } }  fragment reviewSummaryHighlight on ReviewSummaryHighlight { header { __typename ...egdsGraphicText } content }  fragment highlight on Highlights { icon { __typename ...icon } reviewSummaryHighlight { __typename ...reviewSummaryHighlight } clickAnalytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsThemeProviderConfig on EGDSThemeProviderConfig { isGradient isThemeBase themeProviderColor }  fragment egdsThemeProvider on EGDSThemeProvider { isColorThemeContainer darkMode { __typename ...egdsThemeProviderConfig } lightMode { __typename ...egdsThemeProviderConfig } }  fragment propertyInfoContentItem on PropertyInfoItem { text state background primary { __typename ...egdsGraphicText } moreInfo icon { __typename ...icon } subItems { listItems { text } } highlights { __typename ...highlight } themeProvider { __typename ...egdsThemeProvider } }  fragment propertyInfoContentItems on PropertyInfoContent { infoItems { __typename ...propertyInfoContentItem ...loyaltySpannableText } items { __typename ...propertyInfoContentItem } }  fragment propertyInfoContent on PropertyInfoContent { __typename header { __typename ...propertyInfoContentHeader } icon { __typename ...icon } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } jumpLink { icon { __typename ...icon } localizedName } ...propertyInfoContentItems adaptExAttemptEvents { __typename ...lodgingAdaptExAnalyticsEvent } seeMoreAction { __typename ... on MoreInfoDialog { dialog { __typename ...lodgingDialogToolbar } trigger { __typename ...lodgingDialogTriggerMessage } } } adaptExSuccessEvents { __typename ...lodgingAdaptExAnalyticsEvent } }  fragment lodgingInstallmentPlan on LodgingInstallmentPlan { installmentPlanDetails { __typename ... on AffirmInstallmentPlanDetails { apiKey elementAttributes { key value } } } }  fragment propertyPaymentPolicyDescriptions on PropertyPaymentPolicyDescriptions { __typename ... on PropertyInfoContent { __typename ...propertyInfoContent } ... on LodgingInstallmentPlan { __typename ...lodgingInstallmentPlan } }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment lodgingHeader on LodgingHeader { icon { __typename ...icon } badge { __typename ...badge } egdsStandardBadge { __typename ...egdsStandardBadge } text subText }  fragment lodgingPlainMessage on LodgingPlainMessage { value }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment lodgingStepIndicator on LodgingStepIndicator { accessibilityLabel steppers { text { text } state track { text { text accessibility } position } } }  fragment primaryInfo on PrimaryInfo { heading { text } subheading { text } }  fragment secondaryInfo on SecondaryInfo { title { text } message }  fragment messageSections on LodgingPolicy { messageSections { primaryInfo { __typename ...primaryInfo } secondaryInfo { __typename ...secondaryInfo } } }  fragment lodgingPolicy on LodgingPolicy { __typename title { text } stepIndicator { __typename ...lodgingStepIndicator } ...messageSections policyClientSideAnalytics { __typename ...clientSideAnalytics } }  fragment lodgingDetailedTimeline on LodgingDetailedTimeline { title { __typename ... on EGDSStylizedText { __typename ...egdsStylizedText } ... on EGDSGraphicText { __typename ...egdsGraphicText } } policies { __typename ...lodgingPolicy } footerMessage { __typename ...lodgingEnrichedMessage } }  fragment lodgingPolicyDialog on LodgingPolicyDialog { analyticsPayload policyContent { __typename ...lodgingDetailedTimeline } trigger { __typename ...lodgingDialogTriggerMessage } toolbar { __typename ...lodgingDialogToolbar } }  fragment ratePlanMessages on RatePlanMessage { __typename ...lodgingEnrichedMessage ...lodgingPlainDialog ...lodgingPlainMessage ...lodgingPolicyDialog }  fragment offerNotifications on LodgingNotificationsCard { header { __typename ...lodgingHeader } messages { __typename ...ratePlanMessages } }  fragment etpDialog on EtpDialog { content { messages { __typename ...egdsGraphicText } } trigger { value accessibilityLabel clientSideAnalytics { __typename ...clientSideAnalytics } } toolbar { clientSideAnalytics { __typename ...clientSideAnalytics } } }  fragment datelessCheckAvailability on DatelessCheckAvailability { checkAvailabilityButton { primary accessibility } }  fragment lodgingCardShoppingButton on ShoppingButton { accessibility actionId actions { accessibility actionId adaptExSuccessActionTracking { __typename ...adaptexCampaignTrackingDetail } analyticsPayload triggerType } buttonType disabled icon { __typename ...icon } primary }  fragment freeCancellation on RatePlan { highlightedMessages { __typename ...ratePlanMessages } }  fragment ratePlan on RatePlan { __typename id name description badge { __typename ...badge } amenities @include(if: $includeFallback) { additionalInformation category description icon { __typename ...icon } } clientSideAnalytics { __typename ...uisPrimeClientSideAnalytics } highlightedMessages { __typename ...lodgingPlainDialog } priceDetails { __typename ...offer } standardBadge { standardBadge { theme text } } confidenceMessage loyaltyMessage { __typename ...lodgingEnrichedMessage } loyaltyMessages { __typename ...loyaltyMessages } paymentPolicy { paymentType heading descriptionsV2 { __typename ...propertyPaymentPolicyDescriptions } paymentReassuranceMessage { __typename ...lodgingEnrichedMessage } } paymentReassuranceMessage { __typename ...lodgingEnrichedMessage } offerNotifications { __typename ...offerNotifications } reserveCallToAction @include(if: $includeCategorizedListings) { __typename ...etpDialog ...lodgingForm ...datelessCheckAvailability } etpDialogTopMessage { accessibilityLabel title { text } subtitle { text } } etpPresentedEvent { eventName payload } shoppingButton @include(if: $includeCategorizedListings) { __typename ...lodgingCardShoppingButton } ...freeCancellation }  fragment egdsElement on EGDSElement { egdsElementId }  fragment propertyContentSectionHeader on LodgingHeader { text subText icon { __typename ...icon } headerImage { description url } }  fragment propertyContentExpandoButton on LodgingButton { text accessibilityLabel analytics { __typename ...clientSideAnalytics } }  fragment propertyContentExpando on LodgingExpando { expandButton { __typename ...propertyContentExpandoButton } collapseButton { __typename ...propertyContentExpandoButton } items lines }  fragment egdsExpandoPeekFragment on EGDSExpandoPeek { expandedLabel collapsedLabel expanded collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } expandedAccessibilityText collapsedAccessibilityText items lines }  fragment propertyContentLodgingLinkMessage on LodgingLinkMessage { icon { __typename ...icon } link { referrerId uri { relativePath value } target clientSideAnalytics { __typename ...clientSideAnalytics } } value accessibilityLabel }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment propertyContentItemImages on PropertyContentItemImages { contents { image { __typename ...image } } }  fragment propertyContentItemMarkup on PropertyContentItemMarkup { content { text markupType } }  fragment propertyContentText on PropertyContentText { primary { value subtexts accessibilityLabel badge { __typename ...badge } icon { __typename ...icon } state egdsMark { __typename ...mark } } secondary { value } }  fragment propertyContentItemText on PropertyContentItemText { content { __typename ...propertyContentText } }  fragment propertyContentItemTexts on PropertyContentItemTexts { contents { __typename ...propertyContentText } }  fragment propertyContentItemGraphics on PropertyContentItemGraphics { graphicsV2 { __typename ... on Icon { id description title token } } }  fragment propertyContentLeadingGraphic on PropertyImage { alt image { description url } onClickAction { __typename ... on PropertyImageDetailDialogAction { scrollPageToRef trigger { accessibility analytics { __typename ...clientSideAnalytics } } } } }  fragment lodgingMediaItem on LodgingMediaItem { media { __typename ... on Image { __typename ...image thumbnailClickAnalytics { __typename ...clientSideAnalytics } } } mediaFit }  fragment lodgingGalleryCarousel on LodgingGalleryCarousel { accessibilityHeadingText media { __typename id trackingId ...lodgingMediaItem } intersectionAnalytics { __typename ...uisPrimeClientSideAnalytics } imageClickAnalytics { __typename ...uisPrimeClientSideAnalytics } nextButtonText previousButtonText navClickAnalytics { __typename ...clientSideAnalytics } adaptExAnalyticsAttemptEvents { __typename ...lodgingAdaptExAnalyticsEvent } adaptExAnalyticsSuccessEvents { __typename ...lodgingAdaptExAnalyticsEvent } }  fragment propertyContent on PropertyContent { maxColumns header { __typename ...propertyContentSectionHeader } expando { __typename ...propertyContentExpando } expandoPeek { __typename ...egdsExpandoPeekFragment } items { __typename ...propertyContentLodgingLinkMessage ...propertyContentItemImages ...propertyContentItemMarkup ...propertyContentItemText ...propertyContentItemTexts ...propertyContentItemGraphics } leadingGraphic { __typename ... on PropertyImage { __typename ...propertyContentLeadingGraphic } ... on LodgingGalleryCarousel { __typename ...lodgingGalleryCarousel } } }  fragment highlightedAttribute on HighlightedAttribute { icon { __typename ...icon } text }  fragment highlightedAttributesSection on HighlightedAttributesSection { accessibilityLabel attributes { __typename ...highlightedAttribute } impressionAnalytics { __typename ...clientSideAnalytics } }  fragment propertyUnitDetailsDialog on PropertyUnitDetailsDialog { content { details { header { subText text } contents { heading items { text } } } baseDialogFeatures { listItems { text icon { __typename ...icon } style } } dialogFeatures { listItems { text icon { __typename ...icon } style } } ratePlanTitle { __typename ...lodgingHeader } } toolbar { __typename ...lodgingDialogToolbar } trigger { __typename ...lodgingDialogTriggerMessage } }  fragment lodgingButton on LodgingButton { analytics { __typename ...clientSideAnalytics } text }  fragment egdsTextIconListItem on EGDSTextIconListItem { text style icon { __typename ...icon } nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsTextIconLinkListItem on EGDSTextIconLinkListItem { action { accessibility analytics { __typename ...clientSideAnalytics } resource { __typename ...uri } target } icon { __typename ...icon } text }  fragment egdsTextListItem on EGDSTextListItem { __typename ...egdsTextStandardListItem ...egdsTextIconListItem ...egdsTextIconLinkListItem }  fragment lodgingComplexDialog on LodgingComplexDialog { content { content title { text subText } } primaryUIButton { __typename ...uiPrimaryButton } toolbar { __typename ...lodgingDialogToolbar } trigger { __typename ...lodgingDialogTriggerMessage } }  fragment lodgingOfferSelectionHeader on LodgingOfferSelectionHeader { title { text subText } dialog { __typename ...lodgingComplexDialog } complexDialog { __typename ...lodgingPolicyDialog } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment egdsIconRating on EGDSIconRating { rating accessibility icon { __typename ...icon } }  fragment shoppingLink on ShoppingLink { actionId text trailingIcon { __typename ...icon } accessibility clickStreamAnalytics __typename }  fragment lodgingCardGuestRating on LodgingCardPhrase { phraseParts { __typename ...egdsIconRating ...egdsStylizedTextFragment ...egdsPlainText ...shoppingLink ... on ShoppingActionableIcon { __typename icon { __typename ...icon } actionId } } topRatedSentiment: parts { __typename ... on EGDSGraphicText { text graphic { __typename ...icon } accessibility } } actionIds { __typename ... on ShoppingActionTrigger { __typename accessibility actionId triggerType } } }  fragment lodgingCardRating on LodgingCardRating { badge { __typename ...egdsBadge } phrases { __typename ...lodgingCardGuestRating } }  fragment lodgingCardGuestRatingSection on LodgingCardRatingSectionV2 { __typename ... on LodgingCardRating { __typename ...lodgingCardRating } ... on LodgingCardPhrase { __typename ...lodgingCardGuestRating } }  fragment lodgingReviewSection on LodgingReviewSection { items { __typename ...egdsTextListItem } itemsHeader { __typename ...lodgingOfferSelectionHeader } rating { __typename ...lodgingCardGuestRatingSection } }  fragment shoppingNavigateToOverlay on ShoppingNavigateToOverlay { actionId analytics { __typename ...clientSideAnalytics } accessibility overlayId }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment shoppingNavigateToURI on ShoppingNavigateToURI { accessibility actionId analytics { __typename ...clientSideAnalytics } resource { __typename value ... on HttpURI { value relativePath } } target event { __typename ...clickStreamEventFragment } }  fragment shoppingScrollsToView on ShoppingScrollsToView { __typename actionId analytics { __typename ...clientSideAnalytics } event { __typename ...clickStreamEventFragment } targetRef }  fragment functionParams on ShoppingBasicFunctionParams { key value }  fragment shoppingInvokeFunction on ShoppingInvokeFunction { accessibility analytics { __typename ...clientSideAnalytics } actionId paramsId name functionType functionParams { __typename ...functionParams } }  fragment shoppingOverlay on ShoppingOverlay { __typename ... on EGDSSheet { closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } sheetType sheetTypes { sheetType viewSize __typename } } }  fragment shoppingOverlayContainer on ShoppingOverlayContainer { __typename contentId overlayId overlay { __typename ...shoppingOverlay } }  fragment shoppingProductJoinListContainer on ShoppingJoinListContainer { actions { __typename ... on ShoppingNavigateToOverlay { __typename ...shoppingNavigateToOverlay } ... on ShoppingNavigateToURI { __typename ...shoppingNavigateToURI } ... on ShoppingScrollsToView { __typename ...shoppingScrollsToView } ... on ShoppingInvokeFunction { __typename ...shoppingInvokeFunction } } overlays { __typename ...shoppingOverlayContainer } }  fragment propertyUnit on PropertyUnit { description id header { text } unitGallery { __typename ...propertyImageGallery } ratePlans { __typename ...ratePlan } matchingFilterIds roomAmenities { header { text icon { __typename ...icon } } bodySubSections { elements { __typename ...egdsElement ...propertyContent } contents { __typename ...propertyContent } maxColumns } } roomHighlights { __typename header { __typename ...lodgingHeader } adaptExAttemptEvents { __typename ...lodgingAdaptExAnalyticsEvent } ...propertyInfoContentItems } roomHighlightsV2 { __typename ...highlightedAttributesSection } features { text graphic { __typename ...icon ...mark } icon { id } } detailsDialog { __typename ...propertyUnitDetailsDialog } availabilityCallToAction { __typename ...lodgingButton ...lodgingPlainMessage } spaceDetails { header { __typename ...lodgingHeader } summary spaces { name description icons { __typename ...icon } } } lodgingReview { __typename ...lodgingReviewSection } shoppingJoinListContainer { __typename ...shoppingProductJoinListContainer } }  fragment lodgingStickyButton on LodgingStickyButton { analytics { __typename ...clientSideAnalytics } text }  fragment messagingResultTitle on MessagingResultTitle { text egdsMark { __typename ...mark } icon { __typename ...icon } }  fragment messagingAction on MessagingAction { text linkUrl actionDetails { action details title accessibilityLabel } analytics { __typename ...clientSideAnalytics } }  fragment messageResult on MessageResult { title { __typename ...messagingResultTitle } subtitle { __typename ...messagingResultTitle } action { primary { __typename ...messagingAction } secondary { __typename ...messagingAction } } index type featuredImage { __typename ...image } footerText }  fragment propertyInfoItem on PropertyInfoItem { text moreInfo icon { __typename ...icon } graphic { __typename ...icon ...mark } moreInfoDialog { __typename ...lodgingPlainDialog } theme }  fragment lodgingExpandoItemsCard on LodgingExpandoItemsCard { background expando { collapsedLabel collapseAnalytics { __typename ...clientSideAnalytics } expandedLabel expandAnalytics { __typename ...clientSideAnalytics } } header { __typename ...lodgingHeader } items { text icon { __typename ...icon } } }  fragment lodgingOfferOption on LodgingOfferOption { clientSideAnalytics { linkName referrerId } description dialog { __typename ...lodgingPlainDialog } enabled optionId price subText selected }  fragment lodgingEgdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } accessibility }  fragment lodgingCategorizedUnit on LodgingCategorizedUnit { unitId header { __typename ...lodgingHeader } featureHeader { __typename ...egdsHeading } baseFeatures { primary { text graphic { __typename ... on Icon { __typename ...icon } } } } features { __typename ...propertyInfoItem } footerButton { __typename ...egdsButton } footerText { text impressionAnalytics { linkName referrerId eventType uisPrimeMessages { messageContent schemaName } } accessibilityLabel } highlightedMessages { __typename ...ratePlanMessages } expandoItemsCard { __typename ...lodgingExpandoItemsCard } primaryHeader { __typename ...lodgingOfferSelectionHeader } secondaryHeader { __typename ...lodgingOfferSelectionHeader } tertiaryHeader { __typename ...lodgingOfferSelectionHeader } primarySelections { primarySelection { __typename ...lodgingOfferOption } secondarySelections { secondarySelection { __typename ...lodgingOfferOption } tertiarySelections { __typename ...lodgingOfferOption } } propertyUnit { __typename ...propertyUnit } } lodgingReview { __typename ...lodgingReviewSection } roomDifferentiators { __typename ...highlightedAttributesSection } generatedHighlights { __typename ...lodgingEgdsGraphicText } tnlFields { key value } }  fragment shoppingContext on ShoppingContext { multiItem { id packageType } }  fragment egdsFilterPill on EGDSBasicPill { __typename accessibility disabled icon { __typename ...iconFragment } id name primary selectAnalytics { __typename ...clientSideAnalytics } deselectAnalytics { __typename ...clientSideAnalytics } selected selectedText value }  fragment lodgingOfferFilters on LodgingOfferFilters { accessibilityHeader filterPills { __typename ...egdsFilterPill } heading { __typename ...egdsHeading } impressionTracking { __typename ...clientSideAnalytics } liveAnnounce }  fragment displayPriceSummaryItem on DisplayPriceSummaryItem { leadPrice { __typename ...lodgingEnrichedMessage } priceLabel { __typename ...lodgingEnrichedMessage } }  fragment totalPriceSummary on TotalPriceSummary { amount { value } label { value } }  fragment propertyImage on PropertyImage { alt fallbackImage { url } image { description url } subjectId }  fragment uiToggle on UIToggle { checked enabled label checkedLabel uncheckedLabel checkedAccessibilityLabel uncheckedAccessibilityLabel checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment egdsStandardSwitch on EGDSStandardSwitch { id enabled checked checkedLabel uncheckedLabel checkedDescription uncheckedDescription checkedAccessibilityLabel uncheckedAccessibilityLabel checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment listingsToggle on ListingsToggle { button analytics { toggled { __typename ...clientSideAnalytics } untoggled { __typename ...clientSideAnalytics } } localizationMap { __typename ... on GraphQLPair { key value } } }  fragment offerCategoryMessage on OfferCategoryMessage { icon { __typename ...icon } message { __typename ...egdsStylizedText } }  fragment offerCategory on OfferCategory { actionId heading { text } media { __typename ... on Image { __typename ...image } } messages { __typename ...offerCategoryMessage } impressionAnalytics { __typename ...clientSideAnalytics } }  fragment offerCategoryOverlayContentBodyCategorizedOffers on OfferCategoryOverlayContentBodyCategorizedOffers { messages { __typename ...offerCategoryMessage } offerIdentifiers offerFilters { __typename ...lodgingOfferFilters } }  fragment offerCategoryHeading on OfferCategoryHeading { text }  fragment offerCategoryOverlayContent on OfferCategoryOverlayContent { body { __typename ...offerCategoryOverlayContentBodyCategorizedOffers } heading { __typename ...offerCategoryHeading } }  fragment lodgingShoppingNavigateToOverlay on ShoppingNavigateToOverlay { actionId overlayId analytics { __typename ...clientSideAnalytics } }  fragment allOffersSection on AllOffersSection { actionId impressionAnalytics { __typename ...clientSideAnalytics } primaryButton { __typename ...uiPrimaryButton } }  fragment offerCategoriesSection on OfferCategoriesSection { heading offerCategories { __typename ...offerCategory } overlayContents { content { __typename ...offerCategoryOverlayContent } contentId } shoppingJoinListContainer { actions { __typename ...lodgingShoppingNavigateToOverlay } overlays { contentId overlayId overlay { __typename ... on EGDSSheet { closeAnalytics { __typename ...clientSideAnalytics } } } } } allOffersSection { __typename ...allOffersSection } }  fragment additionalFeesRow on AdditionalFeesRow { name value }  fragment additionalFeesSectionContent on AdditionalFeesSectionContent { __typename ...additionalFeesRow ...egdsPlainText }  fragment additionalFeesSection on AdditionalFeesSection { title content { __typename ...additionalFeesSectionContent } }  fragment lodgingAdditionalFeesContent on LodgingAdditionalFeesContent { title body { __typename ...additionalFeesSection } }  fragment additionalFeesFragment on ShoppingOfferDetailsContentContainer { content { __typename ...lodgingAdditionalFeesContent } contentId }  fragment allOffersInclude on AllOffersInclude { badges { __typename ...egdsStandardBadge } expando { __typename ... on EGDSExpandoPeek { collapsedLabel expandedLabel expanded collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } items } } header impressionAnalytics { eventType linkName referrerId uisPrimeMessages { messageContent schemaName } } }  fragment propertyUnitCategorization on OfferDetails { id soldOut units @include(if: $includeUnits) { __typename ...propertyUnit } includedPerks { header { text accessibilityLabel icon { __typename ...icon } } icon { __typename ...icon } iconAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } } items { text graphic { __typename ...icon ...mark } } } stickyBar @include(if: $includeFallback) { propertyPrice { __typename ...propertyPrice } stickyButton { __typename ...lodgingStickyButton } displayPrice price { __typename ...propertyPriceOption } qualifier subText } listings @include(if: $includeFallback) { __typename ...messageResult } categorizedListings @include(if: $includeCategorizedListings) { __typename ...lodgingCategorizedUnit ...lodgingHeader } legalBanner @include(if: $includeFallback) { title { text } subtitle { text } type } errorMessage { title { text theme } } offerLevelMessages { __typename ...messageResult } shoppingContext { __typename ...shoppingContext } offerFilters { __typename ...lodgingOfferFilters } propertyHighlightSection { label header { mark { __typename ...mark } icon { __typename ...icon } } subSections { description } } singleUnitOffer @include(if: $includeFallback) { id displayPrice { __typename ...displayPriceSummaryItem } totalPrice { __typename ...totalPriceSummary } ratePlans { __typename ...ratePlan } } singleUnitOfferDialog { trigger { value secondaryValue } } spaceDetails { header { text } floorPlan { images { __typename ...propertyImage } } spaces { name description icons { __typename ...icon } } summary } loyaltyDiscount { pointsToggle { __typename ...uiToggle } } lodgingOneKeyBurnSwitch { switchGraphic: graphic { __typename ... on Icon { __typename ...icon } ... on Mark { description token } } switch { __typename ...egdsStandardSwitch } impressionTracking { __typename ...clientSideAnalytics } } listingsToggle { __typename ...listingsToggle } experimentalOfferCategoriesSection { __typename ...offerCategoriesSection } clickstreamEvents tnlFields { key value } contents { __typename ...additionalFeesFragment } shoppingJoinListContainer { __typename ...shoppingProductJoinListContainer } allOffersInclude @include(if: $includeAllOffersInclude) { __typename ...allOffersInclude } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidPropertyOffersPropertyInfoQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lqy/b$b;", "Lma/y0$a;", "Lqy/b$c;", "propertyOffers", "<init>", "(Lqy/b$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lqy/b$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lqy/b$c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.b$b, reason: from toString */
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

    /* compiled from: AndroidPropertyOffersPropertyInfoQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqy/b$c;", "", "", "__typename", "Lsy/np;", "propertyUnitCategorization", "<init>", "(Ljava/lang/String;Lsy/np;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/np;", "()Lsy/np;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.b$c, reason: from toString */
    public static final /* data */ class PropertyOffers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyUnitCategorization propertyUnitCategorization;

        public PropertyOffers(@NotNull String __typename, @NotNull PropertyUnitCategorization propertyUnitCategorization) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyUnitCategorization, "propertyUnitCategorization");
            this.__typename = __typename;
            this.propertyUnitCategorization = propertyUnitCategorization;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyUnitCategorization getPropertyUnitCategorization() {
            return this.propertyUnitCategorization;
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
            if (!(other instanceof PropertyOffers)) {
                return false;
            }
            PropertyOffers propertyOffers = (PropertyOffers) other;
            return Intrinsics.m123810e(this.__typename, propertyOffers.__typename) && Intrinsics.m123810e(this.propertyUnitCategorization, propertyOffers.propertyUnitCategorization);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyUnitCategorization.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyOffers(__typename=" + this.__typename + ", propertyUnitCategorization=" + this.propertyUnitCategorization + ")";
        }
    }

    public AndroidPropertyOffersPropertyInfoQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<PropertyMarketingInfoInput> marketing, @NotNull AbstractC46506w0<ProductIdentifierInput> productIdentifier, @NotNull String propertyId, @NotNull AbstractC46506w0<String> referrer, @NotNull AbstractC46506w0<PropertySearchCriteriaInput> searchCriteria, @NotNull AbstractC46506w0<SearchOfferInput> searchOffer, @NotNull AbstractC46506w0<ShoppingContextInput> shoppingContext, @NotNull AbstractC46506w0<PropertyTravelAdTrackingInfoInput> travelAdTrackingInfo, boolean z14, boolean z15, @NotNull AbstractC46506w0<Boolean> includeFallback, @NotNull AbstractC46506w0<Boolean> includeUnits, @NotNull AbstractC46506w0<Boolean> includeAllOffersInclude) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(marketing, "marketing");
        Intrinsics.checkNotNullParameter(productIdentifier, "productIdentifier");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        Intrinsics.checkNotNullParameter(referrer, "referrer");
        Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
        Intrinsics.checkNotNullParameter(searchOffer, "searchOffer");
        Intrinsics.checkNotNullParameter(shoppingContext, "shoppingContext");
        Intrinsics.checkNotNullParameter(travelAdTrackingInfo, "travelAdTrackingInfo");
        Intrinsics.checkNotNullParameter(includeFallback, "includeFallback");
        Intrinsics.checkNotNullParameter(includeUnits, "includeUnits");
        Intrinsics.checkNotNullParameter(includeAllOffersInclude, "includeAllOffersInclude");
        this.context = context;
        this.marketing = marketing;
        this.productIdentifier = productIdentifier;
        this.propertyId = propertyId;
        this.referrer = referrer;
        this.searchCriteria = searchCriteria;
        this.searchOffer = searchOffer;
        this.shoppingContext = shoppingContext;
        this.travelAdTrackingInfo = travelAdTrackingInfo;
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
        return C46463b.m146340d(C66763g.f267473a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<Boolean> m197098b() {
        return this.includeAllOffersInclude;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIncludeCategorizedListings() {
        return this.includeCategorizedListings;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<Boolean> m197100d() {
        return this.includeFallback;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m197111a();
    }

    /* renamed from: e, reason: from getter */
    public final boolean getIncludeLodgingOffersPriceDetails() {
        return this.includeLodgingOffersPriceDetails;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidPropertyOffersPropertyInfoQuery)) {
            return false;
        }
        AndroidPropertyOffersPropertyInfoQuery androidPropertyOffersPropertyInfoQuery = (AndroidPropertyOffersPropertyInfoQuery) other;
        return Intrinsics.m123810e(this.context, androidPropertyOffersPropertyInfoQuery.context) && Intrinsics.m123810e(this.marketing, androidPropertyOffersPropertyInfoQuery.marketing) && Intrinsics.m123810e(this.productIdentifier, androidPropertyOffersPropertyInfoQuery.productIdentifier) && Intrinsics.m123810e(this.propertyId, androidPropertyOffersPropertyInfoQuery.propertyId) && Intrinsics.m123810e(this.referrer, androidPropertyOffersPropertyInfoQuery.referrer) && Intrinsics.m123810e(this.searchCriteria, androidPropertyOffersPropertyInfoQuery.searchCriteria) && Intrinsics.m123810e(this.searchOffer, androidPropertyOffersPropertyInfoQuery.searchOffer) && Intrinsics.m123810e(this.shoppingContext, androidPropertyOffersPropertyInfoQuery.shoppingContext) && Intrinsics.m123810e(this.travelAdTrackingInfo, androidPropertyOffersPropertyInfoQuery.travelAdTrackingInfo) && this.includeCategorizedListings == androidPropertyOffersPropertyInfoQuery.includeCategorizedListings && this.includeLodgingOffersPriceDetails == androidPropertyOffersPropertyInfoQuery.includeLodgingOffersPriceDetails && Intrinsics.m123810e(this.includeFallback, androidPropertyOffersPropertyInfoQuery.includeFallback) && Intrinsics.m123810e(this.includeUnits, androidPropertyOffersPropertyInfoQuery.includeUnits) && Intrinsics.m123810e(this.includeAllOffersInclude, androidPropertyOffersPropertyInfoQuery.includeAllOffersInclude);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<Boolean> m197102f() {
        return this.includeUnits;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<PropertyMarketingInfoInput> m197103g() {
        return this.marketing;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<ProductIdentifierInput> m197104h() {
        return this.productIdentifier;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.context.hashCode() * 31) + this.marketing.hashCode()) * 31) + this.productIdentifier.hashCode()) * 31) + this.propertyId.hashCode()) * 31) + this.referrer.hashCode()) * 31) + this.searchCriteria.hashCode()) * 31) + this.searchOffer.hashCode()) * 31) + this.shoppingContext.hashCode()) * 31) + this.travelAdTrackingInfo.hashCode()) * 31) + Boolean.hashCode(this.includeCategorizedListings)) * 31) + Boolean.hashCode(this.includeLodgingOffersPriceDetails)) * 31) + this.includeFallback.hashCode()) * 31) + this.includeUnits.hashCode()) * 31) + this.includeAllOffersInclude.hashCode();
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
        return "043f7fbf0e9504f13d5c4bfbd3e8dea9a87828929fc12ae3d402e1333aeb5484";
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<String> m197106j() {
        return this.referrer;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<PropertySearchCriteriaInput> m197107k() {
        return this.searchCriteria;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<SearchOfferInput> m197108l() {
        return this.searchOffer;
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC46506w0<ShoppingContextInput> m197109m() {
        return this.shoppingContext;
    }

    @NotNull
    /* renamed from: n */
    public final AbstractC46506w0<PropertyTravelAdTrackingInfoInput> m197110n() {
        return this.travelAdTrackingInfo;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidPropertyOffersPropertyInfo";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C76790b.f311530a.m240588a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C66773i.f267499a.m209446a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidPropertyOffersPropertyInfoQuery(context=" + this.context + ", marketing=" + this.marketing + ", productIdentifier=" + this.productIdentifier + ", propertyId=" + this.propertyId + ", referrer=" + this.referrer + ", searchCriteria=" + this.searchCriteria + ", searchOffer=" + this.searchOffer + ", shoppingContext=" + this.shoppingContext + ", travelAdTrackingInfo=" + this.travelAdTrackingInfo + ", includeCategorizedListings=" + this.includeCategorizedListings + ", includeLodgingOffersPriceDetails=" + this.includeLodgingOffersPriceDetails + ", includeFallback=" + this.includeFallback + ", includeUnits=" + this.includeUnits + ", includeAllOffersInclude=" + this.includeAllOffersInclude + ")";
    }
}
