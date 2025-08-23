package vx2;

import com.expedia.bookings.utils.Constants;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacChatModels.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lvx2/e;", "", "", "channelOriginId", "authToken", Constants.INITIAL_PROMPT_FOR_CHAT, "tripId", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getChannelOriginId", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "getTripId", "e", "getConversationId", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.e, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class ChatConfigs {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String channelOriginId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String authToken;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String initialPrompt;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String conversationId;

    public ChatConfigs(@NotNull String channelOriginId, @NotNull String authToken, @NotNull String initialPrompt, @NotNull String tripId, @NotNull String conversationId) {
        Intrinsics.checkNotNullParameter(channelOriginId, "channelOriginId");
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        Intrinsics.checkNotNullParameter(initialPrompt, "initialPrompt");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.channelOriginId = channelOriginId;
        this.authToken = authToken;
        this.initialPrompt = initialPrompt;
        this.tripId = tripId;
        this.conversationId = conversationId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAuthToken() {
        return this.authToken;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getInitialPrompt() {
        return this.initialPrompt;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatConfigs)) {
            return false;
        }
        ChatConfigs chatConfigs = (ChatConfigs) other;
        return Intrinsics.m123810e(this.channelOriginId, chatConfigs.channelOriginId) && Intrinsics.m123810e(this.authToken, chatConfigs.authToken) && Intrinsics.m123810e(this.initialPrompt, chatConfigs.initialPrompt) && Intrinsics.m123810e(this.tripId, chatConfigs.tripId) && Intrinsics.m123810e(this.conversationId, chatConfigs.conversationId);
    }

    public int hashCode() {
        return (((((((this.channelOriginId.hashCode() * 31) + this.authToken.hashCode()) * 31) + this.initialPrompt.hashCode()) * 31) + this.tripId.hashCode()) * 31) + this.conversationId.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChatConfigs(channelOriginId=" + this.channelOriginId + ", authToken=" + this.authToken + ", initialPrompt=" + this.initialPrompt + ", tripId=" + this.tripId + ", conversationId=" + this.conversationId + ")";
    }
}
