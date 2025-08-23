package com.expedia.bookings.services;

import com.activeandroid.Configuration;
import com.expedia.bookings.data.GaiaSuggestion;
import com.expedia.bookings.data.GaiaSuggestionRequest;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.SuggestionV4Response;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.bookings.server.BexInterceptor;
import com.expedia.bookings.server.BexInterceptors;
import com.expedia.bookings.server.BexUrl;
import com.expedia.bookings.server.BexUrls;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.analytics.Analytics;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.Navigation;
import com.expedia.cars.utils.ReqResponseLog;
import com.google.gson.C19428f;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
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
import zs3.InterfaceC88525o;

/* compiled from: SuggestionV4Services.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B]\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0001\u0010\t\u001a\u00020\u0007\u0012\b\b\u0001\u0010\n\u001a\u00020\u0007\u0012\b\b\u0001\u0010\f\u001a\u00020\u000b\u0012\b\b\u0001\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J5\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"0\u00132\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b$\u0010%J;\u0010)\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&2\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00192\u0006\u0010(\u001a\u00020\u0002H\u0016¢\u0006\u0004\b)\u0010*J;\u0010-\u001a\u00020\u001d2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&2\u0006\u0010,\u001a\u00020+2\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u0019H\u0016¢\u0006\u0004\b-\u0010.J%\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b/\u00100J\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b1\u0010\u0016Jm\u00106\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010,\u001a\u00020+2\u0006\u0010'\u001a\u00020&2\u0006\u00102\u001a\u00020\u00022\u0006\u00103\u001a\u00020\u00022\n\b\u0002\u00104\u001a\u0004\u0018\u00010+2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0002H\u0004¢\u0006\u0004\b6\u00107R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u00108R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00108R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00109R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010<\u001a\u0004\bB\u0010CR\u0018\u0010E\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006G"}, m122960d2 = {"Lcom/expedia/bookings/services/SuggestionV4Services;", "Lcom/expedia/bookings/services/ISuggestionV4Services;", "", "essEndpoint", "gaiaEndPoint", "Lokhttp3/OkHttpClient;", "okHttpClient", "Lokhttp3/Interceptor;", "interceptor", "essInterceptor", "gaiaInterceptor", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lws3/y;Lws3/y;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)V", "query", "Lws3/q;", "Lcom/expedia/bookings/data/SuggestionV4Response;", "getLxSuggestionsV4", "(Ljava/lang/String;)Lws3/q;", "getHotelSuggestionsV4", "regionId", "Lws3/x;", "", "Lcom/expedia/bookings/data/SuggestionV4;", "observer", "Lxs3/c;", "getHotelNameSuggestionsV4", "(Ljava/lang/String;Ljava/lang/String;Lws3/x;)Lxs3/c;", "Lcom/expedia/bookings/data/GaiaSuggestionRequest;", ReqResponseLog.KEY_REQUEST, "", "Lcom/expedia/bookings/data/GaiaSuggestion;", "suggestNearbyGaia", "(Lcom/expedia/bookings/data/GaiaSuggestionRequest;)Lws3/q;", "", Navigation.NAV_IS_DEST_KEY, "packageType", "suggestPackagesV4", "(Ljava/lang/String;ZLws3/x;Ljava/lang/String;)Lxs3/c;", "", "suggestType", "getAirports", "(Ljava/lang/String;ZILws3/x;)Lxs3/c;", "getCarSuggestions", "(Ljava/lang/String;Z)Lws3/q;", "getCitySuggestionsV4", "features", CarConstants.KEY_LINE_OF_BUSINESS, "maxResults", "abTest", "suggestV4", "(Ljava/lang/String;IZLjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lws3/q;", "Lws3/y;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "Lcom/expedia/bookings/services/SuggestApi;", "suggestApi$delegate", "Lkotlin/Lazy;", "getSuggestApi", "()Lcom/expedia/bookings/services/SuggestApi;", "suggestApi", "Lcom/expedia/bookings/services/GaiaSuggestApi;", "gaiaSuggestApi$delegate", "getGaiaSuggestApi", "()Lcom/expedia/bookings/services/GaiaSuggestApi;", "gaiaSuggestApi", "airportSuggestionSubscription", "Lxs3/c;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class SuggestionV4Services implements ISuggestionV4Services {

    @NotNull
    private final ABTestEvaluator abTestEvaluator;
    private InterfaceC83962c airportSuggestionSubscription;

    /* renamed from: gaiaSuggestApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy gaiaSuggestApi;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    /* renamed from: suggestApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy suggestApi;

    public SuggestionV4Services(@BexUrl(url = BexUrls.ESS) @NotNull final String essEndpoint, @BexUrl(url = BexUrls.GAIA) @NotNull final String gaiaEndPoint, @NotNull final OkHttpClient okHttpClient, @NotNull final Interceptor interceptor, @BexInterceptor(BexInterceptors.ESS) @NotNull final Interceptor essInterceptor, @BexInterceptor(BexInterceptors.GAIA) @NotNull final Interceptor gaiaInterceptor, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y observeOn, @RxScheduler(RxSchedulers.f48984IO) @NotNull AbstractC80857y subscribeOn, @NotNull ABTestEvaluator abTestEvaluator) {
        Intrinsics.checkNotNullParameter(essEndpoint, "essEndpoint");
        Intrinsics.checkNotNullParameter(gaiaEndPoint, "gaiaEndPoint");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(essInterceptor, "essInterceptor");
        Intrinsics.checkNotNullParameter(gaiaInterceptor, "gaiaInterceptor");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.abTestEvaluator = abTestEvaluator;
        this.suggestApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.services.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SuggestionV4Services.suggestApi_delegate$lambda$0(essEndpoint, okHttpClient, interceptor, essInterceptor);
            }
        });
        this.gaiaSuggestApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.services.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SuggestionV4Services.gaiaSuggestApi_delegate$lambda$1(gaiaEndPoint, okHttpClient, gaiaInterceptor, interceptor);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GaiaSuggestApi gaiaSuggestApi_delegate$lambda$1(String str, OkHttpClient okHttpClient, Interceptor interceptor, Interceptor interceptor2) {
        return (GaiaSuggestApi) new Retrofit.Builder().baseUrl(str).addConverterFactory(GsonConverterFactory.create(new C19428f().m53935c())).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(okHttpClient.newBuilder().addInterceptor(interceptor).addInterceptor(interceptor2).build()).build().create(GaiaSuggestApi.class);
    }

    private final GaiaSuggestApi getGaiaSuggestApi() {
        Object value = this.gaiaSuggestApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (GaiaSuggestApi) value;
    }

    private final SuggestApi getSuggestApi() {
        Object value = this.suggestApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SuggestApi) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SuggestApi suggestApi_delegate$lambda$0(String str, OkHttpClient okHttpClient, Interceptor interceptor, Interceptor interceptor2) {
        return (SuggestApi) new Retrofit.Builder().baseUrl(str).addConverterFactory(GsonConverterFactory.create(new C19428f().m53935c())).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(okHttpClient.newBuilder().addInterceptor(interceptor).addInterceptor(interceptor2).build()).build().create(SuggestApi.class);
    }

    public static /* synthetic */ AbstractC80849q suggestV4$default(SuggestionV4Services suggestionV4Services, String str, int i14, boolean z14, String str2, String str3, Integer num, String str4, String str5, String str6, int i15, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: suggestV4");
        }
        if ((i15 & 32) != 0) {
            num = null;
        }
        if ((i15 & 64) != 0) {
            str4 = null;
        }
        if ((i15 & 128) != 0) {
            str5 = null;
        }
        if ((i15 & 256) != 0) {
            str6 = null;
        }
        return suggestionV4Services.suggestV4(str, i14, z14, str2, str3, num, str4, str5, str6);
    }

    @Override // com.expedia.bookings.services.ISuggestionV4Services
    @NotNull
    public InterfaceC83962c getAirports(@NotNull String query, boolean isDest, int suggestType, @NotNull InterfaceC80856x<List<SuggestionV4>> observer) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC83962c interfaceC83962c = this.airportSuggestionSubscription;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        AbstractC80849q map = suggestV4$default(this, query, suggestType, isDest, "ta_hierarchy|nearby_airport|consistent_display", "FLIGHTS", null, null, null, null, 480, null).observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.bookings.services.SuggestionV4Services.getAirports.1
            @Override // zs3.InterfaceC88525o
            public final List<SuggestionV4> apply(SuggestionV4Response response) {
                Intrinsics.checkNotNullParameter(response, "response");
                List<SuggestionV4> list = response.suggestions;
                return list == null ? C41063f.m123527n() : list;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        InterfaceC83962c interfaceC83962cSubscribeObserver = ObservableExtensionsKt.subscribeObserver(map, observer);
        this.airportSuggestionSubscription = interfaceC83962cSubscribeObserver;
        Intrinsics.m123813h(interfaceC83962cSubscribeObserver, "null cannot be cast to non-null type io.reactivex.rxjava3.disposables.Disposable");
        return interfaceC83962cSubscribeObserver;
    }

    @Override // com.expedia.bookings.services.ISuggestionV4Services
    @NotNull
    public AbstractC80849q<SuggestionV4Response> getCarSuggestions(@NotNull String query, boolean isDest) {
        Intrinsics.checkNotNullParameter(query, "query");
        AbstractC80849q<SuggestionV4Response> abstractC80849qSubscribeOn = suggestV4$default(this, query, 1583, isDest, "postal_code|cars_rental|carsclickpopularity|consistent_display", Analytics.CARS_LOB, null, null, null, null, 480, null).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return abstractC80849qSubscribeOn;
    }

    @Override // com.expedia.bookings.services.ISuggestionV4Services
    @NotNull
    public AbstractC80849q<SuggestionV4Response> getCitySuggestionsV4(@NotNull String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        AbstractC80849q<SuggestionV4Response> abstractC80849qSubscribeOn = suggestV4$default(this, query, 6, false, "google|consistent_display", "HOTELS", null, null, null, null, 480, null).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return abstractC80849qSubscribeOn;
    }

    @Override // com.expedia.bookings.services.ISuggestionV4Services
    @NotNull
    public InterfaceC83962c getHotelNameSuggestionsV4(@NotNull String query, String regionId, @NotNull InterfaceC80856x<List<SuggestionV4>> observer) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(observer, "observer");
        AbstractC80849q map = suggestV4$default(this, query, 128, false, "consistent_display", "HOTELS", null, null, regionId, null, 352, null).observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.bookings.services.SuggestionV4Services.getHotelNameSuggestionsV4.1
            @Override // zs3.InterfaceC88525o
            public final List<SuggestionV4> apply(SuggestionV4Response response) {
                Intrinsics.checkNotNullParameter(response, "response");
                List<SuggestionV4> list = response.suggestions;
                return list == null ? C41063f.m123527n() : list;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return ObservableExtensionsKt.subscribeObserver(map, observer);
    }

    @Override // com.expedia.bookings.services.ISuggestionV4Services
    @NotNull
    public AbstractC80849q<SuggestionV4Response> getHotelSuggestionsV4(@NotNull String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        AbstractC80849q<SuggestionV4Response> abstractC80849qSubscribeOn = suggestV4$default(this, query, 2047, false, "ta_hierarchy|google|consistent_display", "HOTELS", null, null, null, null, 480, null).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return abstractC80849qSubscribeOn;
    }

    @Override // com.expedia.bookings.services.ISuggestionV4Services
    @NotNull
    public AbstractC80849q<SuggestionV4Response> getLxSuggestionsV4(@NotNull String query) {
        Intrinsics.checkNotNullParameter(query, "query");
        AbstractC80849q<SuggestionV4Response> abstractC80849qSubscribeOn = suggestV4$default(this, query, 287, false, "ta_hierarchy|consistent_display", "ACTIVITIES", null, null, null, null, 480, null).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return abstractC80849qSubscribeOn;
    }

    @Override // com.expedia.bookings.services.ISuggestionV4Services
    @NotNull
    public AbstractC80849q<List<GaiaSuggestion>> suggestNearbyGaia(@NotNull GaiaSuggestionRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        AbstractC80849q<List<GaiaSuggestion>> abstractC80849qSubscribeOn = getGaiaSuggestApi().gaiaNearBy(Double.valueOf(request.getLat()), Double.valueOf(request.getLng()), 2, request.getLob(), request.getSortType(), request.getLocale(), Integer.valueOf(request.getSiteId()), request.getMisForRealWorldEnabled() ? "rwg" : Configuration.SQL_PARSER_LEGACY).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        AbstractC80849q map = abstractC80849qSubscribeOn.map(new InterfaceC88525o() { // from class: com.expedia.bookings.services.SuggestionV4Services.suggestNearbyGaia.1
            @Override // zs3.InterfaceC88525o
            public final List<GaiaSuggestion> apply(List<GaiaSuggestion> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return CollectionsKt.m123358t1(it);
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // com.expedia.bookings.services.ISuggestionV4Services
    @NotNull
    public InterfaceC83962c suggestPackagesV4(@NotNull String query, boolean isDest, @NotNull InterfaceC80856x<List<SuggestionV4>> observer, @NotNull String packageType) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        AbstractC80849q map = suggestV4$default(this, query, 863, isDest, "ta_hierarchy|consistent_display", Constants.PACKAGES_LOB_SURVEY, null, packageType, null, "11996.1", 160, null).observeOn(this.observeOn).subscribeOn(this.subscribeOn).map(new InterfaceC88525o() { // from class: com.expedia.bookings.services.SuggestionV4Services.suggestPackagesV4.1
            @Override // zs3.InterfaceC88525o
            public final List<SuggestionV4> apply(SuggestionV4Response response) {
                Intrinsics.checkNotNullParameter(response, "response");
                List<SuggestionV4> list = response.suggestions;
                return list == null ? C41063f.m123527n() : list;
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return ObservableExtensionsKt.subscribeObserver(map, observer);
    }

    @NotNull
    public final AbstractC80849q<SuggestionV4Response> suggestV4(@NotNull String query, int suggestType, boolean isDest, @NotNull String features, @NotNull String lineOfBusiness, Integer maxResults, String packageType, String regionId, String abTest) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(features, "features");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        AbstractC80849q<SuggestionV4Response> abstractC80849qSuggestV4 = getSuggestApi().suggestV4(query, suggestType, isDest, features, lineOfBusiness, maxResults, packageType, regionId, abTest);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSuggestV4, "suggestV4(...)");
        return abstractC80849qSuggestV4;
    }
}
