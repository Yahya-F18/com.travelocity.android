package com.expedia.flights.search.params;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: SliceHolder.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/flights/search/params/SliceStatusCounts;", "", "<init>", "()V", "businessSuccess", "Lcom/expedia/flights/search/params/SliceStatusCounts$Result$BusinessSuccess;", "getBusinessSuccess", "()Lcom/expedia/flights/search/params/SliceStatusCounts$Result$BusinessSuccess;", "businessFailure", "Lcom/expedia/flights/search/params/SliceStatusCounts$Result$BusinessFailure;", "getBusinessFailure", "()Lcom/expedia/flights/search/params/SliceStatusCounts$Result$BusinessFailure;", "genericFailure", "Lcom/expedia/flights/search/params/SliceStatusCounts$Result$GenericFailure;", "getGenericFailure", "()Lcom/expedia/flights/search/params/SliceStatusCounts$Result$GenericFailure;", "genericResponse", "Lcom/expedia/flights/search/params/SliceStatusCounts$Result$GenericResponse;", "getGenericResponse", "()Lcom/expedia/flights/search/params/SliceStatusCounts$Result$GenericResponse;", "Result", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
final class SliceStatusCounts {

    @NotNull
    private final Result.BusinessFailure businessFailure;

    @NotNull
    private final Result.BusinessSuccess businessSuccess;

    @NotNull
    private final Result.GenericFailure genericFailure;

    @NotNull
    private final Result.GenericResponse genericResponse;

    /* compiled from: SliceHolder.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0006\n\u000b\f\r\u000e\u000fB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\u00020\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t\u0082\u0001\u0003\u0010\u0011\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/flights/search/params/SliceStatusCounts$Result;", "", "<init>", "()V", "count", "", "getCount", "()I", "setCount", "(I)V", "Success", "Failure", "GenericResponse", "BusinessSuccess", "BusinessFailure", "GenericFailure", "Lcom/expedia/flights/search/params/SliceStatusCounts$Result$Failure;", "Lcom/expedia/flights/search/params/SliceStatusCounts$Result$GenericResponse;", "Lcom/expedia/flights/search/params/SliceStatusCounts$Result$Success;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static abstract class Result {
        public static final int $stable = 0;

        /* compiled from: SliceHolder.kt */
        @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/flights/search/params/SliceStatusCounts$Result$BusinessFailure;", "Lcom/expedia/flights/search/params/SliceStatusCounts$Result$Success;", "count", "", "<init>", "(I)V", "getCount", "()I", "setCount", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class BusinessFailure extends Success {
            public static final int $stable = 8;
            private int count;

            public BusinessFailure() {
                this(0, 1, null);
            }

            public static /* synthetic */ BusinessFailure copy$default(BusinessFailure businessFailure, int i14, int i15, Object obj) {
                if ((i15 & 1) != 0) {
                    i14 = businessFailure.count;
                }
                return businessFailure.copy(i14);
            }

            /* renamed from: component1, reason: from getter */
            public final int getCount() {
                return this.count;
            }

            @NotNull
            public final BusinessFailure copy(int count) {
                return new BusinessFailure(count);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BusinessFailure) && this.count == ((BusinessFailure) other).count;
            }

            @Override // com.expedia.flights.search.params.SliceStatusCounts.Result
            public int getCount() {
                return this.count;
            }

            public int hashCode() {
                return Integer.hashCode(this.count);
            }

            @Override // com.expedia.flights.search.params.SliceStatusCounts.Result
            public void setCount(int i14) {
                this.count = i14;
            }

            @NotNull
            public String toString() {
                return "BusinessFailure(count=" + this.count + ")";
            }

            public BusinessFailure(int i14) {
                super(null);
                this.count = i14;
            }

            public /* synthetic */ BusinessFailure(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
                this((i15 & 1) != 0 ? 0 : i14);
            }
        }

        /* compiled from: SliceHolder.kt */
        @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/flights/search/params/SliceStatusCounts$Result$BusinessSuccess;", "Lcom/expedia/flights/search/params/SliceStatusCounts$Result$Success;", "count", "", "<init>", "(I)V", "getCount", "()I", "setCount", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class BusinessSuccess extends Success {
            public static final int $stable = 8;
            private int count;

            public BusinessSuccess() {
                this(0, 1, null);
            }

            public static /* synthetic */ BusinessSuccess copy$default(BusinessSuccess businessSuccess, int i14, int i15, Object obj) {
                if ((i15 & 1) != 0) {
                    i14 = businessSuccess.count;
                }
                return businessSuccess.copy(i14);
            }

            /* renamed from: component1, reason: from getter */
            public final int getCount() {
                return this.count;
            }

            @NotNull
            public final BusinessSuccess copy(int count) {
                return new BusinessSuccess(count);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof BusinessSuccess) && this.count == ((BusinessSuccess) other).count;
            }

            @Override // com.expedia.flights.search.params.SliceStatusCounts.Result
            public int getCount() {
                return this.count;
            }

            public int hashCode() {
                return Integer.hashCode(this.count);
            }

            @Override // com.expedia.flights.search.params.SliceStatusCounts.Result
            public void setCount(int i14) {
                this.count = i14;
            }

            @NotNull
            public String toString() {
                return "BusinessSuccess(count=" + this.count + ")";
            }

            public BusinessSuccess(int i14) {
                super(null);
                this.count = i14;
            }

            public /* synthetic */ BusinessSuccess(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
                this((i15 & 1) != 0 ? 0 : i14);
            }
        }

        /* compiled from: SliceHolder.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/flights/search/params/SliceStatusCounts$Result$Failure;", "Lcom/expedia/flights/search/params/SliceStatusCounts$Result;", "<init>", "()V", "Lcom/expedia/flights/search/params/SliceStatusCounts$Result$GenericFailure;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static abstract class Failure extends Result {
            public static final int $stable = 0;

            public /* synthetic */ Failure(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Failure() {
                super(null);
            }
        }

        /* compiled from: SliceHolder.kt */
        @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/flights/search/params/SliceStatusCounts$Result$GenericFailure;", "Lcom/expedia/flights/search/params/SliceStatusCounts$Result$Failure;", "count", "", "<init>", "(I)V", "getCount", "()I", "setCount", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class GenericFailure extends Failure {
            public static final int $stable = 8;
            private int count;

            public GenericFailure() {
                this(0, 1, null);
            }

            public static /* synthetic */ GenericFailure copy$default(GenericFailure genericFailure, int i14, int i15, Object obj) {
                if ((i15 & 1) != 0) {
                    i14 = genericFailure.count;
                }
                return genericFailure.copy(i14);
            }

            /* renamed from: component1, reason: from getter */
            public final int getCount() {
                return this.count;
            }

            @NotNull
            public final GenericFailure copy(int count) {
                return new GenericFailure(count);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof GenericFailure) && this.count == ((GenericFailure) other).count;
            }

            @Override // com.expedia.flights.search.params.SliceStatusCounts.Result
            public int getCount() {
                return this.count;
            }

            public int hashCode() {
                return Integer.hashCode(this.count);
            }

            @Override // com.expedia.flights.search.params.SliceStatusCounts.Result
            public void setCount(int i14) {
                this.count = i14;
            }

            @NotNull
            public String toString() {
                return "GenericFailure(count=" + this.count + ")";
            }

            public GenericFailure(int i14) {
                super(null);
                this.count = i14;
            }

            public /* synthetic */ GenericFailure(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
                this((i15 & 1) != 0 ? 0 : i14);
            }
        }

        /* compiled from: SliceHolder.kt */
        @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/flights/search/params/SliceStatusCounts$Result$GenericResponse;", "Lcom/expedia/flights/search/params/SliceStatusCounts$Result;", "count", "", "<init>", "(I)V", "getCount", "()I", "setCount", "component1", "copy", "equals", "", "other", "", "hashCode", "toString", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class GenericResponse extends Result {
            public static final int $stable = 8;
            private int count;

            public GenericResponse() {
                this(0, 1, null);
            }

            public static /* synthetic */ GenericResponse copy$default(GenericResponse genericResponse, int i14, int i15, Object obj) {
                if ((i15 & 1) != 0) {
                    i14 = genericResponse.count;
                }
                return genericResponse.copy(i14);
            }

            /* renamed from: component1, reason: from getter */
            public final int getCount() {
                return this.count;
            }

            @NotNull
            public final GenericResponse copy(int count) {
                return new GenericResponse(count);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof GenericResponse) && this.count == ((GenericResponse) other).count;
            }

            @Override // com.expedia.flights.search.params.SliceStatusCounts.Result
            public int getCount() {
                return this.count;
            }

            public int hashCode() {
                return Integer.hashCode(this.count);
            }

            @Override // com.expedia.flights.search.params.SliceStatusCounts.Result
            public void setCount(int i14) {
                this.count = i14;
            }

            @NotNull
            public String toString() {
                return "GenericResponse(count=" + this.count + ")";
            }

            public GenericResponse(int i14) {
                super(null);
                this.count = i14;
            }

            public /* synthetic */ GenericResponse(int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
                this((i15 & 1) != 0 ? 0 : i14);
            }
        }

        /* compiled from: SliceHolder.kt */
        @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/flights/search/params/SliceStatusCounts$Result$Success;", "Lcom/expedia/flights/search/params/SliceStatusCounts$Result;", "<init>", "()V", "Lcom/expedia/flights/search/params/SliceStatusCounts$Result$BusinessFailure;", "Lcom/expedia/flights/search/params/SliceStatusCounts$Result$BusinessSuccess;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static abstract class Success extends Result {
            public static final int $stable = 0;

            public /* synthetic */ Success(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Success() {
                super(null);
            }
        }

        public /* synthetic */ Result(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public abstract int getCount();

        public abstract void setCount(int i14);

        private Result() {
        }
    }

    public SliceStatusCounts() {
        int i14 = 0;
        int i15 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.businessSuccess = new Result.BusinessSuccess(i14, i15, defaultConstructorMarker);
        this.businessFailure = new Result.BusinessFailure(i14, i15, defaultConstructorMarker);
        this.genericFailure = new Result.GenericFailure(i14, i15, defaultConstructorMarker);
        this.genericResponse = new Result.GenericResponse(i14, i15, defaultConstructorMarker);
    }

    @NotNull
    public final Result.BusinessFailure getBusinessFailure() {
        return this.businessFailure;
    }

    @NotNull
    public final Result.BusinessSuccess getBusinessSuccess() {
        return this.businessSuccess;
    }

    @NotNull
    public final Result.GenericFailure getGenericFailure() {
        return this.genericFailure;
    }

    @NotNull
    public final Result.GenericResponse getGenericResponse() {
        return this.genericResponse;
    }
}
