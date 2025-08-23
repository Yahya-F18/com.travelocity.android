package com.expedia.bookings.data.flights;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: RichContentFlightLegDetail.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RichContentFlightLegDetail;", "", "<init>", "()V", "flightLegList", "", "Lcom/expedia/bookings/data/flights/RichContentFlightLegDetail$RichContentFlightLeg;", "getFlightLegList", "()Ljava/util/List;", "setFlightLegList", "(Ljava/util/List;)V", "RichContentFlightLeg", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RichContentFlightLegDetail {

    @InterfaceC55851c("leg")
    @NotNull
    private List<RichContentFlightLeg> flightLegList = C41063f.m123527n();

    /* compiled from: RichContentFlightLegDetail.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RichContentFlightLegDetail$RichContentFlightLeg;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "flightSegmentDetail", "Lcom/expedia/bookings/data/flights/RichContentFlightSegmentDetail;", "getFlightSegmentDetail", "()Lcom/expedia/bookings/data/flights/RichContentFlightSegmentDetail;", "setFlightSegmentDetail", "(Lcom/expedia/bookings/data/flights/RichContentFlightSegmentDetail;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RichContentFlightLeg {

        @InterfaceC55851c("segmentList")
        private RichContentFlightSegmentDetail flightSegmentDetail;

        @NotNull
        private String id = "";

        public final RichContentFlightSegmentDetail getFlightSegmentDetail() {
            return this.flightSegmentDetail;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public final void setFlightSegmentDetail(RichContentFlightSegmentDetail richContentFlightSegmentDetail) {
            this.flightSegmentDetail = richContentFlightSegmentDetail;
        }

        public final void setId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.id = str;
        }
    }

    @NotNull
    public final List<RichContentFlightLeg> getFlightLegList() {
        return this.flightLegList;
    }

    public final void setFlightLegList(@NotNull List<RichContentFlightLeg> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.flightLegList = list;
    }
}
