package com.expedia.flights.details;

import com.expedia.flights.pricedrop.data.PdrpSelectedState;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;

/* compiled from: FlightsDetailsManager.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/flights/details/FlightsDetailsManager;", "", "", "selectedFare", "Lvt3/a;", "Lcom/expedia/flights/pricedrop/data/PdrpSelectedState;", "priceDropProtectionSubject", "", "shouldFireCallForNextLeg", "(ILvt3/a;)Z", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightsDetailsManager {
    boolean shouldFireCallForNextLeg(int selectedFare, @NotNull C78331a<PdrpSelectedState> priceDropProtectionSubject);
}
