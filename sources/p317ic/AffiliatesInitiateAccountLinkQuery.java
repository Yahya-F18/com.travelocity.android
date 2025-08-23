package p317ic;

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
import mc.C46603g;
import md0.AffiliatesClientContextInput;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p345jc.C36446w;
import p345jc.C36449x;
import p378kc.AffiliatesInitiateAccountLinkConnectionExistsResponse;
import p378kc.AffiliatesInitiateAccountLinkFailureResponse;
import p378kc.AffiliatesInitiateAccountLinkSignInResponse;
import p378kc.AffiliatesInitiateAccountLinkSuccessResponse;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesInitiateAccountLinkQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003+%'B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b%\u0010*¨\u0006,"}, m122960d2 = {"Lic/g;", "Lma/y0;", "Lic/g$c;", "Lmd0/u40;", "context", "Lmd0/s7;", "clientContext", "<init>", "(Lmd0/u40;Lmd0/s7;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/s7;", "()Lmd0/s7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ic.g, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesInitiateAccountLinkQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f129082d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesClientContextInput clientContext;

    /* compiled from: AffiliatesInitiateAccountLinkQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\u0017\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b\u001e\u0010$¨\u0006%"}, m122960d2 = {"Lic/g$a;", "", "", "__typename", "Lkc/wf;", "affiliatesInitiateAccountLinkSuccessResponse", "Lkc/bf;", "affiliatesInitiateAccountLinkFailureResponse", "Lkc/qe;", "affiliatesInitiateAccountLinkConnectionExistsResponse", "Lkc/gf;", "affiliatesInitiateAccountLinkSignInResponse", "<init>", "(Ljava/lang/String;Lkc/wf;Lkc/bf;Lkc/qe;Lkc/gf;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Lkc/wf;", "d", "()Lkc/wf;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkc/bf;", "()Lkc/bf;", "Lkc/qe;", "()Lkc/qe;", "Lkc/gf;", "()Lkc/gf;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.g$a, reason: from toString */
    public static final /* data */ class AffiliatesInitiateAccountLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesInitiateAccountLinkSuccessResponse affiliatesInitiateAccountLinkSuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final AffiliatesInitiateAccountLinkFailureResponse affiliatesInitiateAccountLinkFailureResponse;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final AffiliatesInitiateAccountLinkConnectionExistsResponse affiliatesInitiateAccountLinkConnectionExistsResponse;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final AffiliatesInitiateAccountLinkSignInResponse affiliatesInitiateAccountLinkSignInResponse;

        public AffiliatesInitiateAccountLink(@NotNull String __typename, AffiliatesInitiateAccountLinkSuccessResponse affiliatesInitiateAccountLinkSuccessResponse, AffiliatesInitiateAccountLinkFailureResponse affiliatesInitiateAccountLinkFailureResponse, AffiliatesInitiateAccountLinkConnectionExistsResponse affiliatesInitiateAccountLinkConnectionExistsResponse, AffiliatesInitiateAccountLinkSignInResponse affiliatesInitiateAccountLinkSignInResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesInitiateAccountLinkSuccessResponse = affiliatesInitiateAccountLinkSuccessResponse;
            this.affiliatesInitiateAccountLinkFailureResponse = affiliatesInitiateAccountLinkFailureResponse;
            this.affiliatesInitiateAccountLinkConnectionExistsResponse = affiliatesInitiateAccountLinkConnectionExistsResponse;
            this.affiliatesInitiateAccountLinkSignInResponse = affiliatesInitiateAccountLinkSignInResponse;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesInitiateAccountLinkConnectionExistsResponse getAffiliatesInitiateAccountLinkConnectionExistsResponse() {
            return this.affiliatesInitiateAccountLinkConnectionExistsResponse;
        }

        /* renamed from: b, reason: from getter */
        public final AffiliatesInitiateAccountLinkFailureResponse getAffiliatesInitiateAccountLinkFailureResponse() {
            return this.affiliatesInitiateAccountLinkFailureResponse;
        }

        /* renamed from: c, reason: from getter */
        public final AffiliatesInitiateAccountLinkSignInResponse getAffiliatesInitiateAccountLinkSignInResponse() {
            return this.affiliatesInitiateAccountLinkSignInResponse;
        }

        /* renamed from: d, reason: from getter */
        public final AffiliatesInitiateAccountLinkSuccessResponse getAffiliatesInitiateAccountLinkSuccessResponse() {
            return this.affiliatesInitiateAccountLinkSuccessResponse;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AffiliatesInitiateAccountLink)) {
                return false;
            }
            AffiliatesInitiateAccountLink affiliatesInitiateAccountLink = (AffiliatesInitiateAccountLink) other;
            return Intrinsics.m123810e(this.__typename, affiliatesInitiateAccountLink.__typename) && Intrinsics.m123810e(this.affiliatesInitiateAccountLinkSuccessResponse, affiliatesInitiateAccountLink.affiliatesInitiateAccountLinkSuccessResponse) && Intrinsics.m123810e(this.affiliatesInitiateAccountLinkFailureResponse, affiliatesInitiateAccountLink.affiliatesInitiateAccountLinkFailureResponse) && Intrinsics.m123810e(this.affiliatesInitiateAccountLinkConnectionExistsResponse, affiliatesInitiateAccountLink.affiliatesInitiateAccountLinkConnectionExistsResponse) && Intrinsics.m123810e(this.affiliatesInitiateAccountLinkSignInResponse, affiliatesInitiateAccountLink.affiliatesInitiateAccountLinkSignInResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesInitiateAccountLinkSuccessResponse affiliatesInitiateAccountLinkSuccessResponse = this.affiliatesInitiateAccountLinkSuccessResponse;
            int iHashCode2 = (iHashCode + (affiliatesInitiateAccountLinkSuccessResponse == null ? 0 : affiliatesInitiateAccountLinkSuccessResponse.hashCode())) * 31;
            AffiliatesInitiateAccountLinkFailureResponse affiliatesInitiateAccountLinkFailureResponse = this.affiliatesInitiateAccountLinkFailureResponse;
            int iHashCode3 = (iHashCode2 + (affiliatesInitiateAccountLinkFailureResponse == null ? 0 : affiliatesInitiateAccountLinkFailureResponse.hashCode())) * 31;
            AffiliatesInitiateAccountLinkConnectionExistsResponse affiliatesInitiateAccountLinkConnectionExistsResponse = this.affiliatesInitiateAccountLinkConnectionExistsResponse;
            int iHashCode4 = (iHashCode3 + (affiliatesInitiateAccountLinkConnectionExistsResponse == null ? 0 : affiliatesInitiateAccountLinkConnectionExistsResponse.hashCode())) * 31;
            AffiliatesInitiateAccountLinkSignInResponse affiliatesInitiateAccountLinkSignInResponse = this.affiliatesInitiateAccountLinkSignInResponse;
            return iHashCode4 + (affiliatesInitiateAccountLinkSignInResponse != null ? affiliatesInitiateAccountLinkSignInResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AffiliatesInitiateAccountLink(__typename=" + this.__typename + ", affiliatesInitiateAccountLinkSuccessResponse=" + this.affiliatesInitiateAccountLinkSuccessResponse + ", affiliatesInitiateAccountLinkFailureResponse=" + this.affiliatesInitiateAccountLinkFailureResponse + ", affiliatesInitiateAccountLinkConnectionExistsResponse=" + this.affiliatesInitiateAccountLinkConnectionExistsResponse + ", affiliatesInitiateAccountLinkSignInResponse=" + this.affiliatesInitiateAccountLinkSignInResponse + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAccountLinkQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lic/g$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.g$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m101227a() {
            return "query affiliatesInitiateAccountLink($context: ContextInput!, $clientContext: AffiliatesClientContextInput!) { affiliatesInitiateAccountLink(context: $context, clientContext: $clientContext) { __typename ...affiliatesInitiateAccountLinkSuccessResponse ...affiliatesInitiateAccountLinkFailureResponse ...affiliatesInitiateAccountLinkConnectionExistsResponse ...affiliatesInitiateAccountLinkSignInResponse } }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment affiliatesInteractionAnalyticEvent on AffiliatesInteractionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesImpressionAnalyticEvent on AffiliatesImpressionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesBackAction on AffiliatesBackAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCancelAction on AffiliatesCancelAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCloseAction on AffiliatesCloseAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsElement on EGDSElement { egdsElementId }  fragment affiliatesCloseToolbarAction on AffiliatesCloseToolbarAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } unexpectedErrorMessage { __typename ...egdsElement } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment affiliatesCopyLinkAction on AffiliatesCopyLinkAction { url toast { text egdsElementId button { primary disabled egdsElementId accessibility icon { description id title token theme } analytics { __typename ...clientSideAnalytics } } } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCreateLinkAction on AffiliatesCreateLinkAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCreateTagSaveAction on AffiliatesCreateTagSaveAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesDownloadImageAction on AffiliatesDownloadImageAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesLinkAccountAction on AffiliatesLinkAccountAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesNavigateAction on AffiliatesNavigateAction { destination analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenCloseToolbarDialogAction on AffiliatesOpenCloseToolbarDialogAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenPartnerDetailsAction on AffiliatesOpenPartnerDetailsAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesAnalyticEvent on AffiliatesAnalyticEvent { __typename eventVersion __typename eventName __typename payload }  fragment affiliatesOpenToolboxAction on AffiliatesOpenToolboxAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowDownloadImagesGalleryFormAction on AffiliatesShowDownloadImagesGalleryFormAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowHighlightedReviewsInfoAction on AffiliatesShowHighlightedReviewsInfoAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesSignInFirstAction on AffiliatesSignInFirstAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment icon on Icon { id description size token theme title spotLight }  fragment affiliatesVanityLinkSaveAction on AffiliatesVanityLinkSaveAction { statusMessage { text { __typename ...egdsStylizedTextFragment } graphic { __typename ...icon ...mark } } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesViewStatsAction on AffiliatesViewStatsAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsToast on EGDSToast { text }  fragment affiliatesShareLinkAction on AffiliatesShareLinkAction { toast { __typename ...egdsToast } url analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliateSaveAction on AffiliatesSaveAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionItemDeleteAction on AffiliatesCollectionItemDeleteAction { __typename collectionId itemId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionEditAction on AffiliatesCollectionEditAction { collectionId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionItemEditAction on AffiliatesCollectionItemEditAction { analytics { __typename ...affiliatesAnalyticEvent } collectionId itemId }  fragment affiliatesShowCollectionItemFormAction on AffiliatesShowCollectionItemFormAction { __typename analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCollectionItemLodgingInfo on AffiliatesCollectionItemLodgingInfo { __typename egPropertyId }  fragment affiliatesAddOrRemoveCollectionItemAction on AffiliatesAddOrRemoveCollectionItemAction { __typename itemDescription itemName productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCreateCollectionWithItemAction on AffiliatesCreateCollectionWithItemAction { __typename productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesImpressionAnalyticEvent } itemName itemDescription }  fragment affiliatesCollectionVisibilityEditAction on AffiliatesCollectionVisibilityEditAction { __typename collectionId visibilityType analytics { __typename ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowInitiateAddOrRemoveCollectionItemAction on AffiliatesShowInitiateAddOrRemoveCollectionItemAction { productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionDeleteAction on AffiliatesCollectionDeleteAction { collectionId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowCollectionFormAction on AffiliatesShowCollectionFormAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesSaveAction on AffiliatesSaveAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesOpenMenuAction on AffiliatesOpenMenuAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesButtonAction on AffiliatesButtonAction { __typename ...affiliatesBackAction ...affiliatesCancelAction ...affiliatesCloseAction ...affiliatesCloseToolbarAction ...affiliatesCopyLinkAction ...affiliatesCreateLinkAction ...affiliatesCreateTagSaveAction ...affiliatesDownloadImageAction ...affiliatesLinkAccountAction ...affiliatesNavigateAction ...affiliatesOpenCloseToolbarDialogAction ...affiliatesOpenPartnerDetailsAction ...affiliatesOpenToolboxAction ...affiliatesShowDownloadImagesGalleryFormAction ...affiliatesShowHighlightedReviewsInfoAction ...affiliatesSignInFirstAction ...affiliatesVanityLinkSaveAction ...affiliatesViewStatsAction ...affiliatesShareLinkAction ...affiliateSaveAction ...affiliatesCollectionItemDeleteAction ...affiliatesCollectionEditAction ...affiliatesCollectionItemEditAction ...affiliatesShowCollectionItemFormAction ...affiliatesAddOrRemoveCollectionItemAction ...affiliatesCreateCollectionWithItemAction ...affiliatesCollectionVisibilityEditAction ...affiliatesShowInitiateAddOrRemoveCollectionItemAction ...affiliatesCollectionDeleteAction ...affiliatesShowCollectionFormAction ...affiliatesSaveAction ...affiliatesOpenMenuAction }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsButtonFragment on EGDSButton { accessibility disabled primary icon { __typename ...iconFragment } }  fragment affiliatesInitiateAccountLinkSuccessResponse on AffiliatesInitiateAccountLinkSuccessResponse { affiliatesConnectionInfo { __typename ... on AffiliatesConnectionInfo { companyName companyNameLabel emailAddress emailAddressLabel title } } affiliatesLogo { __typename ...mark } brandLogo { __typename ...mark } cancelButton { __typename ... on AffiliatesButton { action { __typename ...affiliatesButtonAction } button { __typename ...egdsButtonFragment } showActionProgress } } closeAction { __typename ...affiliatesCloseAction } connectButton { __typename ... on AffiliatesButton { action { __typename ...affiliatesButtonAction } button { __typename ...egdsButtonFragment } showActionProgress } } heading impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } linkingIcon { __typename ...icon } message }  fragment affiliatesInitiateAccountLinkFailureResponse on AffiliatesInitiateAccountLinkFailureResponse { closeAction { __typename ...affiliatesCloseAction } heading icon { __typename ...icon } impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } message }  fragment affiliatesInitiateAccountLinkConnectionExistsResponse on AffiliatesInitiateAccountLinkConnectionExistsResponse { affiliatesState { __typename ... on AffiliatesState { token } } closeAction { __typename ...affiliatesCloseAction } continueButton { __typename ... on AffiliatesButton { button { __typename ...egdsButtonFragment } showActionProgress } action { __typename ...affiliatesButtonAction } } heading icon { __typename ...icon } message impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesInitiateAccountLinkSignInResponse on AffiliatesInitiateAccountLinkSignInResponse { message heading affiliatesLogo { __typename ...mark } brandLogo { __typename ...mark } closeAction { __typename ...affiliatesCloseAction } cancelButton { __typename ... on AffiliatesButton { action { __typename ...affiliatesButtonAction } button { __typename ...egdsButtonFragment } showActionProgress } } impressionAnalytics { __typename ...affiliatesImpressionAnalyticEvent } linkingIcon { __typename ...icon } signInButton { __typename ... on AffiliatesButton { action { __typename ...affiliatesButtonAction } button { __typename ...egdsButtonFragment } showActionProgress } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AffiliatesInitiateAccountLinkQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lic/g$c;", "Lma/y0$a;", "Lic/g$a;", "affiliatesInitiateAccountLink", "<init>", "(Lic/g$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lic/g$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lic/g$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.g$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesInitiateAccountLink affiliatesInitiateAccountLink;

        public Data(@NotNull AffiliatesInitiateAccountLink affiliatesInitiateAccountLink) {
            Intrinsics.checkNotNullParameter(affiliatesInitiateAccountLink, "affiliatesInitiateAccountLink");
            this.affiliatesInitiateAccountLink = affiliatesInitiateAccountLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesInitiateAccountLink getAffiliatesInitiateAccountLink() {
            return this.affiliatesInitiateAccountLink;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.affiliatesInitiateAccountLink, ((Data) other).affiliatesInitiateAccountLink);
        }

        public int hashCode() {
            return this.affiliatesInitiateAccountLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(affiliatesInitiateAccountLink=" + this.affiliatesInitiateAccountLink + ")";
        }
    }

    public AffiliatesInitiateAccountLinkQuery(@NotNull ContextInput context, @NotNull AffiliatesClientContextInput clientContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        this.context = context;
        this.clientContext = clientContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AffiliatesClientContextInput getClientContext() {
        return this.clientContext;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C36446w.f139824a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m101227a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesInitiateAccountLinkQuery)) {
            return false;
        }
        AffiliatesInitiateAccountLinkQuery affiliatesInitiateAccountLinkQuery = (AffiliatesInitiateAccountLinkQuery) other;
        return Intrinsics.m123810e(this.context, affiliatesInitiateAccountLinkQuery.context) && Intrinsics.m123810e(this.clientContext, affiliatesInitiateAccountLinkQuery.clientContext);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.clientContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "73f86125e2c8cbfa993cabacb62eded00261a3113ea1f024f0c9ef52ab93ae8a";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "affiliatesInitiateAccountLink";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C46603g.f187295a.m146838a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C36449x.f139833a.m108898a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AffiliatesInitiateAccountLinkQuery(context=" + this.context + ", clientContext=" + this.clientContext + ")";
    }
}
