package com.expedia.packages.udp.data;

import com.expedia.flights.shared.FlightsConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.FlightNaturalKeyInput;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.ShoppingContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightCardInput.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J@\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0013J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013¨\u0006&"}, m122960d2 = {"Lcom/expedia/packages/udp/data/FlightCardInput;", "", "Lmd0/v21;", "flightsDetailCriteriaInput", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lmd0/py0;", "fightNaturalKeyInput", "", "sessionID", "<init>", "(Lmd0/v21;Lmd0/db3;Lmd0/py0;Ljava/lang/String;)V", "component1", "()Lmd0/v21;", "component2", "()Lmd0/db3;", "component3", "()Lmd0/py0;", "component4", "()Ljava/lang/String;", "copy", "(Lmd0/v21;Lmd0/db3;Lmd0/py0;Ljava/lang/String;)Lcom/expedia/packages/udp/data/FlightCardInput;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/v21;", "getFlightsDetailCriteriaInput", "Lmd0/db3;", "getShoppingContext", "Lmd0/py0;", "getFightNaturalKeyInput", "Ljava/lang/String;", "getSessionID", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class FlightCardInput {
    public static final int $stable = 8;
    private final FlightNaturalKeyInput fightNaturalKeyInput;
    private final FlightsDetailComponentsCriteriaInput flightsDetailCriteriaInput;
    private final String sessionID;
    private final ShoppingContextInput shoppingContext;

    public FlightCardInput() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ FlightCardInput copy$default(FlightCardInput flightCardInput, FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput, ShoppingContextInput shoppingContextInput, FlightNaturalKeyInput flightNaturalKeyInput, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            flightsDetailComponentsCriteriaInput = flightCardInput.flightsDetailCriteriaInput;
        }
        if ((i14 & 2) != 0) {
            shoppingContextInput = flightCardInput.shoppingContext;
        }
        if ((i14 & 4) != 0) {
            flightNaturalKeyInput = flightCardInput.fightNaturalKeyInput;
        }
        if ((i14 & 8) != 0) {
            str = flightCardInput.sessionID;
        }
        return flightCardInput.copy(flightsDetailComponentsCriteriaInput, shoppingContextInput, flightNaturalKeyInput, str);
    }

    /* renamed from: component1, reason: from getter */
    public final FlightsDetailComponentsCriteriaInput getFlightsDetailCriteriaInput() {
        return this.flightsDetailCriteriaInput;
    }

    /* renamed from: component2, reason: from getter */
    public final ShoppingContextInput getShoppingContext() {
        return this.shoppingContext;
    }

    /* renamed from: component3, reason: from getter */
    public final FlightNaturalKeyInput getFightNaturalKeyInput() {
        return this.fightNaturalKeyInput;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSessionID() {
        return this.sessionID;
    }

    @NotNull
    public final FlightCardInput copy(FlightsDetailComponentsCriteriaInput flightsDetailCriteriaInput, ShoppingContextInput shoppingContext, FlightNaturalKeyInput fightNaturalKeyInput, String sessionID) {
        return new FlightCardInput(flightsDetailCriteriaInput, shoppingContext, fightNaturalKeyInput, sessionID);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightCardInput)) {
            return false;
        }
        FlightCardInput flightCardInput = (FlightCardInput) other;
        return Intrinsics.m123810e(this.flightsDetailCriteriaInput, flightCardInput.flightsDetailCriteriaInput) && Intrinsics.m123810e(this.shoppingContext, flightCardInput.shoppingContext) && Intrinsics.m123810e(this.fightNaturalKeyInput, flightCardInput.fightNaturalKeyInput) && Intrinsics.m123810e(this.sessionID, flightCardInput.sessionID);
    }

    public final FlightNaturalKeyInput getFightNaturalKeyInput() {
        return this.fightNaturalKeyInput;
    }

    public final FlightsDetailComponentsCriteriaInput getFlightsDetailCriteriaInput() {
        return this.flightsDetailCriteriaInput;
    }

    public final String getSessionID() {
        return this.sessionID;
    }

    public final ShoppingContextInput getShoppingContext() {
        return this.shoppingContext;
    }

    public int hashCode() {
        FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput = this.flightsDetailCriteriaInput;
        int iHashCode = (flightsDetailComponentsCriteriaInput == null ? 0 : flightsDetailComponentsCriteriaInput.hashCode()) * 31;
        ShoppingContextInput shoppingContextInput = this.shoppingContext;
        int iHashCode2 = (iHashCode + (shoppingContextInput == null ? 0 : shoppingContextInput.hashCode())) * 31;
        FlightNaturalKeyInput flightNaturalKeyInput = this.fightNaturalKeyInput;
        int iHashCode3 = (iHashCode2 + (flightNaturalKeyInput == null ? 0 : flightNaturalKeyInput.hashCode())) * 31;
        String str = this.sessionID;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightCardInput(flightsDetailCriteriaInput=" + this.flightsDetailCriteriaInput + ", shoppingContext=" + this.shoppingContext + ", fightNaturalKeyInput=" + this.fightNaturalKeyInput + ", sessionID=" + this.sessionID + ")";
    }

    public FlightCardInput(FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput, ShoppingContextInput shoppingContextInput, FlightNaturalKeyInput flightNaturalKeyInput, String str) {
        this.flightsDetailCriteriaInput = flightsDetailComponentsCriteriaInput;
        this.shoppingContext = shoppingContextInput;
        this.fightNaturalKeyInput = flightNaturalKeyInput;
        this.sessionID = str;
    }

    public /* synthetic */ FlightCardInput(FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput, ShoppingContextInput shoppingContextInput, FlightNaturalKeyInput flightNaturalKeyInput, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : flightsDetailComponentsCriteriaInput, (i14 & 2) != 0 ? null : shoppingContextInput, (i14 & 4) != 0 ? null : flightNaturalKeyInput, (i14 & 8) != 0 ? null : str);
    }
}
