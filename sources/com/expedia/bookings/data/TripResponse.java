package com.expedia.bookings.data;

import com.expedia.bookings.data.flights.ValidFormOfPayment;
import com.expedia.bookings.platformfeatures.Money;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripResponse.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0012H&J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0012H&J\b\u0010\u0014\u001a\u00020\u0012H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/data/TripResponse;", "Lcom/expedia/bookings/data/BaseApiResponse;", "<init>", "()V", "tripId", "", "getTripId", "()Ljava/lang/String;", "setTripId", "(Ljava/lang/String;)V", "validFormsOfPayment", "", "Lcom/expedia/bookings/data/flights/ValidFormOfPayment;", "getValidFormsOfPayment", "()Ljava/util/List;", "setValidFormsOfPayment", "(Ljava/util/List;)V", "tripTotalPayableIncludingFeeIfZeroPayableByPoints", "Lcom/expedia/bookings/platformfeatures/Money;", "getOldPrice", "newPrice", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class TripResponse extends BaseApiResponse {
    public String tripId;

    @NotNull
    private List<? extends ValidFormOfPayment> validFormsOfPayment = C41063f.m123527n();

    public abstract Money getOldPrice();

    @NotNull
    public final String getTripId() {
        String str = this.tripId;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("tripId");
        return null;
    }

    @NotNull
    public final List<ValidFormOfPayment> getValidFormsOfPayment() {
        return this.validFormsOfPayment;
    }

    @NotNull
    public Money newPrice() {
        return tripTotalPayableIncludingFeeIfZeroPayableByPoints();
    }

    public final void setTripId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tripId = str;
    }

    public final void setValidFormsOfPayment(@NotNull List<? extends ValidFormOfPayment> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.validFormsOfPayment = list;
    }

    @NotNull
    public abstract Money tripTotalPayableIncludingFeeIfZeroPayableByPoints();
}
