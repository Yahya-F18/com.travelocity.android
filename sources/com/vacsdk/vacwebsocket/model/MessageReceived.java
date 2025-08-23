package com.vacsdk.vacwebsocket.model;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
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
import rw3.C66302x2;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 52\u00020\u0001:\u000265BG\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fBa\b\u0017\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J(\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015HÇ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u001bJ\u0010\u0010!\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b!\u0010\"JZ\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u001bJ\u0010\u0010&\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020)2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010,\u001a\u0004\b.\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b/\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b0\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b1\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010,\u001a\u0004\b2\u0010\u001bR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b4\u0010\"¨\u00067"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/MessageReceived;", "", "", "messageId", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "partnerId", "messageAuthor", "messageAuthorChannel", "timeStamp", "Lcom/vacsdk/vacwebsocket/model/Message;", GrowthMobileProviderImpl.MESSAGE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/Message;)V", "", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/Message;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/MessageReceived;Lqw3/d;Lpw3/f;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Lcom/vacsdk/vacwebsocket/model/Message;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/Message;)Lcom/vacsdk/vacwebsocket/model/MessageReceived;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMessageId", "getConversationId", "getPartnerId", "getMessageAuthor", "getMessageAuthorChannel", "getTimeStamp", "Lcom/vacsdk/vacwebsocket/model/Message;", "getMessage", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class MessageReceived {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String conversationId;

    @NotNull
    private final Message message;

    @NotNull
    private final String messageAuthor;
    private final String messageAuthorChannel;
    private final String messageId;

    @NotNull
    private final String partnerId;

    @NotNull
    private final String timeStamp;

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/MessageReceived$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/MessageReceived;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<MessageReceived> serializer() {
            return MessageReceived$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated
    public /* synthetic */ MessageReceived(int i14, String str, String str2, String str3, String str4, String str5, String str6, Message message, C66281s2 c66281s2) {
        if (110 != (i14 & 110)) {
            C66206d2.m207664a(i14, 110, MessageReceived$$serializer.INSTANCE.getDescriptor());
        }
        if ((i14 & 1) == 0) {
            this.messageId = null;
        } else {
            this.messageId = str;
        }
        this.conversationId = str2;
        this.partnerId = str3;
        this.messageAuthor = str4;
        if ((i14 & 16) == 0) {
            this.messageAuthorChannel = null;
        } else {
            this.messageAuthorChannel = str5;
        }
        this.timeStamp = str6;
        this.message = message;
    }

    public static /* synthetic */ MessageReceived copy$default(MessageReceived messageReceived, String str, String str2, String str3, String str4, String str5, String str6, Message message, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = messageReceived.messageId;
        }
        if ((i14 & 2) != 0) {
            str2 = messageReceived.conversationId;
        }
        if ((i14 & 4) != 0) {
            str3 = messageReceived.partnerId;
        }
        if ((i14 & 8) != 0) {
            str4 = messageReceived.messageAuthor;
        }
        if ((i14 & 16) != 0) {
            str5 = messageReceived.messageAuthorChannel;
        }
        if ((i14 & 32) != 0) {
            str6 = messageReceived.timeStamp;
        }
        if ((i14 & 64) != 0) {
            message = messageReceived.message;
        }
        String str7 = str6;
        Message message2 = message;
        String str8 = str5;
        String str9 = str3;
        return messageReceived.copy(str, str2, str9, str4, str8, str7, message2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(MessageReceived self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        if (output.mo196960F(serialDesc, 0) || self.messageId != null) {
            output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.messageId);
        }
        output.mo196984w(serialDesc, 1, self.conversationId);
        output.mo196984w(serialDesc, 2, self.partnerId);
        output.mo196984w(serialDesc, 3, self.messageAuthor);
        if (output.mo196960F(serialDesc, 4) || self.messageAuthorChannel != null) {
            output.mo196987z(serialDesc, 4, C66302x2.f265857a, self.messageAuthorChannel);
        }
        output.mo196984w(serialDesc, 5, self.timeStamp);
        output.mo196976o(serialDesc, 6, Message$$serializer.INSTANCE, self.message);
    }

    /* renamed from: component1, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPartnerId() {
        return this.partnerId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getMessageAuthor() {
        return this.messageAuthor;
    }

    /* renamed from: component5, reason: from getter */
    public final String getMessageAuthorChannel() {
        return this.messageAuthorChannel;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getTimeStamp() {
        return this.timeStamp;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final Message getMessage() {
        return this.message;
    }

    @NotNull
    public final MessageReceived copy(String messageId, @NotNull String conversationId, @NotNull String partnerId, @NotNull String messageAuthor, String messageAuthorChannel, @NotNull String timeStamp, @NotNull Message message) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        Intrinsics.checkNotNullParameter(messageAuthor, "messageAuthor");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(message, "message");
        return new MessageReceived(messageId, conversationId, partnerId, messageAuthor, messageAuthorChannel, timeStamp, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageReceived)) {
            return false;
        }
        MessageReceived messageReceived = (MessageReceived) other;
        return Intrinsics.m123810e(this.messageId, messageReceived.messageId) && Intrinsics.m123810e(this.conversationId, messageReceived.conversationId) && Intrinsics.m123810e(this.partnerId, messageReceived.partnerId) && Intrinsics.m123810e(this.messageAuthor, messageReceived.messageAuthor) && Intrinsics.m123810e(this.messageAuthorChannel, messageReceived.messageAuthorChannel) && Intrinsics.m123810e(this.timeStamp, messageReceived.timeStamp) && Intrinsics.m123810e(this.message, messageReceived.message);
    }

    @NotNull
    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    public final Message getMessage() {
        return this.message;
    }

    @NotNull
    public final String getMessageAuthor() {
        return this.messageAuthor;
    }

    public final String getMessageAuthorChannel() {
        return this.messageAuthorChannel;
    }

    public final String getMessageId() {
        return this.messageId;
    }

    @NotNull
    public final String getPartnerId() {
        return this.partnerId;
    }

    @NotNull
    public final String getTimeStamp() {
        return this.timeStamp;
    }

    public int hashCode() {
        String str = this.messageId;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.conversationId.hashCode()) * 31) + this.partnerId.hashCode()) * 31) + this.messageAuthor.hashCode()) * 31;
        String str2 = this.messageAuthorChannel;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.timeStamp.hashCode()) * 31) + this.message.hashCode();
    }

    @NotNull
    public String toString() {
        return "MessageReceived(messageId=" + this.messageId + ", conversationId=" + this.conversationId + ", partnerId=" + this.partnerId + ", messageAuthor=" + this.messageAuthor + ", messageAuthorChannel=" + this.messageAuthorChannel + ", timeStamp=" + this.timeStamp + ", message=" + this.message + ')';
    }

    public MessageReceived(String str, @NotNull String conversationId, @NotNull String partnerId, @NotNull String messageAuthor, String str2, @NotNull String timeStamp, @NotNull Message message) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        Intrinsics.checkNotNullParameter(messageAuthor, "messageAuthor");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        Intrinsics.checkNotNullParameter(message, "message");
        this.messageId = str;
        this.conversationId = conversationId;
        this.partnerId = partnerId;
        this.messageAuthor = messageAuthor;
        this.messageAuthorChannel = str2;
        this.timeStamp = timeStamp;
        this.message = message;
    }

    public /* synthetic */ MessageReceived(String str, String str2, String str3, String str4, String str5, String str6, Message message, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, str2, str3, str4, (i14 & 16) != 0 ? null : str5, str6, message);
    }
}
