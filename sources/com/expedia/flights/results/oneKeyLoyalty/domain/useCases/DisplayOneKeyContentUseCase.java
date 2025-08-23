package com.expedia.flights.results.oneKeyLoyalty.domain.useCases;

import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.flights.results.common.domain.useCase.UseCase;
import com.expedia.flights.results.oneKeyLoyalty.domain.dataModels.OneKeyLoyaltyCardContentRequest;
import com.expedia.flights.results.oneKeyLoyalty.repository.FlightsOneKeyLoyaltyRepository;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;

/* compiled from: DisplayOneKeyContentUseCase.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\t\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/flights/results/oneKeyLoyalty/domain/useCases/DisplayOneKeyContentUseCase;", "Lcom/expedia/flights/results/common/domain/useCase/UseCase;", "Lcom/expedia/flights/results/oneKeyLoyalty/domain/dataModels/OneKeyLoyaltyCardContentRequest;", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "Lsw/a$h;", "Lcom/expedia/flights/results/oneKeyLoyalty/repository/FlightsOneKeyLoyaltyRepository;", "repository", "<init>", "(Lcom/expedia/flights/results/oneKeyLoyalty/repository/FlightsOneKeyLoyaltyRepository;)V", ReqResponseLog.KEY_REQUEST, "execute", "(Lcom/expedia/flights/results/oneKeyLoyalty/domain/dataModels/OneKeyLoyaltyCardContentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/flights/results/oneKeyLoyalty/repository/FlightsOneKeyLoyaltyRepository;", "getRepository", "()Lcom/expedia/flights/results/oneKeyLoyalty/repository/FlightsOneKeyLoyaltyRepository;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DisplayOneKeyContentUseCase implements UseCase<OneKeyLoyaltyCardContentRequest, EGResult<? extends AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner>> {
    public static final int $stable = 8;

    @NotNull
    private final FlightsOneKeyLoyaltyRepository repository;

    public DisplayOneKeyContentUseCase(@NotNull FlightsOneKeyLoyaltyRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    @Override // com.expedia.flights.results.common.domain.useCase.UseCase
    public /* bridge */ /* synthetic */ Object execute(OneKeyLoyaltyCardContentRequest oneKeyLoyaltyCardContentRequest, Continuation<? super EGResult<? extends AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner>> continuation) {
        return execute2(oneKeyLoyaltyCardContentRequest, (Continuation<? super EGResult<AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner>>) continuation);
    }

    @NotNull
    public final FlightsOneKeyLoyaltyRepository getRepository() {
        return this.repository;
    }

    /* renamed from: execute, reason: avoid collision after fix types in other method */
    public Object execute2(@NotNull OneKeyLoyaltyCardContentRequest oneKeyLoyaltyCardContentRequest, @NotNull Continuation<? super EGResult<AndroidOneKeyLoyaltyBannerQuery.OneKeyLoyaltyBanner>> continuation) {
        return this.repository.oneKeyLoyalty(oneKeyLoyaltyCardContentRequest, continuation);
    }
}
