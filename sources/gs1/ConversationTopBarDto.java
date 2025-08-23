package gs1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages.MessageUiState;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.o20;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC62997f;

/* compiled from: ConversationTopBarDto.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001Bo\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011B\u0013\b\u0016\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0010\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b!\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010)\u001a\u0004\b\"\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\u001d\u0010\u0016R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u001e\u001a\u0004\b \u0010\u0016R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b+\u0010\u0016R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b,\u0010.¨\u0006/"}, m122960d2 = {"Lgs1/a;", "", "", "id", "participantId", "Lqs1/f$b;", "entityDetail", "Lqs1/f$a;", "tripDetails", "Lmd0/o20;", "conversationType", "author", "authorChannel", "sentDateTime", "", "isRead", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lqs1/f$b;Lqs1/f$a;Lmd0/o20;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/MessageUiState;", "messageUiState", "(Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/MessageUiState;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lqs1/f$b;", "d", "()Lqs1/f$b;", "Lqs1/f$a;", "h", "()Lqs1/f$a;", "Lmd0/o20;", "()Lmd0/o20;", "g", "i", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gs1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ConversationTopBarDto {

    /* renamed from: j */
    public static final int f114447j = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String participantId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AbstractC62997f.b entityDetail;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AbstractC62997f.a tripDetails;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final o20 conversationType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String author;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String authorChannel;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String sentDateTime;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Boolean isRead;

    public ConversationTopBarDto() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* renamed from: b, reason: from getter */
    public final String getAuthorChannel() {
        return this.authorChannel;
    }

    /* renamed from: c, reason: from getter */
    public final o20 getConversationType() {
        return this.conversationType;
    }

    /* renamed from: d, reason: from getter */
    public final AbstractC62997f.b getEntityDetail() {
        return this.entityDetail;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationTopBarDto)) {
            return false;
        }
        ConversationTopBarDto conversationTopBarDto = (ConversationTopBarDto) other;
        return Intrinsics.m123810e(this.id, conversationTopBarDto.id) && Intrinsics.m123810e(this.participantId, conversationTopBarDto.participantId) && Intrinsics.m123810e(this.entityDetail, conversationTopBarDto.entityDetail) && Intrinsics.m123810e(this.tripDetails, conversationTopBarDto.tripDetails) && this.conversationType == conversationTopBarDto.conversationType && Intrinsics.m123810e(this.author, conversationTopBarDto.author) && Intrinsics.m123810e(this.authorChannel, conversationTopBarDto.authorChannel) && Intrinsics.m123810e(this.sentDateTime, conversationTopBarDto.sentDateTime) && Intrinsics.m123810e(this.isRead, conversationTopBarDto.isRead);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getParticipantId() {
        return this.participantId;
    }

    /* renamed from: g, reason: from getter */
    public final String getSentDateTime() {
        return this.sentDateTime;
    }

    /* renamed from: h, reason: from getter */
    public final AbstractC62997f.a getTripDetails() {
        return this.tripDetails;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.participantId.hashCode()) * 31;
        AbstractC62997f.b bVar = this.entityDetail;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        AbstractC62997f.a aVar = this.tripDetails;
        int iHashCode3 = (iHashCode2 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        o20 o20Var = this.conversationType;
        int iHashCode4 = (iHashCode3 + (o20Var == null ? 0 : o20Var.hashCode())) * 31;
        String str = this.author;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.authorChannel;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sentDateTime;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.isRead;
        return iHashCode7 + (bool != null ? bool.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final Boolean getIsRead() {
        return this.isRead;
    }

    @NotNull
    public String toString() {
        return "ConversationTopBarDto(id=" + this.id + ", participantId=" + this.participantId + ", entityDetail=" + this.entityDetail + ", tripDetails=" + this.tripDetails + ", conversationType=" + this.conversationType + ", author=" + this.author + ", authorChannel=" + this.authorChannel + ", sentDateTime=" + this.sentDateTime + ", isRead=" + this.isRead + ")";
    }

    public ConversationTopBarDto(@NotNull String id4, @NotNull String participantId, AbstractC62997f.b bVar, AbstractC62997f.a aVar, o20 o20Var, String str, String str2, String str3, Boolean bool) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        this.id = id4;
        this.participantId = participantId;
        this.entityDetail = bVar;
        this.tripDetails = aVar;
        this.conversationType = o20Var;
        this.author = str;
        this.authorChannel = str2;
        this.sentDateTime = str3;
        this.isRead = bool;
    }

    public /* synthetic */ ConversationTopBarDto(String str, String str2, AbstractC62997f.b bVar, AbstractC62997f.a aVar, o20 o20Var, String str3, String str4, String str5, Boolean bool, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? "" : str2, (i14 & 4) != 0 ? null : bVar, (i14 & 8) != 0 ? null : aVar, (i14 & 16) != 0 ? null : o20Var, (i14 & 32) != 0 ? null : str3, (i14 & 64) != 0 ? null : str4, (i14 & 128) != 0 ? null : str5, (i14 & 256) != 0 ? null : bool);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ConversationTopBarDto(MessageUiState messageUiState) {
        String strM35940k = messageUiState != null ? messageUiState.getId() : null;
        String str = strM35940k == null ? "" : strM35940k;
        String strM35944o = messageUiState != null ? messageUiState.getParticipantId() : null;
        this(str, strM35944o == null ? "" : strM35944o, messageUiState != null ? messageUiState.getEntityDetail() : null, messageUiState != null ? messageUiState.getTripDetails() : null, messageUiState != null ? messageUiState.getConversationType() : null, messageUiState != null ? messageUiState.getAuthor() : null, messageUiState != null ? messageUiState.getAuthorChannel() : null, messageUiState != null ? messageUiState.getSentDateTime() : null, messageUiState != null ? Boolean.valueOf(messageUiState.getIsRead()) : null);
    }
}
