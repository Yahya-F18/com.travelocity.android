package com.expedia.android.maps.view;

import com.expedia.android.maps.presenter.EGMapEvent;
import com.expedia.android.maps.presenter.EGMapPresenter;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class EGMapView_MembersInjector implements InterfaceC53110b<EGMapView> {
    private final InterfaceC83974a<EGMapPresenter<EGMapEvent>> presenterProvider;

    public EGMapView_MembersInjector(InterfaceC83974a<EGMapPresenter<EGMapEvent>> interfaceC83974a) {
        this.presenterProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<EGMapView> create(InterfaceC83974a<EGMapPresenter<EGMapEvent>> interfaceC83974a) {
        return new EGMapView_MembersInjector(interfaceC83974a);
    }

    public static void injectPresenter(EGMapView eGMapView, EGMapPresenter<EGMapEvent> eGMapPresenter) {
        eGMapView.presenter = eGMapPresenter;
    }

    public void injectMembers(EGMapView eGMapView) {
        injectPresenter(eGMapView, this.presenterProvider.get());
    }
}
