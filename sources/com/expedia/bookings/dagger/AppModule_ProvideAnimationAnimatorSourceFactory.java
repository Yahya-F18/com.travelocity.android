package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.utils.AnimationAnimatorSource;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAnimationAnimatorSourceFactory implements InterfaceC86007c<AnimationAnimatorSource> {

    public static final class InstanceHolder {
        private static final AppModule_ProvideAnimationAnimatorSourceFactory INSTANCE = new AppModule_ProvideAnimationAnimatorSourceFactory();

        private InstanceHolder() {
        }
    }

    public static AppModule_ProvideAnimationAnimatorSourceFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AnimationAnimatorSource provideAnimationAnimatorSource() {
        return (AnimationAnimatorSource) C86010f.m270122e(AppModule.INSTANCE.provideAnimationAnimatorSource());
    }

    @Override // xt3.InterfaceC83974a
    public AnimationAnimatorSource get() {
        return provideAnimationAnimatorSource();
    }
}
