package com.expedia.bookings.itin.common.tripassist;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: FolderData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/tripassist/FolderData;", "", "startDate", "Lorg/joda/time/DateTime;", "endDate", "isUpcomingAndNotCancelled", "", "<init>", "(Lorg/joda/time/DateTime;Lorg/joda/time/DateTime;Z)V", "getStartDate", "()Lorg/joda/time/DateTime;", "getEndDate", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FolderData {
    public static final int $stable = 8;

    @NotNull
    private final DateTime endDate;
    private final boolean isUpcomingAndNotCancelled;

    @NotNull
    private final DateTime startDate;

    public FolderData(@NotNull DateTime startDate, @NotNull DateTime endDate, boolean z14) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        this.startDate = startDate;
        this.endDate = endDate;
        this.isUpcomingAndNotCancelled = z14;
    }

    public static /* synthetic */ FolderData copy$default(FolderData folderData, DateTime dateTime, DateTime dateTime2, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dateTime = folderData.startDate;
        }
        if ((i14 & 2) != 0) {
            dateTime2 = folderData.endDate;
        }
        if ((i14 & 4) != 0) {
            z14 = folderData.isUpcomingAndNotCancelled;
        }
        return folderData.copy(dateTime, dateTime2, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final DateTime getStartDate() {
        return this.startDate;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final DateTime getEndDate() {
        return this.endDate;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsUpcomingAndNotCancelled() {
        return this.isUpcomingAndNotCancelled;
    }

    @NotNull
    public final FolderData copy(@NotNull DateTime startDate, @NotNull DateTime endDate, boolean isUpcomingAndNotCancelled) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        Intrinsics.checkNotNullParameter(endDate, "endDate");
        return new FolderData(startDate, endDate, isUpcomingAndNotCancelled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FolderData)) {
            return false;
        }
        FolderData folderData = (FolderData) other;
        return Intrinsics.m123810e(this.startDate, folderData.startDate) && Intrinsics.m123810e(this.endDate, folderData.endDate) && this.isUpcomingAndNotCancelled == folderData.isUpcomingAndNotCancelled;
    }

    @NotNull
    public final DateTime getEndDate() {
        return this.endDate;
    }

    @NotNull
    public final DateTime getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        return (((this.startDate.hashCode() * 31) + this.endDate.hashCode()) * 31) + Boolean.hashCode(this.isUpcomingAndNotCancelled);
    }

    public final boolean isUpcomingAndNotCancelled() {
        return this.isUpcomingAndNotCancelled;
    }

    @NotNull
    public String toString() {
        return "FolderData(startDate=" + this.startDate + ", endDate=" + this.endDate + ", isUpcomingAndNotCancelled=" + this.isUpcomingAndNotCancelled + ")";
    }
}
