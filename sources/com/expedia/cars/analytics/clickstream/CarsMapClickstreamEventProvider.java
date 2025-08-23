package com.expedia.cars.analytics.clickstream;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.cars.analytics.clickstream.CarsTrackingEvent;
import com.p063eg.clickstream.Event;
import i11.Experience;
import i11.GetDirectionsSelected;
import i11.MapObj;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zf1.ViewInMapPresented;

/* compiled from: CarsMapClickstreamEventProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/cars/analytics/clickstream/CarsMapClickstreamEventProvider;", "", "<init>", "()V", "getTrackingEvent", "Lcom/eg/clickstream/Event;", "event", "Lcom/expedia/cars/analytics/clickstream/CarsTrackingEvent;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsMapClickstreamEventProvider {
    public static final int $stable = 0;

    @NotNull
    public static final CarsMapClickstreamEventProvider INSTANCE = new CarsMapClickstreamEventProvider();

    private CarsMapClickstreamEventProvider() {
    }

    @NotNull
    public final Event getTrackingEvent(@NotNull CarsTrackingEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof CarsTrackingEvent.GetDirectionSelected) {
            CarsTrackingEvent.GetDirectionSelected getDirectionSelected = (CarsTrackingEvent.GetDirectionSelected) event;
            return new GetDirectionsSelected(new i11.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new Experience(getDirectionSelected.getPageName(), getDirectionSelected.getPageNameDetailed(), getDirectionSelected.getGetDirectionsSelectedPageProductLine()), new MapObj(getDirectionSelected.getMapProvider()));
        }
        if (!(event instanceof CarsTrackingEvent.ViewInMapPresented)) {
            throw new NoWhenBranchMatchedException();
        }
        CarsTrackingEvent.ViewInMapPresented viewInMapPresented = (CarsTrackingEvent.ViewInMapPresented) event;
        return new ViewInMapPresented(new zf1.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new zf1.Experience(viewInMapPresented.getPageName(), viewInMapPresented.getPageNameDetailed(), viewInMapPresented.getViewInMapPageProductLine()));
    }
}
