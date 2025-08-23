package com.expedia.cars.detail;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import com.expedia.cars.utils.CarsKeyRentalPolicy;
import com.expedia.cars.utils.CarsMapOnPdp;
import kb2.TripsSaveItemVM;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import s30.TripsSaveItem;
import s72.UISPrimePageIdentity;

/* compiled from: CarDetailViewModel.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0007H&¢\u0006\u0004\b\u0010\u0010\tJ\u000f\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00150\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R \u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u00198&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020 0\u001f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lcom/expedia/cars/detail/CarDetailViewModel;", "", "Ls30/zj;", "tripsSaveItem", "Lkb2/s1;", "getTripsSaveItemVM", "(Ls30/zj;)Lkb2/s1;", "", "shouldUsePrepareCheckoutMutation", "()Z", "Ls72/s;", "getPageIdentity", "()Ls72/s;", "Lcom/expedia/cars/utils/CarsKeyRentalPolicy;", "showKeyRentalPolicy", "()Lcom/expedia/cars/utils/CarsKeyRentalPolicy;", "showReassuranceMessage", "Lcom/expedia/cars/utils/CarsMapOnPdp;", "showMapsOnPDP", "()Lcom/expedia/cars/utils/CarsMapOnPdp;", "Law3/s0;", "Lcom/expedia/cars/detail/DetailViewState;", "getViewState", "()Law3/s0;", "viewState", "Lkotlin/Function1;", "Lcom/expedia/cars/detail/CarDetailEvents;", "", "getAction", "()Lkotlin/jvm/functions/Function1;", "action", "Law3/i;", "Lcom/expedia/cars/detail/CarDetailViewEffect;", "getEffect", "()Law3/i;", "effect", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface CarDetailViewModel {
    @NotNull
    Function1<CarDetailEvents, Unit> getAction();

    @NotNull
    InterfaceC5604i<CarDetailViewEffect> getEffect();

    @NotNull
    UISPrimePageIdentity getPageIdentity();

    @NotNull
    TripsSaveItemVM getTripsSaveItemVM(@NotNull TripsSaveItem tripsSaveItem);

    @NotNull
    InterfaceC5625s0<DetailViewState> getViewState();

    boolean shouldUsePrepareCheckoutMutation();

    @NotNull
    CarsKeyRentalPolicy showKeyRentalPolicy();

    @NotNull
    CarsMapOnPdp showMapsOnPDP();

    boolean showReassuranceMessage();
}
