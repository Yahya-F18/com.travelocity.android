package com.expedia.account.data;

import com.expedia.account.data.AccountResponse;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ResendResponse.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/account/data/ResendResponse;", "", "resendCsrfToken", "", "errors", "", "Lcom/expedia/account/data/AccountResponse$AccountError;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getResendCsrfToken", "()Ljava/lang/String;", "getErrors", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ResendResponse {
    public static final int $stable = 8;
    private final List<AccountResponse.AccountError> errors;

    @NotNull
    private final String resendCsrfToken;

    /* JADX WARN: Multi-variable type inference failed */
    public ResendResponse(@NotNull String resendCsrfToken, List<? extends AccountResponse.AccountError> list) {
        Intrinsics.checkNotNullParameter(resendCsrfToken, "resendCsrfToken");
        this.resendCsrfToken = resendCsrfToken;
        this.errors = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ResendResponse copy$default(ResendResponse resendResponse, String str, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = resendResponse.resendCsrfToken;
        }
        if ((i14 & 2) != 0) {
            list = resendResponse.errors;
        }
        return resendResponse.copy(str, list);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getResendCsrfToken() {
        return this.resendCsrfToken;
    }

    public final List<AccountResponse.AccountError> component2() {
        return this.errors;
    }

    @NotNull
    public final ResendResponse copy(@NotNull String resendCsrfToken, List<? extends AccountResponse.AccountError> errors) {
        Intrinsics.checkNotNullParameter(resendCsrfToken, "resendCsrfToken");
        return new ResendResponse(resendCsrfToken, errors);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResendResponse)) {
            return false;
        }
        ResendResponse resendResponse = (ResendResponse) other;
        return Intrinsics.m123810e(this.resendCsrfToken, resendResponse.resendCsrfToken) && Intrinsics.m123810e(this.errors, resendResponse.errors);
    }

    public final List<AccountResponse.AccountError> getErrors() {
        return this.errors;
    }

    @NotNull
    public final String getResendCsrfToken() {
        return this.resendCsrfToken;
    }

    public int hashCode() {
        int iHashCode = this.resendCsrfToken.hashCode() * 31;
        List<AccountResponse.AccountError> list = this.errors;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "ResendResponse(resendCsrfToken=" + this.resendCsrfToken + ", errors=" + this.errors + ")";
    }
}
