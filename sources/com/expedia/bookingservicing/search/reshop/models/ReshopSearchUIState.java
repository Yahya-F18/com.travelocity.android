package com.expedia.bookingservicing.search.reshop.models;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReshopSearchUIState.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookingservicing/search/reshop/models/ReshopSearchUIState;", "", "<init>", "()V", "Success", "Error", "Lcom/expedia/bookingservicing/search/reshop/models/ReshopSearchUIState$Error;", "Lcom/expedia/bookingservicing/search/reshop/models/ReshopSearchUIState$Success;", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class ReshopSearchUIState {
    public static final int $stable = 0;

    /* compiled from: ReshopSearchUIState.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookingservicing/search/reshop/models/ReshopSearchUIState$Error;", "Lcom/expedia/bookingservicing/search/reshop/models/ReshopSearchUIState;", "<init>", "()V", "SortAndFilterError", "Lcom/expedia/bookingservicing/search/reshop/models/ReshopSearchUIState$Error$SortAndFilterError;", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static abstract class Error extends ReshopSearchUIState {
        public static final int $stable = 0;

        /* compiled from: ReshopSearchUIState.kt */
        @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookingservicing/search/reshop/models/ReshopSearchUIState$Error$SortAndFilterError;", "Lcom/expedia/bookingservicing/search/reshop/models/ReshopSearchUIState$Error;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class SortAndFilterError extends Error {
            public static final int $stable = 0;

            @NotNull
            public static final SortAndFilterError INSTANCE = new SortAndFilterError();

            private SortAndFilterError() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof SortAndFilterError);
            }

            public int hashCode() {
                return -911677642;
            }

            @NotNull
            public String toString() {
                return "SortAndFilterError";
            }
        }

        public /* synthetic */ Error(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Error() {
            super(null);
        }
    }

    /* compiled from: ReshopSearchUIState.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookingservicing/search/reshop/models/ReshopSearchUIState$Success;", "Lcom/expedia/bookingservicing/search/reshop/models/ReshopSearchUIState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Success extends ReshopSearchUIState {
        public static final int $stable = 0;

        @NotNull
        public static final Success INSTANCE = new Success();

        private Success() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Success);
        }

        public int hashCode() {
            return -402442806;
        }

        @NotNull
        public String toString() {
            return "Success";
        }
    }

    public /* synthetic */ ReshopSearchUIState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private ReshopSearchUIState() {
    }
}
