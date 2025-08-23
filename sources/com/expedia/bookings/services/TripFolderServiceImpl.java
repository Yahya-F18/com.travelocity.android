package com.expedia.bookings.services;

import com.expedia.bookings.data.abacus.AbacusUtils;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.salesforce.marketingcloud.config.C20116a;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;

/* compiled from: TripFolderServiceImpl.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\fH\u0016¢\u0006\u0004\b\"\u0010#J%\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\fH\u0016¢\u0006\u0004\b$\u0010%R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010&R\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010'R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010(R\u0014\u0010*\u001a\u00020)8\u0002X\u0082D¢\u0006\u0006\n\u0004\b*\u0010+R\u001b\u00101\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/services/TripFolderServiceImpl;", "Lcom/expedia/bookings/services/TripFolderService;", "", C20116a.f68531i, "Lokhttp3/OkHttpClient;", "okHttpClient", "Lokhttp3/Interceptor;", "interceptor", "satelliteInterceptor", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "clientKey", "Lws3/y;", "subscribeOn", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lokhttp3/Interceptor;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Ljava/lang/String;Lws3/y;)V", "", "isBucketedToBagOfThings", "()Z", "shouldUseConnectedTrips", "()Ljava/lang/Boolean;", "shareUrl", "getShareToken", "(Ljava/lang/String;)Ljava/lang/String;", "tripId", "pageId", "useCache", "Lws3/q;", "Lorg/json/JSONObject;", "getTripFolderDetailsWithTripId", "(Ljava/lang/String;Ljava/lang/String;Z)Lws3/q;", "email", "itineraryNumber", "scheduler", "addGuestBookedItinerary", "(Ljava/lang/String;Ljava/lang/String;Lws3/y;)Lws3/q;", "addSharedItineraryProducts", "(Ljava/lang/String;Lws3/y;)Lws3/q;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "Ljava/lang/String;", "Lws3/y;", "", "timeoutDuration", "J", "Lcom/expedia/bookings/services/TripFolderApi;", "tripFolderApi$delegate", "Lkotlin/Lazy;", "getTripFolderApi", "()Lcom/expedia/bookings/services/TripFolderApi;", "tripFolderApi", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TripFolderServiceImpl implements TripFolderService {

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final String clientKey;

    @NotNull
    private final AbstractC80857y subscribeOn;
    private final long timeoutDuration;

    /* renamed from: tripFolderApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tripFolderApi;

    public TripFolderServiceImpl(@NotNull final String endpoint, @NotNull final OkHttpClient okHttpClient, @NotNull final Interceptor interceptor, @NotNull final Interceptor satelliteInterceptor, @NotNull ABTestEvaluator abTestEvaluator, @NotNull String clientKey, @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(satelliteInterceptor, "satelliteInterceptor");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.abTestEvaluator = abTestEvaluator;
        this.clientKey = clientKey;
        this.subscribeOn = subscribeOn;
        this.timeoutDuration = 30L;
        this.tripFolderApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.services.q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TripFolderServiceImpl.tripFolderApi_delegate$lambda$0(endpoint, okHttpClient, interceptor, satelliteInterceptor);
            }
        });
    }

    private final String getShareToken(String shareUrl) {
        String strSubstring = shareUrl.substring(StringsKt.m130349s0(shareUrl, AgentHeaderCreator.AGENT_DIVIDER, 0, false, 6, null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    private final TripFolderApi getTripFolderApi() {
        Object value = this.tripFolderApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TripFolderApi) value;
    }

    private final boolean isBucketedToBagOfThings() {
        ABTestEvaluator aBTestEvaluator = this.abTestEvaluator;
        ABTest EBAndroidTripsBagOfThings = AbacusUtils.EBAndroidTripsBagOfThings;
        Intrinsics.checkNotNullExpressionValue(EBAndroidTripsBagOfThings, "EBAndroidTripsBagOfThings");
        return aBTestEvaluator.isVariant1(EBAndroidTripsBagOfThings);
    }

    private final Boolean shouldUseConnectedTrips() {
        if (isBucketedToBagOfThings()) {
            return Boolean.TRUE;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TripFolderApi tripFolderApi_delegate$lambda$0(String str, OkHttpClient okHttpClient, Interceptor interceptor, Interceptor interceptor2) {
        return (TripFolderApi) new Retrofit.Builder().baseUrl(str).addConverterFactory(new JsonObjectConverterFactory()).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(okHttpClient.newBuilder().addInterceptor(interceptor).addInterceptor(interceptor2).build()).build().create(TripFolderApi.class);
    }

    @Override // com.expedia.bookings.services.TripFolderService
    @NotNull
    public AbstractC80849q<JSONObject> addGuestBookedItinerary(@NotNull String email, @NotNull String itineraryNumber, @NotNull AbstractC80857y scheduler) throws JSONException {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(itineraryNumber, "itineraryNumber");
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("email", email);
        jSONObject.putOpt("itineraryNumber", itineraryNumber);
        AbstractC80849q<JSONObject> abstractC80849qSubscribeOn = getTripFolderApi().addGuestBookedItinerary(jSONObject).timeout(this.timeoutDuration, TimeUnit.SECONDS).subscribeOn(scheduler);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return abstractC80849qSubscribeOn;
    }

    @Override // com.expedia.bookings.services.TripFolderService
    @NotNull
    public AbstractC80849q<JSONObject> addSharedItineraryProducts(@NotNull String shareUrl, @NotNull AbstractC80857y scheduler) {
        Intrinsics.checkNotNullParameter(shareUrl, "shareUrl");
        Intrinsics.checkNotNullParameter(scheduler, "scheduler");
        AbstractC80849q<JSONObject> abstractC80849qSubscribeOn = getTripFolderApi().addSharedItineraryProducts(getShareToken(shareUrl)).timeout(this.timeoutDuration, TimeUnit.SECONDS).subscribeOn(scheduler);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return abstractC80849qSubscribeOn;
    }

    @Override // com.expedia.bookings.services.TripFolderService
    @NotNull
    public AbstractC80849q<JSONObject> getTripFolderDetailsWithTripId(@NotNull String tripId, @NotNull String pageId, boolean useCache) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        AbstractC80849q<JSONObject> abstractC80849qSubscribeOn = getTripFolderApi().getTripFolderDetailsWithTripId(tripId, this.clientKey, pageId, useCache, shouldUseConnectedTrips()).timeout(this.timeoutDuration, TimeUnit.SECONDS).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return abstractC80849qSubscribeOn;
    }
}
