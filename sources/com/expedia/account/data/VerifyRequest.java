package com.expedia.account.data;

import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VerifyRequest.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, m122960d2 = {"Lcom/expedia/account/data/VerifyRequest;", "", "email", "", "password", "staySignedIn", "", "csrfToken", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "rToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPassword", "getStaySignedIn", "()Z", "getCsrfToken", "getCode", "getRToken", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class VerifyRequest {
    public static final int $stable = 0;

    @NotNull
    private final String code;

    @NotNull
    private final String csrfToken;

    @NotNull
    private final String email;

    @NotNull
    private final String password;

    @NotNull
    private final String rToken;
    private final boolean staySignedIn;

    public VerifyRequest(@NotNull String email, @NotNull String password, boolean z14, @NotNull String csrfToken, @NotNull String code, @NotNull String rToken) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(csrfToken, "csrfToken");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(rToken, "rToken");
        this.email = email;
        this.password = password;
        this.staySignedIn = z14;
        this.csrfToken = csrfToken;
        this.code = code;
        this.rToken = rToken;
    }

    public static /* synthetic */ VerifyRequest copy$default(VerifyRequest verifyRequest, String str, String str2, boolean z14, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = verifyRequest.email;
        }
        if ((i14 & 2) != 0) {
            str2 = verifyRequest.password;
        }
        if ((i14 & 4) != 0) {
            z14 = verifyRequest.staySignedIn;
        }
        if ((i14 & 8) != 0) {
            str3 = verifyRequest.csrfToken;
        }
        if ((i14 & 16) != 0) {
            str4 = verifyRequest.code;
        }
        if ((i14 & 32) != 0) {
            str5 = verifyRequest.rToken;
        }
        String str6 = str4;
        String str7 = str5;
        return verifyRequest.copy(str, str2, z14, str3, str6, str7);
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

    /* renamed from: component3, reason: from getter */
    public final boolean getStaySignedIn() {
        return this.staySignedIn;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getCsrfToken() {
        return this.csrfToken;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getCode() {
        return this.code;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getRToken() {
        return this.rToken;
    }

    @NotNull
    public final VerifyRequest copy(@NotNull String email, @NotNull String password, boolean staySignedIn, @NotNull String csrfToken, @NotNull String code, @NotNull String rToken) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(csrfToken, "csrfToken");
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(rToken, "rToken");
        return new VerifyRequest(email, password, staySignedIn, csrfToken, code, rToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VerifyRequest)) {
            return false;
        }
        VerifyRequest verifyRequest = (VerifyRequest) other;
        return Intrinsics.m123810e(this.email, verifyRequest.email) && Intrinsics.m123810e(this.password, verifyRequest.password) && this.staySignedIn == verifyRequest.staySignedIn && Intrinsics.m123810e(this.csrfToken, verifyRequest.csrfToken) && Intrinsics.m123810e(this.code, verifyRequest.code) && Intrinsics.m123810e(this.rToken, verifyRequest.rToken);
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final String getCsrfToken() {
        return this.csrfToken;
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

    public final boolean getStaySignedIn() {
        return this.staySignedIn;
    }

    public int hashCode() {
        return (((((((((this.email.hashCode() * 31) + this.password.hashCode()) * 31) + Boolean.hashCode(this.staySignedIn)) * 31) + this.csrfToken.hashCode()) * 31) + this.code.hashCode()) * 31) + this.rToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "VerifyRequest(email=" + this.email + ", password=" + this.password + ", staySignedIn=" + this.staySignedIn + ", csrfToken=" + this.csrfToken + ", code=" + this.code + ", rToken=" + this.rToken + ")";
    }
}
