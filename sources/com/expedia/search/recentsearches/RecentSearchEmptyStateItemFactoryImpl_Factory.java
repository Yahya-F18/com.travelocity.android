package com.expedia.search.recentsearches;

import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RecentSearchEmptyStateItemFactoryImpl_Factory implements InterfaceC86007c<RecentSearchEmptyStateItemFactoryImpl> {
    private final InterfaceC83974a<DrawableResIdHolderFactory> drawableResIdHolderFactoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public RecentSearchEmptyStateItemFactoryImpl_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a2) {
        this.stringSourceProvider = interfaceC83974a;
        this.drawableResIdHolderFactoryProvider = interfaceC83974a2;
    }

    public static RecentSearchEmptyStateItemFactoryImpl_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a2) {
        return new RecentSearchEmptyStateItemFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static RecentSearchEmptyStateItemFactoryImpl newInstance(StringSource stringSource, DrawableResIdHolderFactory drawableResIdHolderFactory) {
        return new RecentSearchEmptyStateItemFactoryImpl(stringSource, drawableResIdHolderFactory);
    }

    @Override // xt3.InterfaceC83974a
    public RecentSearchEmptyStateItemFactoryImpl get() {
        return newInstance(this.stringSourceProvider.get(), this.drawableResIdHolderFactoryProvider.get());
    }
}
