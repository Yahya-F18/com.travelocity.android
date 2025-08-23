package com.expedia.bookings.deeplink;

import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripCollaborationDeepLink.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\u0018\u00002\u00020\u00012\u00020\u0002B=\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\u001a\u0010\u0007\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\f\"\u0004\b\u0014\u0010\u000eR\u001a\u0010\b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000e¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/TripCollaborationDeepLink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "Ljava/io/Serializable;", "conversationMode", "", "participantId", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "conversationType", "tripId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getConversationMode", "()Ljava/lang/String;", "setConversationMode", "(Ljava/lang/String;)V", "getParticipantId", "setParticipantId", "getConversationId", "setConversationId", "getConversationType", "setConversationType", "getTripId", "setTripId", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripCollaborationDeepLink implements DeepLink, Serializable {
    private String conversationId;

    @NotNull
    private String conversationMode;

    @NotNull
    private String conversationType;
    private String participantId;

    @NotNull
    private String tripId;

    public TripCollaborationDeepLink() {
        this(null, null, null, null, null, 31, null);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    public final String getConversationMode() {
        return this.conversationMode;
    }

    @NotNull
    public final String getConversationType() {
        return this.conversationType;
    }

    public final String getParticipantId() {
        return this.participantId;
    }

    @NotNull
    public final String getTripId() {
        return this.tripId;
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setConversationMode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conversationMode = str;
    }

    public final void setConversationType(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conversationType = str;
    }

    public final void setParticipantId(String str) {
        this.participantId = str;
    }

    public final void setTripId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tripId = str;
    }

    public TripCollaborationDeepLink(@NotNull String conversationMode, String str, String str2, @NotNull String conversationType, @NotNull String tripId) {
        Intrinsics.checkNotNullParameter(conversationMode, "conversationMode");
        Intrinsics.checkNotNullParameter(conversationType, "conversationType");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        this.conversationMode = conversationMode;
        this.participantId = str;
        this.conversationId = str2;
        this.conversationType = conversationType;
        this.tripId = tripId;
    }

    public /* synthetic */ TripCollaborationDeepLink(String str, String str2, String str3, String str4, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? "" : str4, (i14 & 16) != 0 ? "" : str5);
    }
}
