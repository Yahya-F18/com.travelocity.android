package com.expedia.analytics.tracking.uisPrime.trace;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeUserTraceIdContent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/analytics/tracking/uisPrime/trace/UISPrimeUserTraceIdContent;", "", "registered", "", "tuid", "", "userType", "", "expUserId", "softAccount", "<init>", "(ZJLjava/lang/String;JZ)V", "getRegistered", "()Z", "getTuid", "()J", "getUserType", "()Ljava/lang/String;", "getExpUserId", "getSoftAccount", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class UISPrimeUserTraceIdContent {
    private final long expUserId;
    private final boolean registered;
    private final boolean softAccount;
    private final long tuid;

    @NotNull
    private final String userType;

    public UISPrimeUserTraceIdContent(boolean z14, long j14, @NotNull String userType, long j15, boolean z15) {
        Intrinsics.checkNotNullParameter(userType, "userType");
        this.registered = z14;
        this.tuid = j14;
        this.userType = userType;
        this.expUserId = j15;
        this.softAccount = z15;
    }

    public static /* synthetic */ UISPrimeUserTraceIdContent copy$default(UISPrimeUserTraceIdContent uISPrimeUserTraceIdContent, boolean z14, long j14, String str, long j15, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = uISPrimeUserTraceIdContent.registered;
        }
        if ((i14 & 2) != 0) {
            j14 = uISPrimeUserTraceIdContent.tuid;
        }
        if ((i14 & 4) != 0) {
            str = uISPrimeUserTraceIdContent.userType;
        }
        if ((i14 & 8) != 0) {
            j15 = uISPrimeUserTraceIdContent.expUserId;
        }
        if ((i14 & 16) != 0) {
            z15 = uISPrimeUserTraceIdContent.softAccount;
        }
        String str2 = str;
        return uISPrimeUserTraceIdContent.copy(z14, j14, str2, j15, z15);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getRegistered() {
        return this.registered;
    }

    /* renamed from: component2, reason: from getter */
    public final long getTuid() {
        return this.tuid;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getUserType() {
        return this.userType;
    }

    /* renamed from: component4, reason: from getter */
    public final long getExpUserId() {
        return this.expUserId;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getSoftAccount() {
        return this.softAccount;
    }

    @NotNull
    public final UISPrimeUserTraceIdContent copy(boolean registered, long tuid, @NotNull String userType, long expUserId, boolean softAccount) {
        Intrinsics.checkNotNullParameter(userType, "userType");
        return new UISPrimeUserTraceIdContent(registered, tuid, userType, expUserId, softAccount);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISPrimeUserTraceIdContent)) {
            return false;
        }
        UISPrimeUserTraceIdContent uISPrimeUserTraceIdContent = (UISPrimeUserTraceIdContent) other;
        return this.registered == uISPrimeUserTraceIdContent.registered && this.tuid == uISPrimeUserTraceIdContent.tuid && Intrinsics.m123810e(this.userType, uISPrimeUserTraceIdContent.userType) && this.expUserId == uISPrimeUserTraceIdContent.expUserId && this.softAccount == uISPrimeUserTraceIdContent.softAccount;
    }

    public final long getExpUserId() {
        return this.expUserId;
    }

    public final boolean getRegistered() {
        return this.registered;
    }

    public final boolean getSoftAccount() {
        return this.softAccount;
    }

    public final long getTuid() {
        return this.tuid;
    }

    @NotNull
    public final String getUserType() {
        return this.userType;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.registered) * 31) + Long.hashCode(this.tuid)) * 31) + this.userType.hashCode()) * 31) + Long.hashCode(this.expUserId)) * 31) + Boolean.hashCode(this.softAccount);
    }

    @NotNull
    public String toString() {
        return "UISPrimeUserTraceIdContent(registered=" + this.registered + ", tuid=" + this.tuid + ", userType=" + this.userType + ", expUserId=" + this.expUserId + ", softAccount=" + this.softAccount + ")";
    }
}
