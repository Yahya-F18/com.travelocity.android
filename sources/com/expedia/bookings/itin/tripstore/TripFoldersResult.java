package com.expedia.bookings.itin.tripstore;

import com.expedia.bookings.itin.tripstore.data.TripFolderDetailsSyncResult;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripFoldersResult.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/TripFoldersResult;", "", "<init>", "()V", "Result", "Error", "Lcom/expedia/bookings/itin/tripstore/TripFoldersResult$Error;", "Lcom/expedia/bookings/itin/tripstore/TripFoldersResult$Result;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class TripFoldersResult {
    public static final int $stable = 0;

    /* compiled from: TripFoldersResult.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/TripFoldersResult$Error;", "Lcom/expedia/bookings/itin/tripstore/TripFoldersResult;", "error", "", "<init>", "(Ljava/lang/String;)V", "getError", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Error extends TripFoldersResult {
        public static final int $stable = 0;

        @NotNull
        private final String error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull String error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ Error copy$default(Error error, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = error.error;
            }
            return error.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getError() {
            return this.error;
        }

        @NotNull
        public final Error copy(@NotNull String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            return new Error(error);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Error) && Intrinsics.m123810e(this.error, ((Error) other).error);
        }

        @NotNull
        public final String getError() {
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

    /* compiled from: TripFoldersResult.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/TripFoldersResult$Result;", "Lcom/expedia/bookings/itin/tripstore/TripFoldersResult;", "result", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderDetailsSyncResult;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/TripFolderDetailsSyncResult;)V", "getResult", "()Lcom/expedia/bookings/itin/tripstore/data/TripFolderDetailsSyncResult;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Result extends TripFoldersResult {
        public static final int $stable = 0;

        @NotNull
        private final TripFolderDetailsSyncResult result;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Result(@NotNull TripFolderDetailsSyncResult result) {
            super(null);
            Intrinsics.checkNotNullParameter(result, "result");
            this.result = result;
        }

        public static /* synthetic */ Result copy$default(Result result, TripFolderDetailsSyncResult tripFolderDetailsSyncResult, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                tripFolderDetailsSyncResult = result.result;
            }
            return result.copy(tripFolderDetailsSyncResult);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final TripFolderDetailsSyncResult getResult() {
            return this.result;
        }

        @NotNull
        public final Result copy(@NotNull TripFolderDetailsSyncResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            return new Result(result);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Result) && Intrinsics.m123810e(this.result, ((Result) other).result);
        }

        @NotNull
        public final TripFolderDetailsSyncResult getResult() {
            return this.result;
        }

        public int hashCode() {
            return this.result.hashCode();
        }

        @NotNull
        public String toString() {
            return "Result(result=" + this.result + ")";
        }
    }

    public /* synthetic */ TripFoldersResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private TripFoldersResult() {
    }
}
