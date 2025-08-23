package com.expedia.communications.data.model;

import as1.AnalyticsUiState;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC62997f;

/* compiled from: CreateOrResumeConversationModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001B{\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0014J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0014J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0014J\u0012\u0010 \u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b \u0010!J\u0086\u0001\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0014J\u0010\u0010&\u001a\u00020%HÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010)\u001a\u00020\u000f2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b-\u0010\u0014R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b/\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00100\u001a\u0004\b1\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b3\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b4\u0010\u001bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b5\u0010\u0014R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010+\u001a\u0004\b6\u0010\u0014R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b7\u0010\u0014R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u00108\u001a\u0004\b\u0010\u0010!¨\u00069"}, m122960d2 = {"Lcom/expedia/communications/data/model/CreateOrResumeConversationModel;", "", "", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "participantId", "Lcom/expedia/communications/data/model/CommunicationCenterError;", "errorMessage", "Lqs1/f$b;", "entityDetail", "Las1/c;", "impressionAnalytics", "backClickAnalyticsUiState", "author", "authorChannel", "sentDateTime", "", "isRead", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/communications/data/model/CommunicationCenterError;Lqs1/f$b;Las1/c;Las1/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/expedia/communications/data/model/CommunicationCenterError;", "component4", "()Lqs1/f$b;", "component5", "()Las1/c;", "component6", "component7", "component8", "component9", "component10", "()Ljava/lang/Boolean;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/communications/data/model/CommunicationCenterError;Lqs1/f$b;Las1/c;Las1/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)Lcom/expedia/communications/data/model/CreateOrResumeConversationModel;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getConversationId", "getParticipantId", "Lcom/expedia/communications/data/model/CommunicationCenterError;", "getErrorMessage", "Lqs1/f$b;", "getEntityDetail", "Las1/c;", "getImpressionAnalytics", "getBackClickAnalyticsUiState", "getAuthor", "getAuthorChannel", "getSentDateTime", "Ljava/lang/Boolean;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CreateOrResumeConversationModel {
    public static final int $stable = AbstractC62997f.b.f251339i;
    private final String author;
    private final String authorChannel;
    private final AnalyticsUiState backClickAnalyticsUiState;

    @NotNull
    private final String conversationId;
    private final AbstractC62997f.b entityDetail;
    private final CommunicationCenterError errorMessage;
    private final AnalyticsUiState impressionAnalytics;
    private final Boolean isRead;
    private final String participantId;
    private final String sentDateTime;

    public CreateOrResumeConversationModel(@NotNull String conversationId, String str, CommunicationCenterError communicationCenterError, AbstractC62997f.b bVar, AnalyticsUiState analyticsUiState, AnalyticsUiState analyticsUiState2, String str2, String str3, String str4, Boolean bool) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.conversationId = conversationId;
        this.participantId = str;
        this.errorMessage = communicationCenterError;
        this.entityDetail = bVar;
        this.impressionAnalytics = analyticsUiState;
        this.backClickAnalyticsUiState = analyticsUiState2;
        this.author = str2;
        this.authorChannel = str3;
        this.sentDateTime = str4;
        this.isRead = bool;
    }

    public static /* synthetic */ CreateOrResumeConversationModel copy$default(CreateOrResumeConversationModel createOrResumeConversationModel, String str, String str2, CommunicationCenterError communicationCenterError, AbstractC62997f.b bVar, AnalyticsUiState analyticsUiState, AnalyticsUiState analyticsUiState2, String str3, String str4, String str5, Boolean bool, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = createOrResumeConversationModel.conversationId;
        }
        if ((i14 & 2) != 0) {
            str2 = createOrResumeConversationModel.participantId;
        }
        if ((i14 & 4) != 0) {
            communicationCenterError = createOrResumeConversationModel.errorMessage;
        }
        if ((i14 & 8) != 0) {
            bVar = createOrResumeConversationModel.entityDetail;
        }
        if ((i14 & 16) != 0) {
            analyticsUiState = createOrResumeConversationModel.impressionAnalytics;
        }
        if ((i14 & 32) != 0) {
            analyticsUiState2 = createOrResumeConversationModel.backClickAnalyticsUiState;
        }
        if ((i14 & 64) != 0) {
            str3 = createOrResumeConversationModel.author;
        }
        if ((i14 & 128) != 0) {
            str4 = createOrResumeConversationModel.authorChannel;
        }
        if ((i14 & 256) != 0) {
            str5 = createOrResumeConversationModel.sentDateTime;
        }
        if ((i14 & 512) != 0) {
            bool = createOrResumeConversationModel.isRead;
        }
        String str6 = str5;
        Boolean bool2 = bool;
        String str7 = str3;
        String str8 = str4;
        AnalyticsUiState analyticsUiState3 = analyticsUiState;
        AnalyticsUiState analyticsUiState4 = analyticsUiState2;
        return createOrResumeConversationModel.copy(str, str2, communicationCenterError, bVar, analyticsUiState3, analyticsUiState4, str7, str8, str6, bool2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getConversationId() {
        return this.conversationId;
    }

    /* renamed from: component10, reason: from getter */
    public final Boolean getIsRead() {
        return this.isRead;
    }

    /* renamed from: component2, reason: from getter */
    public final String getParticipantId() {
        return this.participantId;
    }

    /* renamed from: component3, reason: from getter */
    public final CommunicationCenterError getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: component4, reason: from getter */
    public final AbstractC62997f.b getEntityDetail() {
        return this.entityDetail;
    }

    /* renamed from: component5, reason: from getter */
    public final AnalyticsUiState getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: component6, reason: from getter */
    public final AnalyticsUiState getBackClickAnalyticsUiState() {
        return this.backClickAnalyticsUiState;
    }

    /* renamed from: component7, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* renamed from: component8, reason: from getter */
    public final String getAuthorChannel() {
        return this.authorChannel;
    }

    /* renamed from: component9, reason: from getter */
    public final String getSentDateTime() {
        return this.sentDateTime;
    }

    @NotNull
    public final CreateOrResumeConversationModel copy(@NotNull String conversationId, String participantId, CommunicationCenterError errorMessage, AbstractC62997f.b entityDetail, AnalyticsUiState impressionAnalytics, AnalyticsUiState backClickAnalyticsUiState, String author, String authorChannel, String sentDateTime, Boolean isRead) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return new CreateOrResumeConversationModel(conversationId, participantId, errorMessage, entityDetail, impressionAnalytics, backClickAnalyticsUiState, author, authorChannel, sentDateTime, isRead);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateOrResumeConversationModel)) {
            return false;
        }
        CreateOrResumeConversationModel createOrResumeConversationModel = (CreateOrResumeConversationModel) other;
        return Intrinsics.m123810e(this.conversationId, createOrResumeConversationModel.conversationId) && Intrinsics.m123810e(this.participantId, createOrResumeConversationModel.participantId) && Intrinsics.m123810e(this.errorMessage, createOrResumeConversationModel.errorMessage) && Intrinsics.m123810e(this.entityDetail, createOrResumeConversationModel.entityDetail) && Intrinsics.m123810e(this.impressionAnalytics, createOrResumeConversationModel.impressionAnalytics) && Intrinsics.m123810e(this.backClickAnalyticsUiState, createOrResumeConversationModel.backClickAnalyticsUiState) && Intrinsics.m123810e(this.author, createOrResumeConversationModel.author) && Intrinsics.m123810e(this.authorChannel, createOrResumeConversationModel.authorChannel) && Intrinsics.m123810e(this.sentDateTime, createOrResumeConversationModel.sentDateTime) && Intrinsics.m123810e(this.isRead, createOrResumeConversationModel.isRead);
    }

    public final String getAuthor() {
        return this.author;
    }

    public final String getAuthorChannel() {
        return this.authorChannel;
    }

    public final AnalyticsUiState getBackClickAnalyticsUiState() {
        return this.backClickAnalyticsUiState;
    }

    @NotNull
    public final String getConversationId() {
        return this.conversationId;
    }

    public final AbstractC62997f.b getEntityDetail() {
        return this.entityDetail;
    }

    public final CommunicationCenterError getErrorMessage() {
        return this.errorMessage;
    }

    public final AnalyticsUiState getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public final String getParticipantId() {
        return this.participantId;
    }

    public final String getSentDateTime() {
        return this.sentDateTime;
    }

    public int hashCode() {
        int iHashCode = this.conversationId.hashCode() * 31;
        String str = this.participantId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CommunicationCenterError communicationCenterError = this.errorMessage;
        int iHashCode3 = (iHashCode2 + (communicationCenterError == null ? 0 : communicationCenterError.hashCode())) * 31;
        AbstractC62997f.b bVar = this.entityDetail;
        int iHashCode4 = (iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        AnalyticsUiState analyticsUiState = this.impressionAnalytics;
        int iHashCode5 = (iHashCode4 + (analyticsUiState == null ? 0 : analyticsUiState.hashCode())) * 31;
        AnalyticsUiState analyticsUiState2 = this.backClickAnalyticsUiState;
        int iHashCode6 = (iHashCode5 + (analyticsUiState2 == null ? 0 : analyticsUiState2.hashCode())) * 31;
        String str2 = this.author;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.authorChannel;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.sentDateTime;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.isRead;
        return iHashCode9 + (bool != null ? bool.hashCode() : 0);
    }

    public final Boolean isRead() {
        return this.isRead;
    }

    @NotNull
    public String toString() {
        return "CreateOrResumeConversationModel(conversationId=" + this.conversationId + ", participantId=" + this.participantId + ", errorMessage=" + this.errorMessage + ", entityDetail=" + this.entityDetail + ", impressionAnalytics=" + this.impressionAnalytics + ", backClickAnalyticsUiState=" + this.backClickAnalyticsUiState + ", author=" + this.author + ", authorChannel=" + this.authorChannel + ", sentDateTime=" + this.sentDateTime + ", isRead=" + this.isRead + ")";
    }

    public /* synthetic */ CreateOrResumeConversationModel(String str, String str2, CommunicationCenterError communicationCenterError, AbstractC62997f.b bVar, AnalyticsUiState analyticsUiState, AnalyticsUiState analyticsUiState2, String str3, String str4, String str5, Boolean bool, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : communicationCenterError, (i14 & 8) != 0 ? null : bVar, (i14 & 16) != 0 ? null : analyticsUiState, (i14 & 32) != 0 ? null : analyticsUiState2, (i14 & 64) != 0 ? null : str3, (i14 & 128) != 0 ? null : str4, (i14 & 256) != 0 ? null : str5, (i14 & 512) != 0 ? null : bool);
    }
}
