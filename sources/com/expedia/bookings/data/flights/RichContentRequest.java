package com.expedia.bookings.data.flights;

import kotlin.Metadata;
import np3.InterfaceC55851c;

/* compiled from: RichContentRequest.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/RichContentRequest;", "", "<init>", "()V", "requestInfo", "Lcom/expedia/bookings/data/flights/RichContentRequestInfo;", "getRequestInfo", "()Lcom/expedia/bookings/data/flights/RichContentRequestInfo;", "setRequestInfo", "(Lcom/expedia/bookings/data/flights/RichContentRequestInfo;)V", "richInfoDetail", "Lcom/expedia/bookings/data/flights/RichContentDetail;", "getRichInfoDetail", "()Lcom/expedia/bookings/data/flights/RichContentDetail;", "setRichInfoDetail", "(Lcom/expedia/bookings/data/flights/RichContentDetail;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RichContentRequest {

    @InterfaceC55851c("messageInfo")
    private RichContentRequestInfo requestInfo;

    @InterfaceC55851c("richInfoList")
    private RichContentDetail richInfoDetail;

    public final RichContentRequestInfo getRequestInfo() {
        return this.requestInfo;
    }

    public final RichContentDetail getRichInfoDetail() {
        return this.richInfoDetail;
    }

    public final void setRequestInfo(RichContentRequestInfo richContentRequestInfo) {
        this.requestInfo = richContentRequestInfo;
    }

    public final void setRichInfoDetail(RichContentDetail richContentDetail) {
        this.richInfoDetail = richContentDetail;
    }
}
