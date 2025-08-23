package com.expedia.productsearchforms.keyComponents;

import com.expedia.bookings.platformfeatures.LineOfBusiness;
import java.util.Map;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchFormsKeyComponentsProvider_Factory implements InterfaceC86007c<SearchFormsKeyComponentsProvider> {
    private final InterfaceC83974a<Map<LineOfBusiness, SearchFormLoBKeyComponents>> lobSearchFormsKeyComponentsMapProvider;

    public SearchFormsKeyComponentsProvider_Factory(InterfaceC83974a<Map<LineOfBusiness, SearchFormLoBKeyComponents>> interfaceC83974a) {
        this.lobSearchFormsKeyComponentsMapProvider = interfaceC83974a;
    }

    public static SearchFormsKeyComponentsProvider_Factory create(InterfaceC83974a<Map<LineOfBusiness, SearchFormLoBKeyComponents>> interfaceC83974a) {
        return new SearchFormsKeyComponentsProvider_Factory(interfaceC83974a);
    }

    public static SearchFormsKeyComponentsProvider newInstance(Map<LineOfBusiness, SearchFormLoBKeyComponents> map) {
        return new SearchFormsKeyComponentsProvider(map);
    }

    @Override // xt3.InterfaceC83974a
    public SearchFormsKeyComponentsProvider get() {
        return newInstance(this.lobSearchFormsKeyComponentsMapProvider.get());
    }
}
