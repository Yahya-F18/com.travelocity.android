package com.expedia.bookings.data.usertoken;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MatchUserTokenResponse.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/usertoken/MatchUserTokenResponse;", "", "validToken", "", "error", GrowthMobileProviderImpl.MESSAGE, "", "<init>", "(ZZLjava/lang/String;)V", "getValidToken", "()Z", "getError", "getMessage", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MatchUserTokenResponse {
    private final boolean error;

    @NotNull
    private final String message;
    private final boolean validToken;

    public MatchUserTokenResponse(boolean z14, boolean z15, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.validToken = z14;
        this.error = z15;
        this.message = message;
    }

    public static /* synthetic */ MatchUserTokenResponse copy$default(MatchUserTokenResponse matchUserTokenResponse, boolean z14, boolean z15, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = matchUserTokenResponse.validToken;
        }
        if ((i14 & 2) != 0) {
            z15 = matchUserTokenResponse.error;
        }
        if ((i14 & 4) != 0) {
            str = matchUserTokenResponse.message;
        }
        return matchUserTokenResponse.copy(z14, z15, str);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getValidToken() {
        return this.validToken;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getError() {
        return this.error;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final MatchUserTokenResponse copy(boolean validToken, boolean error, @NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new MatchUserTokenResponse(validToken, error, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MatchUserTokenResponse)) {
            return false;
        }
        MatchUserTokenResponse matchUserTokenResponse = (MatchUserTokenResponse) other;
        return this.validToken == matchUserTokenResponse.validToken && this.error == matchUserTokenResponse.error && Intrinsics.m123810e(this.message, matchUserTokenResponse.message);
    }

    public final boolean getError() {
        return this.error;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final boolean getValidToken() {
        return this.validToken;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.validToken) * 31) + Boolean.hashCode(this.error)) * 31) + this.message.hashCode();
    }

    @NotNull
    public String toString() {
        return "MatchUserTokenResponse(validToken=" + this.validToken + ", error=" + this.error + ", message=" + this.message + ")";
    }
}
