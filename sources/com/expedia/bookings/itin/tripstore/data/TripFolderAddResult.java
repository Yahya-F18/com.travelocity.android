package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripFolderAddResult.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResult;", "", "<init>", "()V", "Success", "Error", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResult$Error;", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResult$Success;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class TripFolderAddResult {
    public static final int $stable = 0;

    /* compiled from: TripFolderAddResult.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResult$Error;", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResult;", "error", "Lcom/expedia/bookings/itin/tripstore/data/AddTripError;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/AddTripError;)V", "getError", "()Lcom/expedia/bookings/itin/tripstore/data/AddTripError;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Error extends TripFolderAddResult {
        public static final int $stable = 0;

        @NotNull
        private final AddTripError error;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull AddTripError error) {
            super(null);
            Intrinsics.checkNotNullParameter(error, "error");
            this.error = error;
        }

        public static /* synthetic */ Error copy$default(Error error, AddTripError addTripError, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                addTripError = error.error;
            }
            return error.copy(addTripError);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final AddTripError getError() {
            return this.error;
        }

        @NotNull
        public final Error copy(@NotNull AddTripError error) {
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
        public final AddTripError getError() {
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

    /* compiled from: TripFolderAddResult.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResult$Success;", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResult;", "data", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResponseData;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResponseData;)V", "getData", "()Lcom/expedia/bookings/itin/tripstore/data/TripFolderAddResponseData;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Success extends TripFolderAddResult {
        public static final int $stable = 8;

        @NotNull
        private final TripFolderAddResponseData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull TripFolderAddResponseData data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        public static /* synthetic */ Success copy$default(Success success, TripFolderAddResponseData tripFolderAddResponseData, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                tripFolderAddResponseData = success.data;
            }
            return success.copy(tripFolderAddResponseData);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final TripFolderAddResponseData getData() {
            return this.data;
        }

        @NotNull
        public final Success copy(@NotNull TripFolderAddResponseData data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new Success(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.m123810e(this.data, ((Success) other).data);
        }

        @NotNull
        public final TripFolderAddResponseData getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(data=" + this.data + ")";
        }
    }

    public /* synthetic */ TripFolderAddResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private TripFolderAddResult() {
    }
}
