package com.p063eg.clickstream.dagger.modules;

import com.p063eg.clickstream.android.ApplicationLifecycleEventProcessor;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes12.dex */
public final class ClickstreamModule_LifecycleTrackerFactory implements InterfaceC86007c<ApplicationLifecycleEventProcessor> {
    private final InterfaceC83974a<ApplicationLifecycleEventProcessor.LifecycleTracker> lifecycleTrackerProvider;
    private final ClickstreamModule module;

    public ClickstreamModule_LifecycleTrackerFactory(ClickstreamModule clickstreamModule, InterfaceC83974a<ApplicationLifecycleEventProcessor.LifecycleTracker> interfaceC83974a) {
        this.module = clickstreamModule;
        this.lifecycleTrackerProvider = interfaceC83974a;
    }

    public static ClickstreamModule_LifecycleTrackerFactory create(ClickstreamModule clickstreamModule, InterfaceC83974a<ApplicationLifecycleEventProcessor.LifecycleTracker> interfaceC83974a) {
        return new ClickstreamModule_LifecycleTrackerFactory(clickstreamModule, interfaceC83974a);
    }

    public static ApplicationLifecycleEventProcessor lifecycleTracker(ClickstreamModule clickstreamModule, ApplicationLifecycleEventProcessor.LifecycleTracker lifecycleTracker) {
        return (ApplicationLifecycleEventProcessor) C86010f.m270122e(clickstreamModule.lifecycleTracker(lifecycleTracker));
    }

    @Override // xt3.InterfaceC83974a
    public ApplicationLifecycleEventProcessor get() {
        return lifecycleTracker(this.module, this.lifecycleTrackerProvider.get());
    }
}
