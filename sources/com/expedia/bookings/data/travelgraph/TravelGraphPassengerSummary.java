package com.expedia.bookings.data.travelgraph;

import java.util.List;
import kotlin.Metadata;

/* compiled from: TravelGraphFlightSearchInfo.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0011\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u0016R\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/data/travelgraph/TravelGraphPassengerSummary;", "", "<init>", "()V", "agesOfChildren", "", "", "getAgesOfChildren", "()Ljava/util/List;", "setAgesOfChildren", "(Ljava/util/List;)V", "infantInLap", "", "getInfantInLap", "()Ljava/lang/Boolean;", "setInfantInLap", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "numberOfAdults", "getNumberOfAdults", "()Ljava/lang/Integer;", "setNumberOfAdults", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "numberOfInfantsInLap", "getNumberOfInfantsInLap", "setNumberOfInfantsInLap", "numberOfInfantsInSeat", "getNumberOfInfantsInSeat", "setNumberOfInfantsInSeat", "numberOfSeniors", "getNumberOfSeniors", "setNumberOfSeniors", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TravelGraphPassengerSummary {
    private List<Integer> agesOfChildren;
    private Boolean infantInLap;
    private Integer numberOfAdults;
    private Integer numberOfInfantsInLap;
    private Integer numberOfInfantsInSeat;
    private Integer numberOfSeniors;

    public final List<Integer> getAgesOfChildren() {
        return this.agesOfChildren;
    }

    public final Boolean getInfantInLap() {
        return this.infantInLap;
    }

    public final Integer getNumberOfAdults() {
        return this.numberOfAdults;
    }

    public final Integer getNumberOfInfantsInLap() {
        return this.numberOfInfantsInLap;
    }

    public final Integer getNumberOfInfantsInSeat() {
        return this.numberOfInfantsInSeat;
    }

    public final Integer getNumberOfSeniors() {
        return this.numberOfSeniors;
    }

    public final void setAgesOfChildren(List<Integer> list) {
        this.agesOfChildren = list;
    }

    public final void setInfantInLap(Boolean bool) {
        this.infantInLap = bool;
    }

    public final void setNumberOfAdults(Integer num) {
        this.numberOfAdults = num;
    }

    public final void setNumberOfInfantsInLap(Integer num) {
        this.numberOfInfantsInLap = num;
    }

    public final void setNumberOfInfantsInSeat(Integer num) {
        this.numberOfInfantsInSeat = num;
    }

    public final void setNumberOfSeniors(Integer num) {
        this.numberOfSeniors = num;
    }
}
