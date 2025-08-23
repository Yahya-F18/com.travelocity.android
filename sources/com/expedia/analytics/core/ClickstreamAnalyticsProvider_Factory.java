package com.expedia.analytics.core;

import com.p063eg.clickstream.Tracker;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ClickstreamAnalyticsProvider_Factory implements InterfaceC86007c<ClickstreamAnalyticsProvider> {
    private final InterfaceC83974a<Tracker> clickstreamTrackerProvider;

    public ClickstreamAnalyticsProvider_Factory(InterfaceC83974a<Tracker> interfaceC83974a) {
        this.clickstreamTrackerProvider = interfaceC83974a;
    }

    public static ClickstreamAnalyticsProvider_Factory create(InterfaceC83974a<Tracker> interfaceC83974a) {
        return new ClickstreamAnalyticsProvider_Factory(interfaceC83974a);
    }

    public static ClickstreamAnalyticsProvider newInstance(Tracker tracker) {
        return new ClickstreamAnalyticsProvider(tracker);
    }

    @Override // xt3.InterfaceC83974a
    public ClickstreamAnalyticsProvider get() {
        return newInstance(this.clickstreamTrackerProvider.get());
    }
}
