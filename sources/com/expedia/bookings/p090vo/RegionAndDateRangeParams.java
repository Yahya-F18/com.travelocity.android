package com.expedia.bookings.p090vo;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RegionAndDateRangeParams.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/vo/RegionAndDateRangeParams;", "", "gaiaId", "", "startDate", "", "endDate", "<init>", "(Ljava/lang/String;JJ)V", "getGaiaId", "()Ljava/lang/String;", "getStartDate", "()J", "getEndDate", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class RegionAndDateRangeParams {
    public static final int $stable = 0;
    private final long endDate;

    @NotNull
    private final String gaiaId;
    private final long startDate;

    public RegionAndDateRangeParams(@NotNull String gaiaId, long j14, long j15) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        this.gaiaId = gaiaId;
        this.startDate = j14;
        this.endDate = j15;
    }

    public static /* synthetic */ RegionAndDateRangeParams copy$default(RegionAndDateRangeParams regionAndDateRangeParams, String str, long j14, long j15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = regionAndDateRangeParams.gaiaId;
        }
        if ((i14 & 2) != 0) {
            j14 = regionAndDateRangeParams.startDate;
        }
        if ((i14 & 4) != 0) {
            j15 = regionAndDateRangeParams.endDate;
        }
        return regionAndDateRangeParams.copy(str, j14, j15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getGaiaId() {
        return this.gaiaId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getStartDate() {
        return this.startDate;
    }

    /* renamed from: component3, reason: from getter */
    public final long getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final RegionAndDateRangeParams copy(@NotNull String gaiaId, long startDate, long endDate) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        return new RegionAndDateRangeParams(gaiaId, startDate, endDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RegionAndDateRangeParams)) {
            return false;
        }
        RegionAndDateRangeParams regionAndDateRangeParams = (RegionAndDateRangeParams) other;
        return Intrinsics.m123810e(this.gaiaId, regionAndDateRangeParams.gaiaId) && this.startDate == regionAndDateRangeParams.startDate && this.endDate == regionAndDateRangeParams.endDate;
    }

    public final long getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final String getGaiaId() {
        return this.gaiaId;
    }

    public final long getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        return (((this.gaiaId.hashCode() * 31) + Long.hashCode(this.startDate)) * 31) + Long.hashCode(this.endDate);
    }

    @NotNull
    public String toString() {
        return "RegionAndDateRangeParams(gaiaId=" + this.gaiaId + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
    }
}
