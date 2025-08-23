package com.expedia.search.recentsearches;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RecentSearchViewStateFactoryImpl_Factory implements InterfaceC86007c<RecentSearchViewStateFactoryImpl> {
    private final InterfaceC83974a<RecentSearchEmptyStateItemFactory> emptyStateFactoryProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<RecentSearchSubsectionFactory> subsectionFactoryProvider;

    public RecentSearchViewStateFactoryImpl_Factory(InterfaceC83974a<RecentSearchSubsectionFactory> interfaceC83974a, InterfaceC83974a<RecentSearchEmptyStateItemFactory> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        this.subsectionFactoryProvider = interfaceC83974a;
        this.emptyStateFactoryProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
    }

    public static RecentSearchViewStateFactoryImpl_Factory create(InterfaceC83974a<RecentSearchSubsectionFactory> interfaceC83974a, InterfaceC83974a<RecentSearchEmptyStateItemFactory> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3) {
        return new RecentSearchViewStateFactoryImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static RecentSearchViewStateFactoryImpl newInstance(RecentSearchSubsectionFactory recentSearchSubsectionFactory, RecentSearchEmptyStateItemFactory recentSearchEmptyStateItemFactory, StringSource stringSource) {
        return new RecentSearchViewStateFactoryImpl(recentSearchSubsectionFactory, recentSearchEmptyStateItemFactory, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public RecentSearchViewStateFactoryImpl get() {
        return newInstance(this.subsectionFactoryProvider.get(), this.emptyStateFactoryProvider.get(), this.stringSourceProvider.get());
    }
}
