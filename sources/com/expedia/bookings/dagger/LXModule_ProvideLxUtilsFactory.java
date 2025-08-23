package com.expedia.bookings.dagger;

import com.expedia.p125lx.common.LXUtils;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LXModule_ProvideLxUtilsFactory implements InterfaceC86007c<LXUtils> {

    public static final class InstanceHolder {
        private static final LXModule_ProvideLxUtilsFactory INSTANCE = new LXModule_ProvideLxUtilsFactory();

        private InstanceHolder() {
        }
    }

    public static LXModule_ProvideLxUtilsFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LXUtils provideLxUtils() {
        return (LXUtils) C86010f.m270122e(LXModule.INSTANCE.provideLxUtils());
    }

    @Override // xt3.InterfaceC83974a
    public LXUtils get() {
        return provideLxUtils();
    }
}
