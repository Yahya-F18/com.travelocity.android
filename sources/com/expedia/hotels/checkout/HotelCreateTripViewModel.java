package com.expedia.hotels.checkout;

import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.hotels.IHotelCreateTripParams;
import com.expedia.bookings.data.hotels.IHotelCreateTripResponse;
import com.expedia.bookings.services.IHotelServices;
import com.p063eg.shareduicomponents.common.preparecheckout.LodgingNavigateToCheckoutData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: HotelCreateTripViewModel.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR%\u0010\u0010\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u000e0\u000e0\r8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R%\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00140\u00140\r8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0013R%\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00170\u00170\r8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0019\u0010\u0013R%\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u001a0\u001a0\r8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0011\u001a\u0004\b\u001c\u0010\u0013R%\u0010\u001e\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00070\u00070\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R%\u0010\"\u001a\u0010\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00140\u00140\u001d8\u0006¢\u0006\f\n\u0004\b\"\u0010\u001f\u001a\u0004\b#\u0010!¨\u0006$"}, m122960d2 = {"Lcom/expedia/hotels/checkout/HotelCreateTripViewModel;", "", "Lcom/expedia/bookings/services/IHotelServices;", "hotelServices", "<init>", "(Lcom/expedia/bookings/services/IHotelServices;)V", "Lws3/x;", "Lcom/expedia/bookings/data/hotels/IHotelCreateTripResponse;", "getCreateTripResponseObserver", "()Lws3/x;", "Lcom/expedia/bookings/services/IHotelServices;", "getHotelServices", "()Lcom/expedia/bookings/services/IHotelServices;", "Lvt3/b;", "Lcom/expedia/bookings/data/hotels/IHotelCreateTripParams;", "kotlin.jvm.PlatformType", "tripParams", "Lvt3/b;", "getTripParams", "()Lvt3/b;", "", "ckoDeeplink", "getCkoDeeplink", "Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;", "checkoutContainerData", "getCheckoutContainerData", "Lcom/expedia/bookings/data/ApiError$Code;", "errorObservable", "getErrorObservable", "Lvt3/a;", "tripResponseObservable", "Lvt3/a;", "getTripResponseObservable", "()Lvt3/a;", "ckoDeeplinkObservable", "getCkoDeeplinkObservable", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class HotelCreateTripViewModel {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<LodgingNavigateToCheckoutData> checkoutContainerData;

    @NotNull
    private final C78332b<String> ckoDeeplink;

    @NotNull
    private final C78331a<String> ckoDeeplinkObservable;

    @NotNull
    private final C78332b<ApiError.Code> errorObservable;

    @NotNull
    private final IHotelServices hotelServices;

    @NotNull
    private final C78332b<IHotelCreateTripParams> tripParams;

    @NotNull
    private final C78331a<IHotelCreateTripResponse> tripResponseObservable;

    public HotelCreateTripViewModel(@NotNull IHotelServices hotelServices) {
        Intrinsics.checkNotNullParameter(hotelServices, "hotelServices");
        this.hotelServices = hotelServices;
        C78332b<IHotelCreateTripParams> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.tripParams = c78332bM246056c;
        C78332b<String> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.ckoDeeplink = c78332bM246056c2;
        C78332b<LodgingNavigateToCheckoutData> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.checkoutContainerData = c78332bM246056c3;
        C78332b<ApiError.Code> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.errorObservable = c78332bM246056c4;
        C78331a<IHotelCreateTripResponse> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.tripResponseObservable = c78331aM246046c;
        C78331a<String> c78331aM246046c2 = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c2, "create(...)");
        this.ckoDeeplinkObservable = c78331aM246046c2;
        c78332bM246056c2.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.checkout.HotelCreateTripViewModel.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                HotelCreateTripViewModel.this.getCkoDeeplinkObservable().onNext(str);
            }
        });
        c78332bM246056c.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.checkout.HotelCreateTripViewModel.2
            @Override // zs3.InterfaceC88517g
            public final void accept(IHotelCreateTripParams iHotelCreateTripParams) {
                IHotelServices hotelServices2 = HotelCreateTripViewModel.this.getHotelServices();
                Intrinsics.m123812g(iHotelCreateTripParams);
                hotelServices2.createTrip(iHotelCreateTripParams, HotelCreateTripViewModel.this.getCreateTripResponseObserver());
            }
        });
    }

    @NotNull
    public final C78332b<LodgingNavigateToCheckoutData> getCheckoutContainerData() {
        return this.checkoutContainerData;
    }

    @NotNull
    public final C78332b<String> getCkoDeeplink() {
        return this.ckoDeeplink;
    }

    @NotNull
    public final C78331a<String> getCkoDeeplinkObservable() {
        return this.ckoDeeplinkObservable;
    }

    @NotNull
    public InterfaceC80856x<IHotelCreateTripResponse> getCreateTripResponseObserver() {
        return new InterfaceC80856x<IHotelCreateTripResponse>() { // from class: com.expedia.hotels.checkout.HotelCreateTripViewModel.getCreateTripResponseObserver.1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
                HotelCreateTripViewModel.this.getErrorObservable().onNext(ApiError.Code.CREATE_TRIP_NETWORK_ERROR);
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c d14) {
                Intrinsics.checkNotNullParameter(d14, "d");
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(IHotelCreateTripResponse response) {
                Intrinsics.checkNotNullParameter(response, "response");
                if (!response.hasError() && !response.hasApolloException()) {
                    HotelCreateTripViewModel.this.getTripResponseObservable().onNext(response);
                } else {
                    HotelCreateTripViewModel.this.getErrorObservable().onNext(ApiError.Code.GRAPHQL_CREATE_TRIP_ERROR);
                }
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
    }

    @NotNull
    public final C78332b<ApiError.Code> getErrorObservable() {
        return this.errorObservable;
    }

    @NotNull
    public final IHotelServices getHotelServices() {
        return this.hotelServices;
    }

    @NotNull
    public final C78332b<IHotelCreateTripParams> getTripParams() {
        return this.tripParams;
    }

    @NotNull
    public final C78331a<IHotelCreateTripResponse> getTripResponseObservable() {
        return this.tripResponseObservable;
    }
}
