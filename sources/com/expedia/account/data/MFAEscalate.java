package com.expedia.account.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MFAEscalate.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/account/data/MFAEscalate;", "", "email", "", "csrfToken", "rToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getCsrfToken", "getRToken", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class MFAEscalate {
    public static final int $stable = 0;

    @NotNull
    private final String csrfToken;

    @NotNull
    private final String email;

    @NotNull
    private final String rToken;

    public MFAEscalate(@NotNull String email, @NotNull String csrfToken, @NotNull String rToken) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(csrfToken, "csrfToken");
        Intrinsics.checkNotNullParameter(rToken, "rToken");
        this.email = email;
        this.csrfToken = csrfToken;
        this.rToken = rToken;
    }

    public static /* synthetic */ MFAEscalate copy$default(MFAEscalate mFAEscalate, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = mFAEscalate.email;
        }
        if ((i14 & 2) != 0) {
            str2 = mFAEscalate.csrfToken;
        }
        if ((i14 & 4) != 0) {
            str3 = mFAEscalate.rToken;
        }
        return mFAEscalate.copy(str, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getCsrfToken() {
        return this.csrfToken;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getRToken() {
        return this.rToken;
    }

    @NotNull
    public final MFAEscalate copy(@NotNull String email, @NotNull String csrfToken, @NotNull String rToken) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(csrfToken, "csrfToken");
        Intrinsics.checkNotNullParameter(rToken, "rToken");
        return new MFAEscalate(email, csrfToken, rToken);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MFAEscalate)) {
            return false;
        }
        MFAEscalate mFAEscalate = (MFAEscalate) other;
        return Intrinsics.m123810e(this.email, mFAEscalate.email) && Intrinsics.m123810e(this.csrfToken, mFAEscalate.csrfToken) && Intrinsics.m123810e(this.rToken, mFAEscalate.rToken);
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
    public final String getRToken() {
        return this.rToken;
    }

    public int hashCode() {
        return (((this.email.hashCode() * 31) + this.csrfToken.hashCode()) * 31) + this.rToken.hashCode();
    }

    @NotNull
    public String toString() {
        return "MFAEscalate(email=" + this.email + ", csrfToken=" + this.csrfToken + ", rToken=" + this.rToken + ")";
    }
}
