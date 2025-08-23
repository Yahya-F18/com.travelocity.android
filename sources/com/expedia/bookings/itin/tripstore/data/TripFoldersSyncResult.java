package com.expedia.bookings.itin.tripstore.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: TripSyncResult.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFoldersSyncResult;", "", "<init>", "()V", "Success", "Error", "Lcom/expedia/bookings/itin/tripstore/data/TripFoldersSyncResult$Error;", "Lcom/expedia/bookings/itin/tripstore/data/TripFoldersSyncResult$Success;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class TripFoldersSyncResult {
    public static final int $stable = 0;

    /* compiled from: TripSyncResult.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFoldersSyncResult$Error;", "Lcom/expedia/bookings/itin/tripstore/data/TripFoldersSyncResult;", "error", "Lcom/expedia/bookings/itin/tripstore/data/TripSyncError;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/TripSyncError;)V", "getError", "()Lcom/expedia/bookings/itin/tripstore/data/TripSyncError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Error extends TripFoldersSyncResult {
        public static final int $stable = 0;

        @NotNull
        private final TripSyncError error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull TripSyncError error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ Error copy$default(Error error, TripSyncError tripSyncError, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                tripSyncError = error.error;
            }
            return error.copy(tripSyncError);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final TripSyncError getError() {
            return this.error;
        }

        @NotNull
        public final Error copy(@NotNull TripSyncError error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Error(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && this.error == ((Error) other).error;
        }

        @NotNull
        public final TripSyncError getError() {
            return this.error;
        }

        public int hashCode() {
            return this.error.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(error=" + this.error + ")";
        }
    }

    /* compiled from: TripSyncResult.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFoldersSyncResult$Success;", "Lcom/expedia/bookings/itin/tripstore/data/TripFoldersSyncResult;", "folders", "", "Lcom/expedia/bookings/itin/tripstore/data/TripFolder;", "lastUpdatedTime", "Lorg/joda/time/DateTime;", "<init>", "(Ljava/util/List;Lorg/joda/time/DateTime;)V", "getFolders", "()Ljava/util/List;", "getLastUpdatedTime", "()Lorg/joda/time/DateTime;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Success extends TripFoldersSyncResult {
        public static final int $stable = 8;

        @NotNull
        private final List<TripFolder> folders;

        @NotNull
        private final DateTime lastUpdatedTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull List<TripFolder> folders, @NotNull DateTime lastUpdatedTime) {
            super(null);
            Intrinsics.checkNotNullParameter(folders, "folders");
            Intrinsics.checkNotNullParameter(lastUpdatedTime, "lastUpdatedTime");
            this.folders = folders;
            this.lastUpdatedTime = lastUpdatedTime;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, List list, DateTime dateTime, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = success.folders;
            }
            if ((i14 & 2) != 0) {
                dateTime = success.lastUpdatedTime;
            }
            return success.copy(list, dateTime);
        }

        @NotNull
        public final List<TripFolder> component1() {
            return this.folders;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final DateTime getLastUpdatedTime() {
            return this.lastUpdatedTime;
        }

        @NotNull
        public final Success copy(@NotNull List<TripFolder> folders, @NotNull DateTime lastUpdatedTime) {
            Intrinsics.checkNotNullParameter(folders, "folders");
            Intrinsics.checkNotNullParameter(lastUpdatedTime, "lastUpdatedTime");
            return new Success(folders, lastUpdatedTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.m123810e(this.folders, success.folders) && Intrinsics.m123810e(this.lastUpdatedTime, success.lastUpdatedTime);
        }

        @NotNull
        public final List<TripFolder> getFolders() {
            return this.folders;
        }

        @NotNull
        public final DateTime getLastUpdatedTime() {
            return this.lastUpdatedTime;
        }

        public int hashCode() {
            return (this.folders.hashCode() * 31) + this.lastUpdatedTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(folders=" + this.folders + ", lastUpdatedTime=" + this.lastUpdatedTime + ")";
        }
    }

    public /* synthetic */ TripFoldersSyncResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private TripFoldersSyncResult() {
    }
}
