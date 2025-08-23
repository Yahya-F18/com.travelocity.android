package com.expedia.bookings.services.urgency;

import com.expedia.bookings.data.flights.BaggageInfoResponse;
import com.expedia.cars.utils.Navigation;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: BaggageInfoServiceSource.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001Jm\u0010\f\u001a\u00020\u000b2N\u0010\u0007\u001aJ\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u00050\u0002j$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`\u0005`\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\f\u0010\rR\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u000b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/services/urgency/BaggageInfoServiceSource;", "", "Ljava/util/ArrayList;", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "Lkotlin/collections/ArrayList;", Navigation.CAR_SEARCH_PARAMS, "Lws3/x;", "Lcom/expedia/bookings/data/flights/BaggageInfoResponse;", "observer", "Lxs3/c;", "getBaggageInfo", "(Ljava/util/ArrayList;Lws3/x;)Lxs3/c;", "getBaggageInfoSubscription", "()Lxs3/c;", "setBaggageInfoSubscription", "(Lxs3/c;)V", "baggageInfoSubscription", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface BaggageInfoServiceSource {
    @NotNull
    InterfaceC83962c getBaggageInfo(@NotNull ArrayList<HashMap<String, String>> params, @NotNull InterfaceC80856x<BaggageInfoResponse> observer);

    InterfaceC83962c getBaggageInfoSubscription();

    void setBaggageInfoSubscription(InterfaceC83962c interfaceC83962c);
}
