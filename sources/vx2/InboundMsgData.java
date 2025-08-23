package vx2;

import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p618te.VacQuickReplyItem;
import re.VirtualAgentControlChatHistoryFragment;

/* compiled from: VacChatModels.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\rR\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u0015\u0010\r¨\u0006\u001f"}, m122960d2 = {"Lvx2/x;", "", "Lre/pg0$a;", "inboundMsg", "", "Lte/z3;", "inboundQuickReplies", "", "messageId", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "<init>", "(Lre/pg0$a;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lre/pg0$a;", "b", "()Lre/pg0$a;", "Ljava/util/List;", "getInboundQuickReplies", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "d", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.x, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class InboundMsgData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final VirtualAgentControlChatHistoryFragment.Message inboundMsg;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List<VacQuickReplyItem> inboundQuickReplies;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String messageId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String conversationId;

    public InboundMsgData(@NotNull VirtualAgentControlChatHistoryFragment.Message inboundMsg, List<VacQuickReplyItem> list, @NotNull String messageId, @NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(inboundMsg, "inboundMsg");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.inboundMsg = inboundMsg;
        this.inboundQuickReplies = list;
        this.messageId = messageId;
        this.conversationId = conversationId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final VirtualAgentControlChatHistoryFragment.Message getInboundMsg() {
        return this.inboundMsg;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMessageId() {
        return this.messageId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InboundMsgData)) {
            return false;
        }
        InboundMsgData inboundMsgData = (InboundMsgData) other;
        return Intrinsics.m123810e(this.inboundMsg, inboundMsgData.inboundMsg) && Intrinsics.m123810e(this.inboundQuickReplies, inboundMsgData.inboundQuickReplies) && Intrinsics.m123810e(this.messageId, inboundMsgData.messageId) && Intrinsics.m123810e(this.conversationId, inboundMsgData.conversationId);
    }

    public int hashCode() {
        int iHashCode = this.inboundMsg.hashCode() * 31;
        List<VacQuickReplyItem> list = this.inboundQuickReplies;
        return ((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.messageId.hashCode()) * 31) + this.conversationId.hashCode();
    }

    @NotNull
    public String toString() {
        return "InboundMsgData(inboundMsg=" + this.inboundMsg + ", inboundQuickReplies=" + this.inboundQuickReplies + ", messageId=" + this.messageId + ", conversationId=" + this.conversationId + ")";
    }

    public /* synthetic */ InboundMsgData(VirtualAgentControlChatHistoryFragment.Message message, List list, String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(message, (i14 & 2) != 0 ? null : list, str, (i14 & 8) != 0 ? "" : str2);
    }
}
