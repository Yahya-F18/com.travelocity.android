package com.expedia.bookings.loyalty;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.services.onekey.OneKeyUserRepo;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.coroutines.CoroutineContext;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class OneKeyUserImpl_Factory implements InterfaceC86007c<OneKeyUserImpl> {
    private final InterfaceC83974a<CoroutineContext> dispatcherProvider;
    private final InterfaceC83974a<OneKeyUserRepo> oneKeyUserRepoProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;

    public OneKeyUserImpl_Factory(InterfaceC83974a<OneKeyUserRepo> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<CoroutineContext> interfaceC83974a5) {
        this.oneKeyUserRepoProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.pointOfSaleSourceProvider = interfaceC83974a3;
        this.tnLEvaluatorProvider = interfaceC83974a4;
        this.dispatcherProvider = interfaceC83974a5;
    }

    public static OneKeyUserImpl_Factory create(InterfaceC83974a<OneKeyUserRepo> interfaceC83974a, InterfaceC83974a<IUserStateManager> interfaceC83974a2, InterfaceC83974a<PointOfSaleSource> interfaceC83974a3, InterfaceC83974a<TnLEvaluator> interfaceC83974a4, InterfaceC83974a<CoroutineContext> interfaceC83974a5) {
        return new OneKeyUserImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static OneKeyUserImpl newInstance(OneKeyUserRepo oneKeyUserRepo, IUserStateManager iUserStateManager, PointOfSaleSource pointOfSaleSource, TnLEvaluator tnLEvaluator, CoroutineContext coroutineContext) {
        return new OneKeyUserImpl(oneKeyUserRepo, iUserStateManager, pointOfSaleSource, tnLEvaluator, coroutineContext);
    }

    @Override // xt3.InterfaceC83974a
    public OneKeyUserImpl get() {
        return newInstance(this.oneKeyUserRepoProvider.get(), this.userStateManagerProvider.get(), this.pointOfSaleSourceProvider.get(), this.tnLEvaluatorProvider.get(), this.dispatcherProvider.get());
    }
}
