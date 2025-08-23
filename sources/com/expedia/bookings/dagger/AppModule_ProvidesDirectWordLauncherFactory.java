package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.inappreview.RedirectNegativeFeedbackDirectWordLauncher;
import com.expedia.bookings.launch.directword.DirectWordLauncher;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class AppModule_ProvidesDirectWordLauncherFactory implements InterfaceC86007c<RedirectNegativeFeedbackDirectWordLauncher> {
    private final InterfaceC83974a<DirectWordLauncher> directWordLauncherProvider;

    public AppModule_ProvidesDirectWordLauncherFactory(InterfaceC83974a<DirectWordLauncher> interfaceC83974a) {
        this.directWordLauncherProvider = interfaceC83974a;
    }

    public static AppModule_ProvidesDirectWordLauncherFactory create(InterfaceC83974a<DirectWordLauncher> interfaceC83974a) {
        return new AppModule_ProvidesDirectWordLauncherFactory(interfaceC83974a);
    }

    public static RedirectNegativeFeedbackDirectWordLauncher providesDirectWordLauncher(DirectWordLauncher directWordLauncher) {
        return (RedirectNegativeFeedbackDirectWordLauncher) C86010f.m270122e(AppModule.INSTANCE.providesDirectWordLauncher(directWordLauncher));
    }

    @Override // xt3.InterfaceC83974a
    public RedirectNegativeFeedbackDirectWordLauncher get() {
        return providesDirectWordLauncher(this.directWordLauncherProvider.get());
    }
}
