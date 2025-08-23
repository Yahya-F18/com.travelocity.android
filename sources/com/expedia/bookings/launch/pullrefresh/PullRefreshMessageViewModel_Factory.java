package com.expedia.bookings.launch.pullrefresh;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PullRefreshMessageViewModel_Factory implements InterfaceC86007c<PullRefreshMessageViewModel> {
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public PullRefreshMessageViewModel_Factory(InterfaceC83974a<StringSource> interfaceC83974a) {
        this.stringSourceProvider = interfaceC83974a;
    }

    public static PullRefreshMessageViewModel_Factory create(InterfaceC83974a<StringSource> interfaceC83974a) {
        return new PullRefreshMessageViewModel_Factory(interfaceC83974a);
    }

    public static PullRefreshMessageViewModel newInstance(StringSource stringSource) {
        return new PullRefreshMessageViewModel(stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public PullRefreshMessageViewModel get() {
        return newInstance(this.stringSourceProvider.get());
    }
}
