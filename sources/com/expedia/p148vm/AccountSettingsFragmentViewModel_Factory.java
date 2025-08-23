package com.expedia.p148vm;

import com.expedia.bookings.account.AppThemeSelectorViewModel;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class AccountSettingsFragmentViewModel_Factory implements InterfaceC86007c<AccountSettingsFragmentViewModel> {
    private final InterfaceC83974a<AppThemeSelectorViewModel> appThemeSelectorViewModelProvider;
    private final InterfaceC83974a<ProductFlavourFeatureConfig> flavorConfigProvider;
    private final InterfaceC83974a<PointOfSaleSource> pointOfSaleSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;

    public AccountSettingsFragmentViewModel_Factory(InterfaceC83974a<AppThemeSelectorViewModel> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3, InterfaceC83974a<PointOfSaleSource> interfaceC83974a4) {
        this.appThemeSelectorViewModelProvider = interfaceC83974a;
        this.tnlEvaluatorProvider = interfaceC83974a2;
        this.flavorConfigProvider = interfaceC83974a3;
        this.pointOfSaleSourceProvider = interfaceC83974a4;
    }

    public static AccountSettingsFragmentViewModel_Factory create(InterfaceC83974a<AppThemeSelectorViewModel> interfaceC83974a, InterfaceC83974a<TnLEvaluator> interfaceC83974a2, InterfaceC83974a<ProductFlavourFeatureConfig> interfaceC83974a3, InterfaceC83974a<PointOfSaleSource> interfaceC83974a4) {
        return new AccountSettingsFragmentViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static AccountSettingsFragmentViewModel newInstance(AppThemeSelectorViewModel appThemeSelectorViewModel, TnLEvaluator tnLEvaluator, ProductFlavourFeatureConfig productFlavourFeatureConfig, PointOfSaleSource pointOfSaleSource) {
        return new AccountSettingsFragmentViewModel(appThemeSelectorViewModel, tnLEvaluator, productFlavourFeatureConfig, pointOfSaleSource);
    }

    @Override // xt3.InterfaceC83974a
    public AccountSettingsFragmentViewModel get() {
        return newInstance(this.appThemeSelectorViewModelProvider.get(), this.tnlEvaluatorProvider.get(), this.flavorConfigProvider.get(), this.pointOfSaleSourceProvider.get());
    }
}
