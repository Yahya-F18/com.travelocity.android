package p317ic;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import mc.C46605i;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesStatsRequestInput;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p345jc.C36387c0;
import p345jc.C36390d0;
import p378kc.AffiliatesLodgingStatsSuccessResponse;
import p378kc.AffiliatesStatsFailureResponse;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesStatsQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003-')B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b'\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00061"}, m122960d2 = {"Lic/i;", "Lma/y0;", "Lic/i$c;", "Lmd0/u40;", "context", "Lmd0/s7;", "clientContext", "Lmd0/mg;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lmd0/s7;Lmd0/mg;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/s7;", "()Lmd0/s7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/mg;", "()Lmd0/mg;", "d", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ic.i, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesStatsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f129100e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesClientContextInput clientContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesStatsRequestInput request;

    /* compiled from: AffiliatesStatsQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lic/i$a;", "", "", "__typename", "Lkc/gi;", "affiliatesLodgingStatsSuccessResponse", "Lkc/sp;", "affiliatesStatsFailureResponse", "<init>", "(Ljava/lang/String;Lkc/gi;Lkc/sp;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lkc/gi;", "()Lkc/gi;", "Lkc/sp;", "()Lkc/sp;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.i$a, reason: from toString */
    public static final /* data */ class AffiliatesStats {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesLodgingStatsSuccessResponse affiliatesLodgingStatsSuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final AffiliatesStatsFailureResponse affiliatesStatsFailureResponse;

        public AffiliatesStats(@NotNull String __typename, AffiliatesLodgingStatsSuccessResponse affiliatesLodgingStatsSuccessResponse, AffiliatesStatsFailureResponse affiliatesStatsFailureResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesLodgingStatsSuccessResponse = affiliatesLodgingStatsSuccessResponse;
            this.affiliatesStatsFailureResponse = affiliatesStatsFailureResponse;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesLodgingStatsSuccessResponse getAffiliatesLodgingStatsSuccessResponse() {
            return this.affiliatesLodgingStatsSuccessResponse;
        }

        /* renamed from: b, reason: from getter */
        public final AffiliatesStatsFailureResponse getAffiliatesStatsFailureResponse() {
            return this.affiliatesStatsFailureResponse;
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
            if (!(other instanceof AffiliatesStats)) {
                return false;
            }
            AffiliatesStats affiliatesStats = (AffiliatesStats) other;
            return Intrinsics.m123810e(this.__typename, affiliatesStats.__typename) && Intrinsics.m123810e(this.affiliatesLodgingStatsSuccessResponse, affiliatesStats.affiliatesLodgingStatsSuccessResponse) && Intrinsics.m123810e(this.affiliatesStatsFailureResponse, affiliatesStats.affiliatesStatsFailureResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesLodgingStatsSuccessResponse affiliatesLodgingStatsSuccessResponse = this.affiliatesLodgingStatsSuccessResponse;
            int iHashCode2 = (iHashCode + (affiliatesLodgingStatsSuccessResponse == null ? 0 : affiliatesLodgingStatsSuccessResponse.hashCode())) * 31;
            AffiliatesStatsFailureResponse affiliatesStatsFailureResponse = this.affiliatesStatsFailureResponse;
            return iHashCode2 + (affiliatesStatsFailureResponse != null ? affiliatesStatsFailureResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AffiliatesStats(__typename=" + this.__typename + ", affiliatesLodgingStatsSuccessResponse=" + this.affiliatesLodgingStatsSuccessResponse + ", affiliatesStatsFailureResponse=" + this.affiliatesStatsFailureResponse + ")";
        }
    }

    /* compiled from: AffiliatesStatsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lic/i$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.i$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m101242a() {
            return "query AffiliatesStats($context: ContextInput!, $clientContext: AffiliatesClientContextInput!, $request: AffiliatesStatsRequestInput!) { affiliatesStats(context: $context, clientContext: $clientContext, request: $request) { __typename ...affiliatesLodgingStatsSuccessResponse ...affiliatesStatsFailureResponse } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment egdsImageCard on EGDSImageCard { description id image { __typename ...image } subTitle title }  fragment egdsElement on EGDSElement { egdsElementId }  fragment affiliatesInteractionAnalyticEvent on AffiliatesInteractionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesImpressionAnalyticEvent on AffiliatesImpressionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesCreateLinkAction on AffiliatesCreateLinkAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOutwardLinkAction on AffiliatesOutwardLinkAction { url openLinkInExternalView analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesAnalyticEvent on AffiliatesAnalyticEvent { __typename eventVersion __typename eventName __typename payload }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment affiliatesViewCollectionAction on AffiliatesViewCollectionAction { __typename analytics { __typename ...affiliatesAnalyticEvent } __typename unexpectedErrorMessage { __typename ...uiBanner } }  fragment affiliatesViewCollectionItemAction on AffiliatesViewCollectionItemAction { __typename analytics { __typename ...affiliatesAnalyticEvent } __typename unexpectedErrorMessage { __typename ...uiBanner } }  fragment affiliatesViewStatsAction on AffiliatesViewStatsAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesInwardLinkAction on AffiliatesInwardLinkAction { url analytics { __typename ...affiliatesInteractionAnalyticEvent } }  fragment affiliatesLinkAction on AffiliatesLinkAction { __typename ...affiliatesCreateLinkAction ...affiliatesOutwardLinkAction ...affiliatesViewCollectionAction ...affiliatesViewCollectionItemAction ...affiliatesViewStatsAction ...affiliatesInwardLinkAction }  fragment affiliatesImageCarouselItem on AffiliatesImageCarouselItem { __typename card { __typename ...egdsImageCard } __typename cardLinkAction { __typename ...affiliatesLinkAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment affiliatesIconText on AffiliatesIconText { graphic { __typename ...icon ...mark } text { __typename ...egdsStylizedTextFragment } }  fragment affiliatesLodgingCardCarouselItem on AffiliatesLodgingCardCarouselItem { __typename amenities { __typename ...affiliatesIconText } __typename cardLinkAction { __typename ...affiliatesLinkAction } __typename id __typename image { __typename ...image } __typename overAllDescription __typename overAllRating __typename reviewsStat __typename subTitle __typename title }  fragment affiliatesCarouselItem on AffiliatesCarouselItem { __typename ...affiliatesImageCarouselItem ...affiliatesLodgingCardCarouselItem }  fragment affiliatesPagingNextAction on AffiliatesPagingNextAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesPagingPrevAction on AffiliatesPagingPrevAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesPagingButton on AffiliatesPagingButton { accessibility disabled iconId iconTitle action { __typename ...affiliatesPagingNextAction ...affiliatesPagingPrevAction } }  fragment affiliatesCarousel on AffiliatesCarousel { __typename items { __typename ...affiliatesCarouselItem } __typename nextButton { __typename ...affiliatesPagingButton } __typename previousButton { __typename ...affiliatesPagingButton } __typename title }  fragment affiliatesContent on AffiliatesContent { __typename description __typename subtitle __typename title }  fragment egdsExpandoPeek on EGDSExpandoPeek { __typename collapseAnalytics { __typename ...clientSideAnalytics } __typename collapsedAccessibilityText __typename collapsedLabel __typename expandAnalytics { __typename ...clientSideAnalytics } __typename expanded __typename expandedAccessibilityText __typename expandedLabel __typename items __typename lines }  fragment affiliatesHighlightedReview on AffiliatesHighlightedReview { __typename date __typename rating __typename reviewerName __typename text __typename textControl { __typename ...egdsExpandoPeek } __typename title }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment affiliatesStatsBackAction on AffiliatesBackAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesStatsCancelAction on AffiliatesCancelAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCloseAction on AffiliatesCloseAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCloseToolbarAction on AffiliatesCloseToolbarAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } unexpectedErrorMessage { __typename ...egdsElement } }  fragment affiliatesCopyLinkAction on AffiliatesCopyLinkAction { url toast { text egdsElementId button { primary disabled egdsElementId accessibility icon { description id title token theme } analytics { __typename ...clientSideAnalytics } } } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCreateTagSaveAction on AffiliatesCreateTagSaveAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesDeleteAction on AffiliatesDeleteAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesDownloadImageAction on AffiliatesDownloadImageAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesLinkAccountAction on AffiliatesLinkAccountAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesNavigateAction on AffiliatesNavigateAction { destination analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenMenuAction on AffiliatesOpenMenuAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesOpenCloseToolbarDialogAction on AffiliatesOpenCloseToolbarDialogAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenPartnerDetailsAction on AffiliatesOpenPartnerDetailsAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenToolboxAction on AffiliatesOpenToolboxAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesSaveAction on AffiliatesSaveAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment egdsToast on EGDSToast { text }  fragment affiliatesShareLinkAction on AffiliatesShareLinkAction { toast { __typename ...egdsToast } url analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowCollectionFormAction on AffiliatesShowCollectionFormAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowCollectionItemFormAction on AffiliatesShowCollectionItemFormAction { __typename analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowDownloadImagesGalleryFormAction on AffiliatesShowDownloadImagesGalleryFormAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowHighlightedReviewsInfoAction on AffiliatesShowHighlightedReviewsInfoAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesSignInFirstAction on AffiliatesSignInFirstAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesVanityLinkSaveAction on AffiliatesVanityLinkSaveAction { statusMessage { text { __typename ...egdsStylizedTextFragment } graphic { __typename ...icon ...mark } } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesBackAction on AffiliatesBackAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesActionButton on AffiliatesButton { __typename button { __typename ...egdsButton } __typename showActionProgress __typename action { __typename ...affiliatesStatsBackAction ...affiliatesStatsCancelAction ...affiliatesCloseAction ...affiliatesCloseToolbarAction ...affiliatesCopyLinkAction ...affiliatesCreateLinkAction ...affiliatesCreateTagSaveAction ...affiliatesDeleteAction ...affiliatesDownloadImageAction ...affiliatesLinkAccountAction ...affiliatesNavigateAction ...affiliatesOpenMenuAction ...affiliatesOpenCloseToolbarDialogAction ...affiliatesOpenPartnerDetailsAction ...affiliatesOpenToolboxAction ...affiliatesOutwardLinkAction ...affiliatesSaveAction ...affiliatesShareLinkAction ...affiliatesShowCollectionFormAction ...affiliatesShowCollectionItemFormAction ...affiliatesShowDownloadImagesGalleryFormAction ...affiliatesShowHighlightedReviewsInfoAction ...affiliatesSignInFirstAction ...affiliatesVanityLinkSaveAction ...affiliatesViewStatsAction ...affiliatesBackAction } }  fragment affiliatesSpannableTextItem on AffiliatesSpannableTextItem { __typename text }  fragment affiliatesStatsSpannableText on AffiliatesSpannableText { __typename inlineContent { __typename ...affiliatesSpannableTextItem } }  fragment affiliatesInfoDialog on AffiliatesInfoDialog { __typename closeButton { __typename ...affiliatesActionButton } __typename message { __typename ...affiliatesStatsSpannableText } }  fragment affiliatesHighlightedReviews on AffiliatesHighlightedReviews { __typename criticalReview { __typename ...affiliatesHighlightedReview } __typename infoButton { __typename ...affiliatesActionButton } __typename infoDialog { __typename ...affiliatesInfoDialog } __typename positiveReview { __typename ...affiliatesHighlightedReview } __typename title }  fragment egdsProgressBar on EGDSProgressBar { __typename accessibilityLabel __typename percent __typename progressDescription __typename title }  fragment affiliatesRatings on AffiliatesRatings { __typename categories { __typename ...affiliatesContent } __typename grades { __typename ...egdsProgressBar } __typename overAllDescription __typename overAllRating __typename title }  fragment affiliatesReviews on AffiliatesReviews { __typename highlightedReviews { __typename ...affiliatesHighlightedReviews } __typename ratings { __typename ...affiliatesRatings } }  fragment affiliatesAnalyticsInfo on AffiliatesAnalyticsInfo { __typename alternateProperties { __typename ...affiliatesCarousel } __typename avgStay { __typename ...affiliatesContent } __typename guestReviews { __typename ...affiliatesReviews } __typename popularPlacesToVisit { __typename ...affiliatesCarousel } __typename title }  fragment affiliatesCommissionInfoItem on AffiliatesCommissionInfoItem { __typename title __typename value }  fragment affiliatesCommissionInfo on AffiliatesCommissionInfo { __typename avgBookingValue { __typename ...affiliatesCommissionInfoItem } __typename brandDomain __typename brandLogo { __typename ...mark } __typename commissionRate { __typename ...affiliatesCommissionInfoItem } __typename estimatedCommission { __typename ...affiliatesCommissionInfoItem } __typename title __typename validityPeriod { __typename ...affiliatesCommissionInfoItem } }  fragment affiliatesStandardLink on AffiliatesStandardLink { text subtext disabled icon { __typename ...icon } iconPosition action { __typename ...affiliatesOutwardLinkAction ...affiliatesViewStatsAction ...affiliatesCreateLinkAction ...affiliatesNavigateAction } }  fragment affiliatesStatsLodgingInfo on AffiliatesLodgingInfo { __typename propertyImage { __typename ...image } __typename propertyName }  fragment affiliatesLodgingStatsSuccessResponse on AffiliatesLodgingStatsSuccessResponse { __typename analyticsInfo { __typename ...affiliatesAnalyticsInfo } __typename closeAction { __typename ...affiliatesCloseAction } __typename commissionInfo { __typename ...affiliatesCommissionInfo } __typename getLink { __typename ...affiliatesStandardLink } __typename impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } __typename lodgingInfo { __typename ...affiliatesStatsLodgingInfo } }  fragment affiliatesStatsFailureResponse on AffiliatesStatsFailureResponse { __typename banner { __typename ...uiBanner } __typename closeAction { __typename ...affiliatesCloseAction } __typename getLink { __typename ...affiliatesStandardLink } __typename impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AffiliatesStatsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lic/i$c;", "Lma/y0$a;", "Lic/i$a;", "affiliatesStats", "<init>", "(Lic/i$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lic/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lic/i$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.i$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesStats affiliatesStats;

        public Data(@NotNull AffiliatesStats affiliatesStats) {
            Intrinsics.checkNotNullParameter(affiliatesStats, "affiliatesStats");
            this.affiliatesStats = affiliatesStats;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesStats getAffiliatesStats() {
            return this.affiliatesStats;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.affiliatesStats, ((Data) other).affiliatesStats);
        }

        public int hashCode() {
            return this.affiliatesStats.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(affiliatesStats=" + this.affiliatesStats + ")";
        }
    }

    public AffiliatesStatsQuery(@NotNull ContextInput context, @NotNull AffiliatesClientContextInput clientContext, @NotNull AffiliatesStatsRequestInput request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(request, "request");
        this.context = context;
        this.clientContext = clientContext;
        this.request = request;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AffiliatesClientContextInput getClientContext() {
        return this.clientContext;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C36387c0.f139683a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AffiliatesStatsRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m101242a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesStatsQuery)) {
            return false;
        }
        AffiliatesStatsQuery affiliatesStatsQuery = (AffiliatesStatsQuery) other;
        return Intrinsics.m123810e(this.context, affiliatesStatsQuery.context) && Intrinsics.m123810e(this.clientContext, affiliatesStatsQuery.clientContext) && Intrinsics.m123810e(this.request, affiliatesStatsQuery.request);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.clientContext.hashCode()) * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "2f7265cdd30098c9a0bcf1fd70064d05d54c3faf2793d7799045e9e4441ebfde";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "AffiliatesStats";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C46605i.f187303a.m146840a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C36390d0.f139692a.m108798a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AffiliatesStatsQuery(context=" + this.context + ", clientContext=" + this.clientContext + ", request=" + this.request + ")";
    }
}
