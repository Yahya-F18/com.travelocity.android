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
import ma.InterfaceC46494q0;
import mc.C46611o;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCreateLinkRequestInput;
import md0.ContextInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p345jc.C36441u0;
import p345jc.C36444v0;
import p378kc.DefaultLinkSheetContentFragment;
import p378kc.LinkSheetFailureContentFragment;
import p378kc.LodgingLinkSheetContentFragment;
import qa.InterfaceC62145g;

/* compiled from: CreateLinkMutation.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003-)'B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b'\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00061"}, m122960d2 = {"Lic/o;", "Lma/q0;", "Lic/o$c;", "Lmd0/u40;", "context", "Lmd0/s7;", "clientContext", "Lmd0/v9;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lmd0/s7;Lmd0/v9;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/s7;", "()Lmd0/s7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/v9;", "()Lmd0/v9;", "d", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ic.o, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CreateLinkMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f129151e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesClientContextInput clientContext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesCreateLinkRequestInput request;

    /* compiled from: CreateLinkMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lic/o$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.o$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m101284a() {
            return "mutation CreateLinkMutation($context: ContextInput!, $clientContext: AffiliatesClientContextInput!, $request: AffiliatesCreateLinkRequestInput!) { createAffiliateLink(context: $context, clientContext: $clientContext, request: $request) { __typename ...lodgingLinkSheetContentFragment ...defaultLinkSheetContentFragment ...linkSheetFailureContentFragment } }  fragment affiliatesInteractionAnalyticEvent on AffiliatesInteractionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesImpressionAnalyticEvent on AffiliatesImpressionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesCloseAction on AffiliatesCloseAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment icon on Icon { id description size token theme title spotLight }  fragment affiliatesOutwardLinkAction on AffiliatesOutwardLinkAction { url openLinkInExternalView analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsElement on EGDSElement { egdsElementId }  fragment affiliatesViewStatsAction on AffiliatesViewStatsAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCreateLinkAction on AffiliatesCreateLinkAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesNavigateAction on AffiliatesNavigateAction { destination analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesStandardLink on AffiliatesStandardLink { text subtext disabled icon { __typename ...icon } iconPosition action { __typename ...affiliatesOutwardLinkAction ...affiliatesViewStatsAction ...affiliatesCreateLinkAction ...affiliatesNavigateAction } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment affiliatesLodgingInfo on AffiliatesLodgingInfo { propertyImage { __typename ...image } propertyName }  fragment egdsStandardSwitch on EGDSStandardSwitch { id enabled checked checkedLabel uncheckedLabel checkedDescription uncheckedDescription checkedAccessibilityLabel uncheckedAccessibilityLabel checkedAnalytics { __typename ...clientSideAnalytics } uncheckedAnalytics { __typename ...clientSideAnalytics } }  fragment affiliatesShowVanityLinkFormAction on AffiliatesShowVanityLinkFormAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowCreateTagFormAction on AffiliatesShowCreateTagFormAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowDescriptiveLinkFormAction on AffiliatesShowDescriptiveLinkFormAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesSwitch on AffiliatesSwitch { switch { __typename ...egdsStandardSwitch } onAction { __typename ...affiliatesShowVanityLinkFormAction ...affiliatesShowCreateTagFormAction } offAction { __typename ...affiliatesShowDescriptiveLinkFormAction } }  fragment uITertiaryButton on UITertiaryButton { accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment eGDSOverlayButton on EGDSOverlayButton { __typename primary disabled icon { __typename ...icon } accessibility }  fragment affiliatesBackAction on AffiliatesBackAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCancelAction on AffiliatesCancelAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCloseToolbarAction on AffiliatesCloseToolbarAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } unexpectedErrorMessage { __typename ...egdsElement } }  fragment affiliatesCopyLinkAction on AffiliatesCopyLinkAction { url toast { text egdsElementId button { primary disabled egdsElementId accessibility icon { description id title token theme } analytics { __typename ...clientSideAnalytics } } } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCreateTagSaveAction on AffiliatesCreateTagSaveAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesDownloadImageAction on AffiliatesDownloadImageAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesLinkAccountAction on AffiliatesLinkAccountAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenCloseToolbarDialogAction on AffiliatesOpenCloseToolbarDialogAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenPartnerDetailsAction on AffiliatesOpenPartnerDetailsAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesAnalyticEvent on AffiliatesAnalyticEvent { __typename eventVersion __typename eventName __typename payload }  fragment affiliatesOpenToolboxAction on AffiliatesOpenToolboxAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowDownloadImagesGalleryFormAction on AffiliatesShowDownloadImagesGalleryFormAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowHighlightedReviewsInfoAction on AffiliatesShowHighlightedReviewsInfoAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesSignInFirstAction on AffiliatesSignInFirstAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment affiliatesVanityLinkSaveAction on AffiliatesVanityLinkSaveAction { statusMessage { text { __typename ...egdsStylizedTextFragment } graphic { __typename ...icon ...mark } } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsToast on EGDSToast { text }  fragment affiliatesShareLinkAction on AffiliatesShareLinkAction { toast { __typename ...egdsToast } url analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliateSaveAction on AffiliatesSaveAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionItemDeleteAction on AffiliatesCollectionItemDeleteAction { __typename collectionId itemId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionEditAction on AffiliatesCollectionEditAction { collectionId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionItemEditAction on AffiliatesCollectionItemEditAction { analytics { __typename ...affiliatesAnalyticEvent } collectionId itemId }  fragment affiliatesShowCollectionItemFormAction on AffiliatesShowCollectionItemFormAction { __typename analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCollectionItemLodgingInfo on AffiliatesCollectionItemLodgingInfo { __typename egPropertyId }  fragment affiliatesAddOrRemoveCollectionItemAction on AffiliatesAddOrRemoveCollectionItemAction { __typename itemDescription itemName productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCreateCollectionWithItemAction on AffiliatesCreateCollectionWithItemAction { __typename productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesImpressionAnalyticEvent } itemName itemDescription }  fragment affiliatesCollectionVisibilityEditAction on AffiliatesCollectionVisibilityEditAction { __typename collectionId visibilityType analytics { __typename ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowInitiateAddOrRemoveCollectionItemAction on AffiliatesShowInitiateAddOrRemoveCollectionItemAction { productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionDeleteAction on AffiliatesCollectionDeleteAction { collectionId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowCollectionFormAction on AffiliatesShowCollectionFormAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesSaveAction on AffiliatesSaveAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesOpenMenuAction on AffiliatesOpenMenuAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesButtonAction on AffiliatesButtonAction { __typename ...affiliatesBackAction ...affiliatesCancelAction ...affiliatesCloseAction ...affiliatesCloseToolbarAction ...affiliatesCopyLinkAction ...affiliatesCreateLinkAction ...affiliatesCreateTagSaveAction ...affiliatesDownloadImageAction ...affiliatesLinkAccountAction ...affiliatesNavigateAction ...affiliatesOpenCloseToolbarDialogAction ...affiliatesOpenPartnerDetailsAction ...affiliatesOpenToolboxAction ...affiliatesShowDownloadImagesGalleryFormAction ...affiliatesShowHighlightedReviewsInfoAction ...affiliatesSignInFirstAction ...affiliatesVanityLinkSaveAction ...affiliatesViewStatsAction ...affiliatesShareLinkAction ...affiliateSaveAction ...affiliatesCollectionItemDeleteAction ...affiliatesCollectionEditAction ...affiliatesCollectionItemEditAction ...affiliatesShowCollectionItemFormAction ...affiliatesAddOrRemoveCollectionItemAction ...affiliatesCreateCollectionWithItemAction ...affiliatesCollectionVisibilityEditAction ...affiliatesShowInitiateAddOrRemoveCollectionItemAction ...affiliatesCollectionDeleteAction ...affiliatesShowCollectionFormAction ...affiliatesSaveAction ...affiliatesOpenMenuAction }  fragment affiliatesButton on AffiliatesButton { button { __typename ...uITertiaryButton ...uiSecondaryButton ...uiPrimaryButton ...eGDSOverlayButton } showActionProgress action { __typename ...affiliatesButtonAction } }  fragment affiliatesTransitionButton on AffiliatesTransitionButton { defaultButton { __typename ...affiliatesButton } transitionButton { __typename ...affiliatesButton } transitionInSecs transitionOnRender }  fragment affiliatesDescriptiveLinkForm on AffiliatesDescriptiveLinkForm { label url copyButton { __typename ...affiliatesTransitionButton } shareButton { __typename ...affiliatesButton } }  fragment affiliatesText on AffiliatesText { text }  fragment affiliatesInlineLink on AffiliatesInlineLink { text disabled action { __typename ...affiliatesOutwardLinkAction ...affiliatesNavigateAction } trailingIcons { __typename ...icon } }  fragment affiliatesSpannableText on AffiliatesSpannableText { inlineContent { __typename ...affiliatesText ...affiliatesInlineLink } }  fragment egdsRegexInputValidation on EGDSRegexInputValidation { errorMessage pattern }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsTextInputField on EGDSTextInputField { autofill egdsElementId errorMessage instructions label validations { __typename ...egdsRegexInputValidation } leftIcon { __typename ...iconFragment } placeholder readOnly required rightIcon { __typename ...iconFragment } value }  fragment affiliatesTextFieldSelectionAction on AffiliatesTextFieldSelectionAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesTextInputField on AffiliatesTextInputField { handle { __typename ...egdsTextInputField } selectionAction { __typename ...affiliatesTextFieldSelectionAction } heading }  fragment affiliatesCreateTagExampleCustomLink on AffiliatesCreateTagExampleCustomLink { description { __typename ...affiliatesSpannableText } label url defaultTag tagPlaceholder }  fragment affiliatesCreateTagForm on AffiliatesCreateTagForm { backButton { __typename ...affiliatesButton } title description { __typename ...affiliatesSpannableText } tagHandle { __typename ...affiliatesTextInputField } exampleCustomLink { __typename ...affiliatesCreateTagExampleCustomLink } createTagButton { __typename ...affiliatesButton } serviceFailureError }  fragment affiliatesIconText on AffiliatesIconText { graphic { __typename ...icon ...mark } text { __typename ...egdsStylizedTextFragment } }  fragment affiliatesDownloadImages on AffiliatesDownloadImages { title description { __typename ...affiliatesSpannableText } openDownloadImagesGalleryFormButton { __typename ...affiliatesButton } }  fragment affiliatesDownloadableImage on AffiliatesDownloadableImage { image { __typename ...image } downloadUrl defaultButton { __typename ...affiliatesButton } successButton { __typename ...affiliatesButton } }  fragment affiliatesPagingNextAction on AffiliatesPagingNextAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesPagingPrevAction on AffiliatesPagingPrevAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesPagingButton on AffiliatesPagingButton { accessibility disabled iconId iconTitle action { __typename ...affiliatesPagingNextAction ...affiliatesPagingPrevAction } }  fragment affiliatesPagination on AffiliatesPagination { pageSize prevButton { __typename ...affiliatesPagingButton } nextButton { __typename ...affiliatesPagingButton } labelStartPlaceHolder labelEndPlaceHolder label }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment uiBanner on UIBanner { actions { __typename ...uiLinkAction } egdsElementId heading fullWidth icon { __typename ...icon } message theme }  fragment affiliatesDownloadImagesGalleryForm on AffiliatesDownloadImagesGalleryForm { backButton { __typename ...affiliatesButton } title description { __typename ...affiliatesSpannableText } images { __typename ...affiliatesDownloadableImage } pagination { __typename ...affiliatesPagination } permissionRequiredErrorBanner { __typename ...uiBanner } }  fragment affiliatesShareToBlogButton on AffiliatesShareToBlogButton { mark { __typename ...mark } action { __typename ...affiliatesOutwardLinkAction } }  fragment affiliatesShareToBlog on AffiliatesShareToBlog { title description buttons { __typename ...affiliatesShareToBlogButton } }  fragment egdsCheckBox on EGDSCheckBox { description errorMessage name state required label { text } }  fragment affiliatesCreateCustomLinkWithDatesAction on AffiliatesCreateCustomLinkWithDatesAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCreateCustomLinkWithoutDatesAction on AffiliatesCreateCustomLinkWithoutDatesAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCheckboxAction on AffiliatesCheckboxAction { __typename ...affiliatesCreateCustomLinkWithDatesAction ...affiliatesCreateCustomLinkWithoutDatesAction }  fragment affiliatesCheckbox on AffiliatesCheckbox { checkbox { __typename ...egdsCheckBox } offAction { __typename ...affiliatesCheckboxAction } onAction { __typename ...affiliatesCheckboxAction } }  fragment affiliatesCustomLinkForm on AffiliatesCustomLinkForm { cancelButton { __typename ...affiliatesButton } customValidationRules { errorMessage } includeDates { __typename ...affiliatesCheckbox } pageHandle { __typename ...affiliatesTextInputField } saveButton { __typename ...affiliatesButton } serviceFailureError title }  fragment lodgingLinkSheetContentFragment on AffiliatesCreateLinkLodgingSuccessResponse { closeAction { __typename ...affiliatesCloseAction } statsLink { __typename ...affiliatesStandardLink } lodgingInfo { __typename ...affiliatesLodgingInfo } switch { __typename ...affiliatesSwitch } descriptiveLinkForm { __typename ...affiliatesDescriptiveLinkForm } createTagForm { __typename ...affiliatesCreateTagForm } statusMessage { __typename ...affiliatesIconText } downloadImages { __typename ...affiliatesDownloadImages } downloadImagesGalleryForm { __typename ...affiliatesDownloadImagesGalleryForm } shareToBlog { __typename ...affiliatesShareToBlog } onloadAction { __typename ...affiliatesCopyLinkAction } impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } customLinkForm { __typename ...affiliatesCustomLinkForm } }  fragment affiliatesPageInfo on AffiliatesPageInfo { pageImage { __typename ...image } pageName }  fragment defaultLinkSheetContentFragment on AffiliatesCreateLinkDefaultSuccessResponse { closeAction { __typename ...affiliatesCloseAction } statsLink { __typename ...affiliatesStandardLink } pageInfo { __typename ...affiliatesPageInfo } switch { __typename ...affiliatesSwitch } descriptiveLinkForm { __typename ...affiliatesDescriptiveLinkForm } createTagForm { __typename ...affiliatesCreateTagForm } statusMessage { __typename ...affiliatesIconText } shareToBlog { __typename ...affiliatesShareToBlog } impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } customLinkForm { __typename ...affiliatesCustomLinkForm } }  fragment linkSheetFailureContentFragment on AffiliatesCreateLinkFailureResponse { closeAction { __typename ...affiliatesCloseAction } statsLink { __typename ...affiliatesStandardLink } banner { __typename ...uiBanner } impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } }";
        }

        public Companion() {
        }
    }

    /* compiled from: CreateLinkMutation.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f¨\u0006 "}, m122960d2 = {"Lic/o$b;", "", "", "__typename", "Lkc/zz;", "lodgingLinkSheetContentFragment", "Lkc/gy;", "defaultLinkSheetContentFragment", "Lkc/tz;", "linkSheetFailureContentFragment", "<init>", "(Ljava/lang/String;Lkc/zz;Lkc/gy;Lkc/tz;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lkc/zz;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkc/zz;", "Lkc/gy;", "()Lkc/gy;", "Lkc/tz;", "()Lkc/tz;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.o$b, reason: from toString */
    public static final /* data */ class CreateAffiliateLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LodgingLinkSheetContentFragment lodgingLinkSheetContentFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final DefaultLinkSheetContentFragment defaultLinkSheetContentFragment;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final LinkSheetFailureContentFragment linkSheetFailureContentFragment;

        public CreateAffiliateLink(@NotNull String __typename, LodgingLinkSheetContentFragment lodgingLinkSheetContentFragment, DefaultLinkSheetContentFragment defaultLinkSheetContentFragment, LinkSheetFailureContentFragment linkSheetFailureContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.lodgingLinkSheetContentFragment = lodgingLinkSheetContentFragment;
            this.defaultLinkSheetContentFragment = defaultLinkSheetContentFragment;
            this.linkSheetFailureContentFragment = linkSheetFailureContentFragment;
        }

        /* renamed from: a, reason: from getter */
        public final DefaultLinkSheetContentFragment getDefaultLinkSheetContentFragment() {
            return this.defaultLinkSheetContentFragment;
        }

        /* renamed from: b, reason: from getter */
        public final LinkSheetFailureContentFragment getLinkSheetFailureContentFragment() {
            return this.linkSheetFailureContentFragment;
        }

        /* renamed from: c, reason: from getter */
        public final LodgingLinkSheetContentFragment getLodgingLinkSheetContentFragment() {
            return this.lodgingLinkSheetContentFragment;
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
            if (!(other instanceof CreateAffiliateLink)) {
                return false;
            }
            CreateAffiliateLink createAffiliateLink = (CreateAffiliateLink) other;
            return Intrinsics.m123810e(this.__typename, createAffiliateLink.__typename) && Intrinsics.m123810e(this.lodgingLinkSheetContentFragment, createAffiliateLink.lodgingLinkSheetContentFragment) && Intrinsics.m123810e(this.defaultLinkSheetContentFragment, createAffiliateLink.defaultLinkSheetContentFragment) && Intrinsics.m123810e(this.linkSheetFailureContentFragment, createAffiliateLink.linkSheetFailureContentFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LodgingLinkSheetContentFragment lodgingLinkSheetContentFragment = this.lodgingLinkSheetContentFragment;
            int iHashCode2 = (iHashCode + (lodgingLinkSheetContentFragment == null ? 0 : lodgingLinkSheetContentFragment.hashCode())) * 31;
            DefaultLinkSheetContentFragment defaultLinkSheetContentFragment = this.defaultLinkSheetContentFragment;
            int iHashCode3 = (iHashCode2 + (defaultLinkSheetContentFragment == null ? 0 : defaultLinkSheetContentFragment.hashCode())) * 31;
            LinkSheetFailureContentFragment linkSheetFailureContentFragment = this.linkSheetFailureContentFragment;
            return iHashCode3 + (linkSheetFailureContentFragment != null ? linkSheetFailureContentFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CreateAffiliateLink(__typename=" + this.__typename + ", lodgingLinkSheetContentFragment=" + this.lodgingLinkSheetContentFragment + ", defaultLinkSheetContentFragment=" + this.defaultLinkSheetContentFragment + ", linkSheetFailureContentFragment=" + this.linkSheetFailureContentFragment + ")";
        }
    }

    /* compiled from: CreateLinkMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lic/o$c;", "Lma/q0$a;", "Lic/o$b;", "createAffiliateLink", "<init>", "(Lic/o$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lic/o$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lic/o$b;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.o$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CreateAffiliateLink createAffiliateLink;

        public Data(@NotNull CreateAffiliateLink createAffiliateLink) {
            Intrinsics.checkNotNullParameter(createAffiliateLink, "createAffiliateLink");
            this.createAffiliateLink = createAffiliateLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CreateAffiliateLink getCreateAffiliateLink() {
            return this.createAffiliateLink;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.createAffiliateLink, ((Data) other).createAffiliateLink);
        }

        public int hashCode() {
            return this.createAffiliateLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(createAffiliateLink=" + this.createAffiliateLink + ")";
        }
    }

    public CreateLinkMutation(@NotNull ContextInput context, @NotNull AffiliatesClientContextInput clientContext, @NotNull AffiliatesCreateLinkRequestInput request) {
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
        return C46463b.m146340d(C36441u0.f139813a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AffiliatesCreateLinkRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m101284a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateLinkMutation)) {
            return false;
        }
        CreateLinkMutation createLinkMutation = (CreateLinkMutation) other;
        return Intrinsics.m123810e(this.context, createLinkMutation.context) && Intrinsics.m123810e(this.clientContext, createLinkMutation.clientContext) && Intrinsics.m123810e(this.request, createLinkMutation.request);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.clientContext.hashCode()) * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "87c578a207c5ca56190e9aab1e9780a2d7297fbd4a5b03104b626b178f6998a2";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "CreateLinkMutation";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C46611o.f187327a.m146846a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C36444v0.f139822a.m108890a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CreateLinkMutation(context=" + this.context + ", clientContext=" + this.clientContext + ", request=" + this.request + ")";
    }
}
