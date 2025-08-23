package com.expedia.analytics.tracking.uisPrime;

import bk0.ViewMetadata;
import com.expedia.analytics.uisprime.UISPrimeEventStorage;
import com.expedia.bookings.utils.network.NetworkConnectionManager;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import zs3.InterfaceC88517g;

/* compiled from: UISPrimeService.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ9\u0010\u0017\u001a\u00020\u00162\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0012\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J;\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a0\u00192\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0012\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010 R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010!R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/analytics/tracking/uisPrime/UISPrimeServiceImpl;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeAPI;", "uisPrimeAPI", "", "appName", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/analytics/uisprime/UISPrimeEventStorage;", "uisPrimeEventStorage", "Lcom/expedia/bookings/utils/network/NetworkConnectionManager;", "networkConnectionManager", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeAPI;Ljava/lang/String;Lws3/y;Lws3/y;Lcom/expedia/analytics/uisprime/UISPrimeEventStorage;Lcom/expedia/bookings/utils/network/NetworkConnectionManager;)V", "", "Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", C20312i.f69494e, "traceIdOfTheView", "pageId", "Lbk0/d;", "viewMetadata", "", "logMicroMessages", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lbk0/d;)V", "Lws3/q;", "Lretrofit2/Response;", "", "logMicroMessagesObservable", "(Ljava/util/List;Ljava/lang/String;Lbk0/d;)Lws3/q;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeAPI;", "Ljava/lang/String;", "Lws3/y;", "Lcom/expedia/analytics/uisprime/UISPrimeEventStorage;", "Lcom/expedia/bookings/utils/network/NetworkConnectionManager;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UISPrimeServiceImpl implements UISPrimeService {

    @NotNull
    private final String appName;

    @NotNull
    private final NetworkConnectionManager networkConnectionManager;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    @NotNull
    private final UISPrimeAPI uisPrimeAPI;

    @NotNull
    private final UISPrimeEventStorage uisPrimeEventStorage;

    public UISPrimeServiceImpl(@NotNull UISPrimeAPI uisPrimeAPI, @NotNull String appName, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn, @NotNull UISPrimeEventStorage uisPrimeEventStorage, @NotNull NetworkConnectionManager networkConnectionManager) {
        Intrinsics.checkNotNullParameter(uisPrimeAPI, "uisPrimeAPI");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(uisPrimeEventStorage, "uisPrimeEventStorage");
        Intrinsics.checkNotNullParameter(networkConnectionManager, "networkConnectionManager");
        this.uisPrimeAPI = uisPrimeAPI;
        this.appName = appName;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.uisPrimeEventStorage = uisPrimeEventStorage;
        this.networkConnectionManager = networkConnectionManager;
    }

    @Override // com.expedia.analytics.tracking.uisPrime.UISPrimeService
    public void logMicroMessages(@NotNull List<AnalyticsMicroMessage> messages, @NotNull String traceIdOfTheView, String pageId, ViewMetadata viewMetadata) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(traceIdOfTheView, "traceIdOfTheView");
        UISPrimePayload uISPrimePayload = new UISPrimePayload(this.appName, traceIdOfTheView, messages);
        UISPrimeCallback uISPrimeCallback = new UISPrimeCallback(uISPrimePayload, pageId, this.uisPrimeEventStorage, null, 8, null);
        if (this.networkConnectionManager.getIsNetworkAvailable()) {
            this.uisPrimeAPI.log(uISPrimePayload, pageId, viewMetadata != null ? viewMetadata.getViewID() : null).enqueue(uISPrimeCallback);
        } else {
            this.uisPrimeEventStorage.store(uISPrimePayload, pageId, viewMetadata != null ? viewMetadata.getViewID() : null);
        }
    }

    @Override // com.expedia.analytics.tracking.uisPrime.UISPrimeService
    @NotNull
    public AbstractC80849q<Response<Object>> logMicroMessagesObservable(@NotNull List<AnalyticsMicroMessage> messages, @NotNull String traceIdOfTheView, ViewMetadata viewMetadata) {
        AbstractC80849q<Response<Object>> abstractC80849qSubscribeOn;
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(traceIdOfTheView, "traceIdOfTheView");
        final UISPrimePayload uISPrimePayload = new UISPrimePayload(this.appName, traceIdOfTheView, messages);
        if (this.networkConnectionManager.getIsNetworkAvailable()) {
            return (viewMetadata == null || (abstractC80849qSubscribeOn = this.uisPrimeAPI.logObservable(uISPrimePayload, viewMetadata.getViewID()).observeOn(this.observeOn).doOnError(new InterfaceC88517g() { // from class: com.expedia.analytics.tracking.uisPrime.UISPrimeServiceImpl$logMicroMessagesObservable$1$1
                @Override // zs3.InterfaceC88517g
                public final void accept(Throwable it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    UISPrimeEventStorage.DefaultImpls.store$default(this.this$0.uisPrimeEventStorage, uISPrimePayload, null, null, 6, null);
                }
            }).subscribeOn(this.subscribeOn)) == null) ? this.uisPrimeAPI.logObservable(uISPrimePayload, null) : abstractC80849qSubscribeOn;
        }
        UISPrimeEventStorage.DefaultImpls.store$default(this.uisPrimeEventStorage, uISPrimePayload, null, null, 6, null);
        AbstractC80849q<Response<Object>> abstractC80849qEmpty = AbstractC80849q.empty();
        Intrinsics.m123812g(abstractC80849qEmpty);
        return abstractC80849qEmpty;
    }
}
