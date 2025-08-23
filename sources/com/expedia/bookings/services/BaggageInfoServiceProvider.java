package com.expedia.bookings.services;

import com.expedia.bookings.data.flights.BaggageInfoResponse;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.bookings.server.BexUrl;
import com.expedia.bookings.server.BexUrls;
import com.expedia.bookings.services.urgency.BaggageInfoServiceSource;
import com.expedia.cars.utils.Navigation;
import com.google.gson.C19428f;
import com.salesforce.marketingcloud.config.C20116a;
import java.util.ArrayList;
import java.util.HashMap;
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

/* compiled from: BaggageInfoServiceProvider.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B7\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJm\u0010\u0016\u001a\u00020\u00152N\u0010\u0011\u001aJ\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000ej\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u000f0\rj$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u000ej\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002`\u000f`\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u001b\u0010!\u001a\u00020\u001c8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R$\u0010\"\u001a\u0004\u0018\u00010\u00158\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/services/BaggageInfoServiceProvider;", "Lcom/expedia/bookings/services/urgency/BaggageInfoServiceSource;", "", C20116a.f68531i, "Lokhttp3/OkHttpClient;", "okHttpClient", "Lokhttp3/Interceptor;", "interceptor", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lws3/y;Lws3/y;)V", "Ljava/util/ArrayList;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Lkotlin/collections/ArrayList;", Navigation.CAR_SEARCH_PARAMS, "Lws3/x;", "Lcom/expedia/bookings/data/flights/BaggageInfoResponse;", "observer", "Lxs3/c;", "getBaggageInfo", "(Ljava/util/ArrayList;Lws3/x;)Lxs3/c;", "Lws3/y;", "getObserveOn", "()Lws3/y;", "getSubscribeOn", "Lcom/expedia/bookings/services/BaggageApi;", "baggageApi$delegate", "Lkotlin/Lazy;", "getBaggageApi", "()Lcom/expedia/bookings/services/BaggageApi;", "baggageApi", "baggageInfoSubscription", "Lxs3/c;", "getBaggageInfoSubscription", "()Lxs3/c;", "setBaggageInfoSubscription", "(Lxs3/c;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class BaggageInfoServiceProvider implements BaggageInfoServiceSource {

    /* renamed from: baggageApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy baggageApi;
    private InterfaceC83962c baggageInfoSubscription;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public BaggageInfoServiceProvider(@BexUrl(url = BexUrls.f49119E3) @NotNull final String endpoint, @NotNull final OkHttpClient okHttpClient, @NotNull final Interceptor interceptor, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y observeOn, @RxScheduler(RxSchedulers.f48984IO) @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.baggageApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.services.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaggageInfoServiceProvider.baggageApi_delegate$lambda$0(endpoint, okHttpClient, interceptor);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BaggageApi baggageApi_delegate$lambda$0(String str, OkHttpClient okHttpClient, Interceptor interceptor) {
        return (BaggageApi) new Retrofit.Builder().baseUrl(str).addConverterFactory(GsonConverterFactory.create(new C19428f().m53935c())).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(okHttpClient.newBuilder().addInterceptor(interceptor).build()).build().create(BaggageApi.class);
    }

    @NotNull
    public final BaggageApi getBaggageApi() {
        Object value = this.baggageApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (BaggageApi) value;
    }

    @Override // com.expedia.bookings.services.urgency.BaggageInfoServiceSource
    @NotNull
    public InterfaceC83962c getBaggageInfo(@NotNull ArrayList<HashMap<String, String>> params, @NotNull InterfaceC80856x<BaggageInfoResponse> observer) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC83962c baggageInfoSubscription = getBaggageInfoSubscription();
        if (baggageInfoSubscription != null) {
            baggageInfoSubscription.dispose();
        }
        AbstractC80849q<BaggageInfoResponse> abstractC80849qSubscribeOn = getBaggageApi().baggageInfo(params).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        InterfaceC83962c interfaceC83962cSubscribeObserver = ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
        setBaggageInfoSubscription(interfaceC83962cSubscribeObserver);
        return interfaceC83962cSubscribeObserver;
    }

    @Override // com.expedia.bookings.services.urgency.BaggageInfoServiceSource
    public InterfaceC83962c getBaggageInfoSubscription() {
        return this.baggageInfoSubscription;
    }

    @NotNull
    public final AbstractC80857y getObserveOn() {
        return this.observeOn;
    }

    @NotNull
    public final AbstractC80857y getSubscribeOn() {
        return this.subscribeOn;
    }

    @Override // com.expedia.bookings.services.urgency.BaggageInfoServiceSource
    public void setBaggageInfoSubscription(InterfaceC83962c interfaceC83962c) {
        this.baggageInfoSubscription = interfaceC83962c;
    }
}
