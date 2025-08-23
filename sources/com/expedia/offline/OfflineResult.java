package com.expedia.offline;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfflineResult.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/offline/OfflineResult;", "", "<init>", "()V", "OfflineResultSuccess", "OfflineResultFailure", "OfflineResultRetry", "Lcom/expedia/offline/OfflineResult$OfflineResultFailure;", "Lcom/expedia/offline/OfflineResult$OfflineResultRetry;", "Lcom/expedia/offline/OfflineResult$OfflineResultSuccess;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class OfflineResult {
    public static final int $stable = 0;

    /* compiled from: OfflineResult.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/offline/OfflineResult$OfflineResultFailure;", "Lcom/expedia/offline/OfflineResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OfflineResultFailure extends OfflineResult {
        public static final int $stable = 0;

        @NotNull
        public static final OfflineResultFailure INSTANCE = new OfflineResultFailure();

        private OfflineResultFailure() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OfflineResultFailure);
        }

        public int hashCode() {
            return 643392810;
        }

        @NotNull
        public String toString() {
            return "OfflineResultFailure";
        }
    }

    /* compiled from: OfflineResult.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/offline/OfflineResult$OfflineResultRetry;", "Lcom/expedia/offline/OfflineResult;", "retryCount", "", "<init>", "(I)V", "getRetryCount", "()I", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OfflineResultRetry extends OfflineResult {
        public static final int $stable = 0;
        private final int retryCount;

        public OfflineResultRetry(int i14) {
            super(null);
            this.retryCount = i14;
        }

        public static /* synthetic */ OfflineResultRetry copy$default(OfflineResultRetry offlineResultRetry, int i14, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                i14 = offlineResultRetry.retryCount;
            }
            return offlineResultRetry.copy(i14);
        }

        /* renamed from: component1, reason: from getter */
        public final int getRetryCount() {
            return this.retryCount;
        }

        @NotNull
        public final OfflineResultRetry copy(int retryCount) {
            return new OfflineResultRetry(retryCount);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OfflineResultRetry) && this.retryCount == ((OfflineResultRetry) other).retryCount;
        }

        public final int getRetryCount() {
            return this.retryCount;
        }

        public int hashCode() {
            return Integer.hashCode(this.retryCount);
        }

        @NotNull
        public String toString() {
            return "OfflineResultRetry(retryCount=" + this.retryCount + ")";
        }
    }

    /* compiled from: OfflineResult.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/offline/OfflineResult$OfflineResultSuccess;", "Lcom/expedia/offline/OfflineResult;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OfflineResultSuccess extends OfflineResult {
        public static final int $stable = 0;

        @NotNull
        public static final OfflineResultSuccess INSTANCE = new OfflineResultSuccess();

        private OfflineResultSuccess() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OfflineResultSuccess);
        }

        public int hashCode() {
            return -137202781;
        }

        @NotNull
        public String toString() {
            return "OfflineResultSuccess";
        }
    }

    public /* synthetic */ OfflineResult(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OfflineResult() {
    }
}
