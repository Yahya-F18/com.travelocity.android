package a21;

import com.expedia.communications.activity.ConversationActivityKt;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: VirtualAgent.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0010B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\b\"\u0004\b\u0013\u0010\u0014R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\b\"\u0004\b\u0017\u0010\u0014¨\u0006\u0019"}, m122960d2 = {"La21/d;", "", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "participantId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getConversationId", "setConversationId", "(Ljava/lang/String;)V", "b", "getParticipantId", "setParticipantId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a21.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class VirtualAgent {

    /* renamed from: d */
    public static final int f661d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(ConversationActivityKt.CONVERSATION_ID_ARG)
    public String conversationId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("participant_id")
    public String participantId;

    /* JADX WARN: Multi-variable type inference failed */
    public VirtualAgent() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualAgent)) {
            return false;
        }
        VirtualAgent virtualAgent = (VirtualAgent) other;
        return Intrinsics.m123810e(this.conversationId, virtualAgent.conversationId) && Intrinsics.m123810e(this.participantId, virtualAgent.participantId);
    }

    public int hashCode() {
        String str = this.conversationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.participantId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VirtualAgent(conversationId=" + this.conversationId + ", participantId=" + this.participantId + ")";
    }

    public VirtualAgent(String str, String str2) {
        this.conversationId = str;
        this.participantId = str2;
    }

    public /* synthetic */ VirtualAgent(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2);
    }
}
