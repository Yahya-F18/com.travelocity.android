package com.expedia.search.recentsearches;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RecentSearchSubsectionFactoryImpl_Factory implements InterfaceC86007c<RecentSearchSubsectionFactoryImpl> {
    private final InterfaceC83974a<RecentSearchItemFactory> recentSearchItemFactoryProvider;

    public RecentSearchSubsectionFactoryImpl_Factory(InterfaceC83974a<RecentSearchItemFactory> interfaceC83974a) {
        this.recentSearchItemFactoryProvider = interfaceC83974a;
    }

    public static RecentSearchSubsectionFactoryImpl_Factory create(InterfaceC83974a<RecentSearchItemFactory> interfaceC83974a) {
        return new RecentSearchSubsectionFactoryImpl_Factory(interfaceC83974a);
    }

    public static RecentSearchSubsectionFactoryImpl newInstance(RecentSearchItemFactory recentSearchItemFactory) {
        return new RecentSearchSubsectionFactoryImpl(recentSearchItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public RecentSearchSubsectionFactoryImpl get() {
        return newInstance(this.recentSearchItemFactoryProvider.get());
    }
}
