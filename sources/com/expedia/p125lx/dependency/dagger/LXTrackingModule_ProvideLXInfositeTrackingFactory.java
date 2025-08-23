package com.expedia.p125lx.dependency.dagger;

import com.expedia.p125lx.tracking.LXInfositeTrackingSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes2.dex */
public final class LXTrackingModule_ProvideLXInfositeTrackingFactory implements InterfaceC86007c<LXInfositeTrackingSource> {

    public static final class InstanceHolder {
        private static final LXTrackingModule_ProvideLXInfositeTrackingFactory INSTANCE = new LXTrackingModule_ProvideLXInfositeTrackingFactory();

        private InstanceHolder() {
        }
    }

    public static LXTrackingModule_ProvideLXInfositeTrackingFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LXInfositeTrackingSource provideLXInfositeTracking() {
        return (LXInfositeTrackingSource) C86010f.m270122e(LXTrackingModule.INSTANCE.provideLXInfositeTracking());
    }

    @Override // xt3.InterfaceC83974a
    public LXInfositeTrackingSource get() {
        return provideLXInfositeTracking();
    }
}
