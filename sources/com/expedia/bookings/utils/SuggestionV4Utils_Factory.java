package com.expedia.bookings.utils;

import android.content.Context;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class SuggestionV4Utils_Factory implements InterfaceC86007c<SuggestionV4Utils> {
    private final InterfaceC83974a<Context> contextProvider;

    public SuggestionV4Utils_Factory(InterfaceC83974a<Context> interfaceC83974a) {
        this.contextProvider = interfaceC83974a;
    }

    public static SuggestionV4Utils_Factory create(InterfaceC83974a<Context> interfaceC83974a) {
        return new SuggestionV4Utils_Factory(interfaceC83974a);
    }

    public static SuggestionV4Utils newInstance(Context context) {
        return new SuggestionV4Utils(context);
    }

    @Override // xt3.InterfaceC83974a
    public SuggestionV4Utils get() {
        return newInstance(this.contextProvider.get());
    }
}
