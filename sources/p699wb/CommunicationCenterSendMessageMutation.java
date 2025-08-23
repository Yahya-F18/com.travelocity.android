package p699wb;

import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46494q0;
import md0.ContextInput;
import md0.MessageAttachmentsInput;
import md0.k30;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p706wj.C79528k;
import p734xb.C81997e2;
import p734xb.C82037g2;
import qa.InterfaceC62145g;

/* compiled from: CommunicationCenterSendMessageMutation.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0004-.(*B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b-\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010,\u001a\u0004\b.\u0010\u000eR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b(\u00100¨\u00062"}, m122960d2 = {"Lwb/k;", "Lma/q0;", "Lwb/k$c;", "Lmd0/u40;", "context", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "messageText", "Lma/w0;", "Lmd0/f92;", "attachments", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lma/w0;", "()Lma/w0;", "e", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.k, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class CommunicationCenterSendMessageMutation implements InterfaceC46494q0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f325042f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String conversationId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String messageText;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<MessageAttachmentsInput> attachments;

    /* compiled from: CommunicationCenterSendMessageMutation.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/k$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k$a, reason: from toString */
    public static final /* data */ class ClickAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public ClickAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof ClickAnalytics)) {
                return false;
            }
            ClickAnalytics clickAnalytics = (ClickAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clickAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, clickAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: CommunicationCenterSendMessageMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/k$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248697a() {
            return "mutation CommunicationCenterSendMessageMutation($context: ContextInput!, $conversationId: String!, $messageText: String!, $attachments: MessageAttachmentsInput) { sendCommunicationCenterMessage(context: $context, conversationId: $conversationId, messageText: $messageText, attachments: $attachments) { messageId operationStatus clickAnalytics { __typename ...clientSideAnalytics } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }";
        }

        public Companion() {
        }
    }

    /* compiled from: CommunicationCenterSendMessageMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/k$c;", "Lma/q0$a;", "Lwb/k$d;", "sendCommunicationCenterMessage", "<init>", "(Lwb/k$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/k$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/k$d;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final SendCommunicationCenterMessage sendCommunicationCenterMessage;

        public Data(@NotNull SendCommunicationCenterMessage sendCommunicationCenterMessage) {
            Intrinsics.checkNotNullParameter(sendCommunicationCenterMessage, "sendCommunicationCenterMessage");
            this.sendCommunicationCenterMessage = sendCommunicationCenterMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SendCommunicationCenterMessage getSendCommunicationCenterMessage() {
            return this.sendCommunicationCenterMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.sendCommunicationCenterMessage, ((Data) other).sendCommunicationCenterMessage);
        }

        public int hashCode() {
            return this.sendCommunicationCenterMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(sendCommunicationCenterMessage=" + this.sendCommunicationCenterMessage + ")";
        }
    }

    /* compiled from: CommunicationCenterSendMessageMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lwb/k$d;", "", "", "messageId", "Lmd0/k30;", "operationStatus", "Lwb/k$a;", "clickAnalytics", "<init>", "(Ljava/lang/String;Lmd0/k30;Lwb/k$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/k30;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/k30;", "Lwb/k$a;", "()Lwb/k$a;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.k$d, reason: from toString */
    public static final /* data */ class SendCommunicationCenterMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String messageId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final k30 operationStatus;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClickAnalytics clickAnalytics;

        public SendCommunicationCenterMessage(@NotNull String messageId, @NotNull k30 operationStatus, @NotNull ClickAnalytics clickAnalytics) {
            Intrinsics.checkNotNullParameter(messageId, "messageId");
            Intrinsics.checkNotNullParameter(operationStatus, "operationStatus");
            Intrinsics.checkNotNullParameter(clickAnalytics, "clickAnalytics");
            this.messageId = messageId;
            this.operationStatus = operationStatus;
            this.clickAnalytics = clickAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClickAnalytics getClickAnalytics() {
            return this.clickAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final k30 getOperationStatus() {
            return this.operationStatus;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SendCommunicationCenterMessage)) {
                return false;
            }
            SendCommunicationCenterMessage sendCommunicationCenterMessage = (SendCommunicationCenterMessage) other;
            return Intrinsics.m123810e(this.messageId, sendCommunicationCenterMessage.messageId) && this.operationStatus == sendCommunicationCenterMessage.operationStatus && Intrinsics.m123810e(this.clickAnalytics, sendCommunicationCenterMessage.clickAnalytics);
        }

        public int hashCode() {
            return (((this.messageId.hashCode() * 31) + this.operationStatus.hashCode()) * 31) + this.clickAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "SendCommunicationCenterMessage(messageId=" + this.messageId + ", operationStatus=" + this.operationStatus + ", clickAnalytics=" + this.clickAnalytics + ")";
        }
    }

    public CommunicationCenterSendMessageMutation(@NotNull ContextInput context, @NotNull String conversationId, @NotNull String messageText, @NotNull AbstractC46506w0<MessageAttachmentsInput> attachments) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(messageText, "messageText");
        Intrinsics.checkNotNullParameter(attachments, "attachments");
        this.context = context;
        this.conversationId = conversationId;
        this.messageText = messageText;
        this.attachments = attachments;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<MessageAttachmentsInput> m248691a() {
        return this.attachments;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C81997e2.f339010a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getMessageText() {
        return this.messageText;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248697a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunicationCenterSendMessageMutation)) {
            return false;
        }
        CommunicationCenterSendMessageMutation communicationCenterSendMessageMutation = (CommunicationCenterSendMessageMutation) other;
        return Intrinsics.m123810e(this.context, communicationCenterSendMessageMutation.context) && Intrinsics.m123810e(this.conversationId, communicationCenterSendMessageMutation.conversationId) && Intrinsics.m123810e(this.messageText, communicationCenterSendMessageMutation.messageText) && Intrinsics.m123810e(this.attachments, communicationCenterSendMessageMutation.attachments);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.messageText.hashCode()) * 31) + this.attachments.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "4c4e226d8bb14db06f1954b055a2414333de1e51dc8e8f9e44f024778a1f2962";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "CommunicationCenterSendMessageMutation";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C79528k.f328036a.m250704a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82037g2.f339126a.m259644a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "CommunicationCenterSendMessageMutation(context=" + this.context + ", conversationId=" + this.conversationId + ", messageText=" + this.messageText + ", attachments=" + this.attachments + ")";
    }
}
