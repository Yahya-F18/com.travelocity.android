package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: TripSyncResult.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/SyncStatus;", "", "<init>", "()V", "Success", "Update", "Error", "Lcom/expedia/bookings/itin/tripstore/data/SyncStatus$Error;", "Lcom/expedia/bookings/itin/tripstore/data/SyncStatus$Success;", "Lcom/expedia/bookings/itin/tripstore/data/SyncStatus$Update;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class SyncStatus {
    public static final int $stable = 0;

    /* compiled from: TripSyncResult.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/SyncStatus$Error;", "Lcom/expedia/bookings/itin/tripstore/data/SyncStatus;", "error", "Lcom/expedia/bookings/itin/tripstore/data/TripSyncError;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/TripSyncError;)V", "getError", "()Lcom/expedia/bookings/itin/tripstore/data/TripSyncError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Error extends SyncStatus {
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
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/SyncStatus$Success;", "Lcom/expedia/bookings/itin/tripstore/data/SyncStatus;", "lastUpdatedTime", "Lorg/joda/time/DateTime;", "forceRefresh", "", "<init>", "(Lorg/joda/time/DateTime;Z)V", "getLastUpdatedTime", "()Lorg/joda/time/DateTime;", "getForceRefresh", "()Z", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Success extends SyncStatus {
        public static final int $stable = 8;
        private final boolean forceRefresh;

        @NotNull
        private final DateTime lastUpdatedTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull DateTime lastUpdatedTime, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(lastUpdatedTime, "lastUpdatedTime");
            this.lastUpdatedTime = lastUpdatedTime;
            this.forceRefresh = z14;
        }

        public static /* synthetic */ Success copy$default(Success success, DateTime dateTime, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                dateTime = success.lastUpdatedTime;
            }
            if ((i14 & 2) != 0) {
                z14 = success.forceRefresh;
            }
            return success.copy(dateTime, z14);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final DateTime getLastUpdatedTime() {
            return this.lastUpdatedTime;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getForceRefresh() {
            return this.forceRefresh;
        }

        @NotNull
        public final Success copy(@NotNull DateTime lastUpdatedTime, boolean forceRefresh) {
            Intrinsics.checkNotNullParameter(lastUpdatedTime, "lastUpdatedTime");
            return new Success(lastUpdatedTime, forceRefresh);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.m123810e(this.lastUpdatedTime, success.lastUpdatedTime) && this.forceRefresh == success.forceRefresh;
        }

        public final boolean getForceRefresh() {
            return this.forceRefresh;
        }

        @NotNull
        public final DateTime getLastUpdatedTime() {
            return this.lastUpdatedTime;
        }

        public int hashCode() {
            return (this.lastUpdatedTime.hashCode() * 31) + Boolean.hashCode(this.forceRefresh);
        }

        @NotNull
        public String toString() {
            return "Success(lastUpdatedTime=" + this.lastUpdatedTime + ", forceRefresh=" + this.forceRefresh + ")";
        }

        public /* synthetic */ Success(DateTime dateTime, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(dateTime, (i14 & 2) != 0 ? false : z14);
        }
    }

    /* compiled from: TripSyncResult.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/SyncStatus$Update;", "Lcom/expedia/bookings/itin/tripstore/data/SyncStatus;", "lastUpdatedTime", "Lorg/joda/time/DateTime;", "<init>", "(Lorg/joda/time/DateTime;)V", "getLastUpdatedTime", "()Lorg/joda/time/DateTime;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Update extends SyncStatus {
        public static final int $stable = 8;

        @NotNull
        private final DateTime lastUpdatedTime;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Update(@NotNull DateTime lastUpdatedTime) {
            super(null);
            Intrinsics.checkNotNullParameter(lastUpdatedTime, "lastUpdatedTime");
            this.lastUpdatedTime = lastUpdatedTime;
        }

        public static /* synthetic */ Update copy$default(Update update, DateTime dateTime, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                dateTime = update.lastUpdatedTime;
            }
            return update.copy(dateTime);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final DateTime getLastUpdatedTime() {
            return this.lastUpdatedTime;
        }

        @NotNull
        public final Update copy(@NotNull DateTime lastUpdatedTime) {
            Intrinsics.checkNotNullParameter(lastUpdatedTime, "lastUpdatedTime");
            return new Update(lastUpdatedTime);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Update) && Intrinsics.m123810e(this.lastUpdatedTime, ((Update) other).lastUpdatedTime);
        }

        @NotNull
        public final DateTime getLastUpdatedTime() {
            return this.lastUpdatedTime;
        }

        public int hashCode() {
            return this.lastUpdatedTime.hashCode();
        }

        @NotNull
        public String toString() {
            return "Update(lastUpdatedTime=" + this.lastUpdatedTime + ")";
        }
    }

    public /* synthetic */ SyncStatus(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private SyncStatus() {
    }
}
