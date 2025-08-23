package com.expedia.bookings.dagger;

import com.expedia.bookings.account.ClearRecentSearchesDialogFragment;
import com.expedia.bookings.account.fragment.AccountSettingsFragment;
import com.expedia.bookings.fragment.FragmentInjectingLifecycleCallbacks;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.inbox.InboxVrboFragment;
import com.expedia.bookings.utils.ContactExpediaFragmentInjector;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.LaunchModule_ProvidePhoneLaunchActivityFragmentInjectingCallbacksFactory */
/* loaded from: classes4.dex */
public final class C10973x61aeafae implements InterfaceC86007c<FragmentInjectingLifecycleCallbacks> {
    private final InterfaceC83974a<AccountSettingsFragment.Injector> accountSettingsFragmentInjectorProvider;
    private final InterfaceC83974a<ClearRecentSearchesDialogFragment.Injector> clearRecentSearchesDialogFragmentInjectorProvider;
    private final InterfaceC83974a<ContactExpediaFragmentInjector> contactExpediaFragmentInjectorProvider;
    private final InterfaceC83974a<InboxVrboFragment.Injector> inboxVrboFragmentInjectorProvider;
    private final LaunchModule module;
    private final InterfaceC83974a<PendingPointsDialogFragment.Injector> pendingPointsDialogFragmentInjectorProvider;

    public C10973x61aeafae(LaunchModule launchModule, InterfaceC83974a<InboxVrboFragment.Injector> interfaceC83974a, InterfaceC83974a<AccountSettingsFragment.Injector> interfaceC83974a2, InterfaceC83974a<ContactExpediaFragmentInjector> interfaceC83974a3, InterfaceC83974a<ClearRecentSearchesDialogFragment.Injector> interfaceC83974a4, InterfaceC83974a<PendingPointsDialogFragment.Injector> interfaceC83974a5) {
        this.module = launchModule;
        this.inboxVrboFragmentInjectorProvider = interfaceC83974a;
        this.accountSettingsFragmentInjectorProvider = interfaceC83974a2;
        this.contactExpediaFragmentInjectorProvider = interfaceC83974a3;
        this.clearRecentSearchesDialogFragmentInjectorProvider = interfaceC83974a4;
        this.pendingPointsDialogFragmentInjectorProvider = interfaceC83974a5;
    }

    public static C10973x61aeafae create(LaunchModule launchModule, InterfaceC83974a<InboxVrboFragment.Injector> interfaceC83974a, InterfaceC83974a<AccountSettingsFragment.Injector> interfaceC83974a2, InterfaceC83974a<ContactExpediaFragmentInjector> interfaceC83974a3, InterfaceC83974a<ClearRecentSearchesDialogFragment.Injector> interfaceC83974a4, InterfaceC83974a<PendingPointsDialogFragment.Injector> interfaceC83974a5) {
        return new C10973x61aeafae(launchModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static FragmentInjectingLifecycleCallbacks providePhoneLaunchActivityFragmentInjectingCallbacks(LaunchModule launchModule, InboxVrboFragment.Injector injector, AccountSettingsFragment.Injector injector2, ContactExpediaFragmentInjector contactExpediaFragmentInjector, ClearRecentSearchesDialogFragment.Injector injector3, PendingPointsDialogFragment.Injector injector4) {
        return (FragmentInjectingLifecycleCallbacks) C86010f.m270122e(launchModule.providePhoneLaunchActivityFragmentInjectingCallbacks(injector, injector2, contactExpediaFragmentInjector, injector3, injector4));
    }

    @Override // xt3.InterfaceC83974a
    public FragmentInjectingLifecycleCallbacks get() {
        return providePhoneLaunchActivityFragmentInjectingCallbacks(this.module, this.inboxVrboFragmentInjectorProvider.get(), this.accountSettingsFragmentInjectorProvider.get(), this.contactExpediaFragmentInjectorProvider.get(), this.clearRecentSearchesDialogFragmentInjectorProvider.get(), this.pendingPointsDialogFragmentInjectorProvider.get());
    }
}
