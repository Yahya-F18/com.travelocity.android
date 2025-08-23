package com.expedia.bookings.data.flights;

import com.expedia.bookings.data.BaseApiResponse;
import com.expedia.bookings.data.flights.FlightTripDetails;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightSearchResponse.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\nR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/FlightSearchResponse;", "Lcom/expedia/bookings/data/BaseApiResponse;", "<init>", "()V", "legs", "", "Lcom/expedia/bookings/data/flights/FlightLeg;", "getLegs", "()Ljava/util/List;", "setLegs", "(Ljava/util/List;)V", "offers", "Lcom/expedia/bookings/data/flights/FlightTripDetails$FlightOffer;", "getOffers", "setOffers", "obFeesDetails", "", "getObFeesDetails", "()Ljava/lang/String;", "setObFeesDetails", "(Ljava/lang/String;)V", "hasSubPub", "", "getHasSubPub", "()Z", "setHasSubPub", "(Z)V", "mayChargePaymentFees", "getMayChargePaymentFees", "setMayChargePaymentFees", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FlightSearchResponse extends BaseApiResponse {
    private boolean hasSubPub;
    private boolean mayChargePaymentFees;
    public String obFeesDetails;

    @NotNull
    private List<? extends FlightLeg> legs = C41063f.m123527n();

    @NotNull
    private List<? extends FlightTripDetails.FlightOffer> offers = C41063f.m123527n();

    public final boolean getHasSubPub() {
        return this.hasSubPub;
    }

    @NotNull
    public final List<FlightLeg> getLegs() {
        return this.legs;
    }

    public final boolean getMayChargePaymentFees() {
        return this.mayChargePaymentFees;
    }

    @NotNull
    public final String getObFeesDetails() {
        String str = this.obFeesDetails;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("obFeesDetails");
        return null;
    }

    @NotNull
    public final List<FlightTripDetails.FlightOffer> getOffers() {
        return this.offers;
    }

    public final void setHasSubPub(boolean z14) {
        this.hasSubPub = z14;
    }

    public final void setLegs(@NotNull List<? extends FlightLeg> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.legs = list;
    }

    public final void setMayChargePaymentFees(boolean z14) {
        this.mayChargePaymentFees = z14;
    }

    public final void setObFeesDetails(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.obFeesDetails = str;
    }

    public final void setOffers(@NotNull List<? extends FlightTripDetails.FlightOffer> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.offers = list;
    }
}
