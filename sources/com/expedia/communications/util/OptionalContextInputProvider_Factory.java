package com.expedia.communications.util;

import android.content.Context;
import com.expedia.communications.inbox.CommunicationCenterBucketingUtil;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class OptionalContextInputProvider_Factory implements InterfaceC86007c<OptionalContextInputProvider> {
    private final InterfaceC83974a<CommunicationCenterBucketingUtil> bucketingUtilProvider;
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<PushNotificationsEnableChecker> pushNotificationsEnableCheckerProvider;

    public OptionalContextInputProvider_Factory(InterfaceC83974a<PushNotificationsEnableChecker> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a3) {
        this.pushNotificationsEnableCheckerProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
        this.bucketingUtilProvider = interfaceC83974a3;
    }

    public static OptionalContextInputProvider_Factory create(InterfaceC83974a<PushNotificationsEnableChecker> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<CommunicationCenterBucketingUtil> interfaceC83974a3) {
        return new OptionalContextInputProvider_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static OptionalContextInputProvider newInstance(PushNotificationsEnableChecker pushNotificationsEnableChecker, Context context, CommunicationCenterBucketingUtil communicationCenterBucketingUtil) {
        return new OptionalContextInputProvider(pushNotificationsEnableChecker, context, communicationCenterBucketingUtil);
    }

    @Override // xt3.InterfaceC83974a
    public OptionalContextInputProvider get() {
        return newInstance(this.pushNotificationsEnableCheckerProvider.get(), this.contextProvider.get(), this.bucketingUtilProvider.get());
    }
}
