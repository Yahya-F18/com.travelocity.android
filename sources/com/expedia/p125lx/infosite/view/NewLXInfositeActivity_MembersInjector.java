package com.expedia.p125lx.infosite.view;

import gi1.C30152b;
import mi1.C52283k;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;
import zh1.C87361s;
import zi1.C87473u;

/* loaded from: classes5.dex */
public final class NewLXInfositeActivity_MembersInjector implements InterfaceC53110b<NewLXInfositeActivity> {
    private final InterfaceC83974a<C87361s> galleryViewModelFactoryProvider;
    private final InterfaceC83974a<C52283k> overviewViewModelFactoryProvider;
    private final InterfaceC83974a<C87473u> staticViewModelFactoryProvider;
    private final InterfaceC83974a<C30152b> viewModelFactoryProvider;

    public NewLXInfositeActivity_MembersInjector(InterfaceC83974a<C30152b> interfaceC83974a, InterfaceC83974a<C87361s> interfaceC83974a2, InterfaceC83974a<C52283k> interfaceC83974a3, InterfaceC83974a<C87473u> interfaceC83974a4) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.galleryViewModelFactoryProvider = interfaceC83974a2;
        this.overviewViewModelFactoryProvider = interfaceC83974a3;
        this.staticViewModelFactoryProvider = interfaceC83974a4;
    }

    public static InterfaceC53110b<NewLXInfositeActivity> create(InterfaceC83974a<C30152b> interfaceC83974a, InterfaceC83974a<C87361s> interfaceC83974a2, InterfaceC83974a<C52283k> interfaceC83974a3, InterfaceC83974a<C87473u> interfaceC83974a4) {
        return new NewLXInfositeActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static void injectGalleryViewModelFactory(NewLXInfositeActivity newLXInfositeActivity, C87361s c87361s) {
        newLXInfositeActivity.galleryViewModelFactory = c87361s;
    }

    public static void injectOverviewViewModelFactory(NewLXInfositeActivity newLXInfositeActivity, C52283k c52283k) {
        newLXInfositeActivity.overviewViewModelFactory = c52283k;
    }

    public static void injectStaticViewModelFactory(NewLXInfositeActivity newLXInfositeActivity, C87473u c87473u) {
        newLXInfositeActivity.staticViewModelFactory = c87473u;
    }

    public static void injectViewModelFactory(NewLXInfositeActivity newLXInfositeActivity, C30152b c30152b) {
        newLXInfositeActivity.viewModelFactory = c30152b;
    }

    public void injectMembers(NewLXInfositeActivity newLXInfositeActivity) {
        injectViewModelFactory(newLXInfositeActivity, this.viewModelFactoryProvider.get());
        injectGalleryViewModelFactory(newLXInfositeActivity, this.galleryViewModelFactoryProvider.get());
        injectOverviewViewModelFactory(newLXInfositeActivity, this.overviewViewModelFactoryProvider.get());
        injectStaticViewModelFactory(newLXInfositeActivity, this.staticViewModelFactoryProvider.get());
    }
}
