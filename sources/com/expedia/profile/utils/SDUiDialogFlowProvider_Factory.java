package com.expedia.profile.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SDUiDialogFlowProvider_Factory implements InterfaceC86007c<SDUiDialogFlowProvider> {

    public static final class InstanceHolder {
        private static final SDUiDialogFlowProvider_Factory INSTANCE = new SDUiDialogFlowProvider_Factory();

        private InstanceHolder() {
        }
    }

    public static SDUiDialogFlowProvider_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SDUiDialogFlowProvider newInstance() {
        return new SDUiDialogFlowProvider();
    }

    @Override // xt3.InterfaceC83974a
    public SDUiDialogFlowProvider get() {
        return newInstance();
    }
}
