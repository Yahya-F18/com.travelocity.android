package com.expedia.flights.search;

import com.expedia.flights.search.params.SlicesHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: FlightsSearchHandlerState.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\u0015\b\u0004\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/flights/search/FlightsSearchHandlerState;", "", "slicesHolder", "Lcom/expedia/flights/search/params/SlicesHolder;", "<init>", "(Lcom/expedia/flights/search/params/SlicesHolder;)V", "getSlicesHolder", "()Lcom/expedia/flights/search/params/SlicesHolder;", "Lcom/expedia/flights/search/Idle;", "Lcom/expedia/flights/search/LoadedComplete;", "Lcom/expedia/flights/search/LoadedStarted;", "Lcom/expedia/flights/search/LoadingComplete;", "Lcom/expedia/flights/search/LoadingStarted;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class FlightsSearchHandlerState {
    public static final int $stable = 8;
    private final SlicesHolder slicesHolder;

    public /* synthetic */ FlightsSearchHandlerState(SlicesHolder slicesHolder, DefaultConstructorMarker defaultConstructorMarker) {
        this(slicesHolder);
    }

    public final SlicesHolder getSlicesHolder() {
        return this.slicesHolder;
    }

    private FlightsSearchHandlerState(SlicesHolder slicesHolder) {
        this.slicesHolder = slicesHolder;
    }

    public /* synthetic */ FlightsSearchHandlerState(SlicesHolder slicesHolder, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : slicesHolder, null);
    }
}
