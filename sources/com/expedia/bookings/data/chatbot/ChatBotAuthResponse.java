package com.expedia.bookings.data.chatbot;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChatBotAuthResponse.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/chatbot/ChatBotAuthResponse;", "", "success", "", "authCode", "", GrowthMobileProviderImpl.MESSAGE, "<init>", "(ZLjava/lang/String;Ljava/lang/String;)V", "getSuccess", "()Z", "getAuthCode", "()Ljava/lang/String;", "getMessage", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ChatBotAuthResponse {
    private final String authCode;

    @NotNull
    private final String message;
    private final boolean success;

    public ChatBotAuthResponse(boolean z14, String str, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.success = z14;
        this.authCode = str;
        this.message = message;
    }

    public static /* synthetic */ ChatBotAuthResponse copy$default(ChatBotAuthResponse chatBotAuthResponse, boolean z14, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = chatBotAuthResponse.success;
        }
        if ((i14 & 2) != 0) {
            str = chatBotAuthResponse.authCode;
        }
        if ((i14 & 4) != 0) {
            str2 = chatBotAuthResponse.message;
        }
        return chatBotAuthResponse.copy(z14, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getSuccess() {
        return this.success;
    }

    /* renamed from: component2, reason: from getter */
    public final String getAuthCode() {
        return this.authCode;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final ChatBotAuthResponse copy(boolean success, String authCode, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new ChatBotAuthResponse(success, authCode, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChatBotAuthResponse)) {
            return false;
        }
        ChatBotAuthResponse chatBotAuthResponse = (ChatBotAuthResponse) other;
        return this.success == chatBotAuthResponse.success && Intrinsics.m123810e(this.authCode, chatBotAuthResponse.authCode) && Intrinsics.m123810e(this.message, chatBotAuthResponse.message);
    }

    public final String getAuthCode() {
        return this.authCode;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.success) * 31;
        String str = this.authCode;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.message.hashCode();
    }

    @NotNull
    public String toString() {
        return "ChatBotAuthResponse(success=" + this.success + ", authCode=" + this.authCode + ", message=" + this.message + ")";
    }
}
