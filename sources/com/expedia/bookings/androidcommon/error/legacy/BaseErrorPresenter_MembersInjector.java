package com.expedia.bookings.androidcommon.error.legacy;

import com.expedia.bookings.androidcommon.error.legacy.BaseErrorViewModel;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class BaseErrorPresenter_MembersInjector<T extends BaseErrorViewModel> implements InterfaceC53110b<BaseErrorPresenter<T>> {
    private final InterfaceC83974a<T> p0Provider;

    public BaseErrorPresenter_MembersInjector(InterfaceC83974a<T> interfaceC83974a) {
        this.p0Provider = interfaceC83974a;
    }

    public static <T extends BaseErrorViewModel> InterfaceC53110b<BaseErrorPresenter<T>> create(InterfaceC83974a<T> interfaceC83974a) {
        return new BaseErrorPresenter_MembersInjector(interfaceC83974a);
    }

    public static <T extends BaseErrorViewModel> void injectSetViewmodel(BaseErrorPresenter<T> baseErrorPresenter, T t14) {
        baseErrorPresenter.setViewmodel(t14);
    }

    public void injectMembers(BaseErrorPresenter<T> baseErrorPresenter) {
        injectSetViewmodel(baseErrorPresenter, this.p0Provider.get());
    }
}
