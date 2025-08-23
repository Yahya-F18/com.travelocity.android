package com.expedia.bookings.data.flights;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: RichContentFlightSegmentDetail.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RichContentFlightSegmentDetail;", "", "<init>", "()V", "flightSegmentList", "", "Lcom/expedia/bookings/data/flights/RichContentFlightSegmentDetail$RichContentFlightSegment;", "getFlightSegmentList", "()Ljava/util/List;", "setFlightSegmentList", "(Ljava/util/List;)V", "RichContentFlightSegment", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RichContentFlightSegmentDetail {

    @InterfaceC55851c("segment")
    @NotNull
    private List<RichContentFlightSegment> flightSegmentList = C41063f.m123527n();

    /* compiled from: RichContentFlightSegmentDetail.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RichContentFlightSegmentDetail$RichContentFlightSegment;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "carrierCode", "getCarrierCode", "setCarrierCode", "flightNumber", "getFlightNumber", "setFlightNumber", "bookingCode", "getBookingCode", "setBookingCode", "flightCriteria", "Lcom/expedia/bookings/data/flights/RichContentFlightSegmentCriteria;", "getFlightCriteria", "()Lcom/expedia/bookings/data/flights/RichContentFlightSegmentCriteria;", "setFlightCriteria", "(Lcom/expedia/bookings/data/flights/RichContentFlightSegmentCriteria;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RichContentFlightSegment {
        private RichContentFlightSegmentCriteria flightCriteria;

        @NotNull
        private String id = "";

        @NotNull
        private String carrierCode = "";

        @NotNull
        private String flightNumber = "";

        @NotNull
        private String bookingCode = "";

        @NotNull
        public final String getBookingCode() {
            return this.bookingCode;
        }

        @NotNull
        public final String getCarrierCode() {
            return this.carrierCode;
        }

        public final RichContentFlightSegmentCriteria getFlightCriteria() {
            return this.flightCriteria;
        }

        @NotNull
        public final String getFlightNumber() {
            return this.flightNumber;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public final void setBookingCode(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.bookingCode = str;
        }

        public final void setCarrierCode(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.carrierCode = str;
        }

        public final void setFlightCriteria(RichContentFlightSegmentCriteria richContentFlightSegmentCriteria) {
            this.flightCriteria = richContentFlightSegmentCriteria;
        }

        public final void setFlightNumber(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.flightNumber = str;
        }

        public final void setId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.id = str;
        }
    }

    @NotNull
    public final List<RichContentFlightSegment> getFlightSegmentList() {
        return this.flightSegmentList;
    }

    public final void setFlightSegmentList(@NotNull List<RichContentFlightSegment> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.flightSegmentList = list;
    }
}
