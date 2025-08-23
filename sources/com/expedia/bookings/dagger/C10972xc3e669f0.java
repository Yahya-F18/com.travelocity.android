package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.analytics.legacy.cesc.CESCTrackingUtil;
import com.expedia.analytics.legacy.cesc.MatchHandler;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.PersistentCookieManager;
import com.google.gson.C19427e;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinTrackingModule_ProvideSharedPrefsCESCPersistence$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10972xc3e669f0 implements InterfaceC86007c<CESCTrackingUtil> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<MatchHandler> matchHandlerProvider;
    private final ItinTrackingModule module;
    private final InterfaceC83974a<PersistentCookieManager> persistentCookieManagerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public C10972xc3e669f0(ItinTrackingModule itinTrackingModule, InterfaceC83974a<C19427e> interfaceC83974a, InterfaceC83974a<PersistentCookieManager> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<Context> interfaceC83974a4, InterfaceC83974a<MatchHandler> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        this.module = itinTrackingModule;
        this.gsonProvider = interfaceC83974a;
        this.persistentCookieManagerProvider = interfaceC83974a2;
        this.endpointProvider = interfaceC83974a3;
        this.contextProvider = interfaceC83974a4;
        this.matchHandlerProvider = interfaceC83974a5;
        this.tnLEvaluatorProvider = interfaceC83974a6;
    }

    public static C10972xc3e669f0 create(ItinTrackingModule itinTrackingModule, InterfaceC83974a<C19427e> interfaceC83974a, InterfaceC83974a<PersistentCookieManager> interfaceC83974a2, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a3, InterfaceC83974a<Context> interfaceC83974a4, InterfaceC83974a<MatchHandler> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        return new C10972xc3e669f0(itinTrackingModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static CESCTrackingUtil provideSharedPrefsCESCPersistence$project_travelocityRelease(ItinTrackingModule itinTrackingModule, C19427e c19427e, PersistentCookieManager persistentCookieManager, EndpointProviderInterface endpointProviderInterface, Context context, MatchHandler matchHandler, TnLEvaluator tnLEvaluator) {
        return (CESCTrackingUtil) C86010f.m270122e(itinTrackingModule.provideSharedPrefsCESCPersistence$project_travelocityRelease(c19427e, persistentCookieManager, endpointProviderInterface, context, matchHandler, tnLEvaluator));
    }

    @Override // xt3.InterfaceC83974a
    public CESCTrackingUtil get() {
        return provideSharedPrefsCESCPersistence$project_travelocityRelease(this.module, this.gsonProvider.get(), this.persistentCookieManagerProvider.get(), this.endpointProvider.get(), this.contextProvider.get(), this.matchHandlerProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
