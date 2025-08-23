package com.expedia.bookings.data.usertoken;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MatchUserTokenRequestParams.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/usertoken/MatchUserTokenRequestParams;", "", "userEmail", "", "userExpUserID", "userToken", "userTuid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUserEmail", "()Ljava/lang/String;", "getUserExpUserID", "getUserToken", "getUserTuid", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MatchUserTokenRequestParams {

    @NotNull
    private final String userEmail;

    @NotNull
    private final String userExpUserID;

    @NotNull
    private final String userToken;

    @NotNull
    private final String userTuid;

    public MatchUserTokenRequestParams(@NotNull String userEmail, @NotNull String userExpUserID, @NotNull String userToken, @NotNull String userTuid) {
        Intrinsics.checkNotNullParameter(userEmail, "userEmail");
        Intrinsics.checkNotNullParameter(userExpUserID, "userExpUserID");
        Intrinsics.checkNotNullParameter(userToken, "userToken");
        Intrinsics.checkNotNullParameter(userTuid, "userTuid");
        this.userEmail = userEmail;
        this.userExpUserID = userExpUserID;
        this.userToken = userToken;
        this.userTuid = userTuid;
    }

    public static /* synthetic */ MatchUserTokenRequestParams copy$default(MatchUserTokenRequestParams matchUserTokenRequestParams, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = matchUserTokenRequestParams.userEmail;
        }
        if ((i14 & 2) != 0) {
            str2 = matchUserTokenRequestParams.userExpUserID;
        }
        if ((i14 & 4) != 0) {
            str3 = matchUserTokenRequestParams.userToken;
        }
        if ((i14 & 8) != 0) {
            str4 = matchUserTokenRequestParams.userTuid;
        }
        return matchUserTokenRequestParams.copy(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUserEmail() {
        return this.userEmail;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getUserExpUserID() {
        return this.userExpUserID;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getUserToken() {
        return this.userToken;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getUserTuid() {
        return this.userTuid;
    }

    @NotNull
    public final MatchUserTokenRequestParams copy(@NotNull String userEmail, @NotNull String userExpUserID, @NotNull String userToken, @NotNull String userTuid) {
        Intrinsics.checkNotNullParameter(userEmail, "userEmail");
        Intrinsics.checkNotNullParameter(userExpUserID, "userExpUserID");
        Intrinsics.checkNotNullParameter(userToken, "userToken");
        Intrinsics.checkNotNullParameter(userTuid, "userTuid");
        return new MatchUserTokenRequestParams(userEmail, userExpUserID, userToken, userTuid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MatchUserTokenRequestParams)) {
            return false;
        }
        MatchUserTokenRequestParams matchUserTokenRequestParams = (MatchUserTokenRequestParams) other;
        return Intrinsics.m123810e(this.userEmail, matchUserTokenRequestParams.userEmail) && Intrinsics.m123810e(this.userExpUserID, matchUserTokenRequestParams.userExpUserID) && Intrinsics.m123810e(this.userToken, matchUserTokenRequestParams.userToken) && Intrinsics.m123810e(this.userTuid, matchUserTokenRequestParams.userTuid);
    }

    @NotNull
    public final String getUserEmail() {
        return this.userEmail;
    }

    @NotNull
    public final String getUserExpUserID() {
        return this.userExpUserID;
    }

    @NotNull
    public final String getUserToken() {
        return this.userToken;
    }

    @NotNull
    public final String getUserTuid() {
        return this.userTuid;
    }

    public int hashCode() {
        return (((((this.userEmail.hashCode() * 31) + this.userExpUserID.hashCode()) * 31) + this.userToken.hashCode()) * 31) + this.userTuid.hashCode();
    }

    @NotNull
    public String toString() {
        return "MatchUserTokenRequestParams(userEmail=" + this.userEmail + ", userExpUserID=" + this.userExpUserID + ", userToken=" + this.userToken + ", userTuid=" + this.userTuid + ")";
    }
}
