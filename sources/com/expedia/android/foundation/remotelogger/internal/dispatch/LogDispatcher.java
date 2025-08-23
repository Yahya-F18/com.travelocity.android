package com.expedia.android.foundation.remotelogger.internal.dispatch;

import com.expedia.android.foundation.remotelogger.internal.model.LogBatch;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LogDispatcher.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0007J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/dispatch/LogDispatcher;", "", "dispatchLogBatch", "Lcom/expedia/android/foundation/remotelogger/internal/dispatch/LogDispatcher$Result;", "batch", "Lcom/expedia/android/foundation/remotelogger/internal/model/LogBatch;", "(Lcom/expedia/android/foundation/remotelogger/internal/model/LogBatch;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Result", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface LogDispatcher {

    /* compiled from: LogDispatcher.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/dispatch/LogDispatcher$Result;", "", "()V", "Failure", "Success", "Lcom/expedia/android/foundation/remotelogger/internal/dispatch/LogDispatcher$Result$Success;", "Lcom/expedia/android/foundation/remotelogger/internal/dispatch/LogDispatcher$Result$Failure;", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    public static abstract class Result {

        /* compiled from: LogDispatcher.kt */
        @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/dispatch/LogDispatcher$Result$Failure;", "Lcom/expedia/android/foundation/remotelogger/internal/dispatch/LogDispatcher$Result;", "throwable", "", "(Ljava/lang/Throwable;)V", "getThrowable", "()Ljava/lang/Throwable;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
        public static final /* data */ class Failure extends Result {

            @NotNull
            private final Throwable throwable;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(@NotNull Throwable throwable) {
                super(null);
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.throwable = throwable;
            }

            public static /* synthetic */ Failure copy$default(Failure failure, Throwable th4, int i14, Object obj) {
                if ((i14 & 1) != 0) {
                    th4 = failure.throwable;
                }
                return failure.copy(th4);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final Throwable getThrowable() {
                return this.throwable;
            }

            @NotNull
            public final Failure copy(@NotNull Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                return new Failure(throwable);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Failure) && Intrinsics.m123810e(this.throwable, ((Failure) other).throwable);
            }

            @NotNull
            public final Throwable getThrowable() {
                return this.throwable;
            }

            public int hashCode() {
                return this.throwable.hashCode();
            }

            @NotNull
            public String toString() {
                return "Failure(throwable=" + this.throwable + ')';
            }
        }

        /* compiled from: LogDispatcher.kt */
        @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/dispatch/LogDispatcher$Result$Success;", "Lcom/expedia/android/foundation/remotelogger/internal/dispatch/LogDispatcher$Result;", "batch", "Lcom/expedia/android/foundation/remotelogger/internal/model/LogBatch;", "(Lcom/expedia/android/foundation/remotelogger/internal/model/LogBatch;)V", "getBatch", "()Lcom/expedia/android/foundation/remotelogger/internal/model/LogBatch;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
        public static final /* data */ class Success extends Result {

            @NotNull
            private final LogBatch batch;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull LogBatch batch) {
                super(null);
                Intrinsics.checkNotNullParameter(batch, "batch");
                this.batch = batch;
            }

            public static /* synthetic */ Success copy$default(Success success, LogBatch logBatch, int i14, Object obj) {
                if ((i14 & 1) != 0) {
                    logBatch = success.batch;
                }
                return success.copy(logBatch);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final LogBatch getBatch() {
                return this.batch;
            }

            @NotNull
            public final Success copy(@NotNull LogBatch batch) {
                Intrinsics.checkNotNullParameter(batch, "batch");
                return new Success(batch);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.m123810e(this.batch, ((Success) other).batch);
            }

            @NotNull
            public final LogBatch getBatch() {
                return this.batch;
            }

            public int hashCode() {
                return this.batch.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(batch=" + this.batch + ')';
            }
        }

        public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Result() {
        }
    }

    Object dispatchLogBatch(@NotNull LogBatch logBatch, @NotNull Continuation<? super Result> continuation);
}
