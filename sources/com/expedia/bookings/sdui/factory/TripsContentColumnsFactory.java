package com.expedia.bookings.sdui.factory;

import com.expedia.bookings.data.sdui.trips.SDUITripsContent;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsContentColumnsFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J!\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsContentColumnsFactory;", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentColumns;", LayoutGridElement.JSON_PROPERTY_COLUMNS, "", "Lj23/d;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsContent$TripsContentColumns;)Ljava/util/List;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface TripsContentColumnsFactory {
    @NotNull
    List<AbstractC36062d<?>> create(@NotNull SDUITripsContent.TripsContentColumns columns);
}
