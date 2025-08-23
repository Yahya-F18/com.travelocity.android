package p699wb;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeMicroMessage;
import ge.EgdsStandardLink;
import ge.EgdsTextWrapper;
import io.ably.lib.transport.Defaults;
import java.io.IOException;
import java.util.List;
import ke.EgdsBasicMap;
import ke.PackageClientsideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.MultiItemSearchContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p706wj.C79553t0;
import p734xb.C81949be;
import p734xb.C82326ue;
import qa.InterfaceC62145g;
import re.IconFragment;
import re.PackageCard;
import re.PackageSearchResultsListingFragment;
import re.PackageSearchUIButton;

/* compiled from: PackageSearchResultsQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0017,-./%01(+23456789:;<=>?B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006@"}, m122960d2 = {"Lwb/t0;", "Lma/y0;", "Lwb/t0$e;", "Lmd0/u40;", "context", "Lmd0/nd2;", "searchContext", "<init>", "(Lmd0/u40;Lmd0/nd2;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/nd2;", "()Lmd0/nd2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "r", "p", "n", "k", "j", "i", "o", "u", "q", Defaults.ABLY_VERSION_PARAM, "l", "t", "s", PhoneLaunchActivity.TAG, "m", "g", "h", "w", "d", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.t0, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class PackageSearchResultsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f325619d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final MultiItemSearchContextInput searchContext;

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lwb/t0$a;", "", "", UisPrimeMicroMessage.JSON_PROPERTY_MESSAGE_CONTENT, UisPrimeMicroMessage.JSON_PROPERTY_SCHEMA_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$a, reason: from toString */
    public static final /* data */ class AdaptExEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String messageContent;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String schemaName;

        public AdaptExEvent(@NotNull String messageContent, @NotNull String schemaName) {
            Intrinsics.checkNotNullParameter(messageContent, "messageContent");
            Intrinsics.checkNotNullParameter(schemaName, "schemaName");
            this.messageContent = messageContent;
            this.schemaName = schemaName;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getMessageContent() {
            return this.messageContent;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSchemaName() {
            return this.schemaName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdaptExEvent)) {
                return false;
            }
            AdaptExEvent adaptExEvent = (AdaptExEvent) other;
            return Intrinsics.m123810e(this.messageContent, adaptExEvent.messageContent) && Intrinsics.m123810e(this.schemaName, adaptExEvent.schemaName);
        }

        public int hashCode() {
            return (this.messageContent.hashCode() * 31) + this.schemaName.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdaptExEvent(messageContent=" + this.messageContent + ", schemaName=" + this.schemaName + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/t0$b;", "", "", "__typename", "Lre/z70;", "packageCard", "<init>", "(Ljava/lang/String;Lre/z70;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/z70;", "()Lre/z70;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$b, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackageCard packageCard;

        public Card(@NotNull String __typename, @NotNull PackageCard packageCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(packageCard, "packageCard");
            this.__typename = __typename;
            this.packageCard = packageCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackageCard getPackageCard() {
            return this.packageCard;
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
            if (!(other instanceof Card)) {
                return false;
            }
            Card card = (Card) other;
            return Intrinsics.m123810e(this.__typename, card.__typename) && Intrinsics.m123810e(this.packageCard, card.packageCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.packageCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Card(__typename=" + this.__typename + ", packageCard=" + this.packageCard + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/t0$c;", "", "", "__typename", "Lke/q2;", "packageClientsideAnalytics", "<init>", "(Ljava/lang/String;Lke/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/q2;", "()Lke/q2;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$c, reason: from toString */
    public static final /* data */ class CloseAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackageClientsideAnalytics packageClientsideAnalytics;

        public CloseAnalytics(@NotNull String __typename, @NotNull PackageClientsideAnalytics packageClientsideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(packageClientsideAnalytics, "packageClientsideAnalytics");
            this.__typename = __typename;
            this.packageClientsideAnalytics = packageClientsideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackageClientsideAnalytics getPackageClientsideAnalytics() {
            return this.packageClientsideAnalytics;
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
            if (!(other instanceof CloseAnalytics)) {
                return false;
            }
            CloseAnalytics closeAnalytics = (CloseAnalytics) other;
            return Intrinsics.m123810e(this.__typename, closeAnalytics.__typename) && Intrinsics.m123810e(this.packageClientsideAnalytics, closeAnalytics.packageClientsideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.packageClientsideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CloseAnalytics(__typename=" + this.__typename + ", packageClientsideAnalytics=" + this.packageClientsideAnalytics + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/t0$d;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$d, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m249250a() {
            return "query packageSearchResults($context: ContextInput!, $searchContext: MultiItemSearchContextInput!) { packageSearchResults(context: $context) { packageSearch(searchContext: $searchContext) { __typename ... on PackageSearchResultsSuccessResponse { adaptExEvents { messageContent schemaName } mapAction { accessibility map { cards { __typename ...packageCard } closeAnalytics { __typename ...packageClientsideAnalytics } map { __typename ...egdsBasicMap } } openAnalytics { __typename ...packageClientsideAnalytics } } disclaimer recommendedPropertiesSelectionInfo { __typename ...egdsStandardLink } packageSearchResults { __typename ...packageSearchResultsListingFragment } searchContext { __typename ... on MultiItemSearchContext { properties { primary { destination { regionName } } } } } } ... on PackageSearchResultsErrorResponse { errorAction { __typename ...PackageSearchUIButton } icon { __typename ...iconFragment } secondaries { __typename ...egdsTextWrapper } heading } } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment packageUIProductDetailFragment on PackageUIProductDetail { __typename ...egdsSpannableText ...egdsPlainText }  fragment packageCardLodgingSectionFragment on PackageCardLodgingSection { productTitle { __typename ...egdsGraphicText } productDetails { __typename ...packageUIProductDetailFragment } }  fragment packageCardFlightSectionFragment on PackageCardFlightSection { productTitle { __typename ...egdsGraphicText } productDetails { __typename ...packageUIProductDetailFragment } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment egdsBadge on EGDSBadge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment packageCardGalleryMediaItem on MishopUIGalleryMediaItem { media { __typename ... on Image { __typename ...image } } }  fragment packageCardGalleryCarouselFragment on MishopUIGalleryCarousel { accessibilityHeadingText media { __typename ...packageCardGalleryMediaItem } nextButtonText previousButtonText }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment egdsActionDialog on EGDSActionDialog { closeAnalytics { __typename ...clientSideAnalytics } footer { buttons { __typename ...egdsButton } } }  fragment packageUIDisclaimerDialog on PackageUIDisclaimerDialog { analytics { __typename ...clientSideAnalytics } dialog { __typename ...egdsActionDialog } graphic { __typename ...icon } text }  fragment packageUIPriceFragment on PackageUIPrice { priceDisplay { price strikethroughPrice { price disclaimer { __typename ...packageUIDisclaimerDialog } } } messageItems { __typename ...egdsPlainText ...egdsStylizedText } accessibility }  fragment packageClientsideAnalytics on ClientSideAnalytics { linkName referrerId eventType urls }  fragment MultiItemShoppingActionFragment on SelectPackageMultiItemShoppingAction { packageOfferId shoppingContext { multiItem { id packageType } } }  fragment packageMerchandizingHeaderSection on PackageUIMerchandisingHeaderSection { badge { __typename ...egdsBadge } text }  fragment packageCard on PackageCard { identifier bundleDetails { __typename ...packageCardLodgingSectionFragment ...packageCardFlightSectionFragment } mediaSection { badge { __typename ...egdsBadge } gallery { __typename ...packageCardGalleryCarouselFragment } } priceSection { __typename ... on PackageCardPriceSection { badge { __typename ...egdsBadge } priceSummary { __typename ...packageUIPriceFragment } } } cardAction { __typename ... on PackageUICardAction { accessibility analytics { __typename ...packageClientsideAnalytics uisPrimeMessages { messageContent schemaName } } action { __typename ...MultiItemShoppingActionFragment } } } impressionAnalytics { __typename ...packageClientsideAnalytics } accessibility headerSection { __typename ...packageMerchandizingHeaderSection } }  fragment coordinates on Coordinates { latitude longitude }  fragment egdsMapFeature on EGDSMapFeature { markerPosition { __typename ...coordinates } markerStatus clientSideAnalytics { __typename ...clientSideAnalytics } description id name onEnterAccessibilityMessage onSelectAccessibilityMessage price qualifiers score type text }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egdsTextWrapper on EGDSText { __typename ...egdsHeading ...egdsGraphicText ...egdsPlainText ...egdsStylizedText ...egdsIconText ...egdsParagraph ...egdsStandardLink ...egdsSpannableText ...egdsInlineLink }  fragment egdsIconRating on EGDSIconRating { rating accessibility icon { __typename ...icon } }  fragment lodgingCardFeaturedMessage on LodgingCardFeaturedMessage { text icon { __typename ...icon } }  fragment adTransparencyButton on AdTransparencyButton { accessibility disabled primary size icon { __typename ...icon } analyticsPayload actionId }  fragment lodgingCardFeaturedElement on LodgingCardFeaturedElement { __typename ... on LodgingCardFeaturedMessage { __typename ...lodgingCardFeaturedMessage } ... on AdTransparencyButton { __typename ...adTransparencyButton } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment uiGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...iconFragment } }  fragment locationInfo on ProductCardLocationInfo { __typename primaryText { __typename ...egdsGraphicText } subText }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment lodgingCardDateSection on LodgingCardDateSection { messages { __typename ...egdsStylizedTextFragment } }  fragment shoppingLink on ShoppingLink { actionId text trailingIcon { __typename ...icon } accessibility clickStreamAnalytics __typename }  fragment lodgingCardGuestRating on LodgingCardPhrase { phraseParts { __typename ...egdsIconRating ...egdsStylizedTextFragment ...egdsPlainText ...shoppingLink ... on ShoppingActionableIcon { __typename icon { __typename ...icon } actionId } } topRatedSentiment: parts { __typename ... on EGDSGraphicText { text graphic { __typename ...icon } accessibility } } actionIds { __typename ... on ShoppingActionTrigger { __typename accessibility actionId triggerType } } }  fragment lodgingCardRating on LodgingCardRating { badge { __typename ...egdsBadge } phrases { __typename ...lodgingCardGuestRating } }  fragment lodgingCardGuestRatingSection on LodgingCardRatingSectionV2 { __typename ... on LodgingCardRating { __typename ...lodgingCardRating } ... on LodgingCardPhrase { __typename ...lodgingCardGuestRating } }  fragment lodgingCardMoreDetailsTrigger on LodgingCardMoreDetailsTrigger { accessibilityLabel analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } label }  fragment lodgingCardChangeUnitDialogAction on LodgingCardChangeUnitDialogAction { dialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { closeText title } } trigger { __typename ...lodgingCardMoreDetailsTrigger } }  fragment lodgingCardChangeUnitSheetAction on LodgingCardChangeUnitSheetAction { sheet { closeAnalytics { __typename ...clientSideAnalytics } closeText } trigger { __typename ...lodgingCardMoreDetailsTrigger } }  fragment egdsDialogToolbar on EGDSDialogToolbar { closeText title }  fragment lodgingCardUnitDetailsDialogAction on LodgingCardUnitDetailsDialog { dialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { __typename ...egdsDialogToolbar } } trigger { __typename ...lodgingCardMoreDetailsTrigger } }  fragment lodgingCardPropertyDetailsDialogAction on LodgingCardPropertyDetailsDialog { dialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { __typename ...egdsDialogToolbar } } trigger { __typename ...lodgingCardMoreDetailsTrigger } }  fragment lodgingCardPropertyDialogAction on LodgingCardDetailsAction { __typename ... on LodgingCardUnitDetailsDialog { __typename ...lodgingCardUnitDetailsDialogAction } ... on LodgingCardPropertyDetailsDialog { __typename ...lodgingCardPropertyDetailsDialogAction } }  fragment highlightMessageSpannableText on EGDSSpannableText { text inlineContent { __typename ... on EGDSStylizedText { __typename ...egdsStylizedTextFragment } } }  fragment highlightGraphicMark on Mark { __typename id description token url { __typename ...httpURI } markSize: size }  fragment highlightMessageSpannableListItem on EGDSSpannableListItem { text { __typename ...highlightMessageSpannableText } graphic { __typename ...highlightGraphicMark } }  fragment lodgingCardProductSummarySection on LodgingCardProductSummarySection { heading { __typename ...egdsHeading } guestRatingSectionV2 { __typename ...lodgingCardGuestRatingSection } amenities { icon { __typename ...icon } text } changeActionDialog { __typename ...lodgingCardChangeUnitDialogAction } changeActionSheet { __typename ...lodgingCardChangeUnitSheetAction } detailsAction { __typename ...lodgingCardPropertyDialogAction } detailsLink { __typename ... on ShoppingLink { accessibility actionId text trailingIcon { __typename ...icon } } } footerMessages { listItems { __typename ... on EGDSTextWithMarkListItem { mark { __typename ...mark } style text } } } vendorLogo { __typename ... on Image { __typename ...image } } highlightMessages { __typename ... on EGDSSpannableList { items { __typename ...highlightMessageSpannableListItem } listType } } topRatedSentimentV2: messages { __typename ... on EGDSGraphicText { text graphic { __typename ...icon } accessibility } } }  fragment lodgingCardLinkAction on LodgingCardLinkAction { link { __typename ...egdsStandardLink } }  fragment adaptexCampaignTrackingDetail on AdaptexCampaignTrackingDetail { banditDisplayed campaignId eventTarget eventType }  fragment lodgingCardShoppingButton on ShoppingButton { accessibility actionId actions { accessibility actionId adaptExSuccessActionTracking { __typename ...adaptexCampaignTrackingDetail } analyticsPayload triggerType } buttonType disabled icon { __typename ...icon } primary }  fragment lodgingCardFooterAction on LodgingCardFooterAction { __typename ... on LodgingCardLinkAction { __typename ...lodgingCardLinkAction } ... on ShoppingButton { __typename ...lodgingCardShoppingButton } }  fragment lodgingMediaItem on LodgingMediaItem { media { __typename ... on Image { __typename ...image thumbnailClickAnalytics { __typename ...clientSideAnalytics } } } mediaFit }  fragment lodgingAdaptExEvent on LodgingAdaptExEvent { banditDisplayed eventTarget eventType payloadId }  fragment lodgingAdaptExAnalyticsEvent on LodgingAdaptExAnalyticsEvent { campaignId clientSideAnalytics { __typename ...uisPrimeClientSideAnalytics } events { __typename ...lodgingAdaptExEvent } }  fragment lodgingGalleryCarousel on LodgingGalleryCarousel { accessibilityHeadingText media { __typename id trackingId ...lodgingMediaItem } intersectionAnalytics { __typename ...uisPrimeClientSideAnalytics } imageClickAnalytics { __typename ...uisPrimeClientSideAnalytics } nextButtonText previousButtonText navClickAnalytics { __typename ...clientSideAnalytics } adaptExAnalyticsAttemptEvents { __typename ...lodgingAdaptExAnalyticsEvent } adaptExAnalyticsSuccessEvents { __typename ...lodgingAdaptExAnalyticsEvent } }  fragment lodgingSaveItem on LodgingSaveItem { initialChecked items { itemId } labels { removeLabel saveLabel } messages { removeMessage saveMessage } }  fragment date on Date { day month year }  fragment dateRange on DateRange { end { __typename ...date } start { __typename ...date } }  fragment tripsSaveActivityAttributes on TripsSaveActivityAttributes { dateRange { __typename ...dateRange } regionId }  fragment propertyRoom on PropertyRoom { childAges numberOfAdults }  fragment tripsSaveStayAttributes on TripsSaveStayAttributes { checkInDate { __typename ...date } checkoutDate { __typename ...date } regionId roomConfiguration { __typename ...propertyRoom } }  fragment flightsJourneyCriteria on FlightsJourneyCriteria { arrivalDate { day month year } departureDate { day month year } destination destinationAirportLocationType origin originAirportLocationType }  fragment flightsSearchPreferences on FlightsSearchPreferences { advancedFilters airline cabinClass }  fragment primaryFlightCriteria on PrimaryFlightCriteria { journeyCriterias { __typename ...flightsJourneyCriteria } searchPreferences { __typename ...flightsSearchPreferences } travelers { age type } tripType }  fragment BooleanValueFragment on BooleanValue { id value }  fragment NumberValueFragment on NumberValue { id value }  fragment DateValueFragment on DateValue { id value { __typename ...date } }  fragment RangeValueFragment on RangeValue { id min max }  fragment SelectedValueFragment on SelectedValue { id value }  fragment ShoppingSearchCriteriaFragment on ShoppingSearchCriteria { booleans { __typename ...BooleanValueFragment } counts { __typename ...NumberValueFragment } dates { __typename ...DateValueFragment } ranges { __typename ...RangeValueFragment } selections { __typename ...SelectedValueFragment } }  fragment flightSearchCriteria on FlightSearchCriteria { primary { __typename ...primaryFlightCriteria } secondary { __typename ...ShoppingSearchCriteriaFragment } }  fragment tripsSaveFlightSearchAttributes on TripsSaveFlightSearchAttributes { searchCriteria { __typename ...flightSearchCriteria } }  fragment dateTimeFragment on DateTime { day hour minute month second year }  fragment carCoordinatesFragment on Coordinates { latitude longitude }  fragment carRentalLocationFragment on CarRentalLocation { airportCode coordinates { __typename ...carCoordinatesFragment } isExactLocationSearch regionId searchTerm }  fragment tripsSaveCarOfferAttributes on TripsSaveCarOfferAttributes { categoryCode fuelAcCode offerToken searchCriteria { dropOffDateTime { __typename ...dateTimeFragment } dropOffLocation { __typename ...carRentalLocationFragment } pickUpDateTime { __typename ...dateTimeFragment } pickUpLocation { __typename ...carRentalLocationFragment } } transmissionDriveCode typeCode vendorCode }  fragment tripsSavePackageAttributes on TripsSavePackageAttributes { packageOfferId sessionId }  fragment tripsSaveItemProperties on TripsSaveItemProperties { accessibility analytics { __typename ...uisPrimeClientSideAnalytics } }  fragment tripsSaveItemHeartView on TripSaveItemHeartView { heartOutlineType }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment uiSecondaryButton on UISecondaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment tripsSaveItemButtonView on TripSaveItemButtonView { button { __typename ...uiPrimaryButton ...uiSecondaryButton } }  fragment TripsCoachmark on TripsCoachmark { body button { __typename ...uiPrimaryButton } dismissEventAnalytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } title }  fragment tripsSaveItem on TripsSaveItem { attributes { __typename ...tripsSaveActivityAttributes ...tripsSaveStayAttributes ...tripsSaveFlightSearchAttributes ...tripsSaveCarOfferAttributes ...tripsSavePackageAttributes } initialChecked itemId remove { __typename ...tripsSaveItemProperties } save { __typename ...tripsSaveItemProperties } source subscriptionAttributes { anchorPrice } viewType { __typename ...tripsSaveItemHeartView ...tripsSaveItemButtonView } coachmark { __typename ...TripsCoachmark } }  fragment adTransparencyTrigger on AdTransparencyTrigger { adTransparencyId adTransparencyButton { __typename ...adTransparencyButton } adTransparencyOverlaySkeleton { title error { description icon { __typename ...icon } button { __typename ...uiPrimaryButton } allowedRetryAttempts exceededAttemptsMessage } } }  fragment clientSideIncludeURLsAnalytics on ClientSideAnalytics { __typename ...clientSideAnalytics urls }  fragment travelAdVideoButton on UIPrimaryButton { accessibility analytics { __typename ...clientSideIncludeURLsAnalytics } primary icon { __typename ...icon } disabled }  fragment travelAdVideo on ExperimentalVideoCustom { actionId description thumbnail { value } url { value } }  fragment travelAdVideoContainer on ExperimentalTravelAdVideoContainer { callToAction { __typename ...travelAdVideoButton } video { __typename ...travelAdVideo } }  fragment lodgingCardMediaSection on LodgingCardMediaSection { badges { primaryBadge { __typename ...egdsStandardBadge } secondaryBadge { __typename ...egdsStandardBadge } } gallery { __typename ...lodgingGalleryCarousel } saveItem { __typename ...lodgingSaveItem } saveTripItem { __typename ...tripsSaveItem } buttons { primaryButton { __typename ...adTransparencyTrigger } } experimentalVideo { __typename ...travelAdVideoContainer } }  fragment displayPrice on DisplayPrice { disclaimer { content title primaryUIButton { __typename ...uiPrimaryButton } } price { formatted accessibilityLabel } role }  fragment lodgingEnrichedMessageActionTrigger on ShoppingActionTrigger { actionId triggerType }  fragment badge on Badge { text theme_temp icon_temp { __typename ...icon } mark { __typename ...mark } }  fragment lodgingEnrichedMessage on LodgingEnrichedMessage { accessibilityLabel actions { __typename ...lodgingEnrichedMessageActionTrigger } icon { __typename ...icon } mark { id description } state value badge { __typename ...badge } }  fragment priceDisplayMessage on PriceDisplayMessage { lineItems { __typename ...displayPrice ...lodgingEnrichedMessage } }  fragment propertyPriceOption on PropertyPriceOption { strikeOut { amount formatted } accessibilityLabel disclaimer { value } priceDisclaimer { content primaryUIButton { accessibility primary } } formattedDisplayPrice displayPrice { formatted } }  fragment lodgingPriceSection on LodgingCardPriceSection { badge { __typename ...egdsStandardBadge } standardBadge { standardBadge { __typename ...egdsStandardBadge } } priceSummary { displayMessagesV2: displayMessages { __typename ...priceDisplayMessage } optionsV2: options { __typename ...propertyPriceOption } priceMessagingV2: priceMessaging { __typename ...lodgingEnrichedMessage } displayMessages { lineItems { __typename ... on DisplayPrice { role price { formatted accessibilityLabel } disclaimer { content primaryUIButton { accessibility primary } } } ... on LodgingEnrichedMessage { value state icon { __typename ...icon } actions { __typename ...lodgingEnrichedMessageActionTrigger } } } } options { displayPrice { formatted } accessibilityLabel priceDisclaimer { content primaryUIButton { accessibility primary } } strikeOut { formatted } } priceMessaging { value } reassuranceMessage { __typename ...lodgingEnrichedMessage } } }  fragment CompareCheckBox on EGDSBasicCheckBox { egdsElementId checkedAnalytics { __typename ...uisPrimeClientSideAnalytics } uncheckedAnalytics { __typename ...uisPrimeClientSideAnalytics } }  fragment lodgingCardCompareSection on LodgingCardCompareSection { compareAction { __typename ...CompareCheckBox } compareAnalytics { __typename ...clientSideIncludeURLsAnalytics } }  fragment ShoppingBasicFunctionParamsPair on ShoppingBasicFunctionParams { key value }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment shoppingProductCardSheet on EGDSSheet { closeAnalytics { linkName referrerId eventType } closeText closeAccessibility sheetType sheetTypes { sheetType viewSize } }  fragment productCardOverLay on ShoppingOverlayContainer { overlayId contentId overlay { __typename ...shoppingProductCardSheet } }  fragment shoppingProductCardSheetListBodySection on ShoppingProductCardSheetListBodySection { items { __typename listItems { __typename style text subText } size } }  fragment cardSheetSectionalShoppingButton on ShoppingButton { __typename buttonActionId: actionId icon { __typename ...icon } primary accessibility }  fragment money on Money { amount currencyInfo { code symbol } formatted }  fragment propertyPrice on PropertyPrice { options { __typename ...propertyPriceOption } lead { __typename ...money } roomNightMessage strikeOut { __typename ...money } displayMessages { __typename ...priceDisplayMessage } multiItemPriceToken strikeOutType total { amount } priceMessaging { __typename ...lodgingEnrichedMessage } reassuranceMessage { __typename ...lodgingEnrichedMessage } }  fragment shoppingProductCardSheetPriceAndButtonFooter on ShoppingProductCardSheetPriceAndButtonFooter { buttonV2 { __typename ...cardSheetSectionalShoppingButton } oldPriceSection { __typename ...propertyPrice } }  fragment productCardSheetListContent on ShoppingProductCardSheetListContent { title subtitle body { __typename ...shoppingProductCardSheetListBodySection } footer { __typename ...shoppingProductCardSheetPriceAndButtonFooter } }  fragment shoppingTab on ShoppingTab { tabId label accessibility contentId clickAnalytics { __typename ...clientSideAnalytics } }  fragment productCardSheetTabularContent on ShoppingProductCardSheetTabularContent { title subtitle cardSheetTabularBody: body { __typename ... on ShoppingTabs { navType selectedTabId tabs { __typename ...shoppingTab } } } footer { __typename ...shoppingProductCardSheetPriceAndButtonFooter } }  fragment egdsNestedLevelOneStandardListItem on EGDSNestedLevelOneStandardListItem { text style }  fragment egdsNestedLevelOneIconListItem on EGDSNestedLevelOneIconListItem { text style icon { __typename ...icon } }  fragment egdsNestedLevelOneList on EGDSNestedLevelOneList { size type items { __typename ...egdsNestedLevelOneStandardListItem ...egdsNestedLevelOneIconListItem } }  fragment egdsTextStandardListItem on EGDSTextStandardListItem { text subText style nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment homeTextLinkListItem on HomeTextLinkListItem { text subText action { __typename ...uiLinkAction } }  fragment egdsTextIconListItem on EGDSTextIconListItem { text style icon { __typename ...icon } nestedLevelOneList { __typename ...egdsNestedLevelOneList } }  fragment egdsTextIconLinkListItem on EGDSTextIconLinkListItem { action { accessibility analytics { __typename ...clientSideAnalytics } resource { __typename ...uri } target } icon { __typename ...icon } text }  fragment egdsUnorderedList on EGDSUnorderedList { size listItems { __typename ...egdsTextStandardListItem ...homeTextLinkListItem ...egdsTextIconListItem ...egdsTextIconLinkListItem } __typename }  fragment egdsBulletedList on EGDSBulletedList { egdsElementId size listItems { __typename ...egdsTextStandardListItem } __typename }  fragment egdsTextIconsList on EGDSTextIconList { listItems { __typename ...egdsTextIconListItem } size __typename }  fragment egdsTextList on EGDSTextList { __typename ...egdsUnorderedList ...egdsBulletedList ...egdsTextIconsList }  fragment productCardSheetTabListContent on ShoppingProductCardSheetTabListContent { content { __typename ... on ShoppingProductCardSheetListBodySection { items { __typename ...egdsTextList } } } }  fragment shoppingDisplayPrice on ShoppingDisplayPrice { clickActionId price { formatted accessibilityLabel } role }  fragment shoppingEnrichedMessage on ShoppingEnrichedMessage { state value }  fragment shoppingPriceDisplayMessage on ShoppingPriceDisplayMessage { lineItems { __typename ...shoppingDisplayPrice ...shoppingEnrichedMessage } }  fragment shoppingProductCardSheetSectionLineItem on ShoppingProductCardSheetSectionLineItem { icons { __typename ...icon } price { __typename ... on ShoppingPrice { displayMessages { __typename ...shoppingPriceDisplayMessage } } } texts { __typename ...egdsStylizedText } }  fragment shoppingProductCardSheetSection on ShoppingProductCardSheetSection { lineItems { __typename ... on ShoppingProductCardSheetSectionLineItem { __typename ...shoppingProductCardSheetSectionLineItem } } }  fragment productCardSheetSectionalContent on ShoppingProductCardSheetSectionalContent { button { __typename ...cardSheetSectionalShoppingButton } header { __typename ...egdsSpannableText } sections { __typename ...shoppingProductCardSheetSection } }  fragment productCardContent on ShoppingProductCardContentContainer { contentId content { __typename ...productCardSheetListContent ...productCardSheetTabularContent ...productCardSheetTabListContent ...productCardSheetSectionalContent ... on ShoppingLoadSharedUI { componentName keyValueParams { key value } } } }  fragment shoppingProductCardFooterSection on ShoppingProductCardFooterSection { contents { items { __typename ...shoppingLink ...egdsStylizedText } } actionId }  fragment lodgingCard on LodgingCard { id callOut { text } featuredHeader { header { text } } cardBackgroundTheme: backgroundTheme cardLink { resource { value } target accessibility analytics { __typename urls ...uisPrimeClientSideAnalytics } } impressionAnalytics { event linkName referrerId url } headingSection { heading messages { __typename ...egdsTextWrapper } productRating { __typename ... on EGDSIconRating { __typename ...egdsIconRating } } featuredMessages { __typename ...lodgingCardFeaturedMessage } featuredElements { __typename ...lodgingCardFeaturedElement } amenities { icon { __typename ...icon } text } perkBadges { text theme accessibility graphic { __typename ...uiGraphicFragment } } missingFilters { __typename ...egdsStylizedText } locationInfo { __typename ...locationInfo } standardBadges { __typename ...egdsStandardBadge } tnlFields { __typename ... on GraphQLPair { key value } } } dateSection { __typename ...lodgingCardDateSection } summarySections { __typename ...lodgingCardProductSummarySection } footerActions { __typename ...lodgingCardFooterAction } mediaSection { __typename ...lodgingCardMediaSection } renderAnalytics { __typename ...clientSideIncludeURLsAnalytics } priceSection { __typename ...lodgingPriceSection } compareSection { __typename ...lodgingCardCompareSection } clickActionId shoppingInvokeFunctionParams { __typename ... on ShoppingProductCardFunctionParametersContainers { paramsId keyValueParams { __typename ...ShoppingBasicFunctionParamsPair } } } shoppingJoinListContainer { actions { __typename ... on ShoppingNavigateToOverlay { accessibility analytics { __typename ...clientSideAnalytics } actionId overlayId } ... on ShoppingNavigateToURI { accessibility analytics { __typename ...clientSideAnalytics } actionId resource { value } target useRelativePath event { __typename ...clickStreamEventFragment } } ... on ShoppingInvokeFunction { accessibility actionId analytics { __typename ...clientSideAnalytics } name paramsId functionType functionParams { __typename ...ShoppingBasicFunctionParamsPair } } ... on ShoppingScrollsToView { actionId analytics { __typename ...clientSideAnalytics } targetRef event { __typename ...clickStreamEventFragment } } } overlays { __typename ...productCardOverLay } } contents { __typename ...productCardContent } adaptexSuccessActionTracking { campaignId eventTarget } footer { __typename ...shoppingProductCardFooterSection } tnlFields { key value } }  fragment lodgingMapMarker on LodgingMapMarker { card { __typename ...lodgingCard } markerStatus markerPosition { __typename ...coordinates } markerIconType markerType lodgingMapMarkerText: text }  fragment egdsDynamicMapConfig on EGDSDynamicMapConfig { accessToken darkThemeMapId mapId egdsMapProvider externalConfigContent }  fragment egdsStaticMapConfig on EGDSStaticMapConfig { accessToken egdsMapProvider positionMode markerUrls { type url } }  fragment egdsBasicMap on EGDSBasicMap { center { __typename ...coordinates } bounds { northeast { __typename ...coordinates } southwest { __typename ...coordinates } } zoom label markers { __typename ... on EGDSMapFeature { __typename ...egdsMapFeature } ... on LodgingMapMarker { __typename ...lodgingMapMarker } } initialViewport config { __typename ...egdsDynamicMapConfig ...egdsStaticMapConfig } centeredBoundsOptions { centeredOn { __typename ...coordinates } coordinates { __typename ...coordinates } } tnlFields { key value } }  fragment egdsTextFragment on EGDSText { __typename text }  fragment IconSearch on Icon { __typename description id size withBackground theme title }  fragment EGDSStandardMessagingCardFragment on EGDSStandardMessagingCard { egdsElementId graphic { __typename ...UIGraphicFragment } heading impressionTracking { __typename ...clientSideAnalytics } links { action { accessibility analytics { linkName referrerId } resource { value } target } standardLinkIcon: icon { __typename ...iconFragment } iconPosition size text } message rightIcon { __typename ...IconSearch } }  fragment packageSearchResultsListingFragment on PackageSearchResultsListing { __typename ... on PackageCard { __typename ...packageCard } ... on EGDSHeading { __typename ...egdsHeading } ... on PackageUIMessagingCard { graphic { __typename ...UIGraphicFragment } primary { __typename ...egdsHeading } secondaries { __typename ...egdsTextFragment } } ... on EGDSStandardMessagingCard { __typename ...EGDSStandardMessagingCardFragment } ... on PackageUIClientIllustrationCard { heading illustration } }  fragment PackageSearchUIButton on PackageUIButton { button { primary } action { __typename ... on UILinkAction { __typename ...uiLinkAction } ... on PackageUIResetFiltersAction { analytics { __typename ...clientSideAnalytics } } ... on PackageUIHomepageAction { analytics { __typename ...clientSideAnalytics } } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/t0$e;", "Lma/y0$a;", "Lwb/t0$r;", "packageSearchResults", "<init>", "(Lwb/t0$r;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/t0$r;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/t0$r;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$e, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackageSearchResults packageSearchResults;

        public Data(@NotNull PackageSearchResults packageSearchResults) {
            Intrinsics.checkNotNullParameter(packageSearchResults, "packageSearchResults");
            this.packageSearchResults = packageSearchResults;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackageSearchResults getPackageSearchResults() {
            return this.packageSearchResults;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.packageSearchResults, ((Data) other).packageSearchResults);
        }

        public int hashCode() {
            return this.packageSearchResults.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(packageSearchResults=" + this.packageSearchResults + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwb/t0$f;", "", "", "regionName", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$f, reason: from toString */
    public static final /* data */ class Destination {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String regionName;

        public Destination(String str) {
            this.regionName = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getRegionName() {
            return this.regionName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Destination) && Intrinsics.m123810e(this.regionName, ((Destination) other).regionName);
        }

        public int hashCode() {
            String str = this.regionName;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "Destination(regionName=" + this.regionName + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/t0$g;", "", "", "__typename", "Lre/ea0;", "packageSearchUIButton", "<init>", "(Ljava/lang/String;Lre/ea0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/ea0;", "()Lre/ea0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$g, reason: from toString */
    public static final /* data */ class ErrorAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackageSearchUIButton packageSearchUIButton;

        public ErrorAction(@NotNull String __typename, @NotNull PackageSearchUIButton packageSearchUIButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(packageSearchUIButton, "packageSearchUIButton");
            this.__typename = __typename;
            this.packageSearchUIButton = packageSearchUIButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackageSearchUIButton getPackageSearchUIButton() {
            return this.packageSearchUIButton;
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
            if (!(other instanceof ErrorAction)) {
                return false;
            }
            ErrorAction errorAction = (ErrorAction) other;
            return Intrinsics.m123810e(this.__typename, errorAction.__typename) && Intrinsics.m123810e(this.packageSearchUIButton, errorAction.packageSearchUIButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.packageSearchUIButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ErrorAction(__typename=" + this.__typename + ", packageSearchUIButton=" + this.packageSearchUIButton + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/t0$h;", "", "", "__typename", "Lre/kx;", "iconFragment", "<init>", "(Ljava/lang/String;Lre/kx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/kx;", "()Lre/kx;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$h, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final IconFragment iconFragment;

        public Icon(@NotNull String __typename, @NotNull IconFragment iconFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(iconFragment, "iconFragment");
            this.__typename = __typename;
            this.iconFragment = iconFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final IconFragment getIconFragment() {
            return this.iconFragment;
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.iconFragment, icon.iconFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.iconFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", iconFragment=" + this.iconFragment + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/t0$i;", "", "", "__typename", "Lke/n0;", "egdsBasicMap", "<init>", "(Ljava/lang/String;Lke/n0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n0;", "()Lke/n0;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$i, reason: from toString */
    public static final /* data */ class Map1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsBasicMap egdsBasicMap;

        public Map1(@NotNull String __typename, @NotNull EgdsBasicMap egdsBasicMap) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsBasicMap, "egdsBasicMap");
            this.__typename = __typename;
            this.egdsBasicMap = egdsBasicMap;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsBasicMap getEgdsBasicMap() {
            return this.egdsBasicMap;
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
            if (!(other instanceof Map1)) {
                return false;
            }
            Map1 map1 = (Map1) other;
            return Intrinsics.m123810e(this.__typename, map1.__typename) && Intrinsics.m123810e(this.egdsBasicMap, map1.egdsBasicMap);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsBasicMap.hashCode();
        }

        @NotNull
        public String toString() {
            return "Map1(__typename=" + this.__typename + ", egdsBasicMap=" + this.egdsBasicMap + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lwb/t0$j;", "", "", "Lwb/t0$b;", "cards", "Lwb/t0$c;", "closeAnalytics", "Lwb/t0$i;", "map", "<init>", "(Ljava/util/List;Lwb/t0$c;Lwb/t0$i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lwb/t0$c;", "()Lwb/t0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/t0$i;", "()Lwb/t0$i;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$j, reason: from toString */
    public static final /* data */ class Map {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Card> cards;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CloseAnalytics closeAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map1 map;

        public Map(@NotNull List<Card> cards, @NotNull CloseAnalytics closeAnalytics, @NotNull Map1 map) {
            Intrinsics.checkNotNullParameter(cards, "cards");
            Intrinsics.checkNotNullParameter(closeAnalytics, "closeAnalytics");
            Intrinsics.checkNotNullParameter(map, "map");
            this.cards = cards;
            this.closeAnalytics = closeAnalytics;
            this.map = map;
        }

        @NotNull
        /* renamed from: a */
        public final List<Card> m249259a() {
            return this.cards;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final CloseAnalytics getCloseAnalytics() {
            return this.closeAnalytics;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Map1 getMap() {
            return this.map;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Map)) {
                return false;
            }
            Map map = (Map) other;
            return Intrinsics.m123810e(this.cards, map.cards) && Intrinsics.m123810e(this.closeAnalytics, map.closeAnalytics) && Intrinsics.m123810e(this.map, map.map);
        }

        public int hashCode() {
            return (((this.cards.hashCode() * 31) + this.closeAnalytics.hashCode()) * 31) + this.map.hashCode();
        }

        @NotNull
        public String toString() {
            return "Map(cards=" + this.cards + ", closeAnalytics=" + this.closeAnalytics + ", map=" + this.map + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/t0$k;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lwb/t0$j;", "map", "Lwb/t0$o;", "openAnalytics", "<init>", "(Ljava/lang/String;Lwb/t0$j;Lwb/t0$o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwb/t0$j;", "()Lwb/t0$j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/t0$o;", "()Lwb/t0$o;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$k, reason: from toString */
    public static final /* data */ class MapAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map map;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final OpenAnalytics openAnalytics;

        public MapAction(String str, @NotNull Map map, @NotNull OpenAnalytics openAnalytics) {
            Intrinsics.checkNotNullParameter(map, "map");
            Intrinsics.checkNotNullParameter(openAnalytics, "openAnalytics");
            this.accessibility = str;
            this.map = map;
            this.openAnalytics = openAnalytics;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Map getMap() {
            return this.map;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final OpenAnalytics getOpenAnalytics() {
            return this.openAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MapAction)) {
                return false;
            }
            MapAction mapAction = (MapAction) other;
            return Intrinsics.m123810e(this.accessibility, mapAction.accessibility) && Intrinsics.m123810e(this.map, mapAction.map) && Intrinsics.m123810e(this.openAnalytics, mapAction.openAnalytics);
        }

        public int hashCode() {
            String str = this.accessibility;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.map.hashCode()) * 31) + this.openAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "MapAction(accessibility=" + this.accessibility + ", map=" + this.map + ", openAnalytics=" + this.openAnalytics + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lwb/t0$l;", "", "", "Lwb/t0$t;", "properties", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$l, reason: from toString */
    public static final /* data */ class OnMultiItemSearchContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Property> properties;

        public OnMultiItemSearchContext(List<Property> list) {
            this.properties = list;
        }

        /* renamed from: a */
        public final List<Property> m249265a() {
            return this.properties;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnMultiItemSearchContext) && Intrinsics.m123810e(this.properties, ((OnMultiItemSearchContext) other).properties);
        }

        public int hashCode() {
            List<Property> list = this.properties;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnMultiItemSearchContext(properties=" + this.properties + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b\u0019\u0010\u000e¨\u0006!"}, m122960d2 = {"Lwb/t0$m;", "", "Lwb/t0$g;", "errorAction", "Lwb/t0$h;", IconElement.JSON_PROPERTY_ICON, "", "Lwb/t0$w;", "secondaries", "", "heading", "<init>", "(Lwb/t0$g;Lwb/t0$h;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/t0$g;", "()Lwb/t0$g;", "b", "Lwb/t0$h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwb/t0$h;", "Ljava/util/List;", "d", "()Ljava/util/List;", "Ljava/lang/String;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$m, reason: from toString */
    public static final /* data */ class OnPackageSearchResultsErrorResponse {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ErrorAction errorAction;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Secondary> secondaries;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String heading;

        public OnPackageSearchResultsErrorResponse(@NotNull ErrorAction errorAction, @NotNull Icon icon, @NotNull List<Secondary> secondaries, @NotNull String heading) {
            Intrinsics.checkNotNullParameter(errorAction, "errorAction");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            Intrinsics.checkNotNullParameter(heading, "heading");
            this.errorAction = errorAction;
            this.icon = icon;
            this.secondaries = secondaries;
            this.heading = heading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ErrorAction getErrorAction() {
            return this.errorAction;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: d */
        public final List<Secondary> m249269d() {
            return this.secondaries;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnPackageSearchResultsErrorResponse)) {
                return false;
            }
            OnPackageSearchResultsErrorResponse onPackageSearchResultsErrorResponse = (OnPackageSearchResultsErrorResponse) other;
            return Intrinsics.m123810e(this.errorAction, onPackageSearchResultsErrorResponse.errorAction) && Intrinsics.m123810e(this.icon, onPackageSearchResultsErrorResponse.icon) && Intrinsics.m123810e(this.secondaries, onPackageSearchResultsErrorResponse.secondaries) && Intrinsics.m123810e(this.heading, onPackageSearchResultsErrorResponse.heading);
        }

        public int hashCode() {
            return (((((this.errorAction.hashCode() * 31) + this.icon.hashCode()) * 31) + this.secondaries.hashCode()) * 31) + this.heading.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPackageSearchResultsErrorResponse(errorAction=" + this.errorAction + ", icon=" + this.icon + ", secondaries=" + this.secondaries + ", heading=" + this.heading + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001d\u0010\u0012R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001b\u001a\u0004\b\"\u0010\u001cR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(¨\u0006)"}, m122960d2 = {"Lwb/t0$n;", "", "", "Lwb/t0$a;", "adaptExEvents", "Lwb/t0$k;", "mapAction", "", "disclaimer", "Lwb/t0$u;", "recommendedPropertiesSelectionInfo", "Lwb/t0$q;", "packageSearchResults", "Lwb/t0$v;", "searchContext", "<init>", "(Ljava/util/List;Lwb/t0$k;Ljava/lang/String;Lwb/t0$u;Ljava/util/List;Lwb/t0$v;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lwb/t0$k;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lwb/t0$k;", "Ljava/lang/String;", "d", "Lwb/t0$u;", "e", "()Lwb/t0$u;", PhoneLaunchActivity.TAG, "Lwb/t0$v;", "()Lwb/t0$v;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$n, reason: from toString */
    public static final /* data */ class OnPackageSearchResultsSuccessResponse {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<AdaptExEvent> adaptExEvents;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final MapAction mapAction;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String disclaimer;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final RecommendedPropertiesSelectionInfo recommendedPropertiesSelectionInfo;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<PackageSearchResult> packageSearchResults;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final SearchContext searchContext;

        public OnPackageSearchResultsSuccessResponse(@NotNull List<AdaptExEvent> adaptExEvents, MapAction mapAction, @NotNull String disclaimer, RecommendedPropertiesSelectionInfo recommendedPropertiesSelectionInfo, @NotNull List<PackageSearchResult> packageSearchResults, @NotNull SearchContext searchContext) {
            Intrinsics.checkNotNullParameter(adaptExEvents, "adaptExEvents");
            Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
            Intrinsics.checkNotNullParameter(packageSearchResults, "packageSearchResults");
            Intrinsics.checkNotNullParameter(searchContext, "searchContext");
            this.adaptExEvents = adaptExEvents;
            this.mapAction = mapAction;
            this.disclaimer = disclaimer;
            this.recommendedPropertiesSelectionInfo = recommendedPropertiesSelectionInfo;
            this.packageSearchResults = packageSearchResults;
            this.searchContext = searchContext;
        }

        @NotNull
        /* renamed from: a */
        public final List<AdaptExEvent> m249270a() {
            return this.adaptExEvents;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getDisclaimer() {
            return this.disclaimer;
        }

        /* renamed from: c, reason: from getter */
        public final MapAction getMapAction() {
            return this.mapAction;
        }

        @NotNull
        /* renamed from: d */
        public final List<PackageSearchResult> m249273d() {
            return this.packageSearchResults;
        }

        /* renamed from: e, reason: from getter */
        public final RecommendedPropertiesSelectionInfo getRecommendedPropertiesSelectionInfo() {
            return this.recommendedPropertiesSelectionInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnPackageSearchResultsSuccessResponse)) {
                return false;
            }
            OnPackageSearchResultsSuccessResponse onPackageSearchResultsSuccessResponse = (OnPackageSearchResultsSuccessResponse) other;
            return Intrinsics.m123810e(this.adaptExEvents, onPackageSearchResultsSuccessResponse.adaptExEvents) && Intrinsics.m123810e(this.mapAction, onPackageSearchResultsSuccessResponse.mapAction) && Intrinsics.m123810e(this.disclaimer, onPackageSearchResultsSuccessResponse.disclaimer) && Intrinsics.m123810e(this.recommendedPropertiesSelectionInfo, onPackageSearchResultsSuccessResponse.recommendedPropertiesSelectionInfo) && Intrinsics.m123810e(this.packageSearchResults, onPackageSearchResultsSuccessResponse.packageSearchResults) && Intrinsics.m123810e(this.searchContext, onPackageSearchResultsSuccessResponse.searchContext);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final SearchContext getSearchContext() {
            return this.searchContext;
        }

        public int hashCode() {
            int iHashCode = this.adaptExEvents.hashCode() * 31;
            MapAction mapAction = this.mapAction;
            int iHashCode2 = (((iHashCode + (mapAction == null ? 0 : mapAction.hashCode())) * 31) + this.disclaimer.hashCode()) * 31;
            RecommendedPropertiesSelectionInfo recommendedPropertiesSelectionInfo = this.recommendedPropertiesSelectionInfo;
            return ((((iHashCode2 + (recommendedPropertiesSelectionInfo != null ? recommendedPropertiesSelectionInfo.hashCode() : 0)) * 31) + this.packageSearchResults.hashCode()) * 31) + this.searchContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnPackageSearchResultsSuccessResponse(adaptExEvents=" + this.adaptExEvents + ", mapAction=" + this.mapAction + ", disclaimer=" + this.disclaimer + ", recommendedPropertiesSelectionInfo=" + this.recommendedPropertiesSelectionInfo + ", packageSearchResults=" + this.packageSearchResults + ", searchContext=" + this.searchContext + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/t0$o;", "", "", "__typename", "Lke/q2;", "packageClientsideAnalytics", "<init>", "(Ljava/lang/String;Lke/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/q2;", "()Lke/q2;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$o, reason: from toString */
    public static final /* data */ class OpenAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackageClientsideAnalytics packageClientsideAnalytics;

        public OpenAnalytics(@NotNull String __typename, @NotNull PackageClientsideAnalytics packageClientsideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(packageClientsideAnalytics, "packageClientsideAnalytics");
            this.__typename = __typename;
            this.packageClientsideAnalytics = packageClientsideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackageClientsideAnalytics getPackageClientsideAnalytics() {
            return this.packageClientsideAnalytics;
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
            if (!(other instanceof OpenAnalytics)) {
                return false;
            }
            OpenAnalytics openAnalytics = (OpenAnalytics) other;
            return Intrinsics.m123810e(this.__typename, openAnalytics.__typename) && Intrinsics.m123810e(this.packageClientsideAnalytics, openAnalytics.packageClientsideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.packageClientsideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "OpenAnalytics(__typename=" + this.__typename + ", packageClientsideAnalytics=" + this.packageClientsideAnalytics + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/t0$p;", "", "", "__typename", "Lwb/t0$n;", "onPackageSearchResultsSuccessResponse", "Lwb/t0$m;", "onPackageSearchResultsErrorResponse", "<init>", "(Ljava/lang/String;Lwb/t0$n;Lwb/t0$m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lwb/t0$n;", "()Lwb/t0$n;", "Lwb/t0$m;", "()Lwb/t0$m;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$p, reason: from toString */
    public static final /* data */ class PackageSearch {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnPackageSearchResultsSuccessResponse onPackageSearchResultsSuccessResponse;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnPackageSearchResultsErrorResponse onPackageSearchResultsErrorResponse;

        public PackageSearch(@NotNull String __typename, OnPackageSearchResultsSuccessResponse onPackageSearchResultsSuccessResponse, OnPackageSearchResultsErrorResponse onPackageSearchResultsErrorResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onPackageSearchResultsSuccessResponse = onPackageSearchResultsSuccessResponse;
            this.onPackageSearchResultsErrorResponse = onPackageSearchResultsErrorResponse;
        }

        /* renamed from: a, reason: from getter */
        public final OnPackageSearchResultsErrorResponse getOnPackageSearchResultsErrorResponse() {
            return this.onPackageSearchResultsErrorResponse;
        }

        /* renamed from: b, reason: from getter */
        public final OnPackageSearchResultsSuccessResponse getOnPackageSearchResultsSuccessResponse() {
            return this.onPackageSearchResultsSuccessResponse;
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
            if (!(other instanceof PackageSearch)) {
                return false;
            }
            PackageSearch packageSearch = (PackageSearch) other;
            return Intrinsics.m123810e(this.__typename, packageSearch.__typename) && Intrinsics.m123810e(this.onPackageSearchResultsSuccessResponse, packageSearch.onPackageSearchResultsSuccessResponse) && Intrinsics.m123810e(this.onPackageSearchResultsErrorResponse, packageSearch.onPackageSearchResultsErrorResponse);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnPackageSearchResultsSuccessResponse onPackageSearchResultsSuccessResponse = this.onPackageSearchResultsSuccessResponse;
            int iHashCode2 = (iHashCode + (onPackageSearchResultsSuccessResponse == null ? 0 : onPackageSearchResultsSuccessResponse.hashCode())) * 31;
            OnPackageSearchResultsErrorResponse onPackageSearchResultsErrorResponse = this.onPackageSearchResultsErrorResponse;
            return iHashCode2 + (onPackageSearchResultsErrorResponse != null ? onPackageSearchResultsErrorResponse.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "PackageSearch(__typename=" + this.__typename + ", onPackageSearchResultsSuccessResponse=" + this.onPackageSearchResultsSuccessResponse + ", onPackageSearchResultsErrorResponse=" + this.onPackageSearchResultsErrorResponse + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/t0$q;", "", "", "__typename", "Lre/u90;", "packageSearchResultsListingFragment", "<init>", "(Ljava/lang/String;Lre/u90;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/u90;", "()Lre/u90;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$q, reason: from toString */
    public static final /* data */ class PackageSearchResult {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackageSearchResultsListingFragment packageSearchResultsListingFragment;

        public PackageSearchResult(@NotNull String __typename, @NotNull PackageSearchResultsListingFragment packageSearchResultsListingFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(packageSearchResultsListingFragment, "packageSearchResultsListingFragment");
            this.__typename = __typename;
            this.packageSearchResultsListingFragment = packageSearchResultsListingFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackageSearchResultsListingFragment getPackageSearchResultsListingFragment() {
            return this.packageSearchResultsListingFragment;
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
            if (!(other instanceof PackageSearchResult)) {
                return false;
            }
            PackageSearchResult packageSearchResult = (PackageSearchResult) other;
            return Intrinsics.m123810e(this.__typename, packageSearchResult.__typename) && Intrinsics.m123810e(this.packageSearchResultsListingFragment, packageSearchResult.packageSearchResultsListingFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.packageSearchResultsListingFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "PackageSearchResult(__typename=" + this.__typename + ", packageSearchResultsListingFragment=" + this.packageSearchResultsListingFragment + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/t0$r;", "", "Lwb/t0$p;", "packageSearch", "<init>", "(Lwb/t0$p;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/t0$p;", "()Lwb/t0$p;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$r, reason: from toString */
    public static final /* data */ class PackageSearchResults {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackageSearch packageSearch;

        public PackageSearchResults(@NotNull PackageSearch packageSearch) {
            Intrinsics.checkNotNullParameter(packageSearch, "packageSearch");
            this.packageSearch = packageSearch;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackageSearch getPackageSearch() {
            return this.packageSearch;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PackageSearchResults) && Intrinsics.m123810e(this.packageSearch, ((PackageSearchResults) other).packageSearch);
        }

        public int hashCode() {
            return this.packageSearch.hashCode();
        }

        @NotNull
        public String toString() {
            return "PackageSearchResults(packageSearch=" + this.packageSearch + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/t0$s;", "", "Lwb/t0$f;", "destination", "<init>", "(Lwb/t0$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/t0$f;", "()Lwb/t0$f;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$s, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Destination destination;

        public Primary(@NotNull Destination destination) {
            Intrinsics.checkNotNullParameter(destination, "destination");
            this.destination = destination;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Destination getDestination() {
            return this.destination;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Primary) && Intrinsics.m123810e(this.destination, ((Primary) other).destination);
        }

        public int hashCode() {
            return this.destination.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary(destination=" + this.destination + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/t0$t;", "", "Lwb/t0$s;", "primary", "<init>", "(Lwb/t0$s;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/t0$s;", "()Lwb/t0$s;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$t, reason: from toString */
    public static final /* data */ class Property {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Primary primary;

        public Property(@NotNull Primary primary) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            this.primary = primary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Primary getPrimary() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Property) && Intrinsics.m123810e(this.primary, ((Property) other).primary);
        }

        public int hashCode() {
            return this.primary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Property(primary=" + this.primary + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/t0$u;", "", "", "__typename", "Lge/x7;", "egdsStandardLink", "<init>", "(Ljava/lang/String;Lge/x7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/x7;", "()Lge/x7;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$u, reason: from toString */
    public static final /* data */ class RecommendedPropertiesSelectionInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsStandardLink egdsStandardLink;

        public RecommendedPropertiesSelectionInfo(@NotNull String __typename, @NotNull EgdsStandardLink egdsStandardLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsStandardLink, "egdsStandardLink");
            this.__typename = __typename;
            this.egdsStandardLink = egdsStandardLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsStandardLink getEgdsStandardLink() {
            return this.egdsStandardLink;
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
            if (!(other instanceof RecommendedPropertiesSelectionInfo)) {
                return false;
            }
            RecommendedPropertiesSelectionInfo recommendedPropertiesSelectionInfo = (RecommendedPropertiesSelectionInfo) other;
            return Intrinsics.m123810e(this.__typename, recommendedPropertiesSelectionInfo.__typename) && Intrinsics.m123810e(this.egdsStandardLink, recommendedPropertiesSelectionInfo.egdsStandardLink);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsStandardLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "RecommendedPropertiesSelectionInfo(__typename=" + this.__typename + ", egdsStandardLink=" + this.egdsStandardLink + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/t0$v;", "", "", "__typename", "Lwb/t0$l;", "onMultiItemSearchContext", "<init>", "(Ljava/lang/String;Lwb/t0$l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwb/t0$l;", "()Lwb/t0$l;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$v, reason: from toString */
    public static final /* data */ class SearchContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnMultiItemSearchContext onMultiItemSearchContext;

        public SearchContext(@NotNull String __typename, @NotNull OnMultiItemSearchContext onMultiItemSearchContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onMultiItemSearchContext, "onMultiItemSearchContext");
            this.__typename = __typename;
            this.onMultiItemSearchContext = onMultiItemSearchContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnMultiItemSearchContext getOnMultiItemSearchContext() {
            return this.onMultiItemSearchContext;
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
            if (!(other instanceof SearchContext)) {
                return false;
            }
            SearchContext searchContext = (SearchContext) other;
            return Intrinsics.m123810e(this.__typename, searchContext.__typename) && Intrinsics.m123810e(this.onMultiItemSearchContext, searchContext.onMultiItemSearchContext);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onMultiItemSearchContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchContext(__typename=" + this.__typename + ", onMultiItemSearchContext=" + this.onMultiItemSearchContext + ")";
        }
    }

    /* compiled from: PackageSearchResultsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/t0$w;", "", "", "__typename", "Lge/sa;", "egdsTextWrapper", "<init>", "(Ljava/lang/String;Lge/sa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/sa;", "()Lge/sa;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.t0$w, reason: from toString */
    public static final /* data */ class Secondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsTextWrapper egdsTextWrapper;

        public Secondary(@NotNull String __typename, @NotNull EgdsTextWrapper egdsTextWrapper) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsTextWrapper, "egdsTextWrapper");
            this.__typename = __typename;
            this.egdsTextWrapper = egdsTextWrapper;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsTextWrapper getEgdsTextWrapper() {
            return this.egdsTextWrapper;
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
            if (!(other instanceof Secondary)) {
                return false;
            }
            Secondary secondary = (Secondary) other;
            return Intrinsics.m123810e(this.__typename, secondary.__typename) && Intrinsics.m123810e(this.egdsTextWrapper, secondary.egdsTextWrapper);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsTextWrapper.hashCode();
        }

        @NotNull
        public String toString() {
            return "Secondary(__typename=" + this.__typename + ", egdsTextWrapper=" + this.egdsTextWrapper + ")";
        }
    }

    public PackageSearchResultsQuery(@NotNull ContextInput context, @NotNull MultiItemSearchContextInput searchContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchContext, "searchContext");
        this.context = context;
        this.searchContext = searchContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C81949be.f338884a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final MultiItemSearchContextInput getSearchContext() {
        return this.searchContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m249250a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackageSearchResultsQuery)) {
            return false;
        }
        PackageSearchResultsQuery packageSearchResultsQuery = (PackageSearchResultsQuery) other;
        return Intrinsics.m123810e(this.context, packageSearchResultsQuery.context) && Intrinsics.m123810e(this.searchContext, packageSearchResultsQuery.searchContext);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.searchContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "5e97a72ee797d105b9af6a6e0aa06c32632877969910cfbd7fb96c989267f746";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "packageSearchResults";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79553t0.f328287a.m250729a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82326ue.f339909a.m260180a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PackageSearchResultsQuery(context=" + this.context + ", searchContext=" + this.searchContext + ")";
    }
}
