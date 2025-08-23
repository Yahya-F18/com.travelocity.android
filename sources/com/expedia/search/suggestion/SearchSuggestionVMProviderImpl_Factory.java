package com.expedia.search.suggestion;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SearchSuggestionVMProviderImpl_Factory implements InterfaceC86007c<SearchSuggestionVMProviderImpl> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public SearchSuggestionVMProviderImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static SearchSuggestionVMProviderImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new SearchSuggestionVMProviderImpl_Factory(interfaceC83974a);
    }

    public static SearchSuggestionVMProviderImpl newInstance(StringSource stringSource) {
        return new SearchSuggestionVMProviderImpl(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public SearchSuggestionVMProviderImpl get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
