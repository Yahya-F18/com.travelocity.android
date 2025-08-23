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
import rw3.C66296w0;
import rw3.C66302x2;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 .2\u00020\u0001:\u0002/.B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nBM\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\t\u0010\u000eJ(\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012HÇ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJF\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0018J\u0010\u0010!\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b)\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b*\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b-\u0010\u001d¨\u00060"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/MessageTracking;", "", "", "id", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "partnerId", "participantId", "", "unreadMessageCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/MessageTracking;Lqw3/d;Lpw3/f;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Ljava/lang/Integer;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/vacsdk/vacwebsocket/model/MessageTracking;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "getConversationId", "getPartnerId", "getParticipantId", "Ljava/lang/Integer;", "getUnreadMessageCount", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class MessageTracking {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String conversationId;

    @NotNull
    private final String id;

    @NotNull
    private final String participantId;
    private final String partnerId;
    private final Integer unreadMessageCount;

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/MessageTracking$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/MessageTracking;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<MessageTracking> serializer() {
            return MessageTracking$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated
    public /* synthetic */ MessageTracking(int i14, String str, String str2, String str3, String str4, Integer num, C66281s2 c66281s2) {
        if (11 != (i14 & 11)) {
            C66206d2.m207664a(i14, 11, MessageTracking$$serializer.INSTANCE.getDescriptor());
        }
        this.id = str;
        this.conversationId = str2;
        if ((i14 & 4) == 0) {
            this.partnerId = null;
        } else {
            this.partnerId = str3;
        }
        this.participantId = str4;
        if ((i14 & 16) == 0) {
            this.unreadMessageCount = null;
        } else {
            this.unreadMessageCount = num;
        }
    }

    public static /* synthetic */ MessageTracking copy$default(MessageTracking messageTracking, String str, String str2, String str3, String str4, Integer num, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = messageTracking.id;
        }
        if ((i14 & 2) != 0) {
            str2 = messageTracking.conversationId;
        }
        if ((i14 & 4) != 0) {
            str3 = messageTracking.partnerId;
        }
        if ((i14 & 8) != 0) {
            str4 = messageTracking.participantId;
        }
        if ((i14 & 16) != 0) {
            num = messageTracking.unreadMessageCount;
        }
        Integer num2 = num;
        String str5 = str3;
        return messageTracking.copy(str, str2, str5, str4, num2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(MessageTracking self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196984w(serialDesc, 0, self.id);
        output.mo196984w(serialDesc, 1, self.conversationId);
        if (output.mo196960F(serialDesc, 2) || self.partnerId != null) {
            output.mo196987z(serialDesc, 2, C66302x2.f265857a, self.partnerId);
        }
        output.mo196984w(serialDesc, 3, self.participantId);
        if (!output.mo196960F(serialDesc, 4) && self.unreadMessageCount == null) {
            return;
        }
        output.mo196987z(serialDesc, 4, C66296w0.f265848a, self.unreadMessageCount);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPartnerId() {
        return this.partnerId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getParticipantId() {
        return this.participantId;
    }

    /* renamed from: component5, reason: from getter */
    public final Integer getUnreadMessageCount() {
        return this.unreadMessageCount;
    }

    @NotNull
    public final MessageTracking copy(@NotNull String id4, @NotNull String conversationId, String partnerId, @NotNull String participantId, Integer unreadMessageCount) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        return new MessageTracking(id4, conversationId, partnerId, participantId, unreadMessageCount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageTracking)) {
            return false;
        }
        MessageTracking messageTracking = (MessageTracking) other;
        return Intrinsics.m123810e(this.id, messageTracking.id) && Intrinsics.m123810e(this.conversationId, messageTracking.conversationId) && Intrinsics.m123810e(this.partnerId, messageTracking.partnerId) && Intrinsics.m123810e(this.participantId, messageTracking.participantId) && Intrinsics.m123810e(this.unreadMessageCount, messageTracking.unreadMessageCount);
    }

    @NotNull
    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getParticipantId() {
        return this.participantId;
    }

    public final String getPartnerId() {
        return this.partnerId;
    }

    public final Integer getUnreadMessageCount() {
        return this.unreadMessageCount;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.conversationId.hashCode()) * 31;
        String str = this.partnerId;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.participantId.hashCode()) * 31;
        Integer num = this.unreadMessageCount;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MessageTracking(id=" + this.id + ", conversationId=" + this.conversationId + ", partnerId=" + this.partnerId + ", participantId=" + this.participantId + ", unreadMessageCount=" + this.unreadMessageCount + ')';
    }

    public MessageTracking(@NotNull String id4, @NotNull String conversationId, String str, @NotNull String participantId, Integer num) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        this.id = id4;
        this.conversationId = conversationId;
        this.partnerId = str;
        this.participantId = participantId;
        this.unreadMessageCount = num;
    }

    public /* synthetic */ MessageTracking(String str, String str2, String str3, String str4, Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : str3, str4, (i14 & 16) != 0 ? null : num);
    }
}
