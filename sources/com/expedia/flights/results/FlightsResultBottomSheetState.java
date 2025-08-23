package com.expedia.flights.results;

import es.FlightsSheetTypeFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsResultBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/flights/results/FlightsResultBottomSheetState;", "", "<init>", "()V", "ShowSheet", "HideSheet", "Lcom/expedia/flights/results/FlightsResultBottomSheetState$HideSheet;", "Lcom/expedia/flights/results/FlightsResultBottomSheetState$ShowSheet;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class FlightsResultBottomSheetState {
    public static final int $stable = 0;

    /* compiled from: FlightsResultBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/flights/results/FlightsResultBottomSheetState$HideSheet;", "Lcom/expedia/flights/results/FlightsResultBottomSheetState;", "<init>", "()V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class HideSheet extends FlightsResultBottomSheetState {
        public static final int $stable = 0;

        @NotNull
        public static final HideSheet INSTANCE = new HideSheet();

        private HideSheet() {
            super(null);
        }
    }

    /* compiled from: FlightsResultBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0007¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/flights/results/FlightsResultBottomSheetState$ShowSheet;", "Lcom/expedia/flights/results/FlightsResultBottomSheetState;", "Les/l;", "data", "<init>", "(Les/l;)V", "component1", "()Les/l;", "copy", "(Les/l;)Lcom/expedia/flights/results/FlightsResultBottomSheetState$ShowSheet;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Les/l;", "getData", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class ShowSheet extends FlightsResultBottomSheetState {
        public static final int $stable = 8;

        @NotNull
        private final FlightsSheetTypeFragment data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowSheet(@NotNull FlightsSheetTypeFragment data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        public static /* synthetic */ ShowSheet copy$default(ShowSheet showSheet, FlightsSheetTypeFragment flightsSheetTypeFragment, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                flightsSheetTypeFragment = showSheet.data;
            }
            return showSheet.copy(flightsSheetTypeFragment);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final FlightsSheetTypeFragment getData() {
            return this.data;
        }

        @NotNull
        public final ShowSheet copy(@NotNull FlightsSheetTypeFragment data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return new ShowSheet(data);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShowSheet) && Intrinsics.m123810e(this.data, ((ShowSheet) other).data);
        }

        @NotNull
        public final FlightsSheetTypeFragment getData() {
            return this.data;
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShowSheet(data=" + this.data + ")";
        }
    }

    public /* synthetic */ FlightsResultBottomSheetState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private FlightsResultBottomSheetState() {
    }
}
