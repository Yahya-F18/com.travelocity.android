package com.expedia.bookings.dagger;

import com.expedia.bookings.vac.AIAgentItemFactory;
import com.expedia.bookings.vac.AIAgentItemFactoryImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesAIAgentItemFactoryFactory implements InterfaceC86007c<AIAgentItemFactory> {
    private final InterfaceC83974a<AIAgentItemFactoryImpl> implProvider;

    public AppModule_ProvidesAIAgentItemFactoryFactory(InterfaceC83974a<AIAgentItemFactoryImpl> interfaceC83974a) {
        this.implProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesAIAgentItemFactoryFactory create(InterfaceC83974a<AIAgentItemFactoryImpl> interfaceC83974a) {
        return new AppModule_ProvidesAIAgentItemFactoryFactory(interfaceC83974a);
    }

    public static AIAgentItemFactory providesAIAgentItemFactory(AIAgentItemFactoryImpl aIAgentItemFactoryImpl) {
        return (AIAgentItemFactory) C86010f.m270122e(AppModule.INSTANCE.providesAIAgentItemFactory(aIAgentItemFactoryImpl));
    }

    @Override // xt3.InterfaceC83974a
    public AIAgentItemFactory get() {
        return providesAIAgentItemFactory(this.implProvider.get());
    }
}
