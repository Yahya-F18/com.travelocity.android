package com.vacsdk.vacwebsocket.model;

import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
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
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000232B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBC\b\u0017\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J(\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014HÇ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J>\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b#\u0010\u001aJ\u0010\u0010$\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b/\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00100\u001a\u0004\b1\u0010 ¨\u00064"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/Event;", "", "", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lcom/vacsdk/vacwebsocket/model/MessageReceived;", "messageReceived", "Lcom/vacsdk/vacwebsocket/model/ConversationRead;", "conversationRead", "Lcom/vacsdk/vacwebsocket/model/MessageTracking;", "messageTracking", "<init>", "(Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/MessageReceived;Lcom/vacsdk/vacwebsocket/model/ConversationRead;Lcom/vacsdk/vacwebsocket/model/MessageTracking;)V", "", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/vacsdk/vacwebsocket/model/MessageReceived;Lcom/vacsdk/vacwebsocket/model/ConversationRead;Lcom/vacsdk/vacwebsocket/model/MessageTracking;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/Event;Lqw3/d;Lpw3/f;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/vacsdk/vacwebsocket/model/MessageReceived;", "component3", "()Lcom/vacsdk/vacwebsocket/model/ConversationRead;", "component4", "()Lcom/vacsdk/vacwebsocket/model/MessageTracking;", "copy", "(Ljava/lang/String;Lcom/vacsdk/vacwebsocket/model/MessageReceived;Lcom/vacsdk/vacwebsocket/model/ConversationRead;Lcom/vacsdk/vacwebsocket/model/MessageTracking;)Lcom/vacsdk/vacwebsocket/model/Event;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEventType", "Lcom/vacsdk/vacwebsocket/model/MessageReceived;", "getMessageReceived", "Lcom/vacsdk/vacwebsocket/model/ConversationRead;", "getConversationRead", "Lcom/vacsdk/vacwebsocket/model/MessageTracking;", "getMessageTracking", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class Event {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final ConversationRead conversationRead;

    @NotNull
    private final String eventType;
    private final MessageReceived messageReceived;
    private final MessageTracking messageTracking;

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/Event$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/Event;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<Event> serializer() {
            return Event$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated
    public /* synthetic */ Event(int i14, String str, MessageReceived messageReceived, ConversationRead conversationRead, MessageTracking messageTracking, C66281s2 c66281s2) {
        if (1 != (i14 & 1)) {
            C66206d2.m207664a(i14, 1, Event$$serializer.INSTANCE.getDescriptor());
        }
        this.eventType = str;
        if ((i14 & 2) == 0) {
            this.messageReceived = null;
        } else {
            this.messageReceived = messageReceived;
        }
        if ((i14 & 4) == 0) {
            this.conversationRead = null;
        } else {
            this.conversationRead = conversationRead;
        }
        if ((i14 & 8) == 0) {
            this.messageTracking = null;
        } else {
            this.messageTracking = messageTracking;
        }
    }

    public static /* synthetic */ Event copy$default(Event event, String str, MessageReceived messageReceived, ConversationRead conversationRead, MessageTracking messageTracking, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = event.eventType;
        }
        if ((i14 & 2) != 0) {
            messageReceived = event.messageReceived;
        }
        if ((i14 & 4) != 0) {
            conversationRead = event.conversationRead;
        }
        if ((i14 & 8) != 0) {
            messageTracking = event.messageTracking;
        }
        return event.copy(str, messageReceived, conversationRead, messageTracking);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(Event self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196984w(serialDesc, 0, self.eventType);
        if (output.mo196960F(serialDesc, 1) || self.messageReceived != null) {
            output.mo196987z(serialDesc, 1, MessageReceived$$serializer.INSTANCE, self.messageReceived);
        }
        if (output.mo196960F(serialDesc, 2) || self.conversationRead != null) {
            output.mo196987z(serialDesc, 2, ConversationRead$$serializer.INSTANCE, self.conversationRead);
        }
        if (!output.mo196960F(serialDesc, 3) && self.messageTracking == null) {
            return;
        }
        output.mo196987z(serialDesc, 3, MessageTracking$$serializer.INSTANCE, self.messageTracking);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    /* renamed from: component2, reason: from getter */
    public final MessageReceived getMessageReceived() {
        return this.messageReceived;
    }

    /* renamed from: component3, reason: from getter */
    public final ConversationRead getConversationRead() {
        return this.conversationRead;
    }

    /* renamed from: component4, reason: from getter */
    public final MessageTracking getMessageTracking() {
        return this.messageTracking;
    }

    @NotNull
    public final Event copy(@NotNull String eventType, MessageReceived messageReceived, ConversationRead conversationRead, MessageTracking messageTracking) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new Event(eventType, messageReceived, conversationRead, messageTracking);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Event)) {
            return false;
        }
        Event event = (Event) other;
        return Intrinsics.m123810e(this.eventType, event.eventType) && Intrinsics.m123810e(this.messageReceived, event.messageReceived) && Intrinsics.m123810e(this.conversationRead, event.conversationRead) && Intrinsics.m123810e(this.messageTracking, event.messageTracking);
    }

    public final ConversationRead getConversationRead() {
        return this.conversationRead;
    }

    @NotNull
    public final String getEventType() {
        return this.eventType;
    }

    public final MessageReceived getMessageReceived() {
        return this.messageReceived;
    }

    public final MessageTracking getMessageTracking() {
        return this.messageTracking;
    }

    public int hashCode() {
        int iHashCode = this.eventType.hashCode() * 31;
        MessageReceived messageReceived = this.messageReceived;
        int iHashCode2 = (iHashCode + (messageReceived == null ? 0 : messageReceived.hashCode())) * 31;
        ConversationRead conversationRead = this.conversationRead;
        int iHashCode3 = (iHashCode2 + (conversationRead == null ? 0 : conversationRead.hashCode())) * 31;
        MessageTracking messageTracking = this.messageTracking;
        return iHashCode3 + (messageTracking != null ? messageTracking.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Event(eventType=" + this.eventType + ", messageReceived=" + this.messageReceived + ", conversationRead=" + this.conversationRead + ", messageTracking=" + this.messageTracking + ')';
    }

    public Event(@NotNull String eventType, MessageReceived messageReceived, ConversationRead conversationRead, MessageTracking messageTracking) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.eventType = eventType;
        this.messageReceived = messageReceived;
        this.conversationRead = conversationRead;
        this.messageTracking = messageTracking;
    }

    public /* synthetic */ Event(String str, MessageReceived messageReceived, ConversationRead conversationRead, MessageTracking messageTracking, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : messageReceived, (i14 & 4) != 0 ? null : conversationRead, (i14 & 8) != 0 ? null : messageTracking);
    }
}
