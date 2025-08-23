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
import rw3.C66302x2;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002-,B;\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tBM\b\u0017\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ(\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012HÇ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0018J\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0018JH\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0018J\u0010\u0010 \u001a\u00020\nHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b)\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b*\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b+\u0010\u0018¨\u0006."}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/ConversationRead;", "", "", "partnerId", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "author", "authorChannel", "messageTrackingId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/ConversationRead;Lqw3/d;Lpw3/f;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/vacsdk/vacwebsocket/model/ConversationRead;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getPartnerId", "getConversationId", "getAuthor", "getAuthorChannel", "getMessageTrackingId", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class ConversationRead {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String author;
    private final String authorChannel;

    @NotNull
    private final String conversationId;
    private final String messageTrackingId;
    private final String partnerId;

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/ConversationRead$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/ConversationRead;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<ConversationRead> serializer() {
            return ConversationRead$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated
    public /* synthetic */ ConversationRead(int i14, String str, String str2, String str3, String str4, String str5, C66281s2 c66281s2) {
        if (6 != (i14 & 6)) {
            C66206d2.m207664a(i14, 6, ConversationRead$$serializer.INSTANCE.getDescriptor());
        }
        if ((i14 & 1) == 0) {
            this.partnerId = null;
        } else {
            this.partnerId = str;
        }
        this.conversationId = str2;
        this.author = str3;
        if ((i14 & 8) == 0) {
            this.authorChannel = null;
        } else {
            this.authorChannel = str4;
        }
        if ((i14 & 16) == 0) {
            this.messageTrackingId = null;
        } else {
            this.messageTrackingId = str5;
        }
    }

    public static /* synthetic */ ConversationRead copy$default(ConversationRead conversationRead, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = conversationRead.partnerId;
        }
        if ((i14 & 2) != 0) {
            str2 = conversationRead.conversationId;
        }
        if ((i14 & 4) != 0) {
            str3 = conversationRead.author;
        }
        if ((i14 & 8) != 0) {
            str4 = conversationRead.authorChannel;
        }
        if ((i14 & 16) != 0) {
            str5 = conversationRead.messageTrackingId;
        }
        String str6 = str5;
        String str7 = str3;
        return conversationRead.copy(str, str2, str7, str4, str6);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(ConversationRead self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        if (output.mo196960F(serialDesc, 0) || self.partnerId != null) {
            output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.partnerId);
        }
        output.mo196984w(serialDesc, 1, self.conversationId);
        output.mo196984w(serialDesc, 2, self.author);
        if (output.mo196960F(serialDesc, 3) || self.authorChannel != null) {
            output.mo196987z(serialDesc, 3, C66302x2.f265857a, self.authorChannel);
        }
        if (!output.mo196960F(serialDesc, 4) && self.messageTrackingId == null) {
            return;
        }
        output.mo196987z(serialDesc, 4, C66302x2.f265857a, self.messageTrackingId);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPartnerId() {
        return this.partnerId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAuthorChannel() {
        return this.authorChannel;
    }

    /* renamed from: component5, reason: from getter */
    public final String getMessageTrackingId() {
        return this.messageTrackingId;
    }

    @NotNull
    public final ConversationRead copy(String partnerId, @NotNull String conversationId, @NotNull String author, String authorChannel, String messageTrackingId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(author, "author");
        return new ConversationRead(partnerId, conversationId, author, authorChannel, messageTrackingId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationRead)) {
            return false;
        }
        ConversationRead conversationRead = (ConversationRead) other;
        return Intrinsics.m123810e(this.partnerId, conversationRead.partnerId) && Intrinsics.m123810e(this.conversationId, conversationRead.conversationId) && Intrinsics.m123810e(this.author, conversationRead.author) && Intrinsics.m123810e(this.authorChannel, conversationRead.authorChannel) && Intrinsics.m123810e(this.messageTrackingId, conversationRead.messageTrackingId);
    }

    @NotNull
    public final String getAuthor() {
        return this.author;
    }

    public final String getAuthorChannel() {
        return this.authorChannel;
    }

    @NotNull
    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getMessageTrackingId() {
        return this.messageTrackingId;
    }

    public final String getPartnerId() {
        return this.partnerId;
    }

    public int hashCode() {
        String str = this.partnerId;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.conversationId.hashCode()) * 31) + this.author.hashCode()) * 31;
        String str2 = this.authorChannel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.messageTrackingId;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ConversationRead(partnerId=" + this.partnerId + ", conversationId=" + this.conversationId + ", author=" + this.author + ", authorChannel=" + this.authorChannel + ", messageTrackingId=" + this.messageTrackingId + ')';
    }

    public ConversationRead(String str, @NotNull String conversationId, @NotNull String author, String str2, String str3) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(author, "author");
        this.partnerId = str;
        this.conversationId = conversationId;
        this.author = author;
        this.authorChannel = str2;
        this.messageTrackingId = str3;
    }

    public /* synthetic */ ConversationRead(String str, String str2, String str3, String str4, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, str2, str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5);
    }
}
