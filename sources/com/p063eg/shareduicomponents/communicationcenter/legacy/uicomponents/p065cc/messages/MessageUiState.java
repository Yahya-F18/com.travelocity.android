package com.p063eg.shareduicomponents.communicationcenter.legacy.uicomponents.p065cc.messages;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import as1.AnalyticsUiState;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import ds1.EnumC23086n;
import ge.EgdsStylizedText;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg1.CommunicationCenterConversationCard;
import lg1.CommunicationCenterTripCollaborationConversationCard;
import md0.o20;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import qs1.AbstractC62997f;
import vr1.C78270g;

/* compiled from: MessageUiState.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b-\b\u0087\b\u0018\u00002\u00020\u0001:\u0001VB×\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001a\u0010\u001bB\u0011\b\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001a\u0010\u001eB\u0011\b\u0016\u0012\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b\u001a\u0010!Jà\u0001\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\r\u001a\u00020\u00022\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&HÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010-\u001a\u0004\b.\u0010%R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010-\u001a\u0004\b0\u0010%R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010-\u001a\u0004\b1\u0010%R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010-\u001a\u0004\b2\u0010%R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b;\u0010=R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b>\u0010-\u001a\u0004\b?\u0010%R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b5\u0010-\u001a\u0004\b@\u0010%R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bA\u0010-\u001a\u0004\bB\u0010%R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010-\u001a\u0004\bC\u0010%R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bC\u0010-\u001a\u0004\bA\u0010%R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b@\u0010-\u001a\u0004\bH\u0010%R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\b3\u0010KR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b1\u0010J\u001a\u0004\bD\u0010KR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bH\u0010-\u001a\u0004\bI\u0010%R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b?\u0010-\u001a\u0004\bL\u0010%R\u0017\u0010P\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b9\u0010M\u001a\u0004\bN\u0010OR\u0017\u0010R\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bN\u0010E\u001a\u0004\bQ\u0010GR\u0011\u0010T\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b>\u0010SR\u0011\u0010U\u001a\u00020\u00028G¢\u0006\u0006\u001a\u0004\b7\u0010S¨\u0006W"}, m122960d2 = {"Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/MessageUiState;", "", "", "author", "authorChannel", "sentDateTime", "id", "Lqs1/f$b;", "entityDetail", "Lqs1/f$a;", "tripDetails", "Lmd0/o20;", "conversationType", "title", "location", "lastMessage", "imageUrl", "iconToken", "Lds1/n;", "stateType", "timestamp", "Las1/c;", "clickAnalytics", "impressionAnalytics", "participantId", "viewDetailDeepLink", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lqs1/f$b;Lqs1/f$a;Lmd0/o20;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lds1/n;Ljava/lang/String;Las1/c;Las1/c;Ljava/lang/String;Ljava/lang/String;)V", "Llg1/e0;", "conversation", "(Llg1/e0;)V", "Llg1/i3;", "groupChatConversation", "(Llg1/i3;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lqs1/f$b;Lqs1/f$a;Lmd0/o20;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lds1/n;Ljava/lang/String;Las1/c;Las1/c;Ljava/lang/String;Ljava/lang/String;)Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/MessageUiState;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "d", "p", "k", "e", "Lqs1/f$b;", "i", "()Lqs1/f$b;", PhoneLaunchActivity.TAG, "Lqs1/f$a;", "s", "()Lqs1/f$a;", "g", "Lmd0/o20;", "()Lmd0/o20;", "h", "r", "n", "j", "getLastMessage", "l", "m", "Lds1/n;", "getStateType", "()Lds1/n;", "q", "o", "Las1/c;", "()Las1/c;", "getViewDetailDeepLink", "Z", "t", "()Z", "isRead", "getReverseStateType", "reverseStateType", "(Landroidx/compose/runtime/a;I)Ljava/lang/String;", "displayLastMessage", "contentDescription", "MissingProperties", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes18.dex */
public final /* data */ class MessageUiState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String author;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String authorChannel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String sentDateTime;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final AbstractC62997f.b entityDetail;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final AbstractC62997f.a tripDetails;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final o20 conversationType;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String location;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String lastMessage;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String imageUrl;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final String iconToken;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final EnumC23086n stateType;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final String timestamp;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState clickAnalytics;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState impressionAnalytics;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final String participantId;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final String viewDetailDeepLink;

    /* renamed from: s, reason: from kotlin metadata */
    public final boolean isRead;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final EnumC23086n reverseStateType;

    /* compiled from: MessageUiState.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/eg/shareduicomponents/communicationcenter/legacy/uicomponents/cc/messages/MessageUiState$MissingProperties;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", GrowthMobileProviderImpl.MESSAGE, "<init>", "(Ljava/lang/String;)V", "d", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class MissingProperties extends Exception {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MissingProperties(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
            this.message = message;
        }

        @Override // java.lang.Throwable
        @NotNull
        public String getMessage() {
            return this.message;
        }
    }

    /* compiled from: MessageUiState.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessageUiState$a */
    public /* synthetic */ class C9131a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f44931a;

        static {
            int[] iArr = new int[EnumC23086n.values().length];
            try {
                iArr[EnumC23086n.f80136e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f44931a = iArr;
        }
    }

    public MessageUiState() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null);
    }

    /* renamed from: b */
    public static /* synthetic */ MessageUiState m35930b(MessageUiState messageUiState, String str, String str2, String str3, String str4, AbstractC62997f.b bVar, AbstractC62997f.a aVar, o20 o20Var, String str5, String str6, String str7, String str8, String str9, EnumC23086n enumC23086n, String str10, AnalyticsUiState analyticsUiState, AnalyticsUiState analyticsUiState2, String str11, String str12, int i14, Object obj) {
        String str13;
        String str14;
        String str15 = (i14 & 1) != 0 ? messageUiState.author : str;
        String str16 = (i14 & 2) != 0 ? messageUiState.authorChannel : str2;
        String str17 = (i14 & 4) != 0 ? messageUiState.sentDateTime : str3;
        String str18 = (i14 & 8) != 0 ? messageUiState.id : str4;
        AbstractC62997f.b bVar2 = (i14 & 16) != 0 ? messageUiState.entityDetail : bVar;
        AbstractC62997f.a aVar2 = (i14 & 32) != 0 ? messageUiState.tripDetails : aVar;
        o20 o20Var2 = (i14 & 64) != 0 ? messageUiState.conversationType : o20Var;
        String str19 = (i14 & 128) != 0 ? messageUiState.title : str5;
        String str20 = (i14 & 256) != 0 ? messageUiState.location : str6;
        String str21 = (i14 & 512) != 0 ? messageUiState.lastMessage : str7;
        String str22 = (i14 & 1024) != 0 ? messageUiState.imageUrl : str8;
        String str23 = (i14 & 2048) != 0 ? messageUiState.iconToken : str9;
        EnumC23086n enumC23086n2 = (i14 & 4096) != 0 ? messageUiState.stateType : enumC23086n;
        String str24 = (i14 & Segment.SIZE) != 0 ? messageUiState.timestamp : str10;
        String str25 = str15;
        AnalyticsUiState analyticsUiState3 = (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? messageUiState.clickAnalytics : analyticsUiState;
        AnalyticsUiState analyticsUiState4 = (i14 & 32768) != 0 ? messageUiState.impressionAnalytics : analyticsUiState2;
        String str26 = (i14 & 65536) != 0 ? messageUiState.participantId : str11;
        if ((i14 & 131072) != 0) {
            str14 = str26;
            str13 = messageUiState.viewDetailDeepLink;
        } else {
            str13 = str12;
            str14 = str26;
        }
        return messageUiState.m35931a(str25, str16, str17, str18, bVar2, aVar2, o20Var2, str19, str20, str21, str22, str23, enumC23086n2, str24, analyticsUiState3, analyticsUiState4, str14, str13);
    }

    @NotNull
    /* renamed from: a */
    public final MessageUiState m35931a(String author, String authorChannel, String sentDateTime, @NotNull String id4, AbstractC62997f.b entityDetail, AbstractC62997f.a tripDetails, o20 conversationType, @NotNull String title, String location, String lastMessage, @NotNull String imageUrl, @NotNull String iconToken, EnumC23086n stateType, String timestamp, AnalyticsUiState clickAnalytics, AnalyticsUiState impressionAnalytics, String participantId, String viewDetailDeepLink) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(iconToken, "iconToken");
        return new MessageUiState(author, authorChannel, sentDateTime, id4, entityDetail, tripDetails, conversationType, title, location, lastMessage, imageUrl, iconToken, stateType, timestamp, clickAnalytics, impressionAnalytics, participantId, viewDetailDeepLink);
    }

    /* renamed from: c, reason: from getter */
    public final String getAuthor() {
        return this.author;
    }

    /* renamed from: d, reason: from getter */
    public final String getAuthorChannel() {
        return this.authorChannel;
    }

    /* renamed from: e, reason: from getter */
    public final AnalyticsUiState getClickAnalytics() {
        return this.clickAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MessageUiState)) {
            return false;
        }
        MessageUiState messageUiState = (MessageUiState) other;
        return Intrinsics.m123810e(this.author, messageUiState.author) && Intrinsics.m123810e(this.authorChannel, messageUiState.authorChannel) && Intrinsics.m123810e(this.sentDateTime, messageUiState.sentDateTime) && Intrinsics.m123810e(this.id, messageUiState.id) && Intrinsics.m123810e(this.entityDetail, messageUiState.entityDetail) && Intrinsics.m123810e(this.tripDetails, messageUiState.tripDetails) && this.conversationType == messageUiState.conversationType && Intrinsics.m123810e(this.title, messageUiState.title) && Intrinsics.m123810e(this.location, messageUiState.location) && Intrinsics.m123810e(this.lastMessage, messageUiState.lastMessage) && Intrinsics.m123810e(this.imageUrl, messageUiState.imageUrl) && Intrinsics.m123810e(this.iconToken, messageUiState.iconToken) && this.stateType == messageUiState.stateType && Intrinsics.m123810e(this.timestamp, messageUiState.timestamp) && Intrinsics.m123810e(this.clickAnalytics, messageUiState.clickAnalytics) && Intrinsics.m123810e(this.impressionAnalytics, messageUiState.impressionAnalytics) && Intrinsics.m123810e(this.participantId, messageUiState.participantId) && Intrinsics.m123810e(this.viewDetailDeepLink, messageUiState.viewDetailDeepLink);
    }

    @JvmName
    @NotNull
    /* renamed from: f */
    public final String m35935f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-319653330);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-319653330, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessageUiState.<get-contentDescription> (MessageUiState.kt:104)");
        }
        interfaceC3048a.mo12271u(1477508350);
        String strM223057b = !this.isRead ? C71330i.m223057b(C9130R.string.a11_new_message, interfaceC3048a, 0) : "";
        interfaceC3048a.mo12262r();
        String strM35937h = m35937h(interfaceC3048a, i14 & 14);
        String str = this.timestamp;
        String str2 = strM223057b + " " + strM35937h + ", " + (str != null ? str : "") + TypeaheadConstants.DOT_VALUE;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return str2;
    }

    /* renamed from: g, reason: from getter */
    public final o20 getConversationType() {
        return this.conversationType;
    }

    @JvmName
    @NotNull
    /* renamed from: h */
    public final String m35937h(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1859431302);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1859431302, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.cc.messages.MessageUiState.<get-displayLastMessage> (MessageUiState.kt:97)");
        }
        String str = this.lastMessage;
        String strM223057b = (str == null || str.length() == 0) ? C71330i.m223057b(C9130R.string.inbox_messages_default_last_message, interfaceC3048a, 0) : this.lastMessage;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    public int hashCode() {
        String str = this.author;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.authorChannel;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.sentDateTime;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.id.hashCode()) * 31;
        AbstractC62997f.b bVar = this.entityDetail;
        int iHashCode4 = (iHashCode3 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        AbstractC62997f.a aVar = this.tripDetails;
        int iHashCode5 = (iHashCode4 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        o20 o20Var = this.conversationType;
        int iHashCode6 = (((iHashCode5 + (o20Var == null ? 0 : o20Var.hashCode())) * 31) + this.title.hashCode()) * 31;
        String str4 = this.location;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.lastMessage;
        int iHashCode8 = (((((iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.imageUrl.hashCode()) * 31) + this.iconToken.hashCode()) * 31;
        EnumC23086n enumC23086n = this.stateType;
        int iHashCode9 = (iHashCode8 + (enumC23086n == null ? 0 : enumC23086n.hashCode())) * 31;
        String str6 = this.timestamp;
        int iHashCode10 = (iHashCode9 + (str6 == null ? 0 : str6.hashCode())) * 31;
        AnalyticsUiState analyticsUiState = this.clickAnalytics;
        int iHashCode11 = (iHashCode10 + (analyticsUiState == null ? 0 : analyticsUiState.hashCode())) * 31;
        AnalyticsUiState analyticsUiState2 = this.impressionAnalytics;
        int iHashCode12 = (iHashCode11 + (analyticsUiState2 == null ? 0 : analyticsUiState2.hashCode())) * 31;
        String str7 = this.participantId;
        int iHashCode13 = (iHashCode12 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.viewDetailDeepLink;
        return iHashCode13 + (str8 != null ? str8.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final AbstractC62997f.b getEntityDetail() {
        return this.entityDetail;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getIconToken() {
        return this.iconToken;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    /* renamed from: m, reason: from getter */
    public final AnalyticsUiState getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: n, reason: from getter */
    public final String getLocation() {
        return this.location;
    }

    /* renamed from: o, reason: from getter */
    public final String getParticipantId() {
        return this.participantId;
    }

    /* renamed from: p, reason: from getter */
    public final String getSentDateTime() {
        return this.sentDateTime;
    }

    /* renamed from: q, reason: from getter */
    public final String getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: s, reason: from getter */
    public final AbstractC62997f.a getTripDetails() {
        return this.tripDetails;
    }

    /* renamed from: t, reason: from getter */
    public final boolean getIsRead() {
        return this.isRead;
    }

    @NotNull
    public String toString() {
        return "MessageUiState(author=" + this.author + ", authorChannel=" + this.authorChannel + ", sentDateTime=" + this.sentDateTime + ", id=" + this.id + ", entityDetail=" + this.entityDetail + ", tripDetails=" + this.tripDetails + ", conversationType=" + this.conversationType + ", title=" + this.title + ", location=" + this.location + ", lastMessage=" + this.lastMessage + ", imageUrl=" + this.imageUrl + ", iconToken=" + this.iconToken + ", stateType=" + this.stateType + ", timestamp=" + this.timestamp + ", clickAnalytics=" + this.clickAnalytics + ", impressionAnalytics=" + this.impressionAnalytics + ", participantId=" + this.participantId + ", viewDetailDeepLink=" + this.viewDetailDeepLink + ")";
    }

    public MessageUiState(String str, String str2, String str3, @NotNull String id4, AbstractC62997f.b bVar, AbstractC62997f.a aVar, o20 o20Var, @NotNull String title, String str4, String str5, @NotNull String imageUrl, @NotNull String iconToken, EnumC23086n enumC23086n, String str6, AnalyticsUiState analyticsUiState, AnalyticsUiState analyticsUiState2, String str7, String str8) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(iconToken, "iconToken");
        this.author = str;
        this.authorChannel = str2;
        this.sentDateTime = str3;
        this.id = id4;
        this.entityDetail = bVar;
        this.tripDetails = aVar;
        this.conversationType = o20Var;
        this.title = title;
        this.location = str4;
        this.lastMessage = str5;
        this.imageUrl = imageUrl;
        this.iconToken = iconToken;
        this.stateType = enumC23086n;
        this.timestamp = str6;
        this.clickAnalytics = analyticsUiState;
        this.impressionAnalytics = analyticsUiState2;
        this.participantId = str7;
        this.viewDetailDeepLink = str8;
        EnumC23086n enumC23086n2 = EnumC23086n.f80135d;
        this.isRead = enumC23086n == enumC23086n2;
        this.reverseStateType = (enumC23086n == null ? -1 : C9131a.f44931a[enumC23086n.ordinal()]) != 1 ? EnumC23086n.f80136e : enumC23086n2;
    }

    public /* synthetic */ MessageUiState(String str, String str2, String str3, String str4, AbstractC62997f.b bVar, AbstractC62997f.a aVar, o20 o20Var, String str5, String str6, String str7, String str8, String str9, EnumC23086n enumC23086n, String str10, AnalyticsUiState analyticsUiState, AnalyticsUiState analyticsUiState2, String str11, String str12, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? "" : str4, (i14 & 16) != 0 ? null : bVar, (i14 & 32) != 0 ? null : aVar, (i14 & 64) != 0 ? null : o20Var, (i14 & 128) != 0 ? "" : str5, (i14 & 256) != 0 ? null : str6, (i14 & 512) != 0 ? null : str7, (i14 & 1024) != 0 ? "" : str8, (i14 & 2048) == 0 ? str9 : "", (i14 & 4096) != 0 ? null : enumC23086n, (i14 & Segment.SIZE) != 0 ? null : str10, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? null : analyticsUiState, (i14 & 32768) != 0 ? null : analyticsUiState2, (i14 & 65536) != 0 ? null : str11, (i14 & 131072) != 0 ? null : str12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MessageUiState(@NotNull CommunicationCenterConversationCard conversation) throws MissingProperties {
        EgdsStylizedText egdsStylizedText;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        String author = conversation.getAuthor();
        String authorChannel = conversation.getAuthorChannel();
        String sentDateTime = conversation.getSentDateTime();
        String cardId = conversation.getCardId();
        AbstractC62997f.b bVarM245906s = C78270g.m245906s(conversation);
        o20 conversationType = conversation.getConversationType();
        String strM245879M = C78270g.m245879M(conversation);
        String str = !(strM245879M == null || strM245879M.length() == 0) ? strM245879M : null;
        if (str != null) {
            CommunicationCenterConversationCard.Location location = conversation.getLocation();
            String text = (location == null || (egdsStylizedText = location.getEgdsStylizedText()) == null) ? null : egdsStylizedText.getText();
            String strM245896i = C78270g.m245896i(conversation, 0);
            String strM245910w = C78270g.m245910w(conversation);
            strM245910w = strM245910w == null || strM245910w.length() == 0 ? null : strM245910w;
            if (strM245910w != null) {
                EnumC23086n enumC23086nM245875I = C78270g.m245875I(conversation);
                String strM245877K = C78270g.m245877K(conversation);
                ClientSideAnalytics clientSideAnalyticsM245901n = C78270g.m245901n(conversation, 0, 1, null);
                AnalyticsUiState analyticsUiState = clientSideAnalyticsM245901n != null ? new AnalyticsUiState(clientSideAnalyticsM245901n, false, 2, (DefaultConstructorMarker) null) : null;
                ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM245913z = C78270g.m245913z(conversation, 0, 1, null);
                this(author, authorChannel, sentDateTime, cardId, bVarM245906s, null, conversationType, str, text, strM245896i, strM245910w, null, enumC23086nM245875I, strM245877K, analyticsUiState, clientSideImpressionEventAnalyticsM245913z != null ? new AnalyticsUiState(clientSideImpressionEventAnalyticsM245913z, false, 2, (DefaultConstructorMarker) null) : null, conversation.getParticipantId(), C78270g.m245885S(conversation), 2080, null);
                return;
            }
            throw new MissingProperties("The image url of the message with id " + conversation.getCardId() + " is null or empty");
        }
        throw new MissingProperties("The title of the message with id " + conversation.getCardId() + " is null or empty");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MessageUiState(@NotNull CommunicationCenterTripCollaborationConversationCard groupChatConversation) throws MissingProperties {
        Intrinsics.checkNotNullParameter(groupChatConversation, "groupChatConversation");
        String author = groupChatConversation.getAuthor();
        String authorChannel = groupChatConversation.getAuthorChannel();
        String sentDateTime = groupChatConversation.getSentDateTime();
        String cardId = groupChatConversation.getCardId();
        AbstractC62997f.a aVarM245884R = C78270g.m245884R(groupChatConversation);
        o20 conversationType = groupChatConversation.getConversationType();
        String strM245880N = C78270g.m245880N(groupChatConversation);
        String str = !(strM245880N == null || strM245880N.length() == 0) ? strM245880N : null;
        if (str != null) {
            String strM245874H = C78270g.m245874H(groupChatConversation);
            String strM245898k = C78270g.m245898k(groupChatConversation, 0, 1, null);
            String strM245909v = C78270g.m245909v(groupChatConversation);
            EnumC23086n enumC23086nM245876J = C78270g.m245876J(groupChatConversation);
            String strM245878L = C78270g.m245878L(groupChatConversation);
            ClientSideAnalytics clientSideAnalyticsM245902o = C78270g.m245902o(groupChatConversation, 0, 1, null);
            AnalyticsUiState analyticsUiState = clientSideAnalyticsM245902o != null ? new AnalyticsUiState(clientSideAnalyticsM245902o, false, 2, (DefaultConstructorMarker) null) : null;
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM245867A = C78270g.m245867A(groupChatConversation, 0, 1, null);
            this(author, authorChannel, sentDateTime, cardId, null, aVarM245884R, conversationType, str, strM245874H, strM245898k, null, strM245909v, enumC23086nM245876J, strM245878L, analyticsUiState, clientSideImpressionEventAnalyticsM245867A != null ? new AnalyticsUiState(clientSideImpressionEventAnalyticsM245867A, false, 2, (DefaultConstructorMarker) null) : null, groupChatConversation.getParticipantId(), null, 1040, null);
            return;
        }
        throw new MissingProperties("The title of the message with id " + groupChatConversation.getCardId() + " is null or empty");
    }
}
