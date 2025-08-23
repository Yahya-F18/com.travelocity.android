package com.expedia.flights.results.trackPricesWidget;

import com.expedia.bookings.data.flights.FlightTrackPriceSubscriptionResponse;
import com.expedia.bookings.data.flights.FlightTrackPricesStatusResponse;
import com.expedia.bookings.services.flights.FlightTrackPricesServiceSource;
import com.expedia.cars.utils.Navigation;
import io.reactivex.rxjava3.observers.AbstractC35179c;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import xs3.InterfaceC83962c;

/* compiled from: FlightTrackPricesServiceManager.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\r\u001a\u00020\f2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\r\u0010\u000eJ;\u0010\u0012\u001a\u00020\f2\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u00062\u0018\u0010\u0011\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/flights/results/trackPricesWidget/FlightTrackPricesServiceManager;", "", "Lcom/expedia/bookings/services/flights/FlightTrackPricesServiceSource;", "flightTrackPricesServiceSource", "<init>", "(Lcom/expedia/bookings/services/flights/FlightTrackPricesServiceSource;)V", "", "", Navigation.CAR_SEARCH_PARAMS, "Lvt3/b;", "", "success", "", "subscribeToTrackPrice", "(Ljava/util/Map;Lvt3/b;)V", "Lvt3/a;", "Lkotlin/Pair;", "status", "subscriptionStatusForSearchQuery", "(Ljava/util/Map;Lvt3/a;)V", "disposeStatusCall", "()Lkotlin/Unit;", "Lcom/expedia/bookings/services/flights/FlightTrackPricesServiceSource;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightTrackPricesServiceManager {
    public static final int $stable = 8;

    @NotNull
    private final FlightTrackPricesServiceSource flightTrackPricesServiceSource;

    public FlightTrackPricesServiceManager(@NotNull FlightTrackPricesServiceSource flightTrackPricesServiceSource) {
        Intrinsics.checkNotNullParameter(flightTrackPricesServiceSource, "flightTrackPricesServiceSource");
        this.flightTrackPricesServiceSource = flightTrackPricesServiceSource;
    }

    public final Unit disposeStatusCall() {
        InterfaceC83962c statusDisposableSubscription = this.flightTrackPricesServiceSource.getStatusDisposableSubscription();
        if (statusDisposableSubscription == null) {
            return null;
        }
        statusDisposableSubscription.dispose();
        return Unit.f159932a;
    }

    public final void subscribeToTrackPrice(@NotNull Map<String, ? extends Object> params, @NotNull final C78332b<Boolean> success) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(success, "success");
        this.flightTrackPricesServiceSource.subscribe(params, new AbstractC35179c<FlightTrackPriceSubscriptionResponse>() { // from class: com.expedia.flights.results.trackPricesWidget.FlightTrackPricesServiceManager$subscribeToTrackPrice$observer$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                success.onNext(Boolean.FALSE);
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(FlightTrackPriceSubscriptionResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                success.onNext(Boolean.valueOf(response.getSuccess()));
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        });
    }

    public final void subscriptionStatusForSearchQuery(@NotNull Map<String, ? extends Object> params, @NotNull final C78331a<Pair<Boolean, Boolean>> status) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(status, "status");
        this.flightTrackPricesServiceSource.status(params, new AbstractC35179c<FlightTrackPricesStatusResponse>() { // from class: com.expedia.flights.results.trackPricesWidget.FlightTrackPricesServiceManager$subscriptionStatusForSearchQuery$observer$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                C78331a<Pair<Boolean, Boolean>> c78331a = status;
                Boolean bool = Boolean.FALSE;
                c78331a.onNext(new Pair<>(bool, bool));
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(FlightTrackPricesStatusResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                status.onNext(new Pair<>(Boolean.valueOf(!Intrinsics.m123810e(response.getStatus(), "OPT_NOT_ALLOWED")), Boolean.valueOf(Intrinsics.m123810e(response.getStatus(), "ACTIVE"))));
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        });
    }
}
