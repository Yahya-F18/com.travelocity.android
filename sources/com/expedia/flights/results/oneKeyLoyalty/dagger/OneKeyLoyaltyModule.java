package com.expedia.flights.results.oneKeyLoyalty.dagger;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.flights.results.dagger.FlightsResultScope;
import com.expedia.flights.results.oneKeyLoyalty.domain.useCases.DisplayOneKeyContentUseCase;
import com.expedia.flights.results.oneKeyLoyalty.repository.FlightsOneKeyLoyaltyNetworkDataSource;
import com.expedia.flights.results.oneKeyLoyalty.repository.FlightsOneKeyLoyaltyRepositoryImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;

/* compiled from: OneKeyLoyaltyModule.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0001¢\u0006\u0002\b\nJ\u0015\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0001¢\u0006\u0002\b\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/flights/results/oneKeyLoyalty/dagger/OneKeyLoyaltyModule;", "", "<init>", "()V", "providesOneKeyLoyaltyRepository", "Lcom/expedia/flights/results/oneKeyLoyalty/repository/FlightsOneKeyLoyaltyRepositoryImpl;", "contextProvider", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "networkDataSource", "Lcom/expedia/flights/results/oneKeyLoyalty/repository/FlightsOneKeyLoyaltyNetworkDataSource;", "providesOneKeyLoyaltyRepository$flights_release", "providesDisplayContentUseCase", "Lcom/expedia/flights/results/oneKeyLoyalty/domain/useCases/DisplayOneKeyContentUseCase;", "repository", "providesDisplayContentUseCase$flights_release", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class OneKeyLoyaltyModule {
    public static final int $stable = 0;

    @FlightsResultScope
    @NotNull
    public final DisplayOneKeyContentUseCase providesDisplayContentUseCase$flights_release(@NotNull FlightsOneKeyLoyaltyRepositoryImpl repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        return new DisplayOneKeyContentUseCase(repository);
    }

    @FlightsResultScope
    @NotNull
    public final FlightsOneKeyLoyaltyRepositoryImpl providesOneKeyLoyaltyRepository$flights_release(@NotNull BexApiContextInputProvider contextProvider, @NotNull FlightsOneKeyLoyaltyNetworkDataSource networkDataSource) {
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        Intrinsics.checkNotNullParameter(networkDataSource, "networkDataSource");
        return new FlightsOneKeyLoyaltyRepositoryImpl(contextProvider, networkDataSource, C84060e1.m264495b());
    }
}
