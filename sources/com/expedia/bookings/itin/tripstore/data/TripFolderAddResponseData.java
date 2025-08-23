package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripFolderAddResponse.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResponseData;", "", "tripShareResultStatus", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResultStatus;", "tripFolder", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResultStatus;Lcom/expedia/bookings/itin/tripstore/data/TripFolder;)V", "getTripShareResultStatus", "()Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResultStatus;", "getTripFolder", "()Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TripFolderAddResponseData {
    public static final int $stable = 8;

    @NotNull
    private final TripFolder tripFolder;

    @NotNull
    private final TripFolderAddResultStatus tripShareResultStatus;

    public TripFolderAddResponseData(@NotNull TripFolderAddResultStatus tripShareResultStatus, @NotNull TripFolder tripFolder) {
        Intrinsics.checkNotNullParameter(tripShareResultStatus, "tripShareResultStatus");
        Intrinsics.checkNotNullParameter(tripFolder, "tripFolder");
        this.tripShareResultStatus = tripShareResultStatus;
        this.tripFolder = tripFolder;
    }

    public static /* synthetic */ TripFolderAddResponseData copy$default(TripFolderAddResponseData tripFolderAddResponseData, TripFolderAddResultStatus tripFolderAddResultStatus, TripFolder tripFolder, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            tripFolderAddResultStatus = tripFolderAddResponseData.tripShareResultStatus;
        }
        if ((i14 & 2) != 0) {
            tripFolder = tripFolderAddResponseData.tripFolder;
        }
        return tripFolderAddResponseData.copy(tripFolderAddResultStatus, tripFolder);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final TripFolderAddResultStatus getTripShareResultStatus() {
        return this.tripShareResultStatus;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final TripFolder getTripFolder() {
        return this.tripFolder;
    }

    @NotNull
    public final TripFolderAddResponseData copy(@NotNull TripFolderAddResultStatus tripShareResultStatus, @NotNull TripFolder tripFolder) {
        Intrinsics.checkNotNullParameter(tripShareResultStatus, "tripShareResultStatus");
        Intrinsics.checkNotNullParameter(tripFolder, "tripFolder");
        return new TripFolderAddResponseData(tripShareResultStatus, tripFolder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripFolderAddResponseData)) {
            return false;
        }
        TripFolderAddResponseData tripFolderAddResponseData = (TripFolderAddResponseData) other;
        return this.tripShareResultStatus == tripFolderAddResponseData.tripShareResultStatus && Intrinsics.m123810e(this.tripFolder, tripFolderAddResponseData.tripFolder);
    }

    @NotNull
    public final TripFolder getTripFolder() {
        return this.tripFolder;
    }

    @NotNull
    public final TripFolderAddResultStatus getTripShareResultStatus() {
        return this.tripShareResultStatus;
    }

    public int hashCode() {
        return (this.tripShareResultStatus.hashCode() * 31) + this.tripFolder.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripFolderAddResponseData(tripShareResultStatus=" + this.tripShareResultStatus + ", tripFolder=" + this.tripFolder + ")";
    }
}
