package com.expedia.bookings.services.flights;

import com.expedia.bookings.data.flights.FlightCreateTripParams;
import com.expedia.bookings.data.flights.FlightCreateTripResponse;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.flights.FlightSearchResponse;
import com.expedia.bookings.data.flights.FlightsCacheHydrateRequest;
import com.expedia.bookings.data.flights.ListAdapterFactory;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.services.DateTimeTypeAdapter;
import com.expedia.bookings.services.JsonObjectConverterFactory;
import com.expedia.bookings.services.flights.FlightServicesProvider;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.Navigation;
import com.google.gson.C19428f;
import com.salesforce.marketingcloud.config.C20116a;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Converter;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: FlightServicesProvider.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0016\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ-\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010\"\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020 2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020!0\u0015H\u0016¢\u0006\u0004\b\"\u0010#J%\u0010&\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020$2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020%0\u0015H\u0016¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010(\u001a\u0004\b)\u0010\u0014R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b-\u0010,R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00107R$\u00109\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010?\u001a\u0004\u0018\u00010\u00188\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b?\u0010:\u001a\u0004\b@\u0010<\"\u0004\bA\u0010>R\u001b\u0010D\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u00100\u001a\u0004\bC\u00102¨\u0006E"}, m122960d2 = {"Lcom/expedia/bookings/services/flights/FlightServicesProvider;", "Lcom/expedia/bookings/services/flights/FlightServicesSource;", "", C20116a.f68531i, "Lokhttp3/OkHttpClient;", "okHttpClient", "", "Lokhttp3/Interceptor;", "interceptors", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Ljava/util/List;Lws3/y;Lws3/y;)V", "Lretrofit2/Converter$Factory;", "factory", "Lretrofit2/Retrofit;", "getAdapter", "(Lokhttp3/OkHttpClient;Ljava/util/List;Lretrofit2/Converter$Factory;)Lretrofit2/Retrofit;", "getLoggingHeadersForFlightSearchHydrateCache", "()Ljava/lang/String;", "Lws3/x;", "Lorg/json/JSONObject;", "observer", "Lxs3/c;", "flightRoutesSearch", "(Lws3/x;)Lxs3/c;", "Lcom/expedia/bookings/data/flights/FlightSearchParams;", Navigation.CAR_SEARCH_PARAMS, "Lcom/expedia/bookings/data/flights/FlightSearchResponse;", "flightSearch", "(Lcom/expedia/bookings/data/flights/FlightSearchParams;Lws3/x;)Lxs3/c;", "Lcom/expedia/bookings/data/flights/FlightCreateTripParams;", "Lcom/expedia/bookings/data/flights/FlightCreateTripResponse;", "createTrip", "(Lcom/expedia/bookings/data/flights/FlightCreateTripParams;Lws3/x;)Lxs3/c;", "Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest;", "", "flightSearchHydrateCache", "(Lcom/expedia/bookings/data/flights/FlightsCacheHydrateRequest;Lws3/x;)Lxs3/c;", "Ljava/lang/String;", "getEndpoint", "Lws3/y;", "getObserveOn", "()Lws3/y;", "getSubscribeOn", "Lcom/expedia/bookings/services/flights/FlightSearchApi;", "flightSearchApi$delegate", "Lkotlin/Lazy;", "getFlightSearchApi", "()Lcom/expedia/bookings/services/flights/FlightSearchApi;", "flightSearchApi", "Lcom/expedia/bookings/services/flights/FlightCreateTripApi;", "flightCreateTripApi$delegate", "getFlightCreateTripApi", "()Lcom/expedia/bookings/services/flights/FlightCreateTripApi;", "flightCreateTripApi", "createTripRequestSubscription", "Lxs3/c;", "getCreateTripRequestSubscription", "()Lxs3/c;", "setCreateTripRequestSubscription", "(Lxs3/c;)V", "flightSearchSubscription", "getFlightSearchSubscription", "setFlightSearchSubscription", "dropDownSearchApi$delegate", "getDropDownSearchApi", "dropDownSearchApi", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class FlightServicesProvider implements FlightServicesSource {
    private InterfaceC83962c createTripRequestSubscription;

    /* renamed from: dropDownSearchApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dropDownSearchApi;

    @NotNull
    private final String endpoint;

    /* renamed from: flightCreateTripApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightCreateTripApi;

    /* renamed from: flightSearchApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightSearchApi;
    private InterfaceC83962c flightSearchSubscription;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public FlightServicesProvider(@NotNull String endpoint, @NotNull final OkHttpClient okHttpClient, @NotNull final List<? extends Interceptor> interceptors, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.endpoint = endpoint;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.flightSearchApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: v63.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightServicesProvider.flightSearchApi_delegate$lambda$0(this.f314173d, okHttpClient, interceptors);
            }
        });
        this.flightCreateTripApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: v63.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightServicesProvider.flightCreateTripApi_delegate$lambda$1(this.f314176d, okHttpClient, interceptors);
            }
        });
        this.dropDownSearchApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: v63.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightServicesProvider.dropDownSearchApi_delegate$lambda$2(this.f314179d, okHttpClient, interceptors);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightSearchApi dropDownSearchApi_delegate$lambda$2(FlightServicesProvider flightServicesProvider, OkHttpClient okHttpClient, List list) {
        return (FlightSearchApi) flightServicesProvider.getAdapter(okHttpClient, list, new JsonObjectConverterFactory()).create(FlightSearchApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightCreateTripApi flightCreateTripApi_delegate$lambda$1(FlightServicesProvider flightServicesProvider, OkHttpClient okHttpClient, List list) {
        GsonConverterFactory gsonConverterFactoryCreate = GsonConverterFactory.create(new C19428f().m53937e(DateTime.class, new DateTimeTypeAdapter()).m53935c());
        Intrinsics.checkNotNullExpressionValue(gsonConverterFactoryCreate, "create(...)");
        return (FlightCreateTripApi) flightServicesProvider.getAdapter(okHttpClient, list, gsonConverterFactoryCreate).create(FlightCreateTripApi.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightSearchApi flightSearchApi_delegate$lambda$0(FlightServicesProvider flightServicesProvider, OkHttpClient okHttpClient, List list) {
        GsonConverterFactory gsonConverterFactoryCreate = GsonConverterFactory.create(new C19428f().m53937e(DateTime.class, new DateTimeTypeAdapter()).m53938f(new ListAdapterFactory()).m53935c());
        Intrinsics.checkNotNullExpressionValue(gsonConverterFactoryCreate, "create(...)");
        return (FlightSearchApi) flightServicesProvider.getAdapter(okHttpClient, list, gsonConverterFactoryCreate).create(FlightSearchApi.class);
    }

    private final Retrofit getAdapter(OkHttpClient okHttpClient, List<? extends Interceptor> interceptors, Converter.Factory factory) {
        OkHttpClient.Builder builderNewBuilder = okHttpClient.newBuilder();
        Iterator<? extends Interceptor> it = interceptors.iterator();
        while (it.hasNext()) {
            builderNewBuilder.addInterceptor(it.next());
        }
        Retrofit retrofitBuild = new Retrofit.Builder().baseUrl(this.endpoint).addConverterFactory(factory).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(builderNewBuilder.build()).build();
        Intrinsics.checkNotNullExpressionValue(retrofitBuild, "build(...)");
        return retrofitBuild;
    }

    private final FlightSearchApi getDropDownSearchApi() {
        Object value = this.dropDownSearchApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FlightSearchApi) value;
    }

    private final FlightCreateTripApi getFlightCreateTripApi() {
        Object value = this.flightCreateTripApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FlightCreateTripApi) value;
    }

    private final FlightSearchApi getFlightSearchApi() {
        Object value = this.flightSearchApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FlightSearchApi) value;
    }

    private final String getLoggingHeadersForFlightSearchHydrateCache() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("requestQueryName", Constants.FLIGHTS_CACHE_HYDRATION_REQUEST_NAME);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.expedia.bookings.services.flights.FlightServicesSource
    @NotNull
    public InterfaceC83962c createTrip(@NotNull FlightCreateTripParams params, @NotNull InterfaceC80856x<FlightCreateTripResponse> observer) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC83962c createTripRequestSubscription = getCreateTripRequestSubscription();
        if (createTripRequestSubscription != null) {
            createTripRequestSubscription.dispose();
        }
        AbstractC80849q<FlightCreateTripResponse> abstractC80849qSubscribeOn = getFlightCreateTripApi().createTrip(params.getFlexEnabled(), params.queryParamsForOldCreateTrip(), params.getFeatureOverride(), params.getFareFamilyCode(), params.getFareFamilyCodeSecondLeg(), params.getFareFamilyTotalPrice(), params.getOldPriceFromSearch(), params.getNumberOfAdultTravelers(), params.getChildTravelerAge(), params.getInfantSeatingInLap()).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        InterfaceC83962c interfaceC83962cSubscribeObserver = ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
        setCreateTripRequestSubscription(interfaceC83962cSubscribeObserver);
        return interfaceC83962cSubscribeObserver;
    }

    @Override // com.expedia.bookings.services.flights.FlightServicesSource
    @NotNull
    public InterfaceC83962c flightRoutesSearch(@NotNull InterfaceC80856x<JSONObject> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        AbstractC80849q<JSONObject> abstractC80849qSubscribeOn = getDropDownSearchApi().flightRoutesSearch().observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
    }

    @Override // com.expedia.bookings.services.flights.FlightServicesSource
    @NotNull
    public InterfaceC83962c flightSearch(@NotNull FlightSearchParams params, @NotNull InterfaceC80856x<FlightSearchResponse> observer) {
        InterfaceC83962c interfaceC83962cSubscribeObserver;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC83962c flightSearchSubscription = getFlightSearchSubscription();
        if (flightSearchSubscription != null) {
            flightSearchSubscription.dispose();
        }
        if (params.getTripType() == FlightSearchParams.TripType.MULTI_DEST) {
            AbstractC80849q<FlightSearchResponse> abstractC80849qSubscribeOn = getFlightSearchApi().flightSearchMultiDestination(params.getFeatureOverride(), params.getMaxOfferCount(), params.toMDQueryMap()).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
            Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
            interfaceC83962cSubscribeObserver = ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
        } else {
            AbstractC80849q<FlightSearchResponse> abstractC80849qSubscribeOn2 = getFlightSearchApi().flightSearch(params.toQueryMap(), params.getChildren(), params.getFlightCabinClass(), params.getLegNo(), params.getSelectedOutboundLegId(), params.getFeatureOverride(), params.getMaxOfferCount()).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
            Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn2, "subscribeOn(...)");
            interfaceC83962cSubscribeObserver = ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn2, observer);
        }
        setFlightSearchSubscription(interfaceC83962cSubscribeObserver);
        return interfaceC83962cSubscribeObserver;
    }

    @Override // com.expedia.bookings.services.flights.FlightServicesSource
    @NotNull
    public InterfaceC83962c flightSearchHydrateCache(@NotNull FlightsCacheHydrateRequest params, @NotNull InterfaceC80856x<Unit> observer) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(observer, "observer");
        AbstractC80849q<Unit> abstractC80849qSubscribeOn = getFlightSearchApi().hydrateFlightSearchCache(params, getLoggingHeadersForFlightSearchHydrateCache()).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
    }

    @Override // com.expedia.bookings.services.flights.FlightServicesSource
    public InterfaceC83962c getCreateTripRequestSubscription() {
        return this.createTripRequestSubscription;
    }

    @NotNull
    public final String getEndpoint() {
        return this.endpoint;
    }

    @Override // com.expedia.bookings.services.flights.FlightServicesSource
    public InterfaceC83962c getFlightSearchSubscription() {
        return this.flightSearchSubscription;
    }

    @NotNull
    public final AbstractC80857y getObserveOn() {
        return this.observeOn;
    }

    @NotNull
    public final AbstractC80857y getSubscribeOn() {
        return this.subscribeOn;
    }

    @Override // com.expedia.bookings.services.flights.FlightServicesSource
    public void setCreateTripRequestSubscription(InterfaceC83962c interfaceC83962c) {
        this.createTripRequestSubscription = interfaceC83962c;
    }

    @Override // com.expedia.bookings.services.flights.FlightServicesSource
    public void setFlightSearchSubscription(InterfaceC83962c interfaceC83962c) {
        this.flightSearchSubscription = interfaceC83962c;
    }
}
