package com.expedia.productsearchresults.presentation.layoutSection;

import com.expedia.productsearchresults.template.SearchResultsComponent;
import com.expedia.template.ShoppingComponentManager;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class BoxOverlayLayoutSection_Factory implements InterfaceC86007c<BoxOverlayLayoutSection> {
    private final InterfaceC83974a<ShoppingComponentManager<SearchResultsComponent>> componentManagerProvider;

    public BoxOverlayLayoutSection_Factory(InterfaceC83974a<ShoppingComponentManager<SearchResultsComponent>> interfaceC83974a) {
        this.componentManagerProvider = interfaceC83974a;
    }

    public static BoxOverlayLayoutSection_Factory create(InterfaceC83974a<ShoppingComponentManager<SearchResultsComponent>> interfaceC83974a) {
        return new BoxOverlayLayoutSection_Factory(interfaceC83974a);
    }

    public static BoxOverlayLayoutSection newInstance(InterfaceC53109a<ShoppingComponentManager<SearchResultsComponent>> interfaceC53109a) {
        return new BoxOverlayLayoutSection(interfaceC53109a);
    }

    @Override // xt3.InterfaceC83974a
    public BoxOverlayLayoutSection get() {
        return newInstance(C86006b.m270108a(this.componentManagerProvider));
    }
}
