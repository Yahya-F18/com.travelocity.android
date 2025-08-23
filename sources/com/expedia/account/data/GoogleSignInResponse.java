package com.expedia.account.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GoogleSignInResponse.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001cB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\tHÆ\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/account/data/GoogleSignInResponse;", "", "isSuccess", "", "isNewUser", "", "isAccountLinkedWithExisting", "errorCode", "userInfo", "Lcom/expedia/account/data/GoogleSignInResponse$UserInfo;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/account/data/GoogleSignInResponse$UserInfo;)V", "()Z", "()Ljava/lang/String;", "getErrorCode", "getUserInfo", "()Lcom/expedia/account/data/GoogleSignInResponse$UserInfo;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "UserInfo", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class GoogleSignInResponse {
    public static final int $stable = 0;

    @NotNull
    private final String errorCode;

    @NotNull
    private final String isAccountLinkedWithExisting;

    @NotNull
    private final String isNewUser;
    private final boolean isSuccess;

    @NotNull
    private final UserInfo userInfo;

    /* compiled from: GoogleSignInResponse.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/account/data/GoogleSignInResponse$UserInfo;", "", "email", "", "tuid", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getTuid", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class UserInfo {
        public static final int $stable = 0;

        @NotNull
        private final String email;

        @NotNull
        private final String tuid;

        public UserInfo(@NotNull String email, @NotNull String tuid) {
            Intrinsics.checkNotNullParameter(email, "email");
            Intrinsics.checkNotNullParameter(tuid, "tuid");
            this.email = email;
            this.tuid = tuid;
        }

        public static /* synthetic */ UserInfo copy$default(UserInfo userInfo, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = userInfo.email;
            }
            if ((i14 & 2) != 0) {
                str2 = userInfo.tuid;
            }
            return userInfo.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getTuid() {
            return this.tuid;
        }

        @NotNull
        public final UserInfo copy(@NotNull String email, @NotNull String tuid) {
            Intrinsics.checkNotNullParameter(email, "email");
            Intrinsics.checkNotNullParameter(tuid, "tuid");
            return new UserInfo(email, tuid);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserInfo)) {
                return false;
            }
            UserInfo userInfo = (UserInfo) other;
            return Intrinsics.m123810e(this.email, userInfo.email) && Intrinsics.m123810e(this.tuid, userInfo.tuid);
        }

        @NotNull
        public final String getEmail() {
            return this.email;
        }

        @NotNull
        public final String getTuid() {
            return this.tuid;
        }

        public int hashCode() {
            return (this.email.hashCode() * 31) + this.tuid.hashCode();
        }

        @NotNull
        public String toString() {
            return "UserInfo(email=" + this.email + ", tuid=" + this.tuid + ")";
        }
    }

    public GoogleSignInResponse(boolean z14, @NotNull String isNewUser, @NotNull String isAccountLinkedWithExisting, @NotNull String errorCode, @NotNull UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(isNewUser, "isNewUser");
        Intrinsics.checkNotNullParameter(isAccountLinkedWithExisting, "isAccountLinkedWithExisting");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.isSuccess = z14;
        this.isNewUser = isNewUser;
        this.isAccountLinkedWithExisting = isAccountLinkedWithExisting;
        this.errorCode = errorCode;
        this.userInfo = userInfo;
    }

    public static /* synthetic */ GoogleSignInResponse copy$default(GoogleSignInResponse googleSignInResponse, boolean z14, String str, String str2, String str3, UserInfo userInfo, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = googleSignInResponse.isSuccess;
        }
        if ((i14 & 2) != 0) {
            str = googleSignInResponse.isNewUser;
        }
        if ((i14 & 4) != 0) {
            str2 = googleSignInResponse.isAccountLinkedWithExisting;
        }
        if ((i14 & 8) != 0) {
            str3 = googleSignInResponse.errorCode;
        }
        if ((i14 & 16) != 0) {
            userInfo = googleSignInResponse.userInfo;
        }
        UserInfo userInfo2 = userInfo;
        String str4 = str2;
        return googleSignInResponse.copy(z14, str, str4, str3, userInfo2);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getIsSuccess() {
        return this.isSuccess;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getIsNewUser() {
        return this.isNewUser;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getIsAccountLinkedWithExisting() {
        return this.isAccountLinkedWithExisting;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    @NotNull
    public final GoogleSignInResponse copy(boolean isSuccess, @NotNull String isNewUser, @NotNull String isAccountLinkedWithExisting, @NotNull String errorCode, @NotNull UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(isNewUser, "isNewUser");
        Intrinsics.checkNotNullParameter(isAccountLinkedWithExisting, "isAccountLinkedWithExisting");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        return new GoogleSignInResponse(isSuccess, isNewUser, isAccountLinkedWithExisting, errorCode, userInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GoogleSignInResponse)) {
            return false;
        }
        GoogleSignInResponse googleSignInResponse = (GoogleSignInResponse) other;
        return this.isSuccess == googleSignInResponse.isSuccess && Intrinsics.m123810e(this.isNewUser, googleSignInResponse.isNewUser) && Intrinsics.m123810e(this.isAccountLinkedWithExisting, googleSignInResponse.isAccountLinkedWithExisting) && Intrinsics.m123810e(this.errorCode, googleSignInResponse.errorCode) && Intrinsics.m123810e(this.userInfo, googleSignInResponse.userInfo);
    }

    @NotNull
    public final String getErrorCode() {
        return this.errorCode;
    }

    @NotNull
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.isSuccess) * 31) + this.isNewUser.hashCode()) * 31) + this.isAccountLinkedWithExisting.hashCode()) * 31) + this.errorCode.hashCode()) * 31) + this.userInfo.hashCode();
    }

    @NotNull
    public final String isAccountLinkedWithExisting() {
        return this.isAccountLinkedWithExisting;
    }

    @NotNull
    public final String isNewUser() {
        return this.isNewUser;
    }

    public final boolean isSuccess() {
        return this.isSuccess;
    }

    @NotNull
    public String toString() {
        return "GoogleSignInResponse(isSuccess=" + this.isSuccess + ", isNewUser=" + this.isNewUser + ", isAccountLinkedWithExisting=" + this.isAccountLinkedWithExisting + ", errorCode=" + this.errorCode + ", userInfo=" + this.userInfo + ")";
    }
}
