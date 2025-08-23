package com.expedia.bookings.apollographql.type;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutSessionInfoInput.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/CheckoutSessionInfoInput;", "", "sessionId", "", "sessionToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getSessionToken", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CheckoutSessionInfoInput {

    @NotNull
    private final String sessionId;

    @NotNull
    private final String sessionToken;

    public CheckoutSessionInfoInput(@NotNull String sessionId, @NotNull String sessionToken) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        this.sessionId = sessionId;
        this.sessionToken = sessionToken;
    }

    public static /* synthetic */ CheckoutSessionInfoInput copy$default(CheckoutSessionInfoInput checkoutSessionInfoInput, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = checkoutSessionInfoInput.sessionId;
        }
        if ((i14 & 2) != 0) {
            str2 = checkoutSessionInfoInput.sessionToken;
        }
        return checkoutSessionInfoInput.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getSessionToken() {
        return this.sessionToken;
    }

    @NotNull
    public final CheckoutSessionInfoInput copy(@NotNull String sessionId, @NotNull String sessionToken) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        return new CheckoutSessionInfoInput(sessionId, sessionToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutSessionInfoInput)) {
            return false;
        }
        CheckoutSessionInfoInput checkoutSessionInfoInput = (CheckoutSessionInfoInput) other;
        return Intrinsics.m123810e(this.sessionId, checkoutSessionInfoInput.sessionId) && Intrinsics.m123810e(this.sessionToken, checkoutSessionInfoInput.sessionToken);
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    public final String getSessionToken() {
        return this.sessionToken;
    }

    public int hashCode() {
        return (this.sessionId.hashCode() * 31) + this.sessionToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckoutSessionInfoInput(sessionId=" + this.sessionId + ", sessionToken=" + this.sessionToken + ")";
    }
}
