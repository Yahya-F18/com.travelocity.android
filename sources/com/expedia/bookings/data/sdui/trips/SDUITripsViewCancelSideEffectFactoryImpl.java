package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIToast;
import com.expedia.bookings.data.sdui.SDUITripsSideEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p775yg.TripsViewCancel;
import s30.TripsAction;
import s30.TripsToast;

/* compiled from: SDUITripsViewCancelSideEffectFactory.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewCancelSideEffectFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewCancelSideEffectFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToastFactory;", "sduiTripsToastFactory", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionFactory;", "sduiTripsActionFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsToastFactory;Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionFactory;)V", "Lyg/j0$a;", "tripsSideEffect", "Lcom/expedia/bookings/data/sdui/SDUITripsSideEffect;", "create", "(Lyg/j0$a;)Lcom/expedia/bookings/data/sdui/SDUITripsSideEffect;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsToastFactory;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsActionFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsViewCancelSideEffectFactoryImpl implements SDUITripsViewCancelSideEffectFactory {

    @NotNull
    private final SDUITripsActionFactory sduiTripsActionFactory;

    @NotNull
    private final SDUITripsToastFactory sduiTripsToastFactory;

    public SDUITripsViewCancelSideEffectFactoryImpl(@NotNull SDUITripsToastFactory sduiTripsToastFactory, @NotNull SDUITripsActionFactory sduiTripsActionFactory) {
        Intrinsics.checkNotNullParameter(sduiTripsToastFactory, "sduiTripsToastFactory");
        Intrinsics.checkNotNullParameter(sduiTripsActionFactory, "sduiTripsActionFactory");
        this.sduiTripsToastFactory = sduiTripsToastFactory;
        this.sduiTripsActionFactory = sduiTripsActionFactory;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsViewCancelSideEffectFactory
    @NotNull
    public SDUITripsSideEffect create(@NotNull TripsViewCancel.TripsSideEffect tripsSideEffect) {
        Intrinsics.checkNotNullParameter(tripsSideEffect, "tripsSideEffect");
        TripsToast tripsToast = tripsSideEffect.getTripsToast();
        SDUIToast sDUIToastCreate = tripsToast != null ? this.sduiTripsToastFactory.create(tripsToast) : null;
        TripsAction tripsAction = tripsSideEffect.getTripsAction();
        return new SDUITripsSideEffect(sDUIToastCreate, tripsAction != null ? this.sduiTripsActionFactory.create(tripsAction) : null, null);
    }
}
