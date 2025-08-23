package com.expedia.bookings.notification.model;

import as1.AnalyticsUiState;
import gs1.ConversationTopBarDto;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.o20;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC62997f;

/* compiled from: ConversationTopBarUiState.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u0000 92\u00020\u0001:\u00019B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011B\u0011\b\u0016\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0010\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0016J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0016J\u0012\u0010 \u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0016J\u0010\u0010!\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b!\u0010\"Jx\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0016J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010*\u001a\u00020\u000e2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010\u0016R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010,\u001a\u0004\b.\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010\u0019R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u0010\u001bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b4\u0010\u001dR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b5\u0010\u0016R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010,\u001a\u0004\b6\u0010\u0016R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010,\u001a\u0004\b7\u0010\u0016R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00108\u001a\u0004\b\u000f\u0010\"¨\u0006:"}, m122960d2 = {"Lcom/expedia/bookings/notification/model/ConversationTopBarUiState;", "", "", "cardId", "participantId", "Lmd0/o20;", "conversationType", "Lqs1/f;", "model", "Las1/c;", "backClickAnalytics", "author", "authorChannel", "sentDateTime", "", "isRead", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/o20;Lqs1/f;Las1/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "Lgs1/a;", "dto", "(Lgs1/a;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lmd0/o20;", "component4", "()Lqs1/f;", "component5", "()Las1/c;", "component6", "component7", "component8", "component9", "()Z", "copy", "(Ljava/lang/String;Ljava/lang/String;Lmd0/o20;Lqs1/f;Las1/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/expedia/bookings/notification/model/ConversationTopBarUiState;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCardId", "getParticipantId", "Lmd0/o20;", "getConversationType", "Lqs1/f;", "getModel", "Las1/c;", "getBackClickAnalytics", "getAuthor", "getAuthorChannel", "getSentDateTime", "Z", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ConversationTopBarUiState {
    private final String author;
    private final String authorChannel;
    private final AnalyticsUiState backClickAnalytics;

    @NotNull
    private final String cardId;
    private final o20 conversationType;
    private final boolean isRead;
    private final AbstractC62997f model;
    private final String participantId;
    private final String sentDateTime;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = AbstractC62997f.f251333d;

    /* compiled from: ConversationTopBarUiState.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/notification/model/ConversationTopBarUiState$Companion;", "", "<init>", "()V", "Lgs1/a;", "Lqs1/f;", "generateConversationTopBarModel", "(Lgs1/a;)Lqs1/f;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {

        /* compiled from: ConversationTopBarUiState.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[o20.values().length];
                try {
                    iArr[o20.f196770g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[o20.f196771h.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final AbstractC62997f generateConversationTopBarModel(ConversationTopBarDto conversationTopBarDto) {
            o20 conversationType = conversationTopBarDto.getConversationType();
            int i14 = conversationType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[conversationType.ordinal()];
            if (i14 == 1) {
                return conversationTopBarDto.getEntityDetail();
            }
            if (i14 != 2) {
                return null;
            }
            return conversationTopBarDto.getTripDetails();
        }

        private Companion() {
        }
    }

    public ConversationTopBarUiState(@NotNull String cardId, String str, o20 o20Var, AbstractC62997f abstractC62997f, AnalyticsUiState analyticsUiState, String str2, String str3, String str4, boolean z14) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        this.cardId = cardId;
        this.participantId = str;
        this.conversationType = o20Var;
        this.model = abstractC62997f;
        this.backClickAnalytics = analyticsUiState;
        this.author = str2;
        this.authorChannel = str3;
        this.sentDateTime = str4;
        this.isRead = z14;
    }

    public static /* synthetic */ ConversationTopBarUiState copy$default(ConversationTopBarUiState conversationTopBarUiState, String str, String str2, o20 o20Var, AbstractC62997f abstractC62997f, AnalyticsUiState analyticsUiState, String str3, String str4, String str5, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = conversationTopBarUiState.cardId;
        }
        if ((i14 & 2) != 0) {
            str2 = conversationTopBarUiState.participantId;
        }
        if ((i14 & 4) != 0) {
            o20Var = conversationTopBarUiState.conversationType;
        }
        if ((i14 & 8) != 0) {
            abstractC62997f = conversationTopBarUiState.model;
        }
        if ((i14 & 16) != 0) {
            analyticsUiState = conversationTopBarUiState.backClickAnalytics;
        }
        if ((i14 & 32) != 0) {
            str3 = conversationTopBarUiState.author;
        }
        if ((i14 & 64) != 0) {
            str4 = conversationTopBarUiState.authorChannel;
        }
        if ((i14 & 128) != 0) {
            str5 = conversationTopBarUiState.sentDateTime;
        }
        if ((i14 & 256) != 0) {
            z14 = conversationTopBarUiState.isRead;
        }
        String str6 = str5;
        boolean z15 = z14;
        String str7 = str3;
        String str8 = str4;
        AnalyticsUiState analyticsUiState2 = analyticsUiState;
        o20 o20Var2 = o20Var;
        return conversationTopBarUiState.copy(str, str2, o20Var2, abstractC62997f, analyticsUiState2, str7, str8, str6, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCardId() {
        return this.cardId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getParticipantId() {
        return this.participantId;
    }

    /* renamed from: component3, reason: from getter */
    public final o20 getConversationType() {
        return this.conversationType;
    }

    /* renamed from: component4, reason: from getter */
    public final AbstractC62997f getModel() {
        return this.model;
    }

    /* renamed from: component5, reason: from getter */
    public final AnalyticsUiState getBackClickAnalytics() {
        return this.backClickAnalytics;
    }

    /* renamed from: component6, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* renamed from: component7, reason: from getter */
    public final String getAuthorChannel() {
        return this.authorChannel;
    }

    /* renamed from: component8, reason: from getter */
    public final String getSentDateTime() {
        return this.sentDateTime;
    }

    /* renamed from: component9, reason: from getter */
    public final boolean getIsRead() {
        return this.isRead;
    }

    @NotNull
    public final ConversationTopBarUiState copy(@NotNull String cardId, String participantId, o20 conversationType, AbstractC62997f model, AnalyticsUiState backClickAnalytics, String author, String authorChannel, String sentDateTime, boolean isRead) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        return new ConversationTopBarUiState(cardId, participantId, conversationType, model, backClickAnalytics, author, authorChannel, sentDateTime, isRead);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationTopBarUiState)) {
            return false;
        }
        ConversationTopBarUiState conversationTopBarUiState = (ConversationTopBarUiState) other;
        return Intrinsics.m123810e(this.cardId, conversationTopBarUiState.cardId) && Intrinsics.m123810e(this.participantId, conversationTopBarUiState.participantId) && this.conversationType == conversationTopBarUiState.conversationType && Intrinsics.m123810e(this.model, conversationTopBarUiState.model) && Intrinsics.m123810e(this.backClickAnalytics, conversationTopBarUiState.backClickAnalytics) && Intrinsics.m123810e(this.author, conversationTopBarUiState.author) && Intrinsics.m123810e(this.authorChannel, conversationTopBarUiState.authorChannel) && Intrinsics.m123810e(this.sentDateTime, conversationTopBarUiState.sentDateTime) && this.isRead == conversationTopBarUiState.isRead;
    }

    public final String getAuthor() {
        return this.author;
    }

    public final String getAuthorChannel() {
        return this.authorChannel;
    }

    public final AnalyticsUiState getBackClickAnalytics() {
        return this.backClickAnalytics;
    }

    @NotNull
    public final String getCardId() {
        return this.cardId;
    }

    public final o20 getConversationType() {
        return this.conversationType;
    }

    public final AbstractC62997f getModel() {
        return this.model;
    }

    public final String getParticipantId() {
        return this.participantId;
    }

    public final String getSentDateTime() {
        return this.sentDateTime;
    }

    public int hashCode() {
        int iHashCode = this.cardId.hashCode() * 31;
        String str = this.participantId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        o20 o20Var = this.conversationType;
        int iHashCode3 = (iHashCode2 + (o20Var == null ? 0 : o20Var.hashCode())) * 31;
        AbstractC62997f abstractC62997f = this.model;
        int iHashCode4 = (iHashCode3 + (abstractC62997f == null ? 0 : abstractC62997f.hashCode())) * 31;
        AnalyticsUiState analyticsUiState = this.backClickAnalytics;
        int iHashCode5 = (iHashCode4 + (analyticsUiState == null ? 0 : analyticsUiState.hashCode())) * 31;
        String str2 = this.author;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.authorChannel;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.sentDateTime;
        return ((iHashCode7 + (str4 != null ? str4.hashCode() : 0)) * 31) + Boolean.hashCode(this.isRead);
    }

    public final boolean isRead() {
        return this.isRead;
    }

    @NotNull
    public String toString() {
        return "ConversationTopBarUiState(cardId=" + this.cardId + ", participantId=" + this.participantId + ", conversationType=" + this.conversationType + ", model=" + this.model + ", backClickAnalytics=" + this.backClickAnalytics + ", author=" + this.author + ", authorChannel=" + this.authorChannel + ", sentDateTime=" + this.sentDateTime + ", isRead=" + this.isRead + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ConversationTopBarUiState(@NotNull ConversationTopBarDto dto) {
        Intrinsics.checkNotNullParameter(dto, "dto");
        String id4 = dto.getId();
        String participantId = dto.getParticipantId();
        o20 conversationType = dto.getConversationType();
        AbstractC62997f abstractC62997fGenerateConversationTopBarModel = INSTANCE.generateConversationTopBarModel(dto);
        String author = dto.getAuthor();
        String authorChannel = dto.getAuthorChannel();
        String sentDateTime = dto.getSentDateTime();
        Boolean isRead = dto.getIsRead();
        this(id4, participantId, conversationType, abstractC62997fGenerateConversationTopBarModel, null, author, authorChannel, sentDateTime, isRead != null ? isRead.booleanValue() : false);
    }
}
