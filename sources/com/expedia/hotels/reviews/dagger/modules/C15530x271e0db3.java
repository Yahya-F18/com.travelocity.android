package com.expedia.hotels.reviews.dagger.modules;

import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.hotels.infosite.pricebreakdown.PriceBreakDownActivityVM;
import com.expedia.hotels.infosite.pricebreakdown.PriceBreakDownActivityVMImpl;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.hotels.reviews.dagger.modules.PriceBreakDownModule_ProvidePriceBreakDownActivityViewModelFactory */
/* loaded from: classes5.dex */
public final class C15530x271e0db3 implements InterfaceC86007c<PriceBreakDownActivityVM> {
    private final InterfaceC83974a<AppCompatActivity> appCompatActivityProvider;
    private final InterfaceC83974a<ViewModelFactory> factoryProvider;
    private final PriceBreakDownModule module;
    private final InterfaceC83974a<PriceBreakDownActivityVMImpl> viewModelProvider;

    public C15530x271e0db3(PriceBreakDownModule priceBreakDownModule, InterfaceC83974a<PriceBreakDownActivityVMImpl> interfaceC83974a, InterfaceC83974a<ViewModelFactory> interfaceC83974a2, InterfaceC83974a<AppCompatActivity> interfaceC83974a3) {
        this.module = priceBreakDownModule;
        this.viewModelProvider = interfaceC83974a;
        this.factoryProvider = interfaceC83974a2;
        this.appCompatActivityProvider = interfaceC83974a3;
    }

    public static C15530x271e0db3 create(PriceBreakDownModule priceBreakDownModule, InterfaceC83974a<PriceBreakDownActivityVMImpl> interfaceC83974a, InterfaceC83974a<ViewModelFactory> interfaceC83974a2, InterfaceC83974a<AppCompatActivity> interfaceC83974a3) {
        return new C15530x271e0db3(priceBreakDownModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static PriceBreakDownActivityVM providePriceBreakDownActivityViewModel(PriceBreakDownModule priceBreakDownModule, InterfaceC83974a<PriceBreakDownActivityVMImpl> interfaceC83974a, ViewModelFactory viewModelFactory, AppCompatActivity appCompatActivity) {
        return (PriceBreakDownActivityVM) C86010f.m270122e(priceBreakDownModule.providePriceBreakDownActivityViewModel(interfaceC83974a, viewModelFactory, appCompatActivity));
    }

    @Override // xt3.InterfaceC83974a
    public PriceBreakDownActivityVM get() {
        return providePriceBreakDownActivityViewModel(this.module, this.viewModelProvider, this.factoryProvider.get(), this.appCompatActivityProvider.get());
    }
}
