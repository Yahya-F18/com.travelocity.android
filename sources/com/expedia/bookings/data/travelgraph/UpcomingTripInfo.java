package com.expedia.bookings.data.travelgraph;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: UpcomingTripInfo.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/UpcomingTripInfo;", "", "gaiaId", "", "startDate", "Lorg/joda/time/DateTime;", "endDate", "<init>", "(Ljava/lang/String;Lorg/joda/time/DateTime;Lorg/joda/time/DateTime;)V", "getGaiaId", "()Ljava/lang/String;", "getStartDate", "()Lorg/joda/time/DateTime;", "getEndDate", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class UpcomingTripInfo {

    @NotNull
    private final DateTime endDate;

    @NotNull
    private final String gaiaId;

    @NotNull
    private final DateTime startDate;

    public UpcomingTripInfo(@NotNull String gaiaId, @NotNull DateTime startDate, @NotNull DateTime endDate) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        this.gaiaId = gaiaId;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public static /* synthetic */ UpcomingTripInfo copy$default(UpcomingTripInfo upcomingTripInfo, String str, DateTime dateTime, DateTime dateTime2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = upcomingTripInfo.gaiaId;
        }
        if ((i14 & 2) != 0) {
            dateTime = upcomingTripInfo.startDate;
        }
        if ((i14 & 4) != 0) {
            dateTime2 = upcomingTripInfo.endDate;
        }
        return upcomingTripInfo.copy(str, dateTime, dateTime2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getGaiaId() {
        return this.gaiaId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final DateTime getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final DateTime getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final UpcomingTripInfo copy(@NotNull String gaiaId, @NotNull DateTime startDate, @NotNull DateTime endDate) {
        Intrinsics.checkNotNullParameter(gaiaId, "gaiaId");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return new UpcomingTripInfo(gaiaId, startDate, endDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpcomingTripInfo)) {
            return false;
        }
        UpcomingTripInfo upcomingTripInfo = (UpcomingTripInfo) other;
        return Intrinsics.m123810e(this.gaiaId, upcomingTripInfo.gaiaId) && Intrinsics.m123810e(this.startDate, upcomingTripInfo.startDate) && Intrinsics.m123810e(this.endDate, upcomingTripInfo.endDate);
    }

    @NotNull
    public final DateTime getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final String getGaiaId() {
        return this.gaiaId;
    }

    @NotNull
    public final DateTime getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        return (((this.gaiaId.hashCode() * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode();
    }

    @NotNull
    public String toString() {
        return "UpcomingTripInfo(gaiaId=" + this.gaiaId + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
    }
}
