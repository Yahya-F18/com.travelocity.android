package com.expedia.bookings.universallogin;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalLoginSMSOTPRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ2\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/IdentityUserAuthenticatorsListQueryParams;", "", "Lmd0/u40;", "context", "", "email", "phoneNumber", "<init>", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Lmd0/u40;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/universallogin/IdentityUserAuthenticatorsListQueryParams;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/u40;", "getContext", "Ljava/lang/String;", "getEmail", "getPhoneNumber", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class IdentityUserAuthenticatorsListQueryParams {
    public static final int $stable = 8;

    @NotNull
    private final ContextInput context;
    private final String email;
    private final String phoneNumber;

    public IdentityUserAuthenticatorsListQueryParams(@NotNull ContextInput context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.email = str;
        this.phoneNumber = str2;
    }

    public static /* synthetic */ IdentityUserAuthenticatorsListQueryParams copy$default(IdentityUserAuthenticatorsListQueryParams identityUserAuthenticatorsListQueryParams, ContextInput contextInput, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            contextInput = identityUserAuthenticatorsListQueryParams.context;
        }
        if ((i14 & 2) != 0) {
            str = identityUserAuthenticatorsListQueryParams.email;
        }
        if ((i14 & 4) != 0) {
            str2 = identityUserAuthenticatorsListQueryParams.phoneNumber;
        }
        return identityUserAuthenticatorsListQueryParams.copy(contextInput, str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    /* renamed from: component2, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    @NotNull
    public final IdentityUserAuthenticatorsListQueryParams copy(@NotNull ContextInput context, String email, String phoneNumber) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new IdentityUserAuthenticatorsListQueryParams(context, email, phoneNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityUserAuthenticatorsListQueryParams)) {
            return false;
        }
        IdentityUserAuthenticatorsListQueryParams identityUserAuthenticatorsListQueryParams = (IdentityUserAuthenticatorsListQueryParams) other;
        return Intrinsics.m123810e(this.context, identityUserAuthenticatorsListQueryParams.context) && Intrinsics.m123810e(this.email, identityUserAuthenticatorsListQueryParams.email) && Intrinsics.m123810e(this.phoneNumber, identityUserAuthenticatorsListQueryParams.phoneNumber);
    }

    @NotNull
    public final ContextInput getContext() {
        return this.context;
    }

    public final String getEmail() {
        return this.email;
    }

    public final String getPhoneNumber() {
        return this.phoneNumber;
    }

    public int hashCode() {
        int iHashCode = this.context.hashCode() * 31;
        String str = this.email;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.phoneNumber;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "IdentityUserAuthenticatorsListQueryParams(context=" + this.context + ", email=" + this.email + ", phoneNumber=" + this.phoneNumber + ")";
    }
}
