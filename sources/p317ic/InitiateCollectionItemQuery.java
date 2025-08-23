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
import mc.C46618v;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesInitiateCollectionItemRequestInput;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p345jc.C36430q1;
import p345jc.C36436s1;
import p378kc.AffiliatesInitiateCollectionItemFailureResponse;
import p378kc.AffiliatesInitiateCollectionItemSuccessResponse;
import qa.InterfaceC62145g;

/* compiled from: InitiateCollectionItemQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004-'0)B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b'\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00061"}, m122960d2 = {"Lic/v;", "Lma/y0;", "Lic/v$c;", "Lmd0/u40;", "context", "Lmd0/s7;", "clientContext", "Lmd0/hd;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lmd0/s7;Lmd0/hd;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/s7;", "()Lmd0/s7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/hd;", "()Lmd0/hd;", "d", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ic.v, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class InitiateCollectionItemQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f129217e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesClientContextInput clientContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesInitiateCollectionItemRequestInput request;

    /* compiled from: InitiateCollectionItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lic/v$a;", "", "Lic/v$d;", "initiateCollectionItem", "<init>", "(Lic/v$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lic/v$d;", "()Lic/v$d;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.v$a, reason: from toString */
    public static final /* data */ class AffiliatesCreatorTooling {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final InitiateCollectionItem initiateCollectionItem;

        public AffiliatesCreatorTooling(@NotNull InitiateCollectionItem initiateCollectionItem) {
            Intrinsics.checkNotNullParameter(initiateCollectionItem, "initiateCollectionItem");
            this.initiateCollectionItem = initiateCollectionItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InitiateCollectionItem getInitiateCollectionItem() {
            return this.initiateCollectionItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AffiliatesCreatorTooling) && Intrinsics.m123810e(this.initiateCollectionItem, ((AffiliatesCreatorTooling) other).initiateCollectionItem);
        }

        public int hashCode() {
            return this.initiateCollectionItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "AffiliatesCreatorTooling(initiateCollectionItem=" + this.initiateCollectionItem + ")";
        }
    }

    /* compiled from: InitiateCollectionItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lic/v$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.v$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m101344a() {
            return "query InitiateCollectionItem($context: ContextInput!, $clientContext: AffiliatesClientContextInput!, $request: AffiliatesInitiateCollectionItemRequestInput!) { affiliatesCreatorTooling(context: $context) { initiateCollectionItem(clientContext: $clientContext, request: $request) { __typename ...AffiliatesInitiateCollectionItemSuccessResponse ...AffiliatesInitiateCollectionItemFailureResponse } } }  fragment affiliatesInteractionAnalyticEvent on AffiliatesInteractionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesImpressionAnalyticEvent on AffiliatesImpressionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesBackAction on AffiliatesBackAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCancelAction on AffiliatesCancelAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCloseAction on AffiliatesCloseAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsElement on EGDSElement { egdsElementId }  fragment affiliatesCloseToolbarAction on AffiliatesCloseToolbarAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } unexpectedErrorMessage { __typename ...egdsElement } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment affiliatesCopyLinkAction on AffiliatesCopyLinkAction { url toast { text egdsElementId button { primary disabled egdsElementId accessibility icon { description id title token theme } analytics { __typename ...clientSideAnalytics } } } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCreateLinkAction on AffiliatesCreateLinkAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCreateTagSaveAction on AffiliatesCreateTagSaveAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesDownloadImageAction on AffiliatesDownloadImageAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesLinkAccountAction on AffiliatesLinkAccountAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesNavigateAction on AffiliatesNavigateAction { destination analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenCloseToolbarDialogAction on AffiliatesOpenCloseToolbarDialogAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenPartnerDetailsAction on AffiliatesOpenPartnerDetailsAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesAnalyticEvent on AffiliatesAnalyticEvent { __typename eventVersion __typename eventName __typename payload }  fragment affiliatesOpenToolboxAction on AffiliatesOpenToolboxAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowDownloadImagesGalleryFormAction on AffiliatesShowDownloadImagesGalleryFormAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowHighlightedReviewsInfoAction on AffiliatesShowHighlightedReviewsInfoAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesSignInFirstAction on AffiliatesSignInFirstAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment affiliatesVanityLinkSaveAction on AffiliatesVanityLinkSaveAction { statusMessage { text { __typename ...egdsStylizedTextFragment } graphic { __typename ...icon ...mark } } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesViewStatsAction on AffiliatesViewStatsAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsToast on EGDSToast { text }  fragment affiliatesShareLinkAction on AffiliatesShareLinkAction { toast { __typename ...egdsToast } url analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliateSaveAction on AffiliatesSaveAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionItemDeleteAction on AffiliatesCollectionItemDeleteAction { __typename collectionId itemId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionEditAction on AffiliatesCollectionEditAction { collectionId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionItemEditAction on AffiliatesCollectionItemEditAction { analytics { __typename ...affiliatesAnalyticEvent } collectionId itemId }  fragment affiliatesShowCollectionItemFormAction on AffiliatesShowCollectionItemFormAction { __typename analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCollectionItemLodgingInfo on AffiliatesCollectionItemLodgingInfo { __typename egPropertyId }  fragment affiliatesAddOrRemoveCollectionItemAction on AffiliatesAddOrRemoveCollectionItemAction { __typename itemDescription itemName productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCreateCollectionWithItemAction on AffiliatesCreateCollectionWithItemAction { __typename productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesImpressionAnalyticEvent } itemName itemDescription }  fragment affiliatesCollectionVisibilityEditAction on AffiliatesCollectionVisibilityEditAction { __typename collectionId visibilityType analytics { __typename ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowInitiateAddOrRemoveCollectionItemAction on AffiliatesShowInitiateAddOrRemoveCollectionItemAction { productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionDeleteAction on AffiliatesCollectionDeleteAction { collectionId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowCollectionFormAction on AffiliatesShowCollectionFormAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesSaveAction on AffiliatesSaveAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesOpenMenuAction on AffiliatesOpenMenuAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesButtonAction on AffiliatesButtonAction { __typename ...affiliatesBackAction ...affiliatesCancelAction ...affiliatesCloseAction ...affiliatesCloseToolbarAction ...affiliatesCopyLinkAction ...affiliatesCreateLinkAction ...affiliatesCreateTagSaveAction ...affiliatesDownloadImageAction ...affiliatesLinkAccountAction ...affiliatesNavigateAction ...affiliatesOpenCloseToolbarDialogAction ...affiliatesOpenPartnerDetailsAction ...affiliatesOpenToolboxAction ...affiliatesShowDownloadImagesGalleryFormAction ...affiliatesShowHighlightedReviewsInfoAction ...affiliatesSignInFirstAction ...affiliatesVanityLinkSaveAction ...affiliatesViewStatsAction ...affiliatesShareLinkAction ...affiliateSaveAction ...affiliatesCollectionItemDeleteAction ...affiliatesCollectionEditAction ...affiliatesCollectionItemEditAction ...affiliatesShowCollectionItemFormAction ...affiliatesAddOrRemoveCollectionItemAction ...affiliatesCreateCollectionWithItemAction ...affiliatesCollectionVisibilityEditAction ...affiliatesShowInitiateAddOrRemoveCollectionItemAction ...affiliatesCollectionDeleteAction ...affiliatesShowCollectionFormAction ...affiliatesSaveAction ...affiliatesOpenMenuAction }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment affiliateButton on AffiliatesButton { action { __typename ...affiliatesButtonAction } button { __typename ...egdsButton } showActionProgress }  fragment egdsAffiliateMaxLengthInputValidation on EGDSMaxLengthInputValidation { errorMessage maxLength }  fragment egdsAffiliateMinLengthInputValidation on EGDSMinLengthInputValidation { errorMessage minLength }  fragment egdsAffiliateRequiredInputValidation on EGDSRequiredInputValidation { errorMessage }  fragment egdsAffiliatesRegexInputValidation on EGDSInputValidation { __typename ...egdsAffiliateMaxLengthInputValidation ...egdsAffiliateMinLengthInputValidation ...egdsAffiliateRequiredInputValidation }  fragment egdsAffiliatesTextAreaInputField on EGDSTextAreaInputField { egdsElementId errorMessage instructions label leftIcon { __typename ...icon } minRows maxRows placeholder readOnly required rightIcon { __typename ...icon } value validations { __typename ...egdsAffiliatesRegexInputValidation } }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment affiliatesCollectionItemForm on AffiliatesCollectionItemForm { dismissButton { __typename ...affiliateButton } saveButton { __typename ...affiliateButton } formTitle name descriptionField { input { __typename ...egdsAffiliatesTextAreaInputField } } image { __typename ...image } }  fragment AffiliatesInitiateCollectionItemSuccessResponse on AffiliatesInitiateCollectionItemSuccessResponse { createCollectionItemForm { __typename ...affiliatesCollectionItemForm } impressionAnalytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesText on AffiliatesText { text }  fragment affiliatesOutwardLinkAction on AffiliatesOutwardLinkAction { url openLinkInExternalView analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesInlineLink on AffiliatesInlineLink { text disabled action { __typename ...affiliatesOutwardLinkAction ...affiliatesNavigateAction } trailingIcons { __typename ...icon } }  fragment affiliatesSpannableText on AffiliatesSpannableText { inlineContent { __typename ...affiliatesText ...affiliatesInlineLink } }  fragment affiliatesErrorView on AffiliatesErrorView { heading icon { __typename ...icon } message { __typename ...affiliatesSpannableText } }  fragment AffiliatesInitiateCollectionItemFailureResponse on AffiliatesInitiateCollectionItemFailureResponse { errorView { __typename ...affiliatesErrorView } }";
        }

        public Companion() {
        }
    }

    /* compiled from: InitiateCollectionItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lic/v$c;", "Lma/y0$a;", "Lic/v$a;", "affiliatesCreatorTooling", "<init>", "(Lic/v$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lic/v$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lic/v$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.v$c, reason: from toString */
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

    /* compiled from: InitiateCollectionItemQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lic/v$d;", "", "", "__typename", "Lkc/ih;", "affiliatesInitiateCollectionItemSuccessResponse", "Lkc/fh;", "affiliatesInitiateCollectionItemFailureResponse", "<init>", "(Ljava/lang/String;Lkc/ih;Lkc/fh;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lkc/ih;", "()Lkc/ih;", "Lkc/fh;", "()Lkc/fh;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.v$d, reason: from toString */
    public static final /* data */ class InitiateCollectionItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesInitiateCollectionItemSuccessResponse affiliatesInitiateCollectionItemSuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final AffiliatesInitiateCollectionItemFailureResponse affiliatesInitiateCollectionItemFailureResponse;

        public InitiateCollectionItem(@NotNull String __typename, AffiliatesInitiateCollectionItemSuccessResponse affiliatesInitiateCollectionItemSuccessResponse, AffiliatesInitiateCollectionItemFailureResponse affiliatesInitiateCollectionItemFailureResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesInitiateCollectionItemSuccessResponse = affiliatesInitiateCollectionItemSuccessResponse;
            this.affiliatesInitiateCollectionItemFailureResponse = affiliatesInitiateCollectionItemFailureResponse;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesInitiateCollectionItemFailureResponse getAffiliatesInitiateCollectionItemFailureResponse() {
            return this.affiliatesInitiateCollectionItemFailureResponse;
        }

        /* renamed from: b, reason: from getter */
        public final AffiliatesInitiateCollectionItemSuccessResponse getAffiliatesInitiateCollectionItemSuccessResponse() {
            return this.affiliatesInitiateCollectionItemSuccessResponse;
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
            if (!(other instanceof InitiateCollectionItem)) {
                return false;
            }
            InitiateCollectionItem initiateCollectionItem = (InitiateCollectionItem) other;
            return Intrinsics.m123810e(this.__typename, initiateCollectionItem.__typename) && Intrinsics.m123810e(this.affiliatesInitiateCollectionItemSuccessResponse, initiateCollectionItem.affiliatesInitiateCollectionItemSuccessResponse) && Intrinsics.m123810e(this.affiliatesInitiateCollectionItemFailureResponse, initiateCollectionItem.affiliatesInitiateCollectionItemFailureResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesInitiateCollectionItemSuccessResponse affiliatesInitiateCollectionItemSuccessResponse = this.affiliatesInitiateCollectionItemSuccessResponse;
            int iHashCode2 = (iHashCode + (affiliatesInitiateCollectionItemSuccessResponse == null ? 0 : affiliatesInitiateCollectionItemSuccessResponse.hashCode())) * 31;
            AffiliatesInitiateCollectionItemFailureResponse affiliatesInitiateCollectionItemFailureResponse = this.affiliatesInitiateCollectionItemFailureResponse;
            return iHashCode2 + (affiliatesInitiateCollectionItemFailureResponse != null ? affiliatesInitiateCollectionItemFailureResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "InitiateCollectionItem(__typename=" + this.__typename + ", affiliatesInitiateCollectionItemSuccessResponse=" + this.affiliatesInitiateCollectionItemSuccessResponse + ", affiliatesInitiateCollectionItemFailureResponse=" + this.affiliatesInitiateCollectionItemFailureResponse + ")";
        }
    }

    public InitiateCollectionItemQuery(@NotNull ContextInput context, @NotNull AffiliatesClientContextInput clientContext, @NotNull AffiliatesInitiateCollectionItemRequestInput request) {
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
        return C46463b.m146340d(C36430q1.f139788a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AffiliatesInitiateCollectionItemRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m101344a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InitiateCollectionItemQuery)) {
            return false;
        }
        InitiateCollectionItemQuery initiateCollectionItemQuery = (InitiateCollectionItemQuery) other;
        return Intrinsics.m123810e(this.context, initiateCollectionItemQuery.context) && Intrinsics.m123810e(this.clientContext, initiateCollectionItemQuery.clientContext) && Intrinsics.m123810e(this.request, initiateCollectionItemQuery.request);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.clientContext.hashCode()) * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "6d6c490f89d697ee03cc29301ed8b6bc9d38e6ec4529df4f604824807da095a6";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "InitiateCollectionItem";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C46618v.f187356a.m146853a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C36436s1.f139802a.m108876a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "InitiateCollectionItemQuery(context=" + this.context + ", clientContext=" + this.clientContext + ", request=" + this.request + ")";
    }
}
