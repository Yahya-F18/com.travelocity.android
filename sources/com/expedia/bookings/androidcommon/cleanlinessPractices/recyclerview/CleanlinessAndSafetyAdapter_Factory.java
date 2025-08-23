package com.expedia.bookings.androidcommon.cleanlinessPractices.recyclerview;

import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class CleanlinessAndSafetyAdapter_Factory implements InterfaceC86007c<CleanlinessAndSafetyAdapter> {
    private final InterfaceC83974a<EGLayoutInflater> layoutInflaterProvider;
    private final InterfaceC83974a<NamedDrawableFinder> namedDrawableFinderProvider;

    public CleanlinessAndSafetyAdapter_Factory(InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a2) {
        this.layoutInflaterProvider = interfaceC83974a;
        this.namedDrawableFinderProvider = interfaceC83974a2;
    }

    public static CleanlinessAndSafetyAdapter_Factory create(InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a2) {
        return new CleanlinessAndSafetyAdapter_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static CleanlinessAndSafetyAdapter newInstance(EGLayoutInflater eGLayoutInflater, NamedDrawableFinder namedDrawableFinder) {
        return new CleanlinessAndSafetyAdapter(eGLayoutInflater, namedDrawableFinder);
    }

    @Override // xt3.InterfaceC83974a
    public CleanlinessAndSafetyAdapter get() {
        return newInstance(this.layoutInflaterProvider.get(), this.namedDrawableFinderProvider.get());
    }
}
