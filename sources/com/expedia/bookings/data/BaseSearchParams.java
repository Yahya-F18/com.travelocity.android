package com.expedia.bookings.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.Days;
import org.joda.time.LocalDate;

/* compiled from: BaseSearchParams.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0016\u0018\u00002\u00020\u0001:\u0001\u001eBE\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0014\u0010\u001c\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0012¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/data/BaseSearchParams;", "", "origin", "Lcom/expedia/bookings/data/SuggestionV4;", "destination", "adults", "", "children", "", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "<init>", "(Lcom/expedia/bookings/data/SuggestionV4;Lcom/expedia/bookings/data/SuggestionV4;ILjava/util/List;Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "getOrigin", "()Lcom/expedia/bookings/data/SuggestionV4;", "getDestination", "getAdults", "()I", "setAdults", "(I)V", "getChildren", "()Ljava/util/List;", "setChildren", "(Ljava/util/List;)V", "getStartDate", "()Lorg/joda/time/LocalDate;", "getEndDate", "guests", "getGuests", "Builder", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public class BaseSearchParams {
    private int adults;

    @NotNull
    private List<Integer> children;
    private final SuggestionV4 destination;
    private final LocalDate endDate;
    private final int guests;
    private final SuggestionV4 origin;
    private final LocalDate startDate;

    /* compiled from: BaseSearchParams.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010'\u001a\u00020(H&J\u0010\u0010)\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010\rJ\u0012\u0010+\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u0016J\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u0016J\u000e\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0003J\u0014\u0010!\u001a\u00020\u00002\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\"J\b\u0010-\u001a\u00020.H&J\b\u0010/\u001a\u00020(H&J\b\u00100\u001a\u00020(H\u0016J\u0006\u00101\u001a\u00020(J\u0006\u00102\u001a\u00020(J\b\u00103\u001a\u00020(H\u0016J\u0006\u00104\u001a\u00020(J\u0006\u00105\u001a\u00020(J\b\u00106\u001a\u00020(H\u0016J\b\u00107\u001a\u00020(H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\rX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\rX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0016X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u0003X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\b\"\u0004\b \u0010\nR \u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\"X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u00068"}, m122960d2 = {"Lcom/expedia/bookings/data/BaseSearchParams$Builder;", "", "maxStay", "", "maxStartRange", "<init>", "(II)V", "getMaxStay", "()I", "setMaxStay", "(I)V", "getMaxStartRange", "originLocation", "Lcom/expedia/bookings/data/SuggestionV4;", "getOriginLocation", "()Lcom/expedia/bookings/data/SuggestionV4;", "setOriginLocation", "(Lcom/expedia/bookings/data/SuggestionV4;)V", "destinationLocation", "getDestinationLocation", "setDestinationLocation", "startDate", "Lorg/joda/time/LocalDate;", "getStartDate", "()Lorg/joda/time/LocalDate;", "setStartDate", "(Lorg/joda/time/LocalDate;)V", "endDate", "getEndDate", "setEndDate", "adults", "getAdults", "setAdults", "children", "", "getChildren", "()Ljava/util/List;", "setChildren", "(Ljava/util/List;)V", "isOriginSameAsDestination", "", "origin", "city", "destination", "date", "build", "Lcom/expedia/bookings/data/BaseSearchParams;", "areRequiredParamsFilled", "hasStartAndEndDates", "hasStart", "hasEnd", "hasOriginAndDestination", "hasOriginLocation", "hasDestinationLocation", "hasValidDateDuration", "isWithinDateRange", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static abstract class Builder {
        private int adults = 1;

        @NotNull
        private List<Integer> children = C41063f.m123527n();
        private SuggestionV4 destinationLocation;
        private LocalDate endDate;
        private final int maxStartRange;
        private int maxStay;
        private SuggestionV4 originLocation;
        private LocalDate startDate;

        public Builder(int i14, int i15) {
            this.maxStay = i14;
            this.maxStartRange = i15;
        }

        @NotNull
        public final Builder adults(int adults) {
            this.adults = adults;
            return this;
        }

        public abstract boolean areRequiredParamsFilled();

        @NotNull
        public abstract BaseSearchParams build();

        @NotNull
        public final Builder children(@NotNull List<Integer> children) {
            Intrinsics.checkNotNullParameter(children, "children");
            this.children = children;
            return this;
        }

        @NotNull
        public Builder destination(SuggestionV4 city) {
            this.destinationLocation = city;
            return this;
        }

        @NotNull
        public final Builder endDate(LocalDate date) {
            this.endDate = date;
            return this;
        }

        public final int getAdults() {
            return this.adults;
        }

        @NotNull
        public final List<Integer> getChildren() {
            return this.children;
        }

        public final SuggestionV4 getDestinationLocation() {
            return this.destinationLocation;
        }

        public final LocalDate getEndDate() {
            return this.endDate;
        }

        public final int getMaxStartRange() {
            return this.maxStartRange;
        }

        public final int getMaxStay() {
            return this.maxStay;
        }

        public final SuggestionV4 getOriginLocation() {
            return this.originLocation;
        }

        public final LocalDate getStartDate() {
            return this.startDate;
        }

        public final boolean hasDestinationLocation() {
            return this.destinationLocation != null;
        }

        public final boolean hasEnd() {
            return this.endDate != null;
        }

        public boolean hasOriginAndDestination() {
            return hasOriginLocation() && hasDestinationLocation();
        }

        public final boolean hasOriginLocation() {
            return this.originLocation != null;
        }

        public final boolean hasStart() {
            return this.startDate != null;
        }

        public boolean hasStartAndEndDates() {
            return (this.startDate == null || this.endDate == null) ? false : true;
        }

        public boolean hasValidDateDuration() {
            return Days.daysBetween(this.startDate, this.endDate).getDays() <= this.maxStay;
        }

        public abstract boolean isOriginSameAsDestination();

        public boolean isWithinDateRange() {
            return Days.daysBetween(LocalDate.now(), this.endDate).getDays() <= this.maxStartRange + 1;
        }

        @NotNull
        public final Builder origin(SuggestionV4 city) {
            this.originLocation = city;
            return this;
        }

        public final void setAdults(int i14) {
            this.adults = i14;
        }

        public final void setChildren(@NotNull List<Integer> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.children = list;
        }

        public final void setDestinationLocation(SuggestionV4 suggestionV4) {
            this.destinationLocation = suggestionV4;
        }

        public final void setEndDate(LocalDate localDate) {
            this.endDate = localDate;
        }

        public final void setMaxStay(int i14) {
            this.maxStay = i14;
        }

        public final void setOriginLocation(SuggestionV4 suggestionV4) {
            this.originLocation = suggestionV4;
        }

        public final void setStartDate(LocalDate localDate) {
            this.startDate = localDate;
        }

        @NotNull
        public final Builder startDate(LocalDate date) {
            this.startDate = date;
            return this;
        }
    }

    public BaseSearchParams(SuggestionV4 suggestionV4, SuggestionV4 suggestionV42, int i14, @NotNull List<Integer> children, LocalDate localDate, LocalDate localDate2) {
        Intrinsics.checkNotNullParameter(children, "children");
        this.origin = suggestionV4;
        this.destination = suggestionV42;
        this.adults = i14;
        this.children = children;
        this.startDate = localDate;
        this.endDate = localDate2;
        this.guests = children.size() + this.adults;
    }

    public final int getAdults() {
        return this.adults;
    }

    @NotNull
    public final List<Integer> getChildren() {
        return this.children;
    }

    public final SuggestionV4 getDestination() {
        return this.destination;
    }

    public final LocalDate getEndDate() {
        return this.endDate;
    }

    public int getGuests() {
        return this.guests;
    }

    public final SuggestionV4 getOrigin() {
        return this.origin;
    }

    public final LocalDate getStartDate() {
        return this.startDate;
    }

    public final void setAdults(int i14) {
        this.adults = i14;
    }

    public final void setChildren(@NotNull List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.children = list;
    }
}
