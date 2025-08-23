package com.expedia.bookings.services;

import com.expedia.bookings.data.trips.FlightStats;
import com.expedia.bookings.services.FlightStatsApi;
import com.google.gson.C19428f;
import com.salesforce.marketingcloud.config.C20116a;
import io.reactivex.rxjava3.observers.AbstractC35180d;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import ws3.AbstractC80857y;

/* compiled from: FlightStatsService.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u0014\u0010\t\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001bR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u001bR\u001b\u0010!\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/services/FlightStatsService;", "Lcom/expedia/bookings/services/IFlightStatsService;", "", C20116a.f68531i, "Lokhttp3/OkHttpClient;", "okHttpClient", "Lokhttp3/Interceptor;", "interceptor", "appId", "appKey", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Ljava/lang/String;Ljava/lang/String;Lws3/y;Lws3/y;)V", "carrierCode", "flightNumber", "Lorg/joda/time/DateTime;", "departureDate", "departureAirportCode", "Lio/reactivex/rxjava3/observers/d;", "Lcom/expedia/bookings/data/trips/FlightStats;", "observer", "", "getFlightStats", "(Ljava/lang/String;Ljava/lang/String;Lorg/joda/time/DateTime;Ljava/lang/String;Lio/reactivex/rxjava3/observers/d;)V", "Ljava/lang/String;", "Lws3/y;", "Lcom/expedia/bookings/services/FlightStatsApi;", "flightStatsApi$delegate", "Lkotlin/Lazy;", "getFlightStatsApi", "()Lcom/expedia/bookings/services/FlightStatsApi;", "flightStatsApi", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightStatsService implements IFlightStatsService {

    @NotNull
    private final String appId;

    @NotNull
    private final String appKey;

    /* renamed from: flightStatsApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightStatsApi;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public FlightStatsService(@NotNull final String endpoint, @NotNull final OkHttpClient okHttpClient, @NotNull final Interceptor interceptor, @NotNull String appId, @NotNull String appKey, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.appId = appId;
        this.appKey = appKey;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.flightStatsApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.services.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightStatsService.flightStatsApi_delegate$lambda$0(endpoint, okHttpClient, interceptor);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightStatsApi flightStatsApi_delegate$lambda$0(String str, OkHttpClient okHttpClient, Interceptor interceptor) {
        return (FlightStatsApi) new Retrofit.Builder().baseUrl(str).addConverterFactory(GsonConverterFactory.create(new C19428f().m53937e(DateTime.class, new DateTimeTypeAdapter()).m53935c())).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(okHttpClient.newBuilder().addInterceptor(interceptor).build()).build().create(FlightStatsApi.class);
    }

    private final FlightStatsApi getFlightStatsApi() {
        Object value = this.flightStatsApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FlightStatsApi) value;
    }

    @Override // com.expedia.bookings.services.IFlightStatsService
    public void getFlightStats(@NotNull String carrierCode, @NotNull String flightNumber, @NotNull DateTime departureDate, @NotNull String departureAirportCode, @NotNull AbstractC35180d<FlightStats> observer) {
        Intrinsics.checkNotNullParameter(carrierCode, "carrierCode");
        Intrinsics.checkNotNullParameter(flightNumber, "flightNumber");
        Intrinsics.checkNotNullParameter(departureDate, "departureDate");
        Intrinsics.checkNotNullParameter(departureAirportCode, "departureAirportCode");
        Intrinsics.checkNotNullParameter(observer, "observer");
        FlightStatsApi.DefaultImpls.getFlightStats$default(getFlightStatsApi(), carrierCode, flightNumber, String.valueOf(departureDate.getYear()), String.valueOf(departureDate.getMonthOfYear()), String.valueOf(departureDate.getDayOfMonth()), this.appId, this.appKey, departureAirportCode, null, null, 768, null).m255844n(this.observeOn).m255848s(this.subscribeOn).mo255791a(observer);
    }
}
