package com.expedia.bookings.data.packages;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiItemSessionData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/data/packages/MultiItemSessionInfo;", "Ljava/io/Serializable;", "sessionId", "", "packageType", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getSessionId", "()Ljava/lang/String;", "getPackageType", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MultiItemSessionInfo implements Serializable {

    @NotNull
    private final String packageType;

    @NotNull
    private final String sessionId;

    public MultiItemSessionInfo(@NotNull String sessionId, @NotNull String packageType) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        this.sessionId = sessionId;
        this.packageType = packageType;
    }

    public static /* synthetic */ MultiItemSessionInfo copy$default(MultiItemSessionInfo multiItemSessionInfo, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = multiItemSessionInfo.sessionId;
        }
        if ((i14 & 2) != 0) {
            str2 = multiItemSessionInfo.packageType;
        }
        return multiItemSessionInfo.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPackageType() {
        return this.packageType;
    }

    @NotNull
    public final MultiItemSessionInfo copy(@NotNull String sessionId, @NotNull String packageType) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        return new MultiItemSessionInfo(sessionId, packageType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiItemSessionInfo)) {
            return false;
        }
        MultiItemSessionInfo multiItemSessionInfo = (MultiItemSessionInfo) other;
        return Intrinsics.m123810e(this.sessionId, multiItemSessionInfo.sessionId) && Intrinsics.m123810e(this.packageType, multiItemSessionInfo.packageType);
    }

    @NotNull
    public final String getPackageType() {
        return this.packageType;
    }

    @NotNull
    public final String getSessionId() {
        return this.sessionId;
    }

    public int hashCode() {
        return (this.sessionId.hashCode() * 31) + this.packageType.hashCode();
    }

    @NotNull
    public String toString() {
        return "MultiItemSessionInfo(sessionId=" + this.sessionId + ", packageType=" + this.packageType + ")";
    }
}
