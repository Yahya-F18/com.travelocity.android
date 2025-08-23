package com.expedia.productdetails.presentation.toolbar;

import com.expedia.productdetails.presentation.toolbar.SocialShareToolbarActionViewModel_HiltModules;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.productdetails.presentation.toolbar.SocialShareToolbarActionViewModel_HiltModules_KeyModule_ProvideFactory */
/* loaded from: classes6.dex */
public final class C17373x52fc20d8 implements InterfaceC86007c<Boolean> {

    /* renamed from: com.expedia.productdetails.presentation.toolbar.SocialShareToolbarActionViewModel_HiltModules_KeyModule_ProvideFactory$InstanceHolder */
    public static final class InstanceHolder {
        private static final C17373x52fc20d8 INSTANCE = new C17373x52fc20d8();

        private InstanceHolder() {
        }
    }

    public static C17373x52fc20d8 create() {
        return InstanceHolder.INSTANCE;
    }

    public static boolean provide() {
        return SocialShareToolbarActionViewModel_HiltModules.KeyModule.provide();
    }

    @Override // xt3.InterfaceC83974a
    public Boolean get() {
        return Boolean.valueOf(provide());
    }
}
