package com.expedia.bookings.shaketoreport.view;

import com.expedia.bookings.shaketoreport.view.ShakeToReportViewModelImpl_HiltModules;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ShakeToReportViewModelImpl_HiltModules_KeyModule_ProvideFactory implements InterfaceC86007c<Boolean> {

    public static final class InstanceHolder {
        private static final ShakeToReportViewModelImpl_HiltModules_KeyModule_ProvideFactory INSTANCE = new ShakeToReportViewModelImpl_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }

    public static ShakeToReportViewModelImpl_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return ShakeToReportViewModelImpl_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
