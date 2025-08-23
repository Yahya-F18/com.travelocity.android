package com.vacsdk.vacwebsocket.model;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u0000 `2\u00020\u0001:\u0002a`B¯\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u001c\b\u0002\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u0014\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bB¹\u0001\b\u0017\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u001a\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b\u001a\u0010 J(\u0010'\u001a\u00020&2\u0006\u0010!\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$HÇ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b+\u0010*J\u0012\u0010,\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b,\u0010*J\u0012\u0010-\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b-\u0010*J\u0010\u0010.\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b.\u0010*J\u0012\u0010/\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b/\u0010*J\u0010\u00100\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b0\u00101J\u0012\u00102\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b2\u00103J\u0012\u00104\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b4\u00105J\u0012\u00106\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b6\u00107J\u0012\u00108\u001a\u0004\u0018\u00010\u0011HÆ\u0003¢\u0006\u0004\b8\u00109J$\u0010:\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u0014HÆ\u0003¢\u0006\u0004\b:\u0010;J\u0012\u0010<\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b<\u0010=J\u0012\u0010>\u001a\u0004\u0018\u00010\u0018HÆ\u0003¢\u0006\u0004\b>\u0010?JÂ\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u001c\b\u0002\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÆ\u0001¢\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\bB\u0010*J\u0010\u0010C\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\bC\u0010DJ\u001a\u0010G\u001a\u00020F2\b\u0010E\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\bG\u0010HR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010I\u001a\u0004\bJ\u0010*R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010I\u001a\u0004\bK\u0010*R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010I\u001a\u0004\bL\u0010*R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010I\u001a\u0004\bM\u0010*R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010I\u001a\u0004\bN\u0010*R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010I\u001a\u0004\bO\u0010*R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010P\u001a\u0004\bQ\u00101R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010R\u001a\u0004\bS\u00103R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010T\u001a\u0004\bU\u00105R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010V\u001a\u0004\bW\u00107R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010X\u001a\u0004\bY\u00109R+\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0013j\n\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010Z\u001a\u0004\b[\u0010;R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010\\\u001a\u0004\b]\u0010=R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010^\u001a\u0004\b_\u0010?¨\u0006b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/CPCEEvent;", "", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "eventId", "ssoLogin", "trigger", "triggerTime", "clientSessionId", "Lcom/vacsdk/vacwebsocket/model/Recipient;", "recipient", "Lcom/vacsdk/vacwebsocket/model/HaystackHeaders;", "haystackHeaders", "Lcom/vacsdk/vacwebsocket/model/Participant;", "participant", "Lcom/vacsdk/vacwebsocket/model/TypingIndicator;", "typingIndicator", "Lcom/vacsdk/vacwebsocket/model/Message;", GrowthMobileProviderImpl.MESSAGE, "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", C20312i.f69494e, "Lcom/vacsdk/vacwebsocket/model/Event;", "event", "Lcom/vacsdk/vacwebsocket/model/Conversation;", "conversation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/Recipient;Lcom/vacsdk/vacwebsocket/model/HaystackHeaders;Lcom/vacsdk/vacwebsocket/model/Participant;Lcom/vacsdk/vacwebsocket/model/TypingIndicator;Lcom/vacsdk/vacwebsocket/model/Message;Ljava/util/ArrayList;Lcom/vacsdk/vacwebsocket/model/Event;Lcom/vacsdk/vacwebsocket/model/Conversation;)V", "", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/Recipient;Lcom/vacsdk/vacwebsocket/model/HaystackHeaders;Lcom/vacsdk/vacwebsocket/model/Participant;Lcom/vacsdk/vacwebsocket/model/TypingIndicator;Lcom/vacsdk/vacwebsocket/model/Message;Ljava/util/ArrayList;Lcom/vacsdk/vacwebsocket/model/Event;Lcom/vacsdk/vacwebsocket/model/Conversation;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/CPCEEvent;Lqw3/d;Lpw3/f;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Lcom/vacsdk/vacwebsocket/model/Recipient;", "component8", "()Lcom/vacsdk/vacwebsocket/model/HaystackHeaders;", "component9", "()Lcom/vacsdk/vacwebsocket/model/Participant;", "component10", "()Lcom/vacsdk/vacwebsocket/model/TypingIndicator;", "component11", "()Lcom/vacsdk/vacwebsocket/model/Message;", "component12", "()Ljava/util/ArrayList;", "component13", "()Lcom/vacsdk/vacwebsocket/model/Event;", "component14", "()Lcom/vacsdk/vacwebsocket/model/Conversation;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/Recipient;Lcom/vacsdk/vacwebsocket/model/HaystackHeaders;Lcom/vacsdk/vacwebsocket/model/Participant;Lcom/vacsdk/vacwebsocket/model/TypingIndicator;Lcom/vacsdk/vacwebsocket/model/Message;Ljava/util/ArrayList;Lcom/vacsdk/vacwebsocket/model/Event;Lcom/vacsdk/vacwebsocket/model/Conversation;)Lcom/vacsdk/vacwebsocket/model/CPCEEvent;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getConversationId", "getEventId", "getSsoLogin", "getTrigger", "getTriggerTime", "getClientSessionId", "Lcom/vacsdk/vacwebsocket/model/Recipient;", "getRecipient", "Lcom/vacsdk/vacwebsocket/model/HaystackHeaders;", "getHaystackHeaders", "Lcom/vacsdk/vacwebsocket/model/Participant;", "getParticipant", "Lcom/vacsdk/vacwebsocket/model/TypingIndicator;", "getTypingIndicator", "Lcom/vacsdk/vacwebsocket/model/Message;", "getMessage", "Ljava/util/ArrayList;", "getMessages", "Lcom/vacsdk/vacwebsocket/model/Event;", "getEvent", "Lcom/vacsdk/vacwebsocket/model/Conversation;", "getConversation", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class CPCEEvent {
    private final String clientSessionId;
    private final Conversation conversation;

    @NotNull
    private final String conversationId;
    private final Event event;

    @NotNull
    private final String eventId;
    private final HaystackHeaders haystackHeaders;
    private final Message message;
    private final ArrayList<Message> messages;
    private final Participant participant;

    @NotNull
    private final Recipient recipient;
    private final String ssoLogin;
    private final String trigger;

    @NotNull
    private final String triggerTime;
    private final TypingIndicator typingIndicator;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, null, null, null, null, null, null, null, null, null, new C66213f(Message$$serializer.INSTANCE), null, null};

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/CPCEEvent$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/CPCEEvent;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<CPCEEvent> serializer() {
            return CPCEEvent$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated
    public /* synthetic */ CPCEEvent(int i14, String str, String str2, String str3, String str4, String str5, String str6, Recipient recipient, HaystackHeaders haystackHeaders, Participant participant, TypingIndicator typingIndicator, Message message, ArrayList arrayList, Event event, Conversation conversation, C66281s2 c66281s2) {
        if (115 != (i14 & 115)) {
            C66206d2.m207664a(i14, 115, CPCEEvent$$serializer.INSTANCE.getDescriptor());
        }
        this.conversationId = str;
        this.eventId = str2;
        if ((i14 & 4) == 0) {
            this.ssoLogin = null;
        } else {
            this.ssoLogin = str3;
        }
        if ((i14 & 8) == 0) {
            this.trigger = null;
        } else {
            this.trigger = str4;
        }
        this.triggerTime = str5;
        this.clientSessionId = str6;
        this.recipient = recipient;
        if ((i14 & 128) == 0) {
            this.haystackHeaders = null;
        } else {
            this.haystackHeaders = haystackHeaders;
        }
        if ((i14 & 256) == 0) {
            this.participant = null;
        } else {
            this.participant = participant;
        }
        if ((i14 & 512) == 0) {
            this.typingIndicator = null;
        } else {
            this.typingIndicator = typingIndicator;
        }
        if ((i14 & 1024) == 0) {
            this.message = null;
        } else {
            this.message = message;
        }
        if ((i14 & 2048) == 0) {
            this.messages = null;
        } else {
            this.messages = arrayList;
        }
        if ((i14 & 4096) == 0) {
            this.event = null;
        } else {
            this.event = event;
        }
        if ((i14 & Segment.SIZE) == 0) {
            this.conversation = null;
        } else {
            this.conversation = conversation;
        }
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(CPCEEvent self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196984w(serialDesc, 0, self.conversationId);
        output.mo196984w(serialDesc, 1, self.eventId);
        if (output.mo196960F(serialDesc, 2) || self.ssoLogin != null) {
            output.mo196987z(serialDesc, 2, C66302x2.f265857a, self.ssoLogin);
        }
        if (output.mo196960F(serialDesc, 3) || self.trigger != null) {
            output.mo196987z(serialDesc, 3, C66302x2.f265857a, self.trigger);
        }
        output.mo196984w(serialDesc, 4, self.triggerTime);
        output.mo196987z(serialDesc, 5, C66302x2.f265857a, self.clientSessionId);
        output.mo196976o(serialDesc, 6, Recipient$$serializer.INSTANCE, self.recipient);
        if (output.mo196960F(serialDesc, 7) || self.haystackHeaders != null) {
            output.mo196987z(serialDesc, 7, HaystackHeaders$$serializer.INSTANCE, self.haystackHeaders);
        }
        if (output.mo196960F(serialDesc, 8) || self.participant != null) {
            output.mo196987z(serialDesc, 8, Participant$$serializer.INSTANCE, self.participant);
        }
        if (output.mo196960F(serialDesc, 9) || self.typingIndicator != null) {
            output.mo196987z(serialDesc, 9, TypingIndicator$$serializer.INSTANCE, self.typingIndicator);
        }
        if (output.mo196960F(serialDesc, 10) || self.message != null) {
            output.mo196987z(serialDesc, 10, Message$$serializer.INSTANCE, self.message);
        }
        if (output.mo196960F(serialDesc, 11) || self.messages != null) {
            output.mo196987z(serialDesc, 11, interfaceC56343dArr[11], self.messages);
        }
        if (output.mo196960F(serialDesc, 12) || self.event != null) {
            output.mo196987z(serialDesc, 12, Event$$serializer.INSTANCE, self.event);
        }
        if (!output.mo196960F(serialDesc, 13) && self.conversation == null) {
            return;
        }
        output.mo196987z(serialDesc, 13, Conversation$$serializer.INSTANCE, self.conversation);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* renamed from: component10, reason: from getter */
    public final TypingIndicator getTypingIndicator() {
        return this.typingIndicator;
    }

    /* renamed from: component11, reason: from getter */
    public final Message getMessage() {
        return this.message;
    }

    public final ArrayList<Message> component12() {
        return this.messages;
    }

    /* renamed from: component13, reason: from getter */
    public final Event getEvent() {
        return this.event;
    }

    /* renamed from: component14, reason: from getter */
    public final Conversation getConversation() {
        return this.conversation;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getEventId() {
        return this.eventId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSsoLogin() {
        return this.ssoLogin;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTrigger() {
        return this.trigger;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getTriggerTime() {
        return this.triggerTime;
    }

    /* renamed from: component6, reason: from getter */
    public final String getClientSessionId() {
        return this.clientSessionId;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final Recipient getRecipient() {
        return this.recipient;
    }

    /* renamed from: component8, reason: from getter */
    public final HaystackHeaders getHaystackHeaders() {
        return this.haystackHeaders;
    }

    /* renamed from: component9, reason: from getter */
    public final Participant getParticipant() {
        return this.participant;
    }

    @NotNull
    public final CPCEEvent copy(@NotNull String conversationId, @NotNull String eventId, String ssoLogin, String trigger, @NotNull String triggerTime, String clientSessionId, @NotNull Recipient recipient, HaystackHeaders haystackHeaders, Participant participant, TypingIndicator typingIndicator, Message message, ArrayList<Message> messages, Event event, Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(triggerTime, "triggerTime");
        Intrinsics.checkNotNullParameter(recipient, "recipient");
        return new CPCEEvent(conversationId, eventId, ssoLogin, trigger, triggerTime, clientSessionId, recipient, haystackHeaders, participant, typingIndicator, message, messages, event, conversation);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CPCEEvent)) {
            return false;
        }
        CPCEEvent cPCEEvent = (CPCEEvent) other;
        return Intrinsics.m123810e(this.conversationId, cPCEEvent.conversationId) && Intrinsics.m123810e(this.eventId, cPCEEvent.eventId) && Intrinsics.m123810e(this.ssoLogin, cPCEEvent.ssoLogin) && Intrinsics.m123810e(this.trigger, cPCEEvent.trigger) && Intrinsics.m123810e(this.triggerTime, cPCEEvent.triggerTime) && Intrinsics.m123810e(this.clientSessionId, cPCEEvent.clientSessionId) && Intrinsics.m123810e(this.recipient, cPCEEvent.recipient) && Intrinsics.m123810e(this.haystackHeaders, cPCEEvent.haystackHeaders) && Intrinsics.m123810e(this.participant, cPCEEvent.participant) && Intrinsics.m123810e(this.typingIndicator, cPCEEvent.typingIndicator) && Intrinsics.m123810e(this.message, cPCEEvent.message) && Intrinsics.m123810e(this.messages, cPCEEvent.messages) && Intrinsics.m123810e(this.event, cPCEEvent.event) && Intrinsics.m123810e(this.conversation, cPCEEvent.conversation);
    }

    public final String getClientSessionId() {
        return this.clientSessionId;
    }

    public final Conversation getConversation() {
        return this.conversation;
    }

    @NotNull
    public final String getConversationId() {
        return this.conversationId;
    }

    public final Event getEvent() {
        return this.event;
    }

    @NotNull
    public final String getEventId() {
        return this.eventId;
    }

    public final HaystackHeaders getHaystackHeaders() {
        return this.haystackHeaders;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final ArrayList<Message> getMessages() {
        return this.messages;
    }

    public final Participant getParticipant() {
        return this.participant;
    }

    @NotNull
    public final Recipient getRecipient() {
        return this.recipient;
    }

    public final String getSsoLogin() {
        return this.ssoLogin;
    }

    public final String getTrigger() {
        return this.trigger;
    }

    @NotNull
    public final String getTriggerTime() {
        return this.triggerTime;
    }

    public final TypingIndicator getTypingIndicator() {
        return this.typingIndicator;
    }

    public int hashCode() {
        int iHashCode = ((this.conversationId.hashCode() * 31) + this.eventId.hashCode()) * 31;
        String str = this.ssoLogin;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.trigger;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.triggerTime.hashCode()) * 31;
        String str3 = this.clientSessionId;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.recipient.hashCode()) * 31;
        HaystackHeaders haystackHeaders = this.haystackHeaders;
        int iHashCode5 = (iHashCode4 + (haystackHeaders == null ? 0 : haystackHeaders.hashCode())) * 31;
        Participant participant = this.participant;
        int iHashCode6 = (iHashCode5 + (participant == null ? 0 : participant.hashCode())) * 31;
        TypingIndicator typingIndicator = this.typingIndicator;
        int iHashCode7 = (iHashCode6 + (typingIndicator == null ? 0 : typingIndicator.hashCode())) * 31;
        Message message = this.message;
        int iHashCode8 = (iHashCode7 + (message == null ? 0 : message.hashCode())) * 31;
        ArrayList<Message> arrayList = this.messages;
        int iHashCode9 = (iHashCode8 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Event event = this.event;
        int iHashCode10 = (iHashCode9 + (event == null ? 0 : event.hashCode())) * 31;
        Conversation conversation = this.conversation;
        return iHashCode10 + (conversation != null ? conversation.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CPCEEvent(conversationId=" + this.conversationId + ", eventId=" + this.eventId + ", ssoLogin=" + this.ssoLogin + ", trigger=" + this.trigger + ", triggerTime=" + this.triggerTime + ", clientSessionId=" + this.clientSessionId + ", recipient=" + this.recipient + ", haystackHeaders=" + this.haystackHeaders + ", participant=" + this.participant + ", typingIndicator=" + this.typingIndicator + ", message=" + this.message + ", messages=" + this.messages + ", event=" + this.event + ", conversation=" + this.conversation + ')';
    }

    public CPCEEvent(@NotNull String conversationId, @NotNull String eventId, String str, String str2, @NotNull String triggerTime, String str3, @NotNull Recipient recipient, HaystackHeaders haystackHeaders, Participant participant, TypingIndicator typingIndicator, Message message, ArrayList<Message> arrayList, Event event, Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(eventId, "eventId");
        Intrinsics.checkNotNullParameter(triggerTime, "triggerTime");
        Intrinsics.checkNotNullParameter(recipient, "recipient");
        this.conversationId = conversationId;
        this.eventId = eventId;
        this.ssoLogin = str;
        this.trigger = str2;
        this.triggerTime = triggerTime;
        this.clientSessionId = str3;
        this.recipient = recipient;
        this.haystackHeaders = haystackHeaders;
        this.participant = participant;
        this.typingIndicator = typingIndicator;
        this.message = message;
        this.messages = arrayList;
        this.event = event;
        this.conversation = conversation;
    }

    public /* synthetic */ CPCEEvent(String str, String str2, String str3, String str4, String str5, String str6, Recipient recipient, HaystackHeaders haystackHeaders, Participant participant, TypingIndicator typingIndicator, Message message, ArrayList arrayList, Event event, Conversation conversation, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, str5, str6, recipient, (i14 & 128) != 0 ? null : haystackHeaders, (i14 & 256) != 0 ? null : participant, (i14 & 512) != 0 ? null : typingIndicator, (i14 & 1024) != 0 ? null : message, (i14 & 2048) != 0 ? null : arrayList, (i14 & 4096) != 0 ? null : event, (i14 & Segment.SIZE) != 0 ? null : conversation);
    }
}
