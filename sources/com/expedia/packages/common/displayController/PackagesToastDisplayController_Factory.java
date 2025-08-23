package com.expedia.packages.common.displayController;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesToastDisplayController_Factory implements InterfaceC86007c<PackagesToastDisplayController> {

    public static final class InstanceHolder {
        private static final PackagesToastDisplayController_Factory INSTANCE = new PackagesToastDisplayController_Factory();

        private InstanceHolder() {
        }
    }

    public static PackagesToastDisplayController_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackagesToastDisplayController newInstance() {
        return new PackagesToastDisplayController();
    }

    @Override // xt3.InterfaceC83974a
    public PackagesToastDisplayController get() {
        return newInstance();
    }
}
