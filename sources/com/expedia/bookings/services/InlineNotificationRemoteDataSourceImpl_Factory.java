package com.expedia.bookings.services;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import la.C43325c;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class InlineNotificationRemoteDataSourceImpl_Factory implements InterfaceC86007c<InlineNotificationRemoteDataSourceImpl> {
    private final InterfaceC83974a<C43325c> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;

    public InlineNotificationRemoteDataSourceImpl_Factory(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.clientProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static InlineNotificationRemoteDataSourceImpl_Factory create(InterfaceC83974a<C43325c> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new InlineNotificationRemoteDataSourceImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static InlineNotificationRemoteDataSourceImpl newInstance(C43325c c43325c, BexApiContextInputProvider bexApiContextInputProvider) {
        return new InlineNotificationRemoteDataSourceImpl(c43325c, bexApiContextInputProvider);
    }

    @Override // xt3.InterfaceC83974a
    public InlineNotificationRemoteDataSourceImpl get() {
        return newInstance(this.clientProvider.get(), this.contextInputProvider.get());
    }
}
