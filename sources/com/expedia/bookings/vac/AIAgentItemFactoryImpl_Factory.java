package com.expedia.bookings.vac;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import hg3.C32087a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class AIAgentItemFactoryImpl_Factory implements InterfaceC86007c<AIAgentItemFactoryImpl> {
    private final InterfaceC83974a<C32087a> aiAgentHelperProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlTestEvaluatorProvider;

    public AIAgentItemFactoryImpl_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<C32087a> interfaceC83974a3) {
        this.tnlTestEvaluatorProvider = interfaceC83974a;
        this.pointOfSaleSourceProvider = interfaceC83974a2;
        this.aiAgentHelperProvider = interfaceC83974a3;
    }

    public static AIAgentItemFactoryImpl_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a, InterfaceC83974a<PointOfSaleSource> interfaceC83974a2, InterfaceC83974a<C32087a> interfaceC83974a3) {
        return new AIAgentItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static AIAgentItemFactoryImpl newInstance(TnLEvaluator tnLEvaluator, PointOfSaleSource pointOfSaleSource, C32087a c32087a) {
        return new AIAgentItemFactoryImpl(tnLEvaluator, pointOfSaleSource, c32087a);
    }

    @Override // xt3.InterfaceC83974a
    public AIAgentItemFactoryImpl get() {
        return newInstance(this.tnlTestEvaluatorProvider.get(), this.pointOfSaleSourceProvider.get(), this.aiAgentHelperProvider.get());
    }
}
