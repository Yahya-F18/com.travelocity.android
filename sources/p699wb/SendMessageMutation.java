package p699wb;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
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
import md0.ConversationContextInput;
import md0.VirtualAgentControlMessageInput;
import md0.sd2;
import org.jetbrains.annotations.NotNull;
import p706wj.C79512e1;
import p734xb.C82130kg;
import p734xb.C82170mg;
import qa.InterfaceC62145g;

/* compiled from: SendMessageMutation.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0011\b\u0087\b\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003,1*B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b1\u00103R\u001f\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\u0006¢\u0006\f\n\u0004\b/\u00104\u001a\u0004\b*\u00105¨\u00067"}, m122960d2 = {"Lwb/e1;", "Lma/q0;", "Lwb/e1$b;", "Lmd0/u40;", "context", "Lmd0/u25;", GrowthMobileProviderImpl.MESSAGE, "Lmd0/x40;", "conversationContext", "Lma/w0;", "Lmd0/km;", "authenticationConfig", "<init>", "(Lmd0/u40;Lmd0/u25;Lmd0/x40;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/u25;", "d", "()Lmd0/u25;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/x40;", "()Lmd0/x40;", "Lma/w0;", "()Lma/w0;", "e", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wb.e1, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class SendMessageMutation implements InterfaceC46494q0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f324666f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final VirtualAgentControlMessageInput message;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ConversationContextInput conversationContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AuthenticationConfigInput> authenticationConfig;

    /* compiled from: SendMessageMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwb/e1$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.e1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m248333a() {
            return "mutation SendMessageMutation($context: ContextInput!, $message: VirtualAgentControlMessageInput!, $conversationContext: ConversationContextInput!, $authenticationConfig: AuthenticationConfigInput) { sendMessage(context: $context, messageInput: $message, conversationContext: $conversationContext, authenticationConfig: $authenticationConfig) { deliveryStatus umid messageId __typename } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SendMessageMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwb/e1$b;", "Lma/q0$a;", "Lwb/e1$c;", "sendMessage", "<init>", "(Lwb/e1$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwb/e1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwb/e1$c;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.e1$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final SendMessage sendMessage;

        public Data(SendMessage sendMessage) {
            this.sendMessage = sendMessage;
        }

        /* renamed from: a, reason: from getter */
        public final SendMessage getSendMessage() {
            return this.sendMessage;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.sendMessage, ((Data) other).sendMessage);
        }

        public int hashCode() {
            SendMessage sendMessage = this.sendMessage;
            if (sendMessage == null) {
                return 0;
            }
            return sendMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(sendMessage=" + this.sendMessage + ")";
        }
    }

    /* compiled from: SendMessageMutation.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lwb/e1$c;", "", "", "deliveryStatus", "umid", "messageId", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wb.e1$c, reason: from toString */
    public static final /* data */ class SendMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String deliveryStatus;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String umid;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String messageId;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public SendMessage(@NotNull String deliveryStatus, @NotNull String umid, String str, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(deliveryStatus, "deliveryStatus");
            Intrinsics.checkNotNullParameter(umid, "umid");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.deliveryStatus = deliveryStatus;
            this.umid = umid;
            this.messageId = str;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDeliveryStatus() {
            return this.deliveryStatus;
        }

        /* renamed from: b, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getUmid() {
            return this.umid;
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
            if (!(other instanceof SendMessage)) {
                return false;
            }
            SendMessage sendMessage = (SendMessage) other;
            return Intrinsics.m123810e(this.deliveryStatus, sendMessage.deliveryStatus) && Intrinsics.m123810e(this.umid, sendMessage.umid) && Intrinsics.m123810e(this.messageId, sendMessage.messageId) && Intrinsics.m123810e(this.__typename, sendMessage.__typename);
        }

        public int hashCode() {
            int iHashCode = ((this.deliveryStatus.hashCode() * 31) + this.umid.hashCode()) * 31;
            String str = this.messageId;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "SendMessage(deliveryStatus=" + this.deliveryStatus + ", umid=" + this.umid + ", messageId=" + this.messageId + ", __typename=" + this.__typename + ")";
        }
    }

    public SendMessageMutation(@NotNull ContextInput context, @NotNull VirtualAgentControlMessageInput message, @NotNull ConversationContextInput conversationContext, @NotNull AbstractC46506w0<AuthenticationConfigInput> authenticationConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(conversationContext, "conversationContext");
        Intrinsics.checkNotNullParameter(authenticationConfig, "authenticationConfig");
        this.context = context;
        this.message = message;
        this.conversationContext = conversationContext;
        this.authenticationConfig = authenticationConfig;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<AuthenticationConfigInput> m248329a() {
        return this.authenticationConfig;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82130kg.f339381a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ConversationContextInput getConversationContext() {
        return this.conversationContext;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final VirtualAgentControlMessageInput getMessage() {
        return this.message;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m248333a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendMessageMutation)) {
            return false;
        }
        SendMessageMutation sendMessageMutation = (SendMessageMutation) other;
        return Intrinsics.m123810e(this.context, sendMessageMutation.context) && Intrinsics.m123810e(this.message, sendMessageMutation.message) && Intrinsics.m123810e(this.conversationContext, sendMessageMutation.conversationContext) && Intrinsics.m123810e(this.authenticationConfig, sendMessageMutation.authenticationConfig);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.message.hashCode()) * 31) + this.conversationContext.hashCode()) * 31) + this.authenticationConfig.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "5b595727cf8f81001a0e2821f23a4843d49fbe1588d4dd11c480640d2acd4100";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SendMessageMutation";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C79512e1.f327883a.m250688a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82170mg.f339491a.m259893a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SendMessageMutation(context=" + this.context + ", message=" + this.message + ", conversationContext=" + this.conversationContext + ", authenticationConfig=" + this.authenticationConfig + ")";
    }
}
