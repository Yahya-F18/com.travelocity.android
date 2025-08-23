package com.expedia.flights.rateDetails.bag;

import androidx.fragment.app.Fragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightBagSelectionComponent.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/bag/FlightBagSelectionComponent;", "", "inject", "", "flightsBagSelectionFragment", "Lcom/expedia/flights/rateDetails/bag/FlightsBagsSelectionFragment;", "Factory", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface FlightBagSelectionComponent {

    /* compiled from: FlightBagSelectionComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/flights/rateDetails/bag/FlightBagSelectionComponent$Factory;", "", "create", "Lcom/expedia/flights/rateDetails/bag/FlightBagSelectionComponent;", "fragment", "Landroidx/fragment/app/Fragment;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Factory {
        @NotNull
        FlightBagSelectionComponent create(@NotNull Fragment fragment);
    }

    void inject(@NotNull FlightsBagsSelectionFragment flightsBagSelectionFragment);
}
