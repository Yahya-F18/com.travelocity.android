package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expedia.bookings.sdui.EGClickListener;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGClickListenerFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/EGClickListenerFactory;", "", "create", "Lcom/expedia/bookings/sdui/EGClickListener;", "action", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EGClickListenerFactory {
    @NotNull
    EGClickListener create(SDUITripsAction action);
}
