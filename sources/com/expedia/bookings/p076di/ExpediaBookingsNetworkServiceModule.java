package com.expedia.bookings.p076di;

import com.expedia.bookings.data.abacus.AbacusResponse;
import com.expedia.bookings.data.abacus.PayloadDeserializer;
import com.expedia.bookings.data.template.TemplateContextProvider;
import com.expedia.bookings.server.BexInterceptor;
import com.expedia.bookings.server.BexInterceptors;
import com.expedia.bookings.server.BexUrl;
import com.expedia.bookings.server.BexUrls;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.AbacusApi;
import com.expedia.bookings.services.AccountSignInApi;
import com.expedia.bookings.services.JsonObjectConverterFactory;
import com.expedia.bookings.services.blacksmith.BlacksmithApi;
import com.expedia.bookings.services.crash.CrashReportingApi;
import com.expedia.bookings.services.homeawaysessionrefresh.HomeAwaySessionRefreshApi;
import com.expedia.bookings.services.onekey.OneKeyUserApi;
import com.expedia.bookings.services.template.TemplateApi;
import com.expedia.bookings.services.template.TemplateRemoteDataSource;
import com.expedia.bookings.services.template.TemplateRemoteDataSourceImpl;
import com.expedia.bookings.services.travelgraph.TravelGraphApi;
import com.expedia.bookings.services.trips.template.TripsTemplateApi;
import com.expedia.bookings.stories.StoriesApi;
import com.expedia.bookings.stories.StoriesService;
import com.expedia.bookings.stories.StoriesServiceImpl;
import com.google.gson.C19428f;
import com.salesforce.marketingcloud.config.C20116a;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;

/* compiled from: ExpediaBookingsNetworkServiceModule.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0007J \u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J(\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J(\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J \u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J \u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J*\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0001\u0010 \u001a\u00020\tH\u0007J \u0010!\u001a\u00020\"2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J \u0010#\u001a\u00020$2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007J\u0018\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020)H\u0007J\u0010\u0010*\u001a\u00020+2\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/di/ExpediaBookingsNetworkServiceModule;", "", "<init>", "()V", "provideAbacusApi", "Lcom/expedia/bookings/services/AbacusApi;", "client", "Lokhttp3/OkHttpClient;", "interceptor", "Lokhttp3/Interceptor;", C20116a.f68531i, "", "providesTemplateApi", "Lcom/expedia/bookings/services/template/TemplateApi;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "provideStoriesService", "Lcom/expedia/bookings/stories/StoriesService;", "impl", "Lcom/expedia/bookings/stories/StoriesServiceImpl;", "provideAccountSignInApi", "Lcom/expedia/bookings/services/AccountSignInApi;", "retrofitBuilder", "Lretrofit2/Retrofit$Builder;", "provideOneKeyUserApi", "Lcom/expedia/bookings/services/onekey/OneKeyUserApi;", "provideHomeAwaySessionRefreshApi", "Lcom/expedia/bookings/services/homeawaysessionrefresh/HomeAwaySessionRefreshApi;", "provideCrashReportingApi", "Lcom/expedia/bookings/services/crash/CrashReportingApi;", "provideTravelGraphApi", "Lcom/expedia/bookings/services/travelgraph/TravelGraphApi;", "tgInterceptor", "provideBlacksmithApi", "Lcom/expedia/bookings/services/blacksmith/BlacksmithApi;", "provideTripsTemplateApi", "Lcom/expedia/bookings/services/trips/template/TripsTemplateApi;", "provideTripsTemplateRemoteDataSource", "Lcom/expedia/bookings/services/template/TemplateRemoteDataSource;", "templateApi", "templateContextProvider", "Lcom/expedia/bookings/data/template/TemplateContextProvider;", "provideStoriesApi", "Lcom/expedia/bookings/stories/StoriesApi;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ExpediaBookingsNetworkServiceModule {

    @NotNull
    public static final ExpediaBookingsNetworkServiceModule INSTANCE = new ExpediaBookingsNetworkServiceModule();

    private ExpediaBookingsNetworkServiceModule() {
    }

    @NotNull
    public final AbacusApi provideAbacusApi(@NotNull OkHttpClient client, @NotNull Interceptor interceptor, @BexUrl(url = BexUrls.ABACUS) @NotNull String endpoint) throws SecurityException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Object objCreate = new Retrofit.Builder().baseUrl(endpoint).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).addConverterFactory(GsonConverterFactory.create(new C19428f().m53937e(AbacusResponse.class, new PayloadDeserializer()).m53935c())).client(client.newBuilder().addInterceptor(interceptor).build()).build().create(AbacusApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (AbacusApi) objCreate;
    }

    @NotNull
    public final AccountSignInApi provideAccountSignInApi(@NotNull OkHttpClient client, @NotNull Interceptor interceptor, @NotNull Retrofit.Builder retrofitBuilder, @NotNull EndpointProviderInterface endpointProvider) throws SecurityException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(retrofitBuilder, "retrofitBuilder");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Object objCreate = retrofitBuilder.baseUrl(endpointProvider.getE3EndpointUrl()).addConverterFactory(new JsonObjectConverterFactory()).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(client.newBuilder().addInterceptor(interceptor).build()).build().create(AccountSignInApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (AccountSignInApi) objCreate;
    }

    @NotNull
    public final BlacksmithApi provideBlacksmithApi(@NotNull EndpointProviderInterface endpointProvider, @NotNull OkHttpClient client, @NotNull Interceptor interceptor) throws SecurityException {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Object objCreate = new Retrofit.Builder().baseUrl(endpointProvider.getBlacksmithUrl()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(client.newBuilder().addInterceptor(interceptor).build()).build().create(BlacksmithApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (BlacksmithApi) objCreate;
    }

    @NotNull
    public final CrashReportingApi provideCrashReportingApi(@NotNull OkHttpClient client, @NotNull Interceptor interceptor, @NotNull EndpointProviderInterface endpointProvider) throws SecurityException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Object objCreate = new Retrofit.Builder().baseUrl(endpointProvider.getE3EndpointUrl()).addConverterFactory(GsonConverterFactory.create()).client(client.newBuilder().addInterceptor(interceptor).build()).build().create(CrashReportingApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (CrashReportingApi) objCreate;
    }

    @NotNull
    public final HomeAwaySessionRefreshApi provideHomeAwaySessionRefreshApi(@NotNull OkHttpClient client, @NotNull Interceptor interceptor, @NotNull EndpointProviderInterface endpointProvider) throws SecurityException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Object objCreate = new Retrofit.Builder().baseUrl(endpointProvider.getE3EndpointUrl()).addConverterFactory(GsonConverterFactory.create()).client(client.newBuilder().addInterceptor(interceptor).build()).build().create(HomeAwaySessionRefreshApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (HomeAwaySessionRefreshApi) objCreate;
    }

    @NotNull
    public final OneKeyUserApi provideOneKeyUserApi(@NotNull OkHttpClient client, @NotNull Interceptor interceptor, @NotNull Retrofit.Builder retrofitBuilder, @NotNull EndpointProviderInterface endpointProvider) throws SecurityException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(retrofitBuilder, "retrofitBuilder");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Object objCreate = retrofitBuilder.baseUrl(endpointProvider.getE3EndpointUrl()).addConverterFactory(GsonConverterFactory.create()).client(client.newBuilder().addInterceptor(interceptor).build()).build().create(OneKeyUserApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (OneKeyUserApi) objCreate;
    }

    @NotNull
    public final StoriesApi provideStoriesApi(@NotNull OkHttpClient client) throws SecurityException {
        Intrinsics.checkNotNullParameter(client, "client");
        Object objCreate = new Retrofit.Builder().baseUrl("https://ivm-poc.expedia.com/").addConverterFactory(GsonConverterFactory.create()).client(client.newBuilder().build()).build().create(StoriesApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (StoriesApi) objCreate;
    }

    @NotNull
    public final StoriesService provideStoriesService(@NotNull StoriesServiceImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final TravelGraphApi provideTravelGraphApi(@NotNull EndpointProviderInterface endpointProvider, @NotNull OkHttpClient client, @NotNull Interceptor interceptor, @BexInterceptor(BexInterceptors.TRAVEL_GRAPH) @NotNull Interceptor tgInterceptor) throws SecurityException {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(tgInterceptor, "tgInterceptor");
        Object objCreate = new Retrofit.Builder().baseUrl(endpointProvider.getE3EndpointUrl()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(client.newBuilder().addInterceptor(interceptor).addInterceptor(tgInterceptor).build()).build().create(TravelGraphApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (TravelGraphApi) objCreate;
    }

    @NotNull
    public final TripsTemplateApi provideTripsTemplateApi(@NotNull OkHttpClient client, @NotNull Interceptor interceptor, @NotNull EndpointProviderInterface endpointProvider) throws SecurityException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Object objCreate = new Retrofit.Builder().baseUrl(endpointProvider.getE3EndpointUrl()).addConverterFactory(GsonConverterFactory.create()).client(client.newBuilder().addInterceptor(interceptor).build()).build().create(TripsTemplateApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (TripsTemplateApi) objCreate;
    }

    @NotNull
    public final TemplateRemoteDataSource provideTripsTemplateRemoteDataSource(@NotNull TripsTemplateApi templateApi, @NotNull TemplateContextProvider templateContextProvider) {
        Intrinsics.checkNotNullParameter(templateApi, "templateApi");
        Intrinsics.checkNotNullParameter(templateContextProvider, "templateContextProvider");
        return new TemplateRemoteDataSourceImpl(templateApi, templateContextProvider);
    }

    @NotNull
    public final TemplateApi providesTemplateApi(@NotNull OkHttpClient client, @NotNull Interceptor interceptor, @NotNull EndpointProviderInterface endpointProvider) throws SecurityException {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Object objCreate = new Retrofit.Builder().baseUrl(endpointProvider.getE3EndpointUrl()).addConverterFactory(GsonConverterFactory.create()).client(client.newBuilder().addInterceptor(interceptor).callTimeout(5L, TimeUnit.SECONDS).build()).build().create(TemplateApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (TemplateApi) objCreate;
    }
}
