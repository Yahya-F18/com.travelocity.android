package com.expedia.flights.results.flexSearch.presentation.view;

import com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsFlexSearchViewHolder.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/presentation/view/FlightsFlexSearchViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "root", "Lcom/expedia/flights/results/flexSearch/presentation/view/FlightsFlexSearchComponentView;", "<init>", "(Lcom/expedia/flights/results/flexSearch/presentation/view/FlightsFlexSearchComponentView;)V", "getRoot", "()Lcom/expedia/flights/results/flexSearch/presentation/view/FlightsFlexSearchComponentView;", "bind", "", "data", "", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsFlexSearchViewHolder extends FlightsResultsViewHolder {
    public static final int $stable = 0;

    @NotNull
    private final FlightsFlexSearchComponentView root;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsFlexSearchViewHolder(@NotNull FlightsFlexSearchComponentView root) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        this.root = root;
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void bind(@NotNull Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @NotNull
    public final FlightsFlexSearchComponentView getRoot() {
        return this.root;
    }
}
