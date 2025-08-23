package com.expedia.bookings.dagger;

import com.expedia.p125lx.common.LXState;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LXModule_ProvideLXStateFactory implements InterfaceC86007c<LXState> {

    public static final class InstanceHolder {
        private static final LXModule_ProvideLXStateFactory INSTANCE = new LXModule_ProvideLXStateFactory();

        private InstanceHolder() {
        }
    }

    public static LXModule_ProvideLXStateFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LXState provideLXState() {
        return (LXState) C86010f.m270122e(LXModule.INSTANCE.provideLXState());
    }

    @Override // xt3.InterfaceC83974a
    public LXState get() {
        return provideLXState();
    }
}
