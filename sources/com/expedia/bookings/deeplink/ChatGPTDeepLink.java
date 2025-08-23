package com.expedia.bookings.deeplink;

import com.expedia.bookings.androidcommon.navigation.DeepLinkParserConstants;
import com.expedia.bookings.utils.Constants;
import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChatGPTDeepLink.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0014\u0018\u00002\u00020\u00012\u00020\u0002BG\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000e\"\u0004\b\u0016\u0010\u0010R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/ChatGPTDeepLink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "Ljava/io/Serializable;", Constants.INITIAL_PROMPT_FOR_CHAT, "", "tripId", CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "pageName", DeepLinkParserConstants.LAUNCH_VIA_VAC_ACTIVITY, "", "aiAgentType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getInitialPrompt", "()Ljava/lang/String;", "setInitialPrompt", "(Ljava/lang/String;)V", "getTripId", "setTripId", "getConversationId", "setConversationId", "getPageName", "setPageName", "getLaunchViaVacActivity", "()Z", "setLaunchViaVacActivity", "(Z)V", "getAiAgentType", "setAiAgentType", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ChatGPTDeepLink implements DeepLink, Serializable {
    private String aiAgentType;

    @NotNull
    private String conversationId;

    @NotNull
    private String initialPrompt;
    private boolean launchViaVacActivity;
    private String pageName;

    @NotNull
    private String tripId;

    public ChatGPTDeepLink() {
        this(null, null, null, null, false, null, 63, null);
    }

    public final String getAiAgentType() {
        return this.aiAgentType;
    }

    @NotNull
    public final String getConversationId() {
        return this.conversationId;
    }

    @NotNull
    public final String getInitialPrompt() {
        return this.initialPrompt;
    }

    public final boolean getLaunchViaVacActivity() {
        return this.launchViaVacActivity;
    }

    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    public final String getTripId() {
        return this.tripId;
    }

    public final void setAiAgentType(String str) {
        this.aiAgentType = str;
    }

    public final void setConversationId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.conversationId = str;
    }

    public final void setInitialPrompt(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.initialPrompt = str;
    }

    public final void setLaunchViaVacActivity(boolean z14) {
        this.launchViaVacActivity = z14;
    }

    public final void setPageName(String str) {
        this.pageName = str;
    }

    public final void setTripId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tripId = str;
    }

    public ChatGPTDeepLink(@NotNull String initialPrompt, @NotNull String tripId, @NotNull String conversationId, String str, boolean z14, String str2) {
        Intrinsics.checkNotNullParameter(initialPrompt, "initialPrompt");
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.initialPrompt = initialPrompt;
        this.tripId = tripId;
        this.conversationId = conversationId;
        this.pageName = str;
        this.launchViaVacActivity = z14;
        this.aiAgentType = str2;
    }

    public /* synthetic */ ChatGPTDeepLink(String str, String str2, String str3, String str4, boolean z14, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? "" : str2, (i14 & 4) != 0 ? "" : str3, (i14 & 8) != 0 ? "" : str4, (i14 & 16) != 0 ? false : z14, (i14 & 32) != 0 ? "" : str5);
    }
}
