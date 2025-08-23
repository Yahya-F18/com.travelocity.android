package com.p063eg.clickstream.android;

import com.p063eg.clickstream.android.ApplicationLifecycleEventProcessor;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class ApplicationLifecycleEventProcessor_Factory implements InterfaceC86007c<ApplicationLifecycleEventProcessor> {
    private final InterfaceC83974a<ApplicationLifecycleEventProcessor.LifecycleTracker> lifecycleTrackerProvider;

    public ApplicationLifecycleEventProcessor_Factory(InterfaceC83974a<ApplicationLifecycleEventProcessor.LifecycleTracker> interfaceC83974a) {
        this.lifecycleTrackerProvider = interfaceC83974a;
    }

    public static ApplicationLifecycleEventProcessor_Factory create(InterfaceC83974a<ApplicationLifecycleEventProcessor.LifecycleTracker> interfaceC83974a) {
        return new ApplicationLifecycleEventProcessor_Factory(interfaceC83974a);
    }

    public static ApplicationLifecycleEventProcessor newInstance(ApplicationLifecycleEventProcessor.LifecycleTracker lifecycleTracker) {
        return new ApplicationLifecycleEventProcessor(lifecycleTracker);
    }

    @Override // xt3.InterfaceC83974a
    public ApplicationLifecycleEventProcessor get() {
        return newInstance(this.lifecycleTrackerProvider.get());
    }
}
