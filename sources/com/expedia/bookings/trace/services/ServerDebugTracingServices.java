package com.expedia.bookings.trace.services;

import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.trace.data.DebugTraceToken;
import com.expedia.bookings.trace.services.ServerDebugTracingServices;
import com.salesforce.marketingcloud.config.C20116a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import ut3.C76443a;
import vs3.C78305b;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: ServerDebugTracingServices.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/trace/services/ServerDebugTracingServices;", "", "", C20116a.f68531i, "<init>", "(Ljava/lang/String;)V", "Lws3/x;", "Lcom/expedia/bookings/trace/data/DebugTraceToken;", "observer", "Lxs3/c;", "getDebugTraceToken", "(Lws3/x;)Lxs3/c;", "Lcom/expedia/bookings/trace/services/ServerDebugTracingApi;", "serverDebugTracingApi$delegate", "Lkotlin/Lazy;", "getServerDebugTracingApi", "()Lcom/expedia/bookings/trace/services/ServerDebugTracingApi;", "serverDebugTracingApi", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ServerDebugTracingServices {
    public static final int $stable = 8;

    /* renamed from: serverDebugTracingApi$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy serverDebugTracingApi;

    /* JADX WARN: Multi-variable type inference failed */
    public ServerDebugTracingServices() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final ServerDebugTracingApi getServerDebugTracingApi() {
        Object value = this.serverDebugTracingApi.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ServerDebugTracingApi) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ServerDebugTracingApi serverDebugTracingApi_delegate$lambda$0(String str) {
        return (ServerDebugTracingApi) new Retrofit.Builder().baseUrl(str).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).addConverterFactory(GsonConverterFactory.create()).build().create(ServerDebugTracingApi.class);
    }

    @NotNull
    public final InterfaceC83962c getDebugTraceToken(@NotNull InterfaceC80856x<DebugTraceToken> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        AbstractC80849q<DebugTraceToken> abstractC80849qSubscribeOn = getServerDebugTracingApi().getDebugTraceToken().observeOn(C78305b.m245982b()).subscribeOn(C76443a.m239500d());
        Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
        return ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
    }

    public ServerDebugTracingServices(@NotNull final String endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.serverDebugTracingApi = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: a73.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ServerDebugTracingServices.serverDebugTracingApi_delegate$lambda$0(endpoint);
            }
        });
    }

    public /* synthetic */ ServerDebugTracingServices(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "https://lobot-api-java.us-east-1.prod.expedia.com/" : str);
    }
}
