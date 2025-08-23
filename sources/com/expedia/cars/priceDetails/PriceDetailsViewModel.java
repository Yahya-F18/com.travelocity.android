package com.expedia.cars.priceDetails;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import com.expedia.cars.detail.CarDetailViewEffect;
import com.expedia.cars.detail.DetailViewState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDetailsViewModel.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/cars/priceDetails/PriceDetailsViewModel;", "", "", "shouldUsePrepareCheckoutMutation", "()Z", "Lkotlin/Function1;", "Lcom/expedia/cars/priceDetails/PriceDetailsViewEvents;", "", "getAction", "()Lkotlin/jvm/functions/Function1;", "action", "Law3/i;", "Lcom/expedia/cars/detail/CarDetailViewEffect;", "getEffect", "()Law3/i;", "effect", "Law3/s0;", "Lcom/expedia/cars/detail/DetailViewState;", "getViewState", "()Law3/s0;", "viewState", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PriceDetailsViewModel {
    @NotNull
    Function1<PriceDetailsViewEvents, Unit> getAction();

    @NotNull
    InterfaceC5604i<CarDetailViewEffect> getEffect();

    @NotNull
    InterfaceC5625s0<DetailViewState> getViewState();

    boolean shouldUsePrepareCheckoutMutation();
}
