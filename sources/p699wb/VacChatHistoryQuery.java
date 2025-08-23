package p699wb;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.AuthenticationConfigInput;
import md0.ClientContextInput;
import md0.ContextInput;
import md0.ConversationContextInput;
import md0.f50;
import md0.im2;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p706wj.C79530k1;
import p734xb.C82291sh;
import p734xb.C82386xh;
import qa.InterfaceC62145g;
import re.VirtualAgentControlChatHistoryFragment;

/* compiled from: VacChatHistoryQuery.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0006-7/26*B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b*\u0010,R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b/\u00101\u001a\u0004\b2\u00103R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b2\u00104\u001a\u0004\b-\u00105¨\u00068"}, m122960d2 = {"Lwb/k1;", "Lma/y0;", "Lwb/k1$b;", "Lmd0/km;", "authenticationConfig", "Lmd0/u40;", "context", "Lmd0/x40;", "conversationContext", "Lma/w0;", "Lmd0/x00;", "clientContext", "<init>", "(Lmd0/km;Lmd0/u40;Lmd0/x40;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/km;", "()Lmd0/km;", "b", "Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/u40;", "Lmd0/x40;", "d", "()Lmd0/x40;", "Lma/w0;", "()Lma/w0;", "e", PhoneLaunchActivity.TAG, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.k1, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class VacChatHistoryQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f325079f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AuthenticationConfigInput authenticationConfig;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ConversationContextInput conversationContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ClientContextInput> clientContext;

    /* compiled from: VacChatHistoryQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/k1$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248729a() {
            return "query VacChatHistoryQuery($authenticationConfig: AuthenticationConfigInput!, $context: ContextInput!, $conversationContext: ConversationContextInput!, $clientContext: ClientContextInput) { vacChatContent(authenticationConfig: $authenticationConfig, context: $context, conversationContext: $conversationContext, clientContext: $clientContext) { __typename meta { participants { id participantType cpUserId user { avatarUrl preferredName } participantState __typename } __typename } ...VirtualAgentControlChatHistoryFragment } }  fragment VirtualAgentControlMessageSeparatorFragment on VirtualAgentControlMessageSeparator { primary timestamp __typename style { bold } }  fragment ChatEGDSButtonFragment on EGDSButton { accessibility disabled primary icon { description id title __typename } __typename }  fragment VacAnalyticsFragment on VirtualAgentControlAnalyticEvent { __typename ... on VirtualAgentControlInteractionAnalyticEvent { eventName eventVersion payload subType } ... on VirtualAgentControlPageViewAnalyticEvent { eventName eventVersion payload } ... on VirtualAgentControlImpressionAnalyticEvent { eventName eventVersion payload } ... on VirtualAgentControlOutcomeAnalyticEvent { eventName eventVersion payload } }  fragment VacQuickReplyItem on VirtualAgentControlQuickReplyItem { button { __typename ...ChatEGDSButtonFragment } outboundMessage payload dialog { close { primary icon { id } } text { value } openDialogButton { button { primary icon { id } } sendMessage { attributes { incomingEndChatMessageId travelerEndChat } flags { actionType disableUserInput sourceMessageId } intent messageType payload text umid } analytics { __typename ...VacAnalyticsFragment } } } isSticky isEndChat }  fragment VirtualAgentControlInboundTextMessageFragment on VirtualAgentControlInboundTextMessage { avatar { __typename ... on Avatar { image { __typename ... on Image { url } } size text } } eyebrow metadata { __typename ... on VirtualAgentControlMessageMetadata { newMessageAccessibilityAnnouncement messageContextAccessibilityLabel isActivityIndicatorMessage messageAuthor timeStamp messageId __typename } } stateUpdates { chatInput { chatInputStatus interactionMode } } quickReplies { __typename ...VacQuickReplyItem } primary __typename }  fragment VirtualAgentControlInboundCardMessageFragment on VirtualAgentControlInboundCardMessage { avatar { __typename ... on Avatar { image { __typename ... on Image { url } } size text } } eyebrow metadata { __typename ... on VirtualAgentControlMessageMetadata { newMessageAccessibilityAnnouncement messageContextAccessibilityLabel timeStamp messageId __typename } } stateUpdates { chatInput { chatInputStatus interactionMode } } header primary __typename }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsOverlayButton on EGDSOverlayButton { accessibility action { __typename ...uiLinkAction } analytics { __typename ...clientSideAnalytics } disabled egdsElementId icon { __typename ...icon } primary }  fragment DynamicCardCarouselFragment on DynamicCardCarousel { cards { cardPayload id } carouselId nextButton { __typename ...egdsOverlayButton } prevButton { __typename ...egdsOverlayButton } }  fragment ChatIconFragment on Icon { id description __typename }  fragment ChatEGDSStandardLinkFragment on EGDSStandardLink { text disabled action { resource { value __typename } accessibility target analytics { linkName referrerId __typename } __typename } icon { __typename ...ChatIconFragment } iconPosition __typename }  fragment VirtualAgentControlActionableElementFragment on VirtualAgentControlActionableElement { link { __typename ...ChatEGDSStandardLinkFragment } button { __typename ...ChatEGDSButtonFragment } __typename }  fragment VirtualAgentControlSendMessageActionFragment on VirtualAgentControlSendMessageAction { message payload __typename }  fragment VirtualAgentControlActionableFragment on VirtualAgentControlActionable { element { __typename ...VirtualAgentControlActionableElementFragment } action { __typename ...VirtualAgentControlSendMessageActionFragment ... on VirtualAgentControlRedirectAction { url target __typename } ... on VirtualAgentControlWebviewAction { uri toolbar { primary __typename } __typename } ... on VirtualAgentControlDialogAction { srcDoc toolbar { primary __typename } __typename } } __typename }  fragment VirtualAgentControlHorizontalBreakFragment on VirtualAgentControlHorizontalBreak { __typename label }  fragment ChatEGDSStylizedTextFragment on EGDSStylizedText { text theme weight __typename }  fragment ChatUIGraphicFragment on UIGraphic { __typename ...ChatIconFragment }  fragment ChatEGDSGraphicTextFragment on EGDSGraphicText { graphic { __typename ...ChatUIGraphicFragment } text trailingGraphics { __typename ...ChatUIGraphicFragment } __typename }  fragment ChatEGDSHeadingFragment on EGDSHeading { text headingType __typename }  fragment ChatEGDSPlainTextFragment on EGDSPlainText { text __typename }  fragment ChatEGDSSpannableInlineContentFragment on EGDSSpannableTextItem { __typename ... on EGDSStylizedText { __typename ...ChatEGDSStylizedTextFragment } ... on EGDSGraphicText { __typename ...ChatEGDSGraphicTextFragment } ... on EGDSStandardLink { __typename ...ChatEGDSStandardLinkFragment } ... on EGDSHeading { __typename ...ChatEGDSHeadingFragment } ... on EGDSPlainText { __typename ...ChatEGDSPlainTextFragment } }  fragment ChatEGDSSpannableTextFragment on EGDSSpannableText { text inlineContent { __typename ...ChatEGDSSpannableInlineContentFragment } __typename }  fragment VirtualAgentControlDynamicCardFragment on VirtualAgentControlDynamicCard { cover { url description __typename } elements { __typename ... on VirtualAgentControlActionable { __typename ...VirtualAgentControlActionableFragment } ... on VirtualAgentControlHorizontalBreak { __typename ...VirtualAgentControlHorizontalBreakFragment } ... on EGDSSpannableText { __typename ...ChatEGDSSpannableTextFragment } ... on EGDSStylizedText { __typename ...ChatEGDSStylizedTextFragment } } __typename }  fragment VirtualAgentControlDynamicCardItemFragment on VirtualAgentControlDynamicCardItem { id card { __typename ...VirtualAgentControlDynamicCardFragment } __typename }  fragment VacDynamicCardCarouselFragment on EGDSCarousel { nextButton { __typename ...ChatEGDSButtonFragment } previousButton { __typename ...ChatEGDSButtonFragment } items { __typename ...VirtualAgentControlDynamicCardItemFragment } __typename }  fragment VirtualAgentControlInboundDynamicCardMessageFragment on VirtualAgentControlInboundDynamicCardMessage { avatar { __typename ... on Avatar { image { __typename ... on Image { url } } size text } } eyebrow metadata { __typename ... on VirtualAgentControlMessageMetadata { newMessageAccessibilityAnnouncement messageContextAccessibilityLabel timeStamp messageId __typename } } stateUpdates { chatInput { chatInputStatus interactionMode } } cardCarousel { __typename ...DynamicCardCarouselFragment } cardPayload dynamicCard { __typename ...VirtualAgentControlDynamicCardFragment } carousel { __typename ...VacDynamicCardCarouselFragment } quickReplies { __typename ...VacQuickReplyItem } accessibilityLabel webviewUriAppender __typename }  fragment VirtualAgentControlInboundFileMessageFragment on VirtualAgentControlInboundFileMessage { attachmentList { __typename ... on VirtualAgentControlFileItem { attachmentMetadata { __typename ... on VirtualAgentControlAttachmentData { name mediaType mediaUrl size uniqueAttachmentId __typename } } attachmentLink { __typename ... on EGDSStandardLink { text disabled size icon { id } action { useRelativePath resource { __typename ... on URI { value __typename } } accessibility target __typename } __typename } } } } eyebrow avatar { __typename ... on Avatar { image { __typename ... on Image { url } } size text } } metadata { __typename ... on VirtualAgentControlMessageMetadata { newMessageAccessibilityAnnouncement messageContextAccessibilityLabel timeStamp messageId __typename } } stateUpdates { chatInput { chatInputStatus interactionMode } } __typename }  fragment VirtualAgentControlInboundQuickReplyFragment on VirtualAgentControlInboundQuickReplyMessage { eyebrow metadata { __typename ... on VirtualAgentControlMessageMetadata { newMessageAccessibilityAnnouncement messageContextAccessibilityLabel timeStamp messageId __typename } } stateUpdates { chatInput { chatInputStatus interactionMode } } quickReplies { __typename ...VacQuickReplyItem } __typename }  fragment VirtualAgentControlInboundMessageFragment on VirtualAgentControlInboundMessage { __typename ...VirtualAgentControlInboundTextMessageFragment ...VirtualAgentControlInboundCardMessageFragment ...VirtualAgentControlInboundDynamicCardMessageFragment ...VirtualAgentControlInboundFileMessageFragment ...VirtualAgentControlInboundQuickReplyFragment }  fragment VirtualAgentControlInboundMessageGroupFragment on VirtualAgentControlInboundMessageGroup { eyebrow messages { __typename ...VirtualAgentControlInboundMessageFragment } timeStamp __typename }  fragment VirtualAgentControlFileItemFragment on VirtualAgentControlFileItem { attachmentLink { __typename ... on EGDSStandardLink { text disabled size icon { id } action { useRelativePath resource { __typename ... on URI { value __typename } } accessibility __typename } __typename } } attachmentMetadata { mediaType mediaUrl name uniqueAttachmentId } }  fragment VirtualAgentControlOutboundFileMessageElementFragment on VirtualAgentControlOutboundFileMessage { attachmentList { __typename ...VirtualAgentControlFileItemFragment } status metadata { messageId timeStamp newMessageAccessibilityAnnouncement messageContextAccessibilityLabel __typename } __typename }  fragment VirtualAgentControlOutboundTextMessageElementFragment on VirtualAgentControlOutboundTextMessage { primary status attachmentList { __typename ...VirtualAgentControlFileItemFragment } metadata { messageId newMessageAccessibilityAnnouncement messageContextAccessibilityLabel timeStamp __typename } __typename }  fragment VirtualAgentControlOutboundMessageElementGroupFragment on VirtualAgentControlOutboundMessageElementGroup { messages { __typename ...VirtualAgentControlOutboundFileMessageElementFragment ...VirtualAgentControlOutboundTextMessageElementFragment } status __typename }  fragment egdsHeading on EGDSHeading { text headingType }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment virtualAgentControlMessageLoaderFragment on VirtualAgentControlMessageLoader { conversationHistoryAttributes { __typename ... on GraphQLPair { key value __typename } } loaderText retryIcon { __typename ...icon } retryText { __typename ... on VirtualAgentControlSpannableText { text { __typename ...egdsSpannableText } } } __typename }  fragment VirtualAgentControlChatHistoryFragment on VirtualAgentControlMessages { messages { __typename ...VirtualAgentControlMessageSeparatorFragment ...VirtualAgentControlInboundMessageGroupFragment ...VirtualAgentControlOutboundMessageElementGroupFragment ...virtualAgentControlMessageLoaderFragment } __typename }";
        }

        public Companion() {
        }
    }

    /* compiled from: VacChatHistoryQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/k1$b;", "Lma/y0$a;", "Lwb/k1$f;", "vacChatContent", "<init>", "(Lwb/k1$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/k1$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/k1$f;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k1$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final VacChatContent vacChatContent;

        public Data(VacChatContent vacChatContent) {
            this.vacChatContent = vacChatContent;
        }

        /* renamed from: a, reason: from getter */
        public final VacChatContent getVacChatContent() {
            return this.vacChatContent;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.vacChatContent, ((Data) other).vacChatContent);
        }

        public int hashCode() {
            VacChatContent vacChatContent = this.vacChatContent;
            if (vacChatContent == null) {
                return 0;
            }
            return vacChatContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(vacChatContent=" + this.vacChatContent + ")";
        }
    }

    /* compiled from: VacChatHistoryQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lwb/k1$c;", "", "", "Lwb/k1$d;", "participants", "", "__typename", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k1$c, reason: from toString */
    public static final /* data */ class Meta {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Participant> participants;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public Meta(@NotNull List<Participant> participants, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(participants, "participants");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.participants = participants;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a */
        public final List<Participant> m248731a() {
            return this.participants;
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
            if (!(other instanceof Meta)) {
                return false;
            }
            Meta meta = (Meta) other;
            return Intrinsics.m123810e(this.participants, meta.participants) && Intrinsics.m123810e(this.__typename, meta.__typename);
        }

        public int hashCode() {
            return (this.participants.hashCode() * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "Meta(participants=" + this.participants + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: VacChatHistoryQuery.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\u001d\u0010\"R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u0018\u001a\u0004\b#\u0010\u000f¨\u0006$"}, m122960d2 = {"Lwb/k1$d;", "", "", "id", "Lmd0/f50;", "participantType", "cpUserId", "Lwb/k1$e;", RewardsTrackingProviderFactoryKt.USER, "Lmd0/im2;", "participantState", "__typename", "<init>", "(Ljava/lang/String;Lmd0/f50;Ljava/lang/String;Lwb/k1$e;Lmd0/im2;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/f50;", "d", "()Lmd0/f50;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/k1$e;", "e", "()Lwb/k1$e;", "Lmd0/im2;", "()Lmd0/im2;", PhoneLaunchActivity.TAG, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k1$d, reason: from toString */
    public static final /* data */ class Participant {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final f50 participantType;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String cpUserId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final User user;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final im2 participantState;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public Participant(@NotNull String id4, @NotNull f50 participantType, String str, User user, im2 im2Var, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(participantType, "participantType");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.id = id4;
            this.participantType = participantType;
            this.cpUserId = str;
            this.user = user;
            this.participantState = im2Var;
            this.__typename = __typename;
        }

        /* renamed from: a, reason: from getter */
        public final String getCpUserId() {
            return this.cpUserId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: c, reason: from getter */
        public final im2 getParticipantState() {
            return this.participantState;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final f50 getParticipantType() {
            return this.participantType;
        }

        /* renamed from: e, reason: from getter */
        public final User getUser() {
            return this.user;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Participant)) {
                return false;
            }
            Participant participant = (Participant) other;
            return Intrinsics.m123810e(this.id, participant.id) && this.participantType == participant.participantType && Intrinsics.m123810e(this.cpUserId, participant.cpUserId) && Intrinsics.m123810e(this.user, participant.user) && this.participantState == participant.participantState && Intrinsics.m123810e(this.__typename, participant.__typename);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.participantType.hashCode()) * 31;
            String str = this.cpUserId;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            User user = this.user;
            int iHashCode3 = (iHashCode2 + (user == null ? 0 : user.hashCode())) * 31;
            im2 im2Var = this.participantState;
            return ((iHashCode3 + (im2Var != null ? im2Var.hashCode() : 0)) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "Participant(id=" + this.id + ", participantType=" + this.participantType + ", cpUserId=" + this.cpUserId + ", user=" + this.user + ", participantState=" + this.participantState + ", __typename=" + this.__typename + ")";
        }
    }

    /* compiled from: VacChatHistoryQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lwb/k1$e;", "", "", "avatarUrl", "preferredName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k1$e, reason: from toString */
    public static final /* data */ class User {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String avatarUrl;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String preferredName;

        public User(String str, String str2) {
            this.avatarUrl = str;
            this.preferredName = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getAvatarUrl() {
            return this.avatarUrl;
        }

        /* renamed from: b, reason: from getter */
        public final String getPreferredName() {
            return this.preferredName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof User)) {
                return false;
            }
            User user = (User) other;
            return Intrinsics.m123810e(this.avatarUrl, user.avatarUrl) && Intrinsics.m123810e(this.preferredName, user.preferredName);
        }

        public int hashCode() {
            String str = this.avatarUrl;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.preferredName;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "User(avatarUrl=" + this.avatarUrl + ", preferredName=" + this.preferredName + ")";
        }
    }

    /* compiled from: VacChatHistoryQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/k1$f;", "", "", "__typename", "Lwb/k1$c;", "meta", "Lre/pg0;", "virtualAgentControlChatHistoryFragment", "<init>", "(Ljava/lang/String;Lwb/k1$c;Lre/pg0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lwb/k1$c;", "()Lwb/k1$c;", "Lre/pg0;", "()Lre/pg0;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k1$f, reason: from toString */
    public static final /* data */ class VacChatContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Meta meta;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final VirtualAgentControlChatHistoryFragment virtualAgentControlChatHistoryFragment;

        public VacChatContent(@NotNull String __typename, Meta meta, @NotNull VirtualAgentControlChatHistoryFragment virtualAgentControlChatHistoryFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(virtualAgentControlChatHistoryFragment, "virtualAgentControlChatHistoryFragment");
            this.__typename = __typename;
            this.meta = meta;
            this.virtualAgentControlChatHistoryFragment = virtualAgentControlChatHistoryFragment;
        }

        /* renamed from: a, reason: from getter */
        public final Meta getMeta() {
            return this.meta;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final VirtualAgentControlChatHistoryFragment getVirtualAgentControlChatHistoryFragment() {
            return this.virtualAgentControlChatHistoryFragment;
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
            if (!(other instanceof VacChatContent)) {
                return false;
            }
            VacChatContent vacChatContent = (VacChatContent) other;
            return Intrinsics.m123810e(this.__typename, vacChatContent.__typename) && Intrinsics.m123810e(this.meta, vacChatContent.meta) && Intrinsics.m123810e(this.virtualAgentControlChatHistoryFragment, vacChatContent.virtualAgentControlChatHistoryFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Meta meta = this.meta;
            return ((iHashCode + (meta == null ? 0 : meta.hashCode())) * 31) + this.virtualAgentControlChatHistoryFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "VacChatContent(__typename=" + this.__typename + ", meta=" + this.meta + ", virtualAgentControlChatHistoryFragment=" + this.virtualAgentControlChatHistoryFragment + ")";
        }
    }

    public VacChatHistoryQuery(@NotNull AuthenticationConfigInput authenticationConfig, @NotNull ContextInput context, @NotNull ConversationContextInput conversationContext, @NotNull AbstractC46506w0<ClientContextInput> clientContext) {
        Intrinsics.checkNotNullParameter(authenticationConfig, "authenticationConfig");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationContext, "conversationContext");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        this.authenticationConfig = authenticationConfig;
        this.context = context;
        this.conversationContext = conversationContext;
        this.clientContext = clientContext;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AuthenticationConfigInput getAuthenticationConfig() {
        return this.authenticationConfig;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82291sh.f339814a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<ClientContextInput> m248726b() {
        return this.clientContext;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ConversationContextInput getConversationContext() {
        return this.conversationContext;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248729a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VacChatHistoryQuery)) {
            return false;
        }
        VacChatHistoryQuery vacChatHistoryQuery = (VacChatHistoryQuery) other;
        return Intrinsics.m123810e(this.authenticationConfig, vacChatHistoryQuery.authenticationConfig) && Intrinsics.m123810e(this.context, vacChatHistoryQuery.context) && Intrinsics.m123810e(this.conversationContext, vacChatHistoryQuery.conversationContext) && Intrinsics.m123810e(this.clientContext, vacChatHistoryQuery.clientContext);
    }

    public int hashCode() {
        return (((((this.authenticationConfig.hashCode() * 31) + this.context.hashCode()) * 31) + this.conversationContext.hashCode()) * 31) + this.clientContext.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "e1ae1bc9e7e624be2d8043376bdbbdb41daa4162e735d30beb0d83142d5ddcd3";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "VacChatHistoryQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79530k1.f328051a.m250706a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82386xh.f340077a.m260294a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "VacChatHistoryQuery(authenticationConfig=" + this.authenticationConfig + ", context=" + this.context + ", conversationContext=" + this.conversationContext + ", clientContext=" + this.clientContext + ")";
    }
}
