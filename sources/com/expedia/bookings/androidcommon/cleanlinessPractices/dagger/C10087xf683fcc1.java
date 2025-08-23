package com.expedia.bookings.androidcommon.cleanlinessPractices.dagger;

import com.expedia.bookings.androidcommon.cleanlinessPractices.recyclerview.CleanlinessAndSafetyAdapter;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.utils.inflater.EGLayoutInflater;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.androidcommon.cleanlinessPractices.dagger.CleanlinessAndSafetyModule_ProvideCleanlinessAndSafetyAdapterFactory */
/* loaded from: classes3.dex */
public final class C10087xf683fcc1 implements InterfaceC86007c<CleanlinessAndSafetyAdapter> {
    private final InterfaceC83974a<EGLayoutInflater> layoutInflaterProvider;
    private final CleanlinessAndSafetyModule module;
    private final InterfaceC83974a<NamedDrawableFinder> namedDrawableFinderProvider;

    public C10087xf683fcc1(CleanlinessAndSafetyModule cleanlinessAndSafetyModule, InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a2) {
        this.module = cleanlinessAndSafetyModule;
        this.layoutInflaterProvider = interfaceC83974a;
        this.namedDrawableFinderProvider = interfaceC83974a2;
    }

    public static C10087xf683fcc1 create(CleanlinessAndSafetyModule cleanlinessAndSafetyModule, InterfaceC83974a<EGLayoutInflater> interfaceC83974a, InterfaceC83974a<NamedDrawableFinder> interfaceC83974a2) {
        return new C10087xf683fcc1(cleanlinessAndSafetyModule, interfaceC83974a, interfaceC83974a2);
    }

    public static CleanlinessAndSafetyAdapter provideCleanlinessAndSafetyAdapter(CleanlinessAndSafetyModule cleanlinessAndSafetyModule, EGLayoutInflater eGLayoutInflater, NamedDrawableFinder namedDrawableFinder) {
        return (CleanlinessAndSafetyAdapter) C86010f.m270122e(cleanlinessAndSafetyModule.provideCleanlinessAndSafetyAdapter(eGLayoutInflater, namedDrawableFinder));
    }

    @Override // xt3.InterfaceC83974a
    public CleanlinessAndSafetyAdapter get() {
        return provideCleanlinessAndSafetyAdapter(this.module, this.layoutInflaterProvider.get(), this.namedDrawableFinderProvider.get());
    }
}
