package p699wb;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import io.ably.lib.realtime.Presence;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p618te.WebSocketConfigFragment;
import p706wj.C79533l1;
import p734xb.C81973ci;
import p734xb.C82405yh;
import qa.InterfaceC62145g;
import re.LocalizationContentFragment;

/* compiled from: VacConfigQuery.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005(,+-%B!\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u0006."}, m122960d2 = {"Lwb/l1;", "Lma/y0;", "Lwb/l1$b;", "Lma/w0;", "", Presence.GET_CLIENTID, "Lmd0/u40;", "context", "<init>", "(Lma/w0;Lmd0/u40;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Lmd0/u40;", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.l1, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class VacConfigQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f325133d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> clientId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: VacConfigQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/l1$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.l1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248778a() {
            return "query VacConfig($clientId: String, $context: ContextInput!) { virtualAgentControlConfiguration(clientId: $clientId, context: $context) { authToken localizationContent { __typename ...LocalizationContentFragment } webSocket { __typename ...WebSocketConfigFragment } } }  fragment ActivityIndicatorLocalizationFragment on VirtualAgentControlLocalizationActivityIndicator { activityIndicatorMessage humanTyping multipleParticipantsTyping virtualAgentTyping typingIndicatorAccessibilityAnnouncementTemplate }  fragment AttachmentLocalizationFragment on VirtualAgentControlLocalizationAttachment { outboundAttachmentAccessibilityLabelTemplate downloadProcessing downloadSuccess downloadError uploadProcessing uploadSuccess uploadError uploadFileSizeError uploadChooseAction uploadFileCountError uploadFileCountErrorDismiss uploadOptionsFiles uploadOptionsPhotos }  fragment DialogLocalizationFragment on VirtualAgentControlLocalizationDialog { closeWebviewWindow }  fragment ErrorLocalizationFragment on VirtualAgentControlLocalizationError { lostConnection refreshOrTryLater havingTroubleLoading refreshOrReconnect refreshToContinue sessionExpired somethingWentWrong tryToReconnect technicalProblem exitChatLine1 exitChatLine2 seemOffline checkConnection unsupprtedCardError removeExcessCharacters removeSingleExcessCharacter }  fragment MessageLocalizationFragment on VirtualAgentControlLocalizationMessage { timestampAccessibilityLabelTemplate separatorToday separatorYesterday statusNotDelivered statusSending statusRetry statusDelivered messagesLoadedNotificationAnnouncement }  fragment ParticipantLocalizationFragment on VirtualAgentControlLocalizationParticipant { outboundMessageContextAccessibilityLabel typeSupplier typeHumanAgent typeTraveler typeVirtualAgent eventJoined eventLeft }  fragment LocalizationContentFragment on VirtualAgentControlLocalizationContent { activityIndicator { __typename ...ActivityIndicatorLocalizationFragment } attachment { __typename ...AttachmentLocalizationFragment } dialog { __typename ...DialogLocalizationFragment } error { __typename ...ErrorLocalizationFragment } id message { __typename ...MessageLocalizationFragment } participant { __typename ...ParticipantLocalizationFragment } }  fragment AblyConfigFragment on VirtualAgentControlAblyConfig { clientId token }  fragment WebSocketConfigFragment on VirtualAgentControlWebSocketConfig { ablyConfig { __typename ...AblyConfigFragment } subscriptionId }";
        }

        public Companion() {
        }
    }

    /* compiled from: VacConfigQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/l1$b;", "Lma/y0$a;", "Lwb/l1$d;", "virtualAgentControlConfiguration", "<init>", "(Lwb/l1$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/l1$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/l1$d;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.l1$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final VirtualAgentControlConfiguration virtualAgentControlConfiguration;

        public Data(@NotNull VirtualAgentControlConfiguration virtualAgentControlConfiguration) {
            Intrinsics.checkNotNullParameter(virtualAgentControlConfiguration, "virtualAgentControlConfiguration");
            this.virtualAgentControlConfiguration = virtualAgentControlConfiguration;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VirtualAgentControlConfiguration getVirtualAgentControlConfiguration() {
            return this.virtualAgentControlConfiguration;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.virtualAgentControlConfiguration, ((Data) other).virtualAgentControlConfiguration);
        }

        public int hashCode() {
            return this.virtualAgentControlConfiguration.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(virtualAgentControlConfiguration=" + this.virtualAgentControlConfiguration + ")";
        }
    }

    /* compiled from: VacConfigQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/l1$c;", "", "", "__typename", "Lre/gy;", "localizationContentFragment", "<init>", "(Ljava/lang/String;Lre/gy;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/gy;", "()Lre/gy;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.l1$c, reason: from toString */
    public static final /* data */ class LocalizationContent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LocalizationContentFragment localizationContentFragment;

        public LocalizationContent(@NotNull String __typename, @NotNull LocalizationContentFragment localizationContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(localizationContentFragment, "localizationContentFragment");
            this.__typename = __typename;
            this.localizationContentFragment = localizationContentFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LocalizationContentFragment getLocalizationContentFragment() {
            return this.localizationContentFragment;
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
            if (!(other instanceof LocalizationContent)) {
                return false;
            }
            LocalizationContent localizationContent = (LocalizationContent) other;
            return Intrinsics.m123810e(this.__typename, localizationContent.__typename) && Intrinsics.m123810e(this.localizationContentFragment, localizationContent.localizationContentFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.localizationContentFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "LocalizationContent(__typename=" + this.__typename + ", localizationContentFragment=" + this.localizationContentFragment + ")";
        }
    }

    /* compiled from: VacConfigQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/l1$d;", "", "", "authToken", "Lwb/l1$c;", "localizationContent", "Lwb/l1$e;", "webSocket", "<init>", "(Ljava/lang/String;Lwb/l1$c;Lwb/l1$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwb/l1$c;", "()Lwb/l1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwb/l1$e;", "()Lwb/l1$e;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.l1$d, reason: from toString */
    public static final /* data */ class VirtualAgentControlConfiguration {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String authToken;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LocalizationContent localizationContent;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final WebSocket webSocket;

        public VirtualAgentControlConfiguration(String str, @NotNull LocalizationContent localizationContent, WebSocket webSocket) {
            Intrinsics.checkNotNullParameter(localizationContent, "localizationContent");
            this.authToken = str;
            this.localizationContent = localizationContent;
            this.webSocket = webSocket;
        }

        /* renamed from: a, reason: from getter */
        public final String getAuthToken() {
            return this.authToken;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final LocalizationContent getLocalizationContent() {
            return this.localizationContent;
        }

        /* renamed from: c, reason: from getter */
        public final WebSocket getWebSocket() {
            return this.webSocket;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VirtualAgentControlConfiguration)) {
                return false;
            }
            VirtualAgentControlConfiguration virtualAgentControlConfiguration = (VirtualAgentControlConfiguration) other;
            return Intrinsics.m123810e(this.authToken, virtualAgentControlConfiguration.authToken) && Intrinsics.m123810e(this.localizationContent, virtualAgentControlConfiguration.localizationContent) && Intrinsics.m123810e(this.webSocket, virtualAgentControlConfiguration.webSocket);
        }

        public int hashCode() {
            String str = this.authToken;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.localizationContent.hashCode()) * 31;
            WebSocket webSocket = this.webSocket;
            return iHashCode + (webSocket != null ? webSocket.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "VirtualAgentControlConfiguration(authToken=" + this.authToken + ", localizationContent=" + this.localizationContent + ", webSocket=" + this.webSocket + ")";
        }
    }

    /* compiled from: VacConfigQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/l1$e;", "", "", "__typename", "Lte/w9;", "webSocketConfigFragment", "<init>", "(Ljava/lang/String;Lte/w9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lte/w9;", "()Lte/w9;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.l1$e, reason: from toString */
    public static final /* data */ class WebSocket {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final WebSocketConfigFragment webSocketConfigFragment;

        public WebSocket(@NotNull String __typename, @NotNull WebSocketConfigFragment webSocketConfigFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(webSocketConfigFragment, "webSocketConfigFragment");
            this.__typename = __typename;
            this.webSocketConfigFragment = webSocketConfigFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final WebSocketConfigFragment getWebSocketConfigFragment() {
            return this.webSocketConfigFragment;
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
            if (!(other instanceof WebSocket)) {
                return false;
            }
            WebSocket webSocket = (WebSocket) other;
            return Intrinsics.m123810e(this.__typename, webSocket.__typename) && Intrinsics.m123810e(this.webSocketConfigFragment, webSocket.webSocketConfigFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.webSocketConfigFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "WebSocket(__typename=" + this.__typename + ", webSocketConfigFragment=" + this.webSocketConfigFragment + ")";
        }
    }

    public VacConfigQuery(@NotNull AbstractC46506w0<String> clientId, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(context, "context");
        this.clientId = clientId;
        this.context = context;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m248776a() {
        return this.clientId;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82405yh.f340126a, false, 1, null);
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
        return INSTANCE.m248778a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VacConfigQuery)) {
            return false;
        }
        VacConfigQuery vacConfigQuery = (VacConfigQuery) other;
        return Intrinsics.m123810e(this.clientId, vacConfigQuery.clientId) && Intrinsics.m123810e(this.context, vacConfigQuery.context);
    }

    public int hashCode() {
        return (this.clientId.hashCode() * 31) + this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "9bfa8811389e74c1454a1b4bb11434903526a98f38020cbeed31e479765fdeeb";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "VacConfig";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C79533l1.f328072a.m250709a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C81973ci.f338950a.m259524a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "VacConfigQuery(clientId=" + this.clientId + ", context=" + this.context + ")";
    }

    public /* synthetic */ VacConfigQuery(AbstractC46506w0 abstractC46506w0, ContextInput contextInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, contextInput);
    }
}
