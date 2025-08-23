package com.expedia.bookings.dagger;

import com.expedia.bookings.dagger.ItinConfirmationScreenComponent;
import com.expedia.bookings.dagger.ItinScreenComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinComponentFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/dagger/ItinComponentFactory;", "", "tripComponent", "Lcom/expedia/bookings/dagger/TripComponent;", "<init>", "(Lcom/expedia/bookings/dagger/TripComponent;)V", "itinScreenComponentFactory", "Lcom/expedia/bookings/dagger/ItinScreenComponent$Factory;", "itinConfirmationScreenComponentFactory", "Lcom/expedia/bookings/dagger/ItinConfirmationScreenComponent$Factory;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ItinComponentFactory {
    public static final int $stable = 8;

    @NotNull
    private final TripComponent tripComponent;

    public ItinComponentFactory(@NotNull TripComponent tripComponent) {
        Intrinsics.checkNotNullParameter(tripComponent, "tripComponent");
        this.tripComponent = tripComponent;
    }

    @NotNull
    public final ItinConfirmationScreenComponent.Factory itinConfirmationScreenComponentFactory() {
        ItinConfirmationScreenComponent.Factory factoryItinConfirmationScreenComponent = this.tripComponent.itinConfirmationScreenComponent();
        Intrinsics.checkNotNullExpressionValue(factoryItinConfirmationScreenComponent, "itinConfirmationScreenComponent(...)");
        return factoryItinConfirmationScreenComponent;
    }

    @NotNull
    public final ItinScreenComponent.Factory itinScreenComponentFactory() {
        ItinScreenComponent.Factory factoryProvideItinScreenComponent = this.tripComponent.provideItinScreenComponent();
        Intrinsics.checkNotNullExpressionValue(factoryProvideItinScreenComponent, "provideItinScreenComponent(...)");
        return factoryProvideItinScreenComponent;
    }
}
