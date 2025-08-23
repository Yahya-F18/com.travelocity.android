package com.expedia.bookings.data.flights;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: RichContentDetail.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RichContentDetail;", "", "<init>", "()V", "richInfoList", "", "Lcom/expedia/bookings/data/flights/RichContentDetail$RichContentInfo;", "getRichInfoList", "()Ljava/util/List;", "setRichInfoList", "(Ljava/util/List;)V", "RichContentInfo", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RichContentDetail {

    @InterfaceC55851c("richInfo")
    @NotNull
    private List<RichContentInfo> richInfoList = C41063f.m123527n();

    /* compiled from: RichContentDetail.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RichContentDetail$RichContentInfo;", "", "<init>", "()V", "id", "", "getId", "()Ljava/lang/String;", "flightSearch", "Lcom/expedia/bookings/data/flights/RichContentFlightSearch;", "getFlightSearch", "()Lcom/expedia/bookings/data/flights/RichContentFlightSearch;", "setFlightSearch", "(Lcom/expedia/bookings/data/flights/RichContentFlightSearch;)V", "flightOfferDetail", "Lcom/expedia/bookings/data/flights/RichContentFlightOfferDetail;", "getFlightOfferDetail", "()Lcom/expedia/bookings/data/flights/RichContentFlightOfferDetail;", "setFlightOfferDetail", "(Lcom/expedia/bookings/data/flights/RichContentFlightOfferDetail;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class RichContentInfo {

        @InterfaceC55851c("odlist")
        private RichContentFlightOfferDetail flightOfferDetail;

        @InterfaceC55851c("searchContext")
        private RichContentFlightSearch flightSearch;

        @NotNull
        private final String id = "1";

        public final RichContentFlightOfferDetail getFlightOfferDetail() {
            return this.flightOfferDetail;
        }

        public final RichContentFlightSearch getFlightSearch() {
            return this.flightSearch;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public final void setFlightOfferDetail(RichContentFlightOfferDetail richContentFlightOfferDetail) {
            this.flightOfferDetail = richContentFlightOfferDetail;
        }

        public final void setFlightSearch(RichContentFlightSearch richContentFlightSearch) {
            this.flightSearch = richContentFlightSearch;
        }
    }

    @NotNull
    public final List<RichContentInfo> getRichInfoList() {
        return this.richInfoList;
    }

    public final void setRichInfoList(@NotNull List<RichContentInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.richInfoList = list;
    }
}
