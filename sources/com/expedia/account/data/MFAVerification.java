package com.expedia.account.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MFAVerification.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/account/data/MFAVerification;", "", "email", "", "password", "resendCsrfToken", "verifyCsrfToken", "rToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPassword", "getResendCsrfToken", "getVerifyCsrfToken", "getRToken", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MFAVerification {
    public static final int $stable = 0;

    @NotNull
    private final String email;

    @NotNull
    private final String password;

    @NotNull
    private final String rToken;

    @NotNull
    private final String resendCsrfToken;

    @NotNull
    private final String verifyCsrfToken;

    public MFAVerification(@NotNull String email, @NotNull String password, @NotNull String resendCsrfToken, @NotNull String verifyCsrfToken, @NotNull String rToken) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(resendCsrfToken, "resendCsrfToken");
        Intrinsics.checkNotNullParameter(verifyCsrfToken, "verifyCsrfToken");
        Intrinsics.checkNotNullParameter(rToken, "rToken");
        this.email = email;
        this.password = password;
        this.resendCsrfToken = resendCsrfToken;
        this.verifyCsrfToken = verifyCsrfToken;
        this.rToken = rToken;
    }

    public static /* synthetic */ MFAVerification copy$default(MFAVerification mFAVerification, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = mFAVerification.email;
        }
        if ((i14 & 2) != 0) {
            str2 = mFAVerification.password;
        }
        if ((i14 & 4) != 0) {
            str3 = mFAVerification.resendCsrfToken;
        }
        if ((i14 & 8) != 0) {
            str4 = mFAVerification.verifyCsrfToken;
        }
        if ((i14 & 16) != 0) {
            str5 = mFAVerification.rToken;
        }
        String str6 = str5;
        String str7 = str3;
        return mFAVerification.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPassword() {
        return this.password;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getResendCsrfToken() {
        return this.resendCsrfToken;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getVerifyCsrfToken() {
        return this.verifyCsrfToken;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getRToken() {
        return this.rToken;
    }

    @NotNull
    public final MFAVerification copy(@NotNull String email, @NotNull String password, @NotNull String resendCsrfToken, @NotNull String verifyCsrfToken, @NotNull String rToken) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(resendCsrfToken, "resendCsrfToken");
        Intrinsics.checkNotNullParameter(verifyCsrfToken, "verifyCsrfToken");
        Intrinsics.checkNotNullParameter(rToken, "rToken");
        return new MFAVerification(email, password, resendCsrfToken, verifyCsrfToken, rToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MFAVerification)) {
            return false;
        }
        MFAVerification mFAVerification = (MFAVerification) other;
        return Intrinsics.m123810e(this.email, mFAVerification.email) && Intrinsics.m123810e(this.password, mFAVerification.password) && Intrinsics.m123810e(this.resendCsrfToken, mFAVerification.resendCsrfToken) && Intrinsics.m123810e(this.verifyCsrfToken, mFAVerification.verifyCsrfToken) && Intrinsics.m123810e(this.rToken, mFAVerification.rToken);
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final String getPassword() {
        return this.password;
    }

    @NotNull
    public final String getRToken() {
        return this.rToken;
    }

    @NotNull
    public final String getResendCsrfToken() {
        return this.resendCsrfToken;
    }

    @NotNull
    public final String getVerifyCsrfToken() {
        return this.verifyCsrfToken;
    }

    public int hashCode() {
        return (((((((this.email.hashCode() * 31) + this.password.hashCode()) * 31) + this.resendCsrfToken.hashCode()) * 31) + this.verifyCsrfToken.hashCode()) * 31) + this.rToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "MFAVerification(email=" + this.email + ", password=" + this.password + ", resendCsrfToken=" + this.resendCsrfToken + ", verifyCsrfToken=" + this.verifyCsrfToken + ", rToken=" + this.rToken + ")";
    }
}
