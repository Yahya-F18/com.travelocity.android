package vx2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.f50;
import md0.im2;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacChatModels.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJV\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u001c\u0010\u0010R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001d\u0010\u0010R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#¨\u0006$"}, m122960d2 = {"Lvx2/c0;", "", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "participantId", "avatarUrl", "preferredName", "Lmd0/f50;", "participantType", "Lmd0/im2;", "participantsState", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/f50;Lmd0/im2;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/f50;Lmd0/im2;)Lvx2/c0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", "getAvatarUrl", "g", "e", "Lmd0/f50;", "()Lmd0/f50;", PhoneLaunchActivity.TAG, "Lmd0/im2;", "()Lmd0/im2;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.c0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ParticipantData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String conversationId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String participantId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String avatarUrl;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String preferredName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final f50 participantType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final im2 participantsState;

    public ParticipantData(@NotNull String conversationId, String str, String str2, String str3, f50 f50Var, im2 im2Var) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.conversationId = conversationId;
        this.participantId = str;
        this.avatarUrl = str2;
        this.preferredName = str3;
        this.participantType = f50Var;
        this.participantsState = im2Var;
    }

    /* renamed from: b */
    public static /* synthetic */ ParticipantData m246457b(ParticipantData participantData, String str, String str2, String str3, String str4, f50 f50Var, im2 im2Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = participantData.conversationId;
        }
        if ((i14 & 2) != 0) {
            str2 = participantData.participantId;
        }
        if ((i14 & 4) != 0) {
            str3 = participantData.avatarUrl;
        }
        if ((i14 & 8) != 0) {
            str4 = participantData.preferredName;
        }
        if ((i14 & 16) != 0) {
            f50Var = participantData.participantType;
        }
        if ((i14 & 32) != 0) {
            im2Var = participantData.participantsState;
        }
        f50 f50Var2 = f50Var;
        im2 im2Var2 = im2Var;
        return participantData.m246458a(str, str2, str3, str4, f50Var2, im2Var2);
    }

    @NotNull
    /* renamed from: a */
    public final ParticipantData m246458a(@NotNull String conversationId, String participantId, String avatarUrl, String preferredName, f50 participantType, im2 participantsState) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return new ParticipantData(conversationId, participantId, avatarUrl, preferredName, participantType, participantsState);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* renamed from: d, reason: from getter */
    public final String getParticipantId() {
        return this.participantId;
    }

    /* renamed from: e, reason: from getter */
    public final f50 getParticipantType() {
        return this.participantType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParticipantData)) {
            return false;
        }
        ParticipantData participantData = (ParticipantData) other;
        return Intrinsics.m123810e(this.conversationId, participantData.conversationId) && Intrinsics.m123810e(this.participantId, participantData.participantId) && Intrinsics.m123810e(this.avatarUrl, participantData.avatarUrl) && Intrinsics.m123810e(this.preferredName, participantData.preferredName) && this.participantType == participantData.participantType && this.participantsState == participantData.participantsState;
    }

    /* renamed from: f, reason: from getter */
    public final im2 getParticipantsState() {
        return this.participantsState;
    }

    /* renamed from: g, reason: from getter */
    public final String getPreferredName() {
        return this.preferredName;
    }

    public int hashCode() {
        int iHashCode = this.conversationId.hashCode() * 31;
        String str = this.participantId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.avatarUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.preferredName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        f50 f50Var = this.participantType;
        int iHashCode5 = (iHashCode4 + (f50Var == null ? 0 : f50Var.hashCode())) * 31;
        im2 im2Var = this.participantsState;
        return iHashCode5 + (im2Var != null ? im2Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ParticipantData(conversationId=" + this.conversationId + ", participantId=" + this.participantId + ", avatarUrl=" + this.avatarUrl + ", preferredName=" + this.preferredName + ", participantType=" + this.participantType + ", participantsState=" + this.participantsState + ")";
    }
}
