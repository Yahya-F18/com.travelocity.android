package com.expedia.p125lx.dependency.dagger;

import com.expedia.p125lx.tracking.LXFilterTrackingSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class LXTrackingModule_ProvideLXFilterTrackingFactory implements InterfaceC86007c<LXFilterTrackingSource> {

    public static final class InstanceHolder {
        private static final LXTrackingModule_ProvideLXFilterTrackingFactory INSTANCE = new LXTrackingModule_ProvideLXFilterTrackingFactory();

        private InstanceHolder() {
        }
    }

    public static LXTrackingModule_ProvideLXFilterTrackingFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LXFilterTrackingSource provideLXFilterTracking() {
        return (LXFilterTrackingSource) C86010f.m270122e(LXTrackingModule.INSTANCE.provideLXFilterTracking());
    }

    @Override // xt3.InterfaceC83974a
    public LXFilterTrackingSource get() {
        return provideLXFilterTracking();
    }
}
