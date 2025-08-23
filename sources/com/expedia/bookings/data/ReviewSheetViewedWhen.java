package com.expedia.bookings.data;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewSheetViewedWhen.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/ReviewSheetViewedWhen;", "", CancelUrlParams.orderNumber, "", "dateTime", "Lcom/expedia/bookings/data/DateTime;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/DateTime;)V", "getOrderNumber", "()Ljava/lang/String;", "getDateTime", "()Lcom/expedia/bookings/data/DateTime;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ReviewSheetViewedWhen {
    public static final int $stable = 8;

    @NotNull
    private final DateTime dateTime;

    @NotNull
    private final String orderNumber;

    public ReviewSheetViewedWhen(@NotNull String orderNumber, @NotNull DateTime dateTime) {
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        this.orderNumber = orderNumber;
        this.dateTime = dateTime;
    }

    public static /* synthetic */ ReviewSheetViewedWhen copy$default(ReviewSheetViewedWhen reviewSheetViewedWhen, String str, DateTime dateTime, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = reviewSheetViewedWhen.orderNumber;
        }
        if ((i14 & 2) != 0) {
            dateTime = reviewSheetViewedWhen.dateTime;
        }
        return reviewSheetViewedWhen.copy(str, dateTime);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final DateTime getDateTime() {
        return this.dateTime;
    }

    @NotNull
    public final ReviewSheetViewedWhen copy(@NotNull String orderNumber, @NotNull DateTime dateTime) {
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        return new ReviewSheetViewedWhen(orderNumber, dateTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReviewSheetViewedWhen)) {
            return false;
        }
        ReviewSheetViewedWhen reviewSheetViewedWhen = (ReviewSheetViewedWhen) other;
        return Intrinsics.m123810e(this.orderNumber, reviewSheetViewedWhen.orderNumber) && Intrinsics.m123810e(this.dateTime, reviewSheetViewedWhen.dateTime);
    }

    @NotNull
    public final DateTime getDateTime() {
        return this.dateTime;
    }

    @NotNull
    public final String getOrderNumber() {
        return this.orderNumber;
    }

    public int hashCode() {
        return (this.orderNumber.hashCode() * 31) + this.dateTime.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReviewSheetViewedWhen(orderNumber=" + this.orderNumber + ", dateTime=" + this.dateTime + ")";
    }
}
