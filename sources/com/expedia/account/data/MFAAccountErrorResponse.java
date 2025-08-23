package com.expedia.account.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MFAAccountErrorResponse.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0006HÆ\u0003JA\u0010\u0018\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0006HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/account/data/MFAAccountErrorResponse;", "", "errors", "", "Lcom/expedia/account/data/Error;", "resendCsrfToken", "", "verifyCsrfToken", "escalateCsrfToken", "rToken", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getErrors", "()Ljava/util/List;", "getResendCsrfToken", "()Ljava/lang/String;", "getVerifyCsrfToken", "getEscalateCsrfToken", "getRToken", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MFAAccountErrorResponse {
    public static final int $stable = 8;

    @NotNull
    private final List<Error> errors;

    @NotNull
    private final String escalateCsrfToken;

    @NotNull
    private final String rToken;

    @NotNull
    private final String resendCsrfToken;

    @NotNull
    private final String verifyCsrfToken;

    public MFAAccountErrorResponse(@NotNull List<Error> errors, @NotNull String resendCsrfToken, @NotNull String verifyCsrfToken, @NotNull String escalateCsrfToken, @NotNull String rToken) {
        Intrinsics.checkNotNullParameter(errors, "errors");
        Intrinsics.checkNotNullParameter(resendCsrfToken, "resendCsrfToken");
        Intrinsics.checkNotNullParameter(verifyCsrfToken, "verifyCsrfToken");
        Intrinsics.checkNotNullParameter(escalateCsrfToken, "escalateCsrfToken");
        Intrinsics.checkNotNullParameter(rToken, "rToken");
        this.errors = errors;
        this.resendCsrfToken = resendCsrfToken;
        this.verifyCsrfToken = verifyCsrfToken;
        this.escalateCsrfToken = escalateCsrfToken;
        this.rToken = rToken;
    }

    public static /* synthetic */ MFAAccountErrorResponse copy$default(MFAAccountErrorResponse mFAAccountErrorResponse, List list, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = mFAAccountErrorResponse.errors;
        }
        if ((i14 & 2) != 0) {
            str = mFAAccountErrorResponse.resendCsrfToken;
        }
        if ((i14 & 4) != 0) {
            str2 = mFAAccountErrorResponse.verifyCsrfToken;
        }
        if ((i14 & 8) != 0) {
            str3 = mFAAccountErrorResponse.escalateCsrfToken;
        }
        if ((i14 & 16) != 0) {
            str4 = mFAAccountErrorResponse.rToken;
        }
        String str5 = str4;
        String str6 = str2;
        return mFAAccountErrorResponse.copy(list, str, str6, str3, str5);
    }

    @NotNull
    public final List<Error> component1() {
        return this.errors;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getResendCsrfToken() {
        return this.resendCsrfToken;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getVerifyCsrfToken() {
        return this.verifyCsrfToken;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getEscalateCsrfToken() {
        return this.escalateCsrfToken;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getRToken() {
        return this.rToken;
    }

    @NotNull
    public final MFAAccountErrorResponse copy(@NotNull List<Error> errors, @NotNull String resendCsrfToken, @NotNull String verifyCsrfToken, @NotNull String escalateCsrfToken, @NotNull String rToken) {
        Intrinsics.checkNotNullParameter(errors, "errors");
        Intrinsics.checkNotNullParameter(resendCsrfToken, "resendCsrfToken");
        Intrinsics.checkNotNullParameter(verifyCsrfToken, "verifyCsrfToken");
        Intrinsics.checkNotNullParameter(escalateCsrfToken, "escalateCsrfToken");
        Intrinsics.checkNotNullParameter(rToken, "rToken");
        return new MFAAccountErrorResponse(errors, resendCsrfToken, verifyCsrfToken, escalateCsrfToken, rToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MFAAccountErrorResponse)) {
            return false;
        }
        MFAAccountErrorResponse mFAAccountErrorResponse = (MFAAccountErrorResponse) other;
        return Intrinsics.m123810e(this.errors, mFAAccountErrorResponse.errors) && Intrinsics.m123810e(this.resendCsrfToken, mFAAccountErrorResponse.resendCsrfToken) && Intrinsics.m123810e(this.verifyCsrfToken, mFAAccountErrorResponse.verifyCsrfToken) && Intrinsics.m123810e(this.escalateCsrfToken, mFAAccountErrorResponse.escalateCsrfToken) && Intrinsics.m123810e(this.rToken, mFAAccountErrorResponse.rToken);
    }

    @NotNull
    public final List<Error> getErrors() {
        return this.errors;
    }

    @NotNull
    public final String getEscalateCsrfToken() {
        return this.escalateCsrfToken;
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
        return (((((((this.errors.hashCode() * 31) + this.resendCsrfToken.hashCode()) * 31) + this.verifyCsrfToken.hashCode()) * 31) + this.escalateCsrfToken.hashCode()) * 31) + this.rToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "MFAAccountErrorResponse(errors=" + this.errors + ", resendCsrfToken=" + this.resendCsrfToken + ", verifyCsrfToken=" + this.verifyCsrfToken + ", escalateCsrfToken=" + this.escalateCsrfToken + ", rToken=" + this.rToken + ")";
    }
}
