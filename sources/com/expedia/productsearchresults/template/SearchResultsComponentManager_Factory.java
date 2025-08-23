package com.expedia.productsearchresults.template;

import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchResultsComponentManager_Factory implements InterfaceC86007c<SearchResultsComponentManager> {
    private final InterfaceC83974a<Map<String, SearchResultsComponent>> componentMapProvider;

    public SearchResultsComponentManager_Factory(InterfaceC83974a<Map<String, SearchResultsComponent>> interfaceC83974a) {
        this.componentMapProvider = interfaceC83974a;
    }

    public static SearchResultsComponentManager_Factory create(InterfaceC83974a<Map<String, SearchResultsComponent>> interfaceC83974a) {
        return new SearchResultsComponentManager_Factory(interfaceC83974a);
    }

    public static SearchResultsComponentManager newInstance(Map<String, SearchResultsComponent> map) {
        return new SearchResultsComponentManager(map);
    }

    @Override // xt3.InterfaceC83974a
    public SearchResultsComponentManager get() {
        return newInstance(this.componentMapProvider.get());
    }
}
