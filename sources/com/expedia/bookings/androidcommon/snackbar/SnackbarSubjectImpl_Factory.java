package com.expedia.bookings.androidcommon.snackbar;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import xv3.InterfaceC84103o0;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class SnackbarSubjectImpl_Factory implements InterfaceC86007c<SnackbarSubjectImpl> {
    private final InterfaceC83974a<InterfaceC84103o0> scopeProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public SnackbarSubjectImpl_Factory(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        this.scopeProvider = interfaceC83974a;
        this.stringSourceProvider = interfaceC83974a2;
    }

    public static SnackbarSubjectImpl_Factory create(InterfaceC83974a<InterfaceC84103o0> interfaceC83974a, InterfaceC83974a<StringSource> interfaceC83974a2) {
        return new SnackbarSubjectImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static SnackbarSubjectImpl newInstance(InterfaceC84103o0 interfaceC84103o0, StringSource stringSource) {
        return new SnackbarSubjectImpl(interfaceC84103o0, stringSource);
    }

    @Override // xt3.InterfaceC83974a
    public SnackbarSubjectImpl get() {
        return newInstance(this.scopeProvider.get(), this.stringSourceProvider.get());
    }
}
