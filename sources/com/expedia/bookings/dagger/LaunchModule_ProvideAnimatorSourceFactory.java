package com.expedia.bookings.dagger;

import com.expedia.bookings.utils.AnimatorSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LaunchModule_ProvideAnimatorSourceFactory implements InterfaceC86007c<AnimatorSource> {
    private final LaunchModule module;

    public LaunchModule_ProvideAnimatorSourceFactory(LaunchModule launchModule) {
        this.module = launchModule;
    }

    public static LaunchModule_ProvideAnimatorSourceFactory create(LaunchModule launchModule) {
        return new LaunchModule_ProvideAnimatorSourceFactory(launchModule);
    }

    public static AnimatorSource provideAnimatorSource(LaunchModule launchModule) {
        return (AnimatorSource) C86010f.m270122e(launchModule.provideAnimatorSource());
    }

    @Override // xt3.InterfaceC83974a
    public AnimatorSource get() {
        return provideAnimatorSource(this.module);
    }
}
