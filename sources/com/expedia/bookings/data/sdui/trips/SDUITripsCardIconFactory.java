package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s30.TripsIconToggleTripsIcon;
import s30.TripsImageSlimCard;

/* compiled from: SDUITripsCardIconFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0007H&¢\u0006\u0004\b\u0005\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIconFactory;", "", "Ls30/pc$c;", "cardIcon", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIcon;", "create", "(Ls30/pc$c;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIcon;", "Ls30/hc;", "(Ls30/hc;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsCardIcon;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface SDUITripsCardIconFactory {
    @NotNull
    SDUITripsCardIcon create(@NotNull TripsIconToggleTripsIcon cardIcon);

    @NotNull
    SDUITripsCardIcon create(@NotNull TripsImageSlimCard.CardIcon cardIcon);
}
