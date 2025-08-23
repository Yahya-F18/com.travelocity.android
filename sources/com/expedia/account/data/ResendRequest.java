package com.expedia.account.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ResendRequest.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/account/data/ResendRequest;", "", "csrfToken", "", "email", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCsrfToken", "()Ljava/lang/String;", "getEmail", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ResendRequest {
    public static final int $stable = 0;

    @NotNull
    private final String csrfToken;

    @NotNull
    private final String email;

    public ResendRequest(@NotNull String csrfToken, @NotNull String email) {
        Intrinsics.checkNotNullParameter(csrfToken, "csrfToken");
        Intrinsics.checkNotNullParameter(email, "email");
        this.csrfToken = csrfToken;
        this.email = email;
    }

    public static /* synthetic */ ResendRequest copy$default(ResendRequest resendRequest, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = resendRequest.csrfToken;
        }
        if ((i14 & 2) != 0) {
            str2 = resendRequest.email;
        }
        return resendRequest.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getCsrfToken() {
        return this.csrfToken;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final ResendRequest copy(@NotNull String csrfToken, @NotNull String email) {
        Intrinsics.checkNotNullParameter(csrfToken, "csrfToken");
        Intrinsics.checkNotNullParameter(email, "email");
        return new ResendRequest(csrfToken, email);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResendRequest)) {
            return false;
        }
        ResendRequest resendRequest = (ResendRequest) other;
        return Intrinsics.m123810e(this.csrfToken, resendRequest.csrfToken) && Intrinsics.m123810e(this.email, resendRequest.email);
    }

    @NotNull
    public final String getCsrfToken() {
        return this.csrfToken;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    public int hashCode() {
        return (this.csrfToken.hashCode() * 31) + this.email.hashCode();
    }

    @NotNull
    public String toString() {
        return "ResendRequest(csrfToken=" + this.csrfToken + ", email=" + this.email + ")";
    }
}
