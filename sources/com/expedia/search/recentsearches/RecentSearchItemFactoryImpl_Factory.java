package com.expedia.search.recentsearches;

import com.expedia.bookings.androidcommon.data.DrawableResIdHolderFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class RecentSearchItemFactoryImpl_Factory implements InterfaceC86007c<RecentSearchItemFactoryImpl> {
    private final InterfaceC83974a<DrawableResIdHolderFactory> drawableResIdHolderFactoryProvider;

    public RecentSearchItemFactoryImpl_Factory(InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a) {
        this.drawableResIdHolderFactoryProvider = interfaceC83974a;
    }

    public static RecentSearchItemFactoryImpl_Factory create(InterfaceC83974a<DrawableResIdHolderFactory> interfaceC83974a) {
        return new RecentSearchItemFactoryImpl_Factory(interfaceC83974a);
    }

    public static RecentSearchItemFactoryImpl newInstance(DrawableResIdHolderFactory drawableResIdHolderFactory) {
        return new RecentSearchItemFactoryImpl(drawableResIdHolderFactory);
    }

    @Override // xt3.InterfaceC83974a
    public RecentSearchItemFactoryImpl get() {
        return newInstance(this.drawableResIdHolderFactoryProvider.get());
    }
}
