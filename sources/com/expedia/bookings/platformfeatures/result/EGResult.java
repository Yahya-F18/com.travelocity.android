package com.expedia.bookings.platformfeatures.result;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0005a;

/* compiled from: EGResult.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002:\u0003\u0014\u0015\u0016B\u0013\b\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\nJ\u001f\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0000\"\u0004\b\u0001\u0010\u000e2\u0006\u0010\u000f\u001a\u0002H\u000e¢\u0006\u0002\u0010\u0010J&\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0000\"\u0004\b\u0001\u0010\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u0002H\u000e0\u0013R\u0018\u0010\u0003\u001a\u0004\u0018\u00018\u0000X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u0017\u0018\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/result/EGResult;", "T", "", "data", "<init>", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "isLoadingAndEmpty", "", "isErrorAndEmpty", "isComplete", "transferData", "R", "result", "(Ljava/lang/Object;)Lcom/expedia/bookings/platformfeatures/result/EGResult;", "transformData", "map", "Lkotlin/Function1;", "Loading", "Success", "Error", "Lcom/expedia/bookings/platformfeatures/result/EGResult$Error;", "Lcom/expedia/bookings/platformfeatures/result/EGResult$Loading;", "Lcom/expedia/bookings/platformfeatures/result/EGResult$Success;", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class EGResult<T> {
    private final T data;

    /* compiled from: EGResult.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00018\u0001HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J*\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00018\u0001X\u0096\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/result/EGResult$Error;", "T", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "data", "throwable", "", "<init>", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "getThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "copy", "(Ljava/lang/Object;Ljava/lang/Throwable;)Lcom/expedia/bookings/platformfeatures/result/EGResult$Error;", "equals", "", "other", "", "hashCode", "", "toString", "", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Error<T> extends EGResult<T> {
        private final T data;

        @NotNull
        private final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(T t14, @NotNull Throwable throwable) {
            super(t14, null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.data = t14;
            this.throwable = throwable;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Error copy$default(Error error, Object obj, Throwable th4, int i14, Object obj2) {
            if ((i14 & 1) != 0) {
                obj = error.data;
            }
            if ((i14 & 2) != 0) {
                th4 = error.throwable;
            }
            return error.copy(obj, th4);
        }

        public final T component1() {
            return this.data;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }

        @NotNull
        public final Error<T> copy(T data, @NotNull Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            return new Error<>(data, throwable);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.m123810e(this.data, error.data) && Intrinsics.m123810e(this.throwable, error.throwable);
        }

        @Override // com.expedia.bookings.platformfeatures.result.EGResult
        public T getData() {
            return this.data;
        }

        @NotNull
        public final Throwable getThrowable() {
            return this.throwable;
        }

        public int hashCode() {
            T t14 = this.data;
            return ((t14 == null ? 0 : t14.hashCode()) * 31) + this.throwable.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(data=" + this.data + ", throwable=" + this.throwable + ")";
        }
    }

    /* compiled from: EGResult.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00018\u0001HÆ\u0003¢\u0006\u0002\u0010\u0007J \u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00018\u0001HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0018\u0010\u0003\u001a\u0004\u0018\u00018\u0001X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/result/EGResult$Loading;", "T", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "data", "<init>", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/expedia/bookings/platformfeatures/result/EGResult$Loading;", "equals", "", "other", "", "hashCode", "", "toString", "", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Loading<T> extends EGResult<T> {
        private final T data;

        public Loading(T t14) {
            super(t14, null);
            this.data = t14;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Loading copy$default(Loading loading, Object obj, int i14, Object obj2) {
            if ((i14 & 1) != 0) {
                obj = loading.data;
            }
            return loading.copy(obj);
        }

        public final T component1() {
            return this.data;
        }

        @NotNull
        public final Loading<T> copy(T data) {
            return new Loading<>(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Loading) && Intrinsics.m123810e(this.data, ((Loading) other).data);
        }

        @Override // com.expedia.bookings.platformfeatures.result.EGResult
        public T getData() {
            return this.data;
        }

        public int hashCode() {
            T t14 = this.data;
            if (t14 == null) {
                return 0;
            }
            return t14.hashCode();
        }

        @NotNull
        public String toString() {
            return "Loading(data=" + this.data + ")";
        }
    }

    /* compiled from: EGResult.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\t\u001a\u00028\u0001HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0001HÆ\u0001¢\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0016\u0010\u0003\u001a\u00028\u0001X\u0096\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/result/EGResult$Success;", "T", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "data", "<init>", "(Ljava/lang/Object;)V", "getData", "()Ljava/lang/Object;", "Ljava/lang/Object;", "component1", "copy", "(Ljava/lang/Object;)Lcom/expedia/bookings/platformfeatures/result/EGResult$Success;", "equals", "", "other", "", "hashCode", "", "toString", "", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Success<T> extends EGResult<T> {
        private final T data;

        public Success(T t14) {
            super(t14, null);
            this.data = t14;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Success copy$default(Success success, Object obj, int i14, Object obj2) {
            if ((i14 & 1) != 0) {
                obj = success.data;
            }
            return success.copy(obj);
        }

        public final T component1() {
            return this.data;
        }

        @NotNull
        public final Success<T> copy(T data) {
            return new Success<>(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Success) && Intrinsics.m123810e(this.data, ((Success) other).data);
        }

        @Override // com.expedia.bookings.platformfeatures.result.EGResult
        public T getData() {
            return this.data;
        }

        public int hashCode() {
            T t14 = this.data;
            if (t14 == null) {
                return 0;
            }
            return t14.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(data=" + this.data + ")";
        }
    }

    public /* synthetic */ EGResult(Object obj, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj);
    }

    public T getData() {
        return this.data;
    }

    public final boolean isComplete() {
        return (this instanceof Success) || (this instanceof Error);
    }

    public final boolean isErrorAndEmpty() {
        return (this instanceof Error) && ((Error) this).getData() == null;
    }

    public final boolean isLoadingAndEmpty() {
        return (this instanceof Loading) && ((Loading) this).getData() == null;
    }

    @NotNull
    public final <R> EGResult<R> transferData(R result) {
        if (this instanceof Loading) {
            return new Loading(result);
        }
        if (this instanceof Success) {
            return new Success(result);
        }
        if (this instanceof Error) {
            return new Error(result, ((Error) this).getThrowable());
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public final <R> EGResult<R> transformData(@NotNull Function1<? super T, ? extends R> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        if (this instanceof Loading) {
            InterfaceC0005a.c cVar = (Object) ((Loading) this).getData();
            return new Loading(cVar != null ? map.invoke(cVar) : null);
        }
        if (this instanceof Success) {
            return new Success(map.invoke((Object) ((Success) this).getData()));
        }
        if (!(this instanceof Error)) {
            throw new NoWhenBranchMatchedException();
        }
        Error error = (Error) this;
        InterfaceC0005a.c cVar2 = (Object) error.getData();
        return new Error(cVar2 != null ? map.invoke(cVar2) : null, error.getThrowable());
    }

    private EGResult(T t14) {
        this.data = t14;
    }
}
