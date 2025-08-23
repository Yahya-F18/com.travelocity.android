package com.expedia.bookings.services.flights;

import com.expedia.bookings.data.flights.RichContentRequest;
import com.expedia.bookings.data.flights.RichContentResponse;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.services.DateTimeTypeAdapter;
import com.expedia.bookings.services.flights.FlightRichContentService;
import com.google.gson.C19427e;
import com.google.gson.C19428f;
import com.salesforce.marketingcloud.config.C20116a;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.CookieJar;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: FlightRichContentService.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001a\u001a\u0004\b\u001d\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R$\u0010$\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/services/flights/FlightRichContentService;", "", "", C20116a.f68531i, "Lokhttp3/OkHttpClient;", "okHttpClient", "", "Lokhttp3/Interceptor;", "interceptors", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Ljava/util/List;Lws3/y;Lws3/y;)V", "Lcom/expedia/bookings/data/flights/RichContentRequest;", "requestPayload", "Lws3/x;", "Lcom/expedia/bookings/data/flights/RichContentResponse;", "observer", "Lxs3/c;", "getRichContent", "(Lcom/expedia/bookings/data/flights/RichContentRequest;Lws3/x;)Lxs3/c;", "getFlightRichContent", "Ljava/lang/String;", "getEndpoint", "()Ljava/lang/String;", "Lws3/y;", "getObserveOn", "()Lws3/y;", "getSubscribeOn", "Lcom/expedia/bookings/services/flights/FlightRichContentApi;", "flightRichContentAPI$delegate", "Lkotlin/Lazy;", "getFlightRichContentAPI", "()Lcom/expedia/bookings/services/flights/FlightRichContentApi;", "flightRichContentAPI", "richContentSubscription", "Lxs3/c;", "getRichContentSubscription", "()Lxs3/c;", "setRichContentSubscription", "(Lxs3/c;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public class FlightRichContentService {

    @NotNull
    private final String endpoint;

    /* renamed from: flightRichContentAPI$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightRichContentAPI;

    @NotNull
    private final AbstractC80857y observeOn;
    private InterfaceC83962c richContentSubscription;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public FlightRichContentService(@NotNull String endpoint, @NotNull final OkHttpClient okHttpClient, @NotNull final List<? extends Interceptor> interceptors, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.endpoint = endpoint;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.flightRichContentAPI = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: v63.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightRichContentService.flightRichContentAPI_delegate$lambda$0(okHttpClient, interceptors, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightRichContentApi flightRichContentAPI_delegate$lambda$0(OkHttpClient okHttpClient, List list, FlightRichContentService flightRichContentService) {
        C19427e c19427eM53935c = new C19428f().m53937e(DateTime.class, new DateTimeTypeAdapter()).m53935c();
        OkHttpClient.Builder builderCookieJar = okHttpClient.newBuilder().cookieJar(CookieJar.NO_COOKIES);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            builderCookieJar.addInterceptor((Interceptor) it.next());
        }
        return (FlightRichContentApi) new Retrofit.Builder().baseUrl(flightRichContentService.endpoint).addConverterFactory(GsonConverterFactory.create(c19427eM53935c)).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(builderCookieJar.build()).build().create(FlightRichContentApi.class);
    }

    private final FlightRichContentApi getFlightRichContentAPI() {
        Object value = this.flightRichContentAPI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FlightRichContentApi) value;
    }

    private final InterfaceC83962c getRichContent(RichContentRequest requestPayload, InterfaceC80856x<RichContentResponse> observer) {
        AbstractC80849q<RichContentResponse> abstractC80849qSubscribeOn = getFlightRichContentAPI().richContent(requestPayload).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
    }

    @NotNull
    public final String getEndpoint() {
        return this.endpoint;
    }

    @NotNull
    public InterfaceC83962c getFlightRichContent(@NotNull RichContentRequest requestPayload, @NotNull InterfaceC80856x<RichContentResponse> observer) {
        Intrinsics.checkNotNullParameter(requestPayload, "requestPayload");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC83962c interfaceC83962c = this.richContentSubscription;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        InterfaceC83962c richContent = getRichContent(requestPayload, observer);
        this.richContentSubscription = richContent;
        Intrinsics.m123813h(richContent, "null cannot be cast to non-null type io.reactivex.rxjava3.disposables.Disposable");
        return richContent;
    }

    @NotNull
    public final AbstractC80857y getObserveOn() {
        return this.observeOn;
    }

    public final InterfaceC83962c getRichContentSubscription() {
        return this.richContentSubscription;
    }

    @NotNull
    public final AbstractC80857y getSubscribeOn() {
        return this.subscribeOn;
    }

    public final void setRichContentSubscription(InterfaceC83962c interfaceC83962c) {
        this.richContentSubscription = interfaceC83962c;
    }
}
