package com.expedia.packages.shared;

import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.details.FlightsDetailsFragmentDataHandler;
import com.expedia.packages.details.PackagesDetailsDataHandler;
import com.expedia.packages.network.primers.PackagesPrimersRepository;
import com.expedia.packages.network.selectProducts.PackagesSelectProductsRepository;
import com.expedia.packages.search.PackagesSearchHandler;
import com.expedia.packages.statemanagers.PackagesErrorDetails;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackagesSharedViewModelImpl_Factory implements InterfaceC86007c<PackagesSharedViewModelImpl> {
    private final InterfaceC83974a<FlightsDetailsFragmentDataHandler> flightsDetailsFragmentDataHandlerProvider;
    private final InterfaceC83974a<PackagesDetailsDataHandler> flightsRateDetailsFragmentDataHandlerProvider;
    private final InterfaceC83974a<PackagesErrorDetails> packageErrorDetailsProvider;
    private final InterfaceC83974a<PackagesPrimersRepository> packagesPrimersRepositoryProvider;
    private final InterfaceC83974a<PackagesSelectProductsRepository> packagesSelectProductsRepositoryProvider;
    private final InterfaceC83974a<PackagesSharedSessionInfoHandler> pkgSharedSessionInfoHandlerProvider;
    private final InterfaceC83974a<PackagesSearchHandler> searchHandlerProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;

    public PackagesSharedViewModelImpl_Factory(InterfaceC83974a<FlightsDetailsFragmentDataHandler> interfaceC83974a, InterfaceC83974a<PackagesDetailsDataHandler> interfaceC83974a2, InterfaceC83974a<PackagesErrorDetails> interfaceC83974a3, InterfaceC83974a<PackagesSearchHandler> interfaceC83974a4, InterfaceC83974a<PackagesSharedSessionInfoHandler> interfaceC83974a5, InterfaceC83974a<PackagesSelectProductsRepository> interfaceC83974a6, InterfaceC83974a<PackagesPrimersRepository> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8) {
        this.flightsDetailsFragmentDataHandlerProvider = interfaceC83974a;
        this.flightsRateDetailsFragmentDataHandlerProvider = interfaceC83974a2;
        this.packageErrorDetailsProvider = interfaceC83974a3;
        this.searchHandlerProvider = interfaceC83974a4;
        this.pkgSharedSessionInfoHandlerProvider = interfaceC83974a5;
        this.packagesSelectProductsRepositoryProvider = interfaceC83974a6;
        this.packagesPrimersRepositoryProvider = interfaceC83974a7;
        this.tnLEvaluatorProvider = interfaceC83974a8;
    }

    public static PackagesSharedViewModelImpl_Factory create(InterfaceC83974a<FlightsDetailsFragmentDataHandler> interfaceC83974a, InterfaceC83974a<PackagesDetailsDataHandler> interfaceC83974a2, InterfaceC83974a<PackagesErrorDetails> interfaceC83974a3, InterfaceC83974a<PackagesSearchHandler> interfaceC83974a4, InterfaceC83974a<PackagesSharedSessionInfoHandler> interfaceC83974a5, InterfaceC83974a<PackagesSelectProductsRepository> interfaceC83974a6, InterfaceC83974a<PackagesPrimersRepository> interfaceC83974a7, InterfaceC83974a<TnLEvaluator> interfaceC83974a8) {
        return new PackagesSharedViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static PackagesSharedViewModelImpl newInstance(FlightsDetailsFragmentDataHandler flightsDetailsFragmentDataHandler, PackagesDetailsDataHandler packagesDetailsDataHandler, PackagesErrorDetails packagesErrorDetails, PackagesSearchHandler packagesSearchHandler, PackagesSharedSessionInfoHandler packagesSharedSessionInfoHandler, PackagesSelectProductsRepository packagesSelectProductsRepository, PackagesPrimersRepository packagesPrimersRepository, TnLEvaluator tnLEvaluator) {
        return new PackagesSharedViewModelImpl(flightsDetailsFragmentDataHandler, packagesDetailsDataHandler, packagesErrorDetails, packagesSearchHandler, packagesSharedSessionInfoHandler, packagesSelectProductsRepository, packagesPrimersRepository, tnLEvaluator);
    }

    @Override // xt3.InterfaceC83974a
    public PackagesSharedViewModelImpl get() {
        return newInstance(this.flightsDetailsFragmentDataHandlerProvider.get(), this.flightsRateDetailsFragmentDataHandlerProvider.get(), this.packageErrorDetailsProvider.get(), this.searchHandlerProvider.get(), this.pkgSharedSessionInfoHandlerProvider.get(), this.packagesSelectProductsRepositoryProvider.get(), this.packagesPrimersRepositoryProvider.get(), this.tnLEvaluatorProvider.get());
    }
}
