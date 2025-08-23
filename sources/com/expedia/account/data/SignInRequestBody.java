package com.expedia.account.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SignInRequestBody.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/account/data/SignInRequestBody;", "", "email", "", "password", "staySignedIn", "", "recaptchaResponseToken", "langId", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPassword", "getStaySignedIn", "()Z", "getRecaptchaResponseToken", "getLangId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SignInRequestBody {
    public static final int $stable = 0;

    @NotNull
    private final String email;

    @NotNull
    private final String langId;

    @NotNull
    private final String password;

    @NotNull
    private final String recaptchaResponseToken;
    private final boolean staySignedIn;

    public SignInRequestBody(@NotNull String email, @NotNull String password, boolean z14, @NotNull String recaptchaResponseToken, @NotNull String langId) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(recaptchaResponseToken, "recaptchaResponseToken");
        Intrinsics.checkNotNullParameter(langId, "langId");
        this.email = email;
        this.password = password;
        this.staySignedIn = z14;
        this.recaptchaResponseToken = recaptchaResponseToken;
        this.langId = langId;
    }

    public static /* synthetic */ SignInRequestBody copy$default(SignInRequestBody signInRequestBody, String str, String str2, boolean z14, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = signInRequestBody.email;
        }
        if ((i14 & 2) != 0) {
            str2 = signInRequestBody.password;
        }
        if ((i14 & 4) != 0) {
            z14 = signInRequestBody.staySignedIn;
        }
        if ((i14 & 8) != 0) {
            str3 = signInRequestBody.recaptchaResponseToken;
        }
        if ((i14 & 16) != 0) {
            str4 = signInRequestBody.langId;
        }
        String str5 = str4;
        boolean z15 = z14;
        return signInRequestBody.copy(str, str2, z15, str3, str5);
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
    public final String getRecaptchaResponseToken() {
        return this.recaptchaResponseToken;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getLangId() {
        return this.langId;
    }

    @NotNull
    public final SignInRequestBody copy(@NotNull String email, @NotNull String password, boolean staySignedIn, @NotNull String recaptchaResponseToken, @NotNull String langId) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(recaptchaResponseToken, "recaptchaResponseToken");
        Intrinsics.checkNotNullParameter(langId, "langId");
        return new SignInRequestBody(email, password, staySignedIn, recaptchaResponseToken, langId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SignInRequestBody)) {
            return false;
        }
        SignInRequestBody signInRequestBody = (SignInRequestBody) other;
        return Intrinsics.m123810e(this.email, signInRequestBody.email) && Intrinsics.m123810e(this.password, signInRequestBody.password) && this.staySignedIn == signInRequestBody.staySignedIn && Intrinsics.m123810e(this.recaptchaResponseToken, signInRequestBody.recaptchaResponseToken) && Intrinsics.m123810e(this.langId, signInRequestBody.langId);
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final String getLangId() {
        return this.langId;
    }

    @NotNull
    public final String getPassword() {
        return this.password;
    }

    @NotNull
    public final String getRecaptchaResponseToken() {
        return this.recaptchaResponseToken;
    }

    public final boolean getStaySignedIn() {
        return this.staySignedIn;
    }

    public int hashCode() {
        return (((((((this.email.hashCode() * 31) + this.password.hashCode()) * 31) + Boolean.hashCode(this.staySignedIn)) * 31) + this.recaptchaResponseToken.hashCode()) * 31) + this.langId.hashCode();
    }

    @NotNull
    public String toString() {
        return "SignInRequestBody(email=" + this.email + ", password=" + this.password + ", staySignedIn=" + this.staySignedIn + ", recaptchaResponseToken=" + this.recaptchaResponseToken + ", langId=" + this.langId + ")";
    }
}
