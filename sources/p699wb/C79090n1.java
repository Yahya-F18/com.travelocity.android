package p699wb;

import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p618te.VacDynamicCardFragment;
import p618te.VirtualAgentControlInboundMessageGroupFragment;
import p618te.VirtualAgentControlOutboundMessageElementGroupFragment;
import p706wj.C79539n1;
import p734xb.C82092ii;
import qa.InterfaceC62145g;

/* compiled from: VirtualAgentControlAndroidParseQuery.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000  2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004!\"# B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006$"}, m122960d2 = {"Lwb/n1;", "Lma/y0;", "Lwb/n1$c;", "<init>", "()V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "b", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.n1 */
/* loaded from: classes12.dex */
public final class C79090n1 implements InterfaceC46510y0<Data> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* compiled from: VirtualAgentControlAndroidParseQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/n1$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248871a() {
            return "query VirtualAgentControlAndroidParse { virtualAgentControlAndroidParse { component { __typename ...VacDynamicCardFragment ...VirtualAgentControlOutboundMessageElementGroupFragment ...VirtualAgentControlInboundMessageGroupFragment } } }  fragment VacAnalyticsFragment on VirtualAgentControlAnalyticEvent { __typename ... on VirtualAgentControlInteractionAnalyticEvent { eventName eventVersion payload subType } ... on VirtualAgentControlPageViewAnalyticEvent { eventName eventVersion payload } ... on VirtualAgentControlImpressionAnalyticEvent { eventName eventVersion payload } ... on VirtualAgentControlOutcomeAnalyticEvent { eventName eventVersion payload } }  fragment ChatEGDSButtonFragment on EGDSButton { accessibility disabled primary icon { description id title __typename } __typename }  fragment DynamicCardActionFragment on DynamicCardAction { dialog { text { value bold size } close { primary icon { id } } } event { eventId payload } link { value } properties { buttonType disabled } webview { close { __typename ...ChatEGDSButtonFragment } srcDoc url { value } } }  fragment VacIcon on Icon { description size theme id }  fragment DynamicCardContentFragment on DynamicCardContent { text { value bold size theme overflow } icon { __typename ...VacIcon } action { __typename ...DynamicCardActionFragment } badge { __typename text accessibility theme size graphic { __typename ...VacIcon } } __typename }  fragment egdsProgressBar on EGDSProgressBar { __typename accessibilityLabel __typename percent __typename progressDescription __typename title }  fragment DynamicCardCompositionFragment on DynamicCardComposition { rating { badge { __typename accessibility graphic { __typename ...VacIcon } size text theme } icon primary secondary rating } progressBar { progressBar { __typename ...egdsProgressBar } theme } stepIndicator { activeStep steps { primary secondary } } starRatingAndDetails { fractionRating numberReviews rating secondLine } title { heading subHeading } }  fragment DynamicCardGroupFragment on DynamicCardGroup { groupElement { __typename ...DynamicCardContentFragment ...DynamicCardCompositionFragment } inlineJustify separator inlineContent { __typename ...DynamicCardContentFragment } }  fragment VacDynamicCardFragment on DynamicCard { analytics { __typename ...VacAnalyticsFragment } image { url } imagePosition imageOverlays { __typename ... on DynamicCardOverlayToggle { position selected action { __typename ...DynamicCardActionFragment } } ... on DynamicCardOverlayText { title position } } action { __typename ...DynamicCardActionFragment } elements { __typename ...DynamicCardContentFragment ...DynamicCardGroupFragment ...DynamicCardCompositionFragment } footer { __typename ...DynamicCardContentFragment } content { __typename ...DynamicCardGroupFragment } }  fragment VirtualAgentControlFileItemFragment on VirtualAgentControlFileItem { attachmentLink { __typename ... on EGDSStandardLink { text disabled size icon { id } action { useRelativePath resource { __typename ... on URI { value __typename } } accessibility __typename } __typename } } attachmentMetadata { mediaType mediaUrl name uniqueAttachmentId } }  fragment VirtualAgentControlOutboundFileMessageElementFragment on VirtualAgentControlOutboundFileMessage { attachmentList { __typename ...VirtualAgentControlFileItemFragment } status metadata { messageId timeStamp newMessageAccessibilityAnnouncement messageContextAccessibilityLabel __typename } __typename }  fragment VirtualAgentControlOutboundTextMessageElementFragment on VirtualAgentControlOutboundTextMessage { primary status attachmentList { __typename ...VirtualAgentControlFileItemFragment } metadata { messageId newMessageAccessibilityAnnouncement messageContextAccessibilityLabel timeStamp __typename } __typename }  fragment VirtualAgentControlOutboundMessageElementGroupFragment on VirtualAgentControlOutboundMessageElementGroup { messages { __typename ...VirtualAgentControlOutboundFileMessageElementFragment ...VirtualAgentControlOutboundTextMessageElementFragment } status __typename }  fragment VacQuickReplyItem on VirtualAgentControlQuickReplyItem { button { __typename ...ChatEGDSButtonFragment } outboundMessage payload dialog { close { primary icon { id } } text { value } openDialogButton { button { primary icon { id } } sendMessage { attributes { incomingEndChatMessageId travelerEndChat } flags { actionType disableUserInput sourceMessageId } intent messageType payload text umid } analytics { __typename ...VacAnalyticsFragment } } } isSticky isEndChat }  fragment VirtualAgentControlInboundTextMessageFragment on VirtualAgentControlInboundTextMessage { avatar { __typename ... on Avatar { image { __typename ... on Image { url } } size text } } eyebrow metadata { __typename ... on VirtualAgentControlMessageMetadata { newMessageAccessibilityAnnouncement messageContextAccessibilityLabel isActivityIndicatorMessage messageAuthor timeStamp messageId __typename } } stateUpdates { chatInput { chatInputStatus interactionMode } } quickReplies { __typename ...VacQuickReplyItem } primary __typename }  fragment VirtualAgentControlInboundCardMessageFragment on VirtualAgentControlInboundCardMessage { avatar { __typename ... on Avatar { image { __typename ... on Image { url } } size text } } eyebrow metadata { __typename ... on VirtualAgentControlMessageMetadata { newMessageAccessibilityAnnouncement messageContextAccessibilityLabel timeStamp messageId __typename } } stateUpdates { chatInput { chatInputStatus interactionMode } } header primary __typename }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsOverlayButton on EGDSOverlayButton { accessibility action { __typename ...uiLinkAction } analytics { __typename ...clientSideAnalytics } disabled egdsElementId icon { __typename ...icon } primary }  fragment DynamicCardCarouselFragment on DynamicCardCarousel { cards { cardPayload id } carouselId nextButton { __typename ...egdsOverlayButton } prevButton { __typename ...egdsOverlayButton } }  fragment ChatIconFragment on Icon { id description __typename }  fragment ChatEGDSStandardLinkFragment on EGDSStandardLink { text disabled action { resource { value __typename } accessibility target analytics { linkName referrerId __typename } __typename } icon { __typename ...ChatIconFragment } iconPosition __typename }  fragment VirtualAgentControlActionableElementFragment on VirtualAgentControlActionableElement { link { __typename ...ChatEGDSStandardLinkFragment } button { __typename ...ChatEGDSButtonFragment } __typename }  fragment VirtualAgentControlSendMessageActionFragment on VirtualAgentControlSendMessageAction { message payload __typename }  fragment VirtualAgentControlActionableFragment on VirtualAgentControlActionable { element { __typename ...VirtualAgentControlActionableElementFragment } action { __typename ...VirtualAgentControlSendMessageActionFragment ... on VirtualAgentControlRedirectAction { url target __typename } ... on VirtualAgentControlWebviewAction { uri toolbar { primary __typename } __typename } ... on VirtualAgentControlDialogAction { srcDoc toolbar { primary __typename } __typename } } __typename }  fragment VirtualAgentControlHorizontalBreakFragment on VirtualAgentControlHorizontalBreak { __typename label }  fragment ChatEGDSStylizedTextFragment on EGDSStylizedText { text theme weight __typename }  fragment ChatUIGraphicFragment on UIGraphic { __typename ...ChatIconFragment }  fragment ChatEGDSGraphicTextFragment on EGDSGraphicText { graphic { __typename ...ChatUIGraphicFragment } text trailingGraphics { __typename ...ChatUIGraphicFragment } __typename }  fragment ChatEGDSHeadingFragment on EGDSHeading { text headingType __typename }  fragment ChatEGDSPlainTextFragment on EGDSPlainText { text __typename }  fragment ChatEGDSSpannableInlineContentFragment on EGDSSpannableTextItem { __typename ... on EGDSStylizedText { __typename ...ChatEGDSStylizedTextFragment } ... on EGDSGraphicText { __typename ...ChatEGDSGraphicTextFragment } ... on EGDSStandardLink { __typename ...ChatEGDSStandardLinkFragment } ... on EGDSHeading { __typename ...ChatEGDSHeadingFragment } ... on EGDSPlainText { __typename ...ChatEGDSPlainTextFragment } }  fragment ChatEGDSSpannableTextFragment on EGDSSpannableText { text inlineContent { __typename ...ChatEGDSSpannableInlineContentFragment } __typename }  fragment VirtualAgentControlDynamicCardFragment on VirtualAgentControlDynamicCard { cover { url description __typename } elements { __typename ... on VirtualAgentControlActionable { __typename ...VirtualAgentControlActionableFragment } ... on VirtualAgentControlHorizontalBreak { __typename ...VirtualAgentControlHorizontalBreakFragment } ... on EGDSSpannableText { __typename ...ChatEGDSSpannableTextFragment } ... on EGDSStylizedText { __typename ...ChatEGDSStylizedTextFragment } } __typename }  fragment VirtualAgentControlDynamicCardItemFragment on VirtualAgentControlDynamicCardItem { id card { __typename ...VirtualAgentControlDynamicCardFragment } __typename }  fragment VacDynamicCardCarouselFragment on EGDSCarousel { nextButton { __typename ...ChatEGDSButtonFragment } previousButton { __typename ...ChatEGDSButtonFragment } items { __typename ...VirtualAgentControlDynamicCardItemFragment } __typename }  fragment VirtualAgentControlInboundDynamicCardMessageFragment on VirtualAgentControlInboundDynamicCardMessage { avatar { __typename ... on Avatar { image { __typename ... on Image { url } } size text } } eyebrow metadata { __typename ... on VirtualAgentControlMessageMetadata { newMessageAccessibilityAnnouncement messageContextAccessibilityLabel timeStamp messageId __typename } } stateUpdates { chatInput { chatInputStatus interactionMode } } cardCarousel { __typename ...DynamicCardCarouselFragment } cardPayload dynamicCard { __typename ...VirtualAgentControlDynamicCardFragment } carousel { __typename ...VacDynamicCardCarouselFragment } quickReplies { __typename ...VacQuickReplyItem } accessibilityLabel webviewUriAppender __typename }  fragment VirtualAgentControlInboundFileMessageFragment on VirtualAgentControlInboundFileMessage { attachmentList { __typename ... on VirtualAgentControlFileItem { attachmentMetadata { __typename ... on VirtualAgentControlAttachmentData { name mediaType mediaUrl size uniqueAttachmentId __typename } } attachmentLink { __typename ... on EGDSStandardLink { text disabled size icon { id } action { useRelativePath resource { __typename ... on URI { value __typename } } accessibility target __typename } __typename } } } } eyebrow avatar { __typename ... on Avatar { image { __typename ... on Image { url } } size text } } metadata { __typename ... on VirtualAgentControlMessageMetadata { newMessageAccessibilityAnnouncement messageContextAccessibilityLabel timeStamp messageId __typename } } stateUpdates { chatInput { chatInputStatus interactionMode } } __typename }  fragment VirtualAgentControlInboundQuickReplyFragment on VirtualAgentControlInboundQuickReplyMessage { eyebrow metadata { __typename ... on VirtualAgentControlMessageMetadata { newMessageAccessibilityAnnouncement messageContextAccessibilityLabel timeStamp messageId __typename } } stateUpdates { chatInput { chatInputStatus interactionMode } } quickReplies { __typename ...VacQuickReplyItem } __typename }  fragment VirtualAgentControlInboundMessageFragment on VirtualAgentControlInboundMessage { __typename ...VirtualAgentControlInboundTextMessageFragment ...VirtualAgentControlInboundCardMessageFragment ...VirtualAgentControlInboundDynamicCardMessageFragment ...VirtualAgentControlInboundFileMessageFragment ...VirtualAgentControlInboundQuickReplyFragment }  fragment VirtualAgentControlInboundMessageGroupFragment on VirtualAgentControlInboundMessageGroup { eyebrow messages { __typename ...VirtualAgentControlInboundMessageFragment } timeStamp __typename }";
        }

        public Companion() {
        }
    }

    /* compiled from: VirtualAgentControlAndroidParseQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f¨\u0006 "}, m122960d2 = {"Lwb/n1$b;", "", "", "__typename", "Lte/m2;", "vacDynamicCardFragment", "Lte/n9;", "virtualAgentControlOutboundMessageElementGroupFragment", "Lte/d8;", "virtualAgentControlInboundMessageGroupFragment", "<init>", "(Ljava/lang/String;Lte/m2;Lte/n9;Lte/d8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lte/m2;", "()Lte/m2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lte/n9;", "()Lte/n9;", "Lte/d8;", "()Lte/d8;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n1$b, reason: from toString */
    public static final /* data */ class Component {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final VacDynamicCardFragment vacDynamicCardFragment;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final VirtualAgentControlInboundMessageGroupFragment virtualAgentControlInboundMessageGroupFragment;

        public Component(@NotNull String __typename, VacDynamicCardFragment vacDynamicCardFragment, VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment, VirtualAgentControlInboundMessageGroupFragment virtualAgentControlInboundMessageGroupFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.vacDynamicCardFragment = vacDynamicCardFragment;
            this.virtualAgentControlOutboundMessageElementGroupFragment = virtualAgentControlOutboundMessageElementGroupFragment;
            this.virtualAgentControlInboundMessageGroupFragment = virtualAgentControlInboundMessageGroupFragment;
        }

        /* renamed from: a, reason: from getter */
        public final VacDynamicCardFragment getVacDynamicCardFragment() {
            return this.vacDynamicCardFragment;
        }

        /* renamed from: b, reason: from getter */
        public final VirtualAgentControlInboundMessageGroupFragment getVirtualAgentControlInboundMessageGroupFragment() {
            return this.virtualAgentControlInboundMessageGroupFragment;
        }

        /* renamed from: c, reason: from getter */
        public final VirtualAgentControlOutboundMessageElementGroupFragment getVirtualAgentControlOutboundMessageElementGroupFragment() {
            return this.virtualAgentControlOutboundMessageElementGroupFragment;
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
            if (!(other instanceof Component)) {
                return false;
            }
            Component component = (Component) other;
            return Intrinsics.m123810e(this.__typename, component.__typename) && Intrinsics.m123810e(this.vacDynamicCardFragment, component.vacDynamicCardFragment) && Intrinsics.m123810e(this.virtualAgentControlOutboundMessageElementGroupFragment, component.virtualAgentControlOutboundMessageElementGroupFragment) && Intrinsics.m123810e(this.virtualAgentControlInboundMessageGroupFragment, component.virtualAgentControlInboundMessageGroupFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            VacDynamicCardFragment vacDynamicCardFragment = this.vacDynamicCardFragment;
            int iHashCode2 = (iHashCode + (vacDynamicCardFragment == null ? 0 : vacDynamicCardFragment.hashCode())) * 31;
            VirtualAgentControlOutboundMessageElementGroupFragment virtualAgentControlOutboundMessageElementGroupFragment = this.virtualAgentControlOutboundMessageElementGroupFragment;
            int iHashCode3 = (iHashCode2 + (virtualAgentControlOutboundMessageElementGroupFragment == null ? 0 : virtualAgentControlOutboundMessageElementGroupFragment.hashCode())) * 31;
            VirtualAgentControlInboundMessageGroupFragment virtualAgentControlInboundMessageGroupFragment = this.virtualAgentControlInboundMessageGroupFragment;
            return iHashCode3 + (virtualAgentControlInboundMessageGroupFragment != null ? virtualAgentControlInboundMessageGroupFragment.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Component(__typename=" + this.__typename + ", vacDynamicCardFragment=" + this.vacDynamicCardFragment + ", virtualAgentControlOutboundMessageElementGroupFragment=" + this.virtualAgentControlOutboundMessageElementGroupFragment + ", virtualAgentControlInboundMessageGroupFragment=" + this.virtualAgentControlInboundMessageGroupFragment + ")";
        }
    }

    /* compiled from: VirtualAgentControlAndroidParseQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/n1$c;", "Lma/y0$a;", "Lwb/n1$d;", "virtualAgentControlAndroidParse", "<init>", "(Lwb/n1$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/n1$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/n1$d;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n1$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final VirtualAgentControlAndroidParse virtualAgentControlAndroidParse;

        public Data(VirtualAgentControlAndroidParse virtualAgentControlAndroidParse) {
            this.virtualAgentControlAndroidParse = virtualAgentControlAndroidParse;
        }

        /* renamed from: a, reason: from getter */
        public final VirtualAgentControlAndroidParse getVirtualAgentControlAndroidParse() {
            return this.virtualAgentControlAndroidParse;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.virtualAgentControlAndroidParse, ((Data) other).virtualAgentControlAndroidParse);
        }

        public int hashCode() {
            VirtualAgentControlAndroidParse virtualAgentControlAndroidParse = this.virtualAgentControlAndroidParse;
            if (virtualAgentControlAndroidParse == null) {
                return 0;
            }
            return virtualAgentControlAndroidParse.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(virtualAgentControlAndroidParse=" + this.virtualAgentControlAndroidParse + ")";
        }
    }

    /* compiled from: VirtualAgentControlAndroidParseQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lwb/n1$d;", "", "Lwb/n1$b;", CarsTestingTags.CHECKBOX_COMPONENT, "<init>", "(Lwb/n1$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/n1$b;", "()Lwb/n1$b;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n1$d, reason: from toString */
    public static final /* data */ class VirtualAgentControlAndroidParse {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Component component;

        public VirtualAgentControlAndroidParse(Component component) {
            this.component = component;
        }

        /* renamed from: a, reason: from getter */
        public final Component getComponent() {
            return this.component;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof VirtualAgentControlAndroidParse) && Intrinsics.m123810e(this.component, ((VirtualAgentControlAndroidParse) other).component);
        }

        public int hashCode() {
            Component component = this.component;
            if (component == null) {
                return 0;
            }
            return component.hashCode();
        }

        @NotNull
        public String toString() {
            return "VirtualAgentControlAndroidParse(component=" + this.component + ")";
        }
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82092ii.f339271a, false, 1, null);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248871a();
    }

    public boolean equals(Object other) {
        return other != null && other.getClass() == C79090n1.class;
    }

    public int hashCode() {
        return Reflection.m123839c(C79090n1.class).hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "3e5f1c31a786bfccf78788cb075c70fdecd0758386358bd14f4bd646e8633355";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "VirtualAgentControlAndroidParse";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79539n1.f328116a.m250715a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
    }
}
