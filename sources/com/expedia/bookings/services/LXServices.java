package com.expedia.bookings.services;

import com.expedia.bookings.data.p075lx.LXCreateTripRequestParams;
import com.expedia.bookings.data.p075lx.LXCreateTripResponse;
import com.expedia.bookings.data.p075lx.LXReviewsParams;
import com.expedia.bookings.data.p075lx.LXReviewsResponse;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.google.gson.C19435m;
import com.salesforce.marketingcloud.config.C20116a;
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

/* compiled from: LXServices.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ%\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00180\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u001b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00180\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001cR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b \u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/services/LXServices;", "Lcom/expedia/bookings/services/ILXServices;", "", C20116a.f68531i, "Lokhttp3/OkHttpClient;", "okHttpClient", "Lokhttp3/Interceptor;", "interceptor", "uisPrimeTraceIdInterceptor", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lws3/y;Lws3/y;)V", "Lcom/expedia/bookings/data/lx/LXReviewsParams;", "lxReviewsParams", "Lws3/x;", "Lcom/expedia/bookings/data/lx/LXReviewsResponse;", "observer", "Lxs3/c;", "lxActivityReviews", "(Lcom/expedia/bookings/data/lx/LXReviewsParams;Lws3/x;)Lxs3/c;", "Lcom/expedia/bookings/data/lx/LXCreateTripRequestParams;", "createTripRequest", "Lcom/expedia/bookings/data/lx/LXCreateTripResponse;", "createTrip", "(Lcom/expedia/bookings/data/lx/LXCreateTripRequestParams;Lws3/x;)Lxs3/c;", "Lcom/google/gson/m;", "(Lcom/google/gson/m;Lws3/x;)Lxs3/c;", "Lws3/y;", "getObserveOn", "()Lws3/y;", "getSubscribeOn", "Lcom/expedia/bookings/services/LXApi;", "lxApi$delegate", "Lkotlin/Lazy;", "getLxApi", "()Lcom/expedia/bookings/services/LXApi;", "lxApi", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LXServices implements ILXServices {

    /* renamed from: lxApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy lxApi;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public LXServices(@NotNull final String endpoint, @NotNull final OkHttpClient okHttpClient, @NotNull final Interceptor interceptor, @NotNull final Interceptor uisPrimeTraceIdInterceptor, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(uisPrimeTraceIdInterceptor, "uisPrimeTraceIdInterceptor");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.lxApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.services.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXServices.lxApi_delegate$lambda$0(endpoint, okHttpClient, interceptor, uisPrimeTraceIdInterceptor);
            }
        });
    }

    private final LXApi getLxApi() {
        Object value = this.lxApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LXApi) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXApi lxApi_delegate$lambda$0(String str, OkHttpClient okHttpClient, Interceptor interceptor, Interceptor interceptor2) {
        return (LXApi) new Retrofit.Builder().baseUrl(str).client(okHttpClient.newBuilder().addInterceptor(interceptor).addInterceptor(interceptor2).build()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).build().create(LXApi.class);
    }

    @Override // com.expedia.bookings.services.ILXServices
    @NotNull
    public InterfaceC83962c createTrip(@NotNull LXCreateTripRequestParams createTripRequest, @NotNull InterfaceC80856x<LXCreateTripResponse> observer) {
        Intrinsics.checkNotNullParameter(createTripRequest, "createTripRequest");
        Intrinsics.checkNotNullParameter(observer, "observer");
        AbstractC80849q<LXCreateTripResponse> abstractC80849qSubscribeOn = getLxApi().createTrip(createTripRequest).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
    }

    @NotNull
    public final AbstractC80857y getObserveOn() {
        return this.observeOn;
    }

    @NotNull
    public final AbstractC80857y getSubscribeOn() {
        return this.subscribeOn;
    }

    @Override // com.expedia.bookings.services.ILXServices
    @NotNull
    public InterfaceC83962c lxActivityReviews(@NotNull LXReviewsParams lxReviewsParams, @NotNull InterfaceC80856x<LXReviewsResponse> observer) {
        Intrinsics.checkNotNullParameter(lxReviewsParams, "lxReviewsParams");
        Intrinsics.checkNotNullParameter(observer, "observer");
        AbstractC80849q<LXReviewsResponse> abstractC80849qSubscribeOn = getLxApi().activityComments(lxReviewsParams.getActivityId(), lxReviewsParams.getNumReviewsPerPage() * lxReviewsParams.getPageNumber(), lxReviewsParams.getNumReviewsPerPage() * (lxReviewsParams.getPageNumber() + 1)).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
    }

    @Override // com.expedia.bookings.services.ILXServices
    @NotNull
    public InterfaceC83962c createTrip(@NotNull C19435m createTripRequest, @NotNull InterfaceC80856x<LXCreateTripResponse> observer) {
        Intrinsics.checkNotNullParameter(createTripRequest, "createTripRequest");
        Intrinsics.checkNotNullParameter(observer, "observer");
        AbstractC80849q<LXCreateTripResponse> abstractC80849qSubscribeOn = getLxApi().createTripV1(createTripRequest).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
    }
}
