package com.expedia.bookings.androidcommon.cleanlinessPractices.dagger;

import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.androidcommon.cleanlinessPractices.CleanlinessAndSafetyActivityVM;
import com.expedia.bookings.androidcommon.cleanlinessPractices.CleanlinessAndSafetyActivityVMImpl;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.androidcommon.cleanlinessPractices.dagger.CleanlinessAndSafetyModule_ProvideCleanlinessAndSafetyViewModelFactory */
/* loaded from: classes3.dex */
public final class C10088x496c516c implements InterfaceC86007c<CleanlinessAndSafetyActivityVM> {
    private final InterfaceC83974a<AppCompatActivity> appCompatActivityProvider;
    private final InterfaceC83974a<ViewModelFactory> factoryProvider;
    private final CleanlinessAndSafetyModule module;
    private final InterfaceC83974a<CleanlinessAndSafetyActivityVMImpl> viewModelProvider;

    public C10088x496c516c(CleanlinessAndSafetyModule cleanlinessAndSafetyModule, InterfaceC83974a<CleanlinessAndSafetyActivityVMImpl> interfaceC83974a, InterfaceC83974a<ViewModelFactory> interfaceC83974a2, InterfaceC83974a<AppCompatActivity> interfaceC83974a3) {
        this.module = cleanlinessAndSafetyModule;
        this.viewModelProvider = interfaceC83974a;
        this.factoryProvider = interfaceC83974a2;
        this.appCompatActivityProvider = interfaceC83974a3;
    }

    public static C10088x496c516c create(CleanlinessAndSafetyModule cleanlinessAndSafetyModule, InterfaceC83974a<CleanlinessAndSafetyActivityVMImpl> interfaceC83974a, InterfaceC83974a<ViewModelFactory> interfaceC83974a2, InterfaceC83974a<AppCompatActivity> interfaceC83974a3) {
        return new C10088x496c516c(cleanlinessAndSafetyModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static CleanlinessAndSafetyActivityVM provideCleanlinessAndSafetyViewModel(CleanlinessAndSafetyModule cleanlinessAndSafetyModule, InterfaceC83974a<CleanlinessAndSafetyActivityVMImpl> interfaceC83974a, ViewModelFactory viewModelFactory, AppCompatActivity appCompatActivity) {
        return (CleanlinessAndSafetyActivityVM) C86010f.m270122e(cleanlinessAndSafetyModule.provideCleanlinessAndSafetyViewModel(interfaceC83974a, viewModelFactory, appCompatActivity));
    }

    @Override // xt3.InterfaceC83974a
    public CleanlinessAndSafetyActivityVM get() {
        return provideCleanlinessAndSafetyViewModel(this.module, this.viewModelProvider, this.factoryProvider.get(), this.appCompatActivityProvider.get());
    }
}
