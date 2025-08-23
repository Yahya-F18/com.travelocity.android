package com.expedia.account;

import com.expedia.account.handler.SignInTrackingHandler;
import com.expedia.account.signin.viewmodel.CreateAccountLayoutViewModel;
import com.expedia.account.tracking.SignInTracking;
import com.expedia.android.design.component.dialog.helper.UDSDialogDefaultHelper;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.UDSDialogBuilder;
import com.expedia.bookings.utils.intent.IntentFactory;
import com.google.gson.C19427e;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AccountViewViewModel_Factory implements InterfaceC86007c<AccountViewViewModel> {
    private final InterfaceC83974a<BrandNameSource> brandNameSourceProvider;
    private final InterfaceC83974a<CreateAccountLayoutViewModel> createAccountLayoutViewModelProvider;
    private final InterfaceC83974a<C19427e> gsonProvider;
    private final InterfaceC83974a<IntentFactory> intentFactoryProvider;
    private final InterfaceC83974a<SignInTracking> signInTrackingProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<SystemEventLogger> systemEventLoggerProvider;
    private final InterfaceC83974a<SignInTrackingHandler> trackingHandlerProvider;
    private final InterfaceC83974a<UDSDialogBuilder> udsDialogBuilderProvider;
    private final InterfaceC83974a<UDSDialogDefaultHelper> udsDialogHelperImplProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;

    public AccountViewViewModel_Factory(InterfaceC83974a<IntentFactory> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<SignInTrackingHandler> interfaceC83974a4, InterfaceC83974a<SignInTracking> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<BrandNameSource> interfaceC83974a7, InterfaceC83974a<UDSDialogBuilder> interfaceC83974a8, InterfaceC83974a<UDSDialogDefaultHelper> interfaceC83974a9, InterfaceC83974a<UriProvider> interfaceC83974a10, InterfaceC83974a<CreateAccountLayoutViewModel> interfaceC83974a11) {
        this.intentFactoryProvider = interfaceC83974a;
        this.gsonProvider = interfaceC83974a2;
        this.systemEventLoggerProvider = interfaceC83974a3;
        this.trackingHandlerProvider = interfaceC83974a4;
        this.signInTrackingProvider = interfaceC83974a5;
        this.stringSourceProvider = interfaceC83974a6;
        this.brandNameSourceProvider = interfaceC83974a7;
        this.udsDialogBuilderProvider = interfaceC83974a8;
        this.udsDialogHelperImplProvider = interfaceC83974a9;
        this.uriProvider = interfaceC83974a10;
        this.createAccountLayoutViewModelProvider = interfaceC83974a11;
    }

    public static AccountViewViewModel_Factory create(InterfaceC83974a<IntentFactory> interfaceC83974a, InterfaceC83974a<C19427e> interfaceC83974a2, InterfaceC83974a<SystemEventLogger> interfaceC83974a3, InterfaceC83974a<SignInTrackingHandler> interfaceC83974a4, InterfaceC83974a<SignInTracking> interfaceC83974a5, InterfaceC83974a<StringSource> interfaceC83974a6, InterfaceC83974a<BrandNameSource> interfaceC83974a7, InterfaceC83974a<UDSDialogBuilder> interfaceC83974a8, InterfaceC83974a<UDSDialogDefaultHelper> interfaceC83974a9, InterfaceC83974a<UriProvider> interfaceC83974a10, InterfaceC83974a<CreateAccountLayoutViewModel> interfaceC83974a11) {
        return new AccountViewViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11);
    }

    public static AccountViewViewModel newInstance(IntentFactory intentFactory, C19427e c19427e, SystemEventLogger systemEventLogger, SignInTrackingHandler signInTrackingHandler, SignInTracking signInTracking, StringSource stringSource, BrandNameSource brandNameSource, UDSDialogBuilder uDSDialogBuilder, UDSDialogDefaultHelper uDSDialogDefaultHelper, UriProvider uriProvider, CreateAccountLayoutViewModel createAccountLayoutViewModel) {
        return new AccountViewViewModel(intentFactory, c19427e, systemEventLogger, signInTrackingHandler, signInTracking, stringSource, brandNameSource, uDSDialogBuilder, uDSDialogDefaultHelper, uriProvider, createAccountLayoutViewModel);
    }

    @Override // xt3.InterfaceC83974a
    public AccountViewViewModel get() {
        return newInstance(this.intentFactoryProvider.get(), this.gsonProvider.get(), this.systemEventLoggerProvider.get(), this.trackingHandlerProvider.get(), this.signInTrackingProvider.get(), this.stringSourceProvider.get(), this.brandNameSourceProvider.get(), this.udsDialogBuilderProvider.get(), this.udsDialogHelperImplProvider.get(), this.uriProvider.get(), this.createAccountLayoutViewModelProvider.get());
    }
}
