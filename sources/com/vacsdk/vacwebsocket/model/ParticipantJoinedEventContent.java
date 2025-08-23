package com.vacsdk.vacwebsocket.model;

import com.appsflyer.AppsFlyerProperties;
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
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002('B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0017\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010HÇ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0018¨\u0006)"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/ParticipantJoinedEventContent;", "", "Lcom/vacsdk/vacwebsocket/model/ChannelRequestModel;", AppsFlyerProperties.CHANNEL, "", "initiator", "<init>", "(Lcom/vacsdk/vacwebsocket/model/ChannelRequestModel;Z)V", "", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/vacsdk/vacwebsocket/model/ChannelRequestModel;ZLrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/ParticipantJoinedEventContent;Lqw3/d;Lpw3/f;)V", "component1", "()Lcom/vacsdk/vacwebsocket/model/ChannelRequestModel;", "component2", "()Z", "copy", "(Lcom/vacsdk/vacwebsocket/model/ChannelRequestModel;Z)Lcom/vacsdk/vacwebsocket/model/ParticipantJoinedEventContent;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/vacsdk/vacwebsocket/model/ChannelRequestModel;", "getChannel", "Z", "getInitiator", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class ParticipantJoinedEventContent {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final ChannelRequestModel channel;
    private final boolean initiator;

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/ParticipantJoinedEventContent$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/ParticipantJoinedEventContent;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<ParticipantJoinedEventContent> serializer() {
            return ParticipantJoinedEventContent$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated
    public /* synthetic */ ParticipantJoinedEventContent(int i14, ChannelRequestModel channelRequestModel, boolean z14, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, ParticipantJoinedEventContent$$serializer.INSTANCE.getDescriptor());
        }
        this.channel = channelRequestModel;
        this.initiator = z14;
    }

    public static /* synthetic */ ParticipantJoinedEventContent copy$default(ParticipantJoinedEventContent participantJoinedEventContent, ChannelRequestModel channelRequestModel, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            channelRequestModel = participantJoinedEventContent.channel;
        }
        if ((i14 & 2) != 0) {
            z14 = participantJoinedEventContent.initiator;
        }
        return participantJoinedEventContent.copy(channelRequestModel, z14);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(ParticipantJoinedEventContent self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196976o(serialDesc, 0, ChannelRequestModel$$serializer.INSTANCE, self.channel);
        output.mo196970i(serialDesc, 1, self.initiator);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ChannelRequestModel getChannel() {
        return this.channel;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getInitiator() {
        return this.initiator;
    }

    @NotNull
    public final ParticipantJoinedEventContent copy(@NotNull ChannelRequestModel channel, boolean initiator) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return new ParticipantJoinedEventContent(channel, initiator);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParticipantJoinedEventContent)) {
            return false;
        }
        ParticipantJoinedEventContent participantJoinedEventContent = (ParticipantJoinedEventContent) other;
        return Intrinsics.m123810e(this.channel, participantJoinedEventContent.channel) && this.initiator == participantJoinedEventContent.initiator;
    }

    @NotNull
    public final ChannelRequestModel getChannel() {
        return this.channel;
    }

    public final boolean getInitiator() {
        return this.initiator;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = this.channel.hashCode() * 31;
        boolean z14 = this.initiator;
        int i14 = z14;
        if (z14 != 0) {
            i14 = 1;
        }
        return iHashCode + i14;
    }

    @NotNull
    public String toString() {
        return "ParticipantJoinedEventContent(channel=" + this.channel + ", initiator=" + this.initiator + ')';
    }

    public ParticipantJoinedEventContent(@NotNull ChannelRequestModel channel, boolean z14) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.channel = channel;
        this.initiator = z14;
    }
}
