package com.expedia.bookings.services;

import com.expedia.bookings.data.ShareResponse;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.bookings.server.BexUrl;
import com.expedia.bookings.server.BexUrls;
import com.expedia.trips.template.block.catalog.TripTakeOverBottomSheetBlock;
import com.google.gson.C19428f;
import com.salesforce.marketingcloud.config.C20116a;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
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

/* compiled from: GrowthSharingService.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ³\u0001\u0010\"\u001a\u00020!2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0010\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u00042\b\u0010\u001d\u001a\u0004\u0018\u00010\u00042\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016¢\u0006\u0004\b\"\u0010#J\r\u0010%\u001a\u00020$¢\u0006\u0004\b%\u0010&R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010'\u001a\u0004\b*\u0010)R$\u0010+\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001b\u00106\u001a\u0002018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u00067"}, m122960d2 = {"Lcom/expedia/bookings/services/GrowthSharingService;", "Lcom/expedia/bookings/services/GrowthShareInterface;", "Lokhttp3/Interceptor;", "interceptor", "", C20116a.f68531i, "Lokhttp3/OkHttpClient;", "okHttpClient", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Lokhttp3/Interceptor;Ljava/lang/String;Lokhttp3/OkHttpClient;Lws3/y;Lws3/y;)V", "screenType", C20314k.a.f69542n, "title", "brand", GrowthMobileProviderImpl.MESSAGE, "imageUrl", "urlParams", "mcicidParams", "", "deeplinkParams", "", "hasScreenshot", "lob", C20314k.a.f69530b, "siteId", "pos", "evaluatedBucketId", "Lws3/x;", "Lcom/expedia/bookings/data/ShareResponse;", "observer", "Lxs3/c;", TripTakeOverBottomSheetBlock.TripTakeOverBottomSheetBlockVM.DEEPLINK_ACTION_FLAG_VALUE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lws3/x;)Lxs3/c;", "", "cancel", "()V", "Lws3/y;", "getObserveOn", "()Lws3/y;", "getSubscribeOn", "subscription", "Lxs3/c;", "getSubscription", "()Lxs3/c;", "setSubscription", "(Lxs3/c;)V", "Lcom/expedia/bookings/services/GrowthShareApi;", "growthShareApi$delegate", "Lkotlin/Lazy;", "getGrowthShareApi", "()Lcom/expedia/bookings/services/GrowthShareApi;", "growthShareApi", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class GrowthSharingService implements GrowthShareInterface {

    /* renamed from: growthShareApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy growthShareApi;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;
    private InterfaceC83962c subscription;

    public GrowthSharingService(@NotNull final Interceptor interceptor, @BexUrl(url = BexUrls.GROWTH) @NotNull final String endpoint, @NotNull final OkHttpClient okHttpClient, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y observeOn, @RxScheduler(RxSchedulers.f48984IO) @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.growthShareApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.services.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GrowthSharingService.growthShareApi_delegate$lambda$0(endpoint, okHttpClient, interceptor);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GrowthShareApi growthShareApi_delegate$lambda$0(String str, OkHttpClient okHttpClient, Interceptor interceptor) {
        return (GrowthShareApi) new Retrofit.Builder().baseUrl(str).addConverterFactory(GsonConverterFactory.create(new C19428f().m53935c())).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(okHttpClient.newBuilder().addInterceptor(interceptor).build()).build().create(GrowthShareApi.class);
    }

    public final void cancel() {
        InterfaceC83962c interfaceC83962c = this.subscription;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
    }

    @NotNull
    public final GrowthShareApi getGrowthShareApi() {
        Object value = this.growthShareApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (GrowthShareApi) value;
    }

    @NotNull
    public final AbstractC80857y getObserveOn() {
        return this.observeOn;
    }

    @NotNull
    public final AbstractC80857y getSubscribeOn() {
        return this.subscribeOn;
    }

    public final InterfaceC83962c getSubscription() {
        return this.subscription;
    }

    public final void setSubscription(InterfaceC83962c interfaceC83962c) {
        this.subscription = interfaceC83962c;
    }

    @Override // com.expedia.bookings.services.GrowthShareInterface
    @NotNull
    public InterfaceC83962c share(@NotNull String endpoint, @NotNull String screenType, @NotNull String locale, String title, @NotNull String brand, String message, @NotNull String imageUrl, String urlParams, String mcicidParams, @NotNull Map<String, String> deeplinkParams, boolean hasScreenshot, @NotNull String lob, @NotNull String platform, @NotNull String siteId, @NotNull String pos, String evaluatedBucketId, @NotNull InterfaceC80856x<ShareResponse> observer) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(deeplinkParams, "deeplinkParams");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(siteId, "siteId");
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC83962c interfaceC83962c = this.subscription;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        AbstractC80849q<ShareResponse> abstractC80849qSubscribeOn = getGrowthShareApi().share(endpoint, screenType, locale, title, brand, message, imageUrl, urlParams, mcicidParams, hasScreenshot, lob, platform, siteId, pos, evaluatedBucketId, deeplinkParams).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        InterfaceC83962c interfaceC83962cSubscribeObserver = ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
        this.subscription = interfaceC83962cSubscribeObserver;
        return interfaceC83962cSubscribeObserver;
    }
}
