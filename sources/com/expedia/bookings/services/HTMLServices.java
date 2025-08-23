package com.expedia.bookings.services;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import ws3.InterfaceC80851s;
import ws3.InterfaceC80852t;

/* compiled from: HTMLServices.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/services/HTMLServices;", "", "Lokhttp3/OkHttpClient;", "okHttpClient", "Lokhttp3/Interceptor;", "interceptor", "<init>", "(Lokhttp3/OkHttpClient;Lokhttp3/Interceptor;)V", "Lokhttp3/HttpUrl;", "url", "", "referrerURL", "Lws3/q;", "getPageIDHeader", "(Lokhttp3/HttpUrl;Ljava/lang/String;)Lws3/q;", "client", "Lokhttp3/OkHttpClient;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HTMLServices {

    @NotNull
    private final OkHttpClient client;

    public HTMLServices(@NotNull OkHttpClient okHttpClient, @NotNull Interceptor interceptor) {
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.client = okHttpClient.newBuilder().addInterceptor(interceptor).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getPageIDHeader$lambda$1(HTMLServices hTMLServices, Request request, final InterfaceC80851s observable) {
        Intrinsics.checkNotNullParameter(observable, "observable");
        FirebasePerfOkHttpClient.enqueue(hTMLServices.client.newCall(request), new Callback() { // from class: com.expedia.bookings.services.HTMLServices$getPageIDHeader$2$1
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException e14) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(e14, "e");
                observable.onError(e14);
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) {
                Intrinsics.checkNotNullParameter(call, "call");
                Intrinsics.checkNotNullParameter(response, "response");
                String str = response.headers().get("x-page-id");
                if (str == null) {
                    str = "";
                }
                observable.onNext(str);
                observable.onComplete();
            }
        });
    }

    @NotNull
    public final AbstractC80849q<String> getPageIDHeader(@NotNull HttpUrl url, String referrerURL) {
        Intrinsics.checkNotNullParameter(url, "url");
        Request.Builder builderUrl = new Request.Builder().url(url);
        if (referrerURL != null) {
            builderUrl.addHeader("referer", referrerURL);
        }
        final Request requestBuild = builderUrl.build();
        AbstractC80849q<String> abstractC80849qCreate = AbstractC80849q.create(new InterfaceC80852t() { // from class: com.expedia.bookings.services.j
            @Override // ws3.InterfaceC80852t
            /* renamed from: a */
            public final void mo40269a(InterfaceC80851s interfaceC80851s) {
                HTMLServices.getPageIDHeader$lambda$1(this.f49155a, requestBuild, interfaceC80851s);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC80849qCreate, "create(...)");
        return abstractC80849qCreate;
    }
}
