package p176dc;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import ec.C24471b;
import ec.C24472c;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesTravelerShopDetailsRequestInput;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p237fc.ErrorResponse;
import p237fc.SuccessResponse;
import p286hc.C31815a;
import qa.InterfaceC62145g;

/* compiled from: AffiliateTravelerShopQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003-')B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b'\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00061"}, m122960d2 = {"Ldc/a;", "Lma/y0;", "Ldc/a$c;", "Lmd0/u40;", "context", "Lmd0/s7;", "clientContext", "Lmd0/hi;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lmd0/s7;Lmd0/hi;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/s7;", "()Lmd0/s7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/hi;", "()Lmd0/hi;", "d", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dc.a, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliateTravelerShopQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f74625e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesClientContextInput clientContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesTravelerShopDetailsRequestInput request;

    /* compiled from: AffiliateTravelerShopQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ldc/a$a;", "", "", "__typename", "Lfc/b6;", "successResponse", "Lfc/w5;", "errorResponse", "<init>", "(Ljava/lang/String;Lfc/b6;Lfc/w5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lfc/b6;", "()Lfc/b6;", "Lfc/w5;", "()Lfc/w5;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dc.a$a, reason: from toString */
    public static final /* data */ class AffiliatesTravelerShopDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SuccessResponse successResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ErrorResponse errorResponse;

        public AffiliatesTravelerShopDetails(@NotNull String __typename, SuccessResponse successResponse, ErrorResponse errorResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.successResponse = successResponse;
            this.errorResponse = errorResponse;
        }

        /* renamed from: a, reason: from getter */
        public final ErrorResponse getErrorResponse() {
            return this.errorResponse;
        }

        /* renamed from: b, reason: from getter */
        public final SuccessResponse getSuccessResponse() {
            return this.successResponse;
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
            if (!(other instanceof AffiliatesTravelerShopDetails)) {
                return false;
            }
            AffiliatesTravelerShopDetails affiliatesTravelerShopDetails = (AffiliatesTravelerShopDetails) other;
            return Intrinsics.m123810e(this.__typename, affiliatesTravelerShopDetails.__typename) && Intrinsics.m123810e(this.successResponse, affiliatesTravelerShopDetails.successResponse) && Intrinsics.m123810e(this.errorResponse, affiliatesTravelerShopDetails.errorResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            SuccessResponse successResponse = this.successResponse;
            int iHashCode2 = (iHashCode + (successResponse == null ? 0 : successResponse.hashCode())) * 31;
            ErrorResponse errorResponse = this.errorResponse;
            return iHashCode2 + (errorResponse != null ? errorResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AffiliatesTravelerShopDetails(__typename=" + this.__typename + ", successResponse=" + this.successResponse + ", errorResponse=" + this.errorResponse + ")";
        }
    }

    /* compiled from: AffiliateTravelerShopQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ldc/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dc.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m63455a() {
            return "query AffiliateTravelerShop($context: ContextInput!, $clientContext: AffiliatesClientContextInput!, $request: AffiliatesTravelerShopDetailsRequestInput!) { affiliatesTravelerShopDetails(context: $context, clientContext: $clientContext, request: $request) { __typename ...successResponse ...errorResponse } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment EGDSImageCardFragment on EGDSImageCard { description id image { __typename ...image } subTitle title }  fragment affiliatesInteractionAnalyticEvent on AffiliatesInteractionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesImpressionAnalyticEvent on AffiliatesImpressionAnalyticEvent { eventName eventVersion payload }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment affiliatesViewTravelerCollectionAction on AffiliatesViewTravelerCollectionAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } unexpectedErrorMessage { __typename ...uiBanner } }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment affiliatesNavigateAction on AffiliatesNavigateAction { destination analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOutwardLinkAction on AffiliatesOutwardLinkAction { url openLinkInExternalView analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesImageCarousalItem on AffiliatesImageCarouselItem { card { __typename ...EGDSImageCardFragment } cardLinkAction { __typename ...affiliatesOutwardLinkAction } titleHeadingAccessibilityLabel }  fragment affiliatesPagingNextAction on AffiliatesPagingNextAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesPagingPrevAction on AffiliatesPagingPrevAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesPagingButton on AffiliatesPagingButton { accessibility disabled iconId iconTitle action { __typename ...affiliatesPagingNextAction ...affiliatesPagingPrevAction } }  fragment affiliatesTravelShopDestinationData on AffiliatesTravelShopDestinationData { collectionIds curatedTripIds gaiaId videoIds destinationType referenceCount }  fragment affiliatesTypeaheadSelectableOptionData on AffiliatesTypeaheadSelectableOptionData { __typename ...affiliatesTravelShopDestinationData }  fragment affiliatesTypeaheadSelectableBasicOption on AffiliatesTypeaheadSelectableBasicOption { data { __typename ...affiliatesTypeaheadSelectableOptionData } icon { __typename ...icon } matchedSearchTerm subTitle title }  fragment affiliatesTypeaheadSelectableOption on AffiliatesTypeaheadSelectableOption { __typename ...affiliatesTypeaheadSelectableBasicOption }  fragment affiliatesTypeaheadClientSideSearchableSource on AffiliatesTypeaheadClientSideSearchableSource { options { __typename ...affiliatesTypeaheadSelectableOption } }  fragment typeaheadMultiSelect on EGDSTypeaheadMultiSelect { selectedItemHeading isMultiLocation showPills clearAllText }  fragment typeaheadInfo on TypeaheadInfo { allowExactMatch client domain isDestination lineOfBusiness maxNumberOfResults packageType personalize regionType typeaheadFeatures regionId emptyResultsPlaceholder typeaheadMultiSelect { __typename ...typeaheadMultiSelect } }  fragment egdsMinLengthInputValidation on EGDSMinLengthInputValidation { minLength }  fragment egdsMaxLengthInputValidation on EGDSMaxLengthInputValidation { maxLength }  fragment egdsRegexInputValidationFragment on EGDSRegexInputValidation { pattern }  fragment egdsInputValidation on EGDSInputValidation { __typename errorMessage ...egdsMinLengthInputValidation ...egdsMaxLengthInputValidation ...egdsRegexInputValidationFragment }  fragment egdsTypeaheadInputField on EGDSTypeaheadInputField { instructions label placeholder renderType isRequired: required typeaheadInfo { __typename ...typeaheadInfo } typeaheadPlaceholder value validations { __typename ...egdsInputValidation } }  fragment affiliatesAnalyticEvent on AffiliatesAnalyticEvent { __typename eventVersion __typename eventName __typename payload }  fragment affiliatesTypeaheadClearAllSelectedItemsAction on AffiliatesTypeaheadClearAllSelectedItemsAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesTypeaheadRemoveSelectedItemAction on AffiliatesTypeaheadRemoveSelectedItemAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesTypeaheadMultiSelect on AffiliatesTypeaheadMultiSelect { clearAllSelectedItemsAction { __typename ...affiliatesTypeaheadClearAllSelectedItemsAction } clearAllText removeSelectedItemAction { __typename ...affiliatesTypeaheadRemoveSelectedItemAction } selectedItemHeading showPills }  fragment affiliatesDestinationFilterSelectionAction on AffiliatesDestinationFilterSelectionAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesLodgingSelectionForCollectionItemAction on AffiliatesLodgingSelectionForCollectionItemAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesTypeaheadInputFieldSelectionAction on AffiliatesTypeaheadInputFieldSelectionAction { __typename ...affiliatesDestinationFilterSelectionAction ...affiliatesLodgingSelectionForCollectionItemAction }  fragment affiliatesTypeaheadSuggestionOverlayFragment on AffiliatesTypeaheadSuggestionOverlay { maxCount title }  fragment affiliatesTypeaheadInputField on AffiliatesTypeaheadInputField { clientSideSearchableSource { __typename ...affiliatesTypeaheadClientSideSearchableSource } input { __typename ...egdsTypeaheadInputField } multiSelect { __typename ...affiliatesTypeaheadMultiSelect } selectionAction { __typename ...affiliatesTypeaheadInputFieldSelectionAction } suggestionOverlay { __typename ...affiliatesTypeaheadSuggestionOverlayFragment } }  fragment affiliatesTravelerShopDestinationFilter on AffiliatesTravelerShopDestinationFilter { destinationSearchField { __typename ...affiliatesTypeaheadInputField } }  fragment uITertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment eGDSOverlayButton on EGDSOverlayButton { __typename primary disabled icon { __typename ...icon } accessibility }  fragment affiliatesBackAction on AffiliatesBackAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCancelAction on AffiliatesCancelAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCloseAction on AffiliatesCloseAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsElement on EGDSElement { egdsElementId }  fragment affiliatesCloseToolbarAction on AffiliatesCloseToolbarAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } unexpectedErrorMessage { __typename ...egdsElement } }  fragment affiliatesCopyLinkAction on AffiliatesCopyLinkAction { url toast { text egdsElementId button { primary disabled egdsElementId accessibility icon { description id title token theme } analytics { __typename ...clientSideAnalytics } } } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCreateLinkAction on AffiliatesCreateLinkAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCreateTagSaveAction on AffiliatesCreateTagSaveAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesDownloadImageAction on AffiliatesDownloadImageAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesLinkAccountAction on AffiliatesLinkAccountAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenCloseToolbarDialogAction on AffiliatesOpenCloseToolbarDialogAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenPartnerDetailsAction on AffiliatesOpenPartnerDetailsAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenToolboxAction on AffiliatesOpenToolboxAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowDownloadImagesGalleryFormAction on AffiliatesShowDownloadImagesGalleryFormAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowHighlightedReviewsInfoAction on AffiliatesShowHighlightedReviewsInfoAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesSignInFirstAction on AffiliatesSignInFirstAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment affiliatesVanityLinkSaveAction on AffiliatesVanityLinkSaveAction { statusMessage { text { __typename ...egdsStylizedTextFragment } graphic { __typename ...icon ...mark } } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesViewStatsAction on AffiliatesViewStatsAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsToast on EGDSToast { text }  fragment affiliatesShareLinkAction on AffiliatesShareLinkAction { toast { __typename ...egdsToast } url analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliateSaveAction on AffiliatesSaveAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionItemDeleteAction on AffiliatesCollectionItemDeleteAction { __typename collectionId itemId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionEditAction on AffiliatesCollectionEditAction { collectionId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionItemEditAction on AffiliatesCollectionItemEditAction { analytics { __typename ...affiliatesAnalyticEvent } collectionId itemId }  fragment affiliatesShowCollectionItemFormAction on AffiliatesShowCollectionItemFormAction { __typename analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCollectionItemLodgingInfo on AffiliatesCollectionItemLodgingInfo { __typename egPropertyId }  fragment affiliatesAddOrRemoveCollectionItemAction on AffiliatesAddOrRemoveCollectionItemAction { __typename itemDescription itemName productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCreateCollectionWithItemAction on AffiliatesCreateCollectionWithItemAction { __typename productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesImpressionAnalyticEvent } itemName itemDescription }  fragment affiliatesCollectionVisibilityEditAction on AffiliatesCollectionVisibilityEditAction { __typename collectionId visibilityType analytics { __typename ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowInitiateAddOrRemoveCollectionItemAction on AffiliatesShowInitiateAddOrRemoveCollectionItemAction { productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionDeleteAction on AffiliatesCollectionDeleteAction { collectionId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowCollectionFormAction on AffiliatesShowCollectionFormAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesSaveAction on AffiliatesSaveAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesOpenMenuAction on AffiliatesOpenMenuAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesButtonAction on AffiliatesButtonAction { __typename ...affiliatesBackAction ...affiliatesCancelAction ...affiliatesCloseAction ...affiliatesCloseToolbarAction ...affiliatesCopyLinkAction ...affiliatesCreateLinkAction ...affiliatesCreateTagSaveAction ...affiliatesDownloadImageAction ...affiliatesLinkAccountAction ...affiliatesNavigateAction ...affiliatesOpenCloseToolbarDialogAction ...affiliatesOpenPartnerDetailsAction ...affiliatesOpenToolboxAction ...affiliatesShowDownloadImagesGalleryFormAction ...affiliatesShowHighlightedReviewsInfoAction ...affiliatesSignInFirstAction ...affiliatesVanityLinkSaveAction ...affiliatesViewStatsAction ...affiliatesShareLinkAction ...affiliateSaveAction ...affiliatesCollectionItemDeleteAction ...affiliatesCollectionEditAction ...affiliatesCollectionItemEditAction ...affiliatesShowCollectionItemFormAction ...affiliatesAddOrRemoveCollectionItemAction ...affiliatesCreateCollectionWithItemAction ...affiliatesCollectionVisibilityEditAction ...affiliatesShowInitiateAddOrRemoveCollectionItemAction ...affiliatesCollectionDeleteAction ...affiliatesShowCollectionFormAction ...affiliatesSaveAction ...affiliatesOpenMenuAction }  fragment affiliatesButton on AffiliatesButton { button { __typename ...uITertiaryButton ...uiSecondaryButton ...uiPrimaryButton ...eGDSOverlayButton } showActionProgress action { __typename ...affiliatesButtonAction } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment affiliatesBadgeFragment on AffiliatesBadge { badge { __typename ...egdsStandardBadge } }  fragment affiliatesExpandoTextActionFragment on AffiliatesExpandoTextAction { analytics { __typename ...affiliatesInteractionAnalyticEvent } }  fragment affiliatesText on AffiliatesText { text }  fragment affiliatesInlineLink on AffiliatesInlineLink { text disabled action { __typename ...affiliatesOutwardLinkAction ...affiliatesNavigateAction } trailingIcons { __typename ...icon } }  fragment affiliatesSpannableText on AffiliatesSpannableText { inlineContent { __typename ...affiliatesText ...affiliatesInlineLink } }  fragment egdsExpandoPeekFragment on EGDSExpandoPeek { expandedLabel collapsedLabel expanded collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } expandedAccessibilityText collapsedAccessibilityText items lines }  fragment affiliatesSpannableExpandoTextFragment on AffiliatesSpannableExpandoText { collapseAction { __typename ...affiliatesExpandoTextActionFragment } expandAction { __typename ...affiliatesExpandoTextActionFragment } expandedText { __typename ...affiliatesSpannableText } textControl { __typename ...egdsExpandoPeekFragment } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment affiliateButton on AffiliatesButton { action { __typename ...affiliatesButtonAction } button { __typename ...egdsButton } showActionProgress }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment affiliatesTravelerCommonHeaderBrand on AffiliatesTravelerCommonHeaderBrand { accessibilityLabel brand { __typename ...UIGraphicFragment } subTitle }  fragment affiliatesTravelerCommonHeader on AffiliatesTravelerCommonHeader { impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } shareButton { __typename ...affiliateButton } dismissButton { __typename ...affiliateButton } brand { __typename ...affiliatesTravelerCommonHeaderBrand } }  fragment affiliatesInwardLinkAction on AffiliatesInwardLinkAction { url analytics { __typename ...affiliatesInteractionAnalyticEvent } }  fragment AffiliatesTextFragment on AffiliatesText { __typename text }  fragment AffiliatesInteractionAnalyticEventFragment on AffiliatesInteractionAnalyticEvent { eventName eventVersion payload }  fragment AffiliatesOutwardLinkActionFragment on AffiliatesOutwardLinkAction { __typename url analytics { __typename ...AffiliatesInteractionAnalyticEventFragment } }  fragment AffiliatesInlineLinkFragment on AffiliatesInlineLink { __typename text disabled action { __typename ...AffiliatesOutwardLinkActionFragment } }  fragment AffiliatesSpannableTextFragment on AffiliatesSpannableText { __typename inlineContent { __typename text ...AffiliatesTextFragment ...AffiliatesInlineLinkFragment } }  fragment mediaItem on Media { __typename ...image }  fragment affiliatesIconText on AffiliatesIconText { graphic { __typename ...icon ...mark } text { __typename ...egdsStylizedTextFragment } }  fragment AffiliateCreatorFragment on AffiliatesCreator { creatorImage { __typename ...image } partnerEngagementText { __typename ...affiliatesSpannableText } }  fragment AffiliateCreatorShopFragment on AffiliatesCreatorShop { creator { __typename ...AffiliateCreatorFragment } shopName shopLinkAction { __typename ...affiliatesNavigateAction } }  fragment AffiliatesCuratedTripCollectionItemFragment on AffiliatesCuratedTripCollectionItem { cardLinkAction { __typename ...affiliatesInwardLinkAction } curatedTripId description { __typename ...AffiliatesSpannableTextFragment } heading { __typename ...AffiliatesSpannableTextFragment } hero { __typename ...mediaItem } location { __typename ...affiliatesIconText } shopDetails { __typename ...AffiliateCreatorShopFragment } tags { __typename ...affiliatesBadgeFragment } }  fragment AffiliateCarouselFragment on AffiliatesCarousel { nextButton { __typename ...affiliatesPagingButton } previousButton { __typename ...affiliatesPagingButton } items { __typename ...AffiliatesCuratedTripCollectionItemFragment } impressionAnalytics { eventVersion __typename eventName __typename payload } title }  fragment successResponse on AffiliatesTravelerShopDetailsSuccessResponse { collectionsSection { titleHeadingAccessibilityLabel collections { accessibilityLabel card { __typename ...EGDSImageCardFragment } cardLinkAction { __typename ...affiliatesViewTravelerCollectionAction } collectionHandle collectionId itemCount { graphic { __typename ...icon } text { accessibility decorative size text theme weight } } } title } seeMoreTravelShopsCard { card { __typename ...egdsStandardMessagingCard } action { __typename ...affiliatesNavigateAction } } currentPicks { items { __typename ...affiliatesImageCarousalItem } nextButton { __typename ...affiliatesPagingButton } previousButton { __typename ...affiliatesPagingButton } title titleHeadingAccessibilityLabel } destinationFilter { __typename ...affiliatesTravelerShopDestinationFilter } dismissButton { __typename ...affiliatesButton } impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } shareButton { __typename ...affiliatesButton } shopDetails { creator { creatorBio { inlineContent { text } } creatorBioBadges { __typename ...affiliatesBadgeFragment } creatorHandle creatorImage { __typename ...image } creatorName socialPlatformLinks { action { __typename ...affiliatesOutwardLinkAction } mark { __typename ...mark } accessibilityLabel } expandableCreatorBio { __typename ...affiliatesSpannableExpandoTextFragment } partnerEngagementText { inlineContent { text } } } shopImage { __typename ...image } shopName } visuallyHiddenSummaryHeadingAccessibilityLabel shopHeader { __typename ...affiliatesTravelerCommonHeader } curatedTrips { __typename ...AffiliateCarouselFragment } }  fragment affiliatesStandardLink on AffiliatesStandardLink { text subtext disabled icon { __typename ...icon } iconPosition action { __typename ...affiliatesOutwardLinkAction ...affiliatesViewStatsAction ...affiliatesCreateLinkAction ...affiliatesNavigateAction } }  fragment affiliatesTravelerErrorViewFragment on AffiliatesErrorView { heading icon { __typename ...icon } link { __typename ...affiliatesStandardLink } message { __typename ...affiliatesSpannableText } }  fragment errorResponse on AffiliatesTravelerShopDetailsFailureResponse { banner { __typename ...uiBanner } errorView { __typename ...affiliatesTravelerErrorViewFragment } impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AffiliateTravelerShopQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ldc/a$c;", "Lma/y0$a;", "Ldc/a$a;", "affiliatesTravelerShopDetails", "<init>", "(Ldc/a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ldc/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ldc/a$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dc.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesTravelerShopDetails affiliatesTravelerShopDetails;

        public Data(@NotNull AffiliatesTravelerShopDetails affiliatesTravelerShopDetails) {
            Intrinsics.checkNotNullParameter(affiliatesTravelerShopDetails, "affiliatesTravelerShopDetails");
            this.affiliatesTravelerShopDetails = affiliatesTravelerShopDetails;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesTravelerShopDetails getAffiliatesTravelerShopDetails() {
            return this.affiliatesTravelerShopDetails;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.affiliatesTravelerShopDetails, ((Data) other).affiliatesTravelerShopDetails);
        }

        public int hashCode() {
            return this.affiliatesTravelerShopDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(affiliatesTravelerShopDetails=" + this.affiliatesTravelerShopDetails + ")";
        }
    }

    public AffiliateTravelerShopQuery(@NotNull ContextInput context, @NotNull AffiliatesClientContextInput clientContext, @NotNull AffiliatesTravelerShopDetailsRequestInput request) {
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
        return C46463b.m146340d(C24471b.f87137a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AffiliatesTravelerShopDetailsRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m63455a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliateTravelerShopQuery)) {
            return false;
        }
        AffiliateTravelerShopQuery affiliateTravelerShopQuery = (AffiliateTravelerShopQuery) other;
        return Intrinsics.m123810e(this.context, affiliateTravelerShopQuery.context) && Intrinsics.m123810e(this.clientContext, affiliateTravelerShopQuery.clientContext) && Intrinsics.m123810e(this.request, affiliateTravelerShopQuery.request);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.clientContext.hashCode()) * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "3f1ada34a62f318772c1a952c1fd89cc8532f88a09ba6890b5b45143db0f3902";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "AffiliateTravelerShop";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C31815a.f119566a.m94427a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C24472c.f87140a.m72293a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AffiliateTravelerShopQuery(context=" + this.context + ", clientContext=" + this.clientContext + ", request=" + this.request + ")";
    }
}
