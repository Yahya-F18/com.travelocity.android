package com.expedia.flights.search;

import com.expedia.flights.search.params.SlicesHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSearchHandlerState.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/flights/search/LoadedComplete;", "Lcom/expedia/flights/search/FlightsSearchHandlerState;", "slicesHolder", "Lcom/expedia/flights/search/params/SlicesHolder;", "<init>", "(Lcom/expedia/flights/search/params/SlicesHolder;)V", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LoadedComplete extends FlightsSearchHandlerState {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadedComplete(@NotNull SlicesHolder slicesHolder) {
        super(slicesHolder, null);
        Intrinsics.checkNotNullParameter(slicesHolder, "slicesHolder");
    }
}
