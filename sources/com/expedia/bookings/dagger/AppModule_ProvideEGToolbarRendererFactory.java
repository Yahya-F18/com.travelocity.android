package com.expedia.bookings.dagger;

import x43.InterfaceC81566e;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideEGToolbarRendererFactory implements InterfaceC86007c<InterfaceC81566e> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideEGToolbarRendererFactory INSTANCE = new AppModule_ProvideEGToolbarRendererFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideEGToolbarRendererFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static InterfaceC81566e provideEGToolbarRenderer() {
        return (InterfaceC81566e) C86010f.m270122e(AppModule.INSTANCE.provideEGToolbarRenderer());
    }

    @Override // xt3.InterfaceC83974a
    public InterfaceC81566e get() {
        return provideEGToolbarRenderer();
    }
}
