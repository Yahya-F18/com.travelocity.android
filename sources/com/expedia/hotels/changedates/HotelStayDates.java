package com.expedia.hotels.changedates;

import com.expedia.bookings.utils.time.BaseJodaUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: HotelStayDates.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003J\b\u0010\b\u001a\u0004\u0018\u00010\u0003J\u0010\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0000J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÂ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/hotels/changedates/HotelStayDates;", "", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "<init>", "(Lorg/joda/time/LocalDate;Lorg/joda/time/LocalDate;)V", "getStartDate", "getEndDate", "sameHotelStayDates", "", "other", "component1", "component2", "copy", "equals", "hashCode", "", "toString", "", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class HotelStayDates {
    public static final int $stable = 8;
    private final LocalDate endDate;
    private final LocalDate startDate;

    public HotelStayDates(LocalDate localDate, LocalDate localDate2) {
        this.startDate = localDate;
        this.endDate = localDate2;
    }

    /* renamed from: component1, reason: from getter */
    private final LocalDate getStartDate() {
        return this.startDate;
    }

    /* renamed from: component2, reason: from getter */
    private final LocalDate getEndDate() {
        return this.endDate;
    }

    public static /* synthetic */ HotelStayDates copy$default(HotelStayDates hotelStayDates, LocalDate localDate, LocalDate localDate2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            localDate = hotelStayDates.startDate;
        }
        if ((i14 & 2) != 0) {
            localDate2 = hotelStayDates.endDate;
        }
        return hotelStayDates.copy(localDate, localDate2);
    }

    @NotNull
    public final HotelStayDates copy(LocalDate startDate, LocalDate endDate) {
        return new HotelStayDates(startDate, endDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelStayDates)) {
            return false;
        }
        HotelStayDates hotelStayDates = (HotelStayDates) other;
        return Intrinsics.m123810e(this.startDate, hotelStayDates.startDate) && Intrinsics.m123810e(this.endDate, hotelStayDates.endDate);
    }

    public final LocalDate getEndDate() {
        LocalDate localDate = this.startDate;
        if (localDate == null) {
            return null;
        }
        LocalDate localDate2 = this.endDate;
        return localDate2 == null ? localDate.plusDays(1) : localDate2;
    }

    public final LocalDate getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        LocalDate localDate = this.startDate;
        int iHashCode = (localDate == null ? 0 : localDate.hashCode()) * 31;
        LocalDate localDate2 = this.endDate;
        return iHashCode + (localDate2 != null ? localDate2.hashCode() : 0);
    }

    public final boolean sameHotelStayDates(HotelStayDates other) {
        return other != null && BaseJodaUtils.isEqual(getStartDate(), other.getStartDate()) && BaseJodaUtils.isEqual(getEndDate(), other.getEndDate());
    }

    @NotNull
    public String toString() {
        return "HotelStayDates(startDate=" + this.startDate + ", endDate=" + this.endDate + ")";
    }
}
