package com.expedia.shopping.flights.search.p146vm;

import com.expedia.shopping.flights.search.FlightSearchFragmentDependencySource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiDestSearchCardListAdapterViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, m122960d2 = {"Lcom/expedia/shopping/flights/search/vm/MultiDestSearchCardListAdapterViewModel;", "", "dependencySource", "Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;", "<init>", "(Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;)V", "getDependencySource", "()Lcom/expedia/shopping/flights/search/FlightSearchFragmentDependencySource;", "getMDSearchCardViewModel", "Lcom/expedia/shopping/flights/search/vm/MultiDestSearchCardViewModel;", "position", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class MultiDestSearchCardListAdapterViewModel {
    public static final int $stable = 8;

    @NotNull
    private final FlightSearchFragmentDependencySource dependencySource;

    public MultiDestSearchCardListAdapterViewModel(@NotNull FlightSearchFragmentDependencySource dependencySource) {
        Intrinsics.checkNotNullParameter(dependencySource, "dependencySource");
        this.dependencySource = dependencySource;
    }

    @NotNull
    public final FlightSearchFragmentDependencySource getDependencySource() {
        return this.dependencySource;
    }

    @NotNull
    public final MultiDestSearchCardViewModel getMDSearchCardViewModel(int position) {
        return new MultiDestSearchCardViewModel(this.dependencySource, position);
    }
}
