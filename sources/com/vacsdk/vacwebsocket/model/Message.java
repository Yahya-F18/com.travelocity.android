package com.vacsdk.vacwebsocket.model;

import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66195b1;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u0000 Q2\u00020\u0001:\u0002RQB\u0099\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u0016B±\u0001\b\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u001a\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u0015\u0010\u001bJ(\u0010\"\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001fHÇ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010%J\u0010\u0010'\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b'\u0010%J\u0010\u0010(\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b(\u0010%J\u0010\u0010)\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b)\u0010%J\u0010\u0010*\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b,\u0010-J$\u0010.\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\rHÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b0\u00101J\u001e\u00102\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b4\u0010%J\u0012\u00105\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b5\u0010%J°\u0001\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u001c\b\u0002\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b8\u0010%J\u0010\u00109\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b9\u0010:J\u001a\u0010=\u001a\u00020<2\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b=\u0010>R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010?\u001a\u0004\b@\u0010%R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010?\u001a\u0004\bA\u0010%R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010?\u001a\u0004\bB\u0010%R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010?\u001a\u0004\bC\u0010%R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010?\u001a\u0004\bD\u0010%R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010E\u001a\u0004\bF\u0010+R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010G\u001a\u0004\bH\u0010-R+\u0010\u000e\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0018\u00010\fj\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001`\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010I\u001a\u0004\bJ\u0010/R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010K\u001a\u0004\bL\u00101R%\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010M\u001a\u0004\bN\u00103R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010?\u001a\u0004\bO\u0010%R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010?\u001a\u0004\bP\u0010%¨\u0006S"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/Message;", "", "", "messageId", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "author", "authorChannel", "partnerId", "Lcom/vacsdk/vacwebsocket/model/MessageData;", "data", "Lcom/vacsdk/vacwebsocket/model/MessageMeta;", "meta", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "mentionedParticipants", "Lcom/vacsdk/vacwebsocket/model/MessageDestination;", "destination", "", C20314k.a.f69536h, "referenceMessageId", "originalAuthor", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/MessageData;Lcom/vacsdk/vacwebsocket/model/MessageMeta;Ljava/util/ArrayList;Lcom/vacsdk/vacwebsocket/model/MessageDestination;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V", "", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/MessageData;Lcom/vacsdk/vacwebsocket/model/MessageMeta;Ljava/util/ArrayList;Lcom/vacsdk/vacwebsocket/model/MessageDestination;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/Message;Lqw3/d;Lpw3/f;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "()Lcom/vacsdk/vacwebsocket/model/MessageData;", "component7", "()Lcom/vacsdk/vacwebsocket/model/MessageMeta;", "component8", "()Ljava/util/ArrayList;", "component9", "()Lcom/vacsdk/vacwebsocket/model/MessageDestination;", "component10", "()Ljava/util/Map;", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/MessageData;Lcom/vacsdk/vacwebsocket/model/MessageMeta;Ljava/util/ArrayList;Lcom/vacsdk/vacwebsocket/model/MessageDestination;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Lcom/vacsdk/vacwebsocket/model/Message;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getMessageId", "getConversationId", "getAuthor", "getAuthorChannel", "getPartnerId", "Lcom/vacsdk/vacwebsocket/model/MessageData;", "getData", "Lcom/vacsdk/vacwebsocket/model/MessageMeta;", "getMeta", "Ljava/util/ArrayList;", "getMentionedParticipants", "Lcom/vacsdk/vacwebsocket/model/MessageDestination;", "getDestination", "Ljava/util/Map;", "getAttributes", "getReferenceMessageId", "getOriginalAuthor", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class Message {

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final Map<String, String> attributes;

    @NotNull
    private final String author;

    @NotNull
    private final String authorChannel;

    @NotNull
    private final String conversationId;

    @NotNull
    private final MessageData data;
    private final MessageDestination destination;
    private final ArrayList<String> mentionedParticipants;

    @NotNull
    private final String messageId;

    @NotNull
    private final MessageMeta meta;
    private final String originalAuthor;

    @NotNull
    private final String partnerId;
    private final String referenceMessageId;

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/Message$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/Message;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<Message> serializer() {
            return Message$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        C66302x2 c66302x2 = C66302x2.f265857a;
        $childSerializers = new InterfaceC56343d[]{null, null, null, null, null, null, null, new C66213f(c66302x2), null, new C66195b1(c66302x2, c66302x2), null, null};
    }

    @Deprecated
    public /* synthetic */ Message(int i14, String str, String str2, String str3, String str4, String str5, MessageData messageData, MessageMeta messageMeta, ArrayList arrayList, MessageDestination messageDestination, Map map, String str6, String str7, C66281s2 c66281s2) {
        if (127 != (i14 & 127)) {
            C66206d2.m207664a(i14, 127, Message$$serializer.INSTANCE.getDescriptor());
        }
        this.messageId = str;
        this.conversationId = str2;
        this.author = str3;
        this.authorChannel = str4;
        this.partnerId = str5;
        this.data = messageData;
        this.meta = messageMeta;
        if ((i14 & 128) == 0) {
            this.mentionedParticipants = null;
        } else {
            this.mentionedParticipants = arrayList;
        }
        if ((i14 & 256) == 0) {
            this.destination = null;
        } else {
            this.destination = messageDestination;
        }
        if ((i14 & 512) == 0) {
            this.attributes = null;
        } else {
            this.attributes = map;
        }
        if ((i14 & 1024) == 0) {
            this.referenceMessageId = null;
        } else {
            this.referenceMessageId = str6;
        }
        if ((i14 & 2048) == 0) {
            this.originalAuthor = null;
        } else {
            this.originalAuthor = str7;
        }
    }

    public static /* synthetic */ Message copy$default(Message message, String str, String str2, String str3, String str4, String str5, MessageData messageData, MessageMeta messageMeta, ArrayList arrayList, MessageDestination messageDestination, Map map, String str6, String str7, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = message.messageId;
        }
        if ((i14 & 2) != 0) {
            str2 = message.conversationId;
        }
        if ((i14 & 4) != 0) {
            str3 = message.author;
        }
        if ((i14 & 8) != 0) {
            str4 = message.authorChannel;
        }
        if ((i14 & 16) != 0) {
            str5 = message.partnerId;
        }
        if ((i14 & 32) != 0) {
            messageData = message.data;
        }
        if ((i14 & 64) != 0) {
            messageMeta = message.meta;
        }
        if ((i14 & 128) != 0) {
            arrayList = message.mentionedParticipants;
        }
        if ((i14 & 256) != 0) {
            messageDestination = message.destination;
        }
        if ((i14 & 512) != 0) {
            map = message.attributes;
        }
        if ((i14 & 1024) != 0) {
            str6 = message.referenceMessageId;
        }
        if ((i14 & 2048) != 0) {
            str7 = message.originalAuthor;
        }
        String str8 = str6;
        String str9 = str7;
        MessageDestination messageDestination2 = messageDestination;
        Map map2 = map;
        MessageMeta messageMeta2 = messageMeta;
        ArrayList arrayList2 = arrayList;
        String str10 = str5;
        MessageData messageData2 = messageData;
        return message.copy(str, str2, str3, str4, str10, messageData2, messageMeta2, arrayList2, messageDestination2, map2, str8, str9);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(Message self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196984w(serialDesc, 0, self.messageId);
        output.mo196984w(serialDesc, 1, self.conversationId);
        output.mo196984w(serialDesc, 2, self.author);
        output.mo196984w(serialDesc, 3, self.authorChannel);
        output.mo196984w(serialDesc, 4, self.partnerId);
        output.mo196976o(serialDesc, 5, MessageData$$serializer.INSTANCE, self.data);
        output.mo196976o(serialDesc, 6, MessageMeta$$serializer.INSTANCE, self.meta);
        if (output.mo196960F(serialDesc, 7) || self.mentionedParticipants != null) {
            output.mo196987z(serialDesc, 7, interfaceC56343dArr[7], self.mentionedParticipants);
        }
        if (output.mo196960F(serialDesc, 8) || self.destination != null) {
            output.mo196987z(serialDesc, 8, MessageDestination$$serializer.INSTANCE, self.destination);
        }
        if (output.mo196960F(serialDesc, 9) || self.attributes != null) {
            output.mo196987z(serialDesc, 9, interfaceC56343dArr[9], self.attributes);
        }
        if (output.mo196960F(serialDesc, 10) || self.referenceMessageId != null) {
            output.mo196987z(serialDesc, 10, C66302x2.f265857a, self.referenceMessageId);
        }
        if (!output.mo196960F(serialDesc, 11) && self.originalAuthor == null) {
            return;
        }
        output.mo196987z(serialDesc, 11, C66302x2.f265857a, self.originalAuthor);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    public final Map<String, String> component10() {
        return this.attributes;
    }

    /* renamed from: component11, reason: from getter */
    public final String getReferenceMessageId() {
        return this.referenceMessageId;
    }

    /* renamed from: component12, reason: from getter */
    public final String getOriginalAuthor() {
        return this.originalAuthor;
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

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getAuthorChannel() {
        return this.authorChannel;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getPartnerId() {
        return this.partnerId;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final MessageData getData() {
        return this.data;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final MessageMeta getMeta() {
        return this.meta;
    }

    public final ArrayList<String> component8() {
        return this.mentionedParticipants;
    }

    /* renamed from: component9, reason: from getter */
    public final MessageDestination getDestination() {
        return this.destination;
    }

    @NotNull
    public final Message copy(@NotNull String messageId, @NotNull String conversationId, @NotNull String author, @NotNull String authorChannel, @NotNull String partnerId, @NotNull MessageData data, @NotNull MessageMeta meta, ArrayList<String> mentionedParticipants, MessageDestination destination, Map<String, String> attributes, String referenceMessageId, String originalAuthor) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(authorChannel, "authorChannel");
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(meta, "meta");
        return new Message(messageId, conversationId, author, authorChannel, partnerId, data, meta, mentionedParticipants, destination, attributes, referenceMessageId, originalAuthor);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Message)) {
            return false;
        }
        Message message = (Message) other;
        return Intrinsics.m123810e(this.messageId, message.messageId) && Intrinsics.m123810e(this.conversationId, message.conversationId) && Intrinsics.m123810e(this.author, message.author) && Intrinsics.m123810e(this.authorChannel, message.authorChannel) && Intrinsics.m123810e(this.partnerId, message.partnerId) && Intrinsics.m123810e(this.data, message.data) && Intrinsics.m123810e(this.meta, message.meta) && Intrinsics.m123810e(this.mentionedParticipants, message.mentionedParticipants) && Intrinsics.m123810e(this.destination, message.destination) && Intrinsics.m123810e(this.attributes, message.attributes) && Intrinsics.m123810e(this.referenceMessageId, message.referenceMessageId) && Intrinsics.m123810e(this.originalAuthor, message.originalAuthor);
    }

    public final Map<String, String> getAttributes() {
        return this.attributes;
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
    public final MessageData getData() {
        return this.data;
    }

    public final MessageDestination getDestination() {
        return this.destination;
    }

    public final ArrayList<String> getMentionedParticipants() {
        return this.mentionedParticipants;
    }

    @NotNull
    public final String getMessageId() {
        return this.messageId;
    }

    @NotNull
    public final MessageMeta getMeta() {
        return this.meta;
    }

    public final String getOriginalAuthor() {
        return this.originalAuthor;
    }

    @NotNull
    public final String getPartnerId() {
        return this.partnerId;
    }

    public final String getReferenceMessageId() {
        return this.referenceMessageId;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((this.messageId.hashCode() * 31) + this.conversationId.hashCode()) * 31) + this.author.hashCode()) * 31) + this.authorChannel.hashCode()) * 31) + this.partnerId.hashCode()) * 31) + this.data.hashCode()) * 31) + this.meta.hashCode()) * 31;
        ArrayList<String> arrayList = this.mentionedParticipants;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        MessageDestination messageDestination = this.destination;
        int iHashCode3 = (iHashCode2 + (messageDestination == null ? 0 : messageDestination.hashCode())) * 31;
        Map<String, String> map = this.attributes;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.referenceMessageId;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.originalAuthor;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Message(messageId=" + this.messageId + ", conversationId=" + this.conversationId + ", author=" + this.author + ", authorChannel=" + this.authorChannel + ", partnerId=" + this.partnerId + ", data=" + this.data + ", meta=" + this.meta + ", mentionedParticipants=" + this.mentionedParticipants + ", destination=" + this.destination + ", attributes=" + this.attributes + ", referenceMessageId=" + this.referenceMessageId + ", originalAuthor=" + this.originalAuthor + ')';
    }

    public Message(@NotNull String messageId, @NotNull String conversationId, @NotNull String author, @NotNull String authorChannel, @NotNull String partnerId, @NotNull MessageData data, @NotNull MessageMeta meta, ArrayList<String> arrayList, MessageDestination messageDestination, Map<String, String> map, String str, String str2) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(authorChannel, "authorChannel");
        Intrinsics.checkNotNullParameter(partnerId, "partnerId");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(meta, "meta");
        this.messageId = messageId;
        this.conversationId = conversationId;
        this.author = author;
        this.authorChannel = authorChannel;
        this.partnerId = partnerId;
        this.data = data;
        this.meta = meta;
        this.mentionedParticipants = arrayList;
        this.destination = messageDestination;
        this.attributes = map;
        this.referenceMessageId = str;
        this.originalAuthor = str2;
    }

    public /* synthetic */ Message(String str, String str2, String str3, String str4, String str5, MessageData messageData, MessageMeta messageMeta, ArrayList arrayList, MessageDestination messageDestination, Map map, String str6, String str7, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, messageData, messageMeta, (i14 & 128) != 0 ? null : arrayList, (i14 & 256) != 0 ? null : messageDestination, (i14 & 512) != 0 ? null : map, (i14 & 1024) != 0 ? null : str6, (i14 & 2048) != 0 ? null : str7);
    }
}
