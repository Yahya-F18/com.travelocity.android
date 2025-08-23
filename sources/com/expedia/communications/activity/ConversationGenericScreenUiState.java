package com.expedia.communications.activity;

import com.expedia.bookings.notification.model.ConversationTopBarUiState;
import com.expedia.communications.data.model.CommunicationCenterError;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ConversationGenericScreenUiState.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J+\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/communications/activity/ConversationGenericScreenUiState;", "", "topBarUiState", "Lcom/expedia/bookings/notification/model/ConversationTopBarUiState;", "error", "Lcom/expedia/communications/data/model/CommunicationCenterError;", "enableMPChatInbox", "", "<init>", "(Lcom/expedia/bookings/notification/model/ConversationTopBarUiState;Lcom/expedia/communications/data/model/CommunicationCenterError;Z)V", "getTopBarUiState", "()Lcom/expedia/bookings/notification/model/ConversationTopBarUiState;", "getError", "()Lcom/expedia/communications/data/model/CommunicationCenterError;", "getEnableMPChatInbox", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ConversationGenericScreenUiState {
    public static final int $stable = ConversationTopBarUiState.$stable;
    private final boolean enableMPChatInbox;
    private final CommunicationCenterError error;
    private final ConversationTopBarUiState topBarUiState;

    public ConversationGenericScreenUiState() {
        this(null, null, false, 7, null);
    }

    public static /* synthetic */ ConversationGenericScreenUiState copy$default(ConversationGenericScreenUiState conversationGenericScreenUiState, ConversationTopBarUiState conversationTopBarUiState, CommunicationCenterError communicationCenterError, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            conversationTopBarUiState = conversationGenericScreenUiState.topBarUiState;
        }
        if ((i14 & 2) != 0) {
            communicationCenterError = conversationGenericScreenUiState.error;
        }
        if ((i14 & 4) != 0) {
            z14 = conversationGenericScreenUiState.enableMPChatInbox;
        }
        return conversationGenericScreenUiState.copy(conversationTopBarUiState, communicationCenterError, z14);
    }

    /* renamed from: component1, reason: from getter */
    public final ConversationTopBarUiState getTopBarUiState() {
        return this.topBarUiState;
    }

    /* renamed from: component2, reason: from getter */
    public final CommunicationCenterError getError() {
        return this.error;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getEnableMPChatInbox() {
        return this.enableMPChatInbox;
    }

    @NotNull
    public final ConversationGenericScreenUiState copy(ConversationTopBarUiState topBarUiState, CommunicationCenterError error, boolean enableMPChatInbox) {
        return new ConversationGenericScreenUiState(topBarUiState, error, enableMPChatInbox);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationGenericScreenUiState)) {
            return false;
        }
        ConversationGenericScreenUiState conversationGenericScreenUiState = (ConversationGenericScreenUiState) other;
        return Intrinsics.m123810e(this.topBarUiState, conversationGenericScreenUiState.topBarUiState) && Intrinsics.m123810e(this.error, conversationGenericScreenUiState.error) && this.enableMPChatInbox == conversationGenericScreenUiState.enableMPChatInbox;
    }

    public final boolean getEnableMPChatInbox() {
        return this.enableMPChatInbox;
    }

    public final CommunicationCenterError getError() {
        return this.error;
    }

    public final ConversationTopBarUiState getTopBarUiState() {
        return this.topBarUiState;
    }

    public int hashCode() {
        ConversationTopBarUiState conversationTopBarUiState = this.topBarUiState;
        int iHashCode = (conversationTopBarUiState == null ? 0 : conversationTopBarUiState.hashCode()) * 31;
        CommunicationCenterError communicationCenterError = this.error;
        return ((iHashCode + (communicationCenterError != null ? communicationCenterError.hashCode() : 0)) * 31) + Boolean.hashCode(this.enableMPChatInbox);
    }

    @NotNull
    public String toString() {
        return "ConversationGenericScreenUiState(topBarUiState=" + this.topBarUiState + ", error=" + this.error + ", enableMPChatInbox=" + this.enableMPChatInbox + ")";
    }

    public ConversationGenericScreenUiState(ConversationTopBarUiState conversationTopBarUiState, CommunicationCenterError communicationCenterError, boolean z14) {
        this.topBarUiState = conversationTopBarUiState;
        this.error = communicationCenterError;
        this.enableMPChatInbox = z14;
    }

    public /* synthetic */ ConversationGenericScreenUiState(ConversationTopBarUiState conversationTopBarUiState, CommunicationCenterError communicationCenterError, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : conversationTopBarUiState, (i14 & 2) != 0 ? null : communicationCenterError, (i14 & 4) != 0 ? false : z14);
    }
}
