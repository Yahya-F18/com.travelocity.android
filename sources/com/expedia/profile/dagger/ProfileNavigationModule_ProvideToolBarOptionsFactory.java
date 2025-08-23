package com.expedia.profile.dagger;

import android.os.Bundle;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.profile.utils.ToolbarOptions;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileNavigationModule_ProvideToolBarOptionsFactory implements InterfaceC86007c<ToolbarOptions> {
    private final InterfaceC83974a<Bundle> argsProvider;
    private final ProfileNavigationModule module;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<String> toolbarTitleProvider;

    public ProfileNavigationModule_ProvideToolBarOptionsFactory(ProfileNavigationModule profileNavigationModule, InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<Bundle> interfaceC83974a3) {
        this.module = profileNavigationModule;
        this.stringSourceProvider = interfaceC83974a;
        this.toolbarTitleProvider = interfaceC83974a2;
        this.argsProvider = interfaceC83974a3;
    }

    public static ProfileNavigationModule_ProvideToolBarOptionsFactory create(ProfileNavigationModule profileNavigationModule, InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<Bundle> interfaceC83974a3) {
        return new ProfileNavigationModule_ProvideToolBarOptionsFactory(profileNavigationModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ToolbarOptions provideToolBarOptions(ProfileNavigationModule profileNavigationModule, StringSource stringSource, String str, Bundle bundle) {
        return (ToolbarOptions) C86010f.m270122e(profileNavigationModule.provideToolBarOptions(stringSource, str, bundle));
    }

    @Override // xt3.InterfaceC83974a
    public ToolbarOptions get() {
        return provideToolBarOptions(this.module, this.stringSourceProvider.get(), this.toolbarTitleProvider.get(), this.argsProvider.get());
    }
}
