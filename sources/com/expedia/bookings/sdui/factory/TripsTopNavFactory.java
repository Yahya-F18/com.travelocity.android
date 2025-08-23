package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.data.sdui.trips.SDUITripsViewHeader;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import x43.InterfaceViewOnClickListenerC81572k;

/* compiled from: TripsTopNavFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsTopNavFactory;", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;", "headerView", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "fallbackNavIcon", "Lx43/k;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewHeader;Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;)Lx43/k;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsTopNavFactory {
    @NotNull
    InterfaceViewOnClickListenerC81572k create(SDUITripsViewHeader headerView, DrawableResource.ResIdHolder fallbackNavIcon);
}
