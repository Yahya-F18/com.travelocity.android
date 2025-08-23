package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUITripsSideEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsChangeSaveItemState;
import s30.TripsSideEffectAction;
import s30.TripsView;

/* compiled from: SDUITripsSideEffectFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewSideEffectFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewSideEffectFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectActionFactory;", "sduiTripsActionFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectActionFactory;)V", "Ls30/ip$i;", "tripsSideEffect", "Lcom/expedia/bookings/data/sdui/SDUITripsSideEffect;", "create", "(Ls30/ip$i;)Lcom/expedia/bookings/data/sdui/SDUITripsSideEffect;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSideEffectActionFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsViewSideEffectFactoryImpl implements SDUITripsViewSideEffectFactory {

    @NotNull
    private final SDUITripsSideEffectActionFactory sduiTripsActionFactory;

    public SDUITripsViewSideEffectFactoryImpl(@NotNull SDUITripsSideEffectActionFactory sduiTripsActionFactory) {
        Intrinsics.checkNotNullParameter(sduiTripsActionFactory, "sduiTripsActionFactory");
        this.sduiTripsActionFactory = sduiTripsActionFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsViewSideEffectFactory
    @NotNull
    public SDUITripsSideEffect create(@NotNull TripsView.TripsSideEffect tripsSideEffect) {
        Intrinsics.checkNotNullParameter(tripsSideEffect, "tripsSideEffect");
        TripsSideEffectAction tripsSideEffectAction = tripsSideEffect.getTripsSideEffectAction();
        SDUITripsSideEffectsAction sDUITripsSideEffectsActionCreate = tripsSideEffectAction != null ? this.sduiTripsActionFactory.create(tripsSideEffectAction) : null;
        TripsChangeSaveItemState tripsChangeSaveItemState = tripsSideEffect.getTripsChangeSaveItemState();
        return new SDUITripsSideEffect(null, sDUITripsSideEffectsActionCreate, tripsChangeSaveItemState != null ? SDUITripsSideEffectExtensionsKt.toSDUISideEffect(tripsChangeSaveItemState) : null);
    }
}
