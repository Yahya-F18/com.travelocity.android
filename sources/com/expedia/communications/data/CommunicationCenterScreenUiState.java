package com.expedia.communications.data;

import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr1.InterfaceC88459f;

/* compiled from: CommunicationCenterScreenUiState.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J:\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b\u0007\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001f\u001a\u0004\b \u0010\u0010¨\u0006!"}, m122960d2 = {"Lcom/expedia/communications/data/CommunicationCenterScreenUiState;", "", "Lzr1/f;", "type", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "", "isTabletAppShellSignalReady", "enableMPChatInbox", "<init>", "(Lzr1/f;Ljava/lang/String;ZZ)V", "component1", "()Lzr1/f;", "component2", "()Ljava/lang/String;", "component3", "()Z", "component4", "copy", "(Lzr1/f;Ljava/lang/String;ZZ)Lcom/expedia/communications/data/CommunicationCenterScreenUiState;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lzr1/f;", "getType", "Ljava/lang/String;", "getConversationId", "Z", "getEnableMPChatInbox", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CommunicationCenterScreenUiState {
    public static final int $stable = 8;
    private final String conversationId;
    private final boolean enableMPChatInbox;
    private final boolean isTabletAppShellSignalReady;

    @NotNull
    private final InterfaceC88459f type;

    public CommunicationCenterScreenUiState() {
        this(null, null, false, false, 15, null);
    }

    public static /* synthetic */ CommunicationCenterScreenUiState copy$default(CommunicationCenterScreenUiState communicationCenterScreenUiState, InterfaceC88459f interfaceC88459f, String str, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceC88459f = communicationCenterScreenUiState.type;
        }
        if ((i14 & 2) != 0) {
            str = communicationCenterScreenUiState.conversationId;
        }
        if ((i14 & 4) != 0) {
            z14 = communicationCenterScreenUiState.isTabletAppShellSignalReady;
        }
        if ((i14 & 8) != 0) {
            z15 = communicationCenterScreenUiState.enableMPChatInbox;
        }
        return communicationCenterScreenUiState.copy(interfaceC88459f, str, z14, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final InterfaceC88459f getType() {
        return this.type;
    }

    /* renamed from: component2, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsTabletAppShellSignalReady() {
        return this.isTabletAppShellSignalReady;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getEnableMPChatInbox() {
        return this.enableMPChatInbox;
    }

    @NotNull
    public final CommunicationCenterScreenUiState copy(@NotNull InterfaceC88459f type, String conversationId, boolean isTabletAppShellSignalReady, boolean enableMPChatInbox) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new CommunicationCenterScreenUiState(type, conversationId, isTabletAppShellSignalReady, enableMPChatInbox);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunicationCenterScreenUiState)) {
            return false;
        }
        CommunicationCenterScreenUiState communicationCenterScreenUiState = (CommunicationCenterScreenUiState) other;
        return Intrinsics.m123810e(this.type, communicationCenterScreenUiState.type) && Intrinsics.m123810e(this.conversationId, communicationCenterScreenUiState.conversationId) && this.isTabletAppShellSignalReady == communicationCenterScreenUiState.isTabletAppShellSignalReady && this.enableMPChatInbox == communicationCenterScreenUiState.enableMPChatInbox;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final boolean getEnableMPChatInbox() {
        return this.enableMPChatInbox;
    }

    @NotNull
    public final InterfaceC88459f getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.conversationId;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.isTabletAppShellSignalReady)) * 31) + Boolean.hashCode(this.enableMPChatInbox);
    }

    public final boolean isTabletAppShellSignalReady() {
        return this.isTabletAppShellSignalReady;
    }

    @NotNull
    public String toString() {
        return "CommunicationCenterScreenUiState(type=" + this.type + ", conversationId=" + this.conversationId + ", isTabletAppShellSignalReady=" + this.isTabletAppShellSignalReady + ", enableMPChatInbox=" + this.enableMPChatInbox + ")";
    }

    public CommunicationCenterScreenUiState(@NotNull InterfaceC88459f type, String str, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.conversationId = str;
        this.isTabletAppShellSignalReady = z14;
        this.enableMPChatInbox = z15;
    }

    public /* synthetic */ CommunicationCenterScreenUiState(InterfaceC88459f interfaceC88459f, String str, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? InterfaceC88459f.b.f366166a : interfaceC88459f, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? false : z15);
    }
}
