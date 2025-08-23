package kb0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lb0.C43379a;
import lb0.C43381c;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import mb0.TripsUIItemCardContextualContentResponse;
import md0.ContextInput;
import md0.v33;
import ob0.C57244a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_TripItemCardContextualContentQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003')$B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\nJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001c\u0010\nJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010\n¨\u0006*"}, m122960d2 = {"Lkb0/a;", "Lma/y0;", "Lkb0/a$b;", "Lmd0/u40;", "context", "", "itemId", "<init>", "(Lmd0/u40;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb0.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_TripItemCardContextualContentQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f151370d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itemId;

    /* compiled from: SharedUIAndroid_TripItemCardContextualContentQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lkb0/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kb0.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m116574a() {
            return "query SharedUIAndroid_TripItemCardContextualContentQuery($context: ContextInput!, $itemId: String!) { tripItemCardContextualContent(context: $context, itemId: $itemId) { __typename ...tripsUIItemCardContextualContentResponse } }  fragment icon on Icon { id description size token theme title spotLight }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment openEmailAppAction on TripsUIOpenEmailAppAction { analytics { __typename ...clientSideAnalytics } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment tripsUIToast on TripsUIToast { text actionText action { __typename ...uiLinkAction ...openEmailAppAction } analytics { __typename ...clientSideImpressionEventAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIItemCardCopyContextualContentAction on TripsUIItemCardCopyContextualContentAction { copyText toast { __typename ...tripsUIToast } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment tripsUIItemCardCopyContextualContent on TripsUIItemCardCopyContextualContent { button { __typename ...tripsUIButton } buttonAction { __typename ...tripsUIItemCardCopyContextualContentAction } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } icon { __typename ...iconFragment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } primary }  fragment tripsUIItemCardNavigationContextualContent on TripsUIItemCardNavigationContextualContent { icon { __typename ...iconFragment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } linkAction { __typename ...uiLinkAction } primary trailingIcon { __typename ...iconFragment } }  fragment tripsUIPrimaryButton on TripsUIPrimaryButton { __typename ...tripsUIButton }  fragment tripsUICommentsAndVotesRetryPrimer on TripsUICommentsAndVotesRetryPrimer { itemId tripId }  fragment tripsUICommentsAndVotesRetryButton on TripsUICommentsAndVotesRetryButton { button { __typename ...tripsUIPrimaryButton analytics { __typename ...clientSideAnalytics } } primer { __typename ...tripsUICommentsAndVotesRetryPrimer } }  fragment tripsUICommentsAndVotesFailureResponse on TripsUICommentsAndVotesFailureResponse { primary secondaries retryButton { __typename ...tripsUICommentsAndVotesRetryButton } }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment tripsUITertiaryButton on TripsUITertiaryButton { __typename ...tripsUIButton }  fragment imageGallerySheetToolbar on TripsUIImageGallerySheetToolbar { title closeText closeAccessibility closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } gridViewButton { __typename ...tripsUITertiaryButton } listViewButton { __typename ...tripsUITertiaryButton } }  fragment imageGalleryPrimer on TripsUIImageGalleryPrimer { tripId itemId }  fragment tripsUISheetToolbar on TripsUISheetToolbar { title closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsItemCardGallerySheet on TripsUIItemCardMediaGallerySheet { galleryToolbar { __typename ...imageGallerySheetToolbar } initialLayout primer { __typename ...imageGalleryPrimer } toolbar { __typename ...tripsUISheetToolbar } }  fragment tripsUIItemCardMediaGalleryImageAction on TripsUIItemCardMediaGalleryImageAction { clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } sheet { __typename ...tripsItemCardGallerySheet } }  fragment tripsUIItemCardMediaGalleryButton on TripsUIItemCardMediaGalleryButton { analytics { __typename ...clientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } icon { __typename ...icon } identifier sheet { __typename ...tripsItemCardGallerySheet } }  fragment tripsUIItemCardMediaGalleryImage on TripsUIItemCardMediaGalleryImage { action { __typename ...tripsUIItemCardMediaGalleryImageAction } galleryButton { __typename ...tripsUIItemCardMediaGalleryButton } identifier image { __typename ...image } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment tripsUIBadgeText on TripsUIBadgeText { accessibility badge { __typename ...egdsStandardBadge } text }  fragment tripsTruncatedText on TripsUITruncatedText { accessibility truncatedTextGraphic: graphic { __typename ...UIGraphicFragment } text }  fragment enrichedSecondaryGroupText on TripsUIEnrichedSecondaryGroupText { __typename ...egdsGraphicText ...egdsPlainText ...tripsTruncatedText }  fragment enrichedSecondaryGroup on TripsUIEnrichedSecondaryGroup { groupAccessibility: accessibility secondaries { __typename ...enrichedSecondaryGroupText } }  fragment tripsUIEnrichedSecondary on TripsUIEnrichedSecondary { __typename ...egdsGraphicText ...egdsPlainText ...tripsUIBadgeText ...tripsTruncatedText ...enrichedSecondaryGroup }  fragment tripsUICommentsAndVotesSheetItemReplayCard on TripsUICommentsAndVotesSheetItemReplayCard { impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } media { __typename ...image ...tripsUIItemCardMediaGalleryImage } mediaPosition primary secondaries { __typename ...tripsUIEnrichedSecondary } }  fragment tripsUICommentsAndVotesSheetPrimer on TripsUICommentsAndVotesSheetPrimer { defaultTab itemId tripId }  fragment tripsSelectPackagePrimer on TripsUISelectPackagePrimer { sessionId packageOfferId errorToast { __typename ...tripsUIToast } }  fragment tripsUIViewPackageAction on TripsUIViewPackageAction { accessibility analytics { __typename ...clientSideAnalytics } primer { __typename ...tripsSelectPackagePrimer } }  fragment tripsUICommentsAndVotesSheetToolbarButton on TripsUICommentsAndVotesSheetToolbarButton { action { __typename ...tripsUIViewPackageAction ...uiLinkAction } icon { __typename ...icon } label }  fragment tripsUICommentsAndVotesSheetToolbar on TripsUICommentsAndVotesSheetToolbar { button { __typename ...tripsUICommentsAndVotesSheetToolbarButton } toolbar { __typename ...tripsUISheetToolbar } }  fragment tripsUICommentsAndVotesSheet on TripsUICommentsAndVotesSheet { fallback { __typename ...tripsUICommentsAndVotesFailureResponse } itemReplayCard { __typename ...tripsUICommentsAndVotesSheetItemReplayCard } primer { __typename ...tripsUICommentsAndVotesSheetPrimer } toolbar { __typename ...tripsUICommentsAndVotesSheetToolbar } }  fragment tripsUIItemCardCommentContextualContent on TripsUIItemCardCommentContextualContent { analytics { __typename ...clientSideAnalytics } icon { __typename ...iconFragment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } primary secondary trailingIcon { __typename ...iconFragment } sheet { __typename ...tripsUICommentsAndVotesSheet } }  fragment tripsUiLinkAction on TripsUILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIItemCardLinkContextualContent on TripsUIItemCardLinkContextualContent { primary trailingIcon { __typename ...iconFragment } linkAction { __typename ...tripsUiLinkAction } leadingGraphic { __typename ...UIGraphicFragment } clickstreamAnalytics: impressionAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUILinkActionButton on TripsUILinkActionButton { button { __typename ...tripsUIButton } linkAction { __typename ...tripsUiLinkAction } }  fragment tripsUIThirdPartyConsentSheet on TripsUIThirdPartyConsentSheet { toolbar { __typename ...tripsUISheetToolbar } image { url description } primary secondaries redirectInstructions { __typename ...egdsPlainText } footerText footer { __typename ...egdsPlainText } consentButton { __typename ...tripsUILinkActionButton } analytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIThirdPartyConsentContentAction on TripsUIThirdPartyConsentContentAction { accessibility action { __typename ...tripsUIThirdPartyConsentSheet } clickStreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIItemCardThirdPartyConsentContextualContent on TripsUIItemCardThirdPartyConsentContextualContent { clickStreamAnalytics { __typename ...tripsUIClickstreamAnalytics } contentAction { __typename ...tripsUIThirdPartyConsentContentAction } leadingIcon: icon { __typename ...iconFragment } primary trailingIcon { __typename ...iconFragment } }  fragment tripsUIItemCardContextualContentResponse on TripsUIItemCardContextualContentResponse { __typename ...tripsUIItemCardCopyContextualContent ...tripsUIItemCardNavigationContextualContent ...tripsUIItemCardCommentContextualContent ...tripsUIItemCardLinkContextualContent ...tripsUIItemCardThirdPartyConsentContextualContent }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_TripItemCardContextualContentQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lkb0/a$b;", "Lma/y0$a;", "Lkb0/a$c;", "tripItemCardContextualContent", "<init>", "(Lkb0/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lkb0/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkb0/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kb0.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TripItemCardContextualContent tripItemCardContextualContent;

        public Data(TripItemCardContextualContent tripItemCardContextualContent) {
            this.tripItemCardContextualContent = tripItemCardContextualContent;
        }

        /* renamed from: a, reason: from getter */
        public final TripItemCardContextualContent getTripItemCardContextualContent() {
            return this.tripItemCardContextualContent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripItemCardContextualContent, ((Data) other).tripItemCardContextualContent);
        }

        public int hashCode() {
            TripItemCardContextualContent tripItemCardContextualContent = this.tripItemCardContextualContent;
            if (tripItemCardContextualContent == null) {
                return 0;
            }
            return tripItemCardContextualContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripItemCardContextualContent=" + this.tripItemCardContextualContent + ")";
        }
    }

    /* compiled from: SharedUIAndroid_TripItemCardContextualContentQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkb0/a$c;", "", "", "__typename", "Lmb0/h;", "tripsUIItemCardContextualContentResponse", "<init>", "(Ljava/lang/String;Lmb0/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmb0/h;", "()Lmb0/h;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kb0.a$c, reason: from toString */
    public static final /* data */ class TripItemCardContextualContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIItemCardContextualContentResponse tripsUIItemCardContextualContentResponse;

        public TripItemCardContextualContent(@NotNull String __typename, @NotNull TripsUIItemCardContextualContentResponse tripsUIItemCardContextualContentResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIItemCardContextualContentResponse, "tripsUIItemCardContextualContentResponse");
            this.__typename = __typename;
            this.tripsUIItemCardContextualContentResponse = tripsUIItemCardContextualContentResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIItemCardContextualContentResponse getTripsUIItemCardContextualContentResponse() {
            return this.tripsUIItemCardContextualContentResponse;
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
            if (!(other instanceof TripItemCardContextualContent)) {
                return false;
            }
            TripItemCardContextualContent tripItemCardContextualContent = (TripItemCardContextualContent) other;
            return Intrinsics.m123810e(this.__typename, tripItemCardContextualContent.__typename) && Intrinsics.m123810e(this.tripsUIItemCardContextualContentResponse, tripItemCardContextualContent.tripsUIItemCardContextualContentResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIItemCardContextualContentResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripItemCardContextualContent(__typename=" + this.__typename + ", tripsUIItemCardContextualContentResponse=" + this.tripsUIItemCardContextualContentResponse + ")";
        }
    }

    public SharedUIAndroid_TripItemCardContextualContentQuery(@NotNull ContextInput context, @NotNull String itemId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.context = context;
        this.itemId = itemId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C43379a.f173409a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m116574a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_TripItemCardContextualContentQuery)) {
            return false;
        }
        SharedUIAndroid_TripItemCardContextualContentQuery sharedUIAndroid_TripItemCardContextualContentQuery = (SharedUIAndroid_TripItemCardContextualContentQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_TripItemCardContextualContentQuery.context) && Intrinsics.m123810e(this.itemId, sharedUIAndroid_TripItemCardContextualContentQuery.itemId);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.itemId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "4d0f9d1c8214717f18ebf1a741482a5e2598805d2241cba092829b8771071b62";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_TripItemCardContextualContentQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C57244a.f227207a.m178502a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C43381c.f173415a.m136783a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_TripItemCardContextualContentQuery(context=" + this.context + ", itemId=" + this.itemId + ")";
    }
}
