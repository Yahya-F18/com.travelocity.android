package p317ic;

import com.expedia.bookings.androidcommon.uilistitem.UIListItemIds;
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
import mc.C46600d;
import md0.AffiliatesClientContextInput;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p345jc.C36419n;
import p345jc.C36422o;
import p378kc.AffiliateCollectionEmptyResponse;
import p378kc.AffiliateCollectionFailureResponse;
import p378kc.AffiliateCollectionResponse;
import qa.InterfaceC62145g;

/* compiled from: AffiliateCollectionsQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004,%'+B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b%\u0010*¨\u0006-"}, m122960d2 = {"Lic/d;", "Lma/y0;", "Lic/d$d;", "Lmd0/u40;", "context", "Lmd0/s7;", "clientContex", "<init>", "(Lmd0/u40;Lmd0/s7;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/s7;", "()Lmd0/s7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ic.d, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliateCollectionsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f129058d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AffiliatesClientContextInput clientContex;

    /* compiled from: AffiliateCollectionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lic/d$a;", "", "Lic/d$b;", UIListItemIds.DEALS_COLLECTION_CAROUSEL, "<init>", "(Lic/d$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lic/d$b;", "()Lic/d$b;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.d$a, reason: from toString */
    public static final /* data */ class AffiliatesCreatorTooling {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Collections collections;

        public AffiliatesCreatorTooling(@NotNull Collections collections) {
            Intrinsics.checkNotNullParameter(collections, "collections");
            this.collections = collections;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Collections getCollections() {
            return this.collections;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AffiliatesCreatorTooling) && Intrinsics.m123810e(this.collections, ((AffiliatesCreatorTooling) other).collections);
        }

        public int hashCode() {
            return this.collections.hashCode();
        }

        @NotNull
        public String toString() {
            return "AffiliatesCreatorTooling(collections=" + this.collections + ")";
        }
    }

    /* compiled from: AffiliateCollectionsQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0018\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Lic/d$b;", "", "", "__typename", "Lkc/x;", "affiliateCollectionResponse", "Lkc/t;", "affiliateCollectionFailureResponse", "Lkc/j;", "affiliateCollectionEmptyResponse", "<init>", "(Ljava/lang/String;Lkc/x;Lkc/t;Lkc/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lkc/x;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkc/x;", "Lkc/t;", "()Lkc/t;", "Lkc/j;", "()Lkc/j;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.d$b, reason: from toString */
    public static final /* data */ class Collections {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AffiliateCollectionResponse affiliateCollectionResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final AffiliateCollectionFailureResponse affiliateCollectionFailureResponse;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final AffiliateCollectionEmptyResponse affiliateCollectionEmptyResponse;

        public Collections(@NotNull String __typename, AffiliateCollectionResponse affiliateCollectionResponse, AffiliateCollectionFailureResponse affiliateCollectionFailureResponse, AffiliateCollectionEmptyResponse affiliateCollectionEmptyResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.affiliateCollectionResponse = affiliateCollectionResponse;
            this.affiliateCollectionFailureResponse = affiliateCollectionFailureResponse;
            this.affiliateCollectionEmptyResponse = affiliateCollectionEmptyResponse;
        }

        /* renamed from: a, reason: from getter */
        public final AffiliateCollectionEmptyResponse getAffiliateCollectionEmptyResponse() {
            return this.affiliateCollectionEmptyResponse;
        }

        /* renamed from: b, reason: from getter */
        public final AffiliateCollectionFailureResponse getAffiliateCollectionFailureResponse() {
            return this.affiliateCollectionFailureResponse;
        }

        /* renamed from: c, reason: from getter */
        public final AffiliateCollectionResponse getAffiliateCollectionResponse() {
            return this.affiliateCollectionResponse;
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
            if (!(other instanceof Collections)) {
                return false;
            }
            Collections collections = (Collections) other;
            return Intrinsics.m123810e(this.__typename, collections.__typename) && Intrinsics.m123810e(this.affiliateCollectionResponse, collections.affiliateCollectionResponse) && Intrinsics.m123810e(this.affiliateCollectionFailureResponse, collections.affiliateCollectionFailureResponse) && Intrinsics.m123810e(this.affiliateCollectionEmptyResponse, collections.affiliateCollectionEmptyResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            AffiliateCollectionResponse affiliateCollectionResponse = this.affiliateCollectionResponse;
            int iHashCode2 = (iHashCode + (affiliateCollectionResponse == null ? 0 : affiliateCollectionResponse.hashCode())) * 31;
            AffiliateCollectionFailureResponse affiliateCollectionFailureResponse = this.affiliateCollectionFailureResponse;
            int iHashCode3 = (iHashCode2 + (affiliateCollectionFailureResponse == null ? 0 : affiliateCollectionFailureResponse.hashCode())) * 31;
            AffiliateCollectionEmptyResponse affiliateCollectionEmptyResponse = this.affiliateCollectionEmptyResponse;
            return iHashCode3 + (affiliateCollectionEmptyResponse != null ? affiliateCollectionEmptyResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Collections(__typename=" + this.__typename + ", affiliateCollectionResponse=" + this.affiliateCollectionResponse + ", affiliateCollectionFailureResponse=" + this.affiliateCollectionFailureResponse + ", affiliateCollectionEmptyResponse=" + this.affiliateCollectionEmptyResponse + ")";
        }
    }

    /* compiled from: AffiliateCollectionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lic/d$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.d$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m101206a() {
            return "query AffiliateCollections($context: ContextInput!, $clientContex: AffiliatesClientContextInput!) { affiliatesCreatorTooling(context: $context) { collections(clientContext: $clientContex) { __typename ...AffiliateCollectionResponse ...AffiliateCollectionFailureResponse ...AffiliateCollectionEmptyResponse } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment egdsImageCard on EGDSImageCard { description id image { __typename ...image } subTitle title }  fragment affiliatesInteractionAnalyticEvent on AffiliatesInteractionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesImpressionAnalyticEvent on AffiliatesImpressionAnalyticEvent { eventName eventVersion payload }  fragment affiliatesBackAction on AffiliatesBackAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCancelAction on AffiliatesCancelAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCloseAction on AffiliatesCloseAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsElement on EGDSElement { egdsElementId }  fragment affiliatesCloseToolbarAction on AffiliatesCloseToolbarAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } unexpectedErrorMessage { __typename ...egdsElement } }  fragment affiliatesCopyLinkAction on AffiliatesCopyLinkAction { url toast { text egdsElementId button { primary disabled egdsElementId accessibility icon { description id title token theme } analytics { __typename ...clientSideAnalytics } } } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCreateLinkAction on AffiliatesCreateLinkAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCreateTagSaveAction on AffiliatesCreateTagSaveAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesDownloadImageAction on AffiliatesDownloadImageAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesLinkAccountAction on AffiliatesLinkAccountAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesNavigateAction on AffiliatesNavigateAction { destination analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenCloseToolbarDialogAction on AffiliatesOpenCloseToolbarDialogAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesOpenPartnerDetailsAction on AffiliatesOpenPartnerDetailsAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesAnalyticEvent on AffiliatesAnalyticEvent { __typename eventVersion __typename eventName __typename payload }  fragment affiliatesOpenToolboxAction on AffiliatesOpenToolboxAction { analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowDownloadImagesGalleryFormAction on AffiliatesShowDownloadImagesGalleryFormAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowHighlightedReviewsInfoAction on AffiliatesShowHighlightedReviewsInfoAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesSignInFirstAction on AffiliatesSignInFirstAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment affiliatesVanityLinkSaveAction on AffiliatesVanityLinkSaveAction { statusMessage { text { __typename ...egdsStylizedTextFragment } graphic { __typename ...icon ...mark } } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesViewStatsAction on AffiliatesViewStatsAction { unexpectedErrorMessage { __typename ...egdsElement } analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment egdsToast on EGDSToast { text }  fragment affiliatesShareLinkAction on AffiliatesShareLinkAction { toast { __typename ...egdsToast } url analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliateSaveAction on AffiliatesSaveAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionItemDeleteAction on AffiliatesCollectionItemDeleteAction { __typename collectionId itemId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionEditAction on AffiliatesCollectionEditAction { collectionId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionItemEditAction on AffiliatesCollectionItemEditAction { analytics { __typename ...affiliatesAnalyticEvent } collectionId itemId }  fragment affiliatesShowCollectionItemFormAction on AffiliatesShowCollectionItemFormAction { __typename analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCollectionItemLodgingInfo on AffiliatesCollectionItemLodgingInfo { __typename egPropertyId }  fragment affiliatesAddOrRemoveCollectionItemAction on AffiliatesAddOrRemoveCollectionItemAction { __typename itemDescription itemName productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCreateCollectionWithItemAction on AffiliatesCreateCollectionWithItemAction { __typename productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesImpressionAnalyticEvent } itemName itemDescription }  fragment affiliatesCollectionVisibilityEditAction on AffiliatesCollectionVisibilityEditAction { __typename collectionId visibilityType analytics { __typename ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesShowInitiateAddOrRemoveCollectionItemAction on AffiliatesShowInitiateAddOrRemoveCollectionItemAction { productInfo { __typename ...affiliatesCollectionItemLodgingInfo } analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesCollectionDeleteAction on AffiliatesCollectionDeleteAction { collectionId analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesShowCollectionFormAction on AffiliatesShowCollectionFormAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesSaveAction on AffiliatesSaveAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesOpenMenuAction on AffiliatesOpenMenuAction { __typename analytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesButtonAction on AffiliatesButtonAction { __typename ...affiliatesBackAction ...affiliatesCancelAction ...affiliatesCloseAction ...affiliatesCloseToolbarAction ...affiliatesCopyLinkAction ...affiliatesCreateLinkAction ...affiliatesCreateTagSaveAction ...affiliatesDownloadImageAction ...affiliatesLinkAccountAction ...affiliatesNavigateAction ...affiliatesOpenCloseToolbarDialogAction ...affiliatesOpenPartnerDetailsAction ...affiliatesOpenToolboxAction ...affiliatesShowDownloadImagesGalleryFormAction ...affiliatesShowHighlightedReviewsInfoAction ...affiliatesSignInFirstAction ...affiliatesVanityLinkSaveAction ...affiliatesViewStatsAction ...affiliatesShareLinkAction ...affiliateSaveAction ...affiliatesCollectionItemDeleteAction ...affiliatesCollectionEditAction ...affiliatesCollectionItemEditAction ...affiliatesShowCollectionItemFormAction ...affiliatesAddOrRemoveCollectionItemAction ...affiliatesCreateCollectionWithItemAction ...affiliatesCollectionVisibilityEditAction ...affiliatesShowInitiateAddOrRemoveCollectionItemAction ...affiliatesCollectionDeleteAction ...affiliatesShowCollectionFormAction ...affiliatesSaveAction ...affiliatesOpenMenuAction }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment affiliateButton on AffiliatesButton { action { __typename ...affiliatesButtonAction } button { __typename ...egdsButton } showActionProgress }  fragment egdsAffiliateMaxLengthInputValidation on EGDSMaxLengthInputValidation { errorMessage maxLength }  fragment egdsAffiliateMinLengthInputValidation on EGDSMinLengthInputValidation { errorMessage minLength }  fragment egdsAffiliateRequiredInputValidation on EGDSRequiredInputValidation { errorMessage }  fragment egdsAffiliatesRegexInputValidation on EGDSInputValidation { __typename ...egdsAffiliateMaxLengthInputValidation ...egdsAffiliateMinLengthInputValidation ...egdsAffiliateRequiredInputValidation }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment egdsAffiliateTextInputFieldCollection on EGDSTextInputField { autofill egdsElementId errorMessage instructions label validations { __typename ...egdsAffiliatesRegexInputValidation } leftIcon { __typename ...iconFragment } placeholder readOnly required rightIcon { __typename ...iconFragment } value }  fragment affiliatesTextFieldSelectionAction on AffiliatesTextFieldSelectionAction { analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesCollectionTextInputField on AffiliatesTextInputField { handle { __typename ...egdsAffiliateTextInputFieldCollection } selectionAction { __typename ...affiliatesTextFieldSelectionAction } }  fragment egdsAffiliatesTextAreaInputField on EGDSTextAreaInputField { egdsElementId errorMessage instructions label leftIcon { __typename ...icon } minRows maxRows placeholder readOnly required rightIcon { __typename ...icon } value validations { __typename ...egdsAffiliatesRegexInputValidation } }  fragment affiliateTexAreaField on AffiliatesTextAreaField { input { __typename ...egdsAffiliatesTextAreaInputField } selectionAction { analytics { __typename ...affiliatesAnalyticEvent } } }  fragment egdsBasicOption on EGDSBasicOption { label selected value changeAnalytics { __typename ...clientSideAnalytics } }  fragment egdsBasicSelect on EGDSBasicSelect { egdsElementId disabled errorMessage icon { __typename ...iconFragment } label options { __typename ...egdsBasicOption } readOnly clickAnalytics { __typename ...clientSideAnalytics } }  fragment createCollectionForm on AffiliatesCollectionForm { formTitle nameField { __typename ...affiliatesCollectionTextInputField } descriptionField { __typename ...affiliateTexAreaField } dismissButton { __typename ...affiliateButton } formDescription { inlineContent { text } } saveButton { __typename ...affiliateButton } visibilityField { inputOptions { content { __typename ...egdsBasicOption } icon { __typename ...icon } selectionAction { analytics { __typename ...affiliatesAnalyticEvent } } } input { __typename ...egdsBasicSelect } selectionAction { analytics { __typename ...affiliatesAnalyticEvent } } } }  fragment AffiliateCollectionResponse on AffiliatesCollectionsSuccessResponse { title list { card { __typename ...egdsImageCard } collectionHandle shareButton { __typename ...affiliateButton } } dismissButton { __typename ...affiliateButton } createCollectionButton { __typename ...affiliateButton } createCollectionForm { __typename ...createCollectionForm } impressionAnalytics { __typename ...affiliatesAnalyticEvent } }  fragment affiliatesText on AffiliatesText { text }  fragment affiliatesOutwardLinkAction on AffiliatesOutwardLinkAction { url openLinkInExternalView analytics { __typename ...affiliatesInteractionAnalyticEvent ...affiliatesImpressionAnalyticEvent } }  fragment affiliatesInlineLink on AffiliatesInlineLink { text disabled action { __typename ...affiliatesOutwardLinkAction ...affiliatesNavigateAction } trailingIcons { __typename ...icon } }  fragment affiliatesSpannableText on AffiliatesSpannableText { inlineContent { __typename ...affiliatesText ...affiliatesInlineLink } }  fragment affiliatesErrorView on AffiliatesErrorView { heading icon { __typename ...icon } message { __typename ...affiliatesSpannableText } }  fragment AffiliateCollectionFailureResponse on AffiliatesCollectionsFailureResponse { errorView { __typename ...affiliatesErrorView } impressionAnalytics { __typename ...affiliatesAnalyticEvent } }  fragment AffiliateCollectionEmptyResponse on AffiliatesCollectionsEmptySuccessResponse { description { inlineContent { text } } createCollectionForm { __typename ...createCollectionForm } placeholderImage { __typename ...image } title exploreButton { __typename ...affiliateButton } dismissButton { __typename ...affiliateButton } createCollectionButton { __typename ...affiliateButton } impressionAnalytics { __typename ...affiliatesAnalyticEvent } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AffiliateCollectionsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lic/d$d;", "Lma/y0$a;", "Lic/d$a;", "affiliatesCreatorTooling", "<init>", "(Lic/d$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lic/d$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lic/d$a;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ic.d$d, reason: from toString */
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

    public AffiliateCollectionsQuery(@NotNull ContextInput context, @NotNull AffiliatesClientContextInput clientContex) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientContex, "clientContex");
        this.context = context;
        this.clientContex = clientContex;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AffiliatesClientContextInput getClientContex() {
        return this.clientContex;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C36419n.f139761a, false, 1, null);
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
        return INSTANCE.m101206a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliateCollectionsQuery)) {
            return false;
        }
        AffiliateCollectionsQuery affiliateCollectionsQuery = (AffiliateCollectionsQuery) other;
        return Intrinsics.m123810e(this.context, affiliateCollectionsQuery.context) && Intrinsics.m123810e(this.clientContex, affiliateCollectionsQuery.clientContex);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.clientContex.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "066cf8f4ae2d2da8968fc4edc444b0fa038dcc128a27fb4c3f2f5210f9334bee";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "AffiliateCollections";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C46600d.f187282a.m146835a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C36422o.f139770a.m108853a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AffiliateCollectionsQuery(context=" + this.context + ", clientContex=" + this.clientContex + ")";
    }
}
