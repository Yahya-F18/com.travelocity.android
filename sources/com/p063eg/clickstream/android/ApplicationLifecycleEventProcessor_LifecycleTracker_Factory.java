package com.p063eg.clickstream.android;

import com.p063eg.clickstream.android.ApplicationLifecycleEventProcessor;
import com.p063eg.clickstream.event.AppBackgroundEvent;
import com.p063eg.clickstream.event.AppClosedEvent;
import com.p063eg.clickstream.event.AppForegroundEvent;
import com.p063eg.clickstream.event.AppOpenEvent;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class ApplicationLifecycleEventProcessor_LifecycleTracker_Factory implements InterfaceC86007c<ApplicationLifecycleEventProcessor.LifecycleTracker> {
    private final InterfaceC83974a<AppBackgroundEvent.Builder> backgroundEventBuilderProvider;
    private final InterfaceC83974a<AppClosedEvent.Builder> closedEventBuilderProvider;
    private final InterfaceC83974a<AppForegroundEvent.Builder> foregroundEventBuilderProvider;
    private final InterfaceC83974a<AppOpenEvent.Builder> openEventBuilderProvider;

    public ApplicationLifecycleEventProcessor_LifecycleTracker_Factory(InterfaceC83974a<AppOpenEvent.Builder> interfaceC83974a, InterfaceC83974a<AppClosedEvent.Builder> interfaceC83974a2, InterfaceC83974a<AppForegroundEvent.Builder> interfaceC83974a3, InterfaceC83974a<AppBackgroundEvent.Builder> interfaceC83974a4) {
        this.openEventBuilderProvider = interfaceC83974a;
        this.closedEventBuilderProvider = interfaceC83974a2;
        this.foregroundEventBuilderProvider = interfaceC83974a3;
        this.backgroundEventBuilderProvider = interfaceC83974a4;
    }

    public static ApplicationLifecycleEventProcessor_LifecycleTracker_Factory create(InterfaceC83974a<AppOpenEvent.Builder> interfaceC83974a, InterfaceC83974a<AppClosedEvent.Builder> interfaceC83974a2, InterfaceC83974a<AppForegroundEvent.Builder> interfaceC83974a3, InterfaceC83974a<AppBackgroundEvent.Builder> interfaceC83974a4) {
        return new ApplicationLifecycleEventProcessor_LifecycleTracker_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static ApplicationLifecycleEventProcessor.LifecycleTracker newInstance(AppOpenEvent.Builder builder, AppClosedEvent.Builder builder2, AppForegroundEvent.Builder builder3, AppBackgroundEvent.Builder builder4) {
        return new ApplicationLifecycleEventProcessor.LifecycleTracker(builder, builder2, builder3, builder4);
    }

    @Override // xt3.InterfaceC83974a
    public ApplicationLifecycleEventProcessor.LifecycleTracker get() {
        return newInstance(this.openEventBuilderProvider.get(), this.closedEventBuilderProvider.get(), this.foregroundEventBuilderProvider.get(), this.backgroundEventBuilderProvider.get());
    }
}
