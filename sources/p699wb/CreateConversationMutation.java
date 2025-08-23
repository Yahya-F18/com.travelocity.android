package p699wb;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.AuthenticationConfigInput;
import md0.ContextInput;
import md0.ConversationInitializationConfigsInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p618te.VirtualAgentControlActionableFragment;
import p706wj.C79537n;
import p734xb.C82038g3;
import p734xb.C82333v2;
import qa.InterfaceC62145g;

/* compiled from: CreateConversationMutation.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000e123*4567(89:;-B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\fHÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b-\u0010.R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b(\u00100¨\u0006<"}, m122960d2 = {"Lwb/n;", "Lma/q0;", "Lwb/n$d;", "Lmd0/u40;", "context", "Lmd0/z40;", "conversationInitializationConfigs", "Lma/w0;", "Lmd0/km;", "authenticationConfig", "<init>", "(Lmd0/u40;Lmd0/z40;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/z40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/z40;", "Lma/w0;", "()Lma/w0;", "d", "n", "k", "e", PhoneLaunchActivity.TAG, "l", "g", "j", "i", "h", "m", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.n, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CreateConversationMutation implements InterfaceC46494q0<Data> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final int f325182e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ConversationInitializationConfigsInput conversationInitializationConfigs;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AuthenticationConfigInput> authenticationConfig;

    /* compiled from: CreateConversationMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/n$a;", "", "", "__typename", "Lwb/n$j;", "onAiAgentDisclaimerMarker", "<init>", "(Ljava/lang/String;Lwb/n$j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwb/n$j;", "()Lwb/n$j;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n$a, reason: from toString */
    public static final /* data */ class AiAgentMarker {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnAiAgentDisclaimerMarker onAiAgentDisclaimerMarker;

        public AiAgentMarker(@NotNull String __typename, @NotNull OnAiAgentDisclaimerMarker onAiAgentDisclaimerMarker) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onAiAgentDisclaimerMarker, "onAiAgentDisclaimerMarker");
            this.__typename = __typename;
            this.onAiAgentDisclaimerMarker = onAiAgentDisclaimerMarker;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnAiAgentDisclaimerMarker getOnAiAgentDisclaimerMarker() {
            return this.onAiAgentDisclaimerMarker;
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
            if (!(other instanceof AiAgentMarker)) {
                return false;
            }
            AiAgentMarker aiAgentMarker = (AiAgentMarker) other;
            return Intrinsics.m123810e(this.__typename, aiAgentMarker.__typename) && Intrinsics.m123810e(this.onAiAgentDisclaimerMarker, aiAgentMarker.onAiAgentDisclaimerMarker);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onAiAgentDisclaimerMarker.hashCode();
        }

        @NotNull
        public String toString() {
            return "AiAgentMarker(__typename=" + this.__typename + ", onAiAgentDisclaimerMarker=" + this.onAiAgentDisclaimerMarker + ")";
        }
    }

    /* compiled from: CreateConversationMutation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lwb/n$b;", "", "", "header", "retryText", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n$b, reason: from toString */
    public static final /* data */ class Banner {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String header;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String retryText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Banner(@NotNull String header, String str, @NotNull String text) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(text, "text");
            this.header = header;
            this.retryText = str;
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        /* renamed from: b, reason: from getter */
        public final String getRetryText() {
            return this.retryText;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Banner)) {
                return false;
            }
            Banner banner = (Banner) other;
            return Intrinsics.m123810e(this.header, banner.header) && Intrinsics.m123810e(this.retryText, banner.retryText) && Intrinsics.m123810e(this.text, banner.text);
        }

        public int hashCode() {
            int iHashCode = this.header.hashCode() * 31;
            String str = this.retryText;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Banner(header=" + this.header + ", retryText=" + this.retryText + ", text=" + this.text + ")";
        }
    }

    /* compiled from: CreateConversationMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/n$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248829a() {
            return "mutation CreateConversationMutation($context: ContextInput!, $conversationInitializationConfigs: ConversationInitializationConfigsInput!, $authenticationConfig: AuthenticationConfigInput) { virtualAgentControlCreateConversation(context: $context, conversationInitializationConfigs: $conversationInitializationConfigs, authenticationConfig: $authenticationConfig) { __typename ... on CreateConversationError { banner { header retryText text } fullPage { header icon { __typename ...icon } retryText text } } ... on CreateConversationSuccess { identifiers { conversationId participantId } aiAgentMarker { __typename ... on AiAgentDisclaimerMarker { markerLabel { text } markerActionElement { __typename ... on VirtualAgentControlActionable { __typename ...VirtualAgentControlActionableFragment } } } } } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment ChatIconFragment on Icon { id description __typename }  fragment ChatEGDSStandardLinkFragment on EGDSStandardLink { text disabled action { resource { value __typename } accessibility target analytics { linkName referrerId __typename } __typename } icon { __typename ...ChatIconFragment } iconPosition __typename }  fragment ChatEGDSButtonFragment on EGDSButton { accessibility disabled primary icon { description id title __typename } __typename }  fragment VirtualAgentControlActionableElementFragment on VirtualAgentControlActionableElement { link { __typename ...ChatEGDSStandardLinkFragment } button { __typename ...ChatEGDSButtonFragment } __typename }  fragment VirtualAgentControlSendMessageActionFragment on VirtualAgentControlSendMessageAction { message payload __typename }  fragment VirtualAgentControlActionableFragment on VirtualAgentControlActionable { element { __typename ...VirtualAgentControlActionableElementFragment } action { __typename ...VirtualAgentControlSendMessageActionFragment ... on VirtualAgentControlRedirectAction { url target __typename } ... on VirtualAgentControlWebviewAction { uri toolbar { primary __typename } __typename } ... on VirtualAgentControlDialogAction { srcDoc toolbar { primary __typename } __typename } } __typename }";
        }

        public Companion() {
        }
    }

    /* compiled from: CreateConversationMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/n$d;", "Lma/q0$a;", "Lwb/n$n;", "virtualAgentControlCreateConversation", "<init>", "(Lwb/n$n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/n$n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/n$n;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final VirtualAgentControlCreateConversation virtualAgentControlCreateConversation;

        public Data(VirtualAgentControlCreateConversation virtualAgentControlCreateConversation) {
            this.virtualAgentControlCreateConversation = virtualAgentControlCreateConversation;
        }

        /* renamed from: a, reason: from getter */
        public final VirtualAgentControlCreateConversation getVirtualAgentControlCreateConversation() {
            return this.virtualAgentControlCreateConversation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.virtualAgentControlCreateConversation, ((Data) other).virtualAgentControlCreateConversation);
        }

        public int hashCode() {
            VirtualAgentControlCreateConversation virtualAgentControlCreateConversation = this.virtualAgentControlCreateConversation;
            if (virtualAgentControlCreateConversation == null) {
                return 0;
            }
            return virtualAgentControlCreateConversation.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(virtualAgentControlCreateConversation=" + this.virtualAgentControlCreateConversation + ")";
        }
    }

    /* compiled from: CreateConversationMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, m122960d2 = {"Lwb/n$e;", "", "", "header", "Lwb/n$f;", IconElement.JSON_PROPERTY_ICON, "retryText", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;Lwb/n$f;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwb/n$f;", "()Lwb/n$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n$e, reason: from toString */
    public static final /* data */ class FullPage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String header;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String retryText;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public FullPage(@NotNull String header, @NotNull Icon icon, String str, @NotNull String text) {
            Intrinsics.checkNotNullParameter(header, "header");
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(text, "text");
            this.header = header;
            this.icon = icon;
            this.retryText = str;
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        /* renamed from: c, reason: from getter */
        public final String getRetryText() {
            return this.retryText;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FullPage)) {
                return false;
            }
            FullPage fullPage = (FullPage) other;
            return Intrinsics.m123810e(this.header, fullPage.header) && Intrinsics.m123810e(this.icon, fullPage.icon) && Intrinsics.m123810e(this.retryText, fullPage.retryText) && Intrinsics.m123810e(this.text, fullPage.text);
        }

        public int hashCode() {
            int iHashCode = ((this.header.hashCode() * 31) + this.icon.hashCode()) * 31;
            String str = this.retryText;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "FullPage(header=" + this.header + ", icon=" + this.icon + ", retryText=" + this.retryText + ", text=" + this.text + ")";
        }
    }

    /* compiled from: CreateConversationMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/n$f;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n$f, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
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
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.icon, icon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: CreateConversationMutation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lwb/n$g;", "", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "participantId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n$g, reason: from toString */
    public static final /* data */ class Identifiers {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String conversationId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String participantId;

        public Identifiers(@NotNull String conversationId, @NotNull String participantId) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(participantId, "participantId");
            this.conversationId = conversationId;
            this.participantId = participantId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getConversationId() {
            return this.conversationId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getParticipantId() {
            return this.participantId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Identifiers)) {
                return false;
            }
            Identifiers identifiers = (Identifiers) other;
            return Intrinsics.m123810e(this.conversationId, identifiers.conversationId) && Intrinsics.m123810e(this.participantId, identifiers.participantId);
        }

        public int hashCode() {
            return (this.conversationId.hashCode() * 31) + this.participantId.hashCode();
        }

        @NotNull
        public String toString() {
            return "Identifiers(conversationId=" + this.conversationId + ", participantId=" + this.participantId + ")";
        }
    }

    /* compiled from: CreateConversationMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/n$h;", "", "", "__typename", "Lwb/n$m;", "onVirtualAgentControlActionable", "<init>", "(Ljava/lang/String;Lwb/n$m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwb/n$m;", "()Lwb/n$m;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n$h, reason: from toString */
    public static final /* data */ class MarkerActionElement {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnVirtualAgentControlActionable onVirtualAgentControlActionable;

        public MarkerActionElement(@NotNull String __typename, @NotNull OnVirtualAgentControlActionable onVirtualAgentControlActionable) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onVirtualAgentControlActionable, "onVirtualAgentControlActionable");
            this.__typename = __typename;
            this.onVirtualAgentControlActionable = onVirtualAgentControlActionable;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnVirtualAgentControlActionable getOnVirtualAgentControlActionable() {
            return this.onVirtualAgentControlActionable;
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
            if (!(other instanceof MarkerActionElement)) {
                return false;
            }
            MarkerActionElement markerActionElement = (MarkerActionElement) other;
            return Intrinsics.m123810e(this.__typename, markerActionElement.__typename) && Intrinsics.m123810e(this.onVirtualAgentControlActionable, markerActionElement.onVirtualAgentControlActionable);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onVirtualAgentControlActionable.hashCode();
        }

        @NotNull
        public String toString() {
            return "MarkerActionElement(__typename=" + this.__typename + ", onVirtualAgentControlActionable=" + this.onVirtualAgentControlActionable + ")";
        }
    }

    /* compiled from: CreateConversationMutation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lwb/n$i;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n$i, reason: from toString */
    public static final /* data */ class MarkerLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public MarkerLabel(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MarkerLabel) && Intrinsics.m123810e(this.text, ((MarkerLabel) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "MarkerLabel(text=" + this.text + ")";
        }
    }

    /* compiled from: CreateConversationMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lwb/n$j;", "", "Lwb/n$i;", "markerLabel", "Lwb/n$h;", "markerActionElement", "<init>", "(Lwb/n$i;Lwb/n$h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/n$i;", "b", "()Lwb/n$i;", "Lwb/n$h;", "()Lwb/n$h;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n$j, reason: from toString */
    public static final /* data */ class OnAiAgentDisclaimerMarker {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final MarkerLabel markerLabel;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final MarkerActionElement markerActionElement;

        public OnAiAgentDisclaimerMarker(@NotNull MarkerLabel markerLabel, MarkerActionElement markerActionElement) {
            Intrinsics.checkNotNullParameter(markerLabel, "markerLabel");
            this.markerLabel = markerLabel;
            this.markerActionElement = markerActionElement;
        }

        /* renamed from: a, reason: from getter */
        public final MarkerActionElement getMarkerActionElement() {
            return this.markerActionElement;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final MarkerLabel getMarkerLabel() {
            return this.markerLabel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnAiAgentDisclaimerMarker)) {
                return false;
            }
            OnAiAgentDisclaimerMarker onAiAgentDisclaimerMarker = (OnAiAgentDisclaimerMarker) other;
            return Intrinsics.m123810e(this.markerLabel, onAiAgentDisclaimerMarker.markerLabel) && Intrinsics.m123810e(this.markerActionElement, onAiAgentDisclaimerMarker.markerActionElement);
        }

        public int hashCode() {
            int iHashCode = this.markerLabel.hashCode() * 31;
            MarkerActionElement markerActionElement = this.markerActionElement;
            return iHashCode + (markerActionElement == null ? 0 : markerActionElement.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnAiAgentDisclaimerMarker(markerLabel=" + this.markerLabel + ", markerActionElement=" + this.markerActionElement + ")";
        }
    }

    /* compiled from: CreateConversationMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lwb/n$k;", "", "Lwb/n$b;", "banner", "Lwb/n$e;", "fullPage", "<init>", "(Lwb/n$b;Lwb/n$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/n$b;", "()Lwb/n$b;", "b", "Lwb/n$e;", "()Lwb/n$e;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n$k, reason: from toString */
    public static final /* data */ class OnCreateConversationError {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Banner banner;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final FullPage fullPage;

        public OnCreateConversationError(Banner banner, FullPage fullPage) {
            this.banner = banner;
            this.fullPage = fullPage;
        }

        /* renamed from: a, reason: from getter */
        public final Banner getBanner() {
            return this.banner;
        }

        /* renamed from: b, reason: from getter */
        public final FullPage getFullPage() {
            return this.fullPage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnCreateConversationError)) {
                return false;
            }
            OnCreateConversationError onCreateConversationError = (OnCreateConversationError) other;
            return Intrinsics.m123810e(this.banner, onCreateConversationError.banner) && Intrinsics.m123810e(this.fullPage, onCreateConversationError.fullPage);
        }

        public int hashCode() {
            Banner banner = this.banner;
            int iHashCode = (banner == null ? 0 : banner.hashCode()) * 31;
            FullPage fullPage = this.fullPage;
            return iHashCode + (fullPage != null ? fullPage.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnCreateConversationError(banner=" + this.banner + ", fullPage=" + this.fullPage + ")";
        }
    }

    /* compiled from: CreateConversationMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lwb/n$l;", "", "Lwb/n$g;", "identifiers", "Lwb/n$a;", "aiAgentMarker", "<init>", "(Lwb/n$g;Lwb/n$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwb/n$g;", "b", "()Lwb/n$g;", "Lwb/n$a;", "()Lwb/n$a;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n$l, reason: from toString */
    public static final /* data */ class OnCreateConversationSuccess {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Identifiers identifiers;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final AiAgentMarker aiAgentMarker;

        public OnCreateConversationSuccess(@NotNull Identifiers identifiers, AiAgentMarker aiAgentMarker) {
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            this.identifiers = identifiers;
            this.aiAgentMarker = aiAgentMarker;
        }

        /* renamed from: a, reason: from getter */
        public final AiAgentMarker getAiAgentMarker() {
            return this.aiAgentMarker;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Identifiers getIdentifiers() {
            return this.identifiers;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnCreateConversationSuccess)) {
                return false;
            }
            OnCreateConversationSuccess onCreateConversationSuccess = (OnCreateConversationSuccess) other;
            return Intrinsics.m123810e(this.identifiers, onCreateConversationSuccess.identifiers) && Intrinsics.m123810e(this.aiAgentMarker, onCreateConversationSuccess.aiAgentMarker);
        }

        public int hashCode() {
            int iHashCode = this.identifiers.hashCode() * 31;
            AiAgentMarker aiAgentMarker = this.aiAgentMarker;
            return iHashCode + (aiAgentMarker == null ? 0 : aiAgentMarker.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnCreateConversationSuccess(identifiers=" + this.identifiers + ", aiAgentMarker=" + this.aiAgentMarker + ")";
        }
    }

    /* compiled from: CreateConversationMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/n$m;", "", "", "__typename", "Lte/e5;", "virtualAgentControlActionableFragment", "<init>", "(Ljava/lang/String;Lte/e5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/e5;", "()Lte/e5;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n$m, reason: from toString */
    public static final /* data */ class OnVirtualAgentControlActionable {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VirtualAgentControlActionableFragment virtualAgentControlActionableFragment;

        public OnVirtualAgentControlActionable(@NotNull String __typename, @NotNull VirtualAgentControlActionableFragment virtualAgentControlActionableFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(virtualAgentControlActionableFragment, "virtualAgentControlActionableFragment");
            this.__typename = __typename;
            this.virtualAgentControlActionableFragment = virtualAgentControlActionableFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VirtualAgentControlActionableFragment getVirtualAgentControlActionableFragment() {
            return this.virtualAgentControlActionableFragment;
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
            if (!(other instanceof OnVirtualAgentControlActionable)) {
                return false;
            }
            OnVirtualAgentControlActionable onVirtualAgentControlActionable = (OnVirtualAgentControlActionable) other;
            return Intrinsics.m123810e(this.__typename, onVirtualAgentControlActionable.__typename) && Intrinsics.m123810e(this.virtualAgentControlActionableFragment, onVirtualAgentControlActionable.virtualAgentControlActionableFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.virtualAgentControlActionableFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnVirtualAgentControlActionable(__typename=" + this.__typename + ", virtualAgentControlActionableFragment=" + this.virtualAgentControlActionableFragment + ")";
        }
    }

    /* compiled from: CreateConversationMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/n$n;", "", "", "__typename", "Lwb/n$k;", "onCreateConversationError", "Lwb/n$l;", "onCreateConversationSuccess", "<init>", "(Ljava/lang/String;Lwb/n$k;Lwb/n$l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lwb/n$k;", "()Lwb/n$k;", "Lwb/n$l;", "()Lwb/n$l;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.n$n, reason: from toString */
    public static final /* data */ class VirtualAgentControlCreateConversation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnCreateConversationError onCreateConversationError;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnCreateConversationSuccess onCreateConversationSuccess;

        public VirtualAgentControlCreateConversation(@NotNull String __typename, OnCreateConversationError onCreateConversationError, OnCreateConversationSuccess onCreateConversationSuccess) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onCreateConversationError = onCreateConversationError;
            this.onCreateConversationSuccess = onCreateConversationSuccess;
        }

        /* renamed from: a, reason: from getter */
        public final OnCreateConversationError getOnCreateConversationError() {
            return this.onCreateConversationError;
        }

        /* renamed from: b, reason: from getter */
        public final OnCreateConversationSuccess getOnCreateConversationSuccess() {
            return this.onCreateConversationSuccess;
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
            if (!(other instanceof VirtualAgentControlCreateConversation)) {
                return false;
            }
            VirtualAgentControlCreateConversation virtualAgentControlCreateConversation = (VirtualAgentControlCreateConversation) other;
            return Intrinsics.m123810e(this.__typename, virtualAgentControlCreateConversation.__typename) && Intrinsics.m123810e(this.onCreateConversationError, virtualAgentControlCreateConversation.onCreateConversationError) && Intrinsics.m123810e(this.onCreateConversationSuccess, virtualAgentControlCreateConversation.onCreateConversationSuccess);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnCreateConversationError onCreateConversationError = this.onCreateConversationError;
            int iHashCode2 = (iHashCode + (onCreateConversationError == null ? 0 : onCreateConversationError.hashCode())) * 31;
            OnCreateConversationSuccess onCreateConversationSuccess = this.onCreateConversationSuccess;
            return iHashCode2 + (onCreateConversationSuccess != null ? onCreateConversationSuccess.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "VirtualAgentControlCreateConversation(__typename=" + this.__typename + ", onCreateConversationError=" + this.onCreateConversationError + ", onCreateConversationSuccess=" + this.onCreateConversationSuccess + ")";
        }
    }

    public CreateConversationMutation(@NotNull ContextInput context, @NotNull ConversationInitializationConfigsInput conversationInitializationConfigs, @NotNull AbstractC46506w0<AuthenticationConfigInput> authenticationConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationInitializationConfigs, "conversationInitializationConfigs");
        Intrinsics.checkNotNullParameter(authenticationConfig, "authenticationConfig");
        this.context = context;
        this.conversationInitializationConfigs = conversationInitializationConfigs;
        this.authenticationConfig = authenticationConfig;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<AuthenticationConfigInput> m248821a() {
        return this.authenticationConfig;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82333v2.f339926a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ConversationInitializationConfigsInput getConversationInitializationConfigs() {
        return this.conversationInitializationConfigs;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248829a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateConversationMutation)) {
            return false;
        }
        CreateConversationMutation createConversationMutation = (CreateConversationMutation) other;
        return Intrinsics.m123810e(this.context, createConversationMutation.context) && Intrinsics.m123810e(this.conversationInitializationConfigs, createConversationMutation.conversationInitializationConfigs) && Intrinsics.m123810e(this.authenticationConfig, createConversationMutation.authenticationConfig);
    }

    public int hashCode() {
        return (((this.context.hashCode() * 31) + this.conversationInitializationConfigs.hashCode()) * 31) + this.authenticationConfig.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "41443a76d8c91a831807b7e707f4ec7dc8a7e6d3d317c378bc82ab13226e0d5f";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "CreateConversationMutation";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C79537n.f328095a.m250713a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82038g3.f339127a.m259645a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CreateConversationMutation(context=" + this.context + ", conversationInitializationConfigs=" + this.conversationInitializationConfigs + ", authenticationConfig=" + this.authenticationConfig + ")";
    }
}
