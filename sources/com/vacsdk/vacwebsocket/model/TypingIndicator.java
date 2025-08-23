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
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001f\b\u0087\b\u0018\u0000 42\u00020\u0001:\u000254B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\fB_\b\u0017\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J(\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015HÇ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001bJ\u0010\u0010 \u001a\u00020\bHÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001bJV\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u001bJ\u0010\u0010&\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b-\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b.\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b/\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b0\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b2\u0010!R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b3\u0010\u001b¨\u00066"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/TypingIndicator;", "", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "eventId", "author", "authorChannel", "sentDateTime", "", "start", "partnerId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/TypingIndicator;Lqw3/d;Lpw3/f;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Z", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lcom/vacsdk/vacwebsocket/model/TypingIndicator;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getConversationId", "getEventId", "getAuthor", "getAuthorChannel", "getSentDateTime", "Z", "getStart", "getPartnerId", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class TypingIndicator {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String author;

    @NotNull
    private final String authorChannel;

    @NotNull
    private final String conversationId;

    @NotNull
    private final String eventId;

    @NotNull
    private final String partnerId;

    @NotNull
    private final String sentDateTime;
    private final boolean start;

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/TypingIndicator$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/TypingIndicator;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<TypingIndicator> serializer() {
            return TypingIndicator$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated
    public /* synthetic */ TypingIndicator(int i14, String str, String str2, String str3, String str4, String str5, boolean z14, String str6, C66281s2 c66281s2) {
        if (127 != (i14 & 127)) {
            C66206d2.m207664a(i14, 127, TypingIndicator$$serializer.INSTANCE.getDescriptor());
        }
        this.conversationId = str;
        this.eventId = str2;
        this.author = str3;
        this.authorChannel = str4;
        this.sentDateTime = str5;
        this.start = z14;
        this.partnerId = str6;
    }

    public static /* synthetic */ TypingIndicator copy$default(TypingIndicator typingIndicator, String str, String str2, String str3, String str4, String str5, boolean z14, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = typingIndicator.conversationId;
        }
        if ((i14 & 2) != 0) {
            str2 = typingIndicator.eventId;
        }
        if ((i14 & 4) != 0) {
            str3 = typingIndicator.author;
        }
        if ((i14 & 8) != 0) {
            str4 = typingIndicator.authorChannel;
        }
        if ((i14 & 16) != 0) {
            str5 = typingIndicator.sentDateTime;
        }
        if ((i14 & 32) != 0) {
            z14 = typingIndicator.start;
        }
        if ((i14 & 64) != 0) {
            str6 = typingIndicator.partnerId;
        }
        boolean z15 = z14;
        String str7 = str6;
        String str8 = str5;
        String str9 = str3;
        return typingIndicator.copy(str, str2, str9, str4, str8, z15, str7);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(TypingIndicator self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196984w(serialDesc, 0, self.conversationId);
        output.mo196984w(serialDesc, 1, self.eventId);
        output.mo196984w(serialDesc, 2, self.author);
        output.mo196984w(serialDesc, 3, self.authorChannel);
        output.mo196984w(serialDesc, 4, self.sentDateTime);
        output.mo196970i(serialDesc, 5, self.start);
        output.mo196984w(serialDesc, 6, self.partnerId);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getEventId() {
        return this.eventId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getAuthorChannel() {
        return this.authorChannel;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getSentDateTime() {
        return this.sentDateTime;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getStart() {
        return this.start;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getPartnerId() {
        return this.partnerId;
    }

    @NotNull
    public final TypingIndicator copy(@NotNull String conversationId, @NotNull String eventId, @NotNull String author, @NotNull String authorChannel, @NotNull String sentDateTime, boolean start, @NotNull String partnerId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(authorChannel, "authorChannel");
        Intrinsics.checkNotNullParameter(sentDateTime, "sentDateTime");
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        return new TypingIndicator(conversationId, eventId, author, authorChannel, sentDateTime, start, partnerId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypingIndicator)) {
            return false;
        }
        TypingIndicator typingIndicator = (TypingIndicator) other;
        return Intrinsics.m123810e(this.conversationId, typingIndicator.conversationId) && Intrinsics.m123810e(this.eventId, typingIndicator.eventId) && Intrinsics.m123810e(this.author, typingIndicator.author) && Intrinsics.m123810e(this.authorChannel, typingIndicator.authorChannel) && Intrinsics.m123810e(this.sentDateTime, typingIndicator.sentDateTime) && this.start == typingIndicator.start && Intrinsics.m123810e(this.partnerId, typingIndicator.partnerId);
    }

    @NotNull
    public final String getAuthor() {
        return this.author;
    }

    @NotNull
    public final String getAuthorChannel() {
        return this.authorChannel;
    }

    @NotNull
    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    public final String getEventId() {
        return this.eventId;
    }

    @NotNull
    public final String getPartnerId() {
        return this.partnerId;
    }

    @NotNull
    public final String getSentDateTime() {
        return this.sentDateTime;
    }

    public final boolean getStart() {
        return this.start;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((((((this.conversationId.hashCode() * 31) + this.eventId.hashCode()) * 31) + this.author.hashCode()) * 31) + this.authorChannel.hashCode()) * 31) + this.sentDateTime.hashCode()) * 31;
        boolean z14 = this.start;
        int i14 = z14;
        if (z14 != 0) {
            i14 = 1;
        }
        return ((iHashCode + i14) * 31) + this.partnerId.hashCode();
    }

    @NotNull
    public String toString() {
        return "TypingIndicator(conversationId=" + this.conversationId + ", eventId=" + this.eventId + ", author=" + this.author + ", authorChannel=" + this.authorChannel + ", sentDateTime=" + this.sentDateTime + ", start=" + this.start + ", partnerId=" + this.partnerId + ')';
    }

    public TypingIndicator(@NotNull String conversationId, @NotNull String eventId, @NotNull String author, @NotNull String authorChannel, @NotNull String sentDateTime, boolean z14, @NotNull String partnerId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(authorChannel, "authorChannel");
        Intrinsics.checkNotNullParameter(sentDateTime, "sentDateTime");
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        this.conversationId = conversationId;
        this.eventId = eventId;
        this.author = author;
        this.authorChannel = authorChannel;
        this.sentDateTime = sentDateTime;
        this.start = z14;
        this.partnerId = partnerId;
    }
}
