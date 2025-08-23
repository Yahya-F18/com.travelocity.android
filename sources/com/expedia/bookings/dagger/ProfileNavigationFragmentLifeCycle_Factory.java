package com.expedia.bookings.dagger;

import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.profile.ProfileComponentResolver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class ProfileNavigationFragmentLifeCycle_Factory implements InterfaceC86007c<ProfileNavigationFragmentLifeCycle> {
    private final InterfaceC83974a<AppCompatActivity> activityProvider;
    private final InterfaceC83974a<ProfileComponentResolver> resolverProvider;

    public ProfileNavigationFragmentLifeCycle_Factory(InterfaceC83974a<ProfileComponentResolver> interfaceC83974a, InterfaceC83974a<AppCompatActivity> interfaceC83974a2) {
        this.resolverProvider = interfaceC83974a;
        this.activityProvider = interfaceC83974a2;
    }

    public static ProfileNavigationFragmentLifeCycle_Factory create(InterfaceC83974a<ProfileComponentResolver> interfaceC83974a, InterfaceC83974a<AppCompatActivity> interfaceC83974a2) {
        return new ProfileNavigationFragmentLifeCycle_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ProfileNavigationFragmentLifeCycle newInstance(ProfileComponentResolver profileComponentResolver, AppCompatActivity appCompatActivity) {
        return new ProfileNavigationFragmentLifeCycle(profileComponentResolver, appCompatActivity);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileNavigationFragmentLifeCycle get() {
        return newInstance(this.resolverProvider.get(), this.activityProvider.get());
    }
}
