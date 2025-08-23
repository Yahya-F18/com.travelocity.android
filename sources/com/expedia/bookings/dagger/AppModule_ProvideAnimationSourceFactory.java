package com.expedia.bookings.dagger;

import android.content.Context;
import com.expedia.bookings.utils.AnimationSource;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvideAnimationSourceFactory implements InterfaceC86007c<AnimationSource> {
    private final InterfaceC83974a<Context> contextProvider;

    public AppModule_ProvideAnimationSourceFactory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static AppModule_ProvideAnimationSourceFactory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new AppModule_ProvideAnimationSourceFactory(interfaceC83974a);
    }

    public static AnimationSource provideAnimationSource(Context context) {
        return (AnimationSource) C86010f.m270122e(AppModule.INSTANCE.provideAnimationSource(context));
    }

    @Override // xt3.InterfaceC83974a
    public AnimationSource get() {
        return provideAnimationSource(this.contextProvider.get());
    }
}
