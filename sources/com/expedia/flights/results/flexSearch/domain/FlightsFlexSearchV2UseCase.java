package com.expedia.flights.results.flexSearch.domain;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.flights.results.common.domain.useCase.UseCase;
import com.expedia.flights.results.flexSearch.domain.datamodels.request.FlightsFlexSearchV2Request;
import com.expedia.flights.results.flexSearch.repository.FlightsFlexSearchV2Repository;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p026ap.FlightsFlexibleDiscoverySearchQuery;

/* compiled from: FlightsFlexSearchV2UseCase.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/flights/results/flexSearch/domain/FlightsFlexSearchV2UseCase;", "Lcom/expedia/flights/results/common/domain/useCase/UseCase;", "Lcom/expedia/flights/results/flexSearch/domain/datamodels/request/FlightsFlexSearchV2Request;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lap/a$c;", "Lcom/expedia/flights/results/flexSearch/repository/FlightsFlexSearchV2Repository;", "repository", "<init>", "(Lcom/expedia/flights/results/flexSearch/repository/FlightsFlexSearchV2Repository;)V", ReqResponseLog.KEY_REQUEST, "execute", "(Lcom/expedia/flights/results/flexSearch/domain/datamodels/request/FlightsFlexSearchV2Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/flights/results/flexSearch/repository/FlightsFlexSearchV2Repository;", "getRepository", "()Lcom/expedia/flights/results/flexSearch/repository/FlightsFlexSearchV2Repository;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightsFlexSearchV2UseCase implements UseCase<FlightsFlexSearchV2Request, EGResult<? extends FlightsFlexibleDiscoverySearchQuery.Data>> {
    public static final int $stable = 8;

    @NotNull
    private final FlightsFlexSearchV2Repository repository;

    public FlightsFlexSearchV2UseCase(@NotNull FlightsFlexSearchV2Repository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    @Override // com.expedia.flights.results.common.domain.useCase.UseCase
    public /* bridge */ /* synthetic */ Object execute(FlightsFlexSearchV2Request flightsFlexSearchV2Request, Continuation<? super EGResult<? extends FlightsFlexibleDiscoverySearchQuery.Data>> continuation) {
        return execute2(flightsFlexSearchV2Request, (Continuation<? super EGResult<FlightsFlexibleDiscoverySearchQuery.Data>>) continuation);
    }

    @NotNull
    public final FlightsFlexSearchV2Repository getRepository() {
        return this.repository;
    }

    /* renamed from: execute, reason: avoid collision after fix types in other method */
    public Object execute2(@NotNull FlightsFlexSearchV2Request flightsFlexSearchV2Request, @NotNull Continuation<? super EGResult<FlightsFlexibleDiscoverySearchQuery.Data>> continuation) {
        return this.repository.fetchFlexGridData(flightsFlexSearchV2Request, continuation);
    }
}
