package com.expedia.flights.results.flexSearch.dagger;

import com.expedia.flights.results.dagger.FlightsResultScope;
import com.expedia.flights.results.flexSearch.domain.FlightsFlexSearchV2UseCase;
import com.expedia.flights.results.flexSearch.repository.FlightsFlexSearchV2NetworkDataSource;
import com.expedia.flights.results.flexSearch.repository.FlightsFlexSearchV2RepositoryImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;

/* compiled from: FlightsFlexSearchV2Module.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000bH\u0001¢\u0006\u0002\b\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/dagger/FlightsFlexSearchV2Module;", "", "<init>", "()V", "providesFlexGridUseCase", "Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2UseCase;", "repository", "Lcom/expedia/flights/results/flexSearch/repository/FlightsFlexSearchV2RepositoryImpl;", "providesFlexGridUseCase$flights_release", "providesFlexGridRepository", "networkDataSource", "Lcom/expedia/flights/results/flexSearch/repository/FlightsFlexSearchV2NetworkDataSource;", "providesFlexGridRepository$flights_release", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsFlexSearchV2Module {
    public static final int $stable = 0;

    @NotNull
    public static final FlightsFlexSearchV2Module INSTANCE = new FlightsFlexSearchV2Module();

    private FlightsFlexSearchV2Module() {
    }

    @FlightsResultScope
    @NotNull
    public final FlightsFlexSearchV2RepositoryImpl providesFlexGridRepository$flights_release(@NotNull FlightsFlexSearchV2NetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        return new FlightsFlexSearchV2RepositoryImpl(networkDataSource, C84060e1.m264495b());
    }

    @FlightsResultScope
    @NotNull
    public final FlightsFlexSearchV2UseCase providesFlexGridUseCase$flights_release(@NotNull FlightsFlexSearchV2RepositoryImpl repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return new FlightsFlexSearchV2UseCase(repository);
    }
}
