package com.expedia.communications.data.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qs1.ConversationModel;

/* compiled from: GetConversationByIdModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ(\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/communications/data/model/GetConversationByIdModel;", "", "Lqs1/d;", "conversation", "Lcom/expedia/communications/data/model/CommunicationCenterError;", "error", "<init>", "(Lqs1/d;Lcom/expedia/communications/data/model/CommunicationCenterError;)V", "component1", "()Lqs1/d;", "component2", "()Lcom/expedia/communications/data/model/CommunicationCenterError;", "copy", "(Lqs1/d;Lcom/expedia/communications/data/model/CommunicationCenterError;)Lcom/expedia/communications/data/model/GetConversationByIdModel;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lqs1/d;", "getConversation", "Lcom/expedia/communications/data/model/CommunicationCenterError;", "getError", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class GetConversationByIdModel {
    public static final int $stable = ConversationModel.f251307p;
    private final ConversationModel conversation;
    private final CommunicationCenterError error;

    public GetConversationByIdModel(ConversationModel c62993d, CommunicationCenterError communicationCenterError) {
        this.conversation = c62993d;
        this.error = communicationCenterError;
    }

    public static /* synthetic */ GetConversationByIdModel copy$default(GetConversationByIdModel getConversationByIdModel, ConversationModel c62993d, CommunicationCenterError communicationCenterError, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            c62993d = getConversationByIdModel.conversation;
        }
        if ((i14 & 2) != 0) {
            communicationCenterError = getConversationByIdModel.error;
        }
        return getConversationByIdModel.copy(c62993d, communicationCenterError);
    }

    /* renamed from: component1, reason: from getter */
    public final ConversationModel getConversation() {
        return this.conversation;
    }

    /* renamed from: component2, reason: from getter */
    public final CommunicationCenterError getError() {
        return this.error;
    }

    @NotNull
    public final GetConversationByIdModel copy(ConversationModel conversation, CommunicationCenterError error) {
        return new GetConversationByIdModel(conversation, error);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetConversationByIdModel)) {
            return false;
        }
        GetConversationByIdModel getConversationByIdModel = (GetConversationByIdModel) other;
        return Intrinsics.m123810e(this.conversation, getConversationByIdModel.conversation) && Intrinsics.m123810e(this.error, getConversationByIdModel.error);
    }

    public final ConversationModel getConversation() {
        return this.conversation;
    }

    public final CommunicationCenterError getError() {
        return this.error;
    }

    public int hashCode() {
        ConversationModel c62993d = this.conversation;
        int iHashCode = (c62993d == null ? 0 : c62993d.hashCode()) * 31;
        CommunicationCenterError communicationCenterError = this.error;
        return iHashCode + (communicationCenterError != null ? communicationCenterError.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GetConversationByIdModel(conversation=" + this.conversation + ", error=" + this.error + ")";
    }

    public /* synthetic */ GetConversationByIdModel(ConversationModel c62993d, CommunicationCenterError communicationCenterError, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(c62993d, (i14 & 2) != 0 ? null : communicationCenterError);
    }
}
