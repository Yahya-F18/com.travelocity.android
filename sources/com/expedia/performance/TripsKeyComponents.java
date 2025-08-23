package com.expedia.performance;

import com.expedia.performance.tracker.model.KeyComponent;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41082y;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsKeyComponents.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/performance/TripsKeyComponents;", "", "<init>", "()V", "tripsListComponents", "Lcom/expedia/performance/TripsListComponents;", "getTripsListComponents", "()Lcom/expedia/performance/TripsListComponents;", "itemCancelComponents", "Lcom/expedia/performance/TripItemCancelComponents;", "getItemCancelComponents", "()Lcom/expedia/performance/TripItemCancelComponents;", "itemManageBookingComponents", "Lcom/expedia/performance/TripItemManageBookingComponents;", "getItemManageBookingComponents", "()Lcom/expedia/performance/TripItemManageBookingComponents;", "components", "", "Lcom/expedia/performance/tracker/model/KeyComponent;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TripsKeyComponents {
    public static final int $stable = 8;

    @NotNull
    private final TripsListComponents tripsListComponents = new TripsListComponents();

    @NotNull
    private final TripItemCancelComponents itemCancelComponents = new TripItemCancelComponents();

    @NotNull
    private final TripItemManageBookingComponents itemManageBookingComponents = new TripItemManageBookingComponents();

    @NotNull
    public final Set<KeyComponent> components() {
        return C41082y.m123637m(C41082y.m123637m(this.tripsListComponents.getComponents(), this.itemCancelComponents.getComponents()), this.itemManageBookingComponents.getComponents());
    }

    @NotNull
    public final TripItemCancelComponents getItemCancelComponents() {
        return this.itemCancelComponents;
    }

    @NotNull
    public final TripItemManageBookingComponents getItemManageBookingComponents() {
        return this.itemManageBookingComponents;
    }

    @NotNull
    public final TripsListComponents getTripsListComponents() {
        return this.tripsListComponents;
    }
}
