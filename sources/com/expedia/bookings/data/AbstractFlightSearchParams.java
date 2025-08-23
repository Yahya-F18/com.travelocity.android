package com.expedia.bookings.data;

import com.expedia.bookings.data.BaseSearchParams;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: AbstractFlightSearchParams.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b&\u0018\u00002\u00020\u0001:\u0001\u0015BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0014\u001a\u0004\u0018\u00010\nR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/data/AbstractFlightSearchParams;", "Lcom/expedia/bookings/data/BaseSearchParams;", "origin", "Lcom/expedia/bookings/data/SuggestionV4;", "destination", "adults", "", "children", "", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "infantSeatingInLap", "", "<init>", "(Lcom/expedia/bookings/data/SuggestionV4;Lcom/expedia/bookings/data/SuggestionV4;ILjava/util/List;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;Z)V", "getInfantSeatingInLap", "()Z", "setInfantSeatingInLap", "(Z)V", "getEndOfTripDate", "Builder", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class AbstractFlightSearchParams extends BaseSearchParams {
    private boolean infantSeatingInLap;

    /* compiled from: AbstractFlightSearchParams.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\bR\u001a\u0010\u0007\u001a\u00020\bX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/data/AbstractFlightSearchParams$Builder;", "Lcom/expedia/bookings/data/BaseSearchParams$Builder;", "maxStay", "", "maxStartRange", "<init>", "(II)V", "infantSeatingInLap", "", "getInfantSeatingInLap", "()Z", "setInfantSeatingInLap", "(Z)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static abstract class Builder extends BaseSearchParams.Builder {
        private boolean infantSeatingInLap;

        public Builder(int i14, int i15) {
            super(i14, i15);
            this.infantSeatingInLap = true;
        }

        public final boolean getInfantSeatingInLap() {
            return this.infantSeatingInLap;
        }

        @NotNull
        public final BaseSearchParams.Builder infantSeatingInLap(boolean infantSeatingInLap) {
            this.infantSeatingInLap = infantSeatingInLap;
            return this;
        }

        public final void setInfantSeatingInLap(boolean z14) {
            this.infantSeatingInLap = z14;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractFlightSearchParams(SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, int i14, @NotNull List<Integer> children, @NotNull LocalDate startDate, LocalDate localDate, boolean z14) {
        super(suggestionV4, suggestionV42, i14, children, startDate, localDate);
        Intrinsics.checkNotNullParameter(children, "children");
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        this.infantSeatingInLap = z14;
    }

    public final LocalDate getEndOfTripDate() {
        LocalDate endDate = getEndDate();
        return endDate == null ? getStartDate() : endDate;
    }

    public final boolean getInfantSeatingInLap() {
        return this.infantSeatingInLap;
    }

    public final void setInfantSeatingInLap(boolean z14) {
        this.infantSeatingInLap = z14;
    }
}
