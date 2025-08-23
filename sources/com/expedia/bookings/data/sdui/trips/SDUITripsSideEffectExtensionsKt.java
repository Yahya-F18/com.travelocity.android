package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsChangeSaveItemState;

/* compiled from: SDUITripsSideEffectExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ls30/o4;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsChangeSaveItemState;", "toSDUISideEffect", "(Ls30/o4;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsChangeSaveItemState;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripsSideEffectExtensionsKt {
    @NotNull
    public static final SDUITripsChangeSaveItemState toSDUISideEffect(@NotNull TripsChangeSaveItemState tripsChangeSaveItemState) {
        Intrinsics.checkNotNullParameter(tripsChangeSaveItemState, "<this>");
        return new SDUITripsChangeSaveItemState(tripsChangeSaveItemState.getToggleState(), tripsChangeSaveItemState.getSaveItemId());
    }
}
