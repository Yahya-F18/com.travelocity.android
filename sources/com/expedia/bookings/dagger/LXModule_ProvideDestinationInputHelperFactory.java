package com.expedia.bookings.dagger;

import com.expedia.p125lx.common.DestinationInputHelper;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LXModule_ProvideDestinationInputHelperFactory implements InterfaceC86007c<DestinationInputHelper> {

    public static final class InstanceHolder {
        private static final LXModule_ProvideDestinationInputHelperFactory INSTANCE = new LXModule_ProvideDestinationInputHelperFactory();

        private InstanceHolder() {
        }
    }

    public static LXModule_ProvideDestinationInputHelperFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DestinationInputHelper provideDestinationInputHelper() {
        return (DestinationInputHelper) C86010f.m270122e(LXModule.INSTANCE.provideDestinationInputHelper());
    }

    @Override // xt3.InterfaceC83974a
    public DestinationInputHelper get() {
        return provideDestinationInputHelper();
    }
}
