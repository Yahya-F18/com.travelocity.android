package qs1;

import as1.AnalyticsUiState;
import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStylizedText;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p699wb.CommunicationCenterMessagesQuery;
import re.CommunicationCenterBody;

/* compiled from: ConversationModel.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017B\u0011\b\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0016\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\u001b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b*\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010'\u001a\u0004\b+\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b-\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b/\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b.\u00102R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b*\u00103\u001a\u0004\b4\u00105R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b6\u0010'\u001a\u0004\b&\u0010\u001fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b7\u0010'\u001a\u0004\b)\u0010\u001fR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b8\u0010\u001fR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b9\u0010'\u001a\u0004\b:\u0010\u001fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b;\u0010'\u001a\u0004\b6\u0010\u001fR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b7\u0010>R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b,\u0010AR\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bB\u0010@\u001a\u0004\b0\u0010A¨\u0006C"}, m122960d2 = {"Lqs1/d;", "", "", "cardId", "participantId", "title", "body", "imageUrl", "Lqs1/g;", "conversationTypeModel", "Lqs1/e;", "state", "author", "authorChannel", "dateText", "lastMessage", "sentDateTime", "Lqs1/f;", "topBarModel", "Las1/c;", "clickAnalytics", "impressionAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lqs1/g;Lqs1/e;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lqs1/f;Las1/c;Las1/c;)V", "Lwb/j$b;", "card", "(Lwb/j$b;)V", "", "j", "()Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "g", "getTitle", "d", "getBody", "e", "getImageUrl", PhoneLaunchActivity.TAG, "Lqs1/g;", "()Lqs1/g;", "Lqs1/e;", "getState", "()Lqs1/e;", "h", "i", "getDateText", "k", "getLastMessage", "l", "m", "Lqs1/f;", "()Lqs1/f;", "n", "Las1/c;", "()Las1/c;", "o", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class ConversationModel {

    /* renamed from: p */
    public static final int f251307p = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String cardId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String participantId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String body;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String imageUrl;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC62998g conversationTypeModel;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC62995e state;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String author;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String authorChannel;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String dateText;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String lastMessage;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String sentDateTime;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final AbstractC62997f topBarModel;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState clickAnalytics;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState impressionAnalytics;

    public ConversationModel(@NotNull String cardId, @NotNull String participantId, @NotNull String title, @NotNull String body, @NotNull String imageUrl, @NotNull EnumC62998g conversationTypeModel, @NotNull EnumC62995e state, @NotNull String author, @NotNull String authorChannel, @NotNull String dateText, String str, String str2, AbstractC62997f abstractC62997f, AnalyticsUiState analyticsUiState, AnalyticsUiState analyticsUiState2) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(conversationTypeModel, "conversationTypeModel");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(authorChannel, "authorChannel");
        Intrinsics.checkNotNullParameter(dateText, "dateText");
        this.cardId = cardId;
        this.participantId = participantId;
        this.title = title;
        this.body = body;
        this.imageUrl = imageUrl;
        this.conversationTypeModel = conversationTypeModel;
        this.state = state;
        this.author = author;
        this.authorChannel = authorChannel;
        this.dateText = dateText;
        this.lastMessage = str;
        this.sentDateTime = str2;
        this.topBarModel = abstractC62997f;
        this.clickAnalytics = analyticsUiState;
        this.impressionAnalytics = analyticsUiState2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getAuthorChannel() {
        return this.authorChannel;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getCardId() {
        return this.cardId;
    }

    /* renamed from: d, reason: from getter */
    public final AnalyticsUiState getClickAnalytics() {
        return this.clickAnalytics;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EnumC62998g getConversationTypeModel() {
        return this.conversationTypeModel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversationModel)) {
            return false;
        }
        ConversationModel conversationModel = (ConversationModel) other;
        return Intrinsics.m123810e(this.cardId, conversationModel.cardId) && Intrinsics.m123810e(this.participantId, conversationModel.participantId) && Intrinsics.m123810e(this.title, conversationModel.title) && Intrinsics.m123810e(this.body, conversationModel.body) && Intrinsics.m123810e(this.imageUrl, conversationModel.imageUrl) && this.conversationTypeModel == conversationModel.conversationTypeModel && this.state == conversationModel.state && Intrinsics.m123810e(this.author, conversationModel.author) && Intrinsics.m123810e(this.authorChannel, conversationModel.authorChannel) && Intrinsics.m123810e(this.dateText, conversationModel.dateText) && Intrinsics.m123810e(this.lastMessage, conversationModel.lastMessage) && Intrinsics.m123810e(this.sentDateTime, conversationModel.sentDateTime) && Intrinsics.m123810e(this.topBarModel, conversationModel.topBarModel) && Intrinsics.m123810e(this.clickAnalytics, conversationModel.clickAnalytics) && Intrinsics.m123810e(this.impressionAnalytics, conversationModel.impressionAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final AnalyticsUiState getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getParticipantId() {
        return this.participantId;
    }

    /* renamed from: h, reason: from getter */
    public final String getSentDateTime() {
        return this.sentDateTime;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((this.cardId.hashCode() * 31) + this.participantId.hashCode()) * 31) + this.title.hashCode()) * 31) + this.body.hashCode()) * 31) + this.imageUrl.hashCode()) * 31) + this.conversationTypeModel.hashCode()) * 31) + this.state.hashCode()) * 31) + this.author.hashCode()) * 31) + this.authorChannel.hashCode()) * 31) + this.dateText.hashCode()) * 31;
        String str = this.lastMessage;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.sentDateTime;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        AbstractC62997f abstractC62997f = this.topBarModel;
        int iHashCode4 = (iHashCode3 + (abstractC62997f == null ? 0 : abstractC62997f.hashCode())) * 31;
        AnalyticsUiState analyticsUiState = this.clickAnalytics;
        int iHashCode5 = (iHashCode4 + (analyticsUiState == null ? 0 : analyticsUiState.hashCode())) * 31;
        AnalyticsUiState analyticsUiState2 = this.impressionAnalytics;
        return iHashCode5 + (analyticsUiState2 != null ? analyticsUiState2.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final AbstractC62997f getTopBarModel() {
        return this.topBarModel;
    }

    /* renamed from: j */
    public final boolean m196067j() {
        return this.state == EnumC62995e.f251327f;
    }

    @NotNull
    public String toString() {
        return "ConversationModel(cardId=" + this.cardId + ", participantId=" + this.participantId + ", title=" + this.title + ", body=" + this.body + ", imageUrl=" + this.imageUrl + ", conversationTypeModel=" + this.conversationTypeModel + ", state=" + this.state + ", author=" + this.author + ", authorChannel=" + this.authorChannel + ", dateText=" + this.dateText + ", lastMessage=" + this.lastMessage + ", sentDateTime=" + this.sentDateTime + ", topBarModel=" + this.topBarModel + ", clickAnalytics=" + this.clickAnalytics + ", impressionAnalytics=" + this.impressionAnalytics + ")";
    }

    public /* synthetic */ ConversationModel(String str, String str2, String str3, String str4, String str5, EnumC62998g enumC62998g, EnumC62995e enumC62995e, String str6, String str7, String str8, String str9, String str10, AbstractC62997f abstractC62997f, AnalyticsUiState analyticsUiState, AnalyticsUiState analyticsUiState2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, enumC62998g, enumC62995e, str6, str7, str8, (i14 & 1024) != 0 ? null : str9, (i14 & 2048) != 0 ? null : str10, (i14 & 4096) != 0 ? null : abstractC62997f, (i14 & Segment.SIZE) != 0 ? null : analyticsUiState, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : analyticsUiState2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ConversationModel(@NotNull CommunicationCenterMessagesQuery.Card card) {
        EgdsStylizedText egdsStylizedTextM248656a;
        EgdsStylizedText egdsStylizedTextM248654a;
        CommunicationCenterBody.Body aVar;
        EgdsStylizedText egdsStylizedTextM201076a;
        EgdsStylizedText egdsStylizedTextM248658a;
        Intrinsics.checkNotNullParameter(card, "card");
        String strM248629c = card.getCardId();
        CommunicationCenterMessagesQuery.Title mVarM248635i = card.getTitle();
        String text = null;
        String text2 = (mVarM248635i == null || (egdsStylizedTextM248658a = mVarM248635i.getEgdsStylizedText()) == null) ? null : egdsStylizedTextM248658a.getText();
        text2 = text2 == null ? "" : text2;
        List<CommunicationCenterBody.Body> listM201075a = card.getCommunicationCenterBody().m201075a();
        String text3 = (listM201075a == null || (aVar = (CommunicationCenterBody.Body) CollectionsKt.firstOrNull(listM201075a)) == null || (egdsStylizedTextM201076a = aVar.getEgdsStylizedText()) == null) ? null : egdsStylizedTextM201076a.getText();
        text3 = text3 == null ? "" : text3;
        String strM120543g = card.getImage().getImage().m120543g();
        EnumC62998g enumC62998g = EnumC62998g.f251344d;
        EnumC62995e enumC62995eM196071a = EnumC62995e.INSTANCE.m196071a(card.getState());
        CommunicationCenterMessagesQuery.Label kVarM248632f = card.getLabel();
        String text4 = (kVarM248632f == null || (egdsStylizedTextM248654a = kVarM248632f.getEgdsStylizedText()) == null) ? null : egdsStylizedTextM248654a.getText();
        text4 = text4 == null ? "" : text4;
        CommunicationCenterMessagesQuery.TimeStamp lVarM248634h = card.getTimeStamp();
        if (lVarM248634h != null && (egdsStylizedTextM248656a = lVarM248634h.getEgdsStylizedText()) != null) {
            text = egdsStylizedTextM248656a.getText();
        }
        this(strM248629c, "1234", text2, text3, strM120543g, enumC62998g, enumC62995eM196071a, text4, "", text == null ? "" : text, null, null, null, null, null, 31744, null);
    }
}
