package com.expedia.cars.detail;

import aw3.InterfaceC5604i;
import com.expedia.cars.data.details.CarActionableItem;
import com.expedia.cars.data.details.PriceSummary;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;
import p348jg.AndroidPropertyCheckoutPrepareCheckoutMutation;

/* compiled from: CarsRepository.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J5\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/cars/detail/CarsRepository;", "", "Lcom/expedia/cars/detail/CarsPrepareCheckoutMutationNetworkSource;", "carsPrepareCheckoutMutationNetworkSource", "<init>", "(Lcom/expedia/cars/detail/CarsPrepareCheckoutMutationNetworkSource;)V", "", "carDetailsOfferToken", "Lcom/expedia/cars/data/details/PriceSummary;", "carDetailsPriceSummary", "Lcom/expedia/cars/data/details/CarActionableItem;", "carReserveAction", "Law3/i;", "Lma/e;", "Ljg/a$b;", "fetchCheckoutUrl", "(Ljava/lang/String;Lcom/expedia/cars/data/details/PriceSummary;Lcom/expedia/cars/data/details/CarActionableItem;)Law3/i;", "Lcom/expedia/cars/detail/CarsPrepareCheckoutMutationNetworkSource;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarsRepository {
    public static final int $stable = 8;

    @NotNull
    private final CarsPrepareCheckoutMutationNetworkSource carsPrepareCheckoutMutationNetworkSource;

    public CarsRepository(@NotNull CarsPrepareCheckoutMutationNetworkSource carsPrepareCheckoutMutationNetworkSource) {
        Intrinsics.checkNotNullParameter(carsPrepareCheckoutMutationNetworkSource, "carsPrepareCheckoutMutationNetworkSource");
        this.carsPrepareCheckoutMutationNetworkSource = carsPrepareCheckoutMutationNetworkSource;
    }

    @NotNull
    public final InterfaceC5604i<C46469e<AndroidPropertyCheckoutPrepareCheckoutMutation.Data>> fetchCheckoutUrl(String carDetailsOfferToken, @NotNull PriceSummary carDetailsPriceSummary, CarActionableItem carReserveAction) {
        Intrinsics.checkNotNullParameter(carDetailsPriceSummary, "carDetailsPriceSummary");
        return this.carsPrepareCheckoutMutationNetworkSource.firePrepareCheckout(carDetailsOfferToken, carDetailsPriceSummary, carReserveAction);
    }
}
