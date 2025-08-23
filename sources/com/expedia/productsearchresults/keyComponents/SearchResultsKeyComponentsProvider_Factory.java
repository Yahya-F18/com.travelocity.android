package com.expedia.productsearchresults.keyComponents;

import com.expedia.bookings.platformfeatures.LineOfBusiness;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchResultsKeyComponentsProvider_Factory implements InterfaceC86007c<SearchResultsKeyComponentsProvider> {
    private final InterfaceC83974a<Map<LineOfBusiness, SearchResultsLoBKeyComponents>> lobSearchResultsKeyComponentsMapProvider;

    public SearchResultsKeyComponentsProvider_Factory(InterfaceC83974a<Map<LineOfBusiness, SearchResultsLoBKeyComponents>> interfaceC83974a) {
        this.lobSearchResultsKeyComponentsMapProvider = interfaceC83974a;
    }

    public static SearchResultsKeyComponentsProvider_Factory create(InterfaceC83974a<Map<LineOfBusiness, SearchResultsLoBKeyComponents>> interfaceC83974a) {
        return new SearchResultsKeyComponentsProvider_Factory(interfaceC83974a);
    }

    public static SearchResultsKeyComponentsProvider newInstance(Map<LineOfBusiness, SearchResultsLoBKeyComponents> map) {
        return new SearchResultsKeyComponentsProvider(map);
    }

    @Override // xt3.InterfaceC83974a
    public SearchResultsKeyComponentsProvider get() {
        return newInstance(this.lobSearchResultsKeyComponentsMapProvider.get());
    }
}
