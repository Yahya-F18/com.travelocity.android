package com.expedia.productsearchresults.presentation.layoutSection;

import com.expedia.productsearchresults.template.SearchResultsComponent;
import com.expedia.template.ShoppingComponentManager;
import mr3.InterfaceC53109a;
import xt3.InterfaceC83974a;
import yr3.C86006b;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RowLayoutSection_Factory implements InterfaceC86007c<RowLayoutSection> {
    private final InterfaceC83974a<ShoppingComponentManager<SearchResultsComponent>> componentManagerProvider;

    public RowLayoutSection_Factory(InterfaceC83974a<ShoppingComponentManager<SearchResultsComponent>> interfaceC83974a) {
        this.componentManagerProvider = interfaceC83974a;
    }

    public static RowLayoutSection_Factory create(InterfaceC83974a<ShoppingComponentManager<SearchResultsComponent>> interfaceC83974a) {
        return new RowLayoutSection_Factory(interfaceC83974a);
    }

    public static RowLayoutSection newInstance(InterfaceC53109a<ShoppingComponentManager<SearchResultsComponent>> interfaceC53109a) {
        return new RowLayoutSection(interfaceC53109a);
    }

    @Override // xt3.InterfaceC83974a
    public RowLayoutSection get() {
        return newInstance(C86006b.m270108a(this.componentManagerProvider));
    }
}
