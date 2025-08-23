package com.expedia.p125lx.infosite.view;

import mr3.InterfaceC53110b;
import oh1.C57500h;
import vh1.C77779b;
import vi1.C77827b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class LXInfositeContentWidget_MembersInjector implements InterfaceC53110b<LXInfositeContentWidget> {
    private final InterfaceC83974a<C57500h> lxCarouselViewModelFactoryProvider;
    private final InterfaceC83974a<C77779b> lxFaqViewModelFactoryProvider;
    private final InterfaceC83974a<C77827b> lxReviewsViewModelFactoryProvider;

    public LXInfositeContentWidget_MembersInjector(InterfaceC83974a<C57500h> interfaceC83974a, InterfaceC83974a<C77827b> interfaceC83974a2, InterfaceC83974a<C77779b> interfaceC83974a3) {
        this.lxCarouselViewModelFactoryProvider = interfaceC83974a;
        this.lxReviewsViewModelFactoryProvider = interfaceC83974a2;
        this.lxFaqViewModelFactoryProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<LXInfositeContentWidget> create(InterfaceC83974a<C57500h> interfaceC83974a, InterfaceC83974a<C77827b> interfaceC83974a2, InterfaceC83974a<C77779b> interfaceC83974a3) {
        return new LXInfositeContentWidget_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectLxCarouselViewModelFactory(LXInfositeContentWidget lXInfositeContentWidget, C57500h c57500h) {
        lXInfositeContentWidget.lxCarouselViewModelFactory = c57500h;
    }

    public static void injectLxFaqViewModelFactory(LXInfositeContentWidget lXInfositeContentWidget, C77779b c77779b) {
        lXInfositeContentWidget.lxFaqViewModelFactory = c77779b;
    }

    public static void injectLxReviewsViewModelFactory(LXInfositeContentWidget lXInfositeContentWidget, C77827b c77827b) {
        lXInfositeContentWidget.lxReviewsViewModelFactory = c77827b;
    }

    public void injectMembers(LXInfositeContentWidget lXInfositeContentWidget) {
        injectLxCarouselViewModelFactory(lXInfositeContentWidget, this.lxCarouselViewModelFactoryProvider.get());
        injectLxReviewsViewModelFactory(lXInfositeContentWidget, this.lxReviewsViewModelFactoryProvider.get());
        injectLxFaqViewModelFactory(lXInfositeContentWidget, this.lxFaqViewModelFactoryProvider.get());
    }
}
