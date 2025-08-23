package com.expedia.interceptors;

import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ShoppingLobInterceptor_Factory implements InterfaceC86007c<ShoppingLobInterceptor> {
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public ShoppingLobInterceptor_Factory(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        this.tnLEvaluatorProvider = interfaceC83974a;
    }

    public static ShoppingLobInterceptor_Factory create(InterfaceC83974a<TnLEvaluator> interfaceC83974a) {
        return new ShoppingLobInterceptor_Factory(interfaceC83974a);
    }

    public static ShoppingLobInterceptor newInstance(TnLEvaluator tnLEvaluator) {
        return new ShoppingLobInterceptor(tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public ShoppingLobInterceptor get() {
        return newInstance(this.tnLEvaluatorProvider.get());
    }
}
