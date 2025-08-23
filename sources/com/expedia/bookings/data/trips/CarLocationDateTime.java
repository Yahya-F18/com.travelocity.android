package com.expedia.bookings.data.trips;

import com.expedia.bookings.data.SuggestionV4;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: CarSearchFormParamsFromFlightData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/data/trips/CarLocationDateTime;", "", "location", "Lcom/expedia/bookings/data/SuggestionV4;", "date", "Lorg/joda/time/LocalDate;", "time", "", "<init>", "(Lcom/expedia/bookings/data/SuggestionV4;Lorg/joda/time/LocalDate;Ljava/lang/String;)V", "getLocation", "()Lcom/expedia/bookings/data/SuggestionV4;", "getDate", "()Lorg/joda/time/LocalDate;", "getTime", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CarLocationDateTime {

    @NotNull
    private final LocalDate date;

    @NotNull
    private final SuggestionV4 location;

    @NotNull
    private final String time;

    public CarLocationDateTime(@NotNull SuggestionV4 location, @NotNull LocalDate date, @NotNull String time) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        this.location = location;
        this.date = date;
        this.time = time;
    }

    public static /* synthetic */ CarLocationDateTime copy$default(CarLocationDateTime carLocationDateTime, SuggestionV4 suggestionV4, LocalDate localDate, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            suggestionV4 = carLocationDateTime.location;
        }
        if ((i14 & 2) != 0) {
            localDate = carLocationDateTime.date;
        }
        if ((i14 & 4) != 0) {
            str = carLocationDateTime.time;
        }
        return carLocationDateTime.copy(suggestionV4, localDate, str);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SuggestionV4 getLocation() {
        return this.location;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getTime() {
        return this.time;
    }

    @NotNull
    public final CarLocationDateTime copy(@NotNull SuggestionV4 location, @NotNull LocalDate date, @NotNull String time) {
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(date, "date");
        Intrinsics.checkNotNullParameter(time, "time");
        return new CarLocationDateTime(location, date, time);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarLocationDateTime)) {
            return false;
        }
        CarLocationDateTime carLocationDateTime = (CarLocationDateTime) other;
        return Intrinsics.m123810e(this.location, carLocationDateTime.location) && Intrinsics.m123810e(this.date, carLocationDateTime.date) && Intrinsics.m123810e(this.time, carLocationDateTime.time);
    }

    @NotNull
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    public final SuggestionV4 getLocation() {
        return this.location;
    }

    @NotNull
    public final String getTime() {
        return this.time;
    }

    public int hashCode() {
        return (((this.location.hashCode() * 31) + this.date.hashCode()) * 31) + this.time.hashCode();
    }

    @NotNull
    public String toString() {
        return "CarLocationDateTime(location=" + this.location + ", date=" + this.date + ", time=" + this.time + ")";
    }
}
