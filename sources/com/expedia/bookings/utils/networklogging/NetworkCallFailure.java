package com.expedia.bookings.utils.networklogging;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkCallFailure.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/utils/networklogging/NetworkCallFailure;", "", GrowthMobileProviderImpl.MESSAGE, "", "exceptionClassName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "getExceptionClassName", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class NetworkCallFailure {
    public static final int $stable = 0;
    private final String exceptionClassName;
    private final String message;

    public NetworkCallFailure(String str, String str2) {
        this.message = str;
        this.exceptionClassName = str2;
    }

    public static /* synthetic */ NetworkCallFailure copy$default(NetworkCallFailure networkCallFailure, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = networkCallFailure.message;
        }
        if ((i14 & 2) != 0) {
            str2 = networkCallFailure.exceptionClassName;
        }
        return networkCallFailure.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component2, reason: from getter */
    public final String getExceptionClassName() {
        return this.exceptionClassName;
    }

    @NotNull
    public final NetworkCallFailure copy(String message, String exceptionClassName) {
        return new NetworkCallFailure(message, exceptionClassName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NetworkCallFailure)) {
            return false;
        }
        NetworkCallFailure networkCallFailure = (NetworkCallFailure) other;
        return Intrinsics.m123810e(this.message, networkCallFailure.message) && Intrinsics.m123810e(this.exceptionClassName, networkCallFailure.exceptionClassName);
    }

    public final String getExceptionClassName() {
        return this.exceptionClassName;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        String str = this.message;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.exceptionClassName;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NetworkCallFailure(message=" + this.message + ", exceptionClassName=" + this.exceptionClassName + ")";
    }
}
