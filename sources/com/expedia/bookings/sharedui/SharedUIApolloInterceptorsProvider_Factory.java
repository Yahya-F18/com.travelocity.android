package com.expedia.bookings.sharedui;

import android.content.Context;
import com.expedia.bookings.interceptors.Apollo4OperationHeaderInterceptor;
import com.expedia.bookings.interceptors.FirebasePerformanceInterceptor;
import com.expedia.bookings.interceptors.OfflineRequestHeaderApolloInterceptor;
import com.expedia.bookings.interceptors.PerformanceTrackerApolloInterceptor;
import com.expedia.bookings.interceptors.TrustWidgetPayloadInterceptor;
import com.expedia.flights.postAncillaryBooking.PostPurchaseXPageIDInterceptor;
import com.expedia.interceptors.ShoppingLobInterceptor;
import com.expedia.packages.psr.common.interceptors.PackagesNetworkLoggingInterceptor;
import com.expedia.packages.psr.common.interceptors.PackagesXPageIDInterceptor;
import ok0.C57832a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SharedUIApolloInterceptorsProvider_Factory implements InterfaceC86007c<SharedUIApolloInterceptorsProvider> {
    private final InterfaceC83974a<Apollo4OperationHeaderInterceptor> apollo4OperationHeaderInterceptorProvider;
    private final InterfaceC83974a<C57832a> checkoutHeaderInterceptorProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<FirebasePerformanceInterceptor> firebasePerformanceInterceptorProvider;
    private final InterfaceC83974a<OfflineRequestHeaderApolloInterceptor> offlineRequestHeaderApolloInterceptorProvider;
    private final InterfaceC83974a<PackagesNetworkLoggingInterceptor> packagesNetworkLoggingInterceptorProvider;
    private final InterfaceC83974a<PackagesXPageIDInterceptor> packagesXPageIDInterceptorProvider;
    private final InterfaceC83974a<PerformanceTrackerApolloInterceptor> performanceTrackerApolloInterceptorProvider;
    private final InterfaceC83974a<PostPurchaseXPageIDInterceptor> postPurchaseXPageIDInterceptorProvider;
    private final InterfaceC83974a<ShoppingLobInterceptor> shoppingLobInterceptorProvider;
    private final InterfaceC83974a<TrustWidgetPayloadInterceptor> trustWidgetPayloadInterceptorProvider;

    public SharedUIApolloInterceptorsProvider_Factory(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<Apollo4OperationHeaderInterceptor> interfaceC83974a2, InterfaceC83974a<FirebasePerformanceInterceptor> interfaceC83974a3, InterfaceC83974a<PackagesXPageIDInterceptor> interfaceC83974a4, InterfaceC83974a<PostPurchaseXPageIDInterceptor> interfaceC83974a5, InterfaceC83974a<PerformanceTrackerApolloInterceptor> interfaceC83974a6, InterfaceC83974a<PackagesNetworkLoggingInterceptor> interfaceC83974a7, InterfaceC83974a<OfflineRequestHeaderApolloInterceptor> interfaceC83974a8, InterfaceC83974a<ShoppingLobInterceptor> interfaceC83974a9, InterfaceC83974a<C57832a> interfaceC83974a10, InterfaceC83974a<TrustWidgetPayloadInterceptor> interfaceC83974a11) {
        this.contextProvider = interfaceC83974a;
        this.apollo4OperationHeaderInterceptorProvider = interfaceC83974a2;
        this.firebasePerformanceInterceptorProvider = interfaceC83974a3;
        this.packagesXPageIDInterceptorProvider = interfaceC83974a4;
        this.postPurchaseXPageIDInterceptorProvider = interfaceC83974a5;
        this.performanceTrackerApolloInterceptorProvider = interfaceC83974a6;
        this.packagesNetworkLoggingInterceptorProvider = interfaceC83974a7;
        this.offlineRequestHeaderApolloInterceptorProvider = interfaceC83974a8;
        this.shoppingLobInterceptorProvider = interfaceC83974a9;
        this.checkoutHeaderInterceptorProvider = interfaceC83974a10;
        this.trustWidgetPayloadInterceptorProvider = interfaceC83974a11;
    }

    public static SharedUIApolloInterceptorsProvider_Factory create(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<Apollo4OperationHeaderInterceptor> interfaceC83974a2, InterfaceC83974a<FirebasePerformanceInterceptor> interfaceC83974a3, InterfaceC83974a<PackagesXPageIDInterceptor> interfaceC83974a4, InterfaceC83974a<PostPurchaseXPageIDInterceptor> interfaceC83974a5, InterfaceC83974a<PerformanceTrackerApolloInterceptor> interfaceC83974a6, InterfaceC83974a<PackagesNetworkLoggingInterceptor> interfaceC83974a7, InterfaceC83974a<OfflineRequestHeaderApolloInterceptor> interfaceC83974a8, InterfaceC83974a<ShoppingLobInterceptor> interfaceC83974a9, InterfaceC83974a<C57832a> interfaceC83974a10, InterfaceC83974a<TrustWidgetPayloadInterceptor> interfaceC83974a11) {
        return new SharedUIApolloInterceptorsProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11);
    }

    public static SharedUIApolloInterceptorsProvider newInstance(Context context, Apollo4OperationHeaderInterceptor apollo4OperationHeaderInterceptor, FirebasePerformanceInterceptor firebasePerformanceInterceptor, PackagesXPageIDInterceptor packagesXPageIDInterceptor, PostPurchaseXPageIDInterceptor postPurchaseXPageIDInterceptor, PerformanceTrackerApolloInterceptor performanceTrackerApolloInterceptor, PackagesNetworkLoggingInterceptor packagesNetworkLoggingInterceptor, OfflineRequestHeaderApolloInterceptor offlineRequestHeaderApolloInterceptor, ShoppingLobInterceptor shoppingLobInterceptor, C57832a c57832a, TrustWidgetPayloadInterceptor trustWidgetPayloadInterceptor) {
        return new SharedUIApolloInterceptorsProvider(context, apollo4OperationHeaderInterceptor, firebasePerformanceInterceptor, packagesXPageIDInterceptor, postPurchaseXPageIDInterceptor, performanceTrackerApolloInterceptor, packagesNetworkLoggingInterceptor, offlineRequestHeaderApolloInterceptor, shoppingLobInterceptor, c57832a, trustWidgetPayloadInterceptor);
    }

    @Override // xt3.InterfaceC83974a
    public SharedUIApolloInterceptorsProvider get() {
        return newInstance(this.contextProvider.get(), this.apollo4OperationHeaderInterceptorProvider.get(), this.firebasePerformanceInterceptorProvider.get(), this.packagesXPageIDInterceptorProvider.get(), this.postPurchaseXPageIDInterceptorProvider.get(), this.performanceTrackerApolloInterceptorProvider.get(), this.packagesNetworkLoggingInterceptorProvider.get(), this.offlineRequestHeaderApolloInterceptorProvider.get(), this.shoppingLobInterceptorProvider.get(), this.checkoutHeaderInterceptorProvider.get(), this.trustWidgetPayloadInterceptorProvider.get());
    }
}
