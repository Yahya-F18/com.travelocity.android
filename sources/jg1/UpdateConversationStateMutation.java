package jg1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kg1.C40439j0;
import kg1.C40443l0;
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
import md0.k30;
import md0.m20;
import md0.sd2;
import ng1.C55065h;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: UpdateConversationStateMutation.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003+,(BM\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b+\u0010*R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u0010\u000eR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0006¢\u0006\f\n\u0004\b1\u0010)\u001a\u0004\b1\u0010*¨\u00063"}, m122960d2 = {"Ljg1/h;", "Lma/q0;", "Ljg1/h$b;", "Lma/w0;", "", "author", "authorChannel", "Lmd0/u40;", "context", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "sentDateTime", "<init>", "(Lma/w0;Lma/w0;Lmd0/u40;Ljava/lang/String;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jg1.h, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UpdateConversationStateMutation implements InterfaceC46494q0<Data> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f140491g = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> author;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> authorChannel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String conversationId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> sentDateTime;

    /* compiled from: UpdateConversationStateMutation.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ljg1/h$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jg1.h$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m109380a() {
            return "mutation UpdateConversationState($author: String, $authorChannel: String, $context: ContextInput!, $conversationId: String!, $sentDateTime: String) { updateConversationState(author: $author, authorChannel: $authorChannel, context: $context, conversationId: $conversationId, sentDateTime: $sentDateTime) { conversationId operationStatus state } }";
        }

        public Companion() {
        }
    }

    /* compiled from: UpdateConversationStateMutation.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ljg1/h$b;", "Lma/q0$a;", "Ljg1/h$c;", "updateConversationState", "<init>", "(Ljg1/h$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljg1/h$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljg1/h$c;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jg1.h$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46494q0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final UpdateConversationState updateConversationState;

        public Data(@NotNull UpdateConversationState updateConversationState) {
            Intrinsics.checkNotNullParameter(updateConversationState, "updateConversationState");
            this.updateConversationState = updateConversationState;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UpdateConversationState getUpdateConversationState() {
            return this.updateConversationState;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.updateConversationState, ((Data) other).updateConversationState);
        }

        public int hashCode() {
            return this.updateConversationState.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(updateConversationState=" + this.updateConversationState + ")";
        }
    }

    /* compiled from: UpdateConversationStateMutation.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ljg1/h$c;", "", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "Lmd0/k30;", "operationStatus", "Lmd0/m20;", "state", "<init>", "(Ljava/lang/String;Lmd0/k30;Lmd0/m20;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/k30;", "()Lmd0/k30;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/m20;", "()Lmd0/m20;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jg1.h$c, reason: from toString */
    public static final /* data */ class UpdateConversationState {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String conversationId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final k30 operationStatus;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final m20 state;

        public UpdateConversationState(@NotNull String conversationId, @NotNull k30 operationStatus, @NotNull m20 state) {
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            Intrinsics.checkNotNullParameter(operationStatus, "operationStatus");
            Intrinsics.checkNotNullParameter(state, "state");
            this.conversationId = conversationId;
            this.operationStatus = operationStatus;
            this.state = state;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getConversationId() {
            return this.conversationId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final k30 getOperationStatus() {
            return this.operationStatus;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final m20 getState() {
            return this.state;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdateConversationState)) {
                return false;
            }
            UpdateConversationState updateConversationState = (UpdateConversationState) other;
            return Intrinsics.m123810e(this.conversationId, updateConversationState.conversationId) && this.operationStatus == updateConversationState.operationStatus && this.state == updateConversationState.state;
        }

        public int hashCode() {
            return (((this.conversationId.hashCode() * 31) + this.operationStatus.hashCode()) * 31) + this.state.hashCode();
        }

        @NotNull
        public String toString() {
            return "UpdateConversationState(conversationId=" + this.conversationId + ", operationStatus=" + this.operationStatus + ", state=" + this.state + ")";
        }
    }

    public UpdateConversationStateMutation(@NotNull AbstractC46506w0<String> author, @NotNull AbstractC46506w0<String> authorChannel, @NotNull ContextInput context, @NotNull String conversationId, @NotNull AbstractC46506w0<String> sentDateTime) {
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(authorChannel, "authorChannel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(sentDateTime, "sentDateTime");
        this.author = author;
        this.authorChannel = authorChannel;
        this.context = context;
        this.conversationId = conversationId;
        this.sentDateTime = sentDateTime;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m109375a() {
        return this.author;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C40439j0.f157312a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m109376b() {
        return this.authorChannel;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m109380a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m109379e() {
        return this.sentDateTime;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpdateConversationStateMutation)) {
            return false;
        }
        UpdateConversationStateMutation updateConversationStateMutation = (UpdateConversationStateMutation) other;
        return Intrinsics.m123810e(this.author, updateConversationStateMutation.author) && Intrinsics.m123810e(this.authorChannel, updateConversationStateMutation.authorChannel) && Intrinsics.m123810e(this.context, updateConversationStateMutation.context) && Intrinsics.m123810e(this.conversationId, updateConversationStateMutation.conversationId) && Intrinsics.m123810e(this.sentDateTime, updateConversationStateMutation.sentDateTime);
    }

    public int hashCode() {
        return (((((((this.author.hashCode() * 31) + this.authorChannel.hashCode()) * 31) + this.context.hashCode()) * 31) + this.conversationId.hashCode()) * 31) + this.sentDateTime.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "0b3aea8706b2928dd2a1c85a3b914a48e92160fcfdfa4e9d94f97a3b487bc642";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "UpdateConversationState";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", sd2.INSTANCE.m157761a()).m146486e(C55065h.f217878a.m171310a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C40443l0.f157322a.m121443a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "UpdateConversationStateMutation(author=" + this.author + ", authorChannel=" + this.authorChannel + ", context=" + this.context + ", conversationId=" + this.conversationId + ", sentDateTime=" + this.sentDateTime + ")";
    }
}
