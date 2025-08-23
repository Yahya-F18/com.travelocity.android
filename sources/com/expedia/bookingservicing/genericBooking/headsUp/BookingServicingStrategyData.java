package com.expedia.bookingservicing.genericBooking.headsUp;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GenericExtensions.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookingservicing/genericBooking/headsUp/BookingServicingStrategyData;", "", CancelUrlParams.flow, "", CancelUrlParams.intent, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getFlow", "()Ljava/lang/String;", "getIntent", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class BookingServicingStrategyData {
    public static final int $stable = 0;
    private final String flow;
    private final String intent;

    public BookingServicingStrategyData(String str, String str2) {
        this.flow = str;
        this.intent = str2;
    }

    public static /* synthetic */ BookingServicingStrategyData copy$default(BookingServicingStrategyData bookingServicingStrategyData, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = bookingServicingStrategyData.flow;
        }
        if ((i14 & 2) != 0) {
            str2 = bookingServicingStrategyData.intent;
        }
        return bookingServicingStrategyData.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFlow() {
        return this.flow;
    }

    /* renamed from: component2, reason: from getter */
    public final String getIntent() {
        return this.intent;
    }

    @NotNull
    public final BookingServicingStrategyData copy(String flow, String intent) {
        return new BookingServicingStrategyData(flow, intent);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingStrategyData)) {
            return false;
        }
        BookingServicingStrategyData bookingServicingStrategyData = (BookingServicingStrategyData) other;
        return Intrinsics.m123810e(this.flow, bookingServicingStrategyData.flow) && Intrinsics.m123810e(this.intent, bookingServicingStrategyData.intent);
    }

    public final String getFlow() {
        return this.flow;
    }

    public final String getIntent() {
        return this.intent;
    }

    public int hashCode() {
        String str = this.flow;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.intent;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "BookingServicingStrategyData(flow=" + this.flow + ", intent=" + this.intent + ")";
    }
}
