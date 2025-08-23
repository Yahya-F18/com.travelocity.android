package com.expedia.bookings.services;

import com.expedia.bookings.data.sdui.SDUIInlineNotificationFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SDUIInlineNotificationRepoImpl_Factory implements InterfaceC86007c<SDUIInlineNotificationRepoImpl> {
    private final InterfaceC83974a<SDUIInlineNotificationFactory> notificationFactoryProvider;
    private final InterfaceC83974a<InlineNotificationRemoteDataSource> remoteDataSourceProvider;

    public SDUIInlineNotificationRepoImpl_Factory(InterfaceC83974a<InlineNotificationRemoteDataSource> interfaceC83974a, InterfaceC83974a<SDUIInlineNotificationFactory> interfaceC83974a2) {
        this.remoteDataSourceProvider = interfaceC83974a;
        this.notificationFactoryProvider = interfaceC83974a2;
    }

    public static SDUIInlineNotificationRepoImpl_Factory create(InterfaceC83974a<InlineNotificationRemoteDataSource> interfaceC83974a, InterfaceC83974a<SDUIInlineNotificationFactory> interfaceC83974a2) {
        return new SDUIInlineNotificationRepoImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SDUIInlineNotificationRepoImpl newInstance(InlineNotificationRemoteDataSource inlineNotificationRemoteDataSource, SDUIInlineNotificationFactory sDUIInlineNotificationFactory) {
        return new SDUIInlineNotificationRepoImpl(inlineNotificationRemoteDataSource, sDUIInlineNotificationFactory);
    }

    @Override // xt3.InterfaceC83974a
    public SDUIInlineNotificationRepoImpl get() {
        return newInstance(this.remoteDataSourceProvider.get(), this.notificationFactoryProvider.get());
    }
}
