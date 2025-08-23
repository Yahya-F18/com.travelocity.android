package com.expedia.bookings.services;

import com.expedia.bookings.data.abacus.AbacusAndFeatureConfigResponse;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.platformfeatures.Log;
import com.expedia.bookings.platformfeatures.pos.IPOSInfoProvider;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import ws3.AbstractC80857y;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: AbacusServices.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ=\u0010\u0016\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001e¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/services/AbacusServices;", "Lcom/expedia/bookings/services/IAbacusServices;", "Lcom/expedia/bookings/services/AbacusApi;", "api", "Lws3/y;", "observeOn", "subscribeOn", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "posInfoProvider", "<init>", "(Lcom/expedia/bookings/services/AbacusApi;Lws3/y;Lws3/y;Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;)V", "", "timeout", "Ljava/util/concurrent/TimeUnit;", "timeUnit", "Lws3/x;", "Lcom/expedia/bookings/data/abacus/AbacusAndFeatureConfigResponse;", "observer", "Lkotlin/Function0;", "", "timeoutHandler", "Lxs3/c;", "evaluateAbTestAndFeatureConfig", "(JLjava/util/concurrent/TimeUnit;Lws3/x;Lkotlin/jvm/functions/Function0;)Lxs3/c;", "disposeObservable", "()V", "Lcom/expedia/bookings/services/AbacusApi;", "Lws3/y;", "Lcom/expedia/bookings/platformfeatures/pos/IPOSInfoProvider;", "evaluateAbTestAndFeatureConfigSubscription", "Lxs3/c;", "timeoutSubscription", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AbacusServices implements IAbacusServices {

    @NotNull
    private final AbacusApi api;
    private InterfaceC83962c evaluateAbTestAndFeatureConfigSubscription;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final IPOSInfoProvider posInfoProvider;

    @NotNull
    private final AbstractC80857y subscribeOn;
    private InterfaceC83962c timeoutSubscription;

    public AbacusServices(@NotNull AbacusApi api, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y observeOn, @RxScheduler(RxSchedulers.f48984IO) @NotNull AbstractC80857y subscribeOn, @NotNull IPOSInfoProvider posInfoProvider) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        Intrinsics.checkNotNullParameter(posInfoProvider, "posInfoProvider");
        this.api = api;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
        this.posInfoProvider = posInfoProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void evaluateAbTestAndFeatureConfig$lambda$0(Function0 function0) {
        Log.m41488d("ABACUS_DOWNLOAD: observe timeout");
        function0.invoke();
    }

    @Override // com.expedia.bookings.services.IAbacusServices
    public void disposeObservable() {
        InterfaceC83962c interfaceC83962c = this.evaluateAbTestAndFeatureConfigSubscription;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        this.evaluateAbTestAndFeatureConfigSubscription = null;
        InterfaceC83962c interfaceC83962c2 = this.timeoutSubscription;
        if (interfaceC83962c2 != null) {
            interfaceC83962c2.dispose();
        }
        this.timeoutSubscription = null;
    }

    @Override // com.expedia.bookings.services.IAbacusServices
    @NotNull
    public InterfaceC83962c evaluateAbTestAndFeatureConfig(long timeout, @NotNull TimeUnit timeUnit, @NotNull InterfaceC80856x<AbacusAndFeatureConfigResponse> observer, final Function0<Unit> timeoutHandler) {
        InterfaceC83962c interfaceC83962cSubscribeObserver;
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        Intrinsics.checkNotNullParameter(observer, "observer");
        int siteId = this.posInfoProvider.getSiteId();
        InterfaceC83962c interfaceC83962c = this.evaluateAbTestAndFeatureConfigSubscription;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        if (timeoutHandler != null) {
            this.timeoutSubscription = this.observeOn.mo84789f(new Runnable() { // from class: com.expedia.bookings.services.a
                @Override // java.lang.Runnable
                public final void run() {
                    AbacusServices.evaluateAbTestAndFeatureConfig$lambda$0(timeoutHandler);
                }
            }, timeout, timeUnit);
            Log.m41488d("ABACUS_DOWNLOAD: fetchAll observe " + timeout);
            AbstractC80849q<AbacusAndFeatureConfigResponse> abstractC80849qSubscribeOn = this.api.fetchAll(siteId).observeOn(this.observeOn).subscribeOn(this.subscribeOn);
            Intrinsics.checkNotNullExpressionValue(abstractC80849qSubscribeOn, "subscribeOn(...)");
            interfaceC83962cSubscribeObserver = ObservableExtensionsKt.subscribeObserver(abstractC80849qSubscribeOn, observer);
        } else {
            Log.m41488d("ABACUS_DOWNLOAD: fetchAll " + timeout);
            AbstractC80849q<AbacusAndFeatureConfigResponse> abstractC80849qTimeout = this.api.fetchAll(siteId).observeOn(this.observeOn).subscribeOn(this.subscribeOn).timeout(timeout, timeUnit);
            Intrinsics.checkNotNullExpressionValue(abstractC80849qTimeout, "timeout(...)");
            interfaceC83962cSubscribeObserver = ObservableExtensionsKt.subscribeObserver(abstractC80849qTimeout, observer);
        }
        this.evaluateAbTestAndFeatureConfigSubscription = interfaceC83962cSubscribeObserver;
        return interfaceC83962cSubscribeObserver;
    }
}
