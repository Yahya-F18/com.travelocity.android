package com.vacsdk.vacwebsocket.model;

import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66281s2;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB9\b\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ(\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011HÇ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ0\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u001a¨\u0006+"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/Conversation;", "", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "partnerId", "Lcom/vacsdk/vacwebsocket/model/ConversationClosed;", "conversationClosed", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/ConversationClosed;)V", "", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/ConversationClosed;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/Conversation;Lqw3/d;Lpw3/f;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/vacsdk/vacwebsocket/model/ConversationClosed;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/ConversationClosed;)Lcom/vacsdk/vacwebsocket/model/Conversation;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getConversationId", "getPartnerId", "Lcom/vacsdk/vacwebsocket/model/ConversationClosed;", "getConversationClosed", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class Conversation {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final ConversationClosed conversationClosed;

    @NotNull
    private final String conversationId;

    @NotNull
    private final String partnerId;

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/Conversation$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/Conversation;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<Conversation> serializer() {
            return Conversation$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated
    public /* synthetic */ Conversation(int i14, String str, String str2, ConversationClosed conversationClosed, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, Conversation$$serializer.INSTANCE.getDescriptor());
        }
        this.conversationId = str;
        this.partnerId = str2;
        if ((i14 & 4) == 0) {
            this.conversationClosed = null;
        } else {
            this.conversationClosed = conversationClosed;
        }
    }

    public static /* synthetic */ Conversation copy$default(Conversation conversation, String str, String str2, ConversationClosed conversationClosed, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = conversation.conversationId;
        }
        if ((i14 & 2) != 0) {
            str2 = conversation.partnerId;
        }
        if ((i14 & 4) != 0) {
            conversationClosed = conversation.conversationClosed;
        }
        return conversation.copy(str, str2, conversationClosed);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(Conversation self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196984w(serialDesc, 0, self.conversationId);
        output.mo196984w(serialDesc, 1, self.partnerId);
        if (!output.mo196960F(serialDesc, 2) && self.conversationClosed == null) {
            return;
        }
        output.mo196987z(serialDesc, 2, ConversationClosed$$serializer.INSTANCE, self.conversationClosed);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPartnerId() {
        return this.partnerId;
    }

    /* renamed from: component3, reason: from getter */
    public final ConversationClosed getConversationClosed() {
        return this.conversationClosed;
    }

    @NotNull
    public final Conversation copy(@NotNull String conversationId, @NotNull String partnerId, ConversationClosed conversationClosed) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        return new Conversation(conversationId, partnerId, conversationClosed);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Conversation)) {
            return false;
        }
        Conversation conversation = (Conversation) other;
        return Intrinsics.m123810e(this.conversationId, conversation.conversationId) && Intrinsics.m123810e(this.partnerId, conversation.partnerId) && Intrinsics.m123810e(this.conversationClosed, conversation.conversationClosed);
    }

    public final ConversationClosed getConversationClosed() {
        return this.conversationClosed;
    }

    @NotNull
    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    public final String getPartnerId() {
        return this.partnerId;
    }

    public int hashCode() {
        int iHashCode = ((this.conversationId.hashCode() * 31) + this.partnerId.hashCode()) * 31;
        ConversationClosed conversationClosed = this.conversationClosed;
        return iHashCode + (conversationClosed == null ? 0 : conversationClosed.hashCode());
    }

    @NotNull
    public String toString() {
        return "Conversation(conversationId=" + this.conversationId + ", partnerId=" + this.partnerId + ", conversationClosed=" + this.conversationClosed + ')';
    }

    public Conversation(@NotNull String conversationId, @NotNull String partnerId, ConversationClosed conversationClosed) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        this.conversationId = conversationId;
        this.partnerId = partnerId;
        this.conversationClosed = conversationClosed;
    }

    public /* synthetic */ Conversation(String str, String str2, ConversationClosed conversationClosed, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : conversationClosed);
    }
}
