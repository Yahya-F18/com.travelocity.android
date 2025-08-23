package com.expedia.bookings.services.referral;

import com.expedia.bookings.data.referral.ReferralCodeParams;
import com.expedia.bookings.data.referral.ReferralCodeResponse;
import com.expedia.bookings.data.referral.ReferralConfigResponse;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import com.expedia.bookings.server.BexUrl;
import com.expedia.bookings.server.BexUrls;
import com.expedia.bookings.services.referral.ReferralCodeServiceProvider;
import com.google.gson.C19428f;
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

/* compiled from: ReferralCodeServiceProvider.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B7\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00022\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00160\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0018\u0010\"\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010!R\u001b\u0010(\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/services/referral/ReferralCodeServiceProvider;", "Lcom/expedia/bookings/services/referral/ReferralCodeServiceSource;", "", C20116a.f68531i, "Lokhttp3/OkHttpClient;", "okHttpClient", "Lokhttp3/Interceptor;", "interceptor", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Ljava/lang/String;Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;Lws3/y;Lws3/y;)V", "Lcom/expedia/bookings/data/referral/ReferralCodeParams;", "referralCodeParams", "Lws3/x;", "Lcom/expedia/bookings/data/referral/ReferralCodeResponse;", "observer", "Lxs3/c;", "getReferralCode", "(Lcom/expedia/bookings/data/referral/ReferralCodeParams;Lws3/x;)Lxs3/c;", "siteId", "Lcom/expedia/bookings/data/referral/ReferralConfigResponse;", "getReferralConfiguration", "(Ljava/lang/String;Lws3/x;)Lxs3/c;", "", "dispose", "()V", "Lws3/y;", "getObserveOn", "()Lws3/y;", "getSubscribeOn", "referralCodeSubscription", "Lxs3/c;", "referralConfigSubscription", "Lcom/expedia/bookings/services/referral/ReferralApi;", "referralApi$delegate", "Lkotlin/Lazy;", "getReferralApi", "()Lcom/expedia/bookings/services/referral/ReferralApi;", "referralApi", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ReferralCodeServiceProvider implements ReferralCodeServiceSource {

    @NotNull
    private final AbstractC80857y observeOn;

    /* renamed from: referralApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy referralApi;
    private InterfaceC83962c referralCodeSubscription;
    private InterfaceC83962c referralConfigSubscription;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public ReferralCodeServiceProvider(@BexUrl(url = BexUrls.f49119E3) @NotNull final String endpoint, @NotNull final OkHttpClient okHttpClient, @NotNull final Interceptor interceptor, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y observeOn, @RxScheduler(RxSchedulers.f48984IO) @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.referralApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: y63.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ReferralCodeServiceProvider.referralApi_delegate$lambda$0(endpoint, okHttpClient, interceptor);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ReferralApi referralApi_delegate$lambda$0(String str, OkHttpClient okHttpClient, Interceptor interceptor) {
        return (ReferralApi) new Retrofit.Builder().baseUrl(str).addConverterFactory(GsonConverterFactory.create(new C19428f().m53935c())).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).client(okHttpClient.newBuilder().addInterceptor(interceptor).build()).build().create(ReferralApi.class);
    }

    @Override // com.expedia.bookings.services.referral.ReferralCodeServiceSource
    public void dispose() {
        InterfaceC83962c interfaceC83962c = this.referralCodeSubscription;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        this.referralCodeSubscription = null;
        InterfaceC83962c interfaceC83962c2 = this.referralConfigSubscription;
        if (interfaceC83962c2 != null) {
            interfaceC83962c2.dispose();
        }
        this.referralConfigSubscription = null;
    }

    @NotNull
    public final AbstractC80857y getObserveOn() {
        return this.observeOn;
    }

    @NotNull
    public final ReferralApi getReferralApi() {
        Object value = this.referralApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ReferralApi) value;
    }

    @Override // com.expedia.bookings.services.referral.ReferralCodeServiceSource
    @NotNull
    public InterfaceC83962c getReferralCode(@NotNull ReferralCodeParams referralCodeParams, @NotNull InterfaceC80856x<ReferralCodeResponse> observer) {
        Intrinsics.checkNotNullParameter(referralCodeParams, "referralCodeParams");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC83962c interfaceC83962c = this.referralCodeSubscription;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        AbstractC80849q<ReferralCodeResponse> abstractC80849qSubscribeOn = getReferralApi().getReferralCode(referralCodeParams).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        InterfaceC83962c interfaceC83962cSubscribeObserver = ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
        this.referralCodeSubscription = interfaceC83962cSubscribeObserver;
        return interfaceC83962cSubscribeObserver;
    }

    @Override // com.expedia.bookings.services.referral.ReferralCodeServiceSource
    @NotNull
    public InterfaceC83962c getReferralConfiguration(@NotNull String siteId, @NotNull InterfaceC80856x<ReferralConfigResponse> observer) {
        Intrinsics.checkNotNullParameter(siteId, "siteId");
        Intrinsics.checkNotNullParameter(observer, "observer");
        InterfaceC83962c interfaceC83962c = this.referralConfigSubscription;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        AbstractC80849q<ReferralConfigResponse> abstractC80849qSubscribeOn = getReferralApi().getReferralConfigurationApi(siteId).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        InterfaceC83962c interfaceC83962cSubscribeObserver = ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
        this.referralConfigSubscription = interfaceC83962cSubscribeObserver;
        return interfaceC83962cSubscribeObserver;
    }

    @NotNull
    public final AbstractC80857y getSubscribeOn() {
        return this.subscribeOn;
    }
}
