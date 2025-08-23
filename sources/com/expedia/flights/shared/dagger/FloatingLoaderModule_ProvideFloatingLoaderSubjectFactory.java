package com.expedia.flights.shared.dagger;

import vt3.C78332b;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class FloatingLoaderModule_ProvideFloatingLoaderSubjectFactory implements InterfaceC86007c<C78332b<Boolean>> {
    private final FloatingLoaderModule module;

    public FloatingLoaderModule_ProvideFloatingLoaderSubjectFactory(FloatingLoaderModule floatingLoaderModule) {
        this.module = floatingLoaderModule;
    }

    public static FloatingLoaderModule_ProvideFloatingLoaderSubjectFactory create(FloatingLoaderModule floatingLoaderModule) {
        return new FloatingLoaderModule_ProvideFloatingLoaderSubjectFactory(floatingLoaderModule);
    }

    public static C78332b<Boolean> provideFloatingLoaderSubject(FloatingLoaderModule floatingLoaderModule) {
        return (C78332b) C86010f.m270122e(floatingLoaderModule.provideFloatingLoaderSubject());
    }

    @Override // xt3.InterfaceC83974a
    public C78332b<Boolean> get() {
        return provideFloatingLoaderSubject(this.module);
    }
}
