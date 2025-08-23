package com.expedia.communications.core.network.apollo;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import com.expedia.communications.util.DarkModeChecker;
import com.expedia.communications.util.PushNotificationsEnableChecker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CommunicationCenterApolloClientDefaultImpl_Factory implements InterfaceC86007c<CommunicationCenterApolloClientDefaultImpl> {
    private final InterfaceC83974a<CommunicationCenterBucketingUtil> bucketingUtilProvider;
    private final InterfaceC83974a<GraphQLCoroutinesClient> clientProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextProvider;
    private final InterfaceC83974a<DarkModeChecker> darkModeCheckerProvider;
    private final InterfaceC83974a<PushNotificationsEnableChecker> pushNotificationsEnableCheckerProvider;

    public CommunicationCenterApolloClientDefaultImpl_Factory(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a2, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a3, InterfaceC83974a<PushNotificationsEnableChecker> interfaceC83974a4, InterfaceC83974a<DarkModeChecker> interfaceC83974a5) {
        this.contextProvider = interfaceC83974a;
        this.clientProvider = interfaceC83974a2;
        this.bucketingUtilProvider = interfaceC83974a3;
        this.pushNotificationsEnableCheckerProvider = interfaceC83974a4;
        this.darkModeCheckerProvider = interfaceC83974a5;
    }

    public static CommunicationCenterApolloClientDefaultImpl_Factory create(InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a, InterfaceC83974a<GraphQLCoroutinesClient> interfaceC83974a2, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a3, InterfaceC83974a<PushNotificationsEnableChecker> interfaceC83974a4, InterfaceC83974a<DarkModeChecker> interfaceC83974a5) {
        return new CommunicationCenterApolloClientDefaultImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static CommunicationCenterApolloClientDefaultImpl newInstance(BexApiContextInputProvider bexApiContextInputProvider, GraphQLCoroutinesClient graphQLCoroutinesClient, CommunicationCenterBucketingUtil communicationCenterBucketingUtil, PushNotificationsEnableChecker pushNotificationsEnableChecker, DarkModeChecker darkModeChecker) {
        return new CommunicationCenterApolloClientDefaultImpl(bexApiContextInputProvider, graphQLCoroutinesClient, communicationCenterBucketingUtil, pushNotificationsEnableChecker, darkModeChecker);
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterApolloClientDefaultImpl get() {
        return newInstance(this.contextProvider.get(), this.clientProvider.get(), this.bucketingUtilProvider.get(), this.pushNotificationsEnableCheckerProvider.get(), this.darkModeCheckerProvider.get());
    }
}
