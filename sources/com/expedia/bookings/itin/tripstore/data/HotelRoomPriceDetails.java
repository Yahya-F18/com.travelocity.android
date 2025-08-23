package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinHotel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0015B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/HotelRoomPriceDetails;", "", "amountFormatted", "", "localizedDay", "Lcom/expedia/bookings/itin/tripstore/data/HotelRoomPriceDetails$LocalizedDay;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/HotelRoomPriceDetails$LocalizedDay;)V", "getAmountFormatted", "()Ljava/lang/String;", "getLocalizedDay", "()Lcom/expedia/bookings/itin/tripstore/data/HotelRoomPriceDetails$LocalizedDay;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "LocalizedDay", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HotelRoomPriceDetails {
    private final String amountFormatted;
    private final LocalizedDay localizedDay;

    /* compiled from: ItinHotel.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/HotelRoomPriceDetails$LocalizedDay;", "", "localizedFullDate", "", "<init>", "(Ljava/lang/String;)V", "getLocalizedFullDate", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LocalizedDay {
        private final String localizedFullDate;

        public LocalizedDay(String str) {
            this.localizedFullDate = str;
        }

        public static /* synthetic */ LocalizedDay copy$default(LocalizedDay localizedDay, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = localizedDay.localizedFullDate;
            }
            return localizedDay.copy(str);
        }

        /* renamed from: component1, reason: from getter */
        public final String getLocalizedFullDate() {
            return this.localizedFullDate;
        }

        @NotNull
        public final LocalizedDay copy(String localizedFullDate) {
            return new LocalizedDay(localizedFullDate);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof LocalizedDay) && Intrinsics.m123810e(this.localizedFullDate, ((LocalizedDay) other).localizedFullDate);
        }

        public final String getLocalizedFullDate() {
            return this.localizedFullDate;
        }

        public int hashCode() {
            String str = this.localizedFullDate;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "LocalizedDay(localizedFullDate=" + this.localizedFullDate + ")";
        }
    }

    public HotelRoomPriceDetails(String str, LocalizedDay localizedDay) {
        this.amountFormatted = str;
        this.localizedDay = localizedDay;
    }

    public static /* synthetic */ HotelRoomPriceDetails copy$default(HotelRoomPriceDetails hotelRoomPriceDetails, String str, LocalizedDay localizedDay, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = hotelRoomPriceDetails.amountFormatted;
        }
        if ((i14 & 2) != 0) {
            localizedDay = hotelRoomPriceDetails.localizedDay;
        }
        return hotelRoomPriceDetails.copy(str, localizedDay);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAmountFormatted() {
        return this.amountFormatted;
    }

    /* renamed from: component2, reason: from getter */
    public final LocalizedDay getLocalizedDay() {
        return this.localizedDay;
    }

    @NotNull
    public final HotelRoomPriceDetails copy(String amountFormatted, LocalizedDay localizedDay) {
        return new HotelRoomPriceDetails(amountFormatted, localizedDay);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelRoomPriceDetails)) {
            return false;
        }
        HotelRoomPriceDetails hotelRoomPriceDetails = (HotelRoomPriceDetails) other;
        return Intrinsics.m123810e(this.amountFormatted, hotelRoomPriceDetails.amountFormatted) && Intrinsics.m123810e(this.localizedDay, hotelRoomPriceDetails.localizedDay);
    }

    public final String getAmountFormatted() {
        return this.amountFormatted;
    }

    public final LocalizedDay getLocalizedDay() {
        return this.localizedDay;
    }

    public int hashCode() {
        String str = this.amountFormatted;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        LocalizedDay localizedDay = this.localizedDay;
        return iHashCode + (localizedDay != null ? localizedDay.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HotelRoomPriceDetails(amountFormatted=" + this.amountFormatted + ", localizedDay=" + this.localizedDay + ")";
    }
}
