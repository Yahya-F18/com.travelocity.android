package com.expedia.flights.results.trackPricesWidget;

import com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TrackPricesViewHolder.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/flights/results/trackPricesWidget/TrackPricesViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "root", "Lcom/expedia/flights/results/trackPricesWidget/TrackPricesWidget;", "manager", "Lcom/expedia/flights/results/trackPricesWidget/TrackPricesManager;", "<init>", "(Lcom/expedia/flights/results/trackPricesWidget/TrackPricesWidget;Lcom/expedia/flights/results/trackPricesWidget/TrackPricesManager;)V", "getRoot", "()Lcom/expedia/flights/results/trackPricesWidget/TrackPricesWidget;", "bind", "", "data", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TrackPricesViewHolder extends FlightsResultsViewHolder {
    public static final int $stable = 8;

    @NotNull
    private final TrackPricesManager manager;

    @NotNull
    private final TrackPricesWidget root;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackPricesViewHolder(@NotNull TrackPricesWidget root, @NotNull TrackPricesManager manager) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.root = root;
        this.manager = manager;
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void bind(@NotNull Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.root.setup(this.manager);
    }

    @NotNull
    public final TrackPricesWidget getRoot() {
        return this.root;
    }
}
