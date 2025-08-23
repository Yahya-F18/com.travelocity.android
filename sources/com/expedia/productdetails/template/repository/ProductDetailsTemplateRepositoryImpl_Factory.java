package com.expedia.productdetails.template.repository;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.google.gson.C19427e;
import la.C43325c;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProductDetailsTemplateRepositoryImpl_Factory implements InterfaceC86007c<ProductDetailsTemplateRepositoryImpl> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<SystemEventLogger> loggerProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackingProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public ProductDetailsTemplateRepositoryImpl_Factory(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4, InterfaceC83974a<C19427e> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        this.clientProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
        this.loggerProvider = interfaceC83974a3;
        this.rumTrackingProvider = interfaceC83974a4;
        this.gsonProvider = interfaceC83974a5;
        this.tnLEvaluatorProvider = interfaceC83974a6;
    }

    public static ProductDetailsTemplateRepositoryImpl_Factory create(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a4, InterfaceC83974a<C19427e> interfaceC83974a5, InterfaceC83974a<TnLEvaluator> interfaceC83974a6) {
        return new ProductDetailsTemplateRepositoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static ProductDetailsTemplateRepositoryImpl newInstance(C43325c c43325c, BexApiContextInputProvider bexApiContextInputProvider, SystemEventLogger systemEventLogger, InterfaceC72640c0 interfaceC72640c0, C19427e c19427e, TnLEvaluator tnLEvaluator) {
        return new ProductDetailsTemplateRepositoryImpl(c43325c, bexApiContextInputProvider, systemEventLogger, interfaceC72640c0, c19427e, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public ProductDetailsTemplateRepositoryImpl get() {
        return newInstance(this.clientProvider.get(), this.contextProvider.get(), this.loggerProvider.get(), this.rumTrackingProvider.get(), this.gsonProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
