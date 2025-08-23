package com.expedia.bookings.services.flights;

import com.expedia.bookings.data.flights.FlightTrackPriceSubscriptionResponse;
import com.expedia.bookings.data.flights.FlightTrackPricesStatusResponse;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.services.flights.FlightTrackPricesServiceProvider;
import com.google.gson.C19427e;
import com.salesforce.marketingcloud.config.C20116a;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: FlightTrackPricesServiceProvider.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ1\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J1\u0010\u0017\u001a\u00020\u00132\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00160\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001e\u0010\u001dR$\u0010\u001f\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010%\u001a\u0004\u0018\u00010\u00138\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\"\"\u0004\b'\u0010$R\u001b\u0010-\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/services/flights/FlightTrackPricesServiceProvider;", "Lcom/expedia/bookings/services/flights/FlightTrackPricesServiceSource;", "", C20116a.f68531i, "Lokhttp3/OkHttpClient;", "okHttpClient", "Lokhttp3/Interceptor;", "interceptor", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lws3/y;Lws3/y;)V", "", "", "postParams", "Lws3/x;", "Lcom/expedia/bookings/data/flights/FlightTrackPriceSubscriptionResponse;", "observer", "Lxs3/c;", "subscribe", "(Ljava/util/Map;Lws3/x;)Lxs3/c;", "Lcom/expedia/bookings/data/flights/FlightTrackPricesStatusResponse;", "status", "Ljava/lang/String;", "getEndpoint", "()Ljava/lang/String;", "Lws3/y;", "getObserveOn", "()Lws3/y;", "getSubscribeOn", "subscribeDisposableSubscription", "Lxs3/c;", "getSubscribeDisposableSubscription", "()Lxs3/c;", "setSubscribeDisposableSubscription", "(Lxs3/c;)V", "statusDisposableSubscription", "getStatusDisposableSubscription", "setStatusDisposableSubscription", "Lcom/expedia/bookings/services/flights/FlightTrackPriceApi;", "flightTrackPriceApi$delegate", "Lkotlin/Lazy;", "getFlightTrackPriceApi", "()Lcom/expedia/bookings/services/flights/FlightTrackPriceApi;", "flightTrackPriceApi", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightTrackPricesServiceProvider implements FlightTrackPricesServiceSource {

    @NotNull
    private final String endpoint;

    /* renamed from: flightTrackPriceApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightTrackPriceApi;

    @NotNull
    private final AbstractC80857y observeOn;
    private InterfaceC83962c statusDisposableSubscription;
    private InterfaceC83962c subscribeDisposableSubscription;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public FlightTrackPricesServiceProvider(@NotNull String endpoint, @NotNull final OkHttpClient okHttpClient, @NotNull final Interceptor interceptor, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.endpoint = endpoint;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.flightTrackPriceApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: v63.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightTrackPricesServiceProvider.flightTrackPriceApi_delegate$lambda$0(okHttpClient, interceptor, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightTrackPriceApi flightTrackPriceApi_delegate$lambda$0(OkHttpClient okHttpClient, Interceptor interceptor, FlightTrackPricesServiceProvider flightTrackPricesServiceProvider) {
        return (FlightTrackPriceApi) new Retrofit.Builder().baseUrl(flightTrackPricesServiceProvider.endpoint).addConverterFactory(GsonConverterFactory.create(new C19427e())).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(okHttpClient.newBuilder().addInterceptor(interceptor).build()).build().create(FlightTrackPriceApi.class);
    }

    private final FlightTrackPriceApi getFlightTrackPriceApi() {
        Object value = this.flightTrackPriceApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FlightTrackPriceApi) value;
    }

    @NotNull
    public final String getEndpoint() {
        return this.endpoint;
    }

    @NotNull
    public final AbstractC80857y getObserveOn() {
        return this.observeOn;
    }

    @Override // com.expedia.bookings.services.flights.FlightTrackPricesServiceSource
    public InterfaceC83962c getStatusDisposableSubscription() {
        return this.statusDisposableSubscription;
    }

    @Override // com.expedia.bookings.services.flights.FlightTrackPricesServiceSource
    public InterfaceC83962c getSubscribeDisposableSubscription() {
        return this.subscribeDisposableSubscription;
    }

    @NotNull
    public final AbstractC80857y getSubscribeOn() {
        return this.subscribeOn;
    }

    @Override // com.expedia.bookings.services.flights.FlightTrackPricesServiceSource
    public void setStatusDisposableSubscription(InterfaceC83962c interfaceC83962c) {
        this.statusDisposableSubscription = interfaceC83962c;
    }

    @Override // com.expedia.bookings.services.flights.FlightTrackPricesServiceSource
    public void setSubscribeDisposableSubscription(InterfaceC83962c interfaceC83962c) {
        this.subscribeDisposableSubscription = interfaceC83962c;
    }

    @Override // com.expedia.bookings.services.flights.FlightTrackPricesServiceSource
    @NotNull
    public InterfaceC83962c status(@NotNull Map<String, ? extends Object> postParams, @NotNull InterfaceC80856x<FlightTrackPricesStatusResponse> observer) {
        Intrinsics.checkNotNullParameter(postParams, "postParams");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC83962c statusDisposableSubscription = getStatusDisposableSubscription();
        if (statusDisposableSubscription != null) {
            statusDisposableSubscription.dispose();
        }
        AbstractC80849q<FlightTrackPricesStatusResponse> abstractC80849qSubscribeOn = getFlightTrackPriceApi().status(postParams).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        InterfaceC83962c interfaceC83962cSubscribeObserver = ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
        setStatusDisposableSubscription(interfaceC83962cSubscribeObserver);
        return interfaceC83962cSubscribeObserver;
    }

    @Override // com.expedia.bookings.services.flights.FlightTrackPricesServiceSource
    @NotNull
    public InterfaceC83962c subscribe(@NotNull Map<String, ? extends Object> postParams, @NotNull InterfaceC80856x<FlightTrackPriceSubscriptionResponse> observer) {
        Intrinsics.checkNotNullParameter(postParams, "postParams");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC83962c subscribeDisposableSubscription = getSubscribeDisposableSubscription();
        if (subscribeDisposableSubscription != null) {
            subscribeDisposableSubscription.dispose();
        }
        AbstractC80849q<FlightTrackPriceSubscriptionResponse> abstractC80849qSubscribeOn = getFlightTrackPriceApi().subscribe(postParams).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        InterfaceC83962c interfaceC83962cSubscribeObserver = ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
        setSubscribeDisposableSubscription(interfaceC83962cSubscribeObserver);
        return interfaceC83962cSubscribeObserver;
    }
}
