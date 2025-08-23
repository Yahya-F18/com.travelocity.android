package com.expedia.bookings.data.sdui.trips;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import s30.TripsEmitSignal;
import s30.TripsSignal;
import s30.TripsSignalFieldIdExistingValues;
import s30.TripsSignalFieldIdValue;
import s30.TripsSignalPair;
import s30.TripsSignalValue;

/* compiled from: SDUITripsEmitSignalFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignalFactoryImpl;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignalFactory;", "<init>", "()V", "Ls30/x9;", "emitSignal", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignal;", "create", "(Ls30/x9;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignal;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUITripsEmitSignalFactoryImpl implements SDUITripsEmitSignalFactory {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsEmitSignalFactory
    public SDUITripsEmitSignal create(@NotNull TripsEmitSignal emitSignal) {
        Intrinsics.checkNotNullParameter(emitSignal, "emitSignal");
        TripsSignal tripsSignal = emitSignal.getSignal().getTripsSignal();
        SDUITripsSignalType sDUITripsSignalType = SDUITripsSignalKt.toSDUITripsSignalType(tripsSignal.getType());
        String str = null;
        Object[] objArr = 0;
        if (sDUITripsSignalType == null) {
            return null;
        }
        List<TripsEmitSignal.Value> listM212902b = emitSignal.m212902b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM212902b, 10));
        Iterator<T> it = listM212902b.iterator();
        while (it.hasNext()) {
            TripsSignalPair tripsSignalPair = ((TripsEmitSignal.Value) it.next()).getTripsSignalPair();
            TripsSignalFieldIdValue tripsSignalFieldIdValue = tripsSignalPair.getValue().getTripsSignalFieldIdValue();
            TripsSignalFieldIdExistingValues tripsSignalFieldIdExistingValues = tripsSignalPair.getValue().getTripsSignalFieldIdExistingValues();
            TripsSignalValue tripsSignalValue = tripsSignalPair.getValue().getTripsSignalValue();
            SDUITripsSignalValue sDUITripsSignalFieldIdValue = tripsSignalFieldIdValue != null ? new SDUITripsSignalFieldIdValue(tripsSignalFieldIdValue.getId(), str, 2, (DefaultConstructorMarker) (objArr == true ? 1 : 0)) : tripsSignalFieldIdExistingValues != null ? new SDUITripsSignalFieldIdExistingValues(tripsSignalFieldIdExistingValues.m211301a(), tripsSignalFieldIdExistingValues.m211302b(), (List) null, 4, (DefaultConstructorMarker) null) : tripsSignalValue != null ? new SDUITripsSignalStringValue(tripsSignalValue.getValue()) : null;
            if (sDUITripsSignalFieldIdValue == null) {
                return null;
            }
            arrayList.add(new SDUITripsSignalPair(SDUITripsEmitSignalKt.toSDUITripsSignalPairKey(tripsSignalPair.getKey()), sDUITripsSignalFieldIdValue));
        }
        return new SDUITripsEmitSignal(new SDUITripsSignal(sDUITripsSignalType, tripsSignal.getReference()), arrayList);
    }
}
