package com.expedia.bookings.data.flights;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: RichContentFlightOfferDetail.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RichContentFlightOfferDetail;", "", "<init>", "()V", "flightOfferList", "", "Lcom/expedia/bookings/data/flights/RichContentFlightOfferDetail$RichContentFlightOffer;", "getFlightOfferList", "()Ljava/util/List;", "setFlightOfferList", "(Ljava/util/List;)V", "RichContentFlightOffer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RichContentFlightOfferDetail {

    @InterfaceC55851c("od")
    @NotNull
    private List<RichContentFlightOffer> flightOfferList = C41063f.m123527n();

    /* compiled from: RichContentFlightOfferDetail.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RichContentFlightOfferDetail$RichContentFlightOffer;", "", "<init>", "()V", "naturalKey", "", "getNaturalKey", "()Ljava/lang/String;", "setNaturalKey", "(Ljava/lang/String;)V", "flightLegDetail", "Lcom/expedia/bookings/data/flights/RichContentFlightLegDetail;", "getFlightLegDetail", "()Lcom/expedia/bookings/data/flights/RichContentFlightLegDetail;", "setFlightLegDetail", "(Lcom/expedia/bookings/data/flights/RichContentFlightLegDetail;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RichContentFlightOffer {

        @InterfaceC55851c("legList")
        private RichContentFlightLegDetail flightLegDetail;

        @InterfaceC55851c("id")
        @NotNull
        private String naturalKey = "";

        public final RichContentFlightLegDetail getFlightLegDetail() {
            return this.flightLegDetail;
        }

        @NotNull
        public final String getNaturalKey() {
            return this.naturalKey;
        }

        public final void setFlightLegDetail(RichContentFlightLegDetail richContentFlightLegDetail) {
            this.flightLegDetail = richContentFlightLegDetail;
        }

        public final void setNaturalKey(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.naturalKey = str;
        }
    }

    @NotNull
    public final List<RichContentFlightOffer> getFlightOfferList() {
        return this.flightOfferList;
    }

    public final void setFlightOfferList(@NotNull List<RichContentFlightOffer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.flightOfferList = list;
    }
}
