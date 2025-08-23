package com.expedia.profile.dagger;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileModule_ProvideFragmentManagerFactory implements InterfaceC86007c<FragmentManager> {
    private final InterfaceC83974a<AppCompatActivity> activityProvider;
    private final ProfileModule module;

    public ProfileModule_ProvideFragmentManagerFactory(ProfileModule profileModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        this.module = profileModule;
        this.activityProvider = interfaceC83974a;
    }

    public static ProfileModule_ProvideFragmentManagerFactory create(ProfileModule profileModule, InterfaceC83974a<AppCompatActivity> interfaceC83974a) {
        return new ProfileModule_ProvideFragmentManagerFactory(profileModule, interfaceC83974a);
    }

    public static FragmentManager provideFragmentManager(ProfileModule profileModule, AppCompatActivity appCompatActivity) {
        return (FragmentManager) C86010f.m270122e(profileModule.provideFragmentManager(appCompatActivity));
    }

    @Override // xt3.InterfaceC83974a
    public FragmentManager get() {
        return provideFragmentManager(this.module, this.activityProvider.get());
    }
}
