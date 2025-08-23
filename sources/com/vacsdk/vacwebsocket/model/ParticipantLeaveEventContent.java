package com.vacsdk.vacwebsocket.model;

import com.appsflyer.AppsFlyerProperties;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import rw3.C66206d2;
import rw3.C66281s2;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0002#\"B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0004\u0010\nJ(\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eHÇ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u0014¨\u0006$"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/ParticipantLeaveEventContent;", "", "Lcom/vacsdk/vacwebsocket/model/ChannelRequestModel;", AppsFlyerProperties.CHANNEL, "<init>", "(Lcom/vacsdk/vacwebsocket/model/ChannelRequestModel;)V", "", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/vacsdk/vacwebsocket/model/ChannelRequestModel;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/ParticipantLeaveEventContent;Lqw3/d;Lpw3/f;)V", "component1", "()Lcom/vacsdk/vacwebsocket/model/ChannelRequestModel;", "copy", "(Lcom/vacsdk/vacwebsocket/model/ChannelRequestModel;)Lcom/vacsdk/vacwebsocket/model/ParticipantLeaveEventContent;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/vacsdk/vacwebsocket/model/ChannelRequestModel;", "getChannel", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class ParticipantLeaveEventContent {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final ChannelRequestModel channel;

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/ParticipantLeaveEventContent$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/ParticipantLeaveEventContent;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<ParticipantLeaveEventContent> serializer() {
            return ParticipantLeaveEventContent$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    @Deprecated
    public /* synthetic */ ParticipantLeaveEventContent(int i14, ChannelRequestModel channelRequestModel, C66281s2 c66281s2) {
        if (1 != (i14 & 1)) {
            C66206d2.m207664a(i14, 1, ParticipantLeaveEventContent$$serializer.INSTANCE.getDescriptor());
        }
        this.channel = channelRequestModel;
    }

    public static /* synthetic */ ParticipantLeaveEventContent copy$default(ParticipantLeaveEventContent participantLeaveEventContent, ChannelRequestModel channelRequestModel, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            channelRequestModel = participantLeaveEventContent.channel;
        }
        return participantLeaveEventContent.copy(channelRequestModel);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ChannelRequestModel getChannel() {
        return this.channel;
    }

    @NotNull
    public final ParticipantLeaveEventContent copy(@NotNull ChannelRequestModel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        return new ParticipantLeaveEventContent(channel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ParticipantLeaveEventContent) && Intrinsics.m123810e(this.channel, ((ParticipantLeaveEventContent) other).channel);
    }

    @NotNull
    public final ChannelRequestModel getChannel() {
        return this.channel;
    }

    public int hashCode() {
        return this.channel.hashCode();
    }

    @NotNull
    public String toString() {
        return "ParticipantLeaveEventContent(channel=" + this.channel + ')';
    }

    public ParticipantLeaveEventContent(@NotNull ChannelRequestModel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.channel = channel;
    }
}
