package p556qy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.i03;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p588ry.C66751d2;
import p588ry.C66766g2;
import qa.InterfaceC62145g;
import sy.PropertyContentSectionGroup;
import uy.C76803o;

/* compiled from: PropertySpacesQuery.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005,/.&)B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010\f¨\u00060"}, m122960d2 = {"Lqy/o;", "Lma/y0;", "Lqy/o$c;", "Lmd0/u40;", "context", "Lmd0/i03;", "propertyContentType", "", "propertyId", "<init>", "(Lmd0/u40;Lmd0/i03;Ljava/lang/String;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/i03;", "()Lmd0/i03;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "e", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qy.o, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertySpacesQuery implements InterfaceC46510y0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f252883e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final i03 propertyContentType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String propertyId;

    /* compiled from: PropertySpacesQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqy/o$a;", "", "", "__typename", "Lsy/hh;", "propertyContentSectionGroup", "<init>", "(Ljava/lang/String;Lsy/hh;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/hh;", "()Lsy/hh;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.o$a, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyContentSectionGroup propertyContentSectionGroup;

        public Card(@NotNull String __typename, @NotNull PropertyContentSectionGroup propertyContentSectionGroup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyContentSectionGroup, "propertyContentSectionGroup");
            this.__typename = __typename;
            this.propertyContentSectionGroup = propertyContentSectionGroup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyContentSectionGroup getPropertyContentSectionGroup() {
            return this.propertyContentSectionGroup;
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
            return Intrinsics.m123810e(this.__typename, card.__typename) && Intrinsics.m123810e(this.propertyContentSectionGroup, card.propertyContentSectionGroup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyContentSectionGroup.hashCode();
        }

        @NotNull
        public String toString() {
            return "Card(__typename=" + this.__typename + ", propertyContentSectionGroup=" + this.propertyContentSectionGroup + ")";
        }
    }

    /* compiled from: PropertySpacesQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lqy/o$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.o$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m197347a() {
            return "query PropertySpaces($context: ContextInput!, $propertyContentType: PropertyContentType!, $propertyId: String!) { propertySpaces(context: $context, propertyId: $propertyId, propertyContentType: $propertyContentType) { __typename ...propertyContentSectionGroup } detailed: propertySpaces(context: $context, propertyContentType: DETAILED, propertyId: $propertyId) { __typename ...propertyContentSectionGroup } card: propertySpaces(context: $context, propertyContentType: CARD, propertyId: $propertyId) { __typename ...propertyContentSectionGroup } }  fragment icon on Icon { id description size token theme title spotLight }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment badge on Badge { text theme_temp icon_temp { __typename ...icon } mark { __typename ...mark } }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment lodgingHeader on LodgingHeader { icon { __typename ...icon } badge { __typename ...badge } egdsStandardBadge { __typename ...egdsStandardBadge } text subText }  fragment propertyContentSectionHeader on LodgingHeader { text subText icon { __typename ...icon } headerImage { description url } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment propertyContentExpandoButton on LodgingButton { text accessibilityLabel analytics { __typename ...clientSideAnalytics } }  fragment propertyContentExpando on LodgingExpando { expandButton { __typename ...propertyContentExpandoButton } collapseButton { __typename ...propertyContentExpandoButton } items lines }  fragment egdsExpandoPeekFragment on EGDSExpandoPeek { expandedLabel collapsedLabel expanded collapseAnalytics { __typename ...clientSideAnalytics } expandAnalytics { __typename ...clientSideAnalytics } expandedAccessibilityText collapsedAccessibilityText items lines }  fragment propertyContentLodgingLinkMessage on LodgingLinkMessage { icon { __typename ...icon } link { referrerId uri { relativePath value } target clientSideAnalytics { __typename ...clientSideAnalytics } } value accessibilityLabel }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment propertyContentItemImages on PropertyContentItemImages { contents { image { __typename ...image } } }  fragment propertyContentItemMarkup on PropertyContentItemMarkup { content { text markupType } }  fragment propertyContentText on PropertyContentText { primary { value subtexts accessibilityLabel badge { __typename ...badge } icon { __typename ...icon } state egdsMark { __typename ...mark } } secondary { value } }  fragment propertyContentItemText on PropertyContentItemText { content { __typename ...propertyContentText } }  fragment propertyContentItemTexts on PropertyContentItemTexts { contents { __typename ...propertyContentText } }  fragment propertyContentItemGraphics on PropertyContentItemGraphics { graphicsV2 { __typename ... on Icon { id description title token } } }  fragment propertyContentLeadingGraphic on PropertyImage { alt image { description url } onClickAction { __typename ... on PropertyImageDetailDialogAction { scrollPageToRef trigger { accessibility analytics { __typename ...clientSideAnalytics } } } } }  fragment lodgingMediaItem on LodgingMediaItem { media { __typename ... on Image { __typename ...image thumbnailClickAnalytics { __typename ...clientSideAnalytics } } } mediaFit }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment lodgingAdaptExEvent on LodgingAdaptExEvent { banditDisplayed eventTarget eventType payloadId }  fragment lodgingAdaptExAnalyticsEvent on LodgingAdaptExAnalyticsEvent { campaignId clientSideAnalytics { __typename ...uisPrimeClientSideAnalytics } events { __typename ...lodgingAdaptExEvent } }  fragment lodgingGalleryCarousel on LodgingGalleryCarousel { accessibilityHeadingText media { __typename id trackingId ...lodgingMediaItem } intersectionAnalytics { __typename ...uisPrimeClientSideAnalytics } imageClickAnalytics { __typename ...uisPrimeClientSideAnalytics } nextButtonText previousButtonText navClickAnalytics { __typename ...clientSideAnalytics } adaptExAnalyticsAttemptEvents { __typename ...lodgingAdaptExAnalyticsEvent } adaptExAnalyticsSuccessEvents { __typename ...lodgingAdaptExAnalyticsEvent } }  fragment propertyContent on PropertyContent { maxColumns header { __typename ...propertyContentSectionHeader } expando { __typename ...propertyContentExpando } expandoPeek { __typename ...egdsExpandoPeekFragment } items { __typename ...propertyContentLodgingLinkMessage ...propertyContentItemImages ...propertyContentItemMarkup ...propertyContentItemText ...propertyContentItemTexts ...propertyContentItemGraphics } leadingGraphic { __typename ... on PropertyImage { __typename ...propertyContentLeadingGraphic } ... on LodgingGalleryCarousel { __typename ...lodgingGalleryCarousel } } }  fragment egdsDismissAction on EGDSDismissAction { accessibility analytics { __typename ...clientSideAnalytics } label }  fragment illustration on Illustration { url id description egdsElementId }  fragment egdsStandardMessagingCard on EGDSStandardMessagingCard { message heading dismiss { __typename ...egdsDismissAction } graphic { __typename ... on Icon { __typename ...icon } ... on Mark { id description token markUrl: url { __typename ...httpURI } } ... on Illustration { __typename ...illustration } } rightIcon { __typename ...icon } links { text disabled size action { target resource { value } } } buttons { __typename ... on UIPrimaryButton { buttonAction: action { __typename ... on UILinkAction { target buttonLinkResource: resource { value } analytics { __typename ...clientSideAnalytics } } } primary accessibility } } background impressionTracking { __typename ...clientSideAnalytics } themes }  fragment egdsDialogToolbar on EGDSDialogToolbar { closeText title }  fragment egdsFullScreenDialog on EGDSFullScreenDialog { closeAnalytics { __typename ...clientSideAnalytics } toolbar { __typename ...egdsDialogToolbar } }  fragment propertyContentSectionDialog on PropertyContentSectionDialog { trigger { analytics { linkName referrerId } message } content { inlineContent { __typename ... on EGDSText { text } } } dialog { __typename ...egdsFullScreenDialog } }  fragment propertyContentSectionDetailedDialog on PropertyContentSectionDetailedDialog { dialog { __typename ...egdsFullScreenDialog } trigger { analytics { __typename ...clientSideAnalytics } message } }  fragment propertyInfoContentHeader on LodgingHeader { text subText mark { __typename ...mark } }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment reviewSummaryHighlight on ReviewSummaryHighlight { header { __typename ...egdsGraphicText } content }  fragment highlight on Highlights { icon { __typename ...icon } reviewSummaryHighlight { __typename ...reviewSummaryHighlight } clickAnalytics { __typename ...clientSideAnalytics } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsThemeProviderConfig on EGDSThemeProviderConfig { isGradient isThemeBase themeProviderColor }  fragment egdsThemeProvider on EGDSThemeProvider { isColorThemeContainer darkMode { __typename ...egdsThemeProviderConfig } lightMode { __typename ...egdsThemeProviderConfig } }  fragment propertyInfoContentItem on PropertyInfoItem { text state background primary { __typename ...egdsGraphicText } moreInfo icon { __typename ...icon } subItems { listItems { text } } highlights { __typename ...highlight } themeProvider { __typename ...egdsThemeProvider } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsHeading on EGDSHeading { text headingType }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment egdsStylizedTextFragment on EGDSStylizedText { size text theme weight accessibility decorative }  fragment loyaltySpannableText on EGDSSpannableText { inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedTextFragment } text }  fragment propertyInfoContentItems on PropertyInfoContent { infoItems { __typename ...propertyInfoContentItem ...loyaltySpannableText } items { __typename ...propertyInfoContentItem } }  fragment lodgingDialogToolbar on LodgingDialogToolbar { icon { __typename ...icon } title clientSideAnalytics { __typename ...clientSideAnalytics } }  fragment lodgingDialogTriggerMessage on LodgingDialogTriggerMessage { clientSideAnalytics { __typename ...clientSideAnalytics } icon { __typename ...icon } theme value secondaryValue accessibilityLabel }  fragment propertyInfoContent on PropertyInfoContent { __typename header { __typename ...propertyInfoContentHeader } icon { __typename ...icon } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } jumpLink { icon { __typename ...icon } localizedName } ...propertyInfoContentItems adaptExAttemptEvents { __typename ...lodgingAdaptExAnalyticsEvent } seeMoreAction { __typename ... on MoreInfoDialog { dialog { __typename ...lodgingDialogToolbar } trigger { __typename ...lodgingDialogTriggerMessage } } } adaptExSuccessEvents { __typename ...lodgingAdaptExAnalyticsEvent } }  fragment propertyContentSectionListTypeDialog on PropertyContentSectionListTypeDialog { listContent: content { __typename ...propertyInfoContent } dialog { __typename ...egdsFullScreenDialog } trigger { analytics { __typename ...clientSideAnalytics } message } }  fragment lodgingLinkMessage on LodgingLinkMessage { accessibilityLabel value link { clientSideAnalytics { __typename ...clientSideAnalytics } uri { value } } icon { __typename ...icon } }  fragment propertyContentSectionAction on PropertyContentSectionAction { __typename ... on PropertyContentSectionDialog { __typename ...propertyContentSectionDialog } ... on PropertyContentSectionDetailedDialog { __typename ...propertyContentSectionDetailedDialog } ... on PropertyContentSectionListTypeDialog { __typename ...propertyContentSectionListTypeDialog } ... on LodgingLinkMessage { __typename ...lodgingLinkMessage } }  fragment propertyContentSectionGroup on PropertyContentSectionGroup { sectionId sectionName sections { sectionId sectionName header { __typename ...lodgingHeader } bodySubSections { maxColumns header { text subText } elementsV2 { maxColumns elements { __typename ...propertyContent ...egdsStandardMessagingCard } } expando { __typename ...propertyContentExpando } actions { __typename ...propertyContentSectionAction } } expandoBodySubSections: expando { __typename ...propertyContentExpando } expandoPeek { __typename ...egdsExpandoPeekFragment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } action { __typename ...propertyContentSectionAction } } expando { __typename ...propertyContentExpando } expandoPeek { __typename ...egdsExpandoPeekFragment } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } themeProvider { __typename ...egdsThemeProvider } action { __typename ...propertyContentSectionAction } }";
        }

        public Companion() {
        }
    }

    /* compiled from: PropertySpacesQuery.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lqy/o$c;", "Lma/y0$a;", "Lqy/o$e;", "propertySpaces", "Lqy/o$d;", "detailed", "Lqy/o$a;", "card", "<init>", "(Lqy/o$e;Lqy/o$d;Lqy/o$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lqy/o$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lqy/o$e;", "e", "Lqy/o$d;", "b", "()Lqy/o$d;", PhoneLaunchActivity.TAG, "Lqy/o$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lqy/o$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.o$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PropertySpaces propertySpaces;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final Detailed detailed;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final Card card;

        public Data(PropertySpaces propertySpaces, Detailed detailed, Card card) {
            this.propertySpaces = propertySpaces;
            this.detailed = detailed;
            this.card = card;
        }

        /* renamed from: a, reason: from getter */
        public final Card getCard() {
            return this.card;
        }

        /* renamed from: b, reason: from getter */
        public final Detailed getDetailed() {
            return this.detailed;
        }

        /* renamed from: c, reason: from getter */
        public final PropertySpaces getPropertySpaces() {
            return this.propertySpaces;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Intrinsics.m123810e(this.propertySpaces, data.propertySpaces) && Intrinsics.m123810e(this.detailed, data.detailed) && Intrinsics.m123810e(this.card, data.card);
        }

        public int hashCode() {
            PropertySpaces propertySpaces = this.propertySpaces;
            int iHashCode = (propertySpaces == null ? 0 : propertySpaces.hashCode()) * 31;
            Detailed detailed = this.detailed;
            int iHashCode2 = (iHashCode + (detailed == null ? 0 : detailed.hashCode())) * 31;
            Card card = this.card;
            return iHashCode2 + (card != null ? card.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Data(propertySpaces=" + this.propertySpaces + ", detailed=" + this.detailed + ", card=" + this.card + ")";
        }
    }

    /* compiled from: PropertySpacesQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqy/o$d;", "", "", "__typename", "Lsy/hh;", "propertyContentSectionGroup", "<init>", "(Ljava/lang/String;Lsy/hh;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/hh;", "()Lsy/hh;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.o$d, reason: from toString */
    public static final /* data */ class Detailed {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyContentSectionGroup propertyContentSectionGroup;

        public Detailed(@NotNull String __typename, @NotNull PropertyContentSectionGroup propertyContentSectionGroup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyContentSectionGroup, "propertyContentSectionGroup");
            this.__typename = __typename;
            this.propertyContentSectionGroup = propertyContentSectionGroup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyContentSectionGroup getPropertyContentSectionGroup() {
            return this.propertyContentSectionGroup;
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
            if (!(other instanceof Detailed)) {
                return false;
            }
            Detailed detailed = (Detailed) other;
            return Intrinsics.m123810e(this.__typename, detailed.__typename) && Intrinsics.m123810e(this.propertyContentSectionGroup, detailed.propertyContentSectionGroup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyContentSectionGroup.hashCode();
        }

        @NotNull
        public String toString() {
            return "Detailed(__typename=" + this.__typename + ", propertyContentSectionGroup=" + this.propertyContentSectionGroup + ")";
        }
    }

    /* compiled from: PropertySpacesQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqy/o$e;", "", "", "__typename", "Lsy/hh;", "propertyContentSectionGroup", "<init>", "(Ljava/lang/String;Lsy/hh;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/hh;", "()Lsy/hh;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.o$e, reason: from toString */
    public static final /* data */ class PropertySpaces {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyContentSectionGroup propertyContentSectionGroup;

        public PropertySpaces(@NotNull String __typename, @NotNull PropertyContentSectionGroup propertyContentSectionGroup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyContentSectionGroup, "propertyContentSectionGroup");
            this.__typename = __typename;
            this.propertyContentSectionGroup = propertyContentSectionGroup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyContentSectionGroup getPropertyContentSectionGroup() {
            return this.propertyContentSectionGroup;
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
            if (!(other instanceof PropertySpaces)) {
                return false;
            }
            PropertySpaces propertySpaces = (PropertySpaces) other;
            return Intrinsics.m123810e(this.__typename, propertySpaces.__typename) && Intrinsics.m123810e(this.propertyContentSectionGroup, propertySpaces.propertyContentSectionGroup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyContentSectionGroup.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertySpaces(__typename=" + this.__typename + ", propertyContentSectionGroup=" + this.propertyContentSectionGroup + ")";
        }
    }

    public PropertySpacesQuery(@NotNull ContextInput context, @NotNull i03 propertyContentType, @NotNull String propertyId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(propertyContentType, "propertyContentType");
        Intrinsics.checkNotNullParameter(propertyId, "propertyId");
        this.context = context;
        this.propertyContentType = propertyContentType;
        this.propertyId = propertyId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C66751d2.f267441a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final i03 getPropertyContentType() {
        return this.propertyContentType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPropertyId() {
        return this.propertyId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m197347a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertySpacesQuery)) {
            return false;
        }
        PropertySpacesQuery propertySpacesQuery = (PropertySpacesQuery) other;
        return Intrinsics.m123810e(this.context, propertySpacesQuery.context) && this.propertyContentType == propertySpacesQuery.propertyContentType && Intrinsics.m123810e(this.propertyId, propertySpacesQuery.propertyId);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.propertyContentType.hashCode()) * 31) + this.propertyId.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "c37d96024114cb421166836d3ab960787ebe908c90c6364a6c2600dff6fbfc44";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "PropertySpaces";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C76803o.f311616a.m240601a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C66766g2.f267482a.m209434a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "PropertySpacesQuery(context=" + this.context + ", propertyContentType=" + this.propertyContentType + ", propertyId=" + this.propertyId + ")";
    }
}
