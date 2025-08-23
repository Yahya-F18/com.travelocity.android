package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinFlight.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u000bHÆ\u0003J]\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/FlightOrLegRules;", "", "additionalAirlineFees", "Lcom/expedia/bookings/itin/tripstore/data/RulesWithURL;", "cancelChangeIntroductionText", "", "refundabilityText", "completePenaltyRules", "airlineLiabilityLimitations", "currencyDisclaimer", "freeCancellationRules", "Lcom/expedia/bookings/itin/tripstore/data/FreeCancellationRules;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/RulesWithURL;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/RulesWithURL;Lcom/expedia/bookings/itin/tripstore/data/RulesWithURL;Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/FreeCancellationRules;)V", "getAdditionalAirlineFees", "()Lcom/expedia/bookings/itin/tripstore/data/RulesWithURL;", "getCancelChangeIntroductionText", "()Ljava/lang/String;", "getRefundabilityText", "getCompletePenaltyRules", "getAirlineLiabilityLimitations", "getCurrencyDisclaimer", "getFreeCancellationRules", "()Lcom/expedia/bookings/itin/tripstore/data/FreeCancellationRules;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class FlightOrLegRules {
    private final RulesWithURL additionalAirlineFees;
    private final RulesWithURL airlineLiabilityLimitations;
    private final String cancelChangeIntroductionText;
    private final RulesWithURL completePenaltyRules;
    private final String currencyDisclaimer;
    private final FreeCancellationRules freeCancellationRules;
    private final String refundabilityText;

    public FlightOrLegRules(RulesWithURL rulesWithURL, String str, String str2, RulesWithURL rulesWithURL2, RulesWithURL rulesWithURL3, String str3, FreeCancellationRules freeCancellationRules) {
        this.additionalAirlineFees = rulesWithURL;
        this.cancelChangeIntroductionText = str;
        this.refundabilityText = str2;
        this.completePenaltyRules = rulesWithURL2;
        this.airlineLiabilityLimitations = rulesWithURL3;
        this.currencyDisclaimer = str3;
        this.freeCancellationRules = freeCancellationRules;
    }

    public static /* synthetic */ FlightOrLegRules copy$default(FlightOrLegRules flightOrLegRules, RulesWithURL rulesWithURL, String str, String str2, RulesWithURL rulesWithURL2, RulesWithURL rulesWithURL3, String str3, FreeCancellationRules freeCancellationRules, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            rulesWithURL = flightOrLegRules.additionalAirlineFees;
        }
        if ((i14 & 2) != 0) {
            str = flightOrLegRules.cancelChangeIntroductionText;
        }
        if ((i14 & 4) != 0) {
            str2 = flightOrLegRules.refundabilityText;
        }
        if ((i14 & 8) != 0) {
            rulesWithURL2 = flightOrLegRules.completePenaltyRules;
        }
        if ((i14 & 16) != 0) {
            rulesWithURL3 = flightOrLegRules.airlineLiabilityLimitations;
        }
        if ((i14 & 32) != 0) {
            str3 = flightOrLegRules.currencyDisclaimer;
        }
        if ((i14 & 64) != 0) {
            freeCancellationRules = flightOrLegRules.freeCancellationRules;
        }
        String str4 = str3;
        FreeCancellationRules freeCancellationRules2 = freeCancellationRules;
        RulesWithURL rulesWithURL4 = rulesWithURL3;
        String str5 = str2;
        return flightOrLegRules.copy(rulesWithURL, str, str5, rulesWithURL2, rulesWithURL4, str4, freeCancellationRules2);
    }

    /* renamed from: component1, reason: from getter */
    public final RulesWithURL getAdditionalAirlineFees() {
        return this.additionalAirlineFees;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCancelChangeIntroductionText() {
        return this.cancelChangeIntroductionText;
    }

    /* renamed from: component3, reason: from getter */
    public final String getRefundabilityText() {
        return this.refundabilityText;
    }

    /* renamed from: component4, reason: from getter */
    public final RulesWithURL getCompletePenaltyRules() {
        return this.completePenaltyRules;
    }

    /* renamed from: component5, reason: from getter */
    public final RulesWithURL getAirlineLiabilityLimitations() {
        return this.airlineLiabilityLimitations;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCurrencyDisclaimer() {
        return this.currencyDisclaimer;
    }

    /* renamed from: component7, reason: from getter */
    public final FreeCancellationRules getFreeCancellationRules() {
        return this.freeCancellationRules;
    }

    @NotNull
    public final FlightOrLegRules copy(RulesWithURL additionalAirlineFees, String cancelChangeIntroductionText, String refundabilityText, RulesWithURL completePenaltyRules, RulesWithURL airlineLiabilityLimitations, String currencyDisclaimer, FreeCancellationRules freeCancellationRules) {
        return new FlightOrLegRules(additionalAirlineFees, cancelChangeIntroductionText, refundabilityText, completePenaltyRules, airlineLiabilityLimitations, currencyDisclaimer, freeCancellationRules);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightOrLegRules)) {
            return false;
        }
        FlightOrLegRules flightOrLegRules = (FlightOrLegRules) other;
        return Intrinsics.m123810e(this.additionalAirlineFees, flightOrLegRules.additionalAirlineFees) && Intrinsics.m123810e(this.cancelChangeIntroductionText, flightOrLegRules.cancelChangeIntroductionText) && Intrinsics.m123810e(this.refundabilityText, flightOrLegRules.refundabilityText) && Intrinsics.m123810e(this.completePenaltyRules, flightOrLegRules.completePenaltyRules) && Intrinsics.m123810e(this.airlineLiabilityLimitations, flightOrLegRules.airlineLiabilityLimitations) && Intrinsics.m123810e(this.currencyDisclaimer, flightOrLegRules.currencyDisclaimer) && Intrinsics.m123810e(this.freeCancellationRules, flightOrLegRules.freeCancellationRules);
    }

    public final RulesWithURL getAdditionalAirlineFees() {
        return this.additionalAirlineFees;
    }

    public final RulesWithURL getAirlineLiabilityLimitations() {
        return this.airlineLiabilityLimitations;
    }

    public final String getCancelChangeIntroductionText() {
        return this.cancelChangeIntroductionText;
    }

    public final RulesWithURL getCompletePenaltyRules() {
        return this.completePenaltyRules;
    }

    public final String getCurrencyDisclaimer() {
        return this.currencyDisclaimer;
    }

    public final FreeCancellationRules getFreeCancellationRules() {
        return this.freeCancellationRules;
    }

    public final String getRefundabilityText() {
        return this.refundabilityText;
    }

    public int hashCode() {
        RulesWithURL rulesWithURL = this.additionalAirlineFees;
        int iHashCode = (rulesWithURL == null ? 0 : rulesWithURL.hashCode()) * 31;
        String str = this.cancelChangeIntroductionText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.refundabilityText;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        RulesWithURL rulesWithURL2 = this.completePenaltyRules;
        int iHashCode4 = (iHashCode3 + (rulesWithURL2 == null ? 0 : rulesWithURL2.hashCode())) * 31;
        RulesWithURL rulesWithURL3 = this.airlineLiabilityLimitations;
        int iHashCode5 = (iHashCode4 + (rulesWithURL3 == null ? 0 : rulesWithURL3.hashCode())) * 31;
        String str3 = this.currencyDisclaimer;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        FreeCancellationRules freeCancellationRules = this.freeCancellationRules;
        return iHashCode6 + (freeCancellationRules != null ? freeCancellationRules.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightOrLegRules(additionalAirlineFees=" + this.additionalAirlineFees + ", cancelChangeIntroductionText=" + this.cancelChangeIntroductionText + ", refundabilityText=" + this.refundabilityText + ", completePenaltyRules=" + this.completePenaltyRules + ", airlineLiabilityLimitations=" + this.airlineLiabilityLimitations + ", currencyDisclaimer=" + this.currencyDisclaimer + ", freeCancellationRules=" + this.freeCancellationRules + ")";
    }
}
