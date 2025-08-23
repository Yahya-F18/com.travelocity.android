package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p775yg.C85341a;

/* compiled from: SDUITripsNestedButtonFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsNestedButtonFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsNestedButtonFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionFactory;", "actionFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionFactory;)V", "Lyg/a;", "button", "Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "create", "(Lyg/a;)Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsNestedButtonFactoryImpl implements SDUITripsNestedButtonFactory {

    @NotNull
    private final SDUITripsActionFactory actionFactory;

    public SDUITripsNestedButtonFactoryImpl(@NotNull SDUITripsActionFactory actionFactory) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        this.actionFactory = actionFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsNestedButtonFactory
    @NotNull
    public SDUIButton create(@NotNull C85341a button) {
        Intrinsics.checkNotNullParameter(button, "button");
        throw null;
    }
}
