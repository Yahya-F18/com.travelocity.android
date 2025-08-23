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
import mc.C46598b;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCollectionDetailsRequestInput;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p345jc.C36395f;
import p345jc.C36398g;
import p378kc.AffiliatesCollectionDetailsFailureResponse;
import p378kc.AffiliatesCollectionDetailsSuccessResponse;
import qa.InterfaceC62145g;

/* compiled from: AffiliateCollectionsDetailQuery.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00040')-B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\rJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\u001f\u0010\rJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00142\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010+\u001a\u0004\b'\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b-\u0010/¨\u00061"}, m122960d2 = {"Lic/b;", "Lma/y0;", "Lic/b$d;", "Lmd0/u40;", "context", "Lmd0/s7;", "clientContex", "Lmd0/a8;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/u40;Lmd0/s7;Lmd0/a8;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/s7;", "()Lmd0/s7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/a8;", "()Lmd0/a8;", "d", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ic.b, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliateCollectionsDetailQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f129038e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesClientContextInput clientContex;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesCollectionDetailsRequestInput request;

    /* compiled from: AffiliateCollectionsDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lic/b$a;", "", "Lic/b$b;", "collectionDetails", "<init>", "(Lic/b$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lic/b$b;", "()Lic/b$b;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.b$a, reason: from toString */
    public static final /* data */ class AffiliatesCreatorTooling {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CollectionDetails collectionDetails;

        public AffiliatesCreatorTooling(@NotNull CollectionDetails collectionDetails) {
            Intrinsics.checkNotNullParameter(collectionDetails, "collectionDetails");
            this.collectionDetails = collectionDetails;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CollectionDetails getCollectionDetails() {
            return this.collectionDetails;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AffiliatesCreatorTooling) && Intrinsics.m123810e(this.collectionDetails, ((AffiliatesCreatorTooling) other).collectionDetails);
        }

        public int hashCode() {
            return this.collectionDetails.hashCode();
        }

        @NotNull
        public String toString() {
            return "AffiliatesCreatorTooling(collectionDetails=" + this.collectionDetails + ")";
        }
    }

    /* compiled from: AffiliateCollectionsDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lic/b$b;", "", "", "__typename", "Lkc/x4;", "affiliatesCollectionDetailsSuccessResponse", "Lkc/t4;", "affiliatesCollectionDetailsFailureResponse", "<init>", "(Ljava/lang/String;Lkc/x4;Lkc/t4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lkc/x4;", "()Lkc/x4;", "Lkc/t4;", "()Lkc/t4;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.b$b, reason: from toString */
    public static final /* data */ class CollectionDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliatesCollectionDetailsSuccessResponse affiliatesCollectionDetailsSuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final AffiliatesCollectionDetailsFailureResponse affiliatesCollectionDetailsFailureResponse;

        public CollectionDetails(@NotNull String __typename, AffiliatesCollectionDetailsSuccessResponse affiliatesCollectionDetailsSuccessResponse, AffiliatesCollectionDetailsFailureResponse affiliatesCollectionDetailsFailureResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliatesCollectionDetailsSuccessResponse = affiliatesCollectionDetailsSuccessResponse;
            this.affiliatesCollectionDetailsFailureResponse = affiliatesCollectionDetailsFailureResponse;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliatesCollectionDetailsFailureResponse getAffiliatesCollectionDetailsFailureResponse() {
            return this.affiliatesCollectionDetailsFailureResponse;
        }

        /* renamed from: b, reason: from getter */
        public final AffiliatesCollectionDetailsSuccessResponse getAffiliatesCollectionDetailsSuccessResponse() {
            return this.affiliatesCollectionDetailsSuccessResponse;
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
            if (!(other instanceof CollectionDetails)) {
                return false;
            }
            CollectionDetails collectionDetails = (CollectionDetails) other;
            return Intrinsics.m123810e(this.__typename, collectionDetails.__typename) && Intrinsics.m123810e(this.affiliatesCollectionDetailsSuccessResponse, collectionDetails.affiliatesCollectionDetailsSuccessResponse) && Intrinsics.m123810e(this.affiliatesCollectionDetailsFailureResponse, collectionDetails.affiliatesCollectionDetailsFailureResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliatesCollectionDetailsSuccessResponse affiliatesCollectionDetailsSuccessResponse = this.affiliatesCollectionDetailsSuccessResponse;
            int iHashCode2 = (iHashCode + (affiliatesCollectionDetailsSuccessResponse == null ? 0 : affiliatesCollectionDetailsSuccessResponse.hashCode())) * 31;
            AffiliatesCollectionDetailsFailureResponse affiliatesCollectionDetailsFailureResponse = this.affiliatesCollectionDetailsFailureResponse;
            return iHashCode2 + (affiliatesCollectionDetailsFailureResponse != null ? affiliatesCollectionDetailsFailureResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CollectionDetails(__typename=" + this.__typename + ", affiliatesCollectionDetailsSuccessResponse=" + this.affiliatesCollectionDetailsSuccessResponse + ", affiliatesCollectionDetailsFailureResponse=" + this.affiliatesCollectionDetailsFailureResponse + ")";
        }
    }

    /* compiled from: AffiliateCollectionsDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lic/b$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.b$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m101188a() {
            return "query AffiliateCollectionsDetailQuery($context: ContextInput!, $clientContex: AffiliatesClientContextInput!, $request: AffiliatesCollectionDetailsRequestInput!) { affiliatesCreatorTooling(context: $context) { collectionDetails(clientContext: $clientContex, request: $request) { __typename ...affiliatesCollectionDetailsSuccessResponse ...affiliatesCollectionDetailsFailureResponse } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment affiliatesBadge on AffiliatesBadge { badge { __typename ...egdsStandardBadge } }  fragment affiliatesText on AffiliatesText { text }  fragment affiliatesInteractionAnalyticEvent on AffiliatesInteractionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesImpressionAnalyticEvent on AffiliatesImpressionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesOutwardLinkAction on AffiliatesOutwardLinkAction { url openLinkInExternalView analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesNavigateAction on AffiliatesNavigateAction { destination analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesInlineLink on AffiliatesInlineLink { text disabled action { __typename ...affiliatesOutwardLinkAction ...affiliatesNavigateAction } trailingIcons { __typename ...icon } }  fragment affiliatesSpannableText on AffiliatesSpannableText { inlineContent { __typename ...affiliatesText ...affiliatesInlineLink } }  fragment affiliatesBackAction on AffiliatesBackAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCancelAction on AffiliatesCancelAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCloseAction on AffiliatesCloseAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsElement on EGDSElement { egdsElementId }  fragment affiliatesCloseToolbarAction on AffiliatesCloseToolbarAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } unexpectedErrorMessage { __typename ...egdsElement } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment affiliatesCopyLinkAction on AffiliatesCopyLinkAction { url toast { text egdsElementId button { primary disabled egdsElementId accessibility icon { description id title token theme } analytics { __typename ...clientSideAnalytics } } } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCreateLinkAction on AffiliatesCreateLinkAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCreateTagSaveAction on AffiliatesCreateTagSaveAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesDownloadImageAction on AffiliatesDownloadImageAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesLinkAccountAction on AffiliatesLinkAccountAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenCloseToolbarDialogAction on AffiliatesOpenCloseToolbarDialogAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenPartnerDetailsAction on AffiliatesOpenPartnerDetailsAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesAnalyticEvent on AffiliatesAnalyticEvent { __typename eventVersion __typename eventName __typename payload }  fragment affiliatesOpenToolboxAction on AffiliatesOpenToolboxAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowDownloadImagesGalleryFormAction on AffiliatesShowDownloadImagesGalleryFormAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowHighlightedReviewsInfoAction on AffiliatesShowHighlightedReviewsInfoAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesSignInFirstAction on AffiliatesSignInFirstAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment affiliatesVanityLinkSaveAction on AffiliatesVanityLinkSaveAction { statusMessage { text { __typename ...egdsStylizedTextFragment } graphic { __typename ...icon ...mark } } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesViewStatsAction on AffiliatesViewStatsAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsToast on EGDSToast { text }  fragment affiliatesShareLinkAction on AffiliatesShareLinkAction { toast { __typename ...egdsToast } url analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliateSaveAction on AffiliatesSaveAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionItemDeleteAction on AffiliatesCollectionItemDeleteAction { __typename collectionId itemId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionEditAction on AffiliatesCollectionEditAction { collectionId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionItemEditAction on AffiliatesCollectionItemEditAction { analytics { __typename ...affiliatesAnalyticEvent } collectionId itemId }  fragment affiliatesShowCollectionItemFormAction on AffiliatesShowCollectionItemFormAction { __typename analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCollectionItemLodgingInfo on AffiliatesCollectionItemLodgingInfo { __typename egPropertyId }  fragment affiliatesAddOrRemoveCollectionItemAction on AffiliatesAddOrRemoveCollectionItemAction { __typename itemDescription itemName productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCreateCollectionWithItemAction on AffiliatesCreateCollectionWithItemAction { __typename productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesImpressionAnalyticEvent } itemName itemDescription }  fragment affiliatesCollectionVisibilityEditAction on AffiliatesCollectionVisibilityEditAction { __typename collectionId visibilityType analytics { __typename ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowInitiateAddOrRemoveCollectionItemAction on AffiliatesShowInitiateAddOrRemoveCollectionItemAction { productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionDeleteAction on AffiliatesCollectionDeleteAction { collectionId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowCollectionFormAction on AffiliatesShowCollectionFormAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesSaveAction on AffiliatesSaveAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesOpenMenuAction on AffiliatesOpenMenuAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesButtonAction on AffiliatesButtonAction { __typename ...affiliatesBackAction ...affiliatesCancelAction ...affiliatesCloseAction ...affiliatesCloseToolbarAction ...affiliatesCopyLinkAction ...affiliatesCreateLinkAction ...affiliatesCreateTagSaveAction ...affiliatesDownloadImageAction ...affiliatesLinkAccountAction ...affiliatesNavigateAction ...affiliatesOpenCloseToolbarDialogAction ...affiliatesOpenPartnerDetailsAction ...affiliatesOpenToolboxAction ...affiliatesShowDownloadImagesGalleryFormAction ...affiliatesShowHighlightedReviewsInfoAction ...affiliatesSignInFirstAction ...affiliatesVanityLinkSaveAction ...affiliatesViewStatsAction ...affiliatesShareLinkAction ...affiliateSaveAction ...affiliatesCollectionItemDeleteAction ...affiliatesCollectionEditAction ...affiliatesCollectionItemEditAction ...affiliatesShowCollectionItemFormAction ...affiliatesAddOrRemoveCollectionItemAction ...affiliatesCreateCollectionWithItemAction ...affiliatesCollectionVisibilityEditAction ...affiliatesShowInitiateAddOrRemoveCollectionItemAction ...affiliatesCollectionDeleteAction ...affiliatesShowCollectionFormAction ...affiliatesSaveAction ...affiliatesOpenMenuAction }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment affiliateButton on AffiliatesButton { action { __typename ...affiliatesButtonAction } button { __typename ...egdsButton } showActionProgress }  fragment AffiliatesInteractionAnalyticEventFragment on AffiliatesInteractionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesCloseActionFragment on AffiliatesCloseAction { __typename analytics { __typename ...AffiliatesInteractionAnalyticEventFragment } }  fragment affiliatesDialog on AffiliatesDialog { content { __typename ...affiliatesSpannableText } primaryButton { __typename ...affiliateButton } secondaryButton { __typename ...affiliateButton } title graphic { __typename ...icon } closeAction { __typename ...affiliatesCloseActionFragment } }  fragment egdsAffiliateMaxLengthInputValidation on EGDSMaxLengthInputValidation { errorMessage maxLength }  fragment egdsAffiliateMinLengthInputValidation on EGDSMinLengthInputValidation { errorMessage minLength }  fragment egdsAffiliateRequiredInputValidation on EGDSRequiredInputValidation { errorMessage }  fragment egdsAffiliatesRegexInputValidation on EGDSInputValidation { __typename ...egdsAffiliateMaxLengthInputValidation ...egdsAffiliateMinLengthInputValidation ...egdsAffiliateRequiredInputValidation }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsAffiliateTextInputFieldCollection on EGDSTextInputField { autofill egdsElementId errorMessage instructions label validations { __typename ...egdsAffiliatesRegexInputValidation } leftIcon { __typename ...iconFragment } placeholder readOnly required rightIcon { __typename ...iconFragment } value }  fragment affiliatesTextFieldSelectionAction on AffiliatesTextFieldSelectionAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCollectionTextInputField on AffiliatesTextInputField { handle { __typename ...egdsAffiliateTextInputFieldCollection } selectionAction { __typename ...affiliatesTextFieldSelectionAction } }  fragment egdsAffiliatesTextAreaInputField on EGDSTextAreaInputField { egdsElementId errorMessage instructions label leftIcon { __typename ...icon } minRows maxRows placeholder readOnly required rightIcon { __typename ...icon } value validations { __typename ...egdsAffiliatesRegexInputValidation } }  fragment affiliateTexAreaField on AffiliatesTextAreaField { input { __typename ...egdsAffiliatesTextAreaInputField } selectionAction { analytics { __typename ...affiliatesAnalyticEvent } } }  fragment egdsBasicOption on EGDSBasicOption { label selected value changeAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicSelect on EGDSBasicSelect { egdsElementId disabled errorMessage icon { __typename ...iconFragment } label options { __typename ...egdsBasicOption } readOnly clickAnalytics { __typename ...clientSideAnalytics } }  fragment createCollectionForm on AffiliatesCollectionForm { formTitle nameField { __typename ...affiliatesCollectionTextInputField } descriptionField { __typename ...affiliateTexAreaField } dismissButton { __typename ...affiliateButton } formDescription { inlineContent { text } } saveButton { __typename ...affiliateButton } visibilityField { inputOptions { content { __typename ...egdsBasicOption } icon { __typename ...icon } selectionAction { analytics { __typename ...affiliatesAnalyticEvent } } } input { __typename ...egdsBasicSelect } selectionAction { analytics { __typename ...affiliatesAnalyticEvent } } } }  fragment affiliatesOpenCreatorCollectionsAction on AffiliatesOpenCreatorCollectionsAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesOpenCreatorShopAction on AffiliatesOpenCreatorShopAction { creatorHandle analytics { __typename ...affiliatesAnalyticEvent } }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment affiliatesMessagingCard on AffiliatesMessagingCard { action { __typename ...affiliatesNavigateAction ...affiliatesOpenCreatorCollectionsAction ...affiliatesOpenCreatorShopAction ...affiliatesOutwardLinkAction } card { __typename ...egdsStandardMessagingCard } }  fragment affliateImage on Image { aspectRatio description thumbnailClickAnalytics { eventType linkName referrerId uisPrimeMessages { messageContent schemaName } } url }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment EGDSImageCardFragment on EGDSImageCard { description id image { __typename ...image } subTitle title }  fragment affiliatesCollectionItemForm on AffiliatesCollectionItemForm { dismissButton { __typename ...affiliateButton } saveButton { __typename ...affiliateButton } formTitle name descriptionField { input { __typename ...egdsAffiliatesTextAreaInputField } } image { __typename ...image } }  fragment affiliatesIconText on AffiliatesIconText { graphic { __typename ...icon ...mark } text { __typename ...egdsStylizedTextFragment } }  fragment affiliatesPinCollectionItemToTopAction on AffiliatesPinCollectionItemToTopAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesPreviewCollectionAction on AffiliatesPreviewCollectionAction { __typename collectionId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesSetCollectionVisibilityAction on AffiliatesSetCollectionVisibilityAction { __typename visibilityType analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowCollectionVisibilityInterstitialAction on AffiliatesShowCollectionVisibilityInterstitialAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowConfirmationDialogAction on AffiliatesShowConfirmationDialogAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowCollectionListForSaveAction on AffiliatesShowCollectionListForSaveAction { __typename itemDescription itemName productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesSelectVideoAction on AffiliatesSelectVideoAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesMenuItemAction on AffiliatesMenuItemAction { __typename ...affiliatesPinCollectionItemToTopAction ...affiliatesPreviewCollectionAction ...affiliatesSetCollectionVisibilityAction ...affiliatesShowCollectionFormAction ...affiliatesShowCollectionItemFormAction ...affiliatesShowCollectionVisibilityInterstitialAction ...affiliatesShowConfirmationDialogAction ...affiliatesShowCollectionListForSaveAction ...affiliatesCreateLinkAction ...affiliatesViewStatsAction ...affiliatesSelectVideoAction }  fragment affiliatesToolBar on AffiliatesToolbar { actionButtons { __typename ...affiliateButton } dismissButton { __typename ...affiliateButton } title }  fragment affiliatesMenu on AffiliatesMenu { items { text { __typename ...affiliatesIconText } selected action { __typename ...affiliatesMenuItemAction } } selectedIcon { __typename ...icon } title toolbar { __typename ...affiliatesToolBar } }  fragment affiliatesCollectionItem on AffiliatesCollectionItemCard { card { __typename ...EGDSImageCardFragment } confirmDeleteDialog { __typename ...affiliatesDialog } editCollectionItemForm { __typename ...affiliatesCollectionItemForm } itemId menu { __typename ...affiliatesMenu } menuButton { __typename ...affiliateButton } }  fragment affiliatesCollectionDetailsSuccessResponse on AffiliatesCollectionDetailsSuccessResponse { badges { __typename ...affiliatesBadge } collectionId confirmDeleteDialog { __typename ...affiliatesDialog } description { __typename ...affiliatesSpannableText } dismissButton { __typename ...affiliateButton } editCollectionForm { __typename ...createCollectionForm } footer { options { __typename ...affiliatesMessagingCard } title } heroImage { __typename ...affliateImage } impressionAnalytics { __typename ...affiliatesAnalyticEvent } items { __typename ...affiliatesCollectionItem } menu { __typename ...affiliatesMenu } menuIconButton { __typename ...affiliateButton } shareIconButton { __typename ...affiliateButton } title visibilityInterstitial { visibilityTypeToConfirmDialogMap { key value { __typename ...affiliatesDialog } } visibilityTypeMenu { __typename ...affiliatesMenu } } }  fragment affiliatesErrorView on AffiliatesErrorView { heading icon { __typename ...icon } message { __typename ...affiliatesSpannableText } }  fragment affiliatesCollectionDetailsFailureResponse on AffiliatesCollectionDetailsFailureResponse { errorView { __typename ...affiliatesErrorView } impressionAnalytics { __typename ...affiliatesAnalyticEvent } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AffiliateCollectionsDetailQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lic/b$d;", "Lma/y0$a;", "Lic/b$a;", "affiliatesCreatorTooling", "<init>", "(Lic/b$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lic/b$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lic/b$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.b$d, reason: from toString */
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

    public AffiliateCollectionsDetailQuery(@NotNull ContextInput context, @NotNull AffiliatesClientContextInput clientContex, @NotNull AffiliatesCollectionDetailsRequestInput request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientContex, "clientContex");
        Intrinsics.checkNotNullParameter(request, "request");
        this.context = context;
        this.clientContex = clientContex;
        this.request = request;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AffiliatesClientContextInput getClientContex() {
        return this.clientContex;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C36395f.f139703a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final AffiliatesCollectionDetailsRequestInput getRequest() {
        return this.request;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m101188a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliateCollectionsDetailQuery)) {
            return false;
        }
        AffiliateCollectionsDetailQuery affiliateCollectionsDetailQuery = (AffiliateCollectionsDetailQuery) other;
        return Intrinsics.m123810e(this.context, affiliateCollectionsDetailQuery.context) && Intrinsics.m123810e(this.clientContex, affiliateCollectionsDetailQuery.clientContex) && Intrinsics.m123810e(this.request, affiliateCollectionsDetailQuery.request);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.clientContex.hashCode()) * 31) + this.request.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "6a78c90ce95982b12f6c15273757040388f4c03a297f759ca464bcde471a4386";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "AffiliateCollectionsDetailQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C46598b.f187272a.m146833a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C36398g.f139712a.m108812a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AffiliateCollectionsDetailQuery(context=" + this.context + ", clientContex=" + this.clientContex + ", request=" + this.request + ")";
    }
}
