package com.expedia.bookings.stories;

import androidx.view.C4095g1;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class StoriesActivity_MembersInjector implements InterfaceC53110b<StoriesActivity> {
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public StoriesActivity_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        this.viewModelFactoryProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<StoriesActivity> create(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        return new StoriesActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModelFactory(StoriesActivity storiesActivity, C4095g1.c cVar) {
        storiesActivity.viewModelFactory = cVar;
    }

    public void injectMembers(StoriesActivity storiesActivity) {
        injectViewModelFactory(storiesActivity, this.viewModelFactoryProvider.get());
    }
}
