package com.expedia.p125lx.dependency.dagger;

import com.expedia.p125lx.tracking.LXSearchTrackingSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class LXTrackingModule_ProvideLXSearchTrackingFactory implements InterfaceC86007c<LXSearchTrackingSource> {

    public static final class InstanceHolder {
        private static final LXTrackingModule_ProvideLXSearchTrackingFactory INSTANCE = new LXTrackingModule_ProvideLXSearchTrackingFactory();

        private InstanceHolder() {
        }
    }

    public static LXTrackingModule_ProvideLXSearchTrackingFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LXSearchTrackingSource provideLXSearchTracking() {
        return (LXSearchTrackingSource) C86010f.m270122e(LXTrackingModule.INSTANCE.provideLXSearchTracking());
    }

    @Override // xt3.InterfaceC83974a
    public LXSearchTrackingSource get() {
        return provideLXSearchTracking();
    }
}
