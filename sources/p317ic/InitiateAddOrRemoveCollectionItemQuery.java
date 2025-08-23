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
import mc.C46616t;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesInitiateAddOrRemoveCollectionItemRequestInput;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p345jc.C36409j1;
import p345jc.C36415l1;
import p378kc.AffiliatesInitiateAddItemToNewCollectionResponse;
import p378kc.AffiliatesInitiateAddOrRemoveCollectionItemFailureResponse;
import p378kc.AffiliatesInitiateAddOrRemoveItemByCollectionsResponse;
import qa.InterfaceC62145g;

/* compiled from: InitiateAddOrRemoveCollectionItemQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,'0*B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b*\u0010/¨\u00061"}, m122960d2 = {"Lic/t;", "Lma/y0;", "Lic/t$c;", "Lmd0/s7;", "clientContext", "Lmd0/dd;", ReqResponseLog.KEY_REQUEST, "Lmd0/u40;", "context", "<init>", "(Lmd0/s7;Lmd0/dd;Lmd0/u40;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/s7;", "()Lmd0/s7;", "b", "Lmd0/dd;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/dd;", "Lmd0/u40;", "()Lmd0/u40;", "d", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ic.t, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class InitiateAddOrRemoveCollectionItemQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f129197e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesClientContextInput clientContext;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesInitiateAddOrRemoveCollectionItemRequestInput request;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: InitiateAddOrRemoveCollectionItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lic/t$a;", "", "Lic/t$d;", "initiateAddOrRemoveCollectionItem", "<init>", "(Lic/t$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lic/t$d;", "()Lic/t$d;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.t$a, reason: from toString */
    public static final /* data */ class AffiliatesCreatorTooling {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InitiateAddOrRemoveCollectionItem initiateAddOrRemoveCollectionItem;

        public AffiliatesCreatorTooling(@NotNull InitiateAddOrRemoveCollectionItem initiateAddOrRemoveCollectionItem) {
            Intrinsics.checkNotNullParameter(initiateAddOrRemoveCollectionItem, "initiateAddOrRemoveCollectionItem");
            this.initiateAddOrRemoveCollectionItem = initiateAddOrRemoveCollectionItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InitiateAddOrRemoveCollectionItem getInitiateAddOrRemoveCollectionItem() {
            return this.initiateAddOrRemoveCollectionItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AffiliatesCreatorTooling) && Intrinsics.m123810e(this.initiateAddOrRemoveCollectionItem, ((AffiliatesCreatorTooling) other).initiateAddOrRemoveCollectionItem);
        }

        public int hashCode() {
            return this.initiateAddOrRemoveCollectionItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "AffiliatesCreatorTooling(initiateAddOrRemoveCollectionItem=" + this.initiateAddOrRemoveCollectionItem + ")";
        }
    }

    /* compiled from: InitiateAddOrRemoveCollectionItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lic/t$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.t$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m101326a() {
            return "query InitiateAddOrRemoveCollectionItem($clientContext: AffiliatesClientContextInput!, $request: AffiliatesInitiateAddOrRemoveCollectionItemRequestInput!, $context: ContextInput!) { affiliatesCreatorTooling(context: $context) { initiateAddOrRemoveCollectionItem(clientContext: $clientContext, request: $request) { __typename ...affiliatesInitiateAddItemToNewCollectionResponse ...affiliatesInitiateAddOrRemoveCollectionItemFailureResponse ...affiliatesInitiateAddOrRemoveItemByCollectionsResponse } } }  fragment egdsAffiliateMaxLengthInputValidation on EGDSMaxLengthInputValidation { errorMessage maxLength }  fragment egdsAffiliateMinLengthInputValidation on EGDSMinLengthInputValidation { errorMessage minLength }  fragment egdsAffiliateRequiredInputValidation on EGDSRequiredInputValidation { errorMessage }  fragment egdsAffiliatesRegexInputValidation on EGDSInputValidation { __typename ...egdsAffiliateMaxLengthInputValidation ...egdsAffiliateMinLengthInputValidation ...egdsAffiliateRequiredInputValidation }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsAffiliateTextInputFieldCollection on EGDSTextInputField { autofill egdsElementId errorMessage instructions label validations { __typename ...egdsAffiliatesRegexInputValidation } leftIcon { __typename ...iconFragment } placeholder readOnly required rightIcon { __typename ...iconFragment } value }  fragment affiliatesInteractionAnalyticEvent on AffiliatesInteractionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesImpressionAnalyticEvent on AffiliatesImpressionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesTextFieldSelectionAction on AffiliatesTextFieldSelectionAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCollectionTextInputField on AffiliatesTextInputField { handle { __typename ...egdsAffiliateTextInputFieldCollection } selectionAction { __typename ...affiliatesTextFieldSelectionAction } }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsAffiliatesTextAreaInputField on EGDSTextAreaInputField { egdsElementId errorMessage instructions label leftIcon { __typename ...icon } minRows maxRows placeholder readOnly required rightIcon { __typename ...icon } value validations { __typename ...egdsAffiliatesRegexInputValidation } }  fragment affiliatesAnalyticEvent on AffiliatesAnalyticEvent { __typename eventVersion __typename eventName __typename payload }  fragment affiliateTexAreaField on AffiliatesTextAreaField { input { __typename ...egdsAffiliatesTextAreaInputField } selectionAction { analytics { __typename ...affiliatesAnalyticEvent } } }  fragment affiliatesBackAction on AffiliatesBackAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCancelAction on AffiliatesCancelAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCloseAction on AffiliatesCloseAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsElement on EGDSElement { egdsElementId }  fragment affiliatesCloseToolbarAction on AffiliatesCloseToolbarAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } unexpectedErrorMessage { __typename ...egdsElement } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment affiliatesCopyLinkAction on AffiliatesCopyLinkAction { url toast { text egdsElementId button { primary disabled egdsElementId accessibility icon { description id title token theme } analytics { __typename ...clientSideAnalytics } } } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCreateLinkAction on AffiliatesCreateLinkAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCreateTagSaveAction on AffiliatesCreateTagSaveAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesDownloadImageAction on AffiliatesDownloadImageAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesLinkAccountAction on AffiliatesLinkAccountAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesNavigateAction on AffiliatesNavigateAction { destination analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenCloseToolbarDialogAction on AffiliatesOpenCloseToolbarDialogAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenPartnerDetailsAction on AffiliatesOpenPartnerDetailsAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenToolboxAction on AffiliatesOpenToolboxAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowDownloadImagesGalleryFormAction on AffiliatesShowDownloadImagesGalleryFormAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowHighlightedReviewsInfoAction on AffiliatesShowHighlightedReviewsInfoAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesSignInFirstAction on AffiliatesSignInFirstAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment affiliatesVanityLinkSaveAction on AffiliatesVanityLinkSaveAction { statusMessage { text { __typename ...egdsStylizedTextFragment } graphic { __typename ...icon ...mark } } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesViewStatsAction on AffiliatesViewStatsAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsToast on EGDSToast { text }  fragment affiliatesShareLinkAction on AffiliatesShareLinkAction { toast { __typename ...egdsToast } url analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliateSaveAction on AffiliatesSaveAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionItemDeleteAction on AffiliatesCollectionItemDeleteAction { __typename collectionId itemId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionEditAction on AffiliatesCollectionEditAction { collectionId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionItemEditAction on AffiliatesCollectionItemEditAction { analytics { __typename ...affiliatesAnalyticEvent } collectionId itemId }  fragment affiliatesShowCollectionItemFormAction on AffiliatesShowCollectionItemFormAction { __typename analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCollectionItemLodgingInfo on AffiliatesCollectionItemLodgingInfo { __typename egPropertyId }  fragment affiliatesAddOrRemoveCollectionItemAction on AffiliatesAddOrRemoveCollectionItemAction { __typename itemDescription itemName productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCreateCollectionWithItemAction on AffiliatesCreateCollectionWithItemAction { __typename productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesImpressionAnalyticEvent } itemName itemDescription }  fragment affiliatesCollectionVisibilityEditAction on AffiliatesCollectionVisibilityEditAction { __typename collectionId visibilityType analytics { __typename ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowInitiateAddOrRemoveCollectionItemAction on AffiliatesShowInitiateAddOrRemoveCollectionItemAction { productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionDeleteAction on AffiliatesCollectionDeleteAction { collectionId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowCollectionFormAction on AffiliatesShowCollectionFormAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesSaveAction on AffiliatesSaveAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesOpenMenuAction on AffiliatesOpenMenuAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesButtonAction on AffiliatesButtonAction { __typename ...affiliatesBackAction ...affiliatesCancelAction ...affiliatesCloseAction ...affiliatesCloseToolbarAction ...affiliatesCopyLinkAction ...affiliatesCreateLinkAction ...affiliatesCreateTagSaveAction ...affiliatesDownloadImageAction ...affiliatesLinkAccountAction ...affiliatesNavigateAction ...affiliatesOpenCloseToolbarDialogAction ...affiliatesOpenPartnerDetailsAction ...affiliatesOpenToolboxAction ...affiliatesShowDownloadImagesGalleryFormAction ...affiliatesShowHighlightedReviewsInfoAction ...affiliatesSignInFirstAction ...affiliatesVanityLinkSaveAction ...affiliatesViewStatsAction ...affiliatesShareLinkAction ...affiliateSaveAction ...affiliatesCollectionItemDeleteAction ...affiliatesCollectionEditAction ...affiliatesCollectionItemEditAction ...affiliatesShowCollectionItemFormAction ...affiliatesAddOrRemoveCollectionItemAction ...affiliatesCreateCollectionWithItemAction ...affiliatesCollectionVisibilityEditAction ...affiliatesShowInitiateAddOrRemoveCollectionItemAction ...affiliatesCollectionDeleteAction ...affiliatesShowCollectionFormAction ...affiliatesSaveAction ...affiliatesOpenMenuAction }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment affiliateButton on AffiliatesButton { action { __typename ...affiliatesButtonAction } button { __typename ...egdsButton } showActionProgress }  fragment egdsBasicOption on EGDSBasicOption { label selected value changeAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicSelect on EGDSBasicSelect { egdsElementId disabled errorMessage icon { __typename ...iconFragment } label options { __typename ...egdsBasicOption } readOnly clickAnalytics { __typename ...clientSideAnalytics } }  fragment createCollectionForm on AffiliatesCollectionForm { formTitle nameField { __typename ...affiliatesCollectionTextInputField } descriptionField { __typename ...affiliateTexAreaField } dismissButton { __typename ...affiliateButton } formDescription { inlineContent { text } } saveButton { __typename ...affiliateButton } visibilityField { inputOptions { content { __typename ...egdsBasicOption } icon { __typename ...icon } selectionAction { analytics { __typename ...affiliatesAnalyticEvent } } } input { __typename ...egdsBasicSelect } selectionAction { analytics { __typename ...affiliatesAnalyticEvent } } } }  fragment affiliatesInitiateAddItemToNewCollectionResponse on AffiliatesInitiateAddItemToNewCollectionResponse { createCollectionForm { __typename ...createCollectionForm } impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesText on AffiliatesText { text }  fragment affiliatesOutwardLinkAction on AffiliatesOutwardLinkAction { url openLinkInExternalView analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesInlineLink on AffiliatesInlineLink { text disabled action { __typename ...affiliatesOutwardLinkAction ...affiliatesNavigateAction } trailingIcons { __typename ...icon } }  fragment affiliatesSpannableText on AffiliatesSpannableText { inlineContent { __typename ...affiliatesText ...affiliatesInlineLink } }  fragment affiliatesFieldError on AffiliatesFieldError { identifier errorMessage { __typename ...affiliatesSpannableText } }  fragment affiliatesFormError on AffiliatesFormError { errorMessage { __typename ...affiliatesSpannableText } fieldErrors { __typename ...affiliatesFieldError } }  fragment affiliatesInitiateAddOrRemoveCollectionItemFailureResponse on AffiliatesInitiateAddOrRemoveCollectionItemFailureResponse { formError { __typename ...affiliatesFormError } impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenCreatorCollectionsAction on AffiliatesOpenCreatorCollectionsAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesOpenCreatorShopAction on AffiliatesOpenCreatorShopAction { creatorHandle analytics { __typename ...affiliatesAnalyticEvent } }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment affiliatesMessagingCard on AffiliatesMessagingCard { action { __typename ...affiliatesNavigateAction ...affiliatesOpenCreatorCollectionsAction ...affiliatesOpenCreatorShopAction ...affiliatesOutwardLinkAction } card { __typename ...egdsStandardMessagingCard } }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment egdsImageCard on EGDSImageCard { description id image { __typename ...image } subTitle title }  fragment affiliatesSwitchAction on AffiliatesSwitchAction { __typename ... on AffiliatesAddCollectionToListAction { analytics { __typename ...affiliatesAnalyticEvent } collectionId } ... on AffiliatesRemoveCollectionFromListAction { analytics { __typename ...affiliatesAnalyticEvent } collectionId } ... on AffiliatesShowCreateTagFormAction { analytics { __typename ...affiliatesAnalyticEvent } } ... on AffiliatesShowDescriptiveLinkFormAction { analytics { __typename ...affiliatesAnalyticEvent } toast { __typename ...egdsToast } } ... on AffiliatesShowVanityLinkFormAction { analytics { __typename ...affiliatesAnalyticEvent } } ... on AffiliatesAddCollectionItemToRemovalListAction { analytics { __typename ...affiliatesAnalyticEvent } collectionId itemId } }  fragment uiGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...iconFragment } }  fragment affiliatesIconSwitch on AffiliatesIconSwitch { checked checkedAccessibilityLabel offAction { __typename ...affiliatesSwitchAction } offIcon { __typename ...uiGraphicFragment } onAction { __typename ...affiliatesSwitchAction } onIcon { __typename ...uiGraphicFragment } uncheckedAccessibilityLabel }  fragment affiliatesToggleCard on AffiliatesToggleCard { card { __typename ...egdsImageCard } switch { __typename ...affiliatesIconSwitch } }  fragment affiliatesInitiateAddOrRemoveItemByCollectionsResponse on AffiliatesInitiateAddOrRemoveItemByCollectionsResponse { additionalOptions { __typename ...affiliatesMessagingCard } collectionCards { __typename ...affiliatesToggleCard } createCollectionButton { __typename ...affiliateButton } createCollectionForm { __typename ...createCollectionForm } currentPicksCard { __typename ...affiliatesToggleCard } dismissButton { __typename ...affiliateButton } impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } saveButton { __typename ...affiliateButton } title }";
        }

        public Companion() {
        }
    }

    /* compiled from: InitiateAddOrRemoveCollectionItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lic/t$c;", "Lma/y0$a;", "Lic/t$a;", "affiliatesCreatorTooling", "<init>", "(Lic/t$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lic/t$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lic/t$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.t$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesCreatorTooling affiliatesCreatorTooling;

        public Data(@NotNull AffiliatesCreatorTooling affiliatesCreatorTooling) {
            Intrinsics.checkNotNullParameter(affiliatesCreatorTooling, "affiliatesCreatorTooling");
            this.affiliatesCreatorTooling = affiliatesCreatorTooling;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesCreatorTooling getAffiliatesCreatorTooling() {
            return this.affiliatesCreatorTooling;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.affiliatesCreatorTooling, ((Data) other).affiliatesCreatorTooling);
        }

        public int hashCode() {
            return this.affiliatesCreatorTooling.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(affiliatesCreatorTooling=" + this.affiliatesCreatorTooling + ")";
        }
    }

    /* compiled from: InitiateAddOrRemoveCollectionItemQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u001b\u0010\u001f¨\u0006 "}, m122960d2 = {"Lic/t$d;", "", "", "__typename", "Lkc/ng;", "affiliatesInitiateAddItemToNewCollectionResponse", "Lkc/rg;", "affiliatesInitiateAddOrRemoveCollectionItemFailureResponse", "Lkc/vg;", "affiliatesInitiateAddOrRemoveItemByCollectionsResponse", "<init>", "(Ljava/lang/String;Lkc/ng;Lkc/rg;Lkc/vg;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lkc/ng;", "()Lkc/ng;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkc/rg;", "()Lkc/rg;", "Lkc/vg;", "()Lkc/vg;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.t$d, reason: from toString */
    public static final /* data */ class InitiateAddOrRemoveCollectionItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesInitiateAddItemToNewCollectionResponse affiliatesInitiateAddItemToNewCollectionResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final AffiliatesInitiateAddOrRemoveCollectionItemFailureResponse affiliatesInitiateAddOrRemoveCollectionItemFailureResponse;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final AffiliatesInitiateAddOrRemoveItemByCollectionsResponse affiliatesInitiateAddOrRemoveItemByCollectionsResponse;

        public InitiateAddOrRemoveCollectionItem(@NotNull String __typename, AffiliatesInitiateAddItemToNewCollectionResponse affiliatesInitiateAddItemToNewCollectionResponse, AffiliatesInitiateAddOrRemoveCollectionItemFailureResponse affiliatesInitiateAddOrRemoveCollectionItemFailureResponse, AffiliatesInitiateAddOrRemoveItemByCollectionsResponse affiliatesInitiateAddOrRemoveItemByCollectionsResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesInitiateAddItemToNewCollectionResponse = affiliatesInitiateAddItemToNewCollectionResponse;
            this.affiliatesInitiateAddOrRemoveCollectionItemFailureResponse = affiliatesInitiateAddOrRemoveCollectionItemFailureResponse;
            this.affiliatesInitiateAddOrRemoveItemByCollectionsResponse = affiliatesInitiateAddOrRemoveItemByCollectionsResponse;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesInitiateAddItemToNewCollectionResponse getAffiliatesInitiateAddItemToNewCollectionResponse() {
            return this.affiliatesInitiateAddItemToNewCollectionResponse;
        }

        /* renamed from: b, reason: from getter */
        public final AffiliatesInitiateAddOrRemoveCollectionItemFailureResponse getAffiliatesInitiateAddOrRemoveCollectionItemFailureResponse() {
            return this.affiliatesInitiateAddOrRemoveCollectionItemFailureResponse;
        }

        /* renamed from: c, reason: from getter */
        public final AffiliatesInitiateAddOrRemoveItemByCollectionsResponse getAffiliatesInitiateAddOrRemoveItemByCollectionsResponse() {
            return this.affiliatesInitiateAddOrRemoveItemByCollectionsResponse;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InitiateAddOrRemoveCollectionItem)) {
                return false;
            }
            InitiateAddOrRemoveCollectionItem initiateAddOrRemoveCollectionItem = (InitiateAddOrRemoveCollectionItem) other;
            return Intrinsics.m123810e(this.__typename, initiateAddOrRemoveCollectionItem.__typename) && Intrinsics.m123810e(this.affiliatesInitiateAddItemToNewCollectionResponse, initiateAddOrRemoveCollectionItem.affiliatesInitiateAddItemToNewCollectionResponse) && Intrinsics.m123810e(this.affiliatesInitiateAddOrRemoveCollectionItemFailureResponse, initiateAddOrRemoveCollectionItem.affiliatesInitiateAddOrRemoveCollectionItemFailureResponse) && Intrinsics.m123810e(this.affiliatesInitiateAddOrRemoveItemByCollectionsResponse, initiateAddOrRemoveCollectionItem.affiliatesInitiateAddOrRemoveItemByCollectionsResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesInitiateAddItemToNewCollectionResponse affiliatesInitiateAddItemToNewCollectionResponse = this.affiliatesInitiateAddItemToNewCollectionResponse;
            int iHashCode2 = (iHashCode + (affiliatesInitiateAddItemToNewCollectionResponse == null ? 0 : affiliatesInitiateAddItemToNewCollectionResponse.hashCode())) * 31;
            AffiliatesInitiateAddOrRemoveCollectionItemFailureResponse affiliatesInitiateAddOrRemoveCollectionItemFailureResponse = this.affiliatesInitiateAddOrRemoveCollectionItemFailureResponse;
            int iHashCode3 = (iHashCode2 + (affiliatesInitiateAddOrRemoveCollectionItemFailureResponse == null ? 0 : affiliatesInitiateAddOrRemoveCollectionItemFailureResponse.hashCode())) * 31;
            AffiliatesInitiateAddOrRemoveItemByCollectionsResponse affiliatesInitiateAddOrRemoveItemByCollectionsResponse = this.affiliatesInitiateAddOrRemoveItemByCollectionsResponse;
            return iHashCode3 + (affiliatesInitiateAddOrRemoveItemByCollectionsResponse != null ? affiliatesInitiateAddOrRemoveItemByCollectionsResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "InitiateAddOrRemoveCollectionItem(__typename=" + this.__typename + ", affiliatesInitiateAddItemToNewCollectionResponse=" + this.affiliatesInitiateAddItemToNewCollectionResponse + ", affiliatesInitiateAddOrRemoveCollectionItemFailureResponse=" + this.affiliatesInitiateAddOrRemoveCollectionItemFailureResponse + ", affiliatesInitiateAddOrRemoveItemByCollectionsResponse=" + this.affiliatesInitiateAddOrRemoveItemByCollectionsResponse + ")";
        }
    }

    public InitiateAddOrRemoveCollectionItemQuery(@NotNull AffiliatesClientContextInput clientContext, @NotNull AffiliatesInitiateAddOrRemoveCollectionItemRequestInput request, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(context, "context");
        this.clientContext = clientContext;
        this.request = request;
        this.context = context;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AffiliatesClientContextInput getClientContext() {
        return this.clientContext;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C36409j1.f139737a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AffiliatesInitiateAddOrRemoveCollectionItemRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m101326a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitiateAddOrRemoveCollectionItemQuery)) {
            return false;
        }
        InitiateAddOrRemoveCollectionItemQuery initiateAddOrRemoveCollectionItemQuery = (InitiateAddOrRemoveCollectionItemQuery) other;
        return Intrinsics.m123810e(this.clientContext, initiateAddOrRemoveCollectionItemQuery.clientContext) && Intrinsics.m123810e(this.request, initiateAddOrRemoveCollectionItemQuery.request) && Intrinsics.m123810e(this.context, initiateAddOrRemoveCollectionItemQuery.context);
    }

    public int hashCode() {
        return (((this.clientContext.hashCode() * 31) + this.request.hashCode()) * 31) + this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "68ea27a2b2b24e58abef8d15ef37522d487a2428d52e807a7fca06358295c5bd";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "InitiateAddOrRemoveCollectionItem";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C46616t.f187347a.m146851a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C36415l1.f139753a.m108841a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "InitiateAddOrRemoveCollectionItemQuery(clientContext=" + this.clientContext + ", request=" + this.request + ", context=" + this.context + ")";
    }
}
