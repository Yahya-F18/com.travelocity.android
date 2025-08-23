package com.vacsdk.vacwebsocket.model;

import java.util.ArrayList;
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
import rw3.C66213f;
import rw3.C66281s2;

/* compiled from: CPCEEvent.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002%$B%\u0012\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004¢\u0006\u0004\b\u0006\u0010\u0007B7\b\u0017\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u001a\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ(\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010HÇ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\u0015\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J.\u0010\u0017\u001a\u00020\u00002\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u0004HÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R+\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002j\n\u0012\u0004\u0012\u00020\u0003\u0018\u0001`\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0016¨\u0006&"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/ParticipantUpdateEventContent;", "", "Ljava/util/ArrayList;", "Lcom/vacsdk/vacwebsocket/model/ChannelRequestModel;", "Lkotlin/collections/ArrayList;", "channels", "<init>", "(Ljava/util/ArrayList;)V", "", "seen1", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/util/ArrayList;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self", "(Lcom/vacsdk/vacwebsocket/model/ParticipantUpdateEventContent;Lqw3/d;Lpw3/f;)V", "component1", "()Ljava/util/ArrayList;", "copy", "(Ljava/util/ArrayList;)Lcom/vacsdk/vacwebsocket/model/ParticipantUpdateEventContent;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/ArrayList;", "getChannels", "Companion", "$serializer", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes11.dex */
public final /* data */ class ParticipantUpdateEventContent {
    private final ArrayList<ChannelRequestModel> channels;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {new C66213f(ChannelRequestModel$$serializer.INSTANCE)};

    /* compiled from: CPCEEvent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/vacsdk/vacwebsocket/model/ParticipantUpdateEventContent$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/vacsdk/vacwebsocket/model/ParticipantUpdateEventContent;", "serializer", "()Lnw3/d;", "vacwebsocket"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC56343d<ParticipantUpdateEventContent> serializer() {
            return ParticipantUpdateEventContent$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ParticipantUpdateEventContent() {
        this((ArrayList) null, 1, (DefaultConstructorMarker) (0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ParticipantUpdateEventContent copy$default(ParticipantUpdateEventContent participantUpdateEventContent, ArrayList arrayList, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            arrayList = participantUpdateEventContent.channels;
        }
        return participantUpdateEventContent.copy(arrayList);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self(ParticipantUpdateEventContent self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        if (!output.mo196960F(serialDesc, 0) && self.channels == null) {
            return;
        }
        output.mo196987z(serialDesc, 0, interfaceC56343dArr[0], self.channels);
    }

    public final ArrayList<ChannelRequestModel> component1() {
        return this.channels;
    }

    @NotNull
    public final ParticipantUpdateEventContent copy(ArrayList<ChannelRequestModel> channels) {
        return new ParticipantUpdateEventContent(channels);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ParticipantUpdateEventContent) && Intrinsics.m123810e(this.channels, ((ParticipantUpdateEventContent) other).channels);
    }

    public final ArrayList<ChannelRequestModel> getChannels() {
        return this.channels;
    }

    public int hashCode() {
        ArrayList<ChannelRequestModel> arrayList = this.channels;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.hashCode();
    }

    @NotNull
    public String toString() {
        return "ParticipantUpdateEventContent(channels=" + this.channels + ')';
    }

    @Deprecated
    public /* synthetic */ ParticipantUpdateEventContent(int i14, ArrayList arrayList, C66281s2 c66281s2) {
        if ((i14 & 1) == 0) {
            this.channels = null;
        } else {
            this.channels = arrayList;
        }
    }

    public ParticipantUpdateEventContent(ArrayList<ChannelRequestModel> arrayList) {
        this.channels = arrayList;
    }

    public /* synthetic */ ParticipantUpdateEventContent(ArrayList arrayList, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : arrayList);
    }
}
