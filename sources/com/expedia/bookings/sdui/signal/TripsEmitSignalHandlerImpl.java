package com.expedia.bookings.sdui.signal;

import com.expedia.bookings.data.sdui.trips.SDUITripsEmitSignal;
import com.expedia.bookings.data.sdui.trips.SDUITripsSignalFieldIdExistingValues;
import com.expedia.bookings.data.sdui.trips.SDUITripsSignalFieldIdValue;
import com.expedia.bookings.data.sdui.trips.SDUITripsSignalPair;
import com.expedia.bookings.data.sdui.trips.SDUITripsSignalStringValue;
import com.expedia.bookings.data.sdui.trips.SDUITripsSignalValue;
import com.expedia.bookings.sdui.TripsFormInputHolder;
import com.expedia.bookings.sdui.TripsFormInputValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsEmitSignalHandler.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/sdui/signal/TripsEmitSignalHandlerImpl;", "Lcom/expedia/bookings/sdui/signal/TripsEmitSignalHandler;", "formInputHolder", "Lcom/expedia/bookings/sdui/TripsFormInputHolder;", "signalProvider", "Lcom/expedia/bookings/sdui/signal/TripsSignalProvider;", "<init>", "(Lcom/expedia/bookings/sdui/TripsFormInputHolder;Lcom/expedia/bookings/sdui/signal/TripsSignalProvider;)V", "emit", "", "emitSignals", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsEmitSignal;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsEmitSignalHandlerImpl implements TripsEmitSignalHandler {
    public static final int $stable = 0;

    @NotNull
    private final TripsFormInputHolder formInputHolder;

    @NotNull
    private final TripsSignalProvider signalProvider;

    public TripsEmitSignalHandlerImpl(@NotNull TripsFormInputHolder formInputHolder, @NotNull TripsSignalProvider signalProvider) {
        Intrinsics.checkNotNullParameter(formInputHolder, "formInputHolder");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        this.formInputHolder = formInputHolder;
        this.signalProvider = signalProvider;
    }

    @Override // com.expedia.bookings.sdui.signal.TripsEmitSignalHandler
    public void emit(@NotNull List<SDUITripsEmitSignal> emitSignals) {
        SDUITripsSignalPair sDUITripsSignalPair;
        Intrinsics.checkNotNullParameter(emitSignals, "emitSignals");
        List<SDUITripsEmitSignal> list = emitSignals;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (SDUITripsEmitSignal sDUITripsEmitSignal : list) {
            List<SDUITripsSignalPair> values = sDUITripsEmitSignal.getValues();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(values, 10));
            for (SDUITripsSignalPair sDUITripsSignalPair2 : values) {
                SDUITripsSignalValue value = sDUITripsSignalPair2.getValue();
                if (value instanceof SDUITripsSignalFieldIdValue) {
                    SDUITripsSignalValue value2 = sDUITripsSignalPair2.getValue();
                    Intrinsics.m123813h(value2, "null cannot be cast to non-null type com.expedia.bookings.data.sdui.trips.SDUITripsSignalFieldIdValue");
                    String id4 = ((SDUITripsSignalFieldIdValue) value2).getId();
                    TripsFormInputValue input = this.formInputHolder.getInput(id4);
                    sDUITripsSignalPair = new SDUITripsSignalPair(sDUITripsSignalPair2.getKey(), new SDUITripsSignalFieldIdValue(id4, input != null ? input.getValue() : null));
                } else if (value instanceof SDUITripsSignalFieldIdExistingValues) {
                    SDUITripsSignalValue value3 = sDUITripsSignalPair2.getValue();
                    Intrinsics.m123813h(value3, "null cannot be cast to non-null type com.expedia.bookings.data.sdui.trips.SDUITripsSignalFieldIdExistingValues");
                    SDUITripsSignalFieldIdExistingValues sDUITripsSignalFieldIdExistingValues = (SDUITripsSignalFieldIdExistingValues) value3;
                    List<String> ids = sDUITripsSignalFieldIdExistingValues.getIds();
                    ArrayList arrayList3 = new ArrayList();
                    Iterator<T> it = ids.iterator();
                    while (it.hasNext()) {
                        TripsFormInputValue input2 = this.formInputHolder.getInput((String) it.next());
                        String value4 = input2 != null ? input2.getValue() : null;
                        if (value4 != null) {
                            arrayList3.add(value4);
                        }
                    }
                    sDUITripsSignalPair = new SDUITripsSignalPair(sDUITripsSignalPair2.getKey(), new SDUITripsSignalFieldIdExistingValues(sDUITripsSignalFieldIdExistingValues.getIds(), sDUITripsSignalFieldIdExistingValues.getPrefixes(), arrayList3));
                } else {
                    if (!(value instanceof SDUITripsSignalStringValue)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    arrayList2.add(sDUITripsSignalPair2);
                }
                sDUITripsSignalPair2 = sDUITripsSignalPair;
                arrayList2.add(sDUITripsSignalPair2);
            }
            arrayList.add(new SDUITripsEmitSignal(sDUITripsEmitSignal.getSignal(), arrayList2));
        }
        this.signalProvider.emitSignals(arrayList);
    }
}
