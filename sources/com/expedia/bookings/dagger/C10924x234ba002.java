package com.expedia.bookings.dagger;

import bb.InterfaceC6282a;
import com.expedia.bookings.interceptors.GraphQLInformationInterceptor;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.IGraphQLLXServices;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import okhttp3.OkHttpClient;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinScreenModule_ProvideGraphQlLXServices$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10924x234ba002 implements InterfaceC86007c<IGraphQLLXServices> {
    private final InterfaceC83974a<InterfaceC6282a> apollo4OperationsHeaderInterceptorProvider;
    private final InterfaceC83974a<OkHttpClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<GraphQLInformationInterceptor> interceptorProvider;
    private final ItinScreenModule module;
    private final InterfaceC83974a<InterfaceC6282a> performanceTrackerApolloInterceptorProvider;

    public C10924x234ba002(ItinScreenModule itinScreenModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<GraphQLInformationInterceptor> interfaceC83974a3, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a4, InterfaceC83974a<InterfaceC6282a> interfaceC83974a5, InterfaceC83974a<InterfaceC6282a> interfaceC83974a6) {
        this.module = itinScreenModule;
        this.endpointProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
        this.interceptorProvider = interfaceC83974a3;
        this.contextInputProvider = interfaceC83974a4;
        this.performanceTrackerApolloInterceptorProvider = interfaceC83974a5;
        this.apollo4OperationsHeaderInterceptorProvider = interfaceC83974a6;
    }

    public static C10924x234ba002 create(ItinScreenModule itinScreenModule, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a, InterfaceC83974a<OkHttpClient> interfaceC83974a2, InterfaceC83974a<GraphQLInformationInterceptor> interfaceC83974a3, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a4, InterfaceC83974a<InterfaceC6282a> interfaceC83974a5, InterfaceC83974a<InterfaceC6282a> interfaceC83974a6) {
        return new C10924x234ba002(itinScreenModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static IGraphQLLXServices provideGraphQlLXServices$project_travelocityRelease(ItinScreenModule itinScreenModule, EndpointProviderInterface endpointProviderInterface, OkHttpClient okHttpClient, GraphQLInformationInterceptor graphQLInformationInterceptor, BexApiContextInputProvider bexApiContextInputProvider, InterfaceC6282a interfaceC6282a, InterfaceC6282a interfaceC6282a2) {
        return (IGraphQLLXServices) C86010f.m270122e(itinScreenModule.provideGraphQlLXServices$project_travelocityRelease(endpointProviderInterface, okHttpClient, graphQLInformationInterceptor, bexApiContextInputProvider, interfaceC6282a, interfaceC6282a2));
    }

    @Override // xt3.InterfaceC83974a
    public IGraphQLLXServices get() {
        return provideGraphQlLXServices$project_travelocityRelease(this.module, this.endpointProvider.get(), this.clientProvider.get(), this.interceptorProvider.get(), this.contextInputProvider.get(), this.performanceTrackerApolloInterceptorProvider.get(), this.apollo4OperationsHeaderInterceptorProvider.get());
    }
}
